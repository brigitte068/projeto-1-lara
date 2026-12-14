import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ArrayList<Produto> estoque = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        int opcao = -1;
        int proximoId = 1;
        while (opcao != 0) {
            System.out.println("MENU");
            System.out.println("1 - Cadastrar medicamento");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Buscar por nome");
            System.out.println("4 - Remover");
            System.out.println("5 - Listar com estoque baixo");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção:");
            try {
                opcao = teclado.nextInt();
            } catch (Exception e) {
                System.out.println("Erro ao ler a opção. Tente novamente.");
                teclado.nextLine(); // Limpa o buffer do scanner
                continue; // Volta para o início do loop
            }
            teclado.nextLine();
            switch (opcao) {
                case 1:
                    Produto medicamento = new Produto();
                    medicamento.id = proximoId;
                    proximoId++;
                    System.out.println("coloque o nome do medicamento solicitado:");
                    medicamento.nome = teclado.nextLine();
                    while (medicamento.nome.trim().isEmpty()) {
                        System.out.println("O nome não pode ficar vazio, digite novamente:");
                        medicamento.nome = teclado.nextLine();
                    }
                    System.out.println("coloque o principio ativo do medicamento solicitado:");
                    medicamento.principioAtivo = teclado.nextLine();
                    System.out.println("coloque a quantidade do medicamento:");
                    medicamento.quantidade = teclado.nextInt();
                    teclado.nextLine();
                    while (medicamento.quantidade < 0) {
                        System.out.println("A quantidade não pode ser menor que 0");
                        medicamento.quantidade = teclado.nextInt();
                        teclado.nextLine();
                    }
                    System.out.println("coloque a validade do medicamento em formato de data (AAAA-MM-DD):");
                    medicamento.validade = LocalDate.parse(teclado.nextLine());
                    while (medicamento.validade.isBefore(LocalDate.now())) {
                        System.out.println("A data de validade do medicamento não pode estar vencida");
                        medicamento.validade = LocalDate.parse(teclado.nextLine());
                    }
                    estoque.add(medicamento);
                    System.out.println("Medicamento adicionado com sucesso!");
                    break;
                case 2:
                    if (estoque.isEmpty()) {
                        System.out.println("Não há medicamentos cadastrados");
                    } else
                        for (Produto item : estoque) {
                            System.out.println("id: " + item.id);
                            System.out.println("nome: " + item.nome);
                            System.out.println("principioAtivo: " + item.principioAtivo);
                            System.out.println("quantidade: " + item.quantidade);
                            System.out.println("validade: " + item.validade);
                        }
                    break;
                case 3:
                    System.out.println("Qual medicamento você está a procura?");
                    String busca = teclado.nextLine();
                    boolean encontrou = false;
                    for (Produto item : estoque) {
                        if (item.nome.toLowerCase().contains(busca.toLowerCase())) {
                            System.out.println("id: " + item.id);
                            System.out.println("nome: " + item.nome);
                            System.out.println("principioAtivo: " + item.principioAtivo);
                            System.out.println("quantidade: " + item.quantidade);
                            System.out.println("validade: " + item.validade);
                            encontrou = true;
                        }
                    }
                    if (!encontrou) {
                        System.out.println("Nenhum medicamento foi encontrado!");
                    }
                    break;
                case 4:
                    System.out.println("Qual o ID do medicamento?");
                    int idRemover = teclado.nextInt();
                    teclado.nextLine();

                    Produto paraRemover = null;
                    for (Produto item : estoque) {
                        if (item.id == idRemover) {
                            paraRemover = item;
                            break;
                        }
                    }
                    if (paraRemover != null) {
                        estoque.remove(paraRemover);
                        System.out.println("Medicamento removido com sucesso!");
                    } else {
                        System.out.println("Medicamento informado não foi encontrado com o ID.");
                    }
                    break;
                case 5:
                    boolean achou = false;
                    for (Produto item : estoque) {
                        if (item.quantidade < 5) {
                            System.out.println("id: " + item.id);
                            System.out.println("nome: " + item.nome);
                            System.out.println("principioAtivo: " + item.principioAtivo);
                            System.out.println("quantidade: " + item.quantidade);
                            System.out.println("validade: " + item.validade);
                            achou = true;
                        }
                    }
                    if (!achou) {
                        System.out.println("Nenhum medicamento com o estoque baixo.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida fofo(A)");
                    break;
            }
        }
        teclado.close();
    }
}
