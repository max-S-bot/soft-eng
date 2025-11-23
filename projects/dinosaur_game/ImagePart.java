import java.awt.Graphics;
import java.awt.Image;
import java.util.Collection;

public abstract class ImagePart {

    private final Image img;
    private final int x0;
    private final int y0;
    public final int w;
    public final int h;
    private final long t0 = t();

    public ImagePart(int x, int y, int w, int h, Image img) {
        this.x0 = x;
        this.y0 = y;
        this.w = w;
        this.h = h;
        this.img = img;
    }

    public int x() {
        return x0 + (int) ((t()-t0) * mx());
    }

    public int y() {
        return y0 + (int) ((t()-t0) * my());
    }

    public ImagePart draw (Graphics g, DinoGame game) {
        g.drawImage(img, x(), y(), w, h, game);
        return this;
    }

    public static void manage(Collection<ImagePart> parts) {
        parts.removeIf(p -> p == null || p.x() + p.w < 0);
    }

    abstract double mx();

    abstract double my();

    static long t() {return System.currentTimeMillis();}
}
