public class Main {
    public static void main(String[] args) {

        empresa empresa = new empresa();

        funcionario gerente1 = new gerente("Carlos", 49, "gerente", 9000);

        funcionario desenvolvedor1 = new desenvolvedor("Jorge", 25, "desenvolvedor", 5000);

        empresa.adicionarFuncionario(gerente1);
        empresa.adicionarFuncionario(desenvolvedor1);

        System.out.println("Funcionarios da empresa:");
        empresa.listarFuncionarios();

        System.out.println("Dia de trabalho");
        empresa.comecarTrabalho();

    }


}
