public class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public double area() {
        return 0;
    }

    public void displayInfo() {
        System.out.println("Color: " + color);
    }

    public static class Circle extends Shape {
        private double radius;

        public Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
        public static class Square extends Shape {
            private double side;

            public Square(String color, double side) {
                super(color);
                this.side = side;
            }

            @Override
            public double area() {
                return side * side;
            }
        }
    }

    public static void main(String[] args) {
        Shape shape = new Circle("Red", 5);
        shape.displayInfo();
        System.out.println("Area: " + shape.area());
        
    }
}
