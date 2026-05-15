# Padrão de Projeto Adapter (GoF) — Implementação em Java

> Trabalho de Graduação em Ciência da Computação  
> Padrões de Projeto — Gang of Four (GoF)  
> Categoria: Estrutural | Padrão: Adapter (por Objeto / Composição)

---

## 📋 Descrição

Este repositório contém a implementação do padrão de projeto **Adapter** conforme
catalogado por Gamma et al. (1995) no livro *Design Patterns: Elements of Reusable
Object-Oriented Software*.

O cenário escolhido simula a integração de um sistema de e-commerce moderno com um
gateway de pagamento legado (PayPal), demonstrando:

- **Conversão de tipos** reais: `double` (reais) → `long` (centavos)
- **Normalização de moeda** via código ISO 4217
- **Mapeamento de resultado**: `Map<String, Object>` → `ResultadoPagamento` (objeto tipado)
- **Aplicação prática** dos princípios SOLID: OCP e DIP

---

## 🏗️ Estrutura do Projeto

```
adapter-padrao-gof/
├── src/
│   └── adapter/
│       └── pagamento/
│           ├── ProcessadorPagamento.java   ← TARGET (Interface Alvo)
│           ├── ResultadoPagamento.java     ← Value Object do domínio moderno
│           ├── PayPalLegadoService.java    ← ADAPTEE (Sistema Legado)
│           ├── PayPalAdapter.java          ← ADAPTER (por Composição) ★
│           ├── GerenciadorPedidos.java     ← CLIENT
│           └── Main.java                  ← Entry point / wiring
└── README.md
```

---

## 👥 Participantes do Padrão

| Papel | Classe | Responsabilidade |
|---|---|---|
| **Target** | `ProcessadorPagamento` | Interface esperada pelo cliente |
| **Adaptee** | `PayPalLegadoService` | Serviço legado com interface incompatível |
| **Adapter** | `PayPalAdapter` | Converte Target ↔ Adaptee |
| **Client** | `GerenciadorPedidos` | Usa somente a abstração Target |

---

## 🚀 Como Executar

### Eclipse IDE (recomendado para trabalho acadêmico)

1. Abra o Eclipse: **File → New → Java Project**
2. Nome do projeto: `adapter-padrao-gof`
3. Clique com o botão direito em `src` → **New → Package**  
   Nome: `adapter.pagamento`
4. Copie cada arquivo `.java` para o pacote criado
5. Clique com o botão direito em `Main.java` → **Run As → Java Application**
6. A saída aparecerá na aba **Console** (View → Console)

### Linha de Comando

```bash
# A partir da raiz do projeto
mkdir -p bin
javac -d bin src/adapter/pagamento/*.java
java -cp bin adapter.pagamento.Main
```

**Requisito:** Java 8+ (testado em Java 21)

---

## ✅ Saída Esperada

```
=== Finalizando pedido: 250,75 BRL ===
[PayPalAdapter] Convertendo 250,75 BRL → 25075 centavos BRL
[PayPalLegadoService] Cobrança de 25075 centavos efetuada. ID: PP-XXXXXXXX
✓ Pedido confirmado! Transação: PP-XXXXXXXX

=== Finalizando pedido: 19,99 USD ===
[PayPalAdapter] Convertendo 19,99 USD → 10095 centavos BRL
[PayPalLegadoService] Cobrança de 10095 centavos efetuada. ID: PP-YYYYYYYY
✓ Pedido confirmado! Transação: PP-YYYYYYYY

=== Finalizando pedido: 100,00 EUR ===
✗ Falha no pedido: Moeda não suportada pelo gateway legado: EUR

=== Finalizando pedido: -50,00 BRL ===
✗ Falha no pedido: Valor de pagamento inválido: -50.0
```

---

## 🔬 Princípios SOLID Demonstrados

### OCP — Open/Closed Principle
Para adicionar suporte ao Stripe ou MercadoPago, basta criar `StripeAdapter implements ProcessadorPagamento`. O `GerenciadorPedidos` **não é modificado**.

### DIP — Dependency Inversion Principle
`GerenciadorPedidos` depende de `ProcessadorPagamento` (abstração), **nunca** de `PayPalLegadoService` (concreção). A dependência é injetada via construtor.

---

## ⚡ Diferença em Relação a Outros Padrões Estruturais

| Padrão | Propósito | Interfaces | Modifica comportamento? |
|---|---|---|---|
| **Adapter** | Converter interfaces incompatíveis | **Diferentes** | Não |
| Facade | Simplificar subsistema complexo | Nova + existentes | Não |
| Decorator | Adicionar responsabilidades | **Mesma** | Sim (adiciona) |

---

## 📚 Referências

- GAMMA, E. et al. **Design Patterns: Elements of Reusable Object-Oriented Software**. Addison-Wesley, 1995.
- MARTIN, R. C. **Agile Software Development: Principles, Patterns, and Practices**. Prentice Hall, 2003.
- REFACTORING GURU. **Adapter Design Pattern**. Disponível em: https://refactoring.guru/design-patterns/adapter
- ORACLE CORPORATION. **Java SE Documentation**. Disponível em: https://docs.oracle.com/en/java/

---

## 📄 Licença

Código-fonte disponibilizado para fins acadêmicos.
