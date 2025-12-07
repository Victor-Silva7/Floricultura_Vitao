/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package views;
import java.awt.*; //importa as classes de interface gráfica (font, color, ...)
import java.time.LocalDateTime; //serve para mostrar a data e hora atual da venda
import java.util.ArrayList; //lista dinâmica dos itens da venda
import java.util.HashMap; //serve para armazenar produtos adicionados temporariamente
import java.util.Map; //interface do HashMap
import javax.swing.*; //componentes swing (jtable, jbutton, jcomboBox, joptionPane, ...)
import javax.swing.table.DefaultTableModel; //modelo da tabela de itens da venda
import javax.swing.table.TableCellRenderer; //personaliza células da tabela
import model.bean.*; //importa todas as classes de bean para que eu possa trabalhar com elas
import model.dao.*; //importa todas as classes de dao para que eu possa trabalhar com elas

public class TelaVenda extends javax.swing.JInternalFrame {
    private DefaultTableModel modeloItens;
    private ArrayList<ItemVenda> listaItens;
    private Map<Integer, Produto> mapaProdutos;
    private double valorTotal = 0.0;
    
    public TelaVenda() {
        initComponents();
        configurarTabela();
        carregarClientes();
        carregarFuncionarios();
        carregarProdutos();
        listaItens = new ArrayList<>();
        valorTotal = 0.0;
        atualizarTotal();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        txtVendedor = new javax.swing.JLabel();
        cmbVendedor = new javax.swing.JComboBox<>();
        txtFormaPagamento = new javax.swing.JLabel();
        cmbFormaPagamento = new javax.swing.JComboBox<>();
        txtStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        txtProduto = new javax.swing.JLabel();
        cmbProduto = new javax.swing.JComboBox<>();
        txtQuantidade = new javax.swing.JLabel();
        spnQuantidade = new javax.swing.JSpinner();
        btnAdicionar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        painelRodape = new javax.swing.JPanel();
        txtTotal = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Nova Venda");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Informações da Venda", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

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

        txtCliente.setText("Cliente:");

        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alexandre Aires", "Nicolas Gabriel" }));

        txtVendedor.setText("Vendedor:");

        cmbVendedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Demerson Sembraski", "Vitão" }));

        txtFormaPagamento.setText("Forma de Pagamento:");

        cmbFormaPagamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dinheiro", "Cartão de Crédito", "Cartão de Débito", "PIX" }));

        txtStatus.setText("Status:");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pendente", "Concluída", "Cancelada" }));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Adicionar Produto ao Carrinho", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 36))); // NOI18N

        txtProduto.setText("Produto:");

        cmbProduto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Girassol Sol Noturno", "NPK", "Terra Vegetal", "Vaso Filtrado", "Enxada" }));
        cmbProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbProdutoActionPerformed(evt);
            }
        });

        txtQuantidade.setText("Quantidade:");

        spnQuantidade.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));
        spnQuantidade.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnQuantidadeStateChanged(evt);
            }
        });

        btnAdicionar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdicionar.setText("Adicionar ao Carrinho");
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAdicionar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtQuantidade)
                            .addComponent(txtProduto))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbProduto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(spnQuantidade))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProduto)
                    .addComponent(cmbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQuantidade)
                    .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnAdicionar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Produto", "Quantidade", "Preço Unit.", "Subtotal", "Remover"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        txtTotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtTotal.setText("Total: R$ 0,00");

        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnFinalizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnFinalizar.setText("Finalizar Venda");
        btnFinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout painelRodapeLayout = new javax.swing.GroupLayout(painelRodape);
        painelRodape.setLayout(painelRodapeLayout);
        painelRodapeLayout.setHorizontalGroup(
            painelRodapeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelRodapeLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(painelRodapeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painelRodapeLayout.createSequentialGroup()
                        .addComponent(txtTotal)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(painelRodapeLayout.createSequentialGroup()
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                        .addComponent(btnFinalizar, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        painelRodapeLayout.setVerticalGroup(
            painelRodapeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelRodapeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtTotal)
                .addGap(18, 18, 18)
                .addGroup(painelRodapeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnFinalizar))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(painelRodape, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFormaPagamento)
                            .addComponent(txtStatus)
                            .addComponent(txtVendedor)
                            .addComponent(txtCliente))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbFormaPagamento, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbVendedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCliente)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtVendedor)
                    .addComponent(cmbVendedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFormaPagamento)
                    .addComponent(cmbFormaPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(painelRodape, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProdutoActionPerformed
        atualizarPreco();
    }//GEN-LAST:event_cmbProdutoActionPerformed

    private void spnQuantidadeStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnQuantidadeStateChanged
        atualizarPreco();
    }//GEN-LAST:event_spnQuantidadeStateChanged

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
        adicionarItem();
    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int confirmacao = JOptionPane.showConfirmDialog(
            this, 
            "Deseja cancelar esta venda?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
    );
    if (confirmacao == JOptionPane.YES_OPTION) {
        dispose();
    }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed
        finalizarVenda();
    }//GEN-LAST:event_btnFinalizarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JComboBox<String> cmbFormaPagamento;
    private javax.swing.JComboBox<String> cmbProduto;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JComboBox<String> cmbVendedor;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel painelRodape;
    private javax.swing.JSpinner spnQuantidade;
    private javax.swing.JLabel txtCliente;
    private javax.swing.JLabel txtFormaPagamento;
    private javax.swing.JLabel txtProduto;
    private javax.swing.JLabel txtQuantidade;
    private javax.swing.JLabel txtStatus;
    private javax.swing.JLabel txtTotal;
    private javax.swing.JLabel txtVendedor;
    // End of variables declaration//GEN-END:variables

    private void configurarTabela() {
    String[] colunas = {"ID Produto", "Produto", "Quantidade", "Preço Unit.", "Subtotal", "Remover"};
    modeloItens = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 5; // Apenas coluna "Remover" é clicável
        }
        
        @Override
        public Class<?> getColumnClass(int column) {
            return column == 5 ? JButton.class : Object.class;
        }
    };
    jTable1.setModel(modeloItens);
    
    // configura o renderer e editor para botão Remover
    jTable1.getColumn("Remover").setCellRenderer(new ButtonRenderer());
    jTable1.getColumn("Remover").setCellEditor(new ButtonEditor(new JCheckBox()));
    
    jTable1.getColumnModel().getColumn(0).setMinWidth(0);
    jTable1.getColumnModel().getColumn(0).setMaxWidth(0);
    jTable1.getColumnModel().getColumn(0).setWidth(0);
}

