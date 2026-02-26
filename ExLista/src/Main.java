import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        List<Objeto> list = new ArrayList<>();

        for(int i = 0; i <= 5; i++){
            System.out.println("Digite o valor do ID: ");
            int id = sc.nextInt();
            System.out.println("Digite a descrição: ");
            String desc = sc.next();
            list.add(new Objeto(id, desc));
        }


        for(int i = 0; i < 2; i++){
            System.out.println("Digite o indice do objeto para alterar: ");
            int indice = sc.nextInt();

            if(indice < list.size()){
                System.out.println("Digite o novo ID: ");
                int novoID = sc.nextInt();
                System.out.println("Digite a nova descrição: ");
                String novaDesc = sc.next();

                list.get(indice).setId(novoID); //get acessa o indice e seta o Id original para o novo id
                list.get(indice).setDesc(novaDesc);
            }
        }

        for(int i = 0; i < 2; i++){
            System.out.println("Digite o indice do objeto para excluir: ");
            int indice = sc.nextInt();

            if(indice < list.size()){
                list.remove(indice); //remove o indice escolhido anteriormente 
                System.out.println("Objeto removido!");
            }
        }

        System.out.println("======Registros======");
        for(Objeto i : list){
            System.out.println(i.toString());
        }
        sc.close(); 
    }
}
