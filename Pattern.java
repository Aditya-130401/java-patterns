public class Pattern {
    public static void main(String[] args) {
        int n = 5;

        // Top single star
        for (int i = 1; i <= n-1; i++) {
            System.out.print(" ");
        }
        System.out.println("*");

        // Second row **
        for (int i = 1; i <= n-2; i++) {
            System.out.print(" ");
        }
        System.out.println("**");

       
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-3; j++) {
                System.out.print(" ");
            }
            System.out.println("* *");
        }

      
        for (int i = 1; i <= n-2; i++) {
            System.out.print(" ");
        }
        System.out.println("**");

       
        for (int i = 1; i <= n-1; i++) {
            System.out.print(" ");
        }
        System.out.println("*");
    }
}