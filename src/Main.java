import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
  
        while (true) {
            System.out.println("\n===== MENU ======");
            System.out.println("-- 1 -> Fazer Pedido");
            System.out.println("-- 2 -> Sair");
            System.out.print("Opção: ");

            try {
                int opcao = Integer.parseInt(System.console().readLine());
                switch (opcao) {
                    case 1:
                        ArrayList<String> pedido = new ArrayList<>();
                        double valorTotal = 0.0;
                        
                        System.out.println("\n-- Fazendo Pedido --");
                        System.out.print("Qual seu nome? > ");
                        String nome = System.console().readLine();
                        
                        while (true) {
                            System.out.println("\n-- Cardápio --");
                            System.out.println("1 -> Hambúrguer - R$ 25,50");
                            System.out.println("2 -> Pizza      - R$ 35,00");
                            System.out.println("3 -> Salada     - R$ 22,00");
                            System.out.println("4 -> Refrigerante - R$ 8,00");
                            System.out.println("---------------------------");
                            System.out.println("0 -> Finalizar Pedido");
                            System.out.print("Opção: ");
                            
                            int item = Integer.parseInt(System.console().readLine());

                            if (item == 0) {
                                break;
                            }

                            switch (item) {
                                case 0:
                                    break;
                                case 1:
                                    pedido.add("Hambúrguer - R$ 25,50");
                                    valorTotal += 25.50;
                                    break;
                                case 2:
                                    pedido.add("Pizza      - R$ 35,00");
                                    valorTotal += 35.00;
                                    break;
                                case 3:
                                    pedido.add("Salada     - R$ 22,00");
                                    valorTotal += 22.00;
                                    break;
                                case 4:
                                    pedido.add("Refrigerante - R$ 8,00");
                                    valorTotal += 8.00;
                                    break;
                                default:
                                    System.out.println("Opção inválida.");
                                    break;
                            }
                        }

                        System.out.println("\n--- Nota Fiscal ---");
                        System.out.println("Cliente: " + nome);
                        System.out.println("Itens:");
                        for (String a : pedido) {
                            System.out.println(">" + a);
                        }

                        double valorFinal = valorTotal * 1.10;

                        System.out.println("---------------------");
                        System.out.printf("Valor dos Produtos: R$ %.2f\n", valorTotal);
                        System.out.printf("Taxa de Serviço (10%%): R$ %.2f\n", valorFinal-valorTotal);
                        System.out.printf("Valor Total: R$ %.2f\n", valorFinal);
                        System.out.println("---------------------");

                        System.out.print("Valor recebido em dinheiro: R$ ");
                        double valorRecebido = Double.parseDouble(System.console().readLine().replace(",", "."));

                        while(valorRecebido < valorFinal) {
                            System.out.println("Valor insuficiente!");
                            System.out.printf("Faltam R$ %.2f\n", valorFinal - valorRecebido);
                            System.out.print("Digite um novo valor recebido: R$ ");
                            valorRecebido = Double.parseDouble(System.console().readLine().replace(",", "."));
                        }

                        double troco = valorRecebido - valorFinal;
                        System.out.printf("Troco: R$ %.2f\n", troco);
                        System.out.println("Pagamento concluído...");
                        break;

                    case 2:
                        System.out.println("Encerrando o programa. Obrigado!");
                        return;

                    default:
                        System.out.println("Opção inválida. Por favor, escolha 1 ou 2.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número válido.");
            }
        }
    }
}