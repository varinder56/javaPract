import java.util.List;
public class wildcard {
    public static void main(String[] args){
        System.out.println(sum(List.of(1, 2, 3, 4, 5)));
    }

    public static int sum(List<? extends java.lang.Number> list){
        int sum = 0;
        for(java.lang.Number n : list){
            sum += n.intValue();
        }
        return sum;
    }
    public static void printList(java.util.List<? super Integer> list){
            for(Object obj : list){
                System.out.println(obj);
            }
        }
    }
 
