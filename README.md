# QA Hybrid Automation – Java

Projeto de automação híbrida (API + UI + E2E) utilizando Java, JUnit 5, Selenium, RestAssured e Allure para documentação viva dos testes.

---

## 🎯 Objetivo

Demonstrar uma arquitetura de automação moderna separada por camadas:

- ✅ Testes de API
- ✅ Testes de UI
- ✅ Teste Híbrido (API + UI)
- ✅ Separação por suíte (profiles Maven)
- ✅ Documentação viva com Allure
- ✅ Estrutura pronta para CI/CD

---

## 🧱 Arquitetura

src/test/java
├── api
│ ├── client
│ └── tests
├── ui
│ ├── pages
│ └── tests
├── hybrid
│ └── tests
└── support

markdown
Copiar código

### 🔹 API
- RestAssured
- WireMock (mock do backend)
- Allure RestAssured (request/response documentado automaticamente)

### 🔹 UI
- Selenium
- Page Object Pattern
- Execução headless configurável

### 🔹 Hybrid
- Cria pedido via API
- Valida na interface
- Simula fluxo real de negócio

---

## 🚀 Como Executar

### ▶ Rodar todos os testes

```bash
mvn clean test
📊 Gerar relatório (Allure)
bash
Copiar código
allure serve target/allure-results
🧪 Execução por Suíte
API:

bash
Copiar código
mvn clean test -Papi
UI:

bash
Copiar código
mvn clean test -Pui
Hybrid:

bash
Copiar código
mvn clean test -Phybrid
📄 Documentação Viva
O relatório Allure funciona como uma documentação navegável dos testes:

Features organizadas

Steps detalhados

Evidências

Request/Response anexados

Classificação por severidade

🏗 Tecnologias
Java 17

Maven

JUnit 5

Selenium 4

RestAssured

WireMock

Allure Reports

📌 Diferenciais Técnicos
Separação por camadas

Estrutura preparada para CI

Teste híbrido representando fluxo real

Documentação automática dos endpoints testados

Arquitetura escalável

👩‍💻 Autor
Andressa Brito
QA Engineer | Quality Engineering | Automation