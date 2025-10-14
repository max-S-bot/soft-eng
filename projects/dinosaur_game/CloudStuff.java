import java.awt.Point;
import java.util.*;
import javax.swing.ImageIcon;

public class CloudStuff {

    private final Map<ImageIcon,Point> clouds = new HashMap<>();

    public CloudStuff() {
        addCloud();
    }

    private void addCloud() {
        ImageIcon cloud = new ImageIcon("imgs/cloud.png");
    }
}
