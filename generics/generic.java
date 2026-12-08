/* public class generic{
    public static void main(String[] args) {
       
        Box box = new Box(123);
        Integer value = (Integer) box.getValue();
        String value2 = (String) box.getValue(); error avuga `Integer` can't be cast to `String` because the object is containing the integer. 
        System.out.println(value);
    }
}

 class Box {
    private Object value;

    public Box(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }
} */

public class generic{ 
    public static void main(String[] args) {
       
        Box<Integer> box = new Box<>(123);
        int value = box.getValue();
        System.out.println(value);
        
        Box<String> box2 = new Box<>("Hello World");
        String value2 = box2.getValue();
        System.out.println(value2);
    }
}

 class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

/* 
    T: Type
    E : Element
    K : Key 
    V : Value
    N : Number
*/

