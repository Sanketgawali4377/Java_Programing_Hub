/*Q3. Multiple catch blocks (medium)
Create this array: `String[] arr = {"10", "0", "abc", null};`
Take an index from the user, convert that element to an integer and print `100 / number`.

* Show separate messages for an invalid index, an invalid number and division by zero.
* Add a general `catch (Exception e)` in the correct position.
* Test with indexes `0`, `1`, `2`, `3` and `10`. suggest name for file */

package core_java.exception_handeling;

import java.util.Scanner;

public class MultipleCatchDemo {

    public static void main(String[] args) {


        String[] arr = {"10","0","abc",null};
        
        Scanner sc = new Scanner(System.in);

        try{
            System.out.print("Enter Index :");

            int index = sc.nextInt();

                int number = Integer.parseInt(arr[index]);
                System.out.println(100/number);
        
        }
        
        catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid index: enter 0 to 3");

        }
        catch (NumberFormatException e) {

            System.out.println("Invalid number at this index");

        }
        catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero");

        }
        catch (Exception e) {

            System.out.println("Something went wrong");
        }

        sc.close();

    } 
}
