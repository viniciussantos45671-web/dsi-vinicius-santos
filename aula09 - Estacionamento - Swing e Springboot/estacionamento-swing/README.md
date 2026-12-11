# Estacionamento (Java Swing + SQLite)

Classes iguais às do tutorial em PDF: Conexao, CarroBean, CarroDAO, Teste e FrmCarro.
Única mudança funcional: o banco passou de MySQL para SQLite (arquivo estacionamento.db,
criado sozinho na primeira conexão, junto com a tabela carro).

Requisitos: JDK 17+ e Maven (ou Apache NetBeans).
- Executar: FrmCarro.java > Executar Arquivo (ou `mvn package` e `java -jar target/Estacionamento-1.0.jar`).
- Teste.java testa o DAO pelo console (descomente um bloco por vez).
