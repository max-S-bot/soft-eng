import javax.swing.JFrame;

public class GUI {

  public static void main(String[] args) {
    JFrame frame = new JFrame("Example");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    frame.setSize(800, 400);
    //frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

    // Use this to make the frame size to fit the components we put in it.
    // frame.pack()
    
    frame.add(new Canvas());
    frame.setVisible(true);
  }
}
