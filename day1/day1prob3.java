//q-3 - employee management system(diamond structure), ques - create a real-time employee notification system.
// * A= employee
// * b = email notification
// * c = sms notification 
// * d = manager
// both b&c inherit from A
package day1;

interface Employee {
    void notifyEmployee();

}
interface EmailNotification {
    default void notifyEmployee(){
        System.out.println("Notification sent via email");
    }
}
interface SmsNotification {
    default void notifyEmployee(){
        System.out.println("Notification sent via sms");
    }


}
public class day1prob3 {
    
}
