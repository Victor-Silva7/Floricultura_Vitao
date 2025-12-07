/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;

import model.bean.ProdutoFornecedor; //importa a classe produtofornecedor para que eu possa trabalhar com ela
import model.bean.Produto; //importa a classe produto para que eu possa trabalhar com ela
import model.bean.Fornecedor; // importa a classe fornecedor para que eu possa trabalhar com ela
import model.dao.ProdutoFornecedorDAO; //importa a classe produtofornecedorDao para que eu possa trabalhar com ela
import model.dao.ProdutoDAO; //importa a classe produtoDao para que eu possa trabalhar com ela
import model.dao.FornecedorDAO; // importa a classe fornecedorDAO para que eu possa trabalhar com ela
import javax.swing.JOptionPane; //serve para exibir as mensagens (sucesso, erro, confirmação)
import javax.swing.table.DefaultTableModel; //modelo da tabela para exibir as associações
import java.text.SimpleDateFormat; //serve para formatar e valida minhas datas 
import java.text.ParseException; //serve para tratar os erros de formato das data inválida
import java.util.ArrayList; //lista dinâmica de produtos, fornecedores e associações
import java.util.Date; //tipo de data para dataUltimaCompra

public class TelaProdutoFornecedor extends javax.swing.JInternalFrame {

