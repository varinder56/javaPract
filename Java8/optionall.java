import java.util.NoSuchElementException;
import java.util.Optional;

public class optionall {
    public static void main(String[] args) {
        // if(getNameFromDB(0)!= null)
        // {
        //     System.out.println(getNameFromDB(0));
        // }
        //Here, if another developer came and printed the name without checking if it is null (because the method
        //  itself is not telling whether The method might give null or not. 

        
         getNameFromDB(0).ifPresent(x-> System.out.println(x));
         getNameFromDB(5).ifPresent(System.out::println); 
         //`.if present`, you can give the consumer inside to perform an action, and `.is present` only returns a boolean: `true` and `false`. 
         System.out.println(getNameFromDB(0).isPresent() ? getNameFromDB(5).get() : "N/A");

         System.out.println(getNameFromDB(0).orElse("N/A"));
         System.out.println(getNameFromDB(0).orElseGet(()->"N/A")); // This one needs a supplier. 
         //System.out.println(getNameFromDB(0).orElseThrow(()-> new NoSuchElementException())); // This one throws an exception. 
         System.out.println(getNameFromDB(0).orElseThrow(NoSuchElementException::new)); // This one throws an exception. 
    }

    // static String getNameFromDB(int id){
    //     //Retrieving name from DB 

    //   return  id == 0 ? null : "Varinder" ;//The method might return `null` if the name isn't present there. 
    // }

    static Optional<String> getNameFromDB(int id){
        //Retrieving name from DB 

        return Optional.ofNullable(id==0 ? null : "Varinder");
    }
}


/*
    Optional.of(value): Use only when you are 100% sure value is not null. If it is null, it fails fast with a NullPointerException.

    Optional.ofNullable(value): Use when value might be null. If value is null, it returns Optional.empty(); otherwise, it returns Optional.of(value).
*/