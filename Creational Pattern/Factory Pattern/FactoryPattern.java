interface Shape {
    void Draw();
}

class Circle implements Shape {
    @Override
    public void Draw() {
        System.out.println("Drawing Circle");
    }
}

class Square implements Shape {
    @Override
    public void Draw() {
        System.out.println("Drawing Square");
    }
}

class ShapeFactory {
    public static Shape getShape(String shape) {
        if ("Circle".equals(shape)) {
            return new Circle();
        } else if ("Square".equals(shape)) {
            return new Square();
        }
        return null;
    }
}

class ShapeService {
    public Shape getShape(String s) {
        return ShapeFactory.getShape(s);
    }
}

public class FactoryPattern {
    public static void main(String[] args) {
        ShapeService shapeService = new ShapeService();

        Shape circle = shapeService.getShape("Circle");
        if (circle != null) {
            circle.Draw();
        }

        Shape square = shapeService.getShape("Square");
        if (square != null) {
            square.Draw();
        }
    }
}
