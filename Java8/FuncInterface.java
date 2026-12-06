

@FunctionalInterface
interface Parent{
     void say();
}

@FunctionalInterface 
interface child extends Parent{
    default void hi(){
        System.out.println("hi child");
    }
    
    static void yo(){
        System.out.println("static method inside interface");
    }
}

interface brother{
    default  void hi(){
        System.out.println("hi ");
    }
}

public  class FuncInterface implements child,brother{
    @Override 
    public void say(){
        System.out.println("say");
    }

    @Override
    public void hi(){
        System.out.println("My Implementation");
        child.super.hi();
        brother.super.hi();
    }

    public static void main(String a[])
    {   FuncInterface f = new FuncInterface();
        f.say();
        f.hi();
        child.yo();
        
    }
}