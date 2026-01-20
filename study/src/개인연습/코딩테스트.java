package 개인연습;

public class 코딩테스트 {
    public static void main(String[] args) {
        String[] answer = args;
        args = new String[]{"my_string"};
        for (int i = 0; i < args.length; i++) {
            args[i] = new StringBuilder(args[i]).reverse().toString();
        }
        System.out.println(args[answer.length]);

    }
}