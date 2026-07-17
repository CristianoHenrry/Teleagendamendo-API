# 🗓️ Teleagendamento API — Sistema de Gestão de Consultas Clínicas

Uma API RESTful de nível corporativo desenvolvida em **Java** com o ecossistema **Spring Boot** para o gerenciamento otimizado de agendamentos médicos.

Este projeto consolidou a migração estratégica de uma aplicação acoplada em modo terminal (CLI) para uma arquitetura distribuída, escalável e baseada nos princípios fundamentais do protocolo HTTP (REST).

---

## 🏛️ Desenho Arquitetural e Camadas

A aplicação adota o padrão de arquitetura em camadas (*Layered Architecture*), isolando rigorosamente as responsabilidades de negócio, persistência e exposição de rede:

```
src/main/java/com/upe/teleagendamento/
│
├── controller/
│   └── AgendamentoController.java      # Camada de Exposição (REST Controller, mapeamento HTTP e tratamento de requisições)
│
├── model/
│   └── Agendamento.java                # Camada de Domínio (Entidade JPA mapeada para persistência relacional)
│
├── repository/
│   └── AgendamentoRepository.java      # Camada de Acesso a Dados (Abstração de infraestrutura via Spring Data JPA)
│
└── TeleagendamentoApplication.java     # Classe Inicializadora (Bootstrap do ecossistema Spring Boot)
```

### 💎 Boas Práticas e Padrões Aplicados
- **Princípio da Responsabilidade Única (SRP - SOLID):** Cada classe possui uma única razão para mudar. O controlador gerencia rotas, o repositório abstrai o SQL e a entidade modela o domínio.
- **Injeção de Dependências (DI):** Desacoplamento de componentes gerenciado nativamente pelo Spring Engine via `@Autowired`.
- **Mapeamento Objeto-Relacional (ORM):** Tradução transparente entre o paradigma orientado a objetos e o modelo relacional utilizando especificações JPA/Hibernate (`@Entity`, `@Id`, `@GeneratedValue`).

---

## 🚀 Tecnologias e Ferramentas

- **Java 17** (Língua nativa de forte tipagem estática)
- **Spring Boot 3.x**
    - *Spring Declarative Web* (Mapeamento ágil de rotas)
    - *Spring Data JPA* (Abstração de persistência sobre o Hibernate)
- **H2 Database Engine** (Banco de dados relacional em memória para ciclos de desenvolvimento dinâmicos)
- **Apache Maven** (Automação de build e gerenciamento de dependências)
- **Postman** (Suíte de validação e testes de contratos de API)

---

## 🚦 Contrato de Rotas e Endpoints (RESTful Docs)

A API expõe as operações fundamentais de persistência (CRUD) sob o path de contexto `/agendamento`:

| Método | Endpoint | Ação Praticada | Status HTTP Padrão |
| :--- | :--- | :--- | :--- |
| `POST` | `/agendamento` | Registra uma nova consulta clínica no banco de dados. | `200 OK` (ou `201 Created`) |
| `GET` | `/agendamento` | Recupera a listagem completa de consultas ativas. | `200 OK` |
| `PUT` | `/agendamento/{id}` | Atualiza integralmente os dados de uma consulta existente por ID. | `200 OK` |
| `DELETE` | `/agendamento/{id}` | Remove permanentemente um agendamento da base de dados por ID. | `200 OK` (ou `204 No Content`) |

### 📝 Estrutura de Carga Útil (Payloads JSON)

#### Inserção / Atualização (`POST` / `PUT`)
- **URL do POST:** `http://localhost:8080/agendamento`
- **URL do PUT:** `http://localhost:8080/agendamento/1`

```json
{
  "nome": "Cristiano Henrry",
  "especialidade": "Cardiologia",
  "dataHora": "20/06/2026 14:00"
}
```

#### Retorno de Listagem (`GET`)
- **URL:** `http://localhost:8080/agendamento`

```json
[
  {
    "id": 1,
    "nome": "Cristiano Henrry",
    "especialidade": "Cardiologia",
    "dataHora": "20/06/2026 14:00"
  }
]
```

---

## 🛡️ Engenharia de Segurança Aplicada (CyberSecurity)

Mesmo tratando-se de um projeto de fundação backend, os seguintes princípios de proteção de dados foram mapeados:
1. **Prevenção contra SQL Injection:** A utilização do Spring Data JPA com métodos parametrizados nativos (como `.save()` e `.deleteById()`) anula a possibilidade de injeção de scripts maliciosos, pois o Hibernate trata parâmetros de entrada estritamente como valores, nunca como código executável.
2. **Proteção de Credenciais de Infraestrutura:** Uso de isolamento de propriedades locais de desenvolvimento através do arquivo `.gitignore`, garantindo que metadados internos de servidores e IDEs nunca vazem para ambientes públicos.

---

## 🛠️ Instruções para Execução Local

1. **Requisitos de Sistema:** Possuir o JDK 17+ instalado e configurado nas variáveis de ambiente do sistema.
2. **Clonagem do Repositório:**
   ```bash
   git clone https://github.com/SEU_USUARIO/teleagendamento-api.git
   cd teleagendamento-api
   ```
3. **Build e Start:** Execute a classe `TeleagendamentoApplication.java` diretamente através da sua IDE de escolha (recomendado IntelliJ IDEA). O servidor embutido Tomcat subirá na porta local `8080`.