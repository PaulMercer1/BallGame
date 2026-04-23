public class Ball {
    public int x, y, w, h;
    private int _dirX, _dirY;

    private static int _height, _width;

    public static void setWorld(int h, int w){
        _height =h;
        _width = w;
    }

    public Ball(int x, int y, int w, int h, int dirX, int dirY) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        _dirX = dirX;
        _dirY = dirY;
    }

    public Ball(int x, int y, int w, int h) {
        this(x, y, w, h, 1, 1);
    }

    public void move() {
        x += _dirX;
        y += _dirY;

        if (x < 0) {
            x = 0;
            _dirX = -_dirX;
        }

        if (y < 0) {
            y = 0;
            _dirY = -_dirY;
        }

        if (x > _width - w) {
            x = _width -w;
            _dirX = -_dirX;
        }

        if (y > _height - h) {
            y = _height - h;
            _dirY = -_dirY;
        }
    }
}

