public class Main {
    private static void printFizzBuzz(int i) {
        if (i % 3 == 0 && i % 5 == 0)
            System.out.println("FizzBuzz");
        else if (i % 3 == 0)
            System.out.println("Fizz");
        else if (i % 5 == 0)
            System.out.println("Buzz");
        else
            System.out.println(i);
    }
    
    public static void main(String[] args) {
        for(int i = 1; i <= 100; i++) printFizzBuzz(i);
        
        int i = 1;
        while(i <= 100) printFizzBuzz(i++);
    }
}