    public TelaProdutoFornecedor() {
        initComponents();
        setClosable(true); 
        setResizable(true);
        setMaximizable(true);
        setIconifiable(true);
        configurarTabela();
        carregarComboBoxes();
        preencherTabela();
        limpar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jPanel1 = new javax.swing.JPanel();
        txtProduto = new javax.swing.JLabel();
        cmbProduto = new javax.swing.JComboBox<>();
        txtFornecedor = new javax.swing.JLabel();
        cmbFornecedor = new javax.swing.JComboBox<>();
        txtPrecoFornecimento = new javax.swing.JLabel();
        CampoPrecoFornecimento = new javax.swing.JTextField();
        txtDataUltimaCompra = new javax.swing.JLabel();
        CampoDataUltimaCompra = new javax.swing.JTextField();
        painelBotoes = new javax.swing.JPanel();
        btnAssociar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jScrollPane1.setViewportView(jTextPane1);

        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciar Produto do Fornecedor");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Associar Produto a Fornecedor", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        txtProduto.setText("Produto:");

        cmbProduto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txtFornecedor.setText("Fornecedor:");

        cmbFornecedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txtPrecoFornecimento.setText("Preço do Fornecimento:");

        txtDataUltimaCompra.setText("Data da Última Compra:");

        btnAssociar.setText("Associar");
        btnAssociar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAssociarActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout painelBotoesLayout = new javax.swing.GroupLayout(painelBotoes);
        painelBotoes.setLayout(painelBotoesLayout);
        painelBotoesLayout.setHorizontalGroup(
            painelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelBotoesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAssociar)
                .addGap(18, 18, 18)
                .addComponent(btnEditar)
                .addGap(18, 18, 18)
                .addComponent(btnExcluir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLimpar)
                .addContainerGap())
        );
        painelBotoesLayout.setVerticalGroup(
            painelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelBotoesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAssociar)
                    .addComponent(btnEditar)
                    .addComponent(btnExcluir)
                    .addComponent(btnLimpar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Produto", "Fornecedor", "Preço Fornecimento", "Data Última Compra"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(painelBotoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFornecedor)
                            .addComponent(txtProduto))
                        .addGap(76, 76, 76)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbProduto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbFornecedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtPrecoFornecimento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CampoPrecoFornecimento))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtDataUltimaCompra)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CampoDataUltimaCompra))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 776, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProduto)
                    .addComponent(cmbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFornecedor)
                    .addComponent(cmbFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrecoFornecimento)
                    .addComponent(CampoPrecoFornecimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDataUltimaCompra)
                    .addComponent(CampoDataUltimaCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(painelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAssociarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAssociarActionPerformed
        if (!validarCampos()) {
            return;
        }
        
        Produto produtoSelecionado = (Produto) cmbProduto.getSelectedItem();
        Fornecedor fornecedorSelecionado = (Fornecedor) cmbFornecedor.getSelectedItem();
        
        // verifica se já existe associação
        ProdutoFornecedorDAO dao = new ProdutoFornecedorDAO();
        if (dao.exists(produtoSelecionado.getIdProduto(), fornecedorSelecionado.getIdFornecedor())) {
            JOptionPane.showMessageDialog(this, 
                "Esta associação já existe!", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            ProdutoFornecedor pf = new ProdutoFornecedor();
            pf.setIdProduto(produtoSelecionado.getIdProduto());
            pf.setIdFornecedor(fornecedorSelecionado.getIdFornecedor());
            pf.setPrecoFornecimento(Double.parseDouble(CampoPrecoFornecimento.getText().trim()));
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            pf.setDataUltimaCompra(sdf.parse(CampoDataUltimaCompra.getText().trim()));
            
            if (dao.create(pf)) {
                JOptionPane.showMessageDialog(this, "Associação criada com sucesso!");
                limpar();
                preencherTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao criar associação!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnAssociarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int linha = jTable1.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma associação para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!validarCampos()) {
            return;
        }
        
        try {
            int idProdForn = Integer.parseInt(jTable1.getValueAt(linha, 0).toString());
            Produto produtoSelecionado = (Produto) cmbProduto.getSelectedItem();
            Fornecedor fornecedorSelecionado = (Fornecedor) cmbFornecedor.getSelectedItem();
            
            ProdutoFornecedor pf = new ProdutoFornecedor();
            pf.setIdProdForn(idProdForn);
            pf.setIdProduto(produtoSelecionado.getIdProduto());
            pf.setIdFornecedor(fornecedorSelecionado.getIdFornecedor());
            pf.setPrecoFornecimento(Double.parseDouble(CampoPrecoFornecimento.getText().trim()));
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            pf.setDataUltimaCompra(sdf.parse(CampoDataUltimaCompra.getText().trim()));
            
            ProdutoFornecedorDAO dao = new ProdutoFornecedorDAO();
            if (dao.update(pf)) {
                JOptionPane.showMessageDialog(this, "Associação atualizada com sucesso!");
                limpar();
                preencherTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar associação!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int linha = jTable1.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma associação para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Tem certeza que deseja excluir esta associação?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                int idProdForn = Integer.parseInt(jTable1.getValueAt(linha, 0).toString());
                
                ProdutoFornecedorDAO dao = new ProdutoFornecedorDAO();
                if (dao.delete(idProdForn)) {
                    JOptionPane.showMessageDialog(this, "Associação excluída com sucesso!");
                    limpar();
                    preencherTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao excluir associação!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
    }//GEN-LAST:event_btnLimparActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CampoDataUltimaCompra;
    private javax.swing.JTextField CampoPrecoFornecimento;
    private javax.swing.JButton btnAssociar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JComboBox<String> cmbFornecedor;
    private javax.swing.JComboBox<String> cmbProduto;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JPanel painelBotoes;
    private javax.swing.JLabel txtDataUltimaCompra;
    private javax.swing.JLabel txtFornecedor;
    private javax.swing.JLabel txtPrecoFornecimento;
    private javax.swing.JLabel txtProduto;
    // End of variables declaration//GEN-END:variables

    private void configurarTabela() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Produto", "Fornecedor", "Preço Fornecimento", "Data Última Compra"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabela não editável
            }
        };
        jTable1.setModel(modelo);
        
        // ajusta a larguras das colunas
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(200); // Produto
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(200); // Fornecedor
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100); // Preço
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(100); // Data
    }
    
    private void carregarComboBoxes() {
        // carrega os produtos
        ProdutoDAO produtoDAO = new ProdutoDAO();
        ArrayList<Produto> produtos = produtoDAO.read();
        cmbProduto.removeAllItems();
        ((javax.swing.JComboBox) cmbProduto).addItem("Selecione...");
        for (Produto p : produtos) {
            ((javax.swing.JComboBox) cmbProduto).addItem(p);
        }
        
        // carregar os fornecedores
        FornecedorDAO fornecedorDAO = new FornecedorDAO();
        ArrayList<Fornecedor> fornecedores = fornecedorDAO.read();
        cmbFornecedor.removeAllItems();
        ((javax.swing.JComboBox) cmbFornecedor).addItem("Selecione...");
        for (Fornecedor f : fornecedores) {
            ((javax.swing.JComboBox) cmbFornecedor).addItem(f);
        }
    }
    
    private void preencherTabela() {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0); // limpa a tabela
        
        ProdutoFornecedorDAO dao = new ProdutoFornecedorDAO();
        ArrayList<ProdutoFornecedor> lista = dao.readWithDetails();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        for (ProdutoFornecedor pf : lista) {
            String dataFormatada = pf.getDataUltimaCompra() != null 
                ? sdf.format(pf.getDataUltimaCompra()) 
                : "";
            
            modelo.addRow(new Object[]{
                pf.getIdProdForn(),
                pf.getProduto() != null ? pf.getProduto().getNome() : "",
                pf.getFornecedor() != null ? pf.getFornecedor().getNomeEmpresa() : "",
                String.format("R$ %.2f", pf.getPrecoFornecimento()),
                dataFormatada
            });
        }
    }
    
    private void limpar() {
        CampoPrecoFornecimento.setText("");
        CampoDataUltimaCompra.setText("");
        cmbProduto.setSelectedIndex(0);
        cmbFornecedor.setSelectedIndex(0);
        btnAssociar.setEnabled(true);
        btnEditar.setEnabled(false);
        jTable1.clearSelection();
    }
    
    private boolean validarCampos() {
        if (cmbProduto.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!", "Aviso", JOptionPane.WARNING_MESSAGE);
            cmbProduto.requestFocus();
            return false;
        }
        
        if (cmbFornecedor.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um fornecedor!", "Aviso", JOptionPane.WARNING_MESSAGE);
            cmbFornecedor.requestFocus();
            return false;
        }
        
        if (CampoPrecoFornecimento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o preço de fornecimento!", "Aviso", JOptionPane.WARNING_MESSAGE);
            CampoPrecoFornecimento.requestFocus();
            return false;
        }
        
        try {
            double preco = Double.parseDouble(CampoPrecoFornecimento.getText().trim());
            if (preco <= 0) {
                JOptionPane.showMessageDialog(this, "Preço deve ser maior que zero!", "Aviso", JOptionPane.WARNING_MESSAGE);
                CampoPrecoFornecimento.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preço inválido! Use formato: 10.50", "Aviso", JOptionPane.WARNING_MESSAGE);
            CampoPrecoFornecimento.requestFocus();
            return false;
        }
        
        if (CampoDataUltimaCompra.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite a data da última compra!", "Aviso", JOptionPane.WARNING_MESSAGE);
            CampoDataUltimaCompra.requestFocus();
            return false;
        }
        
        // valida o formato da data (aceita - ou /)
        String dataTexto = CampoDataUltimaCompra.getText().trim();
        
        // Converter / para - se necessário
        dataTexto = dataTexto.replace("/", "-");
        CampoDataUltimaCompra.setText(dataTexto); 
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            sdf.parse(dataTexto);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, 
                "Data inválida! Use formato: yyyy-MM-dd ou yyyy/MM/dd\n" +
                "Exemplo: 2025-12-07 ou 2025/12/07", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            CampoDataUltimaCompra.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void selecionarProdutoFornecedor() {
        int linha = jTable1.getSelectedRow();
        if (linha != -1) {
            int idProdForn = Integer.parseInt(jTable1.getValueAt(linha, 0).toString());
            String nomeProduto = jTable1.getValueAt(linha, 1).toString();
            String nomeFornecedor = jTable1.getValueAt(linha, 2).toString();
            String precoStr = jTable1.getValueAt(linha, 3).toString().replace("R$ ", "").replace(",", ".");
            String dataStr = jTable1.getValueAt(linha, 4).toString();
            
            // seleciono produto no ComboBox
            for (int i = 0; i < cmbProduto.getItemCount(); i++) {
                Object item = cmbProduto.getItemAt(i);
                if (item instanceof Produto) {
                    if (((Produto) item).getNome().equals(nomeProduto)) {
                        cmbProduto.setSelectedIndex(i);
                        break;
                    }
                }
            }
            
            // seleciona o fornecedor no ComboBox
            for (int i = 0; i < cmbFornecedor.getItemCount(); i++) {
                Object item = cmbFornecedor.getItemAt(i);
                if (item instanceof Fornecedor) {
                    if (((Fornecedor) item).getNomeEmpresa().equals(nomeFornecedor)) {
                        cmbFornecedor.setSelectedIndex(i);
                        break;
                    }
                }
            }
            
            CampoPrecoFornecimento.setText(precoStr);
            
            // converter minha data
            try {
                SimpleDateFormat sdfBR = new SimpleDateFormat("dd/MM/yyyy");
                SimpleDateFormat sdfISO = new SimpleDateFormat("yyyy-MM-dd");
                Date data = sdfBR.parse(dataStr);
                CampoDataUltimaCompra.setText(sdfISO.format(data));
            } catch (ParseException e) {
                CampoDataUltimaCompra.setText("");
            }
            
            btnAssociar.setEnabled(false);
            btnEditar.setEnabled(true);
        }
    }
}
