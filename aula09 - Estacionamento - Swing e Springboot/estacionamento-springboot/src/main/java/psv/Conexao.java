package psv;

import java.sql.*;//Importação do pacote que contém a classe Connection

public class Conexao {//Nome da classe

    public static Connection abrirConexao() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC");
            String url = "";
            url += "jdbc:sqlite:estacionamento.db";

            con = DriverManager.getConnection(url);
            criarTabela(con);
            System.out.println("Conexão aberta.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return con;
    }

    // No SQLite o banco é um arquivo: a tabela é criada aqui, na primeira conexão
    private static void criarTabela(Connection con) throws SQLException {
        String sql = "create table if not exists carro(";
        sql += "placa char(7) not null primary key,";
        sql += "cor varchar(20),";
        sql += "descricao varchar(100)";
        sql += ")";
        Statement st = con.createStatement();
        st.execute(sql);
        st.close();
    }

    public static void fecharConexao(Connection con) {
        try {
            con.close();
            System.out.println("Conexão fechada.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
