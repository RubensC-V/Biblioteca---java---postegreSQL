-- 1. Criar o banco de dados
CREATE DATABASE biblioteca;

-- Conectar ao banco recém-criado
\c biblioteca;

-- 2. Criar o usuário para a aplicação (se ainda não existir)
CREATE USER biblioteca_user WITH PASSWORD 'senha123';

-- 3. Conceder permissões
GRANT ALL PRIVILEGES ON DATABASE biblioteca TO biblioteca_user;

-- 4. Criar tabelas

-- Tabela de Usuários
CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

-- Inserir usuarios na tabela
INSERT INTO usuarios (nome, email) VALUES (?, ?);

-- Listar usuários
SELECT * FROM usuarios;

-- Total de usuários
SELECT COUNT(*) AS total_usuarios FROM usuarios;

-- Tabela de Livros
CREATE TABLE livros (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(50) NOT NULL,
    ano INT
);

-- Inserir livros na tabela
INSERT INTO livros (titulo, autor, ano) VALUES (?, ?, ?);

-- Listar livros
SELECT * FROM livros;

-- Total de livros
SELECT COUNT(*) AS total_livros FROM livros;

-- Tabela de Empréstimos
CREATE TABLE emprestimos (
    id SERIAL PRIMARY KEY,
    usuario_id INT NOT NULL,
    livro_id INT NOT NULL,
    data_emprestimo DATE DEFAULT CURRENT_DATE,
    data_devolucao DATE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios (id) ON DELETE CASCADE,
    FOREIGN KEY (livro_id) REFERENCES livros (id) ON DELETE CASCADE
);

--Cadastrar empréstimos
INSERT INTO emprestimos (usuario_id, livro_id) VALUES (?, ?);

-- Listar empréstimos
SELECT * FROM emprestimos;

-- Total de empréstimos ativos
SELECT COUNT(*) AS total_emprestimos FROM emprestimos;

-- 5. Garantir permissões para o usuário
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO biblioteca_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO biblioteca_user;