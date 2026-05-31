 @FunctionalInterface
    interface myInterface
    {
         void display();
    }
 public class LamdbaExpExample {
//     public static void main(String args[]) {
//         myInterface obj = new myInterface() {
//             public void display() {
//                 System.out.println("This is an example of object calling expression");
//             }
//         };
//         obj.display();
//     }
     public static void main(String args[]) {
         myInterface obj = () -> System.out.println("This is an example of lambda expression");
         obj.display();
     }
 }