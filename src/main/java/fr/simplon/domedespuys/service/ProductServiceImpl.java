package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.dto.ProductDTO;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.repository.ProductRepository;
import fr.simplon.domedespuys.service.interfaces.IBrandService;
import fr.simplon.domedespuys.service.interfaces.IImageService;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements IProductService {

    private ProductRepository productRepository;
    private IBrandService brandService;
    private IImageService imageService;
    private Slugger slugger;

    @Override
    public Page<Product> getCollection(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Product create(ProductDTO dto) {
        Product product = new Product();
        product.setLabel(dto.label);
        product.setSlug(slugger.slugify(dto.label));
        product.setDescription(dto.description);
        product.setPrice(dto.price);
        product.setBrand(brandService.getById(dto.brandId));
        productRepository.saveAndFlush(product);

        for(ImageDTO imageDTO : dto.images) {
            Image image = imageService.create(imageDTO,  product);
            product.addImage(image);
        }

        imageService.flush();
        return product;
    }

    @Override
    public Product getById(String id) {
        return productRepository.findById(Long.parseLong(id))
                .orElse(null);
    }

    @Override
    @Transactional
    public Product addImage(String id, MultipartFile file, boolean isDefault) {
        Product product = getById(id);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        }
        Image image = imageService.upload(file, isDefault, product);
        product.addImage(image);
        return product;
    }

    @Override
    public Product update(String id, ProductDTO dto) {
        return null;
    }

}
