package SistemaDeGestãoHospitalar;

import java.util.*;

public class GestãoHospitalar {
    private String nomeHospital;
    private double custoFixos;
    private List<Funcionario> listaFuncionarios;
    private List<Paciente> listaPacientes;
    private List<Atendimento> listaAtendimentos;
    private List<String> logReajustes;

    public GestãoHospitalar(String nomeHospital, double custoFixo){
        this.nomeHospital = nomeHospital;
        this.custoFixos = custoFixo;
        this.listaFuncionarios = new ArrayList<>();
        this.listaPacientes = new ArrayList<>();
        this.listaAtendimentos = new ArrayList<>();
        this.logReajustes = new ArrayList<>();
    }
    public double getCustoFixo(){
        return custoFixos;
    }

    public List<Funcionario> getListaFuncionarios(){
        return listaFuncionarios;
    }
    public String getNomeHospital(){
        return nomeHospital;
    }

    public void contratarFuncionario(Funcionario novoFuncionario){
        if (novoFuncionario != null) {
            listaFuncionarios.add(novoFuncionario);
        }
    }
    public void removerFuncionario(Funcionario funcionarioDemitido){
        listaFuncionarios.remove(funcionarioDemitido);
    }
    public void registrarPaciente(Paciente novoPaciente){
        listaPacientes.add(novoPaciente);
    }
    public void registrarAtendimentos(Atendimento novoAtendimento){
        if (novoAtendimento != null && novoAtendimento.validarAtendimento()) {
            listaAtendimentos.add(novoAtendimento);
        }
    }

    public List<Medico> buscarMedicoPorEspecialidade(String especialidade){
        List<Medico> listaMedico = new ArrayList<>();

        try {
            Especialidades esp = Especialidades.valueOf(especialidade.toUpperCase());

            for (Funcionario f : listaFuncionarios){
                if (f instanceof Medico){
                    Medico m = (Medico) f;
                    if (m.getEspecialidade() == esp) {
                        listaMedico.add(m);
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Especialidade inválida meu patrão");
        }

        return listaMedico;
    }


    public List<Paciente> buscarPacientePorTipoSanguineo(tipoSanguineo tipoSanguineo){
        List<Paciente> listaPaciente = new ArrayList<>();

        for (Paciente p : listaPacientes){
            if (p.getTipoSanguineo() == tipoSanguineo){
                listaPaciente.add(p);
            }
        }
        return listaPaciente;
    }

    public List<Medico> obterTop3Medicos(List<Medico> medicos, int mes, int ano){
        Collections.sort(medicos, new Comparator<Medico>() {
            @Override
            public int compare(Medico medico1, Medico medico2) {
                int q1 = medico1.contarAtendimentosNoPeriodo(mes, ano);
                int q2 = medico2.contarAtendimentosNoPeriodo(mes, ano);

                if (q1 != q2) {
                    return q2 - q1;
                }

                return medico1.getEspecialidade().name().compareToIgnoreCase(medico2.getEspecialidade().name());
            }
        });
        List <Medico> top3 = new ArrayList<>();
        for (int i = 0; i < medicos.size() && i < 3; i ++){
            top3.add(medicos.get(i));
        }
        return top3;
    }

    public double calcularFaturamentoMes(int mes, int ano){
        double total = 0;
        Calendar cal = Calendar.getInstance();

        for (Atendimento a : listaAtendimentos){
            cal.setTime(a.getDataAtendimento());

            int m = cal.get(Calendar.MONTH) +1;
            int y = cal.get(Calendar.YEAR);

            if ( m == mes && y == ano){
                total += a.getValorAtendimento();
            }
        }
        return total;
    }

    public double calculaFolhaPagamento(){
        double total = 0;

        for (Funcionario f : listaFuncionarios){
            if (f.ativo()){
                total += f.getSalarioBase();
            }
        }
        return total;
    }

    public double calcularLucroMes(int mes, int ano){
        double faturamento = calcularFaturamentoMes(mes, ano);
        double folhaPagamento = calculaFolhaPagamento();
        double custos = custoFixos;
        double impostos = faturamento * 0.27;

        double lucro = faturamento - folhaPagamento - custos - impostos;

        return lucro;
    }

    public void aplicarReajustesSalarial(double percentualBase){
        for (Funcionario f : listaFuncionarios){
            double percentualFinal = percentualBase;

            if ( f instanceof Medico){
                percentualFinal = percentualBase + 2;
            } else if (f instanceof Enfermeiro){
                percentualFinal = percentualBase;
            } else {
                percentualFinal = percentualBase - 2;
            }

            double salarioAtual = f.getSalarioBase();
            double reajuste = salarioAtual * (percentualFinal / 100);
            double novoSalario = salarioAtual + reajuste;

            f.setSalarioBase(novoSalario);

            String registro = "Funcionario: " + f.getNome()
            + "\n"+"| Cargo: " + f.getClass().getSimpleName()
                    + "\n"+"| Percentual aplicado: " + percentualFinal + "%" +
                    "\n" + "| Salario antigo: " + salarioAtual + "\n" + "| Salário novo: " + novoSalario;

            logReajustes.add(registro);
        }

    }

    public double calcularFolhaPagamento(int mes, int ano){
        double total = 0;

        for (Funcionario f : listaFuncionarios){
            if(f.ativo()){
                total += f.getSalarioBase();
            }
        }
        return total;
    }


}
