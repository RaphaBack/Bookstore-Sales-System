package br.com.projeto_avaliacao.ctr;

import java.sql.ResultSet;
import br.com.projeto_avaliacao.dto.LivroDTO;
import br.com.projeto_avaliacao.dao.LivroDAO;
import br.com.projeto_avaliacao.dao.ConexaoDAO;

public class LivroCTR {
    LivroDAO livroDAO = new LivroDAO();
    
    public LivroCTR(){
        
    }
    
    public String inserirLivro(LivroDTO livroDTO)
    {
        try
        {
            if(livroDAO.inserirLivro(livroDTO)){
                return "Livro Cadastrado com Sucesso!!";
            }
            else{
                return "Livro NÃO cadastrado!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Livro não Cadastrado";
        }
    }
    
    public String alterarLivro(LivroDTO livroDTO)
    {
        try
        {
            if(livroDAO.alterarLivro(livroDTO)){
                return "Livro Alterado com Sucesso!!";
            }
            else{
                return "Livro NÃO alterado!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Livro não Alterado";
        }
    }
    
    public String excluirLivro(LivroDTO livroDTO)
    {
        try
        {
            if(livroDAO.excluirLivro(livroDTO)){
                return "Livro Excluído com Sucesso!!";
            }
            else{
                return "Livro NÃO excluído!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Livro não excluído";
        }
    }
    
    public ResultSet consultarLivro(LivroDTO livroDTO, int opcao)
    {
        ResultSet rs = null;
        rs = livroDAO.consultarLivro(livroDTO, opcao);
        return rs;
    }
    
    public void CloseDB(){
        ConexaoDAO.CloseDB();
    }
    
   
}
