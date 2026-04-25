import javax.swing.*;

public class Trener{

    private String imie;
    private String nazwisko;
    private String specjalizacja;

    public Trener(String imie, String nazwisko, String specjalizacja){
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.specjalizacja = specjalizacja;
    }
    public String getImie(){return this.imie;}
    public String getNazwisko(){return this.nazwisko;}

    public String getSpecjalizacja(){return this.specjalizacja;}
}
