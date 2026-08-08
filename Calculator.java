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
    public int average(int[] numbers) {
        int sum = 0;
        for (int i = 0; i <= numbers.length; i++) {  // Bug: off-by-one, should be 
            sum += numbers[i];
        }
        return sum / numbers.length;  // Bug: crashes on empty array
    }
}

