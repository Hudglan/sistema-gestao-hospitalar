package SistemaDeGestãoHospitalar;

public abstract class Pessoa {
    protected String cpf;
    protected String nome;
    protected String telefone;
    protected int idade;

    public Pessoa(String cpf, String nome, String telefone, Integer idade){
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.idade = idade;
    }
    public String getNome(){
        return nome;
    }

    public boolean validarIdade(){
        return idade >= 0 && idade <= 120;

    }

    public boolean validarNome(){
        if (nome == null || nome.trim().isEmpty())
            return false;

        if (nome.length() > 150)
            return false;

        String [] quantidade = nome.trim().split("\\s+");
        return quantidade.length >= 2;
    }

    public boolean validarTelefone(){
        if(telefone == null)
            return false;

        return telefone.matches("\\(\\d{2}\\) \\d{4,5}-\\d{4}");
    }

    public boolean validarCPF(){
        if(cpf == null)
            return false;

        String cpfOrgnaizado = cpf.replace(".","").replace("-", "");

        boolean todosIguais = true;
        for (int i = 1; i < 1; i++){
            if (cpfOrgnaizado.charAt(i) != cpfOrgnaizado.charAt(0)){
                todosIguais = false;
                break;
            }
        }
        if (todosIguais)
            return false;

        int soma = 0;
        for (int i = 0; i < 9; i++){
            soma +=(cpfOrgnaizado.charAt(i) - '0' * (10 - i));
        }

        int dig1 = 11 - (soma % 11);
        if (dig1 >= 10) dig1 = 0;

        soma = 0;
        for (int i = 0; i < 10; i++){
            soma += (cpfOrgnaizado.charAt(i) - '0') * (11 - 1);
        }

        int dig2 = 11 - (soma % 11);
        if (dig2 >= 10) dig2 = 0;

        return dig1 == (cpfOrgnaizado.charAt(9) - '0')
        && dig2 == (cpfOrgnaizado.charAt(10) - '0');
    }
    public boolean validarPessoa() {
        return validarCPF()
                && validarNome()
                && validarIdade()
                && validarTelefone();
    }
}
