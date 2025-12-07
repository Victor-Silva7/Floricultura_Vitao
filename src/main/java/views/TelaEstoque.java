/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import java.util.ArrayList; //serve como lista dinâmica para eu armazenar meus produtos  do estoque
import javax.swing.*; //serve para componentes de interface (jtable, jbutton, joptionPane, ...)
import javax.swing.table.DefaultTableModel; //serve como modelo de tabela para adicionar ou remover as linhas
import model.bean.Produto; //serve para importar a classe produto para que eu possa trabalhar com ela
import model.dao.ProdutoDAO; //serve para importar a classe produtodao para que eu possa trabalhar com ela

public class TelaEstoque extends javax.swing.JInternalFrame {
    private DefaultTableModel modeloTabela;
    private Produto produtoSelecionado;
    
    public TelaEstoque() {
        initComponents();
        configurarTabela();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painelAcoes = new javax.swing.JPanel();
        btnAdicionarEstoque = new javax.swing.JButton();
        btnRemoverEstoque = new javax.swing.JButton();
        tblEstoque = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Controle de Estoque");

        painelAcoes.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Ações", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

        javax.swing.GroupLayout painelAcoesLayout = new javax.swing.GroupLayout(painelAcoes);
        painelAcoes.setLayout(painelAcoesLayout);
        painelAcoesLayout.setHorizontalGroup(
            painelAcoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        painelAcoesLayout.setVerticalGroup(
            painelAcoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        btnAdicionarEstoque.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdicionarEstoque.setText("Adicionar ao Estoque");
        btnAdicionarEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarEstoqueActionPerformed(evt);
            }
        });

        btnRemoverEstoque.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRemoverEstoque.setText("Remover do Estoque");
        btnRemoverEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverEstoqueActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Categoria", "Estoque Atual", "Unidade de Medida", "Preço da Venda", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblEstoque.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tblEstoque)
                    .addComponent(painelAcoes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnAdicionarEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(btnRemoverEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painelAcoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdicionarEstoque)
                    .addComponent(btnRemoverEstoque))
                .addGap(18, 18, 18)
                .addComponent(tblEstoque, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAdicionarEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarEstoqueActionPerformed
        adicionarEstoque();
    }//GEN-LAST:event_btnAdicionarEstoqueActionPerformed

    private void btnRemoverEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverEstoqueActionPerformed
        removerEstoque();
    }//GEN-LAST:event_btnRemoverEstoqueActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarEstoque;
    private javax.swing.JButton btnRemoverEstoque;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel painelAcoes;
    private javax.swing.JScrollPane tblEstoque;
    // End of variables declaration//GEN-END:variables

    private void configurarTabela() {
        String[] colunas = {"ID", "Nome", "Categoria", "Estoque Atual", "Unidade Medida", "Preço Venda", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTable1.setModel(modeloTabela);
        
        // configura a seleção de linha
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selecionarProduto();
            }
        });
        
        // ajustar a larguras das colunas
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(250);  // Nome
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(120);  // Categoria
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100);  // Estoque
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(100);  // Unidade
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(100);  // Preço
        jTable1.getColumnModel().getColumn(6).setPreferredWidth(80);   // Status
    }
    
    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        ProdutoDAO dao = new ProdutoDAO();
        ArrayList<Produto> produtos = dao.read();
        
        if (produtos != null) {
            for (Produto p : produtos) {
                String status = getStatusEstoque(p.getEstoque());
                
                modeloTabela.addRow(new Object[]{
                    p.getIdProduto(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getEstoque(),
                    p.getUnidadeMedida(),
                    String.format("R$ %.2f", p.getPrecoVenda()),
                    status
                });
            }
        }
    }
    
    private String getStatusEstoque(int quantidade) {
        if (quantidade == 0) {
            return "Esgotado";
        } else if (quantidade <= 5) {
            return "Crítico";
        } else if (quantidade <= 20) {
            return "Baixo";
        } else {
            return "Normal";
        }
    }
    
    private void selecionarProduto() {
        int linha = jTable1.getSelectedRow();
        if (linha != -1) {
            int id = (int) jTable1.getValueAt(linha, 0);
            
            ProdutoDAO dao = new ProdutoDAO();
            produtoSelecionado = dao.read(id);
        }
    }
    
    private void adicionarEstoque() {
        if (produtoSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, 
                "Selecione um produto na tabela!",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String input = JOptionPane.showInputDialog(
            this,
            "Adicionar quantas unidades ao estoque de:\n" + produtoSelecionado.getNome() + 
            "\n\nEstoque atual: " + produtoSelecionado.getEstoque(),
            "Adicionar ao Estoque",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                int quantidade = Integer.parseInt(input.trim());
                
                if (quantidade <= 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "A quantidade deve ser maior que zero!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                int novoEstoque = produtoSelecionado.getEstoque() + quantidade;
                produtoSelecionado.setEstoque(novoEstoque);
                
                ProdutoDAO dao = new ProdutoDAO();
                dao.update(produtoSelecionado);
                
                JOptionPane.showMessageDialog(
                    this,
                    "Estoque atualizado com sucesso!\n" +
                    "Novo estoque: " + novoEstoque,
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                preencherTabela();
                produtoSelecionado = null;
                jTable1.clearSelection();
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantidade inválida! Digite apenas números.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    private void removerEstoque() {
        if (produtoSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, 
                "Selecione um produto na tabela!",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        String input = JOptionPane.showInputDialog(
            this,
            "Remover quantas unidades do estoque de:\n" + produtoSelecionado.getNome() + 
            "\n\nEstoque atual: " + produtoSelecionado.getEstoque(),
            "Remover do Estoque",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                int quantidade = Integer.parseInt(input.trim());
                
                if (quantidade <= 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "A quantidade deve ser maior que zero!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                if (quantidade > produtoSelecionado.getEstoque()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Não há estoque suficiente!\nEstoque disponível: " + produtoSelecionado.getEstoque(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                
                int novoEstoque = produtoSelecionado.getEstoque() - quantidade;
                produtoSelecionado.setEstoque(novoEstoque);
                
                ProdutoDAO dao = new ProdutoDAO();
                dao.update(produtoSelecionado);
                
                JOptionPane.showMessageDialog(
                    this,
                    "Estoque atualizado com sucesso!\n" +
                    "Novo estoque: " + novoEstoque,
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                preencherTabela();
                produtoSelecionado = null;
                jTable1.clearSelection();
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantidade inválida! Digite apenas números.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
