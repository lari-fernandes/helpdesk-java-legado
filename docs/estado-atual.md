# Estado Atual — Helpdesk Java Legado

> Documento de referência do sistema **antes** da modernização. Objetivo: ter um ponto de comparação para saber se algo quebrou durante as mudanças. Atualize sempre que descobrir algo novo sobre o sistema.

**Data do levantamento:** 2026-07-02
**Branch de referência:** `main`
**Commit de referência:** _(rode `git rev-parse HEAD` e cole aqui)_

---

## 1. Stack e ambiente

| Item | Valor | Observação |
|---|---|---|
| Linguagem | Java | Versão: _(confirmar no NetBeans → propriedades do projeto)_ |
| UI | Swing | Formulários gerados via NetBeans GUI Builder (arquivos `.form` + `.java`) |
| Build | Apache Ant (`build.xml`) | Gerado automaticamente pelo NetBeans |
| IDE | NetBeans | Projeto em `nbproject/` |
| Banco | MySQL | Schema e massa de dados iniciais em `ti.sql` |
| Empacotamento | `.jar` executável | Configurado via `manifest.mf` |
| Driver JDBC | _(preencher — provavelmente `mysql-connector-java`, checar `lib/` ou `nbproject/project.properties`)_ | |

---

## 2. Entidades do banco de dados

> Extraído de `ti.sql`.

### `setor`
| Coluna | Tipo | Observação |
|---|---|---|
| idsetor | bigint, PK, auto_increment | |
| nome | varchar(50), not null | |
| andar | int, not null | |
| sala | int, not null | |

### `tecnico`
| Coluna | Tipo | Observação |
|---|---|---|
| matriculatecnico | bigint, PK, auto_increment | |
| nome | varchar(50), not null | |
| ramal | int, not null | |
| especialidade | varchar(50), not null | **⚠️ ver nota abaixo** |

### `funcionario`
| Coluna | Tipo | Observação |
|---|---|---|
| matriculafuncionario | bigint, PK, auto_increment | |
| nome | varchar(30), not null | |
| idsetor | bigint, FK → `setor.idsetor` | nullable na massa de dados inicial |
| ramal | int, not null | |

### `chamado`
| Coluna | Tipo | Observação |
|---|---|---|
| solicitacao | bigint, PK, auto_increment | |
| prioridade | varchar(30), not null | valores livres (texto), sem tabela de domínio |
| matriculafuncionario | bigint, FK → `funcionario.matriculafuncionario` | nullable |
| grupo | varchar(30), not null | valores livres (ex: "Hardware", "Software", "Telefonia", "Outro") |
| resumo | varchar(50), not null | |
| matriculatecnico | bigint, FK → `tecnico.matriculatecnico` | **nullable → chamado pode existir sem técnico atribuído** (sugere fila de atendimento) |

### Relacionamentos
```
setor (1) ── (N) funcionario
funcionario (1) ── (N) chamado
tecnico (1) ── (N) chamado
```

### ⚠️ Pontos de atenção encontrados no schema
- `tecnico.especialidade` é `varchar(50)` mas a massa de dados inicial insere apenas números (`1`, `2`, `3`, `4`) como texto — provável mapeamento para categorias (ex: 1=Hardware, 2=Software...) feito em algum lugar do código Java, não documentado no banco. **Confirmar isso lendo o código antes de mexer.**
- `prioridade` e `grupo` em `chamado` são texto livre, sem FK para tabela de domínio — risco de inconsistência (ex: "Alta" vs "alta" vs "ALTA").
- Não há colunas de auditoria (data de abertura, data de fechamento, status do chamado) — se isso existe, está em outro lugar; se não existe, é uma lacuna real do sistema legado.
- Não há tabela de usuários/login visível no schema — se há tela de login, ela pode autenticar contra `tecnico` ou não ter persistência real. **Confirmar.**

---

## 3. Telas existentes

> ⚠️ Preencher abrindo o projeto no NetBeans e listando os arquivos `.form`/`.java` em `src/`. Formato sugerido:

| Tela (classe Java) | Função | CRUD sobre qual entidade |
|---|---|---|
| _(ex: TelaLogin.java)_ | | |
| _(ex: TelaCadastroSetor.java)_ | | |
| _(ex: TelaCadastroTecnico.java)_ | | |
| _(ex: TelaCadastroFuncionario.java)_ | | |
| _(ex: TelaAbertuaChamado.java)_ | | |
| _(ex: TelaListaChamados.java)_ | | |

---

## 4. Regras de negócio conhecidas

> ⚠️ Preencher com tudo que você sabe de cabeça, mesmo que pareça óbvio. Depois validar contra o código real.

- [ ] Como um chamado é aberto (quem pode abrir, campos obrigatórios)?
- [ ] Como um técnico é atribuído a um chamado (manual? automático por especialidade/grupo?)
- [ ] Existe conceito de chamado "fechado"/"resolvido"? Como isso é marcado hoje?
- [ ] A prioridade influencia em algo (ordenação, prazo) ou é só um campo informativo?
- [ ] Um funcionário pode ter mais de um chamado aberto ao mesmo tempo?
- [ ] Existe validação de ramal, matrícula, etc.?

---

## 5. Como rodar hoje (baseline)

```
1. Importar o projeto no NetBeans
2. Criar o banco MySQL e rodar ti.sql
3. Configurar a string de conexão em: _(preencher — localizar arquivo/classe de conexão)_
4. Build → Run
```

**Checklist de fumaça (smoke test) manual**, para repetir depois de cada mudança grande:
- [ ] Aplicação abre sem erro
- [ ] Login funciona (se existir)
- [ ] Cadastro de setor funciona
- [ ] Cadastro de técnico funciona
- [ ] Cadastro de funcionário funciona
- [ ] Abertura de chamado funciona
- [ ] Listagem/atendimento de chamado funciona

---

## 6. Dívidas técnicas já identificadas

- Sem gerenciador de dependências (Maven/Gradle) — build depende do Ant/NetBeans
- Sem testes automatizados
- Credenciais de banco possivelmente hardcoded no código
- Sem versionamento de schema (SQL solto, não migration)
- Sem separação clara de camadas (a confirmar ao ler o `src/`)