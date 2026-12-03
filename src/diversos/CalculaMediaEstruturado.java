package diversos;

public class CalculaMediaEstruturado {
    public static void main(String[] args ){
        int[] notas = {5,6,7,8};

        for(int i =0; i< notas.length; i++){
            System.out.printf("nota %d = %d\n", i+1, notas[i]);
        }
        System.out.println("________________________");
        //for aprimorado
        for (int nota:notas){System.out.println("nota " + nota);
        }
    }
}
