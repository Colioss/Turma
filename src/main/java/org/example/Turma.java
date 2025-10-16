import jakarta.xml.bind.XmlElement;
import jakarta.xml.bind.XmlElementWrapper;
import jakarta.xml.bind.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "turma")
public class Turma {

    private List<Aluno> alunos = new ArrayList<>();

    @XmlElementWrapper(name = "alunos")
    @XmlElement(name = "aluno")
    public List<Aluno> getAlunos() { return alunos; }

    public void setAlunos(List<Aluno> alunos) { this.alunos = alunos; }

}
