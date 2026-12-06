# Histórias de Usuário — Sistema Web de Aluguel de Automóveis

## Perfil: Cliente

### HU01 — Cadastro e manutenção de conta
* **Como** Cliente,
* **Quero** cadastrar, consultar, editar e excluir meu perfil (informando dados como Nome, CPF, RG, Endereç e Profissão),
* **Para** manter meus dados atualizados e acessar as funcionalidades do sistema.

**Critérios de Aceite:**
- O sistema deve exigir cadastro para acesso às operações.
- O cliente pode registrar no mínimo 0 e no máximo **3 vínculos** de entidade empregadora e seus respectivos rendimentos.
- Deve ser possível consultar, atualizar e remover o cadastro do cliente.

---

### HU02 — Criação e edição de pedido de aluguel
* **Como** Cliente,
* **Quero** criar e editar pedidos de aluguel informando o automóvel desejado e o período de locação,
* **Para** solicitar o aluguel de um veículo.

**Critérios de Aceite:**
- O pedido deve estar associado ao cliente solicitante, ao automóvel escolhido, ao período de aluguel e à data de criação.
- Ao ser criado, o pedido deve assumir o status inicial **Em análise**.
- O cliente só pode editar pedidos de sua titularidade e que ainda não tenham sido cancelados ou colocados em execução.

---

### HU03 — Consulta de pedidos e status
* **Como** Cliente,
* **Quero** consultar o histórico e o status atualizado dos meus pedidos de aluguel,
* **Para** acompanhar o andamento da análise financeira e da locação.

**Critérios de Aceite:**
- O cliente deve visualizar apenas os seus próprios pedidos.
- O sistema deve exibir claramente o status atual (*Em análise*, *Aprovado*, *Reprovado*, *Cancelado* ou *Contrato em execução*) e, quando disponível, a apresentação da avaliação.

---

### HU04 — Cancelamento de pedido
* **Como** Cliente,
* **Quero** cancelar um pedido de aluguel,
* **Para** desistir da solicitação quando não precisar mais do veículo.

**Critérios de Aceite:**
- O cliente só pode cancelar seus próprios pedidos.
- Ao cancelar, o status do pedido deve ser atualizado para **Cancelado**.
- Um pedido com status **Cancelado** não poderá ser aprovado ou colocado em execução posterior por nenhum agente.

---

## Perfil: Agente (Empresa ou Banco)

### HU05 — Cadastro de agente
* **Como** Agente,
* **Quero** registrar meu cadastro informando nome, CNPJ, endereço e tipo (**Empresa** ou **Banco**),
* **Para** atuar na análise dos pedidos de aluguel.

**Critérios de Aceite:**
- O cadastro deve identificar obrigatoriamente se o agente é do tipo **Empresa** ou **Banco**.
- Apenas usuários autenticados com perfil de Agente podem acessar as funcionalidades de avaliação financeira.

---

### HU06 — Consulta de pedidos pendentes
* **Como** Agente,
* **Quero** listar e consultar os pedidos de aluguel com status **Em análise**,
* **Para** identificar solicitações que aguardam avaliação financeira.

**Critérios de Aceite:**
- O agente deve conseguir visualizar os dados do pedido, do veículo e do cliente solicitante (incluindo profissão e vínculos de rendimento) para embasar a análise.

---

### HU07 — Avaliação financeira e atualização de status
* **Como** Agente,
* **Quero** registrar uma avaliação financeira contendo o status (**Aprovado** ou **Reprovado**), data da análise e justificativa/observação,
* **Para** concluir a análise e atualizar o status do pedido de aluguel.

**Critérios de Aceite:**
- Apenas usuários com perfil de Agente podem realizar avaliações financeiras.
- O registro da avaliação deve vincular obrigatoriamente o agente responsável, a data, o status e a justificativa.
- O sistema deve impedir a avaliação de pedidos já **Cancelados**.
- Após a avaliação, o status do pedido deve ser atualizado para **Aprovado** (ou **Contrato em execução**, conforme fluxo) ou **Reprovado**.

---

### HU08 — Associação de contrato de crédito
* **Como** Agente do tipo **Banco**,
* **Quero** vincular um contrato de crédito (contendo valor financiado, prazo e situação do crédito) a um pedido de aluguel,
* **Para** formalizar o financiamento quando a locação envolver operação de crédito.

**Critérios de Aceite:**
- A associação de contrato de crédito é opcional no pedido de aluguel.
- Apenas agentes identificados com o tipo **Banco** podem conceder e vincular um contrato de crédito.
- O contrato deve registrar o pedido vinculado, o banco responsável, o valor financiado, o prazo e a situação do crédito.