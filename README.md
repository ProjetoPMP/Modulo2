# **README.md — Módulo 2 – API de Autenticação com Gateway (Citizen Auth System)**

Este repositório implementa o **Módulo 2** do projeto final, cujo objetivo é criar um **sistema de autenticação completo**, estruturado em **Clean Architecture**, usando **Spring Boot**, **Spring Security**, **JWT**, **PostgreSQL** e um **API Gateway** com Spring Cloud Gateway.

O módulo está dividido em três subprojetos independentes:

* `citizen-domain` → Regras de negócio puras
* `citizen-spring` → Implementação da aplicação (controllers, serviços, persistência, JWT)
* `citizen-gateway` → Borda do sistema, roteamento e isolamento de serviços

A arquitetura foi desenvolvida seguindo rigorosamente os princípios apresentados em aula, priorizando:

* Baixo acoplamento
* Alta coesão
* Independência de frameworks no domínio
* Testabilidade
* Separação entre core de negócio e infraestrutura

---

# **1. Arquitetura Geral do Módulo**

A organização do projeto segue o padrão multinível:

```
modulo2/
│── citizen-domain/      → domínio puro (entidades, exceções, ports e use cases)
│── citizen-spring/      → controllers, DTOs, services, JWT, JPA
│── citizen-gateway/     → roteamento via Spring Cloud Gateway
│── docker-compose.yml   → sobe DB, gateway e aplicação
│── pom.xml              → módulo pai
```

---

## **1.1. Fluxo de Autenticação**

1. O cliente envia **/api/v1/auth/register** ou **/api/v1/auth/login**
2. A requisição chega ao **Gateway (porta 8080)**
3. O Gateway encaminha para o serviço **citizen-spring (porta 8081)**
4. O `citizen-spring`:

   * Valida o usuário
   * Gera token JWT
   * Retorna ao cliente via gateway
5. O domínio (`citizen-domain`) executa o caso de uso sem depender de infraestrutura

---

# **2. Estrutura Detalhada**

## **2.1 citizen-domain**

Contém todo o núcleo do sistema:

### **Entidades**

* `CitizenAccount`

### **Exceções**

* `InvalidCredentialsException`
* `CitizenNotFoundException`

### **Repositório (Port)**

* `CitizenCredentialRepository`
  Interface que o domínio expõe para comunicação com a infraestrutura.

### **Casos de Uso**

* `CitizenLoginUseCase`
* `CitizenRegisterUseCase`

Nenhuma classe depende do Spring ou JPA, seguindo fielmente Clean Architecture.

---

## **2.2 citizen-spring**

Camada de aplicação responsável por:

* Expor endpoints REST
* Implementar o repositório com JPA
* Realizar mapeamento entre Entity ↔ Domain
* Gerar tokens JWT
* Configurar segurança e exceções

Principais pastas:

```
citizen-spring/src
│── api/              → DTOs e Controllers
│── application/      → Services (usam use cases do domínio)
│── infrastructure/   → JWT, JPA, mappers, configs
│── resources/        → application.yml
```

### **Endpoints**

#### **POST /api/v1/auth/register**

Cria um usuário.

**RAW (JSON):**

```json
{
  "username": "john",
  "password": "123"
}
```

#### **POST /api/v1/auth/login**

Autentica e retorna o token JWT.

**RAW (JSON):**

```json
{
  "username": "john",
  "password": "123"
}
```

**Resposta:**

```json
{
  "token": "jwt-token-gerado"
}
```

---

## **2.3 citizen-gateway**

Implementa o roteamento externo do módulo:

* Porta: **8080**
* Remove headers sensíveis
* Encaminha tudo de `/api/v1/auth/**` para `citizen-spring:8081`

Arquivo principal:

```
RouteConfig.java
```

---

# **3. Docker Compose**

O módulo pode ser executado integralmente via Docker.

### **Subindo tudo**

```
docker-compose up --build
```

Serviços criados:

| Serviço         | Porta | Descrição               |
| --------------- | ----- | ----------------------- |
| citizen-db      | 5432  | Banco PostgreSQL        |
| citizen-spring  | 8081  | Serviço de autenticação |
| citizen-gateway | 8080  | Borda da aplicação      |

A aplicação é acessada pelo gateway:

```
http://localhost:8080/api/v1/auth/login
```

---

# **4. Motivos da Implementação**

A construção deste módulo segue os requisitos da atividade final:

* Aplicação de **Clean Architecture em múltiplos módulos**
* Separação explícita entre domínio e infraestrutura
* Implementação de **JWT manual**, evitando dependências prontas
* Uso de **Gateway** como recomendação do professor para encapsular serviços internos
* Persistência via **Spring Data JPA**
* Roteamento e centralização via **Spring Cloud Gateway**
* Código organizado de forma didática para demonstração dos conceitos ensinados em aula
* Padrão de organização idêntico ao do Módulo 1, garantindo consistência avaliativa

---

# **5. Testando no Postman**

## **Registro**

POST

```
http://localhost:8080/api/v1/auth/register
```

Body (raw/JSON):

```json
{
  "username": "alice",
  "password": "1234"
}
```

## **Login**

POST

```
http://localhost:8080/api/v1/auth/login
```

Body:

```json
{
  "username": "alice",
  "password": "1234"
}
```

Resposta:

```json
{
  "token": "..."
}
```

---

