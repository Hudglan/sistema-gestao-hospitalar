package SistemaDeGestãoHospitalar;


import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
public class Medico extends Funcionario{
    private String crm;
    private Especialidades especialidade;
    private Integer plantoesMes;
    private Double valorPlantao;
    private List<Atendimento> atendimentos;

    public Medico(String cpf, String nome, String telefone, int idade,String matricula,Double salarioBase,int cargaHoraria,Boolean ativo, String crm, Especialidades especialidade,
    Integer plantoesMes, Double valorPlantao ){
        super(cpf,nome,telefone,idade, matricula, salarioBase, cargaHoraria, ativo);
        this.crm = crm;
        this.especialidade = especialidade;
        this.plantoesMes = plantoesMes;
        this.valorPlantao = valorPlantao;
        this.atendimentos = new ArrayList<>();
    }
    public List<Atendimento> getAtendimentos(){
        return atendimentos;
    }
    public String getCrm(){
        return crm;
    }

    public Especialidades getEspecialidade(){
        return especialidade;
    }

    @Override
    public Double calcularSalario() {
        double bonusMes = 0.0;

        if (especialidade == Especialidades.CARDIOLOGIA) {
            bonusMes = salarioBase * 0.15;
        } else if (especialidade == Especialidades.NEUROLOGIA) {
            bonusMes = salarioBase * 0.12;
        } else if (especialidade == Especialidades.PEDIATRIA) {
            bonusMes = salarioBase * 0.10;
        } else {
            bonusMes = salarioBase * 0.05;
        }

        double totalPlantoes = plantoesMes * valorPlantao;

        return salarioBase + totalPlantoes + bonusMes;
    }

    public int contarAtendimentosNoPeriodo( int mes, int ano) {

        int total = 0;
        Calendar cal = Calendar.getInstance();

        for (Atendimento a : atendimentos) {

            Date data = a.getDataAtendimento();
            cal.setTime(data);

            int mesAt = cal.get(Calendar.MONTH) + 1;
            int anoAt = cal.get(Calendar.YEAR);

            if (mesAt == mes && anoAt == ano) {
                total++;
            }
        }
        return total;
    }
    public void adicionarAtendimento(Atendimento a) {
        if (a != null) {
            atendimentos.add(a);
        }
    }
    public boolean validarCRM() {

        if (crm == null)
            return false;

        return crm.matches("CRM/[A-Z]{2} \\d{5}");
    }

    public boolean validarEspecialidade() {
    return especialidade != null;
    }
    public boolean validarPlantoes(){
        return plantoesMes >= 0 && plantoesMes <= 30;
    }
    public boolean validarValorPlantao(){
        return valorPlantao >= 0;
    }
    public boolean validarMedico() {
        return validarCRM()
                && validarEspecialidade()
                && validarPlantoes()
                && validarValorPlantao()
                && validarPessoa();
    }
}
