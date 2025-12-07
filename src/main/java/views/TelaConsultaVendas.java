/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import java.awt.*; //importa minha classe de interface gráfica (font, color, ...)
import java.time.format.DateTimeFormatter; //serve para formatar minhas datas para que eu possa velas
import java.util.ArrayList; //serve para eu listar minhas vendas filtradas
import javax.swing.*; //serve para componentes de interface (jtable, jbutton, joptionPane, ...)
import javax.swing.table.DefaultTableModel; //serve como modelo de tabela para adicionar ou remover as linhas
import javax.swing.table.TableCellRenderer; //serve para personalizar as células da tabela
import model.bean.*; //importa todas as classes de bean para que eu possa trabalhar com elas
import model.dao.*; //importa todas as classes de dao para que eu possa trabalhar com elas


public class TelaConsultaVendas extends javax.swing.JInternalFrame {
    private DefaultTableModel modeloTabela;
    
    public TelaConsultaVendas() {
        initComponents();
        configurarTabela();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblVendas = new javax.swing.JTable();
        painelFiltros = new javax.swing.JPanel();
        txtStatus = new javax.swing.JLabel();
        cmbFiltroStatus = new javax.swing.JComboBox<>();
        btnFiltrar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Consultar Vendas");

        tblVendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Cliente", "Funcionário", "Data", "Valor Total", "Forma de Pagamento", "Status", "Visualizar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblVendas);

        painelFiltros.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Filtros", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

        javax.swing.GroupLayout painelFiltrosLayout = new javax.swing.GroupLayout(painelFiltros);
        painelFiltros.setLayout(painelFiltrosLayout);
        painelFiltrosLayout.setHorizontalGroup(
            painelFiltrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        painelFiltrosLayout.setVerticalGroup(
            painelFiltrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        txtStatus.setText("Status:");

        cmbFiltroStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Pendente", "Concluída", "Cancelada" }));

        btnFiltrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        btnAtualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(painelFiltros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtStatus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbFiltroStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                        .addComponent(btnAtualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painelFiltros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStatus)
                    .addComponent(cmbFiltroStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnFiltrar)
                    .addComponent(btnAtualizar))
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        filtrarVendas();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
        preencherTabela();
    }//GEN-LAST:event_btnAtualizarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JComboBox<String> cmbFiltroStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelFiltros;
    private javax.swing.JTable tblVendas;
    private javax.swing.JLabel txtStatus;
    // End of variables declaration//GEN-END:variables

    private void configurarTabela() {
        String[] colunas = {"ID", "Cliente", "Funcionário", "Data", "Valor Total", "Forma Pagamento", "Status", "Visualizar"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7; // Apenas coluna "Visualizar" é clicável
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 7 ? JButton.class : Object.class;
            }
        };
        tblVendas.setModel(modeloTabela);
        
        // configura a renderer e editor para botão Visualizar
        tblVendas.getColumn("Visualizar").setCellRenderer(new ButtonRenderer());
        tblVendas.getColumn("Visualizar").setCellEditor(new ButtonEditor(new JCheckBox()));
        
        // ajusta a larguras das colunas
        tblVendas.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        tblVendas.getColumnModel().getColumn(1).setPreferredWidth(200); // Cliente
        tblVendas.getColumnModel().getColumn(2).setPreferredWidth(150); // Funcionário
        tblVendas.getColumnModel().getColumn(3).setPreferredWidth(100); // Data
        tblVendas.getColumnModel().getColumn(4).setPreferredWidth(100); // Valor Total
        tblVendas.getColumnModel().getColumn(5).setPreferredWidth(120); // Forma Pagamento
        tblVendas.getColumnModel().getColumn(6).setPreferredWidth(100); // Status
        tblVendas.getColumnModel().getColumn(7).setPreferredWidth(100); // Visualizar
    }
    
    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        VendaDAO vendaDAO = new VendaDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
        
        ArrayList<Venda> vendas = vendaDAO.read();
        
