package br.nicolas;

import java.text.DecimalFormat;

import static javax.swing.JOptionPane.*;
import static java.lang.Integer.parseInt;
import static java.lang.Double.parseDouble;
import static javax.swing.JOptionPane.showInputDialog;

public class Main {
    static Pedido[] pedidos = new Pedido[100];
    static int indexPedido = 0;
    static DecimalFormat df = new DecimalFormat("#,##0.00");
    public static void main(String[] args) {

        int opcao;
        do {
            String aux = gerarMenu();
            opcao = parseInt(showInputDialog(aux));

            switch (opcao) {
                case 1 -> registrarPedido();
                case 2 -> addItem();
                case 3 -> fecharPedido();
                case 4 -> pedidosAbertos();
                case 5 -> faturamento();
                case 6 -> showMessageDialog(null, "Sistema Bean & Code encerrado. Até logo!");
            }

        } while (opcao != 6);
    }

    private static String gerarMenu() {
        String aux = "#### Bean & Code Café ####\n";
        aux += "[1] Registrar novo pedido\n";
        aux += "[2] Adicionar item a um pedido\n";
        aux += "[3] Finalizar pedido\n";
        aux += "[4] Listar pedidos em aberto\n";
        aux += "[5] Exibir faturamento do dia\n";
        aux += "[6] Sair\n";
        return aux;
    }

    private static void faturamento() {
        double total = 0;
        for (int i = 0; i < indexPedido; i++) {
            if(pedidos[i].getStatus().equals("FECHADO")){
                total += pedidos[i].calcularTotal();
            }
        }
        showMessageDialog(null,"Total faturado com pedidos finalizados foi de: R$" + df.format(total));
    }

    private static void pedidosAbertos() {
        int cont = 0;
        for (int i = 0; i < indexPedido; i++) {
            if(pedidos[i].getStatus().equals("ABERTO")){
                showMessageDialog(null, pedidos[i].getDados());
                cont++;
            }
        }
        if(cont == 0){
            showMessageDialog(null,"Nem um pedido aberto");
        }
    }

    private static void fecharPedido() {
        int numeroPedido = parseInt(showInputDialog("Digite o número do pedido  "));
        Pedido pedido = pesquisar(numeroPedido);
        if(pedido != null && pedido.getStatus().equals("ABERTO")){
            pedido.setStatus("FECHADO");
            showMessageDialog(null,pedido.getDados());
            return;
        }
        showMessageDialog(null,"Pedido não encontrado!");

    }

    private static void addItem() {
        int numeroPedido = parseInt(showInputDialog("Digite o número do pedido  "));
        Pedido pedido = pesquisar(numeroPedido);
        if(pedido != null && pedido.getStatus().equals("ABERTO")){
            String nomeProduto = showInputDialog("Digite o nome do produto  ");
            double preco = parseDouble(showInputDialog("Digite o valor do pedido  "));
            int quantidade = parseInt(showInputDialog("Digite a quantidade do item  "));
            pedido.adicionarItem(new ItemPedido(nomeProduto, preco, quantidade));
            return;
        }
        showMessageDialog(null,"Pedido não encontrado!");
    }

    private static void registrarPedido() {
        int numeroPedido;
        String nome, cpf;
        numeroPedido = parseInt(showInputDialog("Digite o número do pedido  "));
        Pedido pedido = pesquisar(numeroPedido);
        if(pedido == null ) {
            nome = showInputDialog("Digite seu nome  ");
            cpf = showInputDialog("Digite seu CPF  ");
            pedidos[indexPedido++] = new Pedido(numeroPedido, new Cliente(nome, cpf));
            return;
        }
        showMessageDialog(null, "Número já existe");
    }

    private static Pedido pesquisar(int numeroPedido) {
        for (int i = 0; i < indexPedido; i++) {
            if (numeroPedido == pedidos[i].getNumeroPedido()) {
                if(pedidos[i].getStatus().equals("FECHADO")){
                    showMessageDialog(null, "Não é possivel adicionar itens!!");
                }
                return pedidos[i];
            }
        }
        return null;
    }
}
