public class MethodOverloading {

  private static int add(int a, int b) {
    System.out.println("Invoked a method that accepts int values");
    return a + b;
  }

  private static int add(int a, int b, int c) {
    System.out.println(
      "Invoked a method that accepts int values, with 3 params"
    );
    return a + b + c;
  }

  private static float add(float a, float b) {
    System.out.println("Invoked a method that accepts floating values");
    return a + b;
  }

  private static double add(double a, double b) {
    System.out.println("Invoked a method that accepts double values");
    return a + b;
  }

  private static char add(char a, char b) {
    System.out.println("Invoked a method that accepts char values");
    return (char) (a + b);
  }

  private static long add(long a, long b) {
    System.out.println("Invoked a method that accepts long values");
    return a + b;
  }

  public static void main(String[] args) {
    System.out.println("Method overloading");
    System.out.println(MethodOverloading.add('A', 'Z'));
    System.out.println(MethodOverloading.add(1, 7));
    System.out.println(MethodOverloading.add(1, 7, 9));
  }
}
