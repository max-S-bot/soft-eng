import java.awt.event.KeyEvent;

public class JumpListener implements java.awt.event.KeyListener{
    private final Dino dino;

    public JumpListener(Dino d) {this.dino = d;}

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println(e.getKeyChar() == ' ');
        if (e.getKeyChar() == ' ') dino.startDoingStuff();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    
}
