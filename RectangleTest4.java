import java.util.Scanner;

public class RectangleTest4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double width = input.nextDouble();
        double height = input.nextDouble();
        MyRectangle4 yourRectangle = new MyRectangle4(width, height);
        System.out.println("The area of a rectangle with width " +
                yourRectangle.width + " and height " +
                yourRectangle.height + " is " +
                yourRectangle.getArea());
        System.out.println("The perimeter of a rectangle is " +
                yourRectangle.getPerimeter());
        System.out.println();

        MyRectangle4 myRectangle = new MyRectangle4();
        System.out.println("The area of a rectangle with width " +
                myRectangle.width + " and height " +
                myRectangle.height + " is " +
                myRectangle.getArea());
        System.out.println("The perimeter of a rectangle is " +
                myRectangle.getPerimeter());
        System.out.println();
    }
}

class MyRectangle4 {
    public double width = 0.0;
        public double height = 0.0;
        public MyRectangle4() {}
        public MyRectangle4(double w, double h)   
        {
            width = w;
            height = h;
        }
        public double getArea()
        {
            return width * height;
        }
        public double getPerimeter()
        {
            return 2*(width + height);
        }
}


