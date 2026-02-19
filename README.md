#  AgiotBank - API de Análise de Crédito

API REST desenvolvida com Spring Boot para simular um sistema de análise de elegibilidade de empréstimos bancários.

Este projeto faz parte da minha transição de carreira para desenvolvimento backend e foi construído com foco em boas práticas de arquitetura, organização de código e aplicação de regras de negócio.

---

##  Contexto do Projeto

O objetivo foi desenvolver uma API capaz de:

- Receber dados de um cliente
- Aplicar regras de negócio baseadas em critérios financeiros
- Retornar quais modalidades de empréstimo estão disponíveis

A proposta simula um cenário real de mercado financeiro, onde decisões precisam ser centralizadas, organizadas e facilmente evoluídas.

---

##  Arquitetura e Decisões Técnicas

O projeto segue o padrão de arquitetura em camadas:

Controller → Service → DTO

###  Controller
Responsável apenas por:
- Expor o endpoint REST
- Receber e validar dados
- Delegar a regra de negócio

###  Service
Camada responsável pela lógica da aplicação.
Aqui estão centralizadas as regras que determinam:
- Elegibilidade de empréstimo
- Tipos disponíveis
- Taxas aplicáveis

Essa separação garante:
- Baixo acoplamento
- Facilidade de manutenção
- Maior testabilidade

###  DTO
Utilizados para controlar entrada e saída de dados da API, evitando exposição desnecessária de estruturas internas.

---

##  Regras de Negócio

A elegibilidade é definida com base em critérios como:

- Renda mensal
- Idade
- Localização
- Tipo de crédito disponível

As regras foram implementadas na camada de serviço para manter o domínio isolado da camada de transporte (HTTP).

Caso novas regras sejam adicionadas, a alteração ocorre apenas na camada de Service, sem impacto na API pública.

---

##  Tecnologias Utilizadas

- Java 21
- Spring Boot
- Jakarta Validation
- Maven
- Arquitetura em camadas
- Injeção de dependência via construtor

---

##  Como Executar

```bash
git clone https://github.com/seu-usuario/agiotbank.git
cd agiotbank
./mvnw spring-boot:run

A aplicação sobe em:
-- http://localhost:8080

Endpoint disponivel:
-- POST /costumer-loans