private void carregarClientes() {
    ClienteDAO dao = new ClienteDAO();
    ArrayList<Cliente> clientes = dao.read();
    
    cmbCliente.removeAllItems();
    cmbCliente.addItem("Selecione um cliente...");
    
    for (Cliente c : clientes) {
        cmbCliente.addItem(c.getIdCliente() + " - " + c.getNome());
    }
}

private void carregarFuncionarios() {
    FuncionarioDAO dao = new FuncionarioDAO();
    ArrayList<Funcionario> funcionarios = dao.read();
    
    cmbVendedor.removeAllItems();
    cmbVendedor.addItem("Selecione um funcionário...");
    
    for (Funcionario f : funcionarios) {
        cmbVendedor.addItem(f.getIdFuncionario() + " - " + f.getNome());
    }
}

private void carregarProdutos() {
    ProdutoDAO dao = new ProdutoDAO();
    ArrayList<Produto> produtos = dao.read();
    
    mapaProdutos = new HashMap<>();
    cmbProduto.removeAllItems();
    cmbProduto.addItem("Selecione um produto...");
    
    for (Produto p : produtos) {
        if (p.getEstoque() > 0) {
            cmbProduto.addItem(p.getIdProduto() + " - " + p.getNome() + " (Estoque: " + p.getEstoque() + ")");
            mapaProdutos.put(p.getIdProduto(), p);
        }
    }
}

private void atualizarPreco() {
    // este método Não faz nada visualmente
    // apenas valida internamente para o método adicionarItem()
}

private void adicionarItem() {
    // minhas validações
    if (cmbProduto.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Selecione um produto!");
        return;
    }
    
    String itemSelecionado = (String) cmbProduto.getSelectedItem();
    int idProduto = Integer.parseInt(itemSelecionado.split(" - ")[0]);
    Produto produto = mapaProdutos.get(idProduto);
    
    int quantidade = (int) spnQuantidade.getValue();
    
    if (quantidade <= 0) {
        JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero!");
        return;
    }
    
    if (quantidade > produto.getEstoque()) {
        JOptionPane.showMessageDialog(this, 
            "Estoque insuficiente! Disponível: " + produto.getEstoque());
        return;
    }
    
    // verifica se produto já está na lista
    for (int i = 0; i < modeloItens.getRowCount(); i++) {
        int idNaTabela = (int) modeloItens.getValueAt(i, 0);
        if (idNaTabela == idProduto) {
            int qtdAtual = (int) modeloItens.getValueAt(i, 2);
            int novaQtd = qtdAtual + quantidade;
            
            if (novaQtd > produto.getEstoque()) {
                JOptionPane.showMessageDialog(this, 
                    "Estoque insuficiente! Disponível: " + produto.getEstoque());
                return;
            }
            
            modeloItens.setValueAt(novaQtd, i, 2);
            double novoSubtotal = produto.getPrecoVenda() * novaQtd;
            modeloItens.setValueAt(String.format("R$ %.2f", novoSubtotal), i, 4);
            
            calcularTotal();
            limparCamposProduto();
            return;
        }
    }
    
    // adiciona o novo item na Tabela
    double subtotal = produto.getPrecoVenda() * quantidade;
    
    modeloItens.addRow(new Object[]{
        produto.getIdProduto(),
        produto.getNome(),
        quantidade,
        String.format("R$ %.2f", produto.getPrecoVenda()),
        String.format("R$ %.2f", subtotal),
        "Remover"
    });
    
    calcularTotal();
    limparCamposProduto();
}

