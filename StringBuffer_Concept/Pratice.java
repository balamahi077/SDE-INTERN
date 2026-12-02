package StringBuffer_Concept;

public class Pratice {
    
    public static void main(String[] args) {

        demoAppend();
        demoCapacity();
        demoDelete();
        demoInsert();
        demoReplace();
        demoReverse();
        demoSetCharat();                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                
    }

    public static void demoAppend()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Hello");

        System.out.println(sb);
    }

    public static void demoInsert()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.insert(1, 'a');

        System.out.println(sb);
    }

    public static void demoDelete()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.delete(1,2);
        System.out.println(sb);

    }

    public static void demoReplace()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.replace(1, 5, "Python");
        System.out.println(sb);
    }

    public static void demoReverse()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.reverse();
        System.out.println(sb);
    }

    public static void demoCapacity()
    {
        StringBuffer sb = new StringBuffer("Java");
        System.out.println(sb.capacity());
    }

    public static void demoSetCharat()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.setCharAt(0, 'B');
        System.out.println(sb);
    }
}