        if (vendas != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (Venda v : vendas) {
                // buscar o nome do cliente
                Cliente cliente = clienteDAO.read(v.getIdCliente());
                String nomeCliente = cliente != null ? cliente.getNome() : "Cliente não encontrado";
                
                // buscar o nome do funcionário
                Funcionario funcionario = funcionarioDAO.read(v.getIdFuncionario());
                String nomeFuncionario = funcionario != null ? funcionario.getNome() : "Funcionário não encontrado";
                
                modeloTabela.addRow(new Object[]{
                    v.getIdVenda(),
                    nomeCliente,
                    nomeFuncionario,
                    v.getDataVenda().format(formatter),
                    String.format("R$ %.2f", v.getValorTotal()),
                    v.getFormaPagamento(),
                    v.getStatus(),
                    "Visualizar"
                });
            }
        }
    }
    
    private void filtrarVendas() {
        String statusFiltro = (String) cmbFiltroStatus.getSelectedItem();
        
        if (statusFiltro.equals("Todos")) {
            preencherTabela();
            return;
        }
        
        modeloTabela.setRowCount(0);
        VendaDAO vendaDAO = new VendaDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
        
        ArrayList<Venda> vendas = vendaDAO.read();
        
        if (vendas != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (Venda v : vendas) {
                if (v.getStatus().equals(statusFiltro)) {
                    Cliente cliente = clienteDAO.read(v.getIdCliente());
                    String nomeCliente = cliente != null ? cliente.getNome() : "Cliente não encontrado";
                    
                    Funcionario funcionario = funcionarioDAO.read(v.getIdFuncionario());
                    String nomeFuncionario = funcionario != null ? funcionario.getNome() : "Funcionário não encontrado";
                    
                    modeloTabela.addRow(new Object[]{
                        v.getIdVenda(),
                        nomeCliente,
                        nomeFuncionario,
                        v.getDataVenda().format(formatter),
                        String.format("R$ %.2f", v.getValorTotal()),
                        v.getFormaPagamento(),
                        v.getStatus(),
                        "Visualizar"
                    });
                }
            }
        }
    }
    
    private void visualizarDetalhes(int linha) {
        if (linha >= 0 && linha < modeloTabela.getRowCount()) {
            int idVenda = (int) modeloTabela.getValueAt(linha, 0);
            
            VendaDAO vendaDAO = new VendaDAO();
            Venda venda = vendaDAO.read(idVenda);
            
            if (venda != null) {
                ItemVendaDAO itemDAO = new ItemVendaDAO();
                ArrayList<ItemVenda> itens = itemDAO.readByVenda(idVenda);
                
                StringBuilder detalhes = new StringBuilder();
                detalhes.append("===== DETALHES DA VENDA #").append(idVenda).append(" =====\n\n");
                detalhes.append("Cliente: ").append(modeloTabela.getValueAt(linha, 1)).append("\n");
                detalhes.append("Funcionário: ").append(modeloTabela.getValueAt(linha, 2)).append("\n");
                detalhes.append("Data: ").append(modeloTabela.getValueAt(linha, 3)).append("\n");
                detalhes.append("Forma de Pagamento: ").append(venda.getFormaPagamento()).append("\n");
                detalhes.append("Status: ").append(venda.getStatus()).append("\n\n");
                detalhes.append("===== ITENS DA VENDA =====\n\n");
                
                if (itens != null && !itens.isEmpty()) {
                    ProdutoDAO produtoDAO = new ProdutoDAO();
                    
                    for (ItemVenda item : itens) {
                        Produto produto = produtoDAO.read(item.getIdProduto());
                        String nomeProduto = produto != null ? produto.getNome() : "Produto não encontrado";
                        
                        detalhes.append("• ").append(nomeProduto).append("\n");
                        detalhes.append("  Quantidade: ").append(item.getQuantidade()).append("\n");
                        detalhes.append("  Preço Unit.: R$ ").append(String.format("%.2f", item.getPrecoUnitario())).append("\n");
                        detalhes.append("  Subtotal: R$ ").append(String.format("%.2f", item.getSubtotal())).append("\n\n");
                    }
                }
                
                detalhes.append("===== TOTAL: R$ ").append(String.format("%.2f", venda.getValorTotal())).append(" =====");
                
                JTextArea textArea = new JTextArea(detalhes.toString());
                textArea.setEditable(false);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
                
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(500, 400));
                
                JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Detalhes da Venda #" + idVenda,
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }
    
    // Classes auxiliares para o botão Visualizar na tabela
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "Visualizar" : value.toString());
            return this;
        }
    }
    
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean isPushed;
        private int editingRow;
        
        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value == null) ? "Visualizar" : value.toString();
            button.setText(label);
            isPushed = true;
            editingRow = row;
            return button;
        }
        
        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                visualizarDetalhes(editingRow);
            }
            isPushed = false;
            return label;
        }
        
        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }
}
