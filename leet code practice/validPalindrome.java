
public class validPalindrome{
    public static void main(String args[]){
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("D:ID?"));
    }


    static boolean isPalindrome(String s) {
        // ArrayList<Character> raw = new ArrayList<>();
        // for(int i=0; i<s.length();i++)
        // {   
        //     char ch = Character.toLowerCase(s.charAt(i));
        //     if(ch >= 97 && ch <=122)
        //     {
        //       raw.add(ch);
        //     }
        //     else if(ch >= 48 && ch <=57)
        //     {
        //         raw.add(ch);
        //     }
        // }
        //System.out.println(raw);
        // for(int i=0 ; i <s.length()/2;i++)
        // {   
        //     char ch1 = Character.toLowerCase(s.charAt(i)); 
        //     char ch2 = Character.toLowerCase(s.charAt((s.length()-1)-i)); 
        //     if((ch1 >= 97 && ch1 <= 122) || (ch1 >= 48 && ch <=57))
        //     {
        //         return false;
        //     }
        // }
        // return true;

        int i=0;
        int j=s.length()-1;

        while(i<j)
        {  
            char ch1 = Character.toLowerCase(s.charAt(i)); 
            char ch2 = Character.toLowerCase(s.charAt(j));
            
            if(!((ch1 >= 97 && ch1 <= 122) || (ch1 >= 48 && ch1 <=57)))
            {  
              i++;
              continue;
            }
            if(!((ch2 >= 97 && ch2 <= 122) || (ch2 >= 48 && ch2 <=57)))
            {   
              j--;
              continue;
            }
            if(ch1 != ch2)
            {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}