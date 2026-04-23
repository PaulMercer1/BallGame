public class Shape {
    private static int _worldHeight, _worldWidth;
    public int x, y, w, h;
    private int _speedX, _speedY;
    private ShapeType _shapeType;

    public ShapeType getShapeType() {
        return _shapeType;
    }

    public Shape(int x, int y, int w, int h, int speedX, int speedY, ShapeType shapeType) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        _speedX = speedX;
        _speedY = speedY;
        _shapeType = shapeType;
    }

    public Shape(int x, int y, int w, int h, ShapeType shapeType) {
        this(x, y, w, h, 1, 1, shapeType);
    }

    public static void setWorld(int h, int w) {
        _worldHeight = h;
        _worldWidth = w;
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

