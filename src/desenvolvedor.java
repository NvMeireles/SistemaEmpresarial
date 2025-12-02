public class desenvolvedor extends funcionario{

    public desenvolvedor(String nome, int idade, String cargo, double salario) {
        super(nome, idade, cargo, salario);
    }

    @Override
    public void executarTarefa() {
        System.out.println(getNome() + " está desenvolvendo software");
    }
}
