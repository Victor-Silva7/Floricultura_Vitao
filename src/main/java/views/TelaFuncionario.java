/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import javax.swing.table.DefaultTableModel; //serve como modelo de tabela para adicionar ou remover as linhas
import model.bean.Funcionario; //importa a classe funcionario para que eu possa trabalhar com ela
import model.dao.FuncionarioDAO; //importa a classe funcionarioDao para que eu possa trabalhar com ela

public class TelaFuncionario extends javax.swing.JInternalFrame {
    private Funcionario funcionarioSelecionado;
    private DefaultTableModel modeloTabela;
    
    public TelaFuncionario() {
        initComponents();
        configurarTabela();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelFormulario = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        txtNome = new javax.swing.JLabel();
        txtCpf = new javax.swing.JLabel();
        txtCargo = new javax.swing.JLabel();
        txtSalario = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JLabel();
        CampoNome = new javax.swing.JTextField();
        CampoCpf = new javax.swing.JTextField();
        CampoCargo = new javax.swing.JTextField();
        CampoSalario = new javax.swing.JTextField();
        CampoTelefone = new javax.swing.JTextField();
        btnLimpar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblFuncionarios = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciar Funcionários");
        setPreferredSize(new java.awt.Dimension(850, 600));

        painelFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Cadastro de Funcionário", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N
        painelFormulario.setLayout(new java.awt.GridBagLayout());

        txtNome.setText("Nome:");

        txtCpf.setText("CPF:");

        txtCargo.setText("Cargo:");

        txtSalario.setText("Salário (R$):");

        txtTelefone.setText("Telefone:");

        CampoNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CampoNomeActionPerformed(evt);
            }
        });

        CampoCpf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CampoCpfActionPerformed(evt);
            }
        });

        CampoCargo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CampoCargoActionPerformed(evt);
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

        tblFuncionarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nome", "CPF", "Cargo", "Salário", "Telefone", "Data Admissão"
            }
        ));
        jScrollPane1.setViewportView(tblFuncionarios);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 814, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNome)
                            .addComponent(txtCpf)
                            .addComponent(txtCargo)
                            .addComponent(txtSalario)
                            .addComponent(txtTelefone))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CampoNome)
                                    .addComponent(CampoCpf)
                                    .addComponent(CampoCargo)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CampoSalario)
                                    .addComponent(CampoTelefone)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnLimpar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCadastrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExcluir)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNome)
                            .addComponent(CampoNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addComponent(txtCpf))
                    .addComponent(CampoCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCargo)
                    .addComponent(CampoCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSalario)
                    .addComponent(CampoSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefone)
                    .addComponent(CampoTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void CampoNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoNomeActionPerformed

    private void CampoCpfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoCpfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoCpfActionPerformed

    private void CampoCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoCargoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoCargoActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limpar();
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        cadastrar();
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        editar();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        excluir();
    }//GEN-LAST:event_btnExcluirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CampoCargo;
    private javax.swing.JTextField CampoCpf;
    private javax.swing.JTextField CampoNome;
    private javax.swing.JTextField CampoSalario;
    private javax.swing.JTextField CampoTelefone;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelFormulario;
    private javax.swing.JTable tblFuncionarios;
    private javax.swing.JLabel txtCargo;
    private javax.swing.JLabel txtCpf;
    private javax.swing.JLabel txtNome;
    private javax.swing.JLabel txtSalario;
    private javax.swing.JLabel txtTelefone;
    // End of variables declaration//GEN-END:variables
private void configurarTabela() {
        String[] colunas = {"ID", "Nome", "CPF", "Cargo", "Salário", "Telefone", "Data Admissão"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblFuncionarios.setModel(modeloTabela);
        
        tblFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selecionarFuncionario();
            }
        });
    }
    
    private void limpar() {
        CampoNome.setText("");
        CampoCpf.setText("");
        CampoCargo.setText("");
        CampoSalario.setText("");
        CampoTelefone.setText("");
        funcionarioSelecionado = null;
        tblFuncionarios.clearSelection();
    }
    
    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        FuncionarioDAO dao = new FuncionarioDAO();
        
        for (Funcionario f : dao.read()) {
            modeloTabela.addRow(new Object[]{
                f.getIdFuncionario(),
                f.getNome(),
                f.getCpf(),
                f.getCargo(),
                String.format("R$ %.2f", f.getSalario()),
                f.getTelefone(),
                f.getDataAdmissao()
            });
        }
    }
    
    private void cadastrar() {
        if (validarCampos()) {
            Funcionario f = new Funcionario();
            f.setNome(CampoNome.getText());
            f.setCpf(CampoCpf.getText());
            f.setCargo(CampoCargo.getText());
            f.setSalario(Double.parseDouble(CampoSalario.getText()));
            f.setTelefone(CampoTelefone.getText());
            f.setDataAdmissao(java.time.LocalDate.now());
            
            FuncionarioDAO dao = new FuncionarioDAO();
            dao.create(f);
            
            limpar();
            preencherTabela();
        }
    }
    
    private void selecionarFuncionario() {
        int linha = tblFuncionarios.getSelectedRow();
        if (linha != -1) {
            int id = (int) tblFuncionarios.getValueAt(linha, 0);
            
            FuncionarioDAO dao = new FuncionarioDAO();
            funcionarioSelecionado = dao.read(id);
            
            if (funcionarioSelecionado != null) {
                CampoNome.setText(funcionarioSelecionado.getNome());
                CampoCpf.setText(funcionarioSelecionado.getCpf());
                CampoCargo.setText(funcionarioSelecionado.getCargo());
                CampoSalario.setText(String.valueOf(funcionarioSelecionado.getSalario()));
                CampoTelefone.setText(funcionarioSelecionado.getTelefone());
            }
        }
    }
    
    private void editar() {
        if (funcionarioSelecionado != null && validarCampos()) {
            funcionarioSelecionado.setNome(CampoNome.getText());
            funcionarioSelecionado.setCpf(CampoCpf.getText());
            funcionarioSelecionado.setCargo(CampoCargo.getText());
            funcionarioSelecionado.setSalario(Double.parseDouble(CampoSalario.getText()));
            funcionarioSelecionado.setTelefone(CampoTelefone.getText());
            
            FuncionarioDAO dao = new FuncionarioDAO();
            dao.update(funcionarioSelecionado);
            
            limpar();
            preencherTabela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um funcionário na tabela para editar!");
        }
    }
    
    private void excluir() {
        if (funcionarioSelecionado != null) {
            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir o funcionário " + funcionarioSelecionado.getNome() + "?",
                "Confirmar Exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
                FuncionarioDAO dao = new FuncionarioDAO();
                dao.destroy(funcionarioSelecionado);
                
                limpar();
                preencherTabela();
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um funcionário na tabela para excluir!");
        }
    }
    
    private boolean validarCampos() {
        if (CampoNome.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o nome do funcionário!");
            CampoNome.requestFocus();
            return false;
        }
        if (CampoCpf.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o CPF!");
            CampoCpf.requestFocus();
            return false;
        }
        if (CampoCargo.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o cargo!");
            CampoCargo.requestFocus();
            return false;
        }
        
        try {
            double salario = Double.parseDouble(CampoSalario.getText());
            if (salario <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "O salário deve ser maior que zero!");
                CampoSalario.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Salário inválido!");
            CampoSalario.requestFocus();
            return false;
        }
        
        return true;
    }
}
