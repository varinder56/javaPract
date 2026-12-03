public class enumDemo {
    enum OP {
        ADD, SUBTRACT, MULTIPLY, DIVIDE;

        public <T extends java.lang.Number> double cal(T a, T b) {
           return  switch (this) {
                case ADD -> a.doubleValue() + b.doubleValue();
                case SUBTRACT -> a.doubleValue() - b.doubleValue();
                case MULTIPLY -> a.doubleValue() * b.doubleValue();
                case DIVIDE -> a.doubleValue() / b.doubleValue();
                    
            };
        }
    }

    public static void main(String[] args) {
        System.out.println(OP.ADD.cal(5.0, 3.0));
        System.out.println(OP.SUBTRACT.cal(5.0, 3.0));
        System.out.println(OP.MULTIPLY.cal(5.0, 3.0));
        System.out.println(OP.DIVIDE.cal(5.0, 3.0));
    }
}