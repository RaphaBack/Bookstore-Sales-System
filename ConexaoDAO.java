package br.com.projeto_avaliacao.dao;

import java.sql.*;

public class ConexaoDAO
{
    public static Connection con = null;    //Criando um atributo do tipo Connection para guardar a conexão com o banco de dados.
    
    //Metodo construtor da classe.
    public ConexaoDAO()
    {
        
    }
    
    public static void ConnectDB()
    {
        try
        {
            //Dados para conectar com o banco de dados Postgres
            String dsn = "projeto_avaliacao";   //Nome do banco de dados(igual ao criado no Postgres)
            String user = "postgres";   //Nome do usuario utilizado para se conectar
            String senha = "postdba";   //Senha do usuario informado.
            
            DriverManager.deregisterDriver(new org.postgresql.Driver());
            
            String url = "jdbc:postgresql://localhost:5432/" + dsn;
            
            con = DriverManager.getConnection(url, user, senha);
            
            con.setAutoCommit(false);
            if(con == null)
            {
                System.out.println("Erro ao abrir o banco de dados!");
            }        
        }
        catch(Exception e)
        {
            System.out.println("Problema ao abrir a base de dados!!" + e.getMessage());
        }
    } 
   
    
    public static void CloseDB()
    {
        try
        {
          con.close();  
        }
        catch(Exception e)
        {
            System.out.println("Problema ao fechar a base de dados!!" + e.getMessage());
        }
    }
}