private void removerItem(int linha) {
    if (linha >= 0 && linha < modeloItens.getRowCount()) {
        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja remover este item?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            modeloItens.removeRow(linha);
            calcularTotal();
        }
    }
}

private void calcularTotal() {
    valorTotal = 0.0;
    
    for (int i = 0; i < modeloItens.getRowCount(); i++) {
        String subtotalStr = (String) modeloItens.getValueAt(i, 4);
        subtotalStr = subtotalStr.replace("R$ ", "").replace(",", ".");
        valorTotal += Double.parseDouble(subtotalStr);
    }
    
    atualizarTotal();
}

private void atualizarTotal() {
    txtTotal.setText(String.format("Total: R$ %.2f", valorTotal));
}

private void limparCamposProduto() {
    cmbProduto.setSelectedIndex(0);
    spnQuantidade.setValue(1);
}

private void finalizarVenda() {
    // Validações
    if (cmbCliente.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Selecione um cliente!");
        return;
    }
    
    if (cmbVendedor.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Selecione um funcionário!");
        return;
    }
    
    if (modeloItens.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "Adicione pelo menos um produto!");
        return;
    }
    
    if (cmbFormaPagamento.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Selecione a forma de pagamento!");
        return;
    }
    
    try {
        // extrair Ids
        String clienteStr = (String) cmbCliente.getSelectedItem();
        int idCliente = Integer.parseInt(clienteStr.split(" - ")[0]);
        
        String funcionarioStr = (String) cmbVendedor.getSelectedItem();
        int idFuncionario = Integer.parseInt(funcionarioStr.split(" - ")[0]);
        
        // cria o objeto Venda
        Venda venda = new Venda();
        venda.setIdCliente(idCliente);
        venda.setIdFuncionario(idFuncionario);
        venda.setDataVenda(LocalDateTime.now());
        venda.setValorTotal(valorTotal);
        venda.setFormaPagamento((String) cmbFormaPagamento.getSelectedItem());
        venda.setStatus((String) cmbStatus.getSelectedItem());
        
        // salvar a venda no banco
        VendaDAO vendaDAO = new VendaDAO();
        int idVenda = vendaDAO.create(venda);
        
        if (idVenda > 0) {
            // salvar os itens da venda
            ItemVendaDAO itemDAO = new ItemVendaDAO();
            ProdutoDAO produtoDAO = new ProdutoDAO();
            
            for (int i = 0; i < modeloItens.getRowCount(); i++) {
                int idProduto = (int) modeloItens.getValueAt(i, 0);
                int quantidade = (int) modeloItens.getValueAt(i, 2);
                
                String precoStr = (String) modeloItens.getValueAt(i, 3);
                precoStr = precoStr.replace("R$ ", "").replace(",", ".");
                double precoUnitario = Double.parseDouble(precoStr);
                
                String subtotalStr = (String) modeloItens.getValueAt(i, 4);
                subtotalStr = subtotalStr.replace("R$ ", "").replace(",", ".");
                double subtotal = Double.parseDouble(subtotalStr);
                
                // Cria o item da venda
                ItemVenda item = new ItemVenda();
                item.setIdVenda(idVenda);
                item.setIdProduto(idProduto);
                item.setQuantidade(quantidade);
                item.setPrecoUnitario(precoUnitario);
                item.setSubtotal(subtotal);
                
                itemDAO.create(item);
                
                // atualizar o estoque
                Produto produto = produtoDAO.read(idProduto);
                produto.setEstoque(produto.getEstoque() - quantidade);
                produtoDAO.update(produto);
            }
            
            JOptionPane.showMessageDialog(this, 
                "Venda realizada com sucesso!\nNº da Venda: " + idVenda,
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Erro ao finalizar venda!",
                "Erro",
                JOptionPane.ERROR_MESSAGE);
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Erro ao processar venda: " + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

// classes auxiliares para o botão Remover na tabela
class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "Remover" : value.toString());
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
        label = (value == null) ? "Remover" : value.toString();
        button.setText(label);
        isPushed = true;
        editingRow = row;
        return button;
    }
    
    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            removerItem(editingRow);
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
