import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int loop = 0;
        Scanner menu = new Scanner(System.in);

        empresa empresa = new empresa();

        while (loop != 4) {
            System.out.println("===== Sistema Empresarial =====");
            System.out.println("1. Adicionar Funcionario Novo");
            System.out.println("2. Listar Funcionarios");
            System.out.println("3. Executar tarefas");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = menu.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("======= Selecione o tipo de Funcionario =========");
                    System.out.println("[1] Gerente");
                    System.out.println("[2] Desenvolvedor");
                    System.out.println("[3] Funcionario Generico");
                    int opcaofuncionario = menu.nextInt();
                    switch (opcaofuncionario){
                        case 1:
                            funcionario gerente2 = new gerente();
                            empresa.adicionarFuncionario(gerente2);
                            break;
                        case 2:
                            funcionario desenvolvedor2 = new desenvolvedor();
                            empresa.adicionarFuncionario(desenvolvedor2);
                            break;
                        case 3:
                            funcionario generico = new funcionario();
                            empresa.adicionarFuncionario(generico);
                            break;
                        default:
                            System.out.println("Digite um Numero valido!");
                            break;
                    }
                    break;

                case 2:
                    System.out.println("======= Funcionarios da empresa =======");
                    empresa.listarFuncionarios();
                    break;

                case 3:
                    System.out.println("======== Dia de trabalho ========");
                    empresa.comecarTrabalho();
                    break;

                case 4:
                    System.out.println("Serviço concluido!");
                    loop = 4;
                    break;
                default:
                    System.out.println("Digite Valor VALIDO!");
                    break;
            }

        }


    }


}
