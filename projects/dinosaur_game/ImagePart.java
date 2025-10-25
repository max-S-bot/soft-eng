import java.awt.Image;

public class ImagePart {

    private int x;
    private int y;
    public final int w;
    public final int h;
    public final Image img;

    public ImagePart(int x, int y, int w, int h, Image img) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.img = img;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public int x() {return x;}

    public int y() {return y;}
}
