
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.io.File;


public class TurmaManager {

    private final String nomeArqiovp;

    public TurmaManager(String nomeArquivo) { this.nomeArquivo = nomeArquivo; }

    public Turma carrega() {
        File arquivo = new File(nomeArquivo);
        if (!arquivo.exists()) {
            return new Turma(); // Retorna objeto novo

        }
    try {
        JAXBContext context = JAXBContext.newInstance(Turma.class);
        Unmarshaller unmarshaller = context.unmarshaller();
        return (Turma) unmarshaller.unmarshal(arquivo);
    } catch (JAXBException e) {
        System.err.println("Erro ao carregar o arquivo XML: " + e.getMessage());
        e.printStackTrace();
        return new Turma(); // Retorna objeto vazio em caso de erro

    }
    }
    public void salvar(Turma turma) {
        try {
            JAXBContext context = JAXBContext.newInstance(Turma.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, "UTF-8");
            marshaller.marshal(turma, new File(nomeArquivo));
        } catch (JAXBException e) {
            System.err.println("Erro ao salvar o arquivo XML: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
