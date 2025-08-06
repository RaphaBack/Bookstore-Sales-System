
package br.com.projeto_avaliacao.dao;

import java.sql.*;
import br.com.projeto_avaliacao.dto.LivroDTO;

public class LivroDAO {

    
    public LivroDAO(){
        
    }
    
    private ResultSet rs = null;
    private Statement stmt = null;
    
    public boolean inserirLivro(LivroDTO livroDTO){
        try
        {
            ConexaoDAO.ConnectDB();
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "Insert into livro (titulo_livro, isbn_livro, autor_livro, "
                    + "p_custo_livro, p_venda_livro) values ( "
                    + "'" + livroDTO.getTitulo_livro()+ "', "
                    + "'" + livroDTO.getIsbn_livro()+ "', "
                    + "'" + livroDTO.getAutor_livro()+ "', "
                    + livroDTO.getP_custo_livro()+ ", "
                    + livroDTO.getP_venda_livro()+ ") ";
            
            stmt.execute(comando.toUpperCase());
            ConexaoDAO.con.commit();
            stmt.close();
            return true;
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return false;
        }
        finally
        {
            ConexaoDAO.CloseDB();
        }
    }
    
    public boolean alterarLivro(LivroDTO livroDTO)
    {
        try
        {
            ConexaoDAO.ConnectDB();
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "Update livro set "
                    + "titulo_livro = '" + livroDTO.getTitulo_livro()+ "', "
                    + "isbn_livro = '" + livroDTO.getIsbn_livro()+ "', "
                    + "autor_livro = '" + livroDTO.getAutor_livro() + "', "
                    + "p_custo_livro = " + livroDTO.getP_custo_livro()+ ", "
                    + "p_venda_livro = " + livroDTO.getP_venda_livro()+ " "
                    + "where id_livro = " + livroDTO.getId_livro();
            
            stmt.execute(comando.toUpperCase());
            ConexaoDAO.con.commit();
            stmt.close();
            return true;
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return false;
        }
        finally
        {
            ConexaoDAO.CloseDB();
        }
    } 
    
    public boolean excluirLivro(LivroDTO livroDTO)
    {
        try{
            ConexaoDAO.ConnectDB();
            stmt = ConexaoDAO.con.createStatement();
            
            String comando = "Delete from livro where id_livro = " + livroDTO.getId_livro();
            
            stmt.execute(comando);
            ConexaoDAO.con.commit();
            stmt.close();
            return true;
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return false;
        }
        finally
        {
            ConexaoDAO.CloseDB();
        }
    }
   
    public ResultSet consultarLivro(LivroDTO livroDTO, int opcao)
    {
        try
        {
            ConexaoDAO.ConnectDB();
            stmt = ConexaoDAO.con.createStatement();
            String comando = "";
            
            switch(opcao)
            {
                case 1:
                    comando = "Select p.* "+
                              "from livro p "+
                              "where p.titulo_livro ilike '" + livroDTO.getTitulo_livro()+ "%' " +
                              "order by p.titulo_livro";
                break;
                case 2:
                    comando = "SELECT * FROM livro "
                            + "WHERE id_livro = '" + livroDTO.getId_livro() + "'";
                break;
            }
            
            rs = stmt.executeQuery(comando.toUpperCase());
            return rs;
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return rs;
        }    
    }
}
