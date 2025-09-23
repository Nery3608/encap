public class RectangleDemo {

    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle();
        rectangle1.setLength(10);
        rectangle1.setWidth(10);

        Rectangle rectangle2 = new Rectangle(5, 2);
        rectangle2.setLength(10);
        rectangle2.setWidth(10);

        Rectangle rectangle3 = new Rectangle(6, 6);
        rectangle3.setLength(10);
        rectangle3.setWidth(10);

        Rectangle  rectangle4 = new Rectangle(8, 10);
        rectangle4.setLength(10);
        rectangle4.setWidth(10);

        System.out.println(rectangle1);
        System.out.println(rectangle2);
        System.out.println(rectangle3);
        System.out.println(rectangle4);


        System.out.println("=== Calculation Tests ===");
        System.out.println("Area: " + (rectangle1.calculateArea()));
        System.out.println("Perimeter: " + (rectangle1.calculatePerimeter()));
        System.out.println("Diagonal: " + (rectangle1.calculateDiagonal()));
        System.out.println("Is Square: " + (rectangle1.isSquare()));

        System.out.println("----");
        System.out.println("Second Rectangle!!");
        System.out.println("Area: " + (rectangle2.calculateArea()));
        System.out.println("Perimeter: " + (rectangle2.calculatePerimeter()));
        System.out.println("Diagonal: " + (rectangle2.calculateDiagonal()));
        System.out.println("Is Square: " + (rectangle2.isSquare()));

        System.out.println("----");
        System.out.println("Third Rectangle!!");
        System.out.println("Area: " + (rectangle3.calculateArea()));
        System.out.println("Perimeter: " + (rectangle3.calculatePerimeter()));
        System.out.println("Diagonal: " + (rectangle3.calculateDiagonal()));
        System.out.println("Is Square: " + (rectangle3.isSquare()));

        System.out.println("----");
        System.out.println("Fourth Rectangle!!");
        System.out.println("Area: " + (rectangle4.calculateArea()));
        System.out.println("Perimeter: " + (rectangle4.calculatePerimeter()));
        System.out.println("Diagonal: " + (rectangle4.calculateDiagonal()));
        System.out.println("Is Square: " + (rectangle4.isSquare()));


        System.out.println("----");
        System.out.println("Is Rectangle 1 Larger than Rectangle 2? " + rectangle1.isLargerThan(rectangle2));
        System.out.println("Are Rect.1 and Rect.2 the same size?" + rectangle1.isSameSize());
        System.out.println("Dimension Comparison: Rect 1 is smaller than Rect 2.");


        System.out.println("----");
        System.out.println("Original Rect1: " + rectangle1.scale(rectangle1.getLength()) + " x " +  rectangle2.scale(rectangle2.getLength()));
        System.out.println("After Scaling by 2.0: " + rectangle1.scale(rectangle1.getLength()) + " x " + rectangle2.getWidth());
        System.out.println("New area: " +  rectangle1.calculateArea());



        // Type-name variable-name = new Type-name(...args)

    }

}
