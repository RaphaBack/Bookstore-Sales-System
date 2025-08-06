package br.com.projeto_avaliacao.ctr;

import java.sql.ResultSet;
import br.com.projeto_avaliacao.dto.FuncionarioDTO;
import br.com.projeto_avaliacao.dao.ConexaoDAO;
import br.com.projeto_avaliacao.dao.FuncionarioDAO;

public class FuncionarioCTR {
    
    FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

    public FuncionarioCTR()
    {
        
    }
    
    public String inserirFuncionario(FuncionarioDTO funcionarioDTO)
    {
        try
        {
            if(funcionarioDAO.inserirFuncionario(funcionarioDTO))
            {
                return "Funcionário Cadastrado com sucesso!!";
            }
            else
            {
                return "Funcionário NÃO Cadastrado!!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Funcionário NÃO Cadastrado!!";
        }
    }
    
    public String alterarFuncionario(FuncionarioDTO funcionarioDTO)
    {
        try
        {
            if(funcionarioDAO.alterarFuncionario(funcionarioDTO))
            {
                return "Funcionário Alterado com sucesso!!";
            }
            else
            {
                return "Funcionário NÃO Alterado!!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Funcionário NÃO Alterado!!";
        }
    }
    
    public String excluirFuncionario(FuncionarioDTO funcionarioDTO)
    {
        try
        {
            if(funcionarioDAO.excluirFuncionario(funcionarioDTO))
            {
                return "Funcionário Excluído com sucesso!!";
            }
            else
            {
                return "Funcionário NÃO Excluído!!";
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Funcionário NÃO Excluído!!";
        }
    }
    
    public ResultSet consultarFuncionario(FuncionarioDTO funcionarioDTO, int opcao)
    {
        ResultSet rs = null;
        rs = funcionarioDAO.consultarFuncionario(funcionarioDTO, opcao);
        return rs;
    }
    
    public String  logarFuncionario(FuncionarioDTO funcionarioDTO)
    {
        return funcionarioDAO.logarFuncionario(funcionarioDTO);
    }
    
    public void CloseDB()
    {
        ConexaoDAO.CloseDB();
    }
    
   
    
    public boolean verificarExisteAdministrador() {
        return funcionarioDAO.existeAdministrador();
    }
    
    // ... (mantenha os outros métodos existentes no CTR)

}
