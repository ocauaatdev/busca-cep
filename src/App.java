import modelos.Endereco;
import modelos.EnderecoViaCep;
import services.ArquivoService;
import services.ViaCepService;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        //Classe aprimorada utilizando arquitetura de serviços para consumir API ViaCEP e salvar endereço em arquivo JSON

        ViaCepService viaCepService = new ViaCepService();
        ArquivoService arquivoService = new ArquivoService();
        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (!input.equalsIgnoreCase("sair")) {
            System.out.println("Digite algo (ou 'sair' para encerrar): ");
            input = scanner.nextLine().replace("-", "");

            if (input.equalsIgnoreCase("sair")) {
                break;
            }else if (!input.matches("\\d{8}")) {
                System.out.println("CEP inválido! Digite apenas números (8 dígitos).");
                continue;
            }

            System.out.println("Digite o número do CEP (apenas números): ");
            int numero = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o nextInt()

            try{
                EnderecoViaCep enderecoViaCep = viaCepService.buscarEndereco(input);
                Endereco endereco = new Endereco(enderecoViaCep);
                endereco.setNumero(numero);

                arquivoService.salvarArquivo(endereco);
                System.out.println("Arquivo salvo com sucesso!");
            } catch (Exception e) {
                System.out.println("Erro ao buscar endereço ou salvar arquivo: " + e.getMessage());
                throw new RuntimeException(e);
            }

        }
    }
}
