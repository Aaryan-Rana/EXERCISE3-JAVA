//CREATE A CALCULATOR CLASS WITH ADD(), SUBTRACT(), MULTIPLY(), DIVIDE() METHODS. CALL EACH METHOD FROM MAIN(). HANDLE DIVISION BY ZERO

public class Exercise4 {
    public static void main(String[] args) {
        calculator obj = new calculator();
        int add = obj.add(2, 4);
        int sub = obj.sub(2, 4);
        int mul = obj.mul(2, 4);
        int div = obj.div(2, 0);
        System.out.println("Addition is: " + add + "\nSubtraction is: " + sub + "\nMultiplication is: " + mul
                + "\nDivision is: " + div);
    }
}

class calculator {
    int add(int x, int y) {
        return x + y;
    }

    int sub(int x, int y) {
        return x - y;
    }

    int mul(int x, int y) {
        return x * y;
    }

    int div(int x, int y) {
        if (y == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return x / y;
    }
}
