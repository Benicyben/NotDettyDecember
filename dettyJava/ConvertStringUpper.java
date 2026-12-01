import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print ("Enter any word: ");
        String name = input.nextLine();
       convertStringUpper(name);  
     }


    static void convertStringUpper (String name) {
    
        String upperName = name.toUpperCase();
        
        System.out.println(upperName);   
    }


}








