package fr.univ_amu.m1info.io;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;
import fr.univ_amu.m1info.input.MarsRoverInput;
import fr.univ_amu.m1info.output.MarsRoverOutput;

import java.io.*;

/**
 * Responsabilités :
 *  - Lire l'entrée YAML -> MarsRoverInput
 *  - Écrire la sortie YAML <- MarsRoverOutput
 * Pas de logique métier ici (SRP).
 */
public final class YamlIO {

    private final ObjectMapper mapper;
    private final ObjectWriter writer;

    public YamlIO() {
        this.mapper = new ObjectMapper(
                new YAMLFactory()
                        .enable(YAMLGenerator.Feature.MINIMIZE_QUOTES)
                        .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
        );
        this.writer = mapper.writer(new DefaultPrettyPrinter());
    }

    /**
     * Lit l'entrée YAML depuis args[0] si fourni, sinon depuis /input.yml (classpath).
     * @throws FileNotFoundException si aucun fichier trouvé
     */
    public MarsRoverInput readInput(String[] args) throws IOException {
        InputStream is = (args != null && args.length > 0)
                ? new FileInputStream(args[0])
                : resource("/input.yml");

        if (is == null) {
            throw new FileNotFoundException("""
                Fichier d'entrée introuvable.
                - Placez 'input.yml' dans src/main/resources, OU
                - Lancez avec: ./gradlew run --args="chemin/vers/input.yml"
            """);
        }
        try (is) {
            return mapper.readValue(is, MarsRoverInput.class);
        }
    }

    /**
     * Écrit la sortie YAML dans un fichier (ex: output.yml).
     */
    public void writeOutput(File outFile, MarsRoverOutput output) throws IOException {
        writer.writeValue(outFile, output);
    }

    private InputStream resource(String path) {
        return YamlIO.class.getResourceAsStream(path);
    }
}
