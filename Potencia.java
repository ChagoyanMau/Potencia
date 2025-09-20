
    import java.util.Scanner;
public class Potencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(potencia(sc.nextInt(), sc.nextInt()));
    }
    static int potencia(int a, int b) {
        return b == 0 ? 1 : a * potencia(a, b - 1);
    }
}
