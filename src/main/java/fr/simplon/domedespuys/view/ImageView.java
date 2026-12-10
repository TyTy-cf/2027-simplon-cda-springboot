package fr.simplon.domedespuys.view;

public class ImageView {
    public interface Id {}
    public interface Path {}
    public interface Extension {}
    public interface IsDefault {}
    public interface Url {}

    public interface ImageDetailView extends
            Id,
            Path,
            Url,
            Extension,
            IsDefault {}
}
