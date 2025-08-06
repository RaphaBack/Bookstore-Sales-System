package br.com.projeto_avaliacao.view;

import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import br.com.projeto_avaliacao.dto.VendaDTO;
import br.com.projeto_avaliacao.ctr.VendaCTR;
import br.com.projeto_avaliacao.dto.LivroDTO;
import br.com.projeto_avaliacao.ctr.LivroCTR;
import br.com.projeto_avaliacao.dto.ClienteDTO;
import br.com.projeto_avaliacao.ctr.ClienteCTR;
import br.com.projeto_avaliacao.ctr.FuncionarioCTR;
import br.com.projeto_avaliacao.dto.FuncionarioDTO;

import java.util.Date;



public class VendaVIEW extends javax.swing.JInternalFrame {

    VendaCTR vendaCTR = new VendaCTR();
    VendaDTO vendaDTO = new VendaDTO();
    LivroCTR livroCTR = new LivroCTR();
    LivroDTO livroDTO = new LivroDTO();
    ClienteDTO clienteDTO = new ClienteDTO();
    ClienteCTR clienteCTR = new ClienteCTR();
    FuncionarioCTR funcionarioCTR = new FuncionarioCTR();
    FuncionarioDTO funcionarioDTO = new FuncionarioDTO();
    
    ResultSet rs;
    DefaultTableModel modelo_jtl_consultar_cli, modelo_jtl_consultar_livro, modelo_jtl_consultar_livro_selecionado, modelo_jtl_consultar_fun;

    public void setPosicao(){
        Dimension d = this.getDesktopPane().getSize();
        this.setLocation((d.width - this.getSize().width) / 2, (d.height - this.getSize().height) / 2);
    }
    
