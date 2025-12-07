/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import model.bean.Produto; //importa a classe produto para que eu possa trabalhar com ela
import model.dao.ProdutoDAO; //importa a classe produtoDao para que eu possa trabalhar com ela

public class TelaProduto extends javax.swing.JInternalFrame {
    private Produto produtoSelecionado;
    private javax.swing.table.DefaultTableModel modeloTabela;
    
    public TelaProduto() {
        initComponents();
        configurarTabela();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtNome = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JLabel();
        txtCategroria = new javax.swing.JLabel();
        CampoNome = new javax.swing.JTextField();
        CampoDescricao = new javax.swing.JTextField();
        cmbCategoria = new javax.swing.JComboBox<>();
        txtPrecoVenda = new javax.swing.JLabel();
        CampoPrecoVenda = new javax.swing.JTextField();
        txtEstoque = new javax.swing.JLabel();
        txtUnidadeMedida = new javax.swing.JLabel();
        cmbUnidadeMedida = new javax.swing.JComboBox<>();
        CampoEstoque = new javax.swing.JTextField();
        painelBotoes = new javax.swing.JPanel();
        btnLimpar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciar Produtos");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Cadastro  de Produto", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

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

        txtNome.setText("Nome:");

        txtDescricao.setText("Descrição:");

        txtCategroria.setText("Categoria:");

        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Plantas", "Fertilizantes", "Terra Vegetal", "Vasos", "Acessórios" }));

        txtPrecoVenda.setText("Preço Venda (R$):");

        txtEstoque.setText("Estoque:");

        txtUnidadeMedida.setText("Unidade Medida:");

        cmbUnidadeMedida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Unidade", "Kg", "Litro", "Pacote" }));

        javax.swing.GroupLayout painelBotoesLayout = new javax.swing.GroupLayout(painelBotoes);
        painelBotoes.setLayout(painelBotoesLayout);
        painelBotoesLayout.setHorizontalGroup(
            painelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 556, Short.MAX_VALUE)
        );
        painelBotoesLayout.setVerticalGroup(
            painelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 29, Short.MAX_VALUE)
        );

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        btnCadastrar.setText("Cadastrar");
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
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

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Descrição", "Categoria", "Preço", "Estoque", "Unidade", "Data Cadastro"
            }
        ));
        jScrollPane1.setViewportView(tblProdutos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnLimpar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCadastrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(painelBotoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtUnidadeMedida)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbUnidadeMedida, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPrecoVenda)
                            .addComponent(txtEstoque)
                            .addComponent(txtCategroria)
                            .addComponent(txtDescricao)
                            .addComponent(txtNome))
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(CampoNome)
                            .addComponent(CampoDescricao)
                            .addComponent(cmbCategoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(CampoEstoque)
                            .addComponent(CampoPrecoVenda))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome)
                    .addComponent(CampoNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDescricao)
                    .addComponent(CampoDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCategroria)
                    .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrecoVenda)
                    .addComponent(CampoPrecoVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEstoque)
                    .addComponent(CampoEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUnidadeMedida)
                    .addComponent(cmbUnidadeMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(painelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnLimpar)
                        .addComponent(btnCadastrar)
                        .addComponent(btnEditar))
                    .addComponent(btnExcluir))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        excluir();
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        cadastrar();
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        editar();
    }//GEN-LAST:event_btnEditarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CampoDescricao;
    private javax.swing.JTextField CampoEstoque;
    private javax.swing.JTextField CampoNome;
    private javax.swing.JTextField CampoPrecoVenda;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbUnidadeMedida;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelBotoes;
    private javax.swing.JTable tblProdutos;
    private javax.swing.JLabel txtCategroria;
    private javax.swing.JLabel txtDescricao;
    private javax.swing.JLabel txtEstoque;
    private javax.swing.JLabel txtNome;
    private javax.swing.JLabel txtPrecoVenda;
    private javax.swing.JLabel txtUnidadeMedida;
    // End of variables declaration//GEN-END:variables

    private void configurarTabela() {
        String[] colunas = {"ID", "Nome", "Descrição", "Categoria", "Preço", "Estoque", "Unidade", "Data Cadastro"};
        modeloTabela = new javax.swing.table.DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblProdutos.setModel(modeloTabela);
        
        tblProdutos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selecionarProduto();
            }
        });
    }
    
    private void limpar() {
        CampoNome.setText("");
        CampoDescricao.setText("");
        cmbCategoria.setSelectedIndex(0);
        CampoPrecoVenda.setText("");
        CampoEstoque.setText("");
        cmbUnidadeMedida.setSelectedIndex(0);
        produtoSelecionado = null;
        tblProdutos.clearSelection();
    }
    
    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        ProdutoDAO dao = new ProdutoDAO();
        
        for (Produto p : dao.read()) {
            modeloTabela.addRow(new Object[]{
                p.getIdProduto(),
                p.getNome(),
                p.getDescricao(),
                p.getCategoria(),
                String.format("R$ %.2f", p.getPrecoVenda()),
                p.getEstoque(),
                p.getUnidadeMedida(),
                p.getDataCadastro()
            });
        }
    }
    
    private void cadastrar() {
        if (validarCampos()) {
            Produto p = new Produto();
            p.setNome(CampoNome.getText());
            p.setDescricao(CampoDescricao.getText());
            p.setCategoria((String) cmbCategoria.getSelectedItem());
            p.setPrecoVenda(Double.parseDouble(CampoPrecoVenda.getText()));
            p.setEstoque(Integer.parseInt(CampoEstoque.getText()));
            p.setUnidadeMedida((String) cmbUnidadeMedida.getSelectedItem());
            p.setDataCadastro(java.time.LocalDate.now());
            
            ProdutoDAO dao = new ProdutoDAO();
            dao.create(p);
            
            limpar();
            preencherTabela();
        }
    }
    
    private void selecionarProduto() {
        int linha = tblProdutos.getSelectedRow();
        if (linha != -1) {
            int id = (int) tblProdutos.getValueAt(linha, 0);
            
            ProdutoDAO dao = new ProdutoDAO();
            produtoSelecionado = dao.read(id);
            
            if (produtoSelecionado != null) {
                CampoNome.setText(produtoSelecionado.getNome());
                CampoDescricao.setText(produtoSelecionado.getDescricao());
                cmbCategoria.setSelectedItem(produtoSelecionado.getCategoria());
                CampoPrecoVenda.setText(String.valueOf(produtoSelecionado.getPrecoVenda()));
                CampoEstoque.setText(String.valueOf(produtoSelecionado.getEstoque()));
                cmbUnidadeMedida.setSelectedItem(produtoSelecionado.getUnidadeMedida());
            }
        }
    }
    
    private void editar() {
        if (produtoSelecionado != null && validarCampos()) {
            produtoSelecionado.setNome(CampoNome.getText());
            produtoSelecionado.setDescricao(CampoDescricao.getText());
            produtoSelecionado.setCategoria((String) cmbCategoria.getSelectedItem());
            produtoSelecionado.setPrecoVenda(Double.parseDouble(CampoPrecoVenda.getText()));
            produtoSelecionado.setEstoque(Integer.parseInt(CampoEstoque.getText()));
            produtoSelecionado.setUnidadeMedida((String) cmbUnidadeMedida.getSelectedItem());
            
            ProdutoDAO dao = new ProdutoDAO();
            dao.update(produtoSelecionado);
            
            limpar();
            preencherTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um produto na tabela para editar!");
        }
    }
    
    private void excluir() {
        if (produtoSelecionado != null) {
            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir o produto " + produtoSelecionado.getNome() + "?",
                "Confirmar Exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
                ProdutoDAO dao = new ProdutoDAO();
                dao.destroy(produtoSelecionado);
                
                limpar();
                preencherTabela();
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um produto na tabela para excluir!");
        }
    }
    
    private boolean validarCampos() {
        if (CampoNome.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o nome do produto!");
            CampoNome.requestFocus();
            return false;
        }
        
        try {
            double preco = Double.parseDouble(CampoPrecoVenda.getText());
            if (preco <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "O preço deve ser maior que zero!");
                CampoPrecoVenda.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preço inválido!");
            CampoPrecoVenda.requestFocus();
            return false;
        }
        
        try {
            int estoque = Integer.parseInt(CampoEstoque.getText());
            if (estoque < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "O estoque não pode ser negativo!");
                CampoEstoque.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Estoque inválido!");
            CampoEstoque.requestFocus();
            return false;
        }
        
        return true;
    }
}
