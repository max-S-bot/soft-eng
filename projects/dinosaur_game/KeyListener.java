import java.awt.event.KeyEvent;

public class KeyListener implements java.awt.event.KeyListener {

    private final Dino dino;
    private final DinoGame game;

    public KeyListener(Dino d, DinoGame game) {
        this.dino = d;
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        final char ch = e.getKeyChar();
        if (ch == ' ' && game.inProgress()) {
            dino.startJumping();
        }
        
        if (ch == 'n') {
            game.newGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    
}
