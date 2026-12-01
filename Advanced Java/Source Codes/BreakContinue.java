public class BreakContinue {

  public static void main(String[] args) {
    for (int i = 0; i < 100000; i++) {
      if (i == 2) {
        continue; // skip
      }
      System.out.println("Checking at " + i + " floor");
      if (i == 5) {
        System.out.println("Found 5");
        break;
      }
    }
  }
}
