/**
 *            Class structure
 * +=====================================+
 * +-------------------------------------+
 * |        Class attributes(*)          |
 * +-------------------------------------+
 * +-------------------------------------+
 * |        Class functions(*)           |
 * +-------------------------------------+
 * +-------------------------------------+
 * |          Main method(1)             |
 * +-------------------------------------+
 * +=====================================+
 */

public class Methods {

  // Attributes
  private String a = "hello";
  private int b = 1;

  // Functions/Method
  private void sayHello() {
    System.out.println("Namsthe");
  }

  // Main method
  public static void main(String[] args) {
    System.out.println("User defined Attributes/Methods");
    // Key:Object creation
    // Classname object_name = new Classname(*);
    Methods m1 = new Methods();
    Methods m2 = new Methods();
    m1.a = "Hi";
    System.out.println(m1.a);
    System.out.println(m2.a);
    System.out.println(m1);
    System.out.println(m2);
    m1.sayHello();
  }
}
