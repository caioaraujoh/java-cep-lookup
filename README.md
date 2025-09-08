# Consulta CEP em Java

Projeto simples em Java que consome a API pública [ViaCEP](https://viacep.com.br/) para buscar informações de endereços a partir de um CEP informado pelo usuário.  
Além disso, o resultado é salvo em arquivo de texto.

## 🚀 Tecnologias utilizadas
- Java 11+
- HttpClient (Java nativo)
- Gson (para conversão JSON → Objeto)
- API ViaCEP

## 📂 Estrutura do projeto
- `Principal.java` → Classe principal que executa o programa.
- `ConsultaCep.java` → Responsável por consumir a API ViaCEP.
- `Endereco.java` → Classe modelo para mapear os dados do endereço.
- `GeradorDeArquivo.java` → Cria arquivos com os dados obtidos.
