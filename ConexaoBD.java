import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoBD {
	private String Servidor = "localhost";
	private String Porta = "3306";
	private String Usuario = "root";
	private String Senha = "root";
	private String Database = "Ativ5_Prog2_2025";
	
	private Statement Comando = null;
	
	public boolean ConectaBD(){
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("Não há MySQL Instalado!");
			return false;
		}
		
		String URL = "jdbc:mysql://" + Servidor + ":" + Porta + "/" + Database;
		
		Connection conexao = null;
		try {
			conexao = DriverManager.getConnection(URL, Usuario, Senha);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Erro ao conectar com BD!");
			return false;
		}
		
		try {
			Comando = conexao.createStatement();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Erro ao utilizar BD!");
			return false;
		}
		
		return true;
	}
	
	public boolean ExecutaSQL(String SQL){
		try {
			Comando.execute(SQL);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("O comando não pode ser executado!");
			return false;
		}
		
		return true;
		
	}
	
	public ResultSet ExecutaConsulta(String SQL){
		
		ResultSet Resultado = null;
		
		try {
			Resultado = Comando.executeQuery(SQL);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("O comando não pode ser executado!!!!!");
		}
		return Resultado;
		
	}
	
	
}
