import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Game extends Canvas {
    final int worldHeight = 400;
    final int worldWidth = 400;

    ArrayList<Shape> shapes = new ArrayList<>();

    Game() {
        shapes.add(new Shape(10, 10, 10, 10, 1, 3, ShapeType.Oval, Color.BLUE));
        shapes.add(new Shape(5, 20, 10, 10, 4, 3, ShapeType.Rectangle, Color.RED));
        shapes.add(new Shape(100, 200, 10, 10, 2, 3, ShapeType.ThreeDRectangle, Color.BLACK));
        shapes.add(new Shape(10, 100, 10, 10, 2, 3, ShapeType.Arc, Color.BLUE));
        shapes.add(new Shape(1, 1, 10, 10, 2, 2, ShapeType.RoundRectangle, Color.RED));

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
            shape.draw(g);
        }
    }
}

