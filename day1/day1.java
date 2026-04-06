package day1;
//diamond problem
//java does not support multiple inheritances with classed, so this topic is usually demonstrated using interfaces
// question : a smart home system has device a & device b, both the system have some operation that is turnon, sol - smart device implements both method/interfaces

interface DeviceA {
    default void turnOn() {
        System.out.println("Device A is on");
    }
}
interface DeviceB {
    default void turnOn() {
        System.out.println("Device B is on");
    }
}
class SmartDevice implements DeviceA,DeviceB {
    public void turnOn() {
        DeviceA.super.turnOn();
        DeviceB.super.turnOn();

    }
}
public class day1 {
    public static void main(String[] args) {
        SmartDevice op=new SmartDevice();
        op.turnOn();
    }
    
}
