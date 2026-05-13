import java.awt.*;

public class Bird {

    int x = 100;
    int y = 300;

    int velocity = 0;
    int gravity = 1;

    int size = 30;

    int wingFrame = 0;

    public void update() {

        velocity += gravity;
        y += velocity;

        wingFrame++;
        if (wingFrame > 20) wingFrame = 0;
    }

    public void jump() {
        velocity = -13;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 30, 25);
    }

    public void draw(Graphics g) {

        int wingOffset = (wingFrame < 10) ? 3 : -3;

        g.setColor(Color.YELLOW);
        g.fillOval(x, y, 30, 25);

        g.setColor(new Color(255, 200, 0));
        g.fillOval(x + 5, y + 8 + wingOffset, 15, 10);

        g.setColor(Color.WHITE);
        g.fillOval(x + 18, y + 8, 6, 6);

        g.setColor(Color.BLACK);
        g.fillOval(x + 20, y + 10, 3, 3);

        g.setColor(Color.ORANGE);
        g.fillPolygon(
                new int[]{x + 30, x + 38, x + 30},
                new int[]{y + 12, y + 15, y + 18},
                3
        );
    }
}