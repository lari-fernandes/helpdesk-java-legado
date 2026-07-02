create table setor(
idsetor bigint auto_increment,
nome varchar(50) not null,
andar int not null,
sala int not null,
primary key(idSetor));

create table tecnico(
matriculatecnico bigint auto_increment,
nome varchar(50) not null,
ramal int not null,
especialidade varchar(50) not null,
primary key(matriculatecnico));

create table funcionario(
    matriculafuncionario bigint auto_increment,
    nome varchar(30) not null,
    idsetor bigint, 
    ramal int not null,
    primary key(matriculafuncionario),
    foreign key(idsetor) references setor(idsetor)
);

create table chamado(
    solicitacao bigint auto_increment,
    prioridade varchar(30) not null,
    matriculafuncionario bigint,
    grupo varchar(30) not null,
    resumo varchar(50) not null,
    matriculatecnico bigint,
    primary key(solicitacao),
    foreign key(matriculafuncionario) references funcionario(matriculafuncionario),
    foreign key(matriculatecnico) references tecnico(matriculatecnico)
);

insert into setor (idsetor, nome, andar, sala)
values  (null,"Ouvidoria", 1, 105),
        (null,"Administração",4,404),
        (null,"Financeiro",9, 905),
        (null,"Compras",5, 501),
        (null,"Marketing",3 ,302),
        (null,"Tecnologia da Informação",1, 101),
        (null,"Serviços Gerais",1,111),
        (null,"Secretaria",5,505);

insert into tecnico (matriculatecnico, nome, ramal, especialidade)
values  (null,"João", 1584, 1),
        (null,"Marcia",1585,1),
        (null,"Vinicios",1586, 2),
        (null,"Itamar",1587, 2),
        (null,"Ricardo",1588 ,3),
        (null,"Fernanda",1589, 3),
        (null,"Daniela",1583,4),
        (null,"Janice",1582,4);

insert into funcionario(matriculafuncionario, nome, idsetor,ramal)
values  (null,"Clóvis", null, 1525),
        (null,"Maria", null, 1526),
        (null,"Beatriz", null, 1527),
        (null,"Fernanda", null, 1528),
        (null,"Marcos", null, 1529),
        (null,"Fabio", null, 1531),
        (null,"Mateus", null, 1530),
        (null,"Tales", null, 1535);

insert into chamado (solicitacao, prioridade, matriculafuncionario, grupo, resumo, matriculatecnico)
values  (null,"Alta", null, "Hardware", "Cabo de rede não conecta.", null),
        (null,"Baixa", null, "Software", "Instalar Acrobat X PRO.", null),
        (null,"Alta", null, "Hardware", "Computador não liga.", null),
        (null,"Media", null,"Outro", "Moldem sumiu.", null),
        (null,"Alta", null, "Telefonia", "Telefone mudo.",null);
