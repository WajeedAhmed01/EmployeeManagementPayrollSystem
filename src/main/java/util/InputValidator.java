package util;

import java.math.BigDecimal;
import java.util.Scanner;

public final class InputValidator {

    private InputValidator() {
    }

    public static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            if (!scanner.hasNext()) {
                throw new IllegalStateException("No more input available");
            }
            scanner.next();
            System.out.print("Invalid number. Enter a whole number: ");
        }
        return scanner.nextInt();
    }

    public static BigDecimal readBigDecimal(Scanner scanner) {
        while (!scanner.hasNextBigDecimal()) {
            if (!scanner.hasNext()) {
                throw new IllegalStateException("No more input available");
            }
            scanner.next();
            System.out.print("Invalid amount. Enter a numeric amount: ");
        }
        return scanner.nextBigDecimal();
    }
}
