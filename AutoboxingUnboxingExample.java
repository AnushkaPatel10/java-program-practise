public class AutoboxingUnboxingExample{
    public static void main(String[] args) {
        int num = 25;           // primitive int
        Integer obj = num;      // autoboxing (int → Integer)
        int newNum = obj;       // unboxing (Integer → int)

        System.out.println("Original int: " + num);
        System.out.println("After Autoboxing (Integer): " + obj);
        System.out.println("After Unboxing (int): " + newNum);
    }
}
