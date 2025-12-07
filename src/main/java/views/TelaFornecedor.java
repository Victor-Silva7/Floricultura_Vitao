/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import javax.swing.table.DefaultTableModel; //serve como modelo de tabela para adicionar ou remover as linhas
import model.bean.Fornecedor; //importa a classe fornecedor para que eu possa trabalhar com ela
import model.dao.FornecedorDAO; //importa a classe fornecedorDao para que eu possa trabalhar com ela

public class TelaFornecedor extends javax.swing.JInternalFrame {
    private Fornecedor fornecedorSelecionado;
    private DefaultTableModel modeloTabela;
    
    public TelaFornecedor() {
        initComponents();
        configurarTabela();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelFormulario = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        txtNomeEmpresa = new javax.swing.JLabel();
        txtCnpj = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JLabel();
        txtEmail = new javax.swing.JLabel();
        txtEndereco = new javax.swing.JLabel();
        txtContato = new javax.swing.JLabel();
        CampoNomeEmpresa = new javax.swing.JTextField();
        CampoCnpj = new javax.swing.JTextField();
        CampoTelefone = new javax.swing.JTextField();
        CampoEmail = new javax.swing.JTextField();
        CampoEndereco = new javax.swing.JTextField();
        CampoPessoaContato = new javax.swing.JTextField();
        btnLimpar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblFornecedores = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciar Fornecedores");
        setPreferredSize(new java.awt.Dimension(900, 650));

        painelFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Cadastro de Fornecedor", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N
        painelFormulario.setToolTipText("");
        painelFormulario.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N

        javax.swing.GroupLayout painelFormularioLayout = new javax.swing.GroupLayout(painelFormulario);
        painelFormulario.setLayout(painelFormularioLayout);
        painelFormularioLayout.setHorizontalGroup(
            painelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        painelFormularioLayout.setVerticalGroup(
            painelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        txtNomeEmpresa.setText("Nome da Empresa:");

        txtCnpj.setText("CNPJ:");

        txtTelefone.setText("Telefone:");

        txtEmail.setText("Email:");

        txtEndereco.setText("Endereço:");

        txtContato.setText("Pessoa para Contato:");

        CampoNomeEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CampoNomeEmpresaActionPerformed(evt);
            }
        });

        CampoEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CampoEmailActionPerformed(evt);
            }
        });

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

        tblFornecedores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome da Empresa", "CNPJ", "Telefone", "Email", "Endereço", "Contato"
            }
        ));
        jScrollPane1.setViewportView(tblFornecedores);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 858, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtContato)
                        .addGap(18, 18, 18)
                        .addComponent(CampoPessoaContato))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomeEmpresa)
                            .addComponent(txtCnpj)
                            .addComponent(txtTelefone)
                            .addComponent(txtEmail)
                            .addComponent(txtEndereco))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(CampoCnpj, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(CampoTelefone, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(CampoEmail, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(CampoEndereco)
                            .addComponent(CampoNomeEmpresa)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnLimpar)
                        .addGap(18, 18, 18)
                        .addComponent(btnCadastrar)
                        .addGap(18, 18, 18)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExcluir)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomeEmpresa)
                    .addComponent(CampoNomeEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCnpj)
                    .addComponent(CampoCnpj, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefone)
                    .addComponent(CampoTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail)
                    .addComponent(CampoEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEndereco)
                    .addComponent(CampoEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtContato)
                    .addComponent(CampoPessoaContato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpar)
                    .addComponent(btnCadastrar)
                    .addComponent(btnEditar)
                    .addComponent(btnExcluir))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(painelFormulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CampoNomeEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoNomeEmpresaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoNomeEmpresaActionPerformed

    private void CampoEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoEmailActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        editar();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        cadastrar();
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        excluir();
    }//GEN-LAST:event_btnExcluirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CampoCnpj;
    private javax.swing.JTextField CampoEmail;
    private javax.swing.JTextField CampoEndereco;
    private javax.swing.JTextField CampoNomeEmpresa;
    private javax.swing.JTextField CampoPessoaContato;
    private javax.swing.JTextField CampoTelefone;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelFormulario;
    private javax.swing.JTable tblFornecedores;
    private javax.swing.JLabel txtCnpj;
    private javax.swing.JLabel txtContato;
    private javax.swing.JLabel txtEmail;
    private javax.swing.JLabel txtEndereco;
    private javax.swing.JLabel txtNomeEmpresa;
    private javax.swing.JLabel txtTelefone;
    // End of variables declaration//GEN-END:variables

