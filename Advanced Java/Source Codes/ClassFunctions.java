public class ClassFunctions {

  private void log() {
    System.out.println("Working..");
  }

  private void sayHello(String name) {
    System.out.printf("Hello %s\n", name);
  }

  private long add(int a, int b) {
    long result = a + b;
    return result;
  }

  private double pi() {
    return 22 / (double) 7;
  }

  public static void main(String[] args) {
    ClassFunctions cf = new ClassFunctions();
    cf.sayHello("a");
    cf.sayHello("b");
    // System.out.println(cf.add(1, 4));
    int res = (int) cf.add(1, 4);
    // If a method is returning something, you have to either print it or store it.
    int a = 10;
    System.out.println(a * res);
    cf.log();
    System.out.println(cf.pi());
  }
}
