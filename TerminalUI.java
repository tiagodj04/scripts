package bar.ui;

import bar.model.*;
import bar.service.GestorBar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TerminalUI {
    private final GestorBar gestor;
    private final Scanner sc;

    public TerminalUI() {
        this.gestor = new GestorBar();
        this.sc = new Scanner(System.in);
    }

    // ─── Utilitários de formatação ─────────────────────────────────────────────

    private void limparEcra() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void linha() {
        System.out.println("─".repeat(60));
    }

    private void tituloBloco(String titulo) {
        System.out.println();
        linha();
        System.out.printf("  %s%n", titulo);
        linha();
    }

    private void pausar() {
        System.out.print("\nPressione ENTER para continuar...");
        sc.nextLine();
    }

    private int lerOpcao(int min, int max) {
        while (true) {
            System.out.print("→ Opção: ");
            try {
                int opcao = Integer.parseInt(sc.nextLine().trim());
                if (opcao >= min && opcao <= max) return opcao;
                System.out.printf("  Introduza um número entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Introduza um número válido.");
            }
        }
    }

    private String lerTexto(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                if (v > 0) return v;
                System.out.println("  Introduza um valor positivo.");
            } catch (NumberFormatException e) {
                System.out.println("  Valor inválido.");
            }
        }
    }

    private int lerInteiro(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v > 0) return v;
                System.out.println("  Introduza um número positivo.");
            } catch (NumberFormatException e) {
                System.out.println("  Número inválido.");
            }
        }
    }

    // ─── Arranque ─────────────────────────────────────────────────────────────

    public void iniciar() {
        limparEcra();
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════╗");
        System.out.println("  ║     BAR UPT - Sistema de Atendimento     ║");
        System.out.println("  ║     Universidade Portucalense  2025/26   ║");
        System.out.println("  ╚══════════════════════════════════════════╝");
        System.out.println();

        while (true) {
            if (!gestor.temSessao()) {
                menuInicial();
            } else {
                String role = gestor.getUtilizadorAtual().getRole();
                switch (role) {
                    case "cliente"     -> menuCliente();
                    case "funcionario" -> menuFuncionario();
                    case "admin"       -> menuAdmin();
                }
            }
        }
    }

    // ─── Menu Inicial ─────────────────────────────────────────────────────────

    private void menuInicial() {
        System.out.println("  1. Iniciar Sessão");
        System.out.println("  2. Registar (novo cliente)");
        System.out.println("  0. Sair");
        System.out.println();

        int op = lerOpcao(0, 2);
        switch (op) {
            case 1 -> fazerLogin();
            case 2 -> registarCliente();
            case 0 -> { System.out.println("\n  Até logo!\n"); System.exit(0); }
        }
    }

    private void fazerLogin() {
        tituloBloco("INICIAR SESSÃO");
        String email    = lerTexto("Email: ");
        String password = lerTexto("Password: ");

        if (gestor.login(email, password)) {
            System.out.printf("%n  Bem-vindo/a, %s!%n", gestor.getUtilizadorAtual().getNome());
            pausar();
            limparEcra();
        } else {
            System.out.println("  ✘ Credenciais inválidas. Tente novamente.");
            pausar();
        }
    }

    private void registarCliente() {
        tituloBloco("REGISTO DE NOVO UTILIZADOR");
        String nome  = lerTexto("Nome: ");
        String email = lerTexto("Email: ");
        String pass  = lerTexto("Password (mín. 8 caracteres): ");

        try {
            gestor.registarCliente(nome, email, pass);
            System.out.println("  ✔ Registo efetuado com sucesso! Pode agora iniciar sessão.");
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    // ─── Menu Cliente ─────────────────────────────────────────────────────────

    private void menuCliente() {
        tituloBloco("MENU CLIENTE - " + gestor.getUtilizadorAtual().getNome());
        Cliente c = (Cliente) gestor.getUtilizadorAtual();
        System.out.printf("  Saldo disponível: %.2f€%n%n", c.getSaldo());
        System.out.println("  1. Ver menu do bar");
        System.out.println("  2. Fazer pedido");
        System.out.println("  3. Os meus pedidos");
        System.out.println("  4. Cancelar pedido");
        System.out.println("  5. Pagar pedido");
        System.out.println("  6. Carregar saldo");
        System.out.println("  7. Alterar password");
        System.out.println("  0. Terminar sessão");
        System.out.println();

        int op = lerOpcao(0, 7);
        switch (op) {
            case 1 -> verMenuBar();
            case 2 -> fazerPedido();
            case 3 -> verMeusPedidos();
            case 4 -> cancelarPedido();
            case 5 -> pagarPedido();
            case 6 -> carregarSaldo();
            case 7 -> alterarPassword();
            case 0 -> { gestor.logout(); limparEcra(); System.out.println("  Sessão terminada.\n"); }
        }
    }

    private void verMenuBar() {
        tituloBloco("MENU DO BAR UPT");
        System.out.println("  1. Ver todos os produtos");
        System.out.println("  2. Filtrar por categoria");
        System.out.println("  0. Voltar");
        System.out.println();

        int op = lerOpcao(0, 2);
        if (op == 0) return;

        if (op == 1) {
            System.out.println();
            for (Categoria cat : Categoria.values()) {
                List<Produto> lista = gestor.getProdutosPorCategoria(cat);
                if (!lista.isEmpty()) {
                    System.out.println("  ┌─ " + cat.getDescricao().toUpperCase());
                    for (Produto p : lista) {
                        System.out.println("  │  " + p);
                    }
                    System.out.println("  └" + "─".repeat(58));
                }
            }
        } else {
            System.out.println("\n  Categorias disponíveis:");
            Categoria[] cats = Categoria.values();
            for (int i = 0; i < cats.length; i++) {
                System.out.printf("  %d. %s%n", i + 1, cats[i].getDescricao());
            }
            System.out.print("→ Opção: ");
            try {
                int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
                if (idx >= 0 && idx < cats.length) {
                    List<Produto> lista = gestor.getProdutosPorCategoria(cats[idx]);
                    System.out.println("\n  " + cats[idx].getDescricao().toUpperCase());
                    linha();
                    if (lista.isEmpty()) {
                        System.out.println("  Sem produtos disponíveis nesta categoria.");
                    } else {
                        lista.forEach(p -> System.out.println("  " + p));
                    }
                }
            } catch (NumberFormatException ignored) {}
        }
        pausar();
    }

    private void fazerPedido() {
        tituloBloco("NOVO PEDIDO");
        List<Produto> disponiveis = gestor.getProdutosDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("  Não há produtos disponíveis de momento.");
            pausar();
            return;
        }

        Pedido pedido = gestor.criarPedido();
        List<ItemPedido> itensPedido = new ArrayList<>();

        while (true) {
            System.out.println("\n  ─── PRODUTOS DISPONÍVEIS ───────────────────────────");
            for (Produto p : disponiveis) {
                System.out.println("  " + p);
            }
            System.out.println();

            if (!itensPedido.isEmpty()) {
                System.out.println("  ─── CARRINHO ───────────────────────────────────────");
                double subtotal = 0;
                for (ItemPedido item : itensPedido) {
                    System.out.println("  " + item);
                    subtotal += item.getSubtotal();
                }
                System.out.printf("  Total parcial: %.2f€%n", subtotal);
                System.out.println();
            }

            System.out.println("  Digite o ID do produto para adicionar");
            System.out.println("  C - Confirmar pedido");
            System.out.println("  X - Cancelar");
            System.out.print("→ ");
            String entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("X")) return;

            if (entrada.equalsIgnoreCase("C")) {
                if (itensPedido.isEmpty()) {
                    System.out.println("  Adicione pelo menos um produto ao carrinho.");
                    continue;
                }
                // Adicionar itens ao pedido e confirmar
                for (ItemPedido item : itensPedido) {
                    pedido.adicionarItem(item);
                }
                try {
                    gestor.confirmarPedido(pedido);
                    System.out.printf("%n  ✔ Pedido #%d confirmado! Total: %.2f€%n",
                            pedido.getId(), pedido.calcularTotal());
                    System.out.println("  Pode pagar no balcão ou pelo saldo da conta.");
                } catch (Exception e) {
                    System.out.println("  ✘ " + e.getMessage());
                }
                pausar();
                return;
            }

            try {
                int prodId = Integer.parseInt(entrada);
                Produto p = gestor.getProdutoPorId(prodId);
                if (p == null || !p.isDisponivel()) {
                    System.out.println("  Produto inválido ou indisponível.");
                    continue;
                }
                int qty = lerInteiro("  Quantidade: ");

                // Verificar se já está no carrinho
                boolean existe = false;
                for (ItemPedido it : itensPedido) {
                    if (it.getProduto().getId() == prodId) {
                        System.out.println("  Produto já no carrinho. Remova e adicione novamente com a quantidade total.");
                        existe = true;
                        break;
                    }
                }
                if (!existe) {
                    itensPedido.add(new ItemPedido(p, qty));
                    System.out.printf("  ✔ %s x%d adicionado ao carrinho.%n", p.getNome(), qty);
                }
            } catch (NumberFormatException e) {
                System.out.println("  Opção inválida.");
            }
        }
    }

    private void verMeusPedidos() {
        tituloBloco("OS MEUS PEDIDOS");
        List<Pedido> pedidos = gestor.getPedidosDoCliente();
        if (pedidos.isEmpty()) {
            System.out.println("  Não tem pedidos registados.");
        } else {
            pedidos.forEach(p -> System.out.println("  " + p));
        }
        pausar();
    }

    private void cancelarPedido() {
        tituloBloco("CANCELAR PEDIDO");
        List<Pedido> pedidos = gestor.getPedidosDoCliente();
        List<Pedido> cancelaveis = pedidos.stream()
                .filter(p -> p.getEstado() == EstadoPedido.PENDENTE)
                .toList();
        if (cancelaveis.isEmpty()) {
            System.out.println("  Não tem pedidos que possam ser cancelados (apenas pedidos PENDENTES).");
            pausar();
            return;
        }
        cancelaveis.forEach(p -> System.out.println("  " + p));
        System.out.println();
        int id = lerInteiro("Nº do pedido a cancelar (0 para voltar): ");
        if (id == 0) return;
        try {
            if (gestor.cancelarPedido(id)) {
                System.out.println("  ✔ Pedido cancelado. Stock reposto.");
            } else {
                System.out.println("  ✘ Não foi possível cancelar (já em preparação ou entregue).");
            }
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void pagarPedido() {
        tituloBloco("PAGAR PEDIDO");
        Cliente c = (Cliente) gestor.getUtilizadorAtual();
        List<Pedido> pedidos = gestor.getPedidosDoCliente();
        List<Pedido> porPagar = pedidos.stream()
                .filter(p -> !p.isPago() && p.getEstado() != EstadoPedido.CANCELADO)
                .toList();
        if (porPagar.isEmpty()) {
            System.out.println("  Não tem pedidos por pagar.");
            pausar();
            return;
        }
        porPagar.forEach(p -> System.out.println("  " + p));
        System.out.println();
        System.out.printf("  Saldo disponível: %.2f€%n%n", c.getSaldo());
        int id = lerInteiro("Nº do pedido a pagar (0 para voltar): ");
        if (id == 0) return;

        System.out.println("  Método de pagamento:");
        System.out.println("  1. Saldo da conta");
        System.out.println("  2. Dinheiro (balcão)");
        System.out.println("  3. MBWay (balcão)");
        int metodoOp = lerOpcao(1, 3);
        String metodo = switch (metodoOp) {
            case 1 -> "saldo";
            case 2 -> "Dinheiro";
            case 3 -> "MBWay";
            default -> "Dinheiro";
        };

        try {
            gestor.pagarPedido(id, metodo);
            System.out.printf("  Saldo após pagamento: %.2f€%n", c.getSaldo());
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void carregarSaldo() {
        tituloBloco("CARREGAR SALDO");
        Cliente c = (Cliente) gestor.getUtilizadorAtual();
        System.out.printf("  Saldo atual: %.2f€%n", c.getSaldo());
        double valor = lerDouble("  Valor a carregar (€): ");
        try {
            c.carregarSaldo(valor);
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void alterarPassword() {
        tituloBloco("ALTERAR PASSWORD");
        String nova = lerTexto("Nova password (mín. 8 caracteres): ");
        String conf = lerTexto("Confirmar password: ");
        if (!nova.equals(conf)) {
            System.out.println("  ✘ As passwords não coincidem.");
            pausar();
            return;
        }
        try {
            gestor.getUtilizadorAtual().alterarPassword(nova);
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    // ─── Menu Funcionário ─────────────────────────────────────────────────────

    private void menuFuncionario() {
        tituloBloco("MENU FUNCIONÁRIO - " + gestor.getUtilizadorAtual().getNome());
        System.out.println("  1. Ver pedidos pendentes");
        System.out.println("  2. Atualizar estado de pedido");
        System.out.println("  3. Ver menu completo (com stock)");
        System.out.println("  4. Atualizar stock de produto");
        System.out.println("  5. Adicionar produto ao menu");
        System.out.println("  6. Alertas de stock baixo");
        System.out.println("  7. Relatório de vendas");
        System.out.println("  8. Alterar password");
        System.out.println("  0. Terminar sessão");
        System.out.println();

        int op = lerOpcao(0, 8);
        switch (op) {
            case 1 -> verPedidosPendentes();
            case 2 -> atualizarEstadoPedido();
            case 3 -> verMenuCompleto();
            case 4 -> atualizarStock();
            case 5 -> adicionarProduto();
            case 6 -> verAlertasStock();
            case 7 -> { try { gestor.gerarRelatorioVendas(); } catch(Exception e){ System.out.println("  ✘ "+e.getMessage()); } pausar(); }
            case 8 -> alterarPassword();
            case 0 -> { gestor.logout(); limparEcra(); System.out.println("  Sessão terminada.\n"); }
        }
    }

    private void verPedidosPendentes() {
        tituloBloco("PEDIDOS PENDENTES / EM PREPARAÇÃO");
        List<Pedido> pendentes = gestor.getPedidosPendentes();
        if (pendentes.isEmpty()) {
            System.out.println("  Não há pedidos pendentes.");
        } else {
            pendentes.forEach(p -> {
                System.out.println("  " + p);
                p.getItens().forEach(item -> System.out.println("     " + item));
                System.out.println();
            });
        }
        pausar();
    }

    private void atualizarEstadoPedido() {
        tituloBloco("ATUALIZAR ESTADO DE PEDIDO");
        List<Pedido> pedidos = gestor.getTodosPedidos();
        if (pedidos.isEmpty()) {
            System.out.println("  Não há pedidos registados.");
            pausar();
            return;
        }
        pedidos.stream()
               .filter(p -> p.getEstado() != EstadoPedido.ENTREGUE && p.getEstado() != EstadoPedido.CANCELADO)
               .forEach(p -> System.out.println("  " + p));
        System.out.println();

        int id = lerInteiro("Nº do pedido (0 para voltar): ");
        if (id == 0) return;

        System.out.println("  Novo estado:");
        EstadoPedido[] estados = EstadoPedido.values();
        for (int i = 0; i < estados.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, estados[i].getDescricao());
        }
        int estadoOp = lerOpcao(1, estados.length);
        try {
            gestor.atualizarEstadoPedido(id, estados[estadoOp - 1]);
            System.out.printf("  ✔ Pedido #%d → %s%n", id, estados[estadoOp - 1].getDescricao());
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void verMenuCompleto() {
        tituloBloco("MENU COMPLETO (GESTÃO DE STOCK)");
        System.out.printf("  %-4s %-20s %-16s %7s %8s %s%n",
                "ID", "Produto", "Categoria", "Preço", "Stock", "Estado");
        linha();
        gestor.getTodosProdutos().forEach(p -> System.out.println("  " + p));
        pausar();
    }

    private void atualizarStock() {
        tituloBloco("ATUALIZAR STOCK");
        gestor.getTodosProdutos().forEach(p -> System.out.println("  " + p));
        System.out.println();
        int id  = lerInteiro("ID do produto: ");
        int qty = lerInteiro("Quantidade a adicionar: ");
        try {
            gestor.atualizarStock(id, qty);
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void adicionarProduto() {
        tituloBloco("ADICIONAR PRODUTO AO MENU");
        String nome    = lerTexto("Nome do produto: ");
        String desc    = lerTexto("Descrição: ");
        double preco   = lerDouble("Preço (€): ");
        int stock      = lerInteiro("Stock inicial: ");

        System.out.println("  Categoria:");
        Categoria[] cats = Categoria.values();
        for (int i = 0; i < cats.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, cats[i].getDescricao());
        }
        int catOp = lerOpcao(1, cats.length);

        try {
            gestor.adicionarProduto(nome, desc, preco, stock, cats[catOp - 1]);
            System.out.println("  ✔ Produto adicionado com sucesso.");
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }

    private void verAlertasStock() {
        tituloBloco("⚠  ALERTAS DE STOCK BAIXO");
        List<Produto> baixo = gestor.getProdutosStockBaixo();
        if (baixo.isEmpty()) {
            System.out.println("  Nenhum alerta de stock. Tudo OK!");
        } else {
            System.out.println("  Os seguintes produtos têm stock baixo (≤ mínimo):");
            System.out.println();
            baixo.forEach(p -> System.out.printf("  ⚠  %-20s | Stock atual: %d%n", p.getNome(), p.getStock()));
        }
        pausar();
    }

    // ─── Menu Admin ───────────────────────────────────────────────────────────

    private void menuAdmin() {
        tituloBloco("MENU ADMINISTRADOR - " + gestor.getUtilizadorAtual().getNome());
        System.out.println("  1. Ver pedidos pendentes");
        System.out.println("  2. Atualizar estado de pedido");
        System.out.println("  3. Ver menu completo (com stock)");
        System.out.println("  4. Atualizar stock de produto");
        System.out.println("  5. Adicionar produto ao menu");
        System.out.println("  6. Remover produto do menu");
        System.out.println("  7. Ver todos os utilizadores");
        System.out.println("  8. Alertas de stock baixo");
        System.out.println("  9. Relatório de vendas");
        System.out.println(" 10. Alterar password");
        System.out.println("  0. Terminar sessão");
        System.out.println();

        int op = lerOpcao(0, 10);
        switch (op) {
            case 1  -> verPedidosPendentes();
            case 2  -> atualizarEstadoPedido();
            case 3  -> verMenuCompleto();
            case 4  -> atualizarStock();
            case 5  -> adicionarProduto();
            case 6  -> removerProduto();
            case 7  -> verTodosUtilizadores();
            case 8  -> verAlertasStock();
            case 9  -> { try { gestor.gerarRelatorioVendas(); } catch(Exception e){ System.out.println("  ✘ "+e.getMessage()); } pausar(); }
            case 10 -> alterarPassword();
            case 0  -> { gestor.logout(); limparEcra(); System.out.println("  Sessão terminada.\n"); }
        }
    }

    private void removerProduto() {
        tituloBloco("REMOVER PRODUTO DO MENU");
        gestor.getTodosProdutos().forEach(p -> System.out.println("  " + p));
        System.out.println();
        int id = lerInteiro("ID do produto a remover (0 para voltar): ");
        if (id == 0) return;
        String conf = lerTexto("Confirmar remoção? (S/N): ");
        if (conf.equalsIgnoreCase("S")) {
            try {
                if (gestor.removerProduto(id)) {
                    System.out.println("  ✔ Produto removido com sucesso.");
                } else {
                    System.out.println("  ✘ Produto não encontrado.");
                }
            } catch (Exception e) {
                System.out.println("  ✘ " + e.getMessage());
            }
        }
        pausar();
    }

    private void verTodosUtilizadores() {
        tituloBloco("TODOS OS UTILIZADORES");
        try {
            gestor.getTodosUtilizadores().forEach(u -> System.out.println("  " + u));
        } catch (Exception e) {
            System.out.println("  ✘ " + e.getMessage());
        }
        pausar();
    }
}
