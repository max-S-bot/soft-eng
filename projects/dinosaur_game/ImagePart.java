import java.awt.Graphics;
import java.awt.Image;
import java.util.Collection;

// I might make position a function 
// of time.
public abstract class ImagePart {

    private int x;
    private int y;
    public final int w;
    public final int h;

    // This is package private 
    // (and not final) because
    // Dino needs to change it. 
    Image img;

    public ImagePart(int x, int y, int w, int h, Image img) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.img = img;
    }

    public int x() {return x;}

    public int y() {return y;}

    private void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public ImagePart draw (Graphics g, DinoGame game) {
        g.drawImage(img, x, y, w, h, game);
        update();
        return this;
    }

    void update() {
        move(dx(), dy());
    }

    public static void manage(Collection<ImagePart> parts) {
        parts.removeIf(p -> p == null || p.offScreen());
    }

    public boolean offScreen() {
        return x + w < 0;
    }

    abstract int dx();

    abstract int dy();
}
