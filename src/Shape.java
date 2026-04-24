import java.awt.*;

public class Shape {
    private static int _worldHeight, _worldWidth;
    public int x, y, w, h;
    private int _speedX, _speedY;
    private final ShapeType _shapeType;
    private final Color _colour;

    public ShapeType getShapeType() {
        return _shapeType;
    }

    public Color getColor() {
        return _colour;
    }

    public Shape(int x, int y, int w, int h,
                 int speedX, int speedY,
                 ShapeType shapeType, Color colour) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        _speedX = speedX;
        _speedY = speedY;
        _shapeType = shapeType;
        _colour = colour;
    }

    public Shape(int x, int y, int w) {
        this(x, y, w, w, 1, 1, ShapeType.Oval, Color.BLACK);
    }

    public static void setWorld(int h, int w) {
        _worldHeight = h;
        _worldWidth = w;
    }

    public void draw(Graphics g) {
        g.setColor(getColor());
        switch (getShapeType()) {
            case Rectangle:
                g.drawRect(x, y, w, h);
                break;
            case ThreeDRectangle:
                g.draw3DRect(x, y, w, h, true);
                break;
            case RoundRectangle:
                g.drawRoundRect(x, y, w, h, 20, 20);
                break;
            case Oval:
                g.drawOval(x, y, w, h);
                break;
            case ShapeType.Arc:
                g.drawArc(x, y, w, h, 45, 135);
                break;
        }
    }

    public void move() {
        x += _speedX;
        y += _speedY;

        if (x < 0) {
            x = 0;
            _speedX = -_speedX;
        }

        if (y < 0) {
            y = 0;
            _speedY = -_speedY;
        }

        if (x > _worldWidth - w) {
            x = _worldWidth - w;
            _speedX = -_speedX;
        }

        if (y > _worldHeight - h) {
            y = _worldHeight - h;
            _speedY = -_speedY;
        }
    }
}

