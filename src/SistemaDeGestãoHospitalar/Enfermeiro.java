package SistemaDeGestãoHospitalar;


public class Enfermeiro extends Funcionario{
    private String coren;
    private String setor;
    private Integer horasExtras;
    private Double valorHorasExtras;

    public Enfermeiro(String cpf, String nome, int idade, String telefone,
                      String matricula, Double salarioBase, int cargaHoraria, Boolean ativo,
                      String coren, String setor, int horasExtras, Double valorHorasExtras) {

        super(cpf, nome, telefone, idade, matricula, salarioBase, cargaHoraria, ativo);
        this.coren = coren;
        this.setor = setor;
        this.horasExtras = horasExtras;
        this.valorHorasExtras = valorHorasExtras;
    }


    @Override
    public Double calcularSalario(){
        double bonusMes = 0;

        String enf = setor.toLowerCase();

        if (enf.equals("uti")){
            bonusMes = salarioBase * 0.20;
        } else {
            if (enf.equals("cirurgia")){
                bonusMes = salarioBase * 0.15;
            } else {
                if (enf.equals("clinica geral")) {
                    bonusMes = salarioBase * 0.05;
                } else {
                    bonusMes = 0;
                }
            }
        }
        double totalExtras = horasExtras * valorHorasExtras;

        return salarioBase + totalExtras + bonusMes;
    }

}
