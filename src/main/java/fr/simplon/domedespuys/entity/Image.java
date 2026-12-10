package fr.simplon.domedespuys.entity;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.view.BrandView;
import fr.simplon.domedespuys.view.ImageView;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(ImageView.Id.class)
    private Long id;

    @Column(columnDefinition = "TEXT")
    @JsonView(ImageView.Path.class)
    private String path;

    @Column(nullable = false, length = 180)
    @JsonView(ImageView.Extension.class)
    private String extension;

    @Column(nullable = false)
    @JsonView(ImageView.IsDefault.class)
    private boolean isDefault = false;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Product product;

    /**
     * URL "calculée" (pas de colonne en BDD) : on ne stocke que le nom du fichier dans "path".
     * - fichier uploadé : "3f2c...e1.png" => "http://localhost:8090/uploads/3f2c...e1.png"
     * - image externe (fixtures picsum) : l'URL est renvoyée telle quelle
     */
    @JsonView(ImageView.Url.class)
    public String getUrl() {
        if (path == null || path.startsWith("http")) {
            return path;
        }
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/{filename}")
                .buildAndExpand(path)
                .toUriString();
    }

}
