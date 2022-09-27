package ch.zhaw.ads;

public class KgvServer implements CommandExecutor {
    public int kgv(int a, int b) {
        int absolute = Math.abs(a*b);
         return absolute / ggt(a, b);
    }

    private int ggt(int a, int b){
        int c;
        if (a == 0) return b;
        while (b != 0) {
            c = a % b;
            a = b;
            b = c;
             }
        return a;
    }

    @Override
    public String execute(String command) {
        String[] numbers = command.split("[ ,]+");
        int a = Integer.parseInt(numbers[0]);
        int b = Integer.parseInt(numbers[1]);
        return Integer.toString(kgv(a,b));
    }
}