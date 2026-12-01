

public class DoStack {
    public static void main(String[] args) {
        Stack<Double> oneCentStack = new Stack<>();
        Stack<Double> twoCentStack = new Stack<>();
        Stack<Double> fiveCentStack = new Stack<>();
        Stack<Double> tenCentStack = new Stack<>();
        Stack<Double> twentyCentStack = new Stack<>();
        Stack<Double> fiftyCentStack = new Stack<>();
        Stack<Double> oneEuroStack = new Stack<>();
        Stack<Double> twoEuroStack = new Stack<>();

        Münzen a [] = {
            new Münzen(0.01),
            new Münzen(0.02),
            new Münzen(0.05),
            new Münzen(0.10),
            new Münzen(0.20),
            new Münzen(0.50),
            new Münzen(1.0),
            new Münzen(2.0)
        };
    
    for (int i = 0; i < a.length; i++){
        if (a[i].getValue() == 0.01) {
            oneCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 0.02) {
            twoCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 0.05) {
            fiveCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 0.10) {
            tenCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 0.20) {
            twentyCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 0.50) {
            fiftyCentStack.push(a[i].getValue());
        } else if (a[i].getValue() == 1.00) {
            oneEuroStack.push(a[i].getValue());
        } else if (a[i].getValue() == 2.00) {
            twoEuroStack.push(a[i].getValue());
        }
    }   
    System.out.println("1 Cent Stack: " + oneCentStack.top());
    System.out.println("2 Cent Stack: " + twoCentStack.top());
    System.out.println("5 Cent Stack: " + fiveCentStack.top());
    System.out.println("10 Cent Stack: " + tenCentStack.top());
    System.out.println("20 Cent Stack: " + twentyCentStack.top());
    System.out.println("50 Cent Stack: " + fiftyCentStack.top());
    System.out.println("1 Euro Stack: " + oneEuroStack.top());
    System.out.println("2 Euro Stack: " + twoEuroStack.top());
}
}

