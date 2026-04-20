// Java Program to declare variables of all primitive data types
// and print their default and assigned values

public class PrimitiveDataTypes {

    // Instance variables (get default values automatically)
    byte defaultByte;
    short defaultShort;
    int defaultInt;
    long defaultLong;
    float defaultFloat;
    double defaultDouble;
    char defaultChar;
    boolean defaultBoolean;

    public static void main(String[] args) {
        // Create an object to access default values
        PrimitiveDataTypes obj = new PrimitiveDataTypes();

        // Print default values
        System.out.println("----- Default Values -----");
        System.out.println("byte: " + obj.defaultByte);
        System.out.println("short: " + obj.defaultShort);
        System.out.println("int: " + obj.defaultInt);
        System.out.println("long: " + obj.defaultLong);
        System.out.println("float: " + obj.defaultFloat);
        System.out.println("double: " + obj.defaultDouble);
        System.out.println("char: '" + obj.defaultChar + "'");
        System.out.println("boolean: " + obj.defaultBoolean);

        // Assigned values (local variables must be initialized before use)
        byte assignedByte = 11;
        short assignedShort = 1000;
        int assignedInt = 100000;
        long assignedLong = 10000000000L;
        float assignedFloat = 12.34f;
        double assignedDouble = 123.456;
        char assignedChar = 'A';
        boolean assignedBoolean = true;

        // Print assigned values
        System.out.println("\n----- Assigned Values -----");
        System.out.println("byte: " + assignedByte);
        System.out.println("short: " + assignedShort);
        System.out.println("int: " + assignedInt);
        System.out.println("long: " + assignedLong);
        System.out.println("float: " + assignedFloat);
        System.out.println("double: " + assignedDouble);
        System.out.println("char: " + assignedChar);
        System.out.println("boolean: " + assignedBoolean);
    }
}
