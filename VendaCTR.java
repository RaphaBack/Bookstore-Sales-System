package br.com.projeto_avaliacao.ctr;

import br.com.projeto_avaliacao.dao.VendaDAO;
import br.com.projeto_avaliacao.dao.ConexaoDAO;
import br.com.projeto_avaliacao.dto.VendaDTO;
import br.com.projeto_avaliacao.dto.ClienteDTO;
import br.com.projeto_avaliacao.dto.FuncionarioDTO;
import javax.swing.JTable;

public class VendaCTR {
    VendaDAO vendaDAO = new VendaDAO();
    
    public VendaCTR()
    {
    }
    
    public String inserirVenda(VendaDTO vendaDTO, ClienteDTO clienteDTO, FuncionarioDTO funcionarioDTO, JTable livro)
    {
        try
        {
            if(vendaDAO.inserirVenda(vendaDTO, clienteDTO, livro))
            {
                return "Venda Cadastrada com sucesso!!";
            }
            else
            {
                return "Venda NÃO Cadastrada!";
            }
        }
        catch(Exception e)
        {
           System.out.println(e.getMessage());
           return "Venda NÃO Cadastrada!!";
        }
    }
    
    public void CloseDB()
    {
        ConexaoDAO.CloseDB();
    }
    
}
