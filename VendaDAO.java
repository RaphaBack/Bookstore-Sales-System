package br.com.projeto_avaliacao.dao;

import br.com.projeto_avaliacao.dto.ClienteDTO;
import br.com.projeto_avaliacao.dto.VendaDTO;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JTable;

public class VendaDAO {
    

    public VendaDAO(){
    }
    
    private ResultSet rs = null;
    //Manipular o banco de dados
    Statement stmt = null;
    Statement stmt1 = null;
    SimpleDateFormat date = new SimpleDateFormat ("dd/MM/yyyy");
    
    public boolean inserirVenda(VendaDTO vendaDTO, ClienteDTO clienteDTO, JTable livro){
        try{
            ConexaoDAO.ConnectDB();
       
            stmt = ConexaoDAO.con.createStatement();
            stmt1 = ConexaoDAO.con.createStatement();
            
            
            String comando1 = "Insert into Venda (dat_vend, val_vend, "
                    + "id_cli, id_fun) values ( "
                    + "to_date('" + date.format(vendaDTO.getDat_vend()) + "', 'DD/MM/YYYY'), "
                    + vendaDTO.getVal_vend() + ", "
                    + clienteDTO.getId_cli() + ","
                    + vendaDTO.getId_fun() + ")";
 
            stmt.execute(comando1.toUpperCase(), Statement.RETURN_GENERATED_KEYS);
            rs = stmt.getGeneratedKeys();
            rs.next();
            
            for(int cont=0; cont < livro.getRowCount(); cont++){
                String comando2 = "Insert into livro_venda (id_vend, id_livro, "
                        + "val_livro, qtd_livro) Values ( "
                        + rs.getInt("id_vend") + ", "
                        + livro.getValueAt(cont, 0) + ", "
                        + livro.getValueAt(cont, 3) + ", "
                        + livro.getValueAt(cont, 4) + "); ";
                
                stmt1.execute(comando2);
            }
            ConexaoDAO.con.commit();
            stmt.close();
            stmt1.close();
            rs.close();
            return true;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }
        finally{
            ConexaoDAO.CloseDB();
        }
    }
}
