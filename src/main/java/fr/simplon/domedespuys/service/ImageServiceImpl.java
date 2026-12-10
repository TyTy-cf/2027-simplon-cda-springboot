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
        if (dto.isDefault) {
            unsetDefault(product);
        }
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
        String filename = fileStorageService.store(file);

        if (isDefault) {
            unsetDefault(product);
        }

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
        Image image = imageRepository.findById(Long.parseLong(id)).orElse(null);
        if (image == null) {
            return false;
        }
        imageRepository.delete(image);
        if (image.getPath() != null && !image.getPath().startsWith("http")) {
            fileStorageService.delete(image.getPath());
        }
        return true;
    }

    private void unsetDefault(Product product) {
        for (Image other : product.getImages()) {
            if (other.isDefault()) {
                other.setDefault(false);
                imageRepository.save(other);
            }
        }
    }
}
