import java.util.Scanner;
public class Quadrado_perfeito {
    public static int quadrado(int numero){
    int resultado = numero * numero;
    return resultado;
}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um numero");
        int numero = scanner.nextInt();
        int resultado = quadrado(numero);
        System.out.print("Resultado:" + resultado);
scanner.close();
    }
}