
@FunctionalInterface 
 interface A {

    void hi();
    
}

// class Yo implements A{
//     @Override 
//    public void hi(){
//         System.out.println();
//     }
// }

public class FuncInterLanbda {
    public static void main(String[] args) {
        // Yo yo = new Yo();
        // yo.hi();

        A a = () ->{
            System.out.println("we dont need any other class for its implememtaton anddd dont need to inherit in main , we can directly in main provide implemntation");
        };

        a.hi();
    }
}