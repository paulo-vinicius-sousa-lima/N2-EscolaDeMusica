package ucb.estudo.poo;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author paulo.vlima
 */
public class EscolaDeMusica {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("Iniciar Orquestra");
        
        InstrumentoMusical[] banda = new InstrumentoMusical[4];

        banda[0] = new ViolaoExercicio("Violão", "Madeira", 6);
        banda[1] = new SaxofoneExercicio("Safone", "Metal", "alto");
        banda[2] = new PianoExercicio("Piano", "Madeira", 30);
        banda[3] = new BateriaExercicio("Bateria", "Metal", 10);
        
        EscolaDeMusica escola = new EscolaDeMusica();
        
        escola.apresentar(banda);
        escola.contarInstrumentosPorTipo(banda);
    }
    
    public void apresentar(InstrumentoMusical[] banda) {
        
        System.out.println("==== A ORQUESTRA VAI COMEÇAR ====");
        
        System.out.println("---- afinando instrumentos ----");
        for(InstrumentoMusical instrumento : banda){
            instrumento.afinar();
        }
        System.out.println();
        
        System.out.println("---- instrumentos começaram a tocar ----");
        for(InstrumentoMusical instrumento : banda){
            instrumento.tocar();
        }
        System.out.println();
        
        System.out.println("---- mostrando informações do instrumentos ----");
        for(int i = 0; i < banda.length; i++){
            System.out.println("Instrumento musical " + (i + 1) + " : ");
            banda[i].mostrarInformacoes();
            System.out.println();
        }
        
    }
    
    public void contarInstrumentosPorTipo(InstrumentoMusical[] instrumentos) {
        System.out.println("ESTATISTICAS DA ORQUESTRA");
        
        int violoes = 0, pianos = 0, baterias = 0, saxofones = 0, outros = 0;
        
        for(InstrumentoMusical instrumento : instrumentos){
            if(instrumento instanceof ViolaoExercicio){
                violoes++;
            }
            else if(instrumento instanceof PianoExercicio){
                pianos++;
            }
            else if(instrumento instanceof BateriaExercicio){
                baterias++;
            }
            else if(instrumento instanceof SaxofoneExercicio){
                saxofones++;
            }
            else{
                outros++;
            }
        }
        
        System.out.println("Total de instrumentos: " + instrumentos.length);
        System.out.println("Violoes: " + violoes);
        System.out.println("Pianos: " + pianos);
        System.out.println("Baterias: " + baterias);
        System.out.println("Saxofones: " + saxofones);
        System.out.println("Outros: " + outros);
        
    }
    
}
