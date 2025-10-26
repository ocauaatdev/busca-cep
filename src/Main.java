import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelos.Endereco;
import modelos.EnderecoViaCep;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        //Classe de aprendizagem para consumir API ViaCEP e salvar endereço em arquivo JSON

        Scanner scanner = new Scanner(System.in);
        String input = "";

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        while (!input.equalsIgnoreCase("sair")) {
            System.out.println("BUSCADOR DE ENDEREÇO \nDigite 'sair' para encerrar): ");
            input = scanner.nextLine().replace("-", "");

            if (input.equalsIgnoreCase("sair")) {
                break;
            }

            System.out.println("Digite o número do CEP (apenas números): ");
            int numero = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o nextInt()


            if (input.length() != 8) {
                System.out.println("CEP inválido! Digite um CEP com 8 caracteres.");
                continue;
            }

            String url = "https://viacep.com.br/ws/" + input + "/json/";
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                String json = response.body();
                System.out.println("JSON RESPONSE BODY: " + json);

                EnderecoViaCep enderecoViaCep = gson.fromJson(json, EnderecoViaCep.class);
                System.out.println(enderecoViaCep);

                Endereco endereco = new Endereco(enderecoViaCep);
                endereco.setNumero(numero);
                System.out.println("Endereço convertido: " + endereco);

                FileWriter escrita = new FileWriter("meu_endereco.json");
                escrita.write(gson.toJson(endereco));
                escrita.close();

            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            } catch (IOException | InterruptedException e) {
                System.out.println("Erro ao buscar o endereço: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }
    }
}