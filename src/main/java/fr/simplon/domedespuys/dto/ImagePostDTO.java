package fr.simplon.domedespuys.dto;

import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.validation.annotation.EntityExist;

/**
 * Ajout d'une image (URL externe) à un produit existant.
 * On réutilise ImageDTO (path, isDefault) et on ajoute seulement l'id du produit :
 * inutile (et dangereux) d'envoyer le Product complet dans le JSON.
 */
public class ImagePostDTO extends ImageDTO {

    // Le validator vérifie que le produit existe (et que l'id n'est pas null) => 400 sinon
    @EntityExist(serviceImpl = IProductService.class)
    public String productId;

}
