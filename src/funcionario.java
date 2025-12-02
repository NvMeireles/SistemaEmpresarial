public class funcionario extends pessoa{
    private String cargo;
    private double salario;

    public funcionario(String nome, int idade, String cargo, double salario) {
        super(nome, idade);
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void executarTarefa(){
        System.out.println(getNome() + " está executando uma tarefa genérica");
    }
}
