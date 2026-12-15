-- usuários padrão para autenticação
INSERT INTO usuarios (usuario, senha, papel) VALUES ('vendedor', '123456', 'VENDEDOR');
INSERT INTO usuarios (usuario, senha, papel) VALUES ('cliente', '123456', 'CLIENTE');

-- veículos disponíveis
INSERT INTO veiculos (marca, modelo, ano, cor, preco, status, data_cadastro, data_ultima_alteracao) 
VALUES ('Toyota', 'Corolla', 2022, 'Preto', 120000.00, 'DISPONIVEL', '2026-01-10 10:00:00', '2026-01-10 10:00:00');

INSERT INTO veiculos (marca, modelo, ano, cor, preco, status, data_cadastro, data_ultima_alteracao) 
VALUES ('Honda', 'Civic', 2023, 'Prata', 135000.00, 'DISPONIVEL', '2026-02-15 14:30:00', '2026-02-15 14:30:00');

INSERT INTO veiculos (marca, modelo, ano, cor, preco, status, data_cadastro, data_ultima_alteracao) 
VALUES ('Volkswagen', 'Golf GTI', 2021, 'Vermelho', 150000.00, 'DISPONIVEL', '2026-03-05 09:15:00', '2026-03-05 09:15:00');

-- veículos vendidos
INSERT INTO veiculos (marca, modelo, ano, cor, preco, status, data_cadastro, data_ultima_alteracao) 
VALUES ('Chevrolet', 'Onix', 2024, 'Branco', 85000.00, 'VENDIDO', '2026-04-20 11:00:00', '2026-05-12 16:45:00');

INSERT INTO veiculos (marca, modelo, ano, cor, preco, status, data_cadastro, data_ultima_alteracao) 
VALUES ('Hyundai', 'HB20', 2023, 'Azul', 78000.00, 'VENDIDO', '2026-05-01 13:20:00', '2026-06-10 10:10:00');

--- historicos ---
-- Veículos Disponíveis (Apenas Cadastro)
INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (1, 'CADASTRO', 'Cadastro inicial: Marca=Toyota, Modelo=Corolla, Ano=2022, Cor=Preto, Preço=R$120000.00', '2026-01-10 10:00:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (2, 'CADASTRO', 'Cadastro inicial: Marca=Honda, Modelo=Civic, Ano=2023, Cor=Prata, Preço=R$135000.00', '2026-02-15 14:30:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (3, 'CADASTRO', 'Cadastro inicial: Marca=Volkswagen, Modelo=Golf GTI, Ano=2021, Cor=Vermelho, Preço=R$150000.00', '2026-03-05 09:15:00');

-- Veículos Vendidos (Cadastro e depois Venda)
INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (4, 'CADASTRO', 'Cadastro inicial: Marca=Chevrolet, Modelo=Onix, Ano=2024, Cor=Branco, Preço=R$85000.00', '2026-04-20 11:00:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (4, 'RESERVA', 'Veículo reservado aguardando pagamento. Código: 123456', '2026-05-12 16:30:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (4, 'VENDA', 'Venda efetivada para o cliente: Carlos Silva (CPF: 11122233344). Valor final: R$85000.00', '2026-05-12 16:45:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (5, 'CADASTRO', 'Cadastro inicial: Marca=Hyundai, Modelo=HB20, Ano=2023, Cor=Azul, Preço=R$78000.00', '2026-05-01 13:20:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (5, 'RESERVA', 'Veículo reservado aguardando pagamento. Código: 654321', '2026-06-10 09:50:00');

INSERT INTO historicos_alteracao (veiculo_id, tipo_alteracao, descricao, data_hora)
VALUES (5, 'VENDA', 'Venda efetivada para a cliente: Mariana Souza (CPF: 99988877766). Valor final: R$78000.00', '2026-06-10 10:10:00');

-- intenções de compra e registros de vendas correspondentes
INSERT INTO intencoes_compra (veiculo_id, cpf_cliente, nome_cliente, telefone_cliente, data_intencao, status)
VALUES (4, '11122233344', 'Carlos Silva', '11988887777', '2026-05-10 09:00:00', 'APROVADA');

INSERT INTO pagamentos (codigo_pagamento, intencao_compra_id, veiculo_id, cpf_cliente, nome_cliente, telefone_cliente, valor, status, data_criacao, data_atualizacao)
VALUES ('123456', 1, 4, '11122233344', 'Carlos Silva', '11988887777', 85000.00, 'EFETUADO', '2026-05-12 16:30:00', '2026-05-12 16:45:00');

INSERT INTO vendas (veiculo_id, intencao_compra_id, cpf_comprador, nome_cliente, telefone_cliente, valor_venda, data_venda)
VALUES (4, 1, '11122233344', 'Carlos Silva', '11988887777', 85000.00, '2026-05-12 16:45:00');

--
INSERT INTO intencoes_compra (veiculo_id, cpf_cliente, nome_cliente, telefone_cliente, data_intencao, status)
VALUES (5, '99988877766', 'Mariana Souza', '11977776666', '2026-06-08 11:00:00', 'APROVADA');

INSERT INTO pagamentos (codigo_pagamento, intencao_compra_id, veiculo_id, cpf_cliente, nome_cliente, telefone_cliente, valor, status, data_criacao, data_atualizacao)
VALUES ('654321', 2, 5, '99988877766', 'Mariana Souza', '11977776666', 78000.00, 'EFETUADO', '2026-06-10 09:50:00', '2026-06-10 10:10:00');

INSERT INTO vendas (veiculo_id, intencao_compra_id, cpf_comprador, nome_cliente, telefone_cliente, valor_venda, data_venda)
VALUES (5, 2, '99988877766', 'Mariana Souza', '11977776666', 78000.00, '2026-06-10 10:10:00');
