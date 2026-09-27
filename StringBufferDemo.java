public class StringBufferDemo {

    public static void main(String[] args) {

        // 1. Initialize StringBuffer
        StringBuffer sb = new StringBuffer("Hello World");

        System.out.println("Initial String : " + sb);
        System.out.println("Initial Length : " + sb.length());
        System.out.println("Initial Capacity : " + sb.capacity());


        // 2. append()
        sb.append(" JAVA");
        System.out.println("\nAfter append() : " + sb);


        // 3. insert()
        sb.insert(6, "Beautiful ");
        System.out.println("After insert() : " + sb);


        // 4. replace()
        sb.replace(6, 16, "Amazing");
        System.out.println("After replace() : " + sb);


        // 5. delete()
        sb.delete(6, 14);
        System.out.println("After delete() : " + sb);


        // 6. reverse()
        sb.reverse();
        System.out.println("After reverse() : " + sb);

        // Reverse again to make the text readable
        sb.reverse();


        // 7. setCharAt()
        sb.setCharAt(0, 'h');
        System.out.println("After setCharAt() : " + sb);


        // 8. charAt()
        char ch = sb.charAt(1);
        System.out.println("\nCharacter at index 1 : " + ch);


        // 9. getChars()
        char[] chars = new char[5];

        sb.getChars(0, 5, chars, 0);

        System.out.print("After getChars() : ");
        for (char c : chars) {
            System.out.print(c);
        }
        System.out.println();


        // 10. substring()
        String part = sb.substring(0, 5);
        System.out.println("After substring() : " + part);
    }
}