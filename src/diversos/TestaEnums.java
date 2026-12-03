package diversos;

public class TestaEnums {
    public static void main(String[] args){
        DiasSemana dia = DiasSemana.DOMINGO;{System.out.println("Uêêba, Folga!");}

        for(DiasSemana diasSemana : DiasSemana.values()){System.out.println(diasSemana);}

        dia = DiasSemana.DOMINGO;
        switch(dia){
            case SEGUNDA: System.out.println("Segunda-feira"); break;
            case TERCA: System.out.println("Terça-feira"); break;
            case QUARTA: System.out.println("Quarta-feira");break;
            case QUINTA: System.out.println("Quinta-feira");break;
            case SEXTA: System.out.println("Sexta-feira");break;
            case SABADO, DOMINGO: System.out.println("Weekend");
        }
    }
}
