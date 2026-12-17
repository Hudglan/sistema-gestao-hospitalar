package SistemaDeGestãoHospitalar;

public abstract class Funcionario extends Pessoa {
    protected String matricula;
    protected Double salarioBase;
    protected int cargaHoraria;
    protected Boolean ativo;

    public Funcionario(String cpf,String nome,String telefone, int idade, String matricula, Double salarioBase, int cargaHoraria, Boolean ativo){
        super(cpf, nome,telefone,idade);
        this.matricula = matricula;
        this.salarioBase = salarioBase;
        this.cargaHoraria = cargaHoraria;
        this.ativo = ativo;
    }
    public Double getSalarioBase() {
        return salarioBase;
    }
    public boolean ativo(){
        return ativo;
    }

    public void setSalarioBase(Double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public abstract Double calcularSalario();
}
