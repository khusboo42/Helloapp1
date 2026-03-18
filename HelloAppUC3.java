public class HelloAppUC3 {
    public static void main(String[] args) {
        String name = "World";

        if (args.length > 0) {
            name = args[0];
        }

        // Display greeting
        System.out.println("Hello," + name + "!");
    }
}