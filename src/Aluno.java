public class Aluno extends Pessoa {
    private String curso;

    public Aluno(int id, String nome, int idade, String curso) {
        super(id, nome, idade);
        this.curso = curso;
    }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    @Override
    public String toString() {
        return super.toString() + " | Curso: " + curso;
    }
}
