package _01LanguageBasics._01ProgramStructure;

// Order in a source file: package, then imports, then classes.
// java.lang (String, System, Math...) is imported automatically.
import java.time.LocalDate;

/**
 * Javadoc comment: documents a class or method.
 * A public class must have the same name as its file (Main -> Main.java).
 */
public class Main {
    // Field: belongs to the class or its objects
    static String language = "Java";

    /*
        main is the entry point. The JVM looks for this exact signature:
        public - the JVM can call it from outside the class
        static - no object is needed
        void   - returns nothing
        String[] args - command line arguments

        Java 25 also accepts a plain "void main()" (see src/Main.java),
        but exams up to Java 21 expect the full signature.
     */
    public static void main(String[] args) {
        System.out.println("Hello, " + language + "!");

        // print stays on the same line, println adds a new line
        System.out.print("Today is ");
        System.out.println(LocalDate.now());

        // Command line arguments. To pass some, run:
        // $ java src/_01LanguageBasics/_01ProgramStructure/Main.java Khang 25
        System.out.println("Number of arguments: " + args.length);
        for (String arg : args) {
            System.out.println("Argument: " + arg);
        }

        // Whitespace doesn't matter to the compiler, the semicolon does
        int sum = 1
                + 2
                + 3;
        System.out.println("Sum: " + sum);
    }
}
