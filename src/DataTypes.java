/**
 * DataTypes.java
 * Demonstrates all primitive data types in Java with examples and output labels.
 * Learning resource: Understanding Java's 8 primitive data types.
 */
public class DataTypes {
    public static void main(String[] args) {
        System.out.println("=== Java Primitive Data Types ===\n");

        // Integer Data Types
        System.out.println("--- Integer Types ---");
        
        byte age = 25;
        System.out.println("byte (age): " + age + " (Range: -128 to 127)");

        short yearsSinceJava = 32767;
        System.out.println("short (yearsSinceJava): " + yearsSinceJava + " (Range: -32,768 to 32,767)");

        int population = 1380000000;
        System.out.println("int (population): " + population + " (Range: -2.1B to 2.1B)");

        long largeNumber = 9223372036854775807L;
        System.out.println("long (largeNumber): " + largeNumber + " (Range: -9.2E18 to 9.2E18)");

        // Floating-Point Data Types
        System.out.println("\n--- Floating-Point Types ---");
        
        float piFloat = 3.14f;
        System.out.println("float (piFloat): " + piFloat + " (32-bit precision)");

        double piDouble = 3.14159265359;
        System.out.println("double (piDouble): " + piDouble + " (64-bit precision)");

        // Other Primitive Types
        System.out.println("\n--- Other Types ---");
        
        boolean isJavaFun = true;
        System.out.println("boolean (isJavaFun): " + isJavaFun);

        char firstChar = 'a';
        System.out.println("char (firstChar): " + firstChar);
        System.out.println("char next letter (firstChar + 1): " + (char)(firstChar + 1));

        float num1 = 0.1f;
        float num2 = 0.2f;

        double d1 = 0.1;
        double d2 = 0.2;
        System.out.println(d1 + d2);
        System.out.println(num1 + num2);
    }
}