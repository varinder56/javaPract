
import java.util.Map;
import java.util.Stack;

public class validParenthesis {
    public static void main(String args[])
    {
        System.out.println(isValid("()"));
        System.out.println(isValid("()[]{}"));
        System.out.println(isValid("([)]"));
        System.out.println(isValid("([])"));
    }

    static boolean isValid(String s) {
        
        Stack<Character> stack = new Stack<>();
        Map<Character,Character> map = Map.of('(',')','{','}','[',']');

        for (int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(map.containsKey(ch))
            {
                stack.push(map.get(ch));
            }
            else
            {
                if(stack.isEmpty() || stack.pop()!=ch) return false;
            }
        }
        
        return stack.isEmpty();

    }

}
