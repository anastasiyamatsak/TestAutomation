public class Square extends Rectangle {
    private double side;

    public Square(double side) {
        super(side, side);
        this.side = side;
    }

    @Override
    public String toString() {
        return "Square[side=" + side + "]";
    }
    @Override
    public double perimeter() {
        return 4 * side;
    }

}