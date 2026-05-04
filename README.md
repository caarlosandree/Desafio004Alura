# Desafio 004 - Exercícios da Carreira Java Alura

Este projeto contém exercícios práticos da carreira Java da Alura, focados no uso da biblioteca Gson para conversão de JSON em objetos Java utilizando Records.

## 📋 Descrição

O projeto explora conceitos-chave de manipulação de JSON em Java, incluindo:
- Instalação e configuração da biblioteca Gson
- Uso de Records Java para representação concisa de dados
- Desserialização de JSON para objetos Java
- Configurações flexíveis para lidar com campos ausentes ou adicionais
- Desserialização de objetos aninhados

## 🛠️ Tecnologias

- **Java** - Linguagem de programação
- **Gson 2.10.1** - Biblioteca para serialização/desserialização JSON
- **Gradle** - Sistema de build e gerenciamento de dependências
- **JUnit 5** - Framework de testes

## 📁 Estrutura do Projeto

```
src/main/java/br/com/api/
├── Main.java                 # Classe principal com menu interativo
├── model/
│   ├── Pessoa.java          # Record representando uma pessoa
│   ├── Editora.java         # Record representando uma editora
│   └── Livro.java           # Record representando um livro
└── exercicios/
    ├── Exercicio1.java      # Desserialização básica de JSON
    ├── Exercicio2.java      # Gson com configuração flexível
    └── Exercicio3.java      # Desserialização de objeto aninhado
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- Gradle (incluído no projeto via gradle wrapper)

### Executar via Gradle
```bash
./gradlew run
```

### Executar via IDE
Abra a classe `Main.java` e execute o método `main`.

## 📚 Exercícios

### Exercício 1: Desserialização Básica de JSON

**Objetivo:** Converter um JSON simples em um objeto Java usando Gson e Records.

**Implementação:**
- Criação do Record `Pessoa` com atributos: `nome`, `idade` e `cidade`
- Uso básico da classe `Gson` para desserialização
- Exemplo de JSON convertido:
```json
{
    "nome": "Carlos",
    "idade": 30,
    "cidade": "São Paulo"
}
```

### Exercício 2: Gson com Configuração Flexível

**Objetivo:** Permitir conversão de JSON mesmo com campos ausentes ou adicionais.

**Implementação:**
- Uso de `GsonBuilder` com configuração `.setLenient()`
- Tratamento de campos ausentes (retornam `null`)
- Ignoração de campos adicionais não mapeados no Record
- Exemplo de JSON com campo adicional:
```json
{
    "nome": "Ana",
    "idade": 25,
    "profissao": "Desenvolvedora"
}
```

### Exercício 3: Desserialização de Objeto Aninhado

**Objetivo:** Converter JSON com estrutura aninhada em objetos Java compostos.

**Implementação:**
- Criação do Record `Editora` com atributos: `nome` e `cidade`
- Criação do Record `Livro` com atributos: `titulo`, `autor` e `editora`
- Desserialização automática de objetos aninhados
- Exemplo de JSON aninhado:
```json
{
    "titulo": "O Senhor dos Anéis",
    "autor": "J.R.R. Tolkien",
    "editora": {
        "nome": "HarperCollins",
        "cidade": "Londres"
    }
}
```

## 🎮 Menu Interativo

O projeto possui um menu interativo para facilitar a execução dos exercícios:

```
=== Menu de Exercícios ===
1 - Exercício 1: Desserialização básica de JSON
2 - Exercício 2: Gson com configuração flexível
3 - Exercício 3: Desserialização de objeto aninhado
0 - Sair
```

## 📦 Dependências

```kotlin
dependencies {
    implementation("com.google.code.gson:gson:2.10.1")
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
```

## 🎓 Conceitos Aprendidos

1. **Records Java**: Forma concisa de criar classes imutáveis para transporte de dados
2. **Gson**: Biblioteca poderosa para conversão entre JSON e objetos Java
3. **Desserialização**: Processo de converter JSON em objetos Java
4. **Configurações Flexíveis**: Uso de `GsonBuilder` para personalizar comportamento
5. **Objetos Aninhados**: Tratamento de estruturas JSON complexas com objetos compostos

## 📝 Autores

Desenvolvido como parte da carreira Java da Alura.

## 📄 Licença

Este projeto foi criado para fins educacionais.
