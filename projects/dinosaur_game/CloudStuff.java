import java.awt.Point;
import java.util.*;
import javax.swing.ImageIcon;
import java.awt.Image;

public class CloudStuff {

    public static final int CloudW = 300;
    public static final int CloudH = 200;

    public static final Map<Image,Point> clouds = new HashMap<>();


    public static void addCloud() {
        clouds.put(new ImageIcon("imgs/cloud.png").getImage(),new Point());
    }
}
