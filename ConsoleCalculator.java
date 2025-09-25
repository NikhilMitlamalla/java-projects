package ConsoleCalculator;
import java.util.Scanner;

public class ConsoleCalculator {
    public static void main(String[] args) {
        System.out.println("===Java Console Calculator===");
        System.out.println("Type q at the operator promt to quit.");
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("\n Choose an opreator(+, -,* , /)or q to quit:");
            String opInput = sc.nextLine().trim();
            if (opInput.equalsIgnoreCase("q")){
                System.out.println("Goodbye!");
                break;
            }
            if (opInput.isEmpty()){
                System.out.println("No operator entered. Try again");
                continue;
            }
            char op = opInput.charAt(0);

            double a = readDouble(sc, "enter the first number:");
            double b = readDouble(sc, " enter the second number:");

            Double result = null;
            switch(op){
                case '+':
                result = a + b;
                break;
                case '-':
                result = a - b;
                break;
                case '*':
                result = a * b;
                break;
                case '/':
                if (b==0){
                    System.out.println("Error: Cannot divide by zero.try again.");
                }else{
                    result = a/b;
                }
                break;
                default:
                System.out.println("Unknown operator: "+ op +"(use +, -, *, /)");
            }
            if (result != null){
                System.out.printf("Result: %.6f%n",result);
            }
        
        }
        sc.close();

    }

    private static double readDouble(Scanner sc, String promt){
        while(true){
            System.out.println(promt);
            String line =sc.nextLine().trim();
            try{
                return Double.parseDouble(line);            
            }catch(NumberFormatException e){
            System.out.println("Invalid number. Please enter digits like 12, -3.5, or 0.25");
         }

    

    }

}
}