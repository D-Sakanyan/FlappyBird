import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    enum State { MENU, PLAYING, GAMEOVER }
    State state = State.MENU;

    Bird bird = new Bird();
    ArrayList<Pipe> pipes = new ArrayList<>();

    Timer timer;

    int score = 0;
    int pipeSpeed = 6;

    int shake = 0;

    public FlappyBird() {

        JFrame frame = new JFrame("Flappy Bird");

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.addKeyListener(this);
        frame.setVisible(true);

        initGame();

        timer = new Timer(20, this);
        timer.start();
    }

    void initGame() {

        pipes.clear();
        bird = new Bird();

        score = 0;
        pipeSpeed = 6;
        shake = 0;

        for (int i = 0; i < 3; i++) {
            pipes.add(new Pipe(800 + i * 250));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        int offsetX = (shake > 0) ? (int)(Math.random() * 6 - 3) : 0;
        int offsetY = (shake > 0) ? (int)(Math.random() * 6 - 3) : 0;

        g.translate(offsetX, offsetY);

        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 800, 600);

        for (Pipe p : pipes) {
            p.draw(g);
        }

        g.setColor(new Color(222, 184, 135));
        g.fillRect(0, 570, 800, 30);

        bird.draw(g);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 20, 50);

        if (state == State.MENU) {
            g.drawString("SPACE to start", 250, 300);
        }

        if (state == State.GAMEOVER) {
            g.drawString("GAME OVER", 250, 250);
            g.drawString("R to restart", 250, 300);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (state != State.PLAYING) {
            repaint();
            return;
        }

        bird.update();

        Rectangle birdRect = bird.getBounds();

        for (Pipe p : pipes) {

            p.update(pipeSpeed);

            if (p.getTop().intersects(birdRect) ||
                    p.getBottom().intersects(birdRect)) {

                state = State.GAMEOVER;
                shake = 15;
            }
        }

        if (pipes.get(0).x < -60) {

            pipes.remove(0);
            pipes.add(new Pipe(pipes.get(pipes.size() - 1).x + 250));

            score++;
            pipeSpeed = 6 + score / 7;
        }

        if (bird.y > 540 || bird.y < 0) {
            state = State.GAMEOVER;
        }

        if (shake > 0) shake--;

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {

            if (state == State.MENU) {
                state = State.PLAYING;
                initGame();
            }

            if (state == State.PLAYING) {
                bird.jump();
            }
        }

        if (state == State.GAMEOVER && e.getKeyCode() == KeyEvent.VK_R) {
            state = State.MENU;
            initGame();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new FlappyBird();
    }
}