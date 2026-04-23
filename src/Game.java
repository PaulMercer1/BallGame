import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Timer;
import java.util.TimerTask;

public class Game extends Canvas {
    // create an array of 3 balls
// call this array balls
    Ball[] balls = {
            new Ball(10, 10, 10, 10, 4, 4),
            new Ball(40, 10, 15, 15, -2, 3),
            new Ball(200, 100, 10, 10, 1, 1)};
    final int worldHeight = 400;
    final int worldWidth = 400;
    Game() {


        JFrame frame = new JFrame();
        this.setSize(400, 400);
        frame.add(this);
        frame.pack();
        frame.setVisible(true);

        Ball.setWorld(worldHeight, worldWidth);

        Timer t = new Timer();
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });
    }

    public void draw() {
        for (Ball ball : balls) {
            ball.move();
        }
        this.repaint();
    }

    public void paint(Graphics g) {
        g.drawRect(0, 0, worldWidth, worldHeight);

        for (Ball ball : balls) {
            g.drawOval(ball.x, ball.y, ball.w, ball.h);
        }
    }
}