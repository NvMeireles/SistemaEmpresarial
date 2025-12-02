public class gerente extends funcionario{

    public gerente(String nome, int idade, String cargo, double salario) {
        super(nome, idade, cargo, salario);
    }

    @Override
    public void executarTarefa() {
        System.out.println(getNome() + " está gerenciando a equipe");
    }
}