    private void gravar(){
        try{
            vendaDTO.setDat_vend(new Date());
            vendaDTO.setVal_vend(Double.parseDouble(TotalVenda.getText()));
            
            clienteDTO.setId_cli(Integer.parseInt(String.valueOf(
                jtl_consultar_cli.getValueAt(jtl_consultar_cli.getSelectedRow(), 0))));
            
            int linhaSelecionadaFun = jtl_consultar_fun.getSelectedRow();
            if(linhaSelecionadaFun < 0)
            {
               JOptionPane.showMessageDialog(null, "Erro: Nenhum vendedor selecionado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
            int idFuncionario = Integer.parseInt(String.valueOf(jtl_consultar_fun.getValueAt(linhaSelecionadaFun, 0)));
            vendaDTO.setId_fun(idFuncionario);
            
            JOptionPane.showMessageDialog(null, 
                    vendaCTR.inserirVenda(vendaDTO, clienteDTO, funcionarioDTO, jtl_consultar_livro_selecionado)    
            );
            
            limpaCampos();
            liberaCampos(false);
            liberaBotoes(true, false, false, true);
        }
        catch(Exception e){
            System.out.println("Erro ao gravar" + e.getMessage());
        }
    }
    
    private void preencheTabelaCliente(String nome_cli){
        try{
            modelo_jtl_consultar_cli.setNumRows(0);
            clienteDTO.setNome_cli(nome_cli);
            rs = clienteCTR.consultarCliente(clienteDTO, 1);
            while(rs.next()){
                modelo_jtl_consultar_cli.addRow(new Object[]{
                    rs.getString("id_cli"),
                    rs.getString("nome_cli"),
                });
            }
            }catch(Exception erTab){
                System.out.println("Erro SQL: " +erTab);
            
        }finally{
            clienteCTR.CloseDB();
        }
    }
    
    private void preencheTabelaLivro(String titulo_livro){
        try{
            modelo_jtl_consultar_livro.setNumRows(0);
            livroDTO.setTitulo_livro(titulo_livro);
            rs = livroCTR.consultarLivro(livroDTO, 1);
            while(rs.next()){
                modelo_jtl_consultar_livro.addRow(new Object[]{
                    rs.getString("id_livro"),
                    rs.getString("titulo_livro"),
                    rs.getString("autor_livro"),
                    rs.getDouble("p_venda_livro")
                });
            }
        }
        catch(Exception e){
            System.out.println("Erro preencheTabelaLivro: " + e.getMessage());
        }
        finally{
            livroCTR.CloseDB();
        }
    }
    
    private void preencheTabelaFuncionario(String nome_fun){
        try{
            modelo_jtl_consultar_fun.setNumRows(0);       
            funcionarioDTO.setNome_fun(nome_fun);
            
            rs = funcionarioCTR.consultarFuncionario(funcionarioDTO, 3); 
            
            while(rs.next()){
                modelo_jtl_consultar_fun.addRow(new Object[]{
                    rs.getString("id_fun"),
                    rs.getString("nome_fun")
                });
            }
        } catch(Exception e) {
                  System.out.println("Erro SQL ao preencher tabela de funcionários: ");
                  e.printStackTrace(); 
        } finally {
        }
    }
    
    private void calculaTotalVenda(){
        try{
            double total = 0;
            for(int cont=0; cont<jtl_consultar_livro_selecionado.getRowCount(); cont++){
                total += (Double.parseDouble(String.valueOf(
                            jtl_consultar_livro_selecionado.getValueAt(cont, 3))) *
                            Integer.parseInt(String.valueOf(
                            jtl_consultar_livro_selecionado.getValueAt(cont, 4))));
            }
            TotalVenda.setText(String.valueOf(total));
        }catch (Exception erTab){
            System.out.println("Erro SQL: " + erTab);
        }
    }
    

    private void adicionaLivroSelecionado(int id_livro, String titulo_livro, String autor_livro, double p_venda_livro){
        try{
            modelo_jtl_consultar_livro_selecionado.addRow(new Object[]{
               id_livro, 
               titulo_livro, 
               autor_livro,
               p_venda_livro,
         
            });
        }
        catch(Exception erTab){
            System.out.println("Erro SQL: " + erTab);
        }
    }
    
    private void removeLivroSelecionado(int linha_selecionada){
        try{
            if(linha_selecionada >= 0){
                modelo_jtl_consultar_livro_selecionado.removeRow(linha_selecionada);
                calculaTotalVenda();
            }
        }
        catch (Exception erTab){
            System.out.println("Erro SQL: " + erTab);
        }
    }
    
    private void liberaCampos(boolean a){
        pesquisa_nome_fun.setEnabled(a);
        btnPesquisarFun.setEnabled(a);
        jtl_consultar_fun.setEnabled(a);        
        pesquisa_nome_cli.setEnabled(a);
        btnPesquisarCli.setEnabled(a);
        jtl_consultar_cli.setEnabled(a);
        pesquisa_titulo_livro.setEnabled(a);
        btnPesquisarLivro.setEnabled(a);
        jtl_consultar_livro.setEnabled(a);
        btnLivroAdd.setEnabled(a);
        btnLivroRem.setEnabled(a);
        jtl_consultar_livro_selecionado.setEnabled(a);
        TotalVenda.setText("0.00");
    }
    
 
    private void limpaCampos(){
        pesquisa_nome_fun.setText("");
        modelo_jtl_consultar_fun.setNumRows(0);
        pesquisa_nome_cli.setText("");
        modelo_jtl_consultar_cli.setNumRows(0);
        pesquisa_titulo_livro.setText("");
        modelo_jtl_consultar_livro.setNumRows(0);
        modelo_jtl_consultar_livro_selecionado.setNumRows(0);      
    }
    

    private void liberaBotoes(boolean a, boolean b, boolean c, boolean d){
        btnNovo.setEnabled(a);
        btnSalvar.setEnabled(b);
        btnCancelar.setEnabled(c);
        btnSair.setEnabled(d);
    }
    
    private boolean verificaPreenchimento(){
        if(jtl_consultar_cli.getSelectedRowCount() <= 0){
            JOptionPane.showMessageDialog(null, "Deve ser selecionado um Cliente");
            jtl_consultar_cli.requestFocus();
            return false;
        }
        else if (jtl_consultar_fun.getSelectedRowCount() <= 0) {
            JOptionPane.showMessageDialog(null, "Deve ser selecionado um Vendedor");
            jtl_consultar_fun.requestFocus();
            return false;
        }
        else{
            if(jtl_consultar_livro_selecionado.getSelectedRowCount() <= 0){
                JOptionPane.showMessageDialog(null, "É necessário adicionar pelo menos um livro no pedido");
                jtl_consultar_livro_selecionado.requestFocus();
                return false;
            }
            else{
                int verifica = 0;
                for(int cont=0; cont<jtl_consultar_livro_selecionado.getRowCount(); cont++){
                    if(String.valueOf(jtl_consultar_livro_selecionado.getValueAt(
                    cont, 3)).equalsIgnoreCase("null")){
                        verifica++;
                    }
                }
                if(verifica > 0){
                JOptionPane.showMessageDialog(null, 
                        "A quantidade de cada livro a ser vendido deve ser informado");
                        jtl_consultar_livro_selecionado.requestFocus();
                        return false;
                }
                else{
                    return true;
                }
            }
        }
    }
    

    public VendaVIEW() {
        initComponents();
        liberaCampos(false);
        liberaBotoes(true, false, false, true);
        modelo_jtl_consultar_cli = (DefaultTableModel) jtl_consultar_cli.getModel();
        modelo_jtl_consultar_livro = (DefaultTableModel) jtl_consultar_livro.getModel();
        modelo_jtl_consultar_livro_selecionado = (DefaultTableModel) jtl_consultar_livro_selecionado.getModel();
        modelo_jtl_consultar_fun = (DefaultTableModel) jtl_consultar_fun.getModel(); 
    }




    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtl_consultar_cli = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        pesquisa_nome_cli = new javax.swing.JTextField();
        btnPesquisarCli = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        pesquisa_titulo_livro = new javax.swing.JTextField();
        btnPesquisarLivro = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtl_consultar_livro = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jtl_consultar_livro_selecionado = new javax.swing.JTable();
        btnLivroAdd = new javax.swing.JButton();
        btnLivroRem = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        TotalVenda = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jtl_consultar_fun = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        pesquisa_nome_fun = new javax.swing.JTextField();
        btnPesquisarFun = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Realizar Vendas");

        jtl_consultar_cli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtl_consultar_cli);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("Leitor:");

        pesquisa_nome_cli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisa_nome_cliActionPerformed(evt);
            }
        });

        btnPesquisarCli.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/pesquisar.png"))); // NOI18N
        btnPesquisarCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarCliActionPerformed(evt);
            }
        });

        btnNovo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/novo.png"))); // NOI18N
        btnNovo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoActionPerformed(evt);
            }
        });

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/salvar.png"))); // NOI18N
        btnSalvar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/cancelar.png"))); // NOI18N
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/sair.png"))); // NOI18N
        btnSair.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("Livros:");

        btnPesquisarLivro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/pesquisar.png"))); // NOI18N
        btnPesquisarLivro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarLivroActionPerformed(evt);
            }
        });

        jtl_consultar_livro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Título", "Autor", "Valor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jtl_consultar_livro);
        if (jtl_consultar_livro.getColumnModel().getColumnCount() > 0) {
            jtl_consultar_livro.getColumnModel().getColumn(0).setResizable(false);
            jtl_consultar_livro.getColumnModel().getColumn(1).setResizable(false);
            jtl_consultar_livro.getColumnModel().getColumn(2).setResizable(false);
            jtl_consultar_livro.getColumnModel().getColumn(3).setResizable(false);
        }

        jtl_consultar_livro_selecionado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Título", "Autor", "Valor", "Quant."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jtl_consultar_livro_selecionado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtl_consultar_livro_selecionadoKeyReleased(evt);
            }
        });
        jScrollPane3.setViewportView(jtl_consultar_livro_selecionado);
        if (jtl_consultar_livro_selecionado.getColumnModel().getColumnCount() > 0) {
            jtl_consultar_livro_selecionado.getColumnModel().getColumn(0).setResizable(false);
            jtl_consultar_livro_selecionado.getColumnModel().getColumn(1).setResizable(false);
            jtl_consultar_livro_selecionado.getColumnModel().getColumn(2).setResizable(false);
            jtl_consultar_livro_selecionado.getColumnModel().getColumn(3).setResizable(false);
        }

        btnLivroAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/prod_add.png"))); // NOI18N
        btnLivroAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLivroAddActionPerformed(evt);
            }
        });

        btnLivroRem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/prod_rem.png"))); // NOI18N
        btnLivroRem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLivroRemActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Yu Gothic UI", 1, 36)); // NOI18N
        jLabel4.setText("Valor Total:");

        TotalVenda.setFont(new java.awt.Font("Yu Gothic UI", 1, 36)); // NOI18N
        TotalVenda.setText("0.00");

        jtl_consultar_fun.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome Vendedor"
            }
        ));
        jScrollPane4.setViewportView(jtl_consultar_fun);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setText("Vendedor:");

        btnPesquisarFun.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/projeto_avaliacao/view/imagens/pesquisar.png"))); // NOI18N
        btnPesquisarFun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarFunActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TotalVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(84, 84, 84))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(pesquisa_nome_cli, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnPesquisarCli))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jScrollPane4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 526, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pesquisa_nome_fun, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPesquisarFun)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addComponent(jLabel3)
                                .addGap(17, 17, 17)
                                .addComponent(pesquisa_titulo_livro, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPesquisarLivro))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(225, 225, 225)
                                .addComponent(btnLivroAdd)
                                .addGap(134, 134, 134)
                                .addComponent(btnLivroRem))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(97, 97, 97)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(36, 36, 36)
                                        .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(36, 36, 36)
                                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(44, 44, 44)
                                        .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(466, 466, 466)
                        .addComponent(jLabel1)))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(74, 74, 74)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(pesquisa_nome_cli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnPesquisarCli)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(pesquisa_titulo_livro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPesquisarLivro)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(TotalVenda))
                        .addGap(73, 73, 73))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnSalvar)
                            .addComponent(btnSair)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(pesquisa_nome_fun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnPesquisarFun))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnLivroRem)
                                        .addComponent(btnLivroAdd)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(80, 80, 80)
                                        .addComponent(btnNovo))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnCancelar)))))
                        .addGap(86, 86, 86))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pesquisa_nome_cliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisa_nome_cliActionPerformed

    }//GEN-LAST:event_pesquisa_nome_cliActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        liberaCampos(true);
        liberaBotoes(false, true, true, true);
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        limpaCampos();
        liberaCampos(false);
        modelo_jtl_consultar_cli.setNumRows(0);
        modelo_jtl_consultar_livro.setNumRows(0);
        liberaBotoes(true, false, false, true);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnPesquisarCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarCliActionPerformed
        preencheTabelaCliente(pesquisa_nome_cli.getText());
        pesquisa_nome_cli.setText("");
    }//GEN-LAST:event_btnPesquisarCliActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        if(verificaPreenchimento()){
            gravar();
            limpaCampos();
            liberaCampos(false);
            liberaBotoes(true, false, false, true);
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnLivroAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLivroAddActionPerformed
        adicionaLivroSelecionado(
            Integer.parseInt(String.valueOf(jtl_consultar_livro.getValueAt(
                jtl_consultar_livro.getSelectedRow(), 0))),
    String.valueOf(jtl_consultar_livro.getValueAt(jtl_consultar_livro.getSelectedRow(), 1)),
    String.valueOf(jtl_consultar_livro.getValueAt(jtl_consultar_livro.getSelectedRow(), 2)),
    Double.parseDouble(String.valueOf(jtl_consultar_livro.getValueAt(
        jtl_consultar_livro.getSelectedRow(), 3)))
        );
    }//GEN-LAST:event_btnLivroAddActionPerformed

    private void btnLivroRemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLivroRemActionPerformed
        removeLivroSelecionado(jtl_consultar_livro_selecionado.getSelectedRow());
    }//GEN-LAST:event_btnLivroRemActionPerformed

    private void jtl_consultar_livro_selecionadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtl_consultar_livro_selecionadoKeyReleased
        if(evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER){
            calculaTotalVenda();
        }
    }//GEN-LAST:event_jtl_consultar_livro_selecionadoKeyReleased

    private void btnPesquisarLivroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarLivroActionPerformed
        preencheTabelaLivro(pesquisa_titulo_livro.getText());
        pesquisa_titulo_livro.setText("");
    }//GEN-LAST:event_btnPesquisarLivroActionPerformed

    private void btnPesquisarFunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarFunActionPerformed
        preencheTabelaFuncionario(pesquisa_nome_fun.getText());
    }//GEN-LAST:event_btnPesquisarFunActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel TotalVenda;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnLivroAdd;
    private javax.swing.JButton btnLivroRem;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPesquisarCli;
    private javax.swing.JButton btnPesquisarFun;
    private javax.swing.JButton btnPesquisarLivro;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jtl_consultar_cli;
    private javax.swing.JTable jtl_consultar_fun;
    private javax.swing.JTable jtl_consultar_livro;
    private javax.swing.JTable jtl_consultar_livro_selecionado;
    private javax.swing.JTextField pesquisa_nome_cli;
    private javax.swing.JTextField pesquisa_nome_fun;
    private javax.swing.JTextField pesquisa_titulo_livro;
    // End of variables declaration//GEN-END:variables
}
