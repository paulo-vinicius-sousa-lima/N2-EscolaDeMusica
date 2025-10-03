package ucb.estudo.poo;

/**
 *
 * @author paulo.vlima
 */
public class SaxofoneExercicio extends InstrumentoMusical {
    private String tipo;
    
    public SaxofoneExercicio(String nome, String material, String tipo){
        super(nome, material);
        this.tipo = tipo;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando jazz suaves no " + super.getNome() + tipo + "... ");
        System.out.println("Melodia envolvente no saxofone.");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando a embocadura e as chaves do saxofone.");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Tipo: " + tipo);
    }
    
    public String getTipo(){
        return tipo;
    }
}
