public class Main {
    public static void main(String[] args) {
        //sysout처럼 한번씩 출력하는게 아닌 메모리에 값을 모아서 한번에 출력하는 방법
            StringBuilder sb = new StringBuilder();

            //<100 으로 할시 99까지만 나와서 <=100 으로 해야 100까지 나옴
            for (int i = 1; i <=100; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    sb.append("FizzBuzz");
                } else if (i % 3 == 0) {
                    sb.append("Fizz");
                } else if (i % 5 == 0) {
                    sb.append("Buzz");
                } else {
                    sb.append(i);
                }
                //그양 입력시 줄바꿈이 안되어 \n 으로 줄바꿈
                sb.append("\n");
            }
            //메모리에 모아둔 값들을 한번에 출력
            //println은 줄바꿈인데 이건 한번에 출력이라 줄바꿈 이유가 없어서 print로 출력
            System.out.print(sb.toString());

    }
}