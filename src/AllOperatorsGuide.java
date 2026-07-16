public class AllOperatorsGuide {
    public static void main(String[] args) {
        
        System.out.println("========== JAVA OPERATORS GUIDE ==========\n");
        
        // ==================== 1. ARITHMETIC OPERATORS ====================
        System.out.println("1. ARITHMETIC OPERATORS");
        System.out.println("   (Used for mathematical calculations)\n");
        
        int num1 = 20;
        int num2 = 10;
        
        System.out.println("   num1 = " + num1 + ", num2 = " + num2);
        System.out.println("   Addition (+):       " + (num1 + num2));      // 30
        System.out.println("   Subtraction (-):    " + (num1 - num2));      // 10
        System.out.println("   Multiplication (*): " + (num1 * num2));      // 200
        System.out.println("   Division (/):       " + (num1 / num2));      // 2
        System.out.println("   Modulus (%):        " + (num1 % num2));      // 0 (remainder)
        System.out.println();
        
        // ==================== 2. UNARY OPERATORS ====================
        System.out.println("2. UNARY OPERATORS");
        System.out.println("   (Operators that work with single operand)\n");
        
        int x = 5;
        System.out.println("   x = " + x);
        
        // Pre-increment (++x) - increments first, then returns value
        System.out.println("   Pre-increment (++x):  " + (++x));     // 6 (increments to 6, then prints 6)
        System.out.println("   After pre-increment: " + x);          // 6
        
        // Post-increment (x++) - returns value first, then increments
        System.out.println("   Post-increment (x++): " + (x++));     // 6 (prints 6, then increments to 7)
        System.out.println("   After post-increment: " + x);         // 7
        
        x = 5;
        // Pre-decrement (--x) - decrements first, then returns value
        System.out.println("   Pre-decrement (--x):  " + (--x));     // 4 (decrements to 4, then prints 4)
        System.out.println("   After pre-decrement: " + x);          // 4
        
        // Post-decrement (x--) - returns value first, then decrements
        System.out.println("   Post-decrement (x--): " + (x--));     // 4 (prints 4, then decrements to 3)
        System.out.println("   After post-decrement: " + x);         // 3
        
        // Unary plus and minus
        int a = 10;
        System.out.println("   a = " + a);
        System.out.println("   Unary plus (+a):     " + (+a));       // 10 (positive)
        System.out.println("   Unary minus (-a):    " + (-a));       // -10 (negative, original a unchanged)
        
        // Logical NOT (!)
        boolean isTrue = true;
        System.out.println("   Logical NOT (!):     " + (!isTrue));  // false
        System.out.println();
        
        // ==================== 3. ASSIGNMENT OPERATORS ====================
        System.out.println("3. ASSIGNMENT OPERATORS");
        System.out.println("   (Used to assign values to variables)\n");
        
        int val = 10;
        System.out.println("   Initial val = " + val);
        
        val += 5;       // val = val + 5
        System.out.println("   After val += 5:  " + val);            // 15
        
        val -= 3;       // val = val - 3
        System.out.println("   After val -= 3:  " + val);            // 12
        
        val *= 2;       // val = val * 2
        System.out.println("   After val *= 2:  " + val);            // 24
        
        val /= 4;       // val = val / 4
        System.out.println("   After val /= 4:  " + val);            // 6
        
        val %= 4;       // val = val % 4
        System.out.println("   After val %= 4:  " + val);            // 2
        System.out.println();
        
        // ==================== 4. RELATIONAL/COMPARISON OPERATORS ====================
        System.out.println("4. RELATIONAL (COMPARISON) OPERATORS");
        System.out.println("   (Used to compare two values, returns true/false)\n");
        
        int p = 15;
        int q = 10;
        System.out.println("   p = " + p + ", q = " + q);
        
        System.out.println("   Equal to (p == q):              " + (p == q));      // false
        System.out.println("   Not equal to (p != q):          " + (p != q));      // true
        System.out.println("   Greater than (p > q):           " + (p > q));       // true
        System.out.println("   Less than (p < q):              " + (p < q));       // false
        System.out.println("   Greater than or equal (p >= q): " + (p >= q));      // true
        System.out.println("   Less than or equal (p <= q):    " + (p <= q));      // false
        System.out.println();
        
        // ==================== 5. LOGICAL OPERATORS ====================
        System.out.println("5. LOGICAL OPERATORS");
        System.out.println("   (Used to combine multiple conditions)\n");
        
        boolean cond1 = true;
        boolean cond2 = false;
        
        System.out.println("   cond1 = " + cond1 + ", cond2 = " + cond2);
        
        // AND (&&) - returns true only if BOTH conditions are true
        System.out.println("   AND (cond1 && cond2):  " + (cond1 && cond2));       // false
        System.out.println("   AND (cond1 && true):   " + (cond1 && true));        // true
        
        // OR (||) - returns true if AT LEAST ONE condition is true
        System.out.println("   OR (cond1 || cond2):   " + (cond1 || cond2));       // true
        System.out.println("   OR (false || false):   " + (false || false));       // false
        
        // NOT (!) - reverses the boolean value
        System.out.println("   NOT (!cond1):          " + (!cond1));               // false
        System.out.println("   NOT (!cond2):          " + (!cond2));               // true
        System.out.println();
        
        // ==================== 6. BITWISE OPERATORS ====================
        System.out.println("6. BITWISE OPERATORS");
        System.out.println("   (Work on individual bits of numbers)\n");
        
        int num3 = 5;       // Binary: 0101
        int num4 = 3;       // Binary: 0011
        
        System.out.println("   num3 = " + num3 + " (Binary: 0101)");
        System.out.println("   num4 = " + num4 + " (Binary: 0011)\n");
        
        // Bitwise AND (&) - 1 only if both bits are 1
        System.out.println("   Bitwise AND (num3 & num4):       " + (num3 & num4));    // 1 (0001)
        
        // Bitwise OR (|) - 1 if at least one bit is 1
        System.out.println("   Bitwise OR (num3 | num4):        " + (num3 | num4));    // 7 (0111)
        
        // Bitwise XOR (^) - 1 if bits are different
        System.out.println("   Bitwise XOR (num3 ^ num4):       " + (num3 ^ num4));    // 6 (0110)
        
        // Bitwise NOT (~) - inverts all bits
        System.out.println("   Bitwise NOT (~num3):             " + (~num3));          // -6
        
        // Left Shift (<<) - shifts bits left, fills with 0 on right
        System.out.println("   Left Shift (num3 << 1):          " + (num3 << 1));      // 10 (1010)
        
        // Right Shift (>>) - shifts bits right, fills with sign bit on left
        System.out.println("   Right Shift (num3 >> 1):         " + (num3 >> 1));      // 2 (0010)
        
        // Unsigned Right Shift (>>>) - shifts right, fills with 0 on left
        System.out.println("   Unsigned Right Shift (num3 >>> 1): " + (num3 >>> 1));   // 2
        System.out.println();
        
        // ==================== 7. TERNARY OPERATOR ====================
        System.out.println("7. TERNARY OPERATOR (? :)");
        System.out.println("   (Short form of if-else, returns one of two values)\n");
        System.out.println("   Syntax: condition ? valueIfTrue : valueIfFalse\n");
        
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("   age = " + age);
        System.out.println("   Status: " + status);                 // Adult
        
        int score = 45;
        String result = (score >= 50) ? "Pass" : "Fail";
        System.out.println("   score = " + score);
        System.out.println("   Result: " + result);                 // Fail
        System.out.println();
        
        // ==================== 8. OPERATOR PRECEDENCE ====================
        System.out.println("8. OPERATOR PRECEDENCE");
        System.out.println("   (Order in which operators are evaluated)\n");
        System.out.println("   Highest to Lowest Precedence:");
        System.out.println("   1. Postfix (++, --)");
        System.out.println("   2. Unary (++, --, +, -, !)");
        System.out.println("   3. Multiplicative (*, /, %)");
        System.out.println("   4. Additive (+, -)");
        System.out.println("   5. Shift (<<, >>, >>>)");
        System.out.println("   6. Relational (<, >, <=, >=)");
        System.out.println("   7. Equality (==, !=)");
        System.out.println("   8. Bitwise AND (&)");
        System.out.println("   9. Bitwise XOR (^)");
        System.out.println("   10. Bitwise OR (|)");
        System.out.println("   11. Logical AND (&&)");
        System.out.println("   12. Logical OR (||)");
        System.out.println("   13. Ternary (? :)");
        System.out.println("   14. Assignment (=, +=, -=, etc.)\n");
        
        // Example of precedence
        int result1 = 2 + 3 * 4;  // 14 (multiplication happens first)
        int result2 = (2 + 3) * 4; // 20 (parentheses override precedence)
        System.out.println("   2 + 3 * 4 = " + result1);           // 14
        System.out.println("   (2 + 3) * 4 = " + result2);         // 20
        System.out.println();
        
        System.out.println("========== END OF OPERATORS GUIDE ==========");
    }
}
