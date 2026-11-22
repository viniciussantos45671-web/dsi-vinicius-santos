package psv;

import java.sql.*;

/**
 * Cria o banco "estacionamento" e a tabela "carro" direto pelo Java,
 * no lugar do MySQL Command Line Client. Execute esta classe uma vez
 * (Shift+F6) antes de usar o resto do projeto.
 */
public class CriarBanco {

    public static void main(String[] args) {
        Connection con = null;
        try {
            Class.forName("com.mysql.jdbc.Driver").newInstance();

            //Conecta sem informar o banco, pois ele ainda não existe
            String url = "";
            url += "jdbc:mysql://127.0.0.1/?";
            url += "user=root&password=";

            con = DriverManager.getConnection(url);
            Statement st = con.createStatement();

            st.executeUpdate("create database if not exists estacionamento");
            System.out.println("Banco estacionamento pronto.");

            st.executeUpdate("use estacionamento");

            String sql = "create table if not exists carro(";
            sql += "placa char(7) not null primary key,";
            sql += "cor varchar(20),";
            sql += "descricao varchar(100)";
            sql += ")";
            st.executeUpdate(sql);
            System.out.println("Tabela carro pronta.");

            st.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            Conexao.fecharConexao(con);
        }
    }
}
