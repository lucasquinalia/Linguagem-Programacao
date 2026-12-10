CREATE TABLE IF NOT EXISTS produto (
 id INT AUTO_INCREMENT PRIMARY KEY,
 tipo VARCHAR(10) NOT NULL, -- JOGO ou DLC
 nome VARCHAR(255) NOT NULL,
 desenvolvedora VARCHAR(255) NOT NULL,
 categoria VARCHAR(20) NOT NULL,
 preco DECIMAL(10, 2) NOT NULL,
 qtd_vendida INT NOT NULL,
 jogo_base VARCHAR(255) -- preenchido apenas para DLC
);
