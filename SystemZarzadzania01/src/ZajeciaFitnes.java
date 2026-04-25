import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ZajeciaFitnes {

    private String nazwaZajec;
    private double godzina;
    private Set<CzlonekKlubu> zapisaneOsoby = new HashSet<>();

    public ZajeciaFitnes(String nazwaZajec, double godzina){
        this.nazwaZajec = nazwaZajec;
        this.godzina = godzina;
    }

    public void przypiszTrenera(Trener t){
        if(nazwaZajec.toLowerCase().equals(t.getSpecjalizacja())){
            System.out.println("Twoje zajęcia porprowadzi trener: " + t.getImie() + " " + t.getNazwisko());
        } else if (!nazwaZajec.toLowerCase().equals(t.getSpecjalizacja())) {
            System.out.println("Trener: " + t.getImie() + " " + t.getNazwisko() + " nie może zostać przypisany do zajęć: " + this.nazwaZajec);
        }
    }
    public String getNazwaZajec(){return this.nazwaZajec;}

    public void zapiszNaZajecia(CzlonekKlubu c){
        if(this.zapisaneOsoby.add(c)) {
            System.out.println("Dodałeś nowego członka do zajęć");
        }else{
            System.out.println("Osoba jest juz zapisana");
        }
    }

    public void listaObecnosci(){
        System.out.println("Lista na zajęcia: " + nazwaZajec + ": "  );
        zapisaneOsoby.stream().map(z -> z.getNazwisko().toUpperCase()).forEach(System.out::println);
    }
}
