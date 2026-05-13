import java.awt.*;
import java.util.Random;

public class Pipe {

    int x;
    int width = 60;

    int topHeight;
    int gap = 135;

    Random random = new Random();

    public Pipe(int x) {
        this.x = x;
        this.topHeight = random.nextInt(300) + 50;
    }

    public void update(int speed) {
        x -= speed;
    }

    public Rectangle getTop() {
        return new Rectangle(x, 0, width, topHeight);
    }

    public Rectangle getBottom() {
        return new Rectangle(
                x,
                topHeight + gap,
                width,
                600 - topHeight - gap
        );
    }

    public void draw(Graphics g) {

        g.setColor(new Color(34, 139, 34));
        g.fillRect(x, 0, width, topHeight);

        g.fillRect(
                x,
                topHeight + gap,
                width,
                600 - topHeight - gap
        );

        g.setColor(new Color(0, 80, 0));
        g.drawRect(x, 0, width, topHeight);
    }
}