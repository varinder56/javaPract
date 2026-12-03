public class bounded {
    public static void main(String[] args){
        Box<MyNumber> box = new Box<>(new MyNumber(5)); 
       // Not possible because it only implements the `Printable`, not extends the `MyNumber`.
       // Box<MyString> box2 = new Box<>(new MyString("Hello World")); 
    }
}

class Box<T extends Number & Printable>{
    public Box(T item) {
        item.print();
    }
}


interface Printable {
    void print();
}

class Number {
    int n;
    Number(int n) {
        this.n = n;
    }
}


class MyNumber extends Number implements Printable {
    MyNumber(int n) {
        super(n);
    }

    @Override 
    public void print() {
        System.out.println("Printing MyNumber: " + n);
    }

}

class MyString implements Printable {
    String s;
    MyString(String s) {
        this.s = s;
    }

    @Override
    public void print() {
        System.out.println("Printing MyString: " + s);
    }
}