CREATE TABLE IF NOT EXISTS Pessoa (
	id_pessoa SERIAL PRIMARY KEY NOT NULL,
	nome VARCHAR(255) NOT NULL,
	endereco TEXT NOT NULL,
	telefone VARCHAR(20) NOT NULL,
	email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS Professor (
	id_professor SERIAL PRIMARY KEY NOT NULL,
	matricula VARCHAR(50) UNIQUE NOT NULL,
	id_pessoa INT,
	CONSTRAINT fk_professor FOREIGN KEY (id_pessoa) REFERENCES Pessoa(id_pessoa)
);

CREATE TABLE IF NOT EXISTS Aluno (
	id_aluno SERIAL PRIMARY KEY NOT NULL,
	matricula VARCHAR(50) UNIQUE NOT NULL,
	nome_pai VARCHAR(255) NOT NULL,
	nome_mae VARCHAR(255) NOT NULL,
	id_pessoa INT,
	CONSTRAINT fk_aluno FOREIGN KEY (id_pessoa) REFERENCES Pessoa(id_pessoa)
);

CREATE TABLE IF NOT EXISTS Disciplina (
	id_disciplina SERIAL PRIMARY KEY NOT NULL,
	nome_disciplina VARCHAR(100) UNIQUE NOT NULL,
	id_professor INT,
	CONSTRAINT fk_disciplina FOREIGN KEY (id_professor) REFERENCES Professor(id_professor)
);

CREATE TABLE IF NOT EXISTS Periodo (
	id_periodo SERIAL PRIMARY KEY NOT NULL,
	nome_periodo VARCHAR(255) UNIQUE NOT NULL
);


CREATE TABLE IF NOT EXISTS Turma (
	id_turma SERIAL PRIMARY KEY NOT NULL,
	nome_turma VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS Diario (
	id_diario SERIAL PRIMARY KEY NOT NULL,
	status BOOLEAN NOT NULL,
	id_aluno INT,
	id_disciplina INT,
	id_periodo INT,
	id_turma INT,
	CONSTRAINT fk_alunoDiario FOREIGN KEY (id_aluno) REFERENCES Aluno(id_aluno),
	CONSTRAINT fk_disciplinaDiario FOREIGN KEY (id_disciplina) REFERENCES Disciplina(id_disciplina),
	CONSTRAINT fk_periodoDiario FOREIGN KEY (id_periodo) REFERENCES Periodo(id_periodo),
	CONSTRAINT fk_turmaDiario FOREIGN KEY (id_turma) REFERENCES Turma(id_turma)
);

CREATE TABLE IF NOT EXISTS Nota (
	id_nota SERIAL PRIMARY KEY NOT NULL,
	nota REAL NOT NULL,
	id_diario INT NOT NULL,
	CONSTRAINT fk_diario_nota FOREIGN KEY (id_diario) REFERENCES Diario(id_diario)
);