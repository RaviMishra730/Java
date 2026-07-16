import java.math.BigInteger;
import java.util.Scanner;

/**
 * INPUT GUIDE FOR JAVA
 * This program demonstrates how to take various types of input from the user
 * using the Scanner class.
 * 
 * Key Points:
 * - Scanner is used to read input from the user (standard input stream)
 * - Import Scanner: import java.util.Scanner;
 * - Create Scanner object: Scanner input = new Scanner(System.in);
 * - Always close Scanner after use: input.close();
 */

public class TakingInput {
    public static void main(String[] args) {
        
        // ==================== STEP 1: CREATE SCANNER OBJECT ====================
        // Scanner reads input from System.in (keyboard)
        Scanner input = new Scanner(System.in);
        
        System.out.println("========== JAVA INPUT GUIDE ==========\n");
        
        // ==================== 2. TAKING INTEGER INPUT ====================
        System.out.println("SECTION 1: Taking Integer Input");
        System.out.println("Method: input.nextInt()\n");
        
        System.out.print("Enter your first number: ");
        int num1 = input.nextInt();
        
        System.out.print("Enter your second number: ");
        int num2 = input.nextInt();
        
        int sum = num1 + num2;
        System.out.println("Sum of " + num1 + " and " + num2 + " = " + sum);
        System.out.println();
        
        // ==================== 3. TAKING DOUBLE INPUT ====================
        System.out.println("SECTION 2: Taking Double Input");
        System.out.println("Method: input.nextDouble()");
        System.out.println("Used for: Decimal numbers (e.g., 3.14, 10.5)\n");
        
        System.out.print("Enter a double value: ");
        double doubleValue = input.nextDouble();
        System.out.println("You entered: " + doubleValue);
        System.out.println();
        
        // ==================== 4. TAKING FLOAT INPUT ====================
        System.out.println("SECTION 3: Taking Float Input");
        System.out.println("Method: input.nextFloat()");
        System.out.println("Used for: Decimal numbers (less precision than double)\n");
        
        System.out.print("Enter a float value: ");
        float floatValue = input.nextFloat();
        System.out.println("You entered: " + floatValue);
        System.out.println();
        
        // ==================== 5. TAKING STRING INPUT ====================
        System.out.println("SECTION 4: Taking String Input");
        System.out.println("Methods:");
        System.out.println("  - input.next()      : Reads only a single word (stops at space)");
        System.out.println("  - input.nextLine()  : Reads entire line including spaces\n");
        
        System.out.print("Enter a single word: ");
        String singleWord = input.next();
        System.out.println("Word: " + singleWord);
        
        // IMPORTANT: nextLine() after next() requires clearing the buffer
        input.nextLine();  // Consume the newline character left in buffer
        
        System.out.print("Enter a complete sentence: ");
        String completeSentence = input.nextLine();
        System.out.println("Sentence: " + completeSentence);
        System.out.println();
        
        // ==================== 6. TAKING BOOLEAN INPUT ====================
        System.out.println("SECTION 5: Taking Boolean Input");
        System.out.println("Method: input.nextBoolean()");
        System.out.println("Accepts: true or false\n");
        
        System.out.print("Enter a boolean value (true/false): ");
        boolean boolValue = input.nextBoolean();
        System.out.println("You entered: " + boolValue);
        System.out.println();
        
        // ==================== 7. TAKING LONG INPUT ====================
        System.out.println("SECTION 6: Taking Long Input");
        System.out.println("Method: input.nextLong()");
        System.out.println("Used for: Very large integer values\n");
        
        System.out.print("Enter a long value: ");
        long longValue = input.nextLong();
        System.out.println("You entered: " + longValue);
        System.out.println();
        
        // ==================== 8. TAKING BigInteger INPUT ====================
        System.out.println("SECTION 7: Taking BigInteger Input");
        System.out.println("Method: input.nextBigInteger()");
        System.out.println("Used for: Extremely large numbers (beyond long range)\n");
        
        System.out.print("Enter a big integer: ");
        BigInteger bigIntValue = input.nextBigInteger();
        System.out.println("You entered: " + bigIntValue);
        System.out.println();
        
        // ==================== 9. TAKING BYTE INPUT ====================
        System.out.println("SECTION 8: Taking Byte Input");
        System.out.println("Method: input.nextByte()");
        System.out.println("Used for: Small integers (-128 to 127)\n");
        
        System.out.print("Enter a byte value: ");
        byte byteValue = input.nextByte();
        System.out.println("You entered: " + byteValue);
        System.out.println();
        
        // ==================== 10. TAKING SHORT INPUT ====================
        System.out.println("SECTION 9: Taking Short Input");
        System.out.println("Method: input.nextShort()");
        System.out.println("Used for: Small integers (-32768 to 32767)\n");
        
        System.out.print("Enter a short value: ");
        short shortValue = input.nextShort();
        System.out.println("You entered: " + shortValue);
        System.out.println();
        
        // ==================== 11. SUMMARY TABLE ====================
        System.out.println("SUMMARY OF SCANNER METHODS:");
        System.out.println("┌─────────────────────────┬──────────────────────────┐");
        System.out.println("│ Method                  │ Purpose                  │");
        System.out.println("├─────────────────────────┼──────────────────────────┤");
        System.out.println("│ input.nextInt()         │ Read integer             │");
        System.out.println("│ input.nextDouble()      │ Read decimal (double)    │");
        System.out.println("│ input.nextFloat()       │ Read decimal (float)     │");
        System.out.println("│ input.nextLong()        │ Read large integer       │");
        System.out.println("│ input.nextShort()       │ Read small integer       │");
        System.out.println("│ input.nextByte()        │ Read tiny integer        │");
        System.out.println("│ input.next()            │ Read single word         │");
        System.out.println("│ input.nextLine()        │ Read entire line         │");
        System.out.println("│ input.nextBoolean()     │ Read true/false          │");
        System.out.println("│ input.nextBigInteger()  │ Read very large number   │");
        System.out.println("└─────────────────────────┴──────────────────────────┘");
        System.out.println();
        
        // ==================== 12. IMPORTANT NOTES ====================
        System.out.println("IMPORTANT NOTES:");
        System.out.println("✓ Always create Scanner with: new Scanner(System.in)");
        System.out.println("✓ Always close Scanner at end: input.close()");
        System.out.println("✓ Use input.nextLine() after other next methods to clear buffer");
        System.out.println("✓ Buffer issue: next() leaves newline in buffer, use nextLine() to clear");
        System.out.println("✓ next() reads only one word, nextLine() reads entire line with spaces");
        System.out.println();
        
        // ==================== STEP 13: CLOSE SCANNER ====================
        // Always close Scanner to free up resources
        input.close();
        System.out.println("Scanner closed. Program ended.");
    }
}
