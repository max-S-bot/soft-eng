import java.awt.event.KeyEvent;

public class JumpListener implements java.awt.event.KeyListener {
    private final Dino dino;

    public JumpListener(Dino d) {this.dino = d;}

    @Override
    public void keyPressed(KeyEvent e) {
        final char ch = e.getKeyChar();
        if (ch == ' ') dino.jump();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    
}
