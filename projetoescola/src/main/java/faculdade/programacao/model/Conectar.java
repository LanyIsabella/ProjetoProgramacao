package faculdade.programacao.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Conectar {
    // Cria método para conexao
    public static Connection conectar_banco(String nome_db, String user, String senha){ 
        
        Logger logger = LogManager.getLogger(Conectar.class.getName());
        Connection conexao = null;
        
        // Realiza a conexão
        try{
            conexao = DriverManager.getConnection("jdbc:postgresql://localhost:5432/"+ nome_db, user, senha);
            if(conexao != null){
                logger.info("Conexão estabelecida");
                
            } else {
                logger.error("Falha na conexão");
            }
        }catch(SQLException e){
            logger.error("Erro ao conectar: " + e.getMessage());

        }
        return conexao;
    }
}
