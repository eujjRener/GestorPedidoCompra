# Gestor de Pedidos de Compra

Sistema de console em **Java puro** para gerenciar pedidos de compra: cadastro de fornecedores, criação de pedidos com itens e controle do fluxo de status (aberto → aprovado → recebido).

Projeto criado para praticar **Programação Orientada a Objetos**, **estruturas de dados** e **tratamento de exceções**, inspirado no fluxo real de compras de uma empresa.

---

## ✨ Funcionalidades

- Cadastrar fornecedores (com validação de CNPJ e bloqueio de duplicidade)
- Criar pedidos de compra vinculados a um fornecedor
- Adicionar itens a um pedido (descrição, quantidade e valor unitário)
- Listar todos os pedidos, com itens, subtotais e total
- Filtrar pedidos por status
- Aprovar pedidos e marcar como recebidos
- Remover pedidos (somente os que ainda estão abertos)
- Avisos claros para qualquer entrada inválida, sem o programa quebrar

## 🔄 Fluxo de status do pedido

```
ABERTO  ──aprovar()──►  APROVADO  ──receber()──►  RECEBIDO
```

Regras de negócio protegidas dentro da própria classe `PedidoCompra`:

- Só pedidos **ABERTOS** podem ser aprovados ou removidos
- Pedido **sem itens** não pode ser aprovado
- Só pedidos **APROVADOS** podem ser recebidos

## 🧠 Conceitos aplicados

| Conceito | Onde aparece |
|---|---|
| **Encapsulamento** | Atributos `private`, getters e validações dentro dos construtores |
| **Enum** | `StatusPedido` (ABERTO, APROVADO, RECEBIDO) |
| **Polimorfismo** | Sobrescrita de `toString()` com `@Override` |
| **Composição** | `PedidoCompra` possui um `Fornecedor` e uma lista de `Item` |
| **ArrayList** | Lista de pedidos e lista de itens de cada pedido |
| **HashMap** | Fornecedores indexados pelo CNPJ (busca direta e sem duplicados) |
| **switch/case** | Menu principal e escolha de status no filtro |
| **if / for** | Validações, buscas e somatório do total do pedido |
| **Exceções** | `IllegalArgumentException` lançada nas regras e tratada com `try/catch` no menu |

## 🗂️ Estrutura do projeto

```
src/
├── Main.java            # Menu interativo (Scanner + switch/case)
├── GestorPedidos.java   # CRUD: guarda pedidos e fornecedores
├── PedidoCompra.java    # Pedido: itens, total e mudanças de status
├── Item.java            # Item do pedido e cálculo do subtotal
├── Fornecedor.java      # Fornecedor com nome e CNPJ validados
└── StatusPedido.java    # Enum com os status possíveis
```

## ▶️ Como executar

**Pré-requisito:** JDK 17 ou superior instalado.

```bash
# clonar o repositório
git clone https://github.com/SEU-USUARIO/GestorPedidoCompra.git
cd GestorPedidoCompra/src

# compilar
javac *.java

# executar
java Main
```

Ou abra a pasta do projeto no **IntelliJ IDEA** e execute a classe `Main`.

## 🖥️ Exemplo de uso

```
===== GESTOR DE PEDIDOS =====
1 - Cadastrar fornecedor
2 - Criar pedido
3 - Adicionar item a um pedido
4 - Listar pedidos
5 - Aprovar pedido
6 - Receber pedido
7 - Remover pedido
8 - Listar por status
0 - Sair
Escolha: 4

Pedido #1
Fornecedor: Parafusos Silva (CNPJ: 12345678000199)
Status: APROVADO
Itens:
  - Parafuso | Qtd: 100 | Unit: R$ 0,50 | Subtotal: R$ 50,00
  - Porca | Qtd: 50 | Unit: R$ 0,30 | Subtotal: R$ 15,00
Total: R$ 65,00
```

> 📸 *<img width="300" height="246" alt="image" src="https://github.com/user-attachments/assets/14af37c2-ee07-4468-abc0-6e9a1b64c0b4" />
*

## 🚀 Próximos passos

- [ ] Salvar e carregar os dados em arquivo (persistência)
- [ ] Relatório com valor total por status
- [ ] Edição de itens de um pedido
- [ ] Testes automatizados com JUnit
- [ ] Interface web ou API REST com Spring Boot
- [ ] Integração com banco de dados

## 👤 Autor

**Jonathan**

Estudante de Ciência da Computação, em transição entre a área de compras e a área de tecnologia.

- LinkedIn: (https://www.linkedin.com/in/SEU-PERFIL](https://www.linkedin.com/in/jonathan-rener-ponciano-569629254/)
