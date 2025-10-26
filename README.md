# 🏠 Buscador de Endereços (ViaCEP)

Aplicação Java desenvolvida com fins de aprendizado, que consome a API pública ViaCEP para buscar informações de endereço a partir de um CEP informado pelo usuário.  
Os dados retornados são exibidos no console e salvos em um arquivo `.json`.

## ⚙️ Tecnologias Utilizadas

- Java 17+
- Gson (para manipulação de JSON)
- HTTP Client (`java.net.http`)
- API ViaCEP

## 🧩 Funcionalidades

- Busca de endereço a partir de um CEP válido.
- Validação de formato (apenas 8 números).
- Tratamento de erros em requisições e conversões JSON.
- Salvamento automático dos dados em `meu_endereco.json`.

## 💻 Exemplo de Uso

- Digite algo (ou 'sair' para encerrar):
- 06727420
- Digite o número do CEP (apenas números):
- 12

## 📦 Arquivo salvo com sucesso!


Saída no arquivo JSON:

```json
{
  "cep": "06727420",
  "logradouro": "Rua Berlim",
  "bairro": "Colina (Caucaia do Alto)",
  "cidade": "Cotia",
  "estado": "SP",
  "numero": 12
}
```

## 🧠 Aprendizado

Durante o desenvolvimento, foram praticados:

- Consumo de API REST com HttpClient.

- Uso de Gson para serialização/desserialização de objetos.

- Tratamento de exceções e validação de entrada do usuário.

- Organização de código em camadas de serviço e modelo.