private void configurarTabela() {
        String[] colunas = {"ID", "Nome Empresa", "CNPJ", "Telefone", "Email", "Endereço", "Contato"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblFornecedores.setModel(modeloTabela);
        
        tblFornecedores.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selecionarFornecedor();
            }
        });
    }
    
    private void limpar() {
        CampoNomeEmpresa.setText("");
        CampoCnpj.setText("");
        CampoTelefone.setText("");
        CampoEmail.setText("");
        CampoEndereco.setText("");
        CampoPessoaContato.setText("");
        fornecedorSelecionado = null;
        tblFornecedores.clearSelection();
    }
    
    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        FornecedorDAO dao = new FornecedorDAO();
        
        for (Fornecedor f : dao.read()) {
            modeloTabela.addRow(new Object[]{
                f.getIdFornecedor(),
                f.getNomeEmpresa(),
                f.getCnpj(),
                f.getTelefone(),
                f.getEmail(),
                f.getEndereco(),
                f.getContato()
            });
        }
    }
    
    private void cadastrar() {
        if (validarCampos()) {
            Fornecedor f = new Fornecedor();
            f.setNomeEmpresa(CampoNomeEmpresa.getText());
            f.setCnpj(CampoCnpj.getText());
            f.setTelefone(CampoTelefone.getText());
            f.setEmail(CampoEmail.getText());
            f.setEndereco(CampoEndereco.getText());
            f.setContato(CampoPessoaContato.getText());
            
            FornecedorDAO dao = new FornecedorDAO();
            dao.create(f);
            
            limpar();
            preencherTabela();
        }
    }
    
    private void selecionarFornecedor() {
        int linha = tblFornecedores.getSelectedRow();
        if (linha != -1) {
            int id = (int) tblFornecedores.getValueAt(linha, 0);
            
            FornecedorDAO dao = new FornecedorDAO();
            fornecedorSelecionado = dao.read(id);
            
            if (fornecedorSelecionado != null) {
                CampoNomeEmpresa.setText(fornecedorSelecionado.getNomeEmpresa());
                CampoCnpj.setText(fornecedorSelecionado.getCnpj());
                CampoTelefone.setText(fornecedorSelecionado.getTelefone());
                CampoEmail.setText(fornecedorSelecionado.getEmail());
                CampoEndereco.setText(fornecedorSelecionado.getEndereco());
                CampoPessoaContato.setText(fornecedorSelecionado.getContato());
            }
        }
    }
    
    private void editar() {
        if (fornecedorSelecionado != null && validarCampos()) {
            fornecedorSelecionado.setNomeEmpresa(CampoNomeEmpresa.getText());
            fornecedorSelecionado.setCnpj(CampoCnpj.getText());
            fornecedorSelecionado.setTelefone(CampoTelefone.getText());
            fornecedorSelecionado.setEmail(CampoEmail.getText());
            fornecedorSelecionado.setEndereco(CampoEndereco.getText());
            fornecedorSelecionado.setContato(CampoPessoaContato.getText());
            
            FornecedorDAO dao = new FornecedorDAO();
            dao.update(fornecedorSelecionado);
            
            limpar();
            preencherTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um fornecedor na tabela para editar!");
        }
    }
    
    private void excluir() {
        if (fornecedorSelecionado != null) {
            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir o fornecedor " + fornecedorSelecionado.getNomeEmpresa() + "?",
                "Confirmar Exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
                FornecedorDAO dao = new FornecedorDAO();
                dao.destroy(fornecedorSelecionado);
                
                limpar();
                preencherTabela();
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um fornecedor na tabela para excluir!");
        }
    }
    
    private boolean validarCampos() {
        if (CampoNomeEmpresa.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o nome da empresa!");
            CampoNomeEmpresa.requestFocus();
            return false;
        }
        if (CampoCnpj.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o CNPJ!");
            CampoCnpj.requestFocus();
            return false;
        }
        return true;
    }
}
