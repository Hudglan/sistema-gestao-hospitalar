package SistemaDeGestãoHospitalar;

import java.util.Date;

public class Atendimento {
    private int codigoAtendimento;
    private Paciente paciente;
    private Medico medico;
    private Enfermeiro enfermeiro;
    private Date dataAtendimento;
    private String diagnostico;
    private Double valorAtendimento;
    protected int horasMedico;
    protected int horasEnfermeiro;

    public Atendimento(int codigoAtendimento, Paciente paciente, Medico medico, Enfermeiro enfermeiro,
                       Date dataAtendimento, String diagnostico, Double valorAtendimento, int horasMedico, int horasEnfermeiro){
        this.codigoAtendimento = codigoAtendimento;
        this.paciente = paciente;
        this.medico = medico;
        this.enfermeiro = enfermeiro;
        this.dataAtendimento = dataAtendimento;
        this.diagnostico = diagnostico;
        this.valorAtendimento = valorAtendimento;
        this.horasMedico = horasMedico;
        this.horasEnfermeiro = horasEnfermeiro;
        if (validarAtendimento()) {
            medico.adicionarAtendimento(this);
        }
    }

    public int getCodigoAtendimento(){
        return this.codigoAtendimento;
    }

    public void setCodigoAtendimento(int novoCodigoAtendimento) {
        this.codigoAtendimento = novoCodigoAtendimento;
    }
    public Paciente getPaciente(){
        return this.paciente;
    }
    public void setPaciente(Paciente novoPaciente){
        this.paciente = novoPaciente;
    }
    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Enfermeiro getEnfermeiro() {
        return enfermeiro;
    }

    public void setEnfermeiro(Enfermeiro enfermeiro) {
        this.enfermeiro = enfermeiro;
    }

    public Date getDataAtendimento() {
        return dataAtendimento;
    }

    public void setDataAtendimento(Date dataAtendimento) {
        this.dataAtendimento = dataAtendimento;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Double getValorAtendimento() {
        return valorAtendimento;
    }

    public void setValorAtendimento(double valorAtendimento) {
        this.valorAtendimento = valorAtendimento;
    }

    public boolean validarCodigo(){
        return codigoAtendimento > 0;
    }
    public boolean validarData(){
        if (dataAtendimento == null)
            return false;

        Date hoje = new Date();

        return !dataAtendimento.after(hoje);
    }

    public boolean validarAtendimento() {
        return validarCodigo() && validarData() && paciente != null && medico != null
                && enfermeiro != null && valorAtendimento != null && valorAtendimento >= 0;
    }
    public double calcularCustoAtendimento() {

        Double custoMedico = 0.0;
        Double custoEnfermeiro = 0.0;

        if (medico != null && medico.getCargaHoraria() > 0) {
            custoMedico = (medico.getSalarioBase() / medico.getCargaHoraria()) * horasMedico;
        }

        if (enfermeiro != null) {
            custoEnfermeiro = (enfermeiro.getSalarioBase() / enfermeiro.getCargaHoraria()) * horasEnfermeiro;
        }

        double custoFixoHospital = valorAtendimento * 0.20;
        double medicamentosMateriais = valorAtendimento * 0.15;
        double depreciacaoEquipamentos = valorAtendimento * 0.05;

        double custoTotal = custoMedico + custoEnfermeiro + custoFixoHospital + medicamentosMateriais + depreciacaoEquipamentos;

        return custoTotal;
    }

}
