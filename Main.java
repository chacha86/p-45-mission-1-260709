public class Main {
    public static void main(String[] args) {
        int isFizz = 0;
        int isBuzz = 0;

        String fizz = "Fizz";
        String buzz = "Buzz";

        for (int i = 1; i < 101; i++) {
            isFizz = i % 3 == 0 ? 1 : 0;
            isBuzz = i % 5 == 0 ? 1 : 0;
            if ((isFizz | isBuzz) == 0) {
                System.out.println(i + "");
                continue;
            }
            System.out.println(fizz.repeat(isFizz) + buzz.repeat(isBuzz));

        }
    }
}
