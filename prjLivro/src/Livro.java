/**
 *
 * @author Walinson
 */
public class Livro {
    private int identificacao;
    private String titulo;
    private boolean situacao;
    private double valMultaDiaria = 5;
    
    public Livro(int id, String t){
        identificacao = id;
        titulo = t;
        situacao = false;
    }
    
    public void setValMultaDiaria(double m){
        valMultaDiaria = m;
    }
    
    public int getIdentificacao(){
        return(identificacao);
    }
    
    public String getTitulo(){
        return(titulo);
    }
    
    public boolean getSituacao(){
        return(situacao);
    }
    
    public void emprestar(){
        situacao = true;
    }
    
    public double devolver(int diasAtraso){
        situacao = false;
        if(diasAtraso > 0){
            return(diasAtraso * valMultaDiaria);
        }
        return 0;
    }
    
}
