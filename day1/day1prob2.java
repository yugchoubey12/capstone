//payment gateway system an e-com website uses upi and card payment, both have process payment method.
//create a hybrid payment system that supports both 
package day1;
import java.util.*;

interface UPIPayment {
    default void processPayment(){
        System.out.println("Payment done using upi");
    }
}

interface CardPayment{
    default void processPayment(){
        System.out.println("Payment done using card");
    }
}
class HybridPaymentSystem implements UPIPayment,CardPayment {
    Scanner sc=new Scanner(System.in);
    public void processPayment() {
        System.out.println("Choose a Payment Mode");
        System.out.println("\nChoice 1 : UPI Payment");
        System.out.println("\nChoice 2 : Card Payment");
        System.out.println("\nChoice : ");
        int ch=sc.nextInt();
        if(ch==1){
            UPIPayment.super.processPayment();
        }
        else if(ch==2){
            CardPayment.super.processPayment();
        }
        
        
    }
}

public class day1prob2 {
    public static void main(String[] args) {
        HybridPaymentSystem op=new HybridPaymentSystem();
        
        op.processPayment();
    }
    
}
