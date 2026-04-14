public class Empresa {
    public Funcionario funcionario;

    public Empresa(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public void exibirDados() {
        System.out.println("Qual o nome do funcionário: " + funcionario.nome + ",Salário: R$ " + funcionario.salario);
    }
}