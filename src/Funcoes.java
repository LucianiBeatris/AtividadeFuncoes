import java.util.Scanner;

public class Funcoes {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String opcao = "";

        System.out.println("Informe o primeiro valor: ");
        int primeiroValor = scanner.nextInt();

        System.out.println("Informe o segundo valor: ");
        int segundoValor = scanner.nextInt();

        System.out.println("Informe a operação: ");
        opcao = scanner.next();

        int valorRetorno = realizarOperacoes(opcao, primeiroValor, segundoValor);
        realizarOperacoes("-", 10, 20);


    }

    public static int realizarOperacoes (String opcao,int primeiroValor, int segundoValor){

        int resultado = 0;

        if (opcao.equals("+")) {
            resultado = somarValores(primeiroValor, segundoValor);
        } else if (opcao.equals("-")) {
            resultado = subtrairValores(primeiroValor, segundoValor);
        } else if (opcao.equals("*")) {
            resultado = multiplicarValores(primeiroValor, segundoValor);
        } else if (opcao.equals("/")) {
            resultado = dividirValores(primeiroValor, segundoValor);
        }

        System.out.println("Resultado: " + resultado);
        return resultado;
    }

    public static int somarValores ( int primeiro, int segundo) {
        return primeiro + segundo;
    }
    public static int subtrairValores ( int primeiro, int segundo){
        return primeiro - segundo;
    }
    public static int multiplicarValores ( int primeiro, int segundo){
        return primeiro * segundo;
    }
    public static int dividirValores ( int primeiro, int segundo){
        return primeiro / segundo;}
}