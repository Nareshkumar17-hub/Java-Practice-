
import java.util.Scanner;
import java.util.Random;
class Main {
    public static void main(String[] args) { 
        Scanner number =  new Scanner(System.in) ; 

        Random Num = new Random() ;
        int coreNum = Num.nextInt(10) + 1 ;
        
        System.out.println("guess the number with in 10"); 
         int inputnum = number.nextInt();

        if(coreNum == inputnum) {
              System.out.println("way to goooo!!!"); 
        } else {
              System.out.println("try again"); 
             System.out.println("The correct number was: " + coreNum);
        }
        
    } 

    
}


// it is a simple number guessing game using java scanner and random function 
