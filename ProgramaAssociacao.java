public class ProgramaAssociacao {

    public static void main(String[] args) {

        Curso c1 = new Curso();
        c1.setNomeCurso("Informática");
        c1.setCargaHoraria(1200);

        Aluno a1 = new Aluno();
        a1.setNome("Kaio");
        a1.setIdade(16);
        a1.setCurso(c1);

        a1.exibirDados();
    }
}