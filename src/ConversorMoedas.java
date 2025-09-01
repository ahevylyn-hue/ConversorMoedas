import java.security.PublicKey;
import java.util.Scanner;


public class ConversorMoedas {
    private String moedaOrigem;
    private String moedaDestino;
    private Double valorCotacaoOrigem;
    private Double valorCotacaoDestino;


    public void ObterDados() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a moeda de origem: ");
        moedaOrigem = scanner.nextLine();

        System.out.println("Digite sua moeda de destino: ");
        moedaDestino = scanner.nextLine();

        System.out.println("Qual o valor de 1 " + moedaOrigem + " em " + moedaDestino + "?");
        valorCotacaoOrigem = scanner.nextDouble();

    }

    public void efetuarCambio(){
        valorCotacaoDestino = 1 / valorCotacaoOrigem;


    }


}
