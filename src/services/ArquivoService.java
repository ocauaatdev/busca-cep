package services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelos.Endereco;

import java.io.FileWriter;
import java.io.IOException;

public class ArquivoService {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void salvarArquivo(Endereco endereco){
        try{
            FileWriter writer = new FileWriter("meu_endereco.json");
            writer.write(gson.toJson(endereco));
            writer.close();
        } catch (IOException e) {
            System.out.println("Ocorreu um erro ao salvar o arquivo: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
