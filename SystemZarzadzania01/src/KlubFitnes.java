import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class KlubFitnes {

    private ArrayList<CzlonekKlubu> czlonekKlubu = new ArrayList<>();
    private Map<String, ZajeciaFitnes> mapaZajec = new HashMap<>();

    public void dodajCzlonka(CzlonekKlubu c){
        czlonekKlubu.add(c);
        System.out.println("Dodano nowego członaka: " + c.getImie() + " " + c.getNazwisko());
    }

    public void dodajZajecia(String nazwaZajec, ZajeciaFitnes z){
        this.mapaZajec.put(nazwaZajec.toLowerCase(), z);
    }

    public CzlonekKlubu znajdzCzlonkaPoId(int id){
        return czlonekKlubu.stream().filter(c ->c.getId() == id).findFirst().orElse(null);

    }
    public ZajeciaFitnes getZajecia(String nazwa){
        return mapaZajec.get(nazwa.toLowerCase());
    }



}
