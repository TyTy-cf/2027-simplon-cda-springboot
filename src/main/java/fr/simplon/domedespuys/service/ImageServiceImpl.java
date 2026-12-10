package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.repository.ImageRepository;
import fr.simplon.domedespuys.service.interfaces.IImageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@AllArgsConstructor
public class ImageServiceImpl implements IImageService {

    private ImageRepository imageRepository;
    private FileStorageService fileStorageService;

    @Override
    public Image create(ImageDTO dto, Product product) {
        Image image = new Image();
        image.setProduct(product);
        image.setDefault(dto.isDefault);
        image.setPath(dto.path);
        image.setExtension("png");
        imageRepository.save(image);
        return image;
    }

    @Override
    public Image upload(MultipartFile file, boolean isDefault, Product product) {
        // 1. Le fichier part sur le disque, on récupère seulement son nom généré
        String filename = fileStorageService.store(file);

        // 2. Une seule image par défaut par produit
        if (isDefault) {
            for (Image other : product.getImages()) {
                other.setDefault(false);
            }
        }

        // 3. En base, on ne stocke que le nom du fichier
        Image image = new Image();
        image.setProduct(product);
        image.setDefault(isDefault);
        image.setPath(filename);
        image.setExtension(filename.substring(filename.lastIndexOf('.') + 1));
        imageRepository.save(image);
        return image;
    }

    @Override
    public void flush() {
        imageRepository.flush();
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
