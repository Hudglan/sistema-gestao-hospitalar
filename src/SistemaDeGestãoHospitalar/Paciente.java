package SistemaDeGestãoHospitalar;

import java.util.ArrayList;
import java.util.List;

public class Paciente extends Pessoa implements Descontos{
    private String codigoPaciente;
    private tipoSanguineo tipoSanguineo;
    private List<String> alergias;
    private boolean possuiConvenio;
    private Double valorConsulta;

    public Paciente(String cpf, String nome, String telefone, int idade,tipoSanguineo tipoSanguineo, String codigoPaciente, boolean possuiConvenio, Double valorConsulta){
        super(cpf, nome, telefone, idade);
        this.codigoPaciente = codigoPaciente;
        this.tipoSanguineo = tipoSanguineo;
        this.alergias = new ArrayList<>();
        this.possuiConvenio = possuiConvenio;
        this.valorConsulta = valorConsulta;
    }
    public void adicionarAlergia(String alergia) {
        alergias.add(alergia);
    }

    public tipoSanguineo getTipoSanguineo(){
        return tipoSanguineo;
    }

    @Override
    public Double calcularDesconto(){
        double percentualDesconto = 0.0;

        if (possuiConvenio){
            percentualDesconto += 0.20;
        }

        if (alergias != null && alergias.size() >= 3){
            percentualDesconto += 0.10;
        }

        double valorComDesconto = valorConsulta - (valorConsulta * percentualDesconto);
        return valorComDesconto;
    }
    public boolean validarTipoSanguineo(){
        return tipoSanguineo != null;
    }
    public boolean validarValorConsulta(){
        return valorConsulta >= 0;
    }
    public boolean validarAlergias(){
        return alergias != null;
    }

    public boolean validarPaciente() {
        return validarTipoSanguineo()
                && validarValorConsulta()
                && validarAlergias()
                && validarPessoa();
    }

}
