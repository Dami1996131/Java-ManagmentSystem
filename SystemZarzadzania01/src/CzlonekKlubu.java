public class CzlonekKlubu {

    private int id;
    private String imie;
    private String nazwisko;
    private String typKarnetu;


    public CzlonekKlubu(int id, String imie, String nazwisko, String typKarnetu){
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.typKarnetu = typKarnetu;
    }


    public int getId(){return this.id;}
    public String getImie(){return this.imie;}
    public String getNazwisko(){return this.nazwisko;}
    public String getTypKarnetu(){return this.typKarnetu;}


    public void wyswietlInformacje(){
        System.out.println("Towje id: " + this.id + " Imie i nazwisko: " + this.imie + " " + this.nazwisko + " typ karneru: " + this.typKarnetu );
    }
}
