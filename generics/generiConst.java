public class generiConst {
    public static void main(String[] args){
        Box box = new Box(123);
        box.displayValue();
    }
}

class Box {
    private Object value;

    public <T> Box(T value) {
        this.value = value;
    }

    public void displayValue() {
        System.out.println("Value: " + value);
    }
}

