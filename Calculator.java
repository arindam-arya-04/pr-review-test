public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int divide(int a, int b) {
        return a / b;
    }

    public boolean isEven(int number) {
        return number % 2 == 0;
    }
     public String buildQuery(String userInput) {
        return "SELECT * FROM users WHERE name = '" + userInput + "'";
    }
    public int parseAndDouble(String value) {
        return Integer.parseInt(value) * 2;  // no handling for non-numeric input
    }

    public int max(int a, int b) {
        return a > b ? a : b;
    }
}
