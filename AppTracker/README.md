# App Tracker

Aplicação Android desenvolvida em Kotlin/Compose para registo e acompanhamento do desenvolvimento de aplicações informáticas.

---

## Descrição do problema

A aplicação permite a um utilizador gerir o ciclo de vida de projetos de software que está a desenvolver. Para cada projeto é possível registar o nome, observações e acompanhar o progresso de 0 a 100%. Quando o progresso atinge 100%, o estado muda automaticamente para "concluída".

---

## Funcionalidades implementadas

- Listar todas as aplicações registadas (com barra de progresso visual)
- Registar nova aplicação, com campo de nome e observações iniciais
- Ver aplicações concluídas numa tab dedicada
- Ver aplicações em desenvolvimento e atualizar o progresso com um slider
- Apagar aplicações da lista
- Mensagens de erro ao utilizador via Snackbar quando os dados são inválidos

---

## Requisitos técnicos aplicados

| Requisito | Como está implementado |
|---|---|
| Classes e objetos | `Aplicacao`, `AplicacaoRepository`, `AplicacaoViewModel`, `AppDatabase` |
| Exceções nativas e personalizadas | `NomeVazioException`, `ProgressoInvalidoException` em `Excecoes.kt`; apanhadas no ViewModel com `try/catch` |
| Arquitetura de classes bem definida | Três camadas separadas: `persistence`, `logic`, `ui` |
| Interações com o utilizador Android | Compose com `TextField`, `Slider`, `Button`, `NavigationBar`, `Snackbar` |
| Separação de camadas | `persistence` (DAO + Database) → `logic` (Model + Repository) → `ui` (ViewModel + Screens) |
| Persistência ROOM | `@Entity`, `@Dao`, `@Database`, `@Insert`, `@Update`, `@Delete`, `@Query` |
| Encapsulamento | Todos os campos de `Aplicacao` são `val`; o repositório e o DAO são privados no ViewModel |
| Comentação do código | Cada ficheiro tem comentários que explicam as decisões tomadas |

---

## Estrutura do projeto

```
app/src/main/java/com/example/apptracker/
├── MainActivity.kt                        ← ponto de entrada
├── logic/
│   ├── model/Aplicacao.kt                 ← entidade Room
│   ├── exceptions/Excecoes.kt             ← exceções personalizadas
│   └── repository/AplicacaoRepository.kt  ← lógica de negócio e validações
├── persistence/
│   ├── dao/AplicacaoDao.kt                ← queries à base de dados
│   └── database/AppDatabase.kt            ← singleton da base de dados
└── ui/
    ├── theme/Theme.kt                     ← tema Material 3
    ├── viewmodel/AplicacaoViewModel.kt    ← estado e comunicação com repositório
    └── screens/
        ├── NavegacaoPrincipal.kt          ← navegação entre ecrãs
        ├── EcraListagem.kt                ← lista de todas as aplicações
        ├── EcraRegisto.kt                 ← formulário de nova aplicação
        ├── EcraEdicao.kt                  ← atualização de progresso
        └── EcraConcluidas.kt              ← filtro de concluídas
```

---

## Como usar a aplicação

1. No ecrã principal (tab "Todas") aparecem todas as aplicações registadas.
2. Carrega no **+** (botão flutuante) para registar uma nova aplicação — preenche o nome e carrega em "Guardar".
3. Carrega num cartão para **atualizar o progresso**: usa o slider para definir a percentagem e adiciona observações.
4. Se o progresso chegar a **100%**, a aplicação muda automaticamente para "concluída".
5. A tab **"Concluídas"** (ícone de visto) mostra apenas os projetos terminados.
6. O ícone de lixo em cada cartão apaga a aplicação.

---

## DER (Diagrama Entidade-Relação)

Tabela única: `aplicacoes`

| Campo | Tipo | Notas |
|---|---|---|
| `id` | INTEGER | Chave primária, auto-incremental |
| `nome` | TEXT | Não pode estar vazio |
| `progresso` | INTEGER | 0 a 100 |
| `observacoes` | TEXT | Pode estar em branco |
| `estado` | TEXT | "em desenvolvimento" ou "concluida" |

---

## Outras considerações

- O projeto usa a versão estável do ROOM 2.6.1, compatível com Kotlin 2.x e KSP.
- A base de dados usa o padrão Singleton com `@Volatile` para segurança em múltiplas threads.
- As validações de negócio estão no `Repository`, não na UI nem no DAO.
- O `ViewModel` nunca expõe o DAO diretamente — toda a comunicação passa pelo repositório.
