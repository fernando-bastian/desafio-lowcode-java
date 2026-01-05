# Análise de Crédito — Desafio Técnico Low-Code Java

## 1. Descrição do Projeto
Aplicação Java para análise de crédito a partir de um arquivo CSV.  
Para cada cliente, o sistema aplica políticas de crédito em ordem de prioridade e gera um CSV de saída com o resultado da análise.

---

## 2. Funcionalidades Implementadas

- Leitura automática do arquivo CSV de clientes
- Aplicação sequencial das políticas de crédito:

  1. **politica_1** — Inadimplência ativa → **REPROVADO**
  2. **politica_2** — Score < 500 → **REPROVADO**
  3. **politica_3** — Renda < 1500 → **REPROVADO**
  4. **politica_4** — Relacionamento < 6 meses → **REPROVADO**
  5. **politica_5** — Aprovação padrão → **APROVADO**

- Geração de arquivo CSV com:
  ```
  id;Nome;Resultado;PoliticaAplicada;Motivo
  ```

---

## 3. Tecnologias Utilizadas

- **Linguagem: Java**
- **Versão utilizada: OpenJDK 22**

---

## 4. Estrutura do Projeto

```text
desafio-lowcode-java/
├── src/
│   ├── model/
│   │   ├── Cliente.java
│   │   └── ResultadoAnalise.java
│   ├── service/
│   │   └── AnalisadorCredito.java
│   ├── util/
│   │   └── ProcessadorCSV.java
│   └── Main.java
├── test/
│   ├── testes.java
├── data/
│   └── clientes_analise.csv
├── output/
│   └── resultado.csv   (gerado na execução)
└── README.md
```

**Responsabilidades**

- `model` -> classes de dados  
- `service` -> regras de negócio  
- `util` -> utilidades CSV  
- `test` -> testes automatizados  
- `Main` -> execução do sistema  

---

## 5. Como executar o projeto localmente

### Requisitos
- Java JDK 22
- Terminal / PowerShell
- Arquivo CSV em `data/clientes_analise.csv`

---

### 5.1 Compilação

Execute na raiz do projeto:

```bash
javac src\model\*.java src\service\*.java src\util\*.java src\Main.java
```

---

### 5.2 Execução

```bash
java -cp src Main
```

Saída esperada no terminal:

```text
Arquivo gerado: output/resultado.csv
```

O arquivo será criado em:

```
output/resultado.csv
```

Formato:

```text
id;Nome;Resultado;PoliticaAplicada;Motivo
```

---

## 6. Testes Automatizados

### 6.1 Teste das Políticas de Crédito

Arquivo:

```
test/testes.java
```

Compile na raiz do projeto:

```
javac -cp src test\testes.java
```

Executar:

```bash
java -cp src;test testes
```

Cada política é validada individualmente.

---

## 7. Formato do Arquivo de Entrada

Arquivo:

data/clientes_analise.csv

Formato:

```
id,Nome,Idade,Renda,MesesRelacionamento,Score,Inadimplente
```

## 8. Formato do Arquivo de Saída

Arquivo gerado:

output/resultado.csv

Formato:

```
id;Nome;Resultado;PoliticaAplicada;Motivo
```

Separador ; compatível com Excel PT-BR.

## 9. Decisões Técnicas

- Separação por camadas para legibilidade
- Políticas avaliadas em ordem de prioridade
- CSV de entrada e saída separados
- Uso de `;` por compatibilidade com Excel PT-BR
- UTF-8 com BOM para acentuação correta
- Testes automatizados cobrindo regras de negócio