import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Timer;
import java.util.TimerTask;

public class Game extends Canvas {
    final int worldHeight = 400;
    final int worldWidth = 400;
    // create an array of 3 balls
// call this array balls
    Shape[] shapes = {
            new Shape(10, 10, 10, 10, 4, 4, ShapeType.Oval, Color.BLUE),
            new Shape(40, 100, 15, 15, -2, 3, ShapeType.ThreeDRectangle, Color.GREEN),
            new Shape(200, 100, 10, 10, 1, 1, ShapeType.Arc, Color.RED)};

    Game() {
        JFrame frame = new JFrame();
        this.setSize(400, 400);
        frame.add(this);
        frame.pack();
        frame.setVisible(true);

        Shape.setWorld(worldHeight, worldWidth);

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
        for (Shape shape : shapes) {
            shape.move();
        }
        this.repaint();
    }

    public void paint(Graphics g) {
        g.drawRect(0, 0, worldWidth, worldHeight);

        for (Shape shape : shapes) {
            g.setColor(shape.getColor());
            switch (shape.getShapeType()) {
                case Rectangle:
                    g.drawRect(shape.x, shape.y, shape.w, shape.h);
                    break;
                case ThreeDRectangle:
                    g.draw3DRect(shape.x, shape.y, shape.w, shape.h, true);
                    break;
                case RoundRectangle:
                    g.drawRoundRect(shape.x, shape.y, shape.w, shape.h, 20, 20);
                    break;
                case Oval:
                    g.drawOval(shape.x, shape.y, shape.w, shape.h);
                    break;
                case ShapeType.Arc:
                    g.drawArc(shape.x, shape.y, shape.w, shape.h, 45, 135);
                    break;
            }
        }

    }
}
