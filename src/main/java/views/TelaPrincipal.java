/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;

import javax.swing.JInternalFrame; //Serve para eu trabalhar internamente com as minhas outras telas que eu desenvolvi

public class TelaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());

    public TelaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelPrincipal = new javax.swing.JDesktopPane();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemSair = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        itemCliente = new javax.swing.JMenuItem();
        itemProdutos = new javax.swing.JMenuItem();
        itemFuncionarios = new javax.swing.JMenuItem();
        itemFornecedores = new javax.swing.JMenuItem();
        itemProdutoFornecedor = new javax.swing.JMenuItem();
        menuConsultarVendas = new javax.swing.JMenu();
        itemNovaVenda = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        menuEstoque = new javax.swing.JMenu();
        itemEstoque = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Floricultura do Vitão");

        painelPrincipal.setBackground(new java.awt.Color(102, 255, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Floricultura do Vitão");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Venha conhecer!");

        painelPrincipal.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painelPrincipal.setLayer(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout painelPrincipalLayout = new javax.swing.GroupLayout(painelPrincipal);
        painelPrincipal.setLayout(painelPrincipalLayout);
        painelPrincipalLayout.setHorizontalGroup(
            painelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelPrincipalLayout.createSequentialGroup()
                .addGroup(painelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painelPrincipalLayout.createSequentialGroup()
                        .addGap(310, 310, 310)
                        .addComponent(jLabel1))
                    .addGroup(painelPrincipalLayout.createSequentialGroup()
                        .addGap(410, 410, 410)
                        .addComponent(jLabel2)))
                .addContainerGap(332, Short.MAX_VALUE))
        );
        painelPrincipalLayout.setVerticalGroup(
            painelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(580, Short.MAX_VALUE))
        );

        jMenu1.setText("Arquivo");

        itemSair.setText("Sair");
        itemSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemSairActionPerformed(evt);
            }
        });
        jMenu1.add(itemSair);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Cadastros");

        itemCliente.setText("Cliente");
        itemCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemClienteActionPerformed(evt);
            }
        });
        jMenu2.add(itemCliente);

        itemProdutos.setText("Produtos");
        itemProdutos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemProdutosActionPerformed(evt);
            }
        });
        jMenu2.add(itemProdutos);

        itemFuncionarios.setText("Funcionários");
        itemFuncionarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemFuncionariosActionPerformed(evt);
            }
        });
        jMenu2.add(itemFuncionarios);

        itemFornecedores.setText("Fornecedores");
        itemFornecedores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemFornecedoresActionPerformed(evt);
            }
        });
        jMenu2.add(itemFornecedores);

        itemProdutoFornecedor.setText("Produtos dos Fornecedores");
        itemProdutoFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemProdutoFornecedorActionPerformed(evt);
            }
        });
        jMenu2.add(itemProdutoFornecedor);

        jMenuBar1.add(jMenu2);

        menuConsultarVendas.setText("Vendas");
        menuConsultarVendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuConsultarVendasActionPerformed(evt);
            }
        });

        itemNovaVenda.setText("Nova Venda");
        itemNovaVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemNovaVendaActionPerformed(evt);
            }
        });
        menuConsultarVendas.add(itemNovaVenda);

        jMenuItem1.setText("Consultar Vendas");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        menuConsultarVendas.add(jMenuItem1);

        jMenuBar1.add(menuConsultarVendas);

        menuEstoque.setText("Estoque");
        menuEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuEstoqueActionPerformed(evt);
            }
        });

        itemEstoque.setText("Gerenciar Estoque");
        itemEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemEstoqueActionPerformed(evt);
            }
        });
        menuEstoque.add(itemEstoque);

        jMenuBar1.add(menuEstoque);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painelPrincipal)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painelPrincipal)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_itemSairActionPerformed

    private void itemClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemClienteActionPerformed
        abrirTelaCliente();
    }//GEN-LAST:event_itemClienteActionPerformed

    private void itemProdutosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemProdutosActionPerformed
        abrirTelaProduto();
    }//GEN-LAST:event_itemProdutosActionPerformed

    private void itemFuncionariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemFuncionariosActionPerformed
        abrirTelaFuncionario();
    }//GEN-LAST:event_itemFuncionariosActionPerformed

    private void itemFornecedoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemFornecedoresActionPerformed
        abrirTelaFornecedor();
    }//GEN-LAST:event_itemFornecedoresActionPerformed

    private void itemNovaVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNovaVendaActionPerformed
        abrirTelaVenda();
    }//GEN-LAST:event_itemNovaVendaActionPerformed

    private void menuEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuEstoqueActionPerformed
        
    }//GEN-LAST:event_menuEstoqueActionPerformed

    private void menuConsultarVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuConsultarVendasActionPerformed
        abrirTelaConsultaVendas();
    }//GEN-LAST:event_menuConsultarVendasActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        abrirTelaConsultaVendas();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void itemEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEstoqueActionPerformed
        abrirTelaEstoque();
    }//GEN-LAST:event_itemEstoqueActionPerformed

    private void itemProdutoFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemProdutoFornecedorActionPerformed
        abrirTelaProdutoFornecedor();
    }//GEN-LAST:event_itemProdutoFornecedorActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem itemCliente;
    private javax.swing.JMenuItem itemEstoque;
    private javax.swing.JMenuItem itemFornecedores;
    private javax.swing.JMenuItem itemFuncionarios;
    private javax.swing.JMenuItem itemNovaVenda;
    private javax.swing.JMenuItem itemProdutoFornecedor;
    private javax.swing.JMenuItem itemProdutos;
    private javax.swing.JMenuItem itemSair;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenu menuConsultarVendas;
    private javax.swing.JMenu menuEstoque;
    private javax.swing.JDesktopPane painelPrincipal;
    // End of variables declaration//GEN-END:variables
    
    private void abrirTelaCliente() {
        try {
            // Evita múltiplas instâncias
            for (javax.swing.JInternalFrame f : painelPrincipal.getAllFrames()) {
                if (f instanceof TelaCliente) {
                    f.setVisible(true);
                    f.toFront();
                    f.setSelected(true);
                    return;
                }
            }
            TelaCliente tela = new TelaCliente();
            painelPrincipal.add(tela);
            tela.setVisible(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private void abrirTelaProduto() {
        try {
            for (javax.swing.JInternalFrame f : painelPrincipal.getAllFrames()) {
                if (f instanceof TelaProduto) {
                    f.setVisible(true);
                    f.toFront();
                    f.setSelected(true);
                    return;
                }
            }
            TelaProduto tela = new TelaProduto();
            painelPrincipal.add(tela);
            tela.setVisible(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private void abrirTelaFuncionario() {
        try {
            for (javax.swing.JInternalFrame f : painelPrincipal.getAllFrames()) {
                if (f instanceof TelaFuncionario) {
                    f.setVisible(true);
                    f.toFront();
                    f.setSelected(true);
                    return;
                }
            }
            TelaFuncionario tela = new TelaFuncionario();
            painelPrincipal.add(tela);
            tela.setVisible(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private void abrirTelaFornecedor() {
        try {
            for (javax.swing.JInternalFrame f : painelPrincipal.getAllFrames()) {
                if (f instanceof TelaFornecedor) {
                    f.setVisible(true);
                    f.toFront();
                    f.setSelected(true);
                    return;
                }
            }
            TelaFornecedor tela = new TelaFornecedor();
            painelPrincipal.add(tela);
            tela.setVisible(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private void abrirTelaVenda() {
        try {
            for (javax.swing.JInternalFrame f : painelPrincipal.getAllFrames()) {
                if (f instanceof TelaVenda) {
                    f.setVisible(true);
                    f.toFront();
                    f.setSelected(true);
                    return;
                }
            }
            TelaVenda tela = new TelaVenda();
            painelPrincipal.add(tela);
            tela.setVisible(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }
    
    private void abrirTelaConsultaVendas() {
        try {
            // Verificar se já existe uma instância aberta
            for (JInternalFrame frame : painelPrincipal.getAllFrames()) {
                if (frame instanceof TelaConsultaVendas) {
                    try {
                        frame.setSelected(true);
                        return;
                    } catch (java.beans.PropertyVetoException e) {
                        e.printStackTrace();
                    }
                }
            }
            
            // Se não existe, criar nova instância
            TelaConsultaVendas tela = new TelaConsultaVendas();
            painelPrincipal.add(tela);
            tela.setVisible(true);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Erro ao abrir Tela de Consulta de Vendas:\n" + e.getMessage() + "\n\n" + e.getClass().getName(),
                "Erro",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }
    
    private void abrirTelaEstoque() {
        try {
            // Verificar se já existe uma instância aberta
            for (JInternalFrame frame : painelPrincipal.getAllFrames()) {
                if (frame instanceof TelaEstoque) {
                    try {
                        frame.setSelected(true);
                        return;
                    } catch (java.beans.PropertyVetoException e) {
                        e.printStackTrace();
                    }
                }
            }
            
            // Se não existe, criar nova instância
            TelaEstoque tela = new TelaEstoque();
            painelPrincipal.add(tela);
            tela.setVisible(true);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Erro ao abrir Tela de Estoque:\n" + e.getMessage() + "\n\n" + e.getClass().getName(),
                "Erro",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }
    
    private void abrirTelaProdutoFornecedor() {
        try {
            // Verificar se já existe uma instância aberta
            for (javax.swing.JInternalFrame frame : painelPrincipal.getAllFrames()) {
                if (frame instanceof TelaProdutoFornecedor) {
                    try {
                        frame.setSelected(true);
                        return;
                    } catch (java.beans.PropertyVetoException e) {
                        e.printStackTrace();
                    }
                }
            }
            
            // Se não existe, criar nova instância
            TelaProdutoFornecedor tela = new TelaProdutoFornecedor();
            painelPrincipal.add(tela);
            tela.setVisible(true);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Erro ao abrir Tela Produto-Fornecedor:\n" + e.getMessage(),
                "Erro",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }
    
}
