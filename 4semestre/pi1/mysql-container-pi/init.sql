-- Executado só na primeira subida do container (volume vazio).
-- Banco "pi" e usuário "aluno" são criados pelo docker-compose.yaml.

CREATE TABLE municipio (
    cod_ibge      INTEGER      NOT NULL,
    nome          VARCHAR(100) NOT NULL,
    uf            CHAR(2)      NOT NULL,
    PRIMARY KEY (cod_ibge)
);

CREATE TABLE capitulo_cid (
    num_capitulo  INTEGER      NOT NULL,
    descricao     VARCHAR(255) NOT NULL,
    PRIMARY KEY (num_capitulo)
);

CREATE TABLE categoria_cid (
    cod_cid       VARCHAR(4)   NOT NULL,
    descricao     VARCHAR(255) NOT NULL,
    num_capitulo  INTEGER      NOT NULL,
    PRIMARY KEY (cod_cid),
    FOREIGN KEY (num_capitulo) REFERENCES capitulo_cid (num_capitulo)
);

CREATE TABLE internacao (
    num_aih       VARCHAR(13)   NOT NULL,
    dt_internacao DATE          NOT NULL,
    dt_saida      DATE,
    idade         INTEGER,
    sexo          CHAR(1),
    valor_total   DECIMAL(10,2),
    obito         BOOLEAN,
    cod_ibge      INTEGER       NOT NULL,
    cod_cid       VARCHAR(4)    NOT NULL,
    PRIMARY KEY (num_aih),
    FOREIGN KEY (cod_ibge) REFERENCES municipio (cod_ibge),
    FOREIGN KEY (cod_cid)  REFERENCES categoria_cid (cod_cid)
);

CREATE TABLE diagnostico_secundario (
    num_aih       VARCHAR(13)  NOT NULL,
    cod_cid       VARCHAR(4)   NOT NULL,
    PRIMARY KEY (num_aih, cod_cid),
    FOREIGN KEY (num_aih) REFERENCES internacao (num_aih),
    FOREIGN KEY (cod_cid) REFERENCES categoria_cid (cod_cid)
);

CREATE TABLE estacao (
    cod_estacao   VARCHAR(10)   NOT NULL,
    nome          VARCHAR(100)  NOT NULL,
    latitude      DECIMAL(9,6),
    longitude     DECIMAL(9,6),
    PRIMARY KEY (cod_estacao)
);

CREATE TABLE cobertura_estacao (
    cod_estacao   VARCHAR(10)  NOT NULL,
    cod_ibge      INTEGER      NOT NULL,
    PRIMARY KEY (cod_estacao, cod_ibge),
    FOREIGN KEY (cod_estacao) REFERENCES estacao (cod_estacao),
    FOREIGN KEY (cod_ibge)    REFERENCES municipio (cod_ibge)
);

CREATE TABLE medicao_climatica (
    cod_estacao   VARCHAR(10)  NOT NULL,
    data          DATE         NOT NULL,
    temp_min      DECIMAL(4,1),
    temp_max      DECIMAL(4,1),
    precipitacao  DECIMAL(6,1),
    umidade       DECIMAL(5,1),
    PRIMARY KEY (cod_estacao, data),
    FOREIGN KEY (cod_estacao) REFERENCES estacao (cod_estacao)
);

CREATE TABLE modelo (
    id_modelo     INTEGER      NOT NULL,
    algoritmo     VARCHAR(50)  NOT NULL,
    versao        VARCHAR(20)  NOT NULL,
    dt_treino     DATE         NOT NULL,
    mae           DECIMAL(10,4),
    PRIMARY KEY (id_modelo)
);

CREATE TABLE previsao (
    id_previsao    INTEGER       NOT NULL,
    id_modelo      INTEGER       NOT NULL,
    cod_ibge       INTEGER       NOT NULL,
    num_capitulo   INTEGER,
    dt_alvo        DATE          NOT NULL,
    horizonte      INTEGER       NOT NULL,
    valor_previsto DECIMAL(10,2) NOT NULL,
    lim_inferior   DECIMAL(10,2),
    lim_superior   DECIMAL(10,2),
    PRIMARY KEY (id_previsao),
    FOREIGN KEY (id_modelo)    REFERENCES modelo (id_modelo),
    FOREIGN KEY (cod_ibge)     REFERENCES municipio (cod_ibge),
    FOREIGN KEY (num_capitulo) REFERENCES capitulo_cid (num_capitulo)
);
