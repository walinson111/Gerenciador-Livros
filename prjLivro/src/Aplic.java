import java.util.Scanner;
/**
 *
 * @author Walinson
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada;
        entrada = new Scanner(System.in);
        Livro objLiv;
        int id, opcao, diasAtraso;
        String titulo;
        double valMulta = 5;
        
        System.out.println("Digite o número de identificação do livro: ");
        id = entrada.nextInt();
        
        System.out.println("Digite o titulo do livro: ");
        titulo = entrada.next();
        
        objLiv = new Livro(id, titulo);
        objLiv.setValMultaDiaria(valMulta);
        
         do{
            System.out.println("\n1 - Consultar livro");
            System.out.println("2 - Emprestar livro");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Sair");
            System.out.print("\n\t\tDigite a opção: ");
            opcao = entrada.nextInt();
            
            if(opcao == 1){
                System.out.println("\nIdentificação: " + objLiv.getIdentificacao());
                System.out.println("Título: " + objLiv.getTitulo());
                if(objLiv.getSituacao() == false){
                    System.out.println("Situação: Disponível");
                }else{
                    System.out.println("Situação: Emprestado");
                }
            }
            else if(opcao == 2){
                if(objLiv.getSituacao() == true){
                    System.out.println("\nO livro está emprestado");
                }else{
                    objLiv.emprestar();
                    System.out.println("\nOperação de empréstimo realizada com sucesso");
                }
            }
            else if(opcao == 3){
                if(objLiv.getSituacao() == false){
                    System.out.println("\nO livro já está disponível");
                }else{
                    System.out.println("\n\t\tDigite a quantidade de dias em atraso: ");
                    diasAtraso = entrada.nextInt();
                    
                    System.out.println("\nOperação de devolução realizada com sucesso");
                    
                    if(objLiv.devolver(opcao) > 0){
                        System.out.println("Valor da multa a ser pago: " + objLiv.devolver(diasAtraso));
                    }
                }
            }

        }while(opcao < 4);
        
    }
    
}
