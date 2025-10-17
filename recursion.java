import java.util.Scanner;
import java.text.DecimalFormat;

public class RecursiveProduct {
    
    // Recursive method to get numbers from the user
    public static double[] getNumbers(Scanner scanner, int count, double[] numbers) {
        if (count == numbers.length) {
            return numbers;
        } else {
            System.out.print("Enter number " + (count + 1) + ": ");
            numbers[count] = scanner.nextDouble();
            return getNumbers(scanner, count + 1, numbers);
        }
    }

    // Recursive method to calculate product
    public static double recursiveProduct(double[] numbers, int index) {
        if (index == numbers.length) {
            return 1; // base case
        } else {
            return numbers[index] * recursiveProduct(numbers, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[5];

        // Get numbers recursively
        getNumbers(scanner, 0, numbers);

        // Compute product recursively
        double product = recursiveProduct(numbers, 0);

        // Round to two decimal places
        DecimalFormat df = new DecimalFormat("0.00");
        String formattedProduct = df.format(product);

        System.out.print("\nThe numbers you entered are: ");
        for (double num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nThe product of all five numbers is: " + formattedProduct);
        
        scanner.close();
    }
}
