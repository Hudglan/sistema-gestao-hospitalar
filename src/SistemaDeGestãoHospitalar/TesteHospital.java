package SistemaDeGestãoHospitalar;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TesteHospital {
    public static void main(String[] args) {
        GestãoHospitalar gs = new GestãoHospitalar("HGP", 30000.0);

        Medico medico1 = new Medico("36541280198", "Dr. Carlos", "(94) 99871-7586", 45,
                "C001", 12000.0, 160, true, "CRM/PA 12345", Especialidades.CARDIOLOGIA,
                4, 900.0
        );
        Medico medico2 = new Medico("21256362014", "Dr. Lucas", "(94) 99213-1415", 50,
                "N001", 10000.0, 160, true, "CRM/PA 32165", Especialidades.NEUROLOGIA,
                6, 800.0
        );
        Medico medico3 = new Medico("78945632158", "Dr. João", "(94) 98175-3562", 30,
                "CG001", 16000.0, 160, true, "CRM/PA 12345", Especialidades.CLINICO_GERAL,
                4, 900.0
        );
        Enfermeiro enfermeiro1 = new Enfermeiro("09521743509","Enf. Luana Sousa", 24,"(94) 9976549879", "E001",
                4000.0, 30, true, "COREN/PA 098789", "clinica geral", 15, 200.0);

        Enfermeiro enfermeiro2 = new Enfermeiro("12532476587","Enf. Luara de Jesus", 22,"(94) 981475632", "E002",
                6000.0, 30, true, "COREN/PA 098789", "uti", 20, 500.0);

        Paciente paciente1 = new Paciente("87635820087", "Deglan","(94) 981234565",
                18, tipoSanguineo.A_POS,"P001", true,400.0);

        Paciente paciente2 = new Paciente("87634821087", "Veranilse","(94) 981334295",
                36, tipoSanguineo.AB_NEG,"P002", true,500.0);
        paciente2.adicionarAlergia("Lactose");

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dataTeste = null;
        try {
            dataTeste = sdf.parse("16/10/2025");
        } catch (Exception e) {
            e.printStackTrace();
        }

        Atendimento atendimentoTeste = new Atendimento(
                1, paciente2, medico1, enfermeiro1, dataTeste,
                "Consulta de Alergia", 200.0,
                2, 1);
        Atendimento atendimentoTeste2 = new Atendimento(
                2, paciente1, medico2, enfermeiro2, dataTeste, "Consulta de rotina", 200.0,
                2, 1);

        System.out.println("HOSPITAL: " + gs.getNomeHospital());

        System.out.println("===== MEDICOS =====");
        System.out.println("Nome: " + medico1.getNome() +
                "Especialidade: "+medico1.getEspecialidade()+"Crm: " + medico1.getCrm());

        System.out.println("Nome: " + medico2.getNome() +
                "Especialidade: "+medico2.getEspecialidade()+"Crm: " + medico2.getCrm());

        System.out.println("===PACIENTES===");
        System.out.println("Nome: " + paciente1.nome + "\n" + "Idade: " + paciente1.idade);
        System.out.println("Nome: " + paciente2.nome + "\n" + "Idade: " + paciente2.idade);

        System.out.println("=====ATENDIMENTOS=====");

        System.out.println("Total de atendimentos do Dr. Carlos: " + medico1.getAtendimentos().size());

        for (Atendimento a : medico1.getAtendimentos()) {
            System.out.println("Paciente: " + a.getPaciente().getNome());
            System.out.println("Data: " + sdf.format(a.getDataAtendimento()));
            System.out.println("Diagnóstico: " + a.getDiagnostico());
        }

        System.out.println("Total de atendimentos do Dr. Lucas: " + medico2.getAtendimentos().size());

        for (Atendimento a : medico2.getAtendimentos()) {
            System.out.println("Paciente: " + a.getPaciente().getNome());
            System.out.println("Data: " + sdf.format(a.getDataAtendimento()));
            System.out.println("Diagnóstico: " + a.getDiagnostico());
        }
    }
}
