package br.com.projeto_avaliacao.ctr;

import java.sql.ResultSet;
import br.com.projeto_avaliacao.dto.ClienteDTO;
import br.com.projeto_avaliacao.dao.ClienteDAO;
import br.com.projeto_avaliacao.dao.ConexaoDAO;


public class ClienteCTR {
    ClienteDAO clienteDAO = new ClienteDAO();
    
    public ClienteCTR()
    {
        
    }
    
    public String inserirCliente(ClienteDTO clienteDTO)
    {
        try
        {
            //Chama o método da classe DAO aguardando uma resposta (true or false)
            if(clienteDAO.inserirCliente(clienteDTO))
            {
                return "Cliente cadastrado com sucesso!!";
            }
            else
                return "Cliente NÃO cadastrado!";
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Cliente NÃO cadastrado!";
        }
    }
    
    public ResultSet consultarCliente(ClienteDTO clienteDTO, int ocpcao)
    {
        ResultSet rs = null;
        rs = clienteDAO.consultarCliente(clienteDTO, ocpcao);
        return rs;
                
    }
    
    public String alterarCliente(ClienteDTO clienteDTO)
    {
        try
        {
            //Chama o método da classe DAO aguardando uma resposta (true or false)
            if(clienteDAO.alterarCliente(clienteDTO))
            {
                return "Cliente alterado com sucesso!!";
            }
            else
                return "Cliente NÃO alterado!";
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Cliente NÃO alterado!";
        }
    }
    
    public String excluirCliente(ClienteDTO clienteDTO)
    {
        try
        {
            //Chama o método da classe DAO aguardando uma resposta (true or false)
            if(clienteDAO.excluirCliente(clienteDTO))
            {
                return "Cliente excluído com sucesso!!";
            }
            else
                return "Cliente NÃO excluído!";
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return "Cliente NÃO excluído!";
        }
    }
            
    public void CloseDB()
    {
        ConexaoDAO.CloseDB();
    }
}
