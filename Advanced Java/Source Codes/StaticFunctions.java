public class StaticFunctions {

  private static double PI = 22 / 7d;

  private static void log() {
    System.out.println("Working..");
  }

  private static void sayHello(String name) {
    System.out.printf("Hello %s\n", name);
  }

  private static long add(int a, int b) {
    long result = a + b;
    return result;
  }

  private static double pi() {
    return 22 / (double) 7;
  }

  public static void main(String[] args) {
    StaticFunctions.log();
    StaticFunctions.sayHello("a");
    System.out.println(StaticFunctions.add(2, 5));
    System.out.println(StaticFunctions.pi());
    System.out.println(StaticFunctions.PI);
  }
}
