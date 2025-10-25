import java.awt.event.KeyEvent;

public class SpaceListener implements java.awt.event.KeyListener {

    private final Dino dino;
    private final DinoGame game;

    public SpaceListener(Dino d, DinoGame game) {
        this.dino = d;
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        final char ch = e.getKeyChar();
        if (ch != ' ') return;
        
        if (game.inProgress()) dino.jump();
        else game.startGame();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    
}
