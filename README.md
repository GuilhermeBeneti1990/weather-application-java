# Weather Application (Java)

Aplicação de linha de comando que consulta o clima atual de uma cidade usando a [WeatherAPI](https://www.weatherapi.com/).

## Pré-requisitos

- [JDK 11 ou superior](https://adoptium.net/) instalado
- Conexão com a internet
- Chave de API gratuita da WeatherAPI

Verifique se o Java está instalado:

```bash
java -version
javac -version
```

## Estrutura do projeto

```
weather-application-java/
├── WeatherApplication.java   # Código-fonte da aplicação
├── api-key.txt               # Sua chave da WeatherAPI (não compartilhe)
├── lib/
│   └── json-20230618.jar     # Biblioteca org.json para parse do JSON
└── README.md
```

## Configuração da API key

1. Crie uma conta em [weatherapi.com](https://www.weatherapi.com/signup.aspx).
2. Copie sua API key no painel da conta.
3. Abra o arquivo `api-key.txt` na raiz do projeto e cole **apenas** a chave, sem espaços ou aspas:

```
sua-chave-aqui
```

> **Importante:** mantenha `api-key.txt` privado. Não publique sua chave em repositórios públicos.

## Compilar

Na raiz do projeto, execute:

```bash
javac -cp lib/json-20230618.jar WeatherApplication.java
```

O `-cp` (classpath) é necessário porque a aplicação usa a biblioteca `org.json`, que está em `lib/json-20230618.jar`.

## Executar

### macOS / Linux

```bash
java -cp .:lib/json-20230618.jar WeatherApplication
```

### Windows (CMD ou PowerShell)

```cmd
java -cp .;lib/json-20230618.jar WeatherApplication
```

## Uso

1. Inicie a aplicação com o comando acima.
2. Digite o nome da cidade quando solicitado (ex.: `São Paulo`, `London`, `New York`).
3. A aplicação exibirá temperatura, umidade, vento, pressão atmosférica e outras informações.

Exemplo de saída:

```
Digite o nome da cidade: São Paulo
Informações Metereológicas para Sao Paulo, Brazil
Data e Hora: 2026-06-17 16:00
Temperatura Atual: 22.0C
Sensação Térmica: 23.0C
Condição do Tempo: Partly cloudy
Umidade: 65%
Velocidade do vento: 12.0km/h
Pressão Atmosférica: 1013.0mb
```

## Solução de problemas

| Erro | Causa provável | Solução |
|------|----------------|---------|
| `package org.json does not exist` | JAR não incluído na compilação | Use `javac -cp lib/json-20230618.jar ...` |
| `API key is invalid or not provided` | Chave ausente ou URL incorreta | Verifique o conteúdo de `api-key.txt` |
| `Localização não encontrada` | Cidade inválida ou não reconhecida | Tente outro nome ou inclua país/estado |
| `api-key.txt` não encontrado | Arquivo ausente ou execução fora da raiz | Rode os comandos na pasta do projeto |

## Referências

- [WeatherAPI — Documentação](https://www.weatherapi.com/docs/)
- [org.json — Biblioteca Java](https://github.com/stleary/JSON-java)
