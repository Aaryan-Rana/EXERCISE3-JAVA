//CREATE A RECTANGLE CLASS WITH LENGTH AND BREADTH. ADD METHODS TO CALCULATE AREA AND PERIMETER. TEST WITH 2 OBJECTS 

public class Exercise3 {
    public static void main(String[] args) {
        double area = 0;
        double perimeter = 0;

        rectangle2 obj = new rectangle2(2, 4);
        area = obj.Area(2, 4);
        perimeter = obj.Perimeter(2, 4);
        obj.area = area;
        obj.perimeter = perimeter;
        obj.display();

    }
}

class rectangle2 {
    double length;
    double breadth;
    double area;
    double perimeter;

    rectangle2(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double Area(double length, double breadth) {
        return length * breadth;
    }

    double Perimeter(double length, double breadth) {
        return 2 * (length + breadth);
    }

    void display() {
        System.out.println("\nArea of rectangle is: " + area + "\nPerimeter of rectangle is: " + perimeter);
    }
}
