/**
 * @author Zubear Nassimi
 */
package ExceptionHandling;
import java.util.*;

public class IOInputMismatchException 
{
    public static void main(String[] args) 
    {
        try
        {
            Scanner input = new Scanner(System.in);
            int     anInteger;
            
            System.out.print("Enter an integer: ");
            anInteger = input.nextInt();
            System.out.println("You entered " + anInteger);
        }
        catch (InputMismatchException e)
        {
            System.out.println(e.toString());
            System.out.println("An exception was thrown");
        }
        System.out.println("Last line");
    }
}

/*

ArithmeticException             a / 0
InputMismatchException          input.nextInt()

*/
