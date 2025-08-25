import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Kommentarer

        // Output
        System.out.println("Hej!");

        // Datatyper
        // int: nummer, heltal (4, 9, 10, 500, -600)
        // double: nummer, decimaltal (0.4, 0.000005, -50.2)
        // boolean: true/false
        // String: text ("Hej", "Jag gillar Java")
        // char: tecken, ('A', '3', '-', '_')

        // byte
        // short
        // long
        // float

        // Variabler
        int age = 8;
        boolean isMyLampOn;

        isMyLampOn = false;
        isMyLampOn = true;

        age = 9;

        // Input
        Scanner scanner = new Scanner(System.in);
        //String name = scanner.nextLine();
        String name = "";

        System.out.println("Hej och välkommen " + name);

        String superhero = "William";
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);
        System.out.println("Hej " + superhero);

        // Operatörer
        // Addition (+)
        int additionA = 8;
        int additionB = 3;
        int additionSum = additionA + additionB + 45;

        // Subtraktion (-)
        int subtraction = 5 - 3;
        // Multiplikation (*)
        int multiplication = 3 * 2;
        // Division (/)
        int division = 9 / 3;
        // Modulus (%)
        int modulus = 10 % 3;

        boolean isSubtractionEven = subtraction % 2 == 0;
        System.out.println("Modulus: " + modulus);
        System.out.println("Is even: " + isSubtractionEven);
        System.out.println("Multiplication: 3 * 2 = " + multiplication);

        // Increment (+=, ++)
        multiplication += 5; // Samma sak som: multiplication = multiplication + 5
        System.out.println("multiplication += 5 = " + multiplication);
        multiplication++; // Samma sak som: multiplication = multiplication + 1
        System.out.println("multiplication++ = " + multiplication);

        // Decrement (-=, --)
        multiplication -= 7; // Samma sak som: multiplication = multiplication - 7
        System.out.println("multiplication -= 7 = " + multiplication);
        multiplication--; // Samma sak som: multiplication = multiplication - 1
        System.out.println("multiplication-- = " + multiplication);

        // Less than (<, <=)
        boolean isMultiplicationLessThanDivision = multiplication < division;
        // Greater than (>, >=)
        boolean isMultiplicationGreaterThanDivision = multiplication > division;
        // Equals (==)
        boolean isSame = 5 == 6;

        // AND (&&)
        boolean bothSame = isMultiplicationLessThanDivision && isSame;
        // OR (||)
        boolean eitherTrue = isMultiplicationLessThanDivision || isSame;
        // NOT (!)
        boolean isNotSame = !isSame;

        runIfStatements();
        runIfStatements();
        runLoop();
    }

    public static void runIfStatements() {
        int temperature = 5;
        if (temperature >= 30) {
            System.out.println("Gå och bada!");
        } else if (temperature > 10) {
            System.out.println("Ta på dig en T-shirt");
        } else {
            System.out.println("Ta på dig en jacka!");
        }
    }

    public static void runLoop() {
        for (int i = 50; i >= 25; i -= 3) {
            System.out.println("Räknare: " + i);
        }
    }
}