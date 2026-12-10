package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.dao.IDelete;
import org.springframework.web.multipart.MultipartFile;

public interface IImageService extends IDelete {

    Image create(ImageDTO dto, Product product);

    Image upload(MultipartFile file, boolean isDefault, Product product);

    void flush();

}
