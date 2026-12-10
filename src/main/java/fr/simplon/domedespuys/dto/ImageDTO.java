package fr.simplon.domedespuys.dto;

import jakarta.validation.constraints.NotBlank;

public class ImageDTO {
    @NotBlank
    public String path;
    public boolean isDefault;
}
