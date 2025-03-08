# Desafio Microservices - Sistema de Petshop

Este projeto consiste em um sistema de gerenciamento para petshops utilizando uma arquitetura de microsserviços com comunicação assíncrona via RabbitMQ. A solução oferece funcionalidades de cadastro de pets e agendamento de cuidados de forma escalável e desacoplada.

## Arquitetura do Sistema

### 1. Serviço de Cadastro de Pets
- Gerencia todas as informações relacionadas aos pets
- API RESTful para operações CRUD
- Publica eventos no RabbitMQ quando novos pets são cadastrados
- Processa solicitações de informações de pets do serviço de agendamento

### 2. Serviço de Agendamento de Cuidados
- Gerencia agendamentos de serviços (banho, tosa, vacinas, consultas)
- Processa eventos de novos cadastros para criar agendamentos automáticos
- Permite agendamentos manuais para pets cadastrados

### 3. Serviço de Notificação
- Envia notificações por email para os tutores dos pets
- Recebe eventos de agendamentos criados e dispara notificações

### 4. Eureka Server
- Servidor de descoberta de serviços para facilitar a comunicação entre os microsserviços

### 5. API Gateway
- Roteamento de requisições para os microsserviços

## Tecnologias Utilizadas

- **Backend**: Java 21 com Spring Boot
- **Banco de Dados**:
   - PostgreSQL (Serviço de Agendamento)
   - MySQL (Serviço de Cadastro)
- **Mensageria**: RabbitMQ
- **Email**: MailHog (para ambiente de desenvolvimento)
- **Documentação API**: Swagger/OpenAPI
- **Containerização**: Docker e Docker Compose

## Pré-requisitos

- Java 21+
- Maven 3.8+
- Docker e Docker Compose
- Git

## Como Executar o Projeto

### 1. Clonando o repositório

```bash
git clone https://github.com/seu-usuario/desafio-microservices.git
cd desafio-microservices
```

### 2. Iniciando os serviços de infraestrutura

```bash
docker-compose up -d
```

Este comando inicia:
- RabbitMQ: disponível em http://localhost:15672 (user: guest, password: guest)
- PostgreSQL: banco de dados para o serviço de agendamento
- MailHog: servidor SMTP para teste de emails, interface em http://localhost:8025

### 3. Executando os microsserviços

**Serviço de Cadastro de Pets**:
```bash
cd ms-cadastro-pet
mvn spring-boot:run -Dspring-boot.profiles.active=dev
```

**Serviço de Agendamento**:
```bash
cd service-agendamento
mvn spring-boot:run -Dspring-boot.profiles.active=dev
```

**Serviço de notificação**:
```bash
cd ms-notificacao
mvn spring-boot:run -Dspring-boot.profiles.active=dev
```

**Eureka server**:
```bash
cd service-eureka-server
mvn spring-boot:run 
```

**Api gateway**:
```bash
cd service-gateway
mvn spring-boot:run 
```

## Documentação das APIs

A documentação Swagger está disponível nos endpoints:
- Cadastro de Pets: http://localhost:6001/swagger-ui.html
- Agendamento: http://localhost:7001/swagger-ui.html

### Via Postman
- [Serviço de cadastro de pets](https://documenter.getpostman.com/view/40976125/2sAYdoESmE)
- [Serviço de agendamento](https://documenter.getpostman.com/view/40976125/2sAYdoESmK)

## Fluxo Principal

1. Um pet é cadastrado através da API de Cadastro
2. Um evento `pet_created` é publicado no RabbitMQ
3. O Serviço de Agendamento consome o evento e cria um agendamento automático
   - Pets filhotes (abaixo de 6 meses) recebem agendamento de vacinação
   - Cães acima de 6 meses recebem agendamento de banho e tosa
   - Gatos e animais idosos acima de 10 anos recebem agendamento de consulta veterinária
4. O serviço de agendamento publica um evento no RabbitMQ quando é necessário obter informações do pet do serviço de cadastro
5. Notificações são enviadas para o email do tutor do pet quando agendamentos são criados

## Estrutura de Banco de Dados

### Serviço de Agendamento:
- `tb_agendamento`: Armazena os agendamentos com status, data e relação com pet
- `tb_pet`: Informações básicas do pet necessárias para o agendamento

## Monitoramento e Logs

O sistema utiliza logs estruturados para facilitar o monitoramento e diagnóstico de problemas.

## Benefícios da Arquitetura

- **Escalabilidade**: Cada serviço pode ser escalado independentemente
- **Resiliência**: Falhas em um serviço não comprometem todo o sistema
- **Facilidade de evolução**: Atualizações podem ser feitas de forma isolada
- **Desacoplamento**: Comunicação assíncrona via eventos
- **Testabilidade**: Serviços podem ser testados de forma independente


