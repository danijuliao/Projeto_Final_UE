import java.util.Scanner;
import urna.Urna;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Urna urna = new Urna();
        urna.carregarCandidatos();
        urna.iniciarVotacao(scanner);
        scanner.close();
    }
}