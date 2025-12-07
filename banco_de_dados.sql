-- Floricultura do Vitão
-- Criação do Banco de Dados
CREATE DATABASE IF NOT EXISTS bd_floricultura_vitao;
USE bd_floricultura_vitao;

CREATE TABLE IF NOT EXISTS CLIENTES (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(15),
    email VARCHAR(100),
    endereco VARCHAR(200),
    data_cadastro DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS FUNCIONARIOS (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    cargo VARCHAR(50),
    salario DECIMAL(10,2),
    telefone VARCHAR(15),
    data_admissao DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS FORNECEDORES (
    id_fornecedor INT AUTO_INCREMENT PRIMARY KEY,
    nome_empresa VARCHAR(100) NOT NULL,
    cnpj VARCHAR(18) NOT NULL UNIQUE,
    telefone VARCHAR(15),
    email VARCHAR(100),
    endereco VARCHAR(200),
    contato VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS PRODUTOS (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    categoria VARCHAR(50) NOT NULL,
    preco_venda DECIMAL(10,2) NOT NULL,
    estoque INT NOT NULL DEFAULT 0,
    unidade_medida VARCHAR(20) DEFAULT 'Unidade',
    data_cadastro DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS PRODUTO_FORNECEDOR (
    id_prod_forn INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT NOT NULL,
    id_fornecedor INT NOT NULL,
    preco_fornecimento DECIMAL(10,2) NOT NULL,
    data_ultima_compra DATE,
    FOREIGN KEY (id_produto) REFERENCES PRODUTOS(id_produto) ON DELETE CASCADE,
    FOREIGN KEY (id_fornecedor) REFERENCES FORNECEDORES(id_fornecedor) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS VENDAS (
    id_venda INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_funcionario INT NOT NULL,
    data_venda DATETIME NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    forma_pagamento VARCHAR(50),
    status VARCHAR(20) DEFAULT 'Pendente',
    FOREIGN KEY (id_cliente) REFERENCES CLIENTES(id_cliente),
    FOREIGN KEY (id_funcionario) REFERENCES FUNCIONARIOS(id_funcionario)
);

CREATE TABLE IF NOT EXISTS ITENS_VENDA (
    id_item_venda INT AUTO_INCREMENT PRIMARY KEY,
    id_venda INT NOT NULL,
    id_produto INT NOT NULL,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_venda) REFERENCES VENDAS(id_venda) ON DELETE CASCADE,
    FOREIGN KEY (id_produto) REFERENCES PRODUTOS(id_produto)
);

-- Dados de Exemplo
INSERT INTO CLIENTES (nome, cpf, telefone, email, endereco, data_cadastro) VALUES
('Alexandre Aires', '123.456.789-07', '(42) 99102-0214', 'alexandrealeixoif@gmail.com', 'Rua das Flores, 123', '2025-01-15'),
('Nicolas Gabriel', '987.654.321-00', '(42) 98407-5645', 'nicolassg121@gmail.com', 'Av. Jardim, 456', '2025-02-20');

INSERT INTO FUNCIONARIOS (nome, cpf, cargo, salario, telefone, data_admissao) VALUES
('Demerson Sembraski', '111.222.333-44', 'Vendedor', 2500.00, '(42) 99844-6781', '2024-06-01'),
('Vitão', '555.666.777-88', 'Gerente', 4500.00, '(42) 99806-1234', '2023-01-10');

INSERT INTO FORNECEDORES (nome_empresa, cnpj, telefone, email, endereco, contato) VALUES
('Flora Distribuidora LTDA', '12.345.678/0001-90', '(42) 98411-2985', 'contato@flora.com', 'Av. Industrial, 789', 'Kawan Dias'),
('Verde Vida Fornecimentos', '98.765.432/0001-10', '(42) 98429-5433', 'vendas@verdevida.com', 'Rua Comercial, 321', 'Max de Jesus');

INSERT INTO PRODUTOS (nome, descricao, categoria, preco_venda, estoque, unidade_medida, data_cadastro) VALUES
('Girassol Sol Noturno', 'Girassol com pétalas em múltiplas tonalidades e crescimento acelerado, atingindo em média 2 metros de altura', 'Plantas', 15.00, 50, 'Unidade', '2025-01-01'),
('NPK', 'Fertilizante completo 10-10-10', 'Fertilizantes', 20.00, 30, 'Kg', '2025-01-01'),
('Terra Vegetal', 'Terra adubada para plantio', 'Terra Vegetal', 17.00, 100, 'Pacote', '2025-01-01'),
('Vaso Filtrado', 'Vaso com sistema de filtragem que permite reutilizar a água que escoa do vaso', 'Vasos', 10.00, 30, 'Unidade', '2024-01-01'),
('Enxada', 'Enxada simples e eficiente, pronta para a ação!', 'Acessórios', 20.00, 20, 'Unidade', '2025-01-05');

INSERT INTO PRODUTO_FORNECEDOR (id_produto, id_fornecedor, preco_fornecimento, data_ultima_compra) VALUES
(1, 1, 8.00, '2025-01-10'),
(2, 2, 12.00, '2025-01-12'),
(3, 2, 10.00, '2025-01-12'),
(4, 1, 5.00, '2025-01-15'),
(5, 1, 10.00, '2025-01-15');

INSERT INTO VENDAS (id_cliente, id_funcionario, data_venda, valor_total, forma_pagamento, status) VALUES
(1, 1, '2025-01-20 14:30:00', 75.00, 'Cartão de Crédito', 'Concluída'),
(2, 1, '2025-01-22 10:15:00', 64.00, 'Dinheiro', 'Concluída');

INSERT INTO ITENS_VENDA (id_venda, id_produto, quantidade, preco_unitario, subtotal) VALUES
(1, 1, 3, 15.00, 45.00),
(1, 4, 1, 10.00, 10.00),
(1, 2, 1, 20.00, 20.00),
(2, 3, 2, 17.00, 34.00),
(2, 1, 2, 15.00, 30.00);