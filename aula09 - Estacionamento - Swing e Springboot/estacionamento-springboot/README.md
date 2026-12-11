# Estacionamento (Spring Boot + SQLite)

Conexao, CarroBean, CarroDAO e Teste são idênticos aos do tutorial em PDF (e ao projeto Swing).
O FrmCarro (Swing) foi substituído por CarroController + templates/index.html, porque uma tela
Swing não roda dentro de uma aplicação web. Cada método do controller repete o código do botão
correspondente do FrmCarro.

Requisitos: JDK 17+ e Maven (ou Apache NetBeans).
- Executar: `mvn spring-boot:run` (ou Executar Arquivo em EstacionamentoApplication.java) e abrir http://localhost:8080
- Gerar o jar: `mvn clean package` e `java -jar target/estacionamento-1.0.jar`
- O banco (estacionamento.db) é criado na pasta de execução.
