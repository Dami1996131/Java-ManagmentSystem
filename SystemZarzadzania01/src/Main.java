public class Main {
    public static void main(String[] args) {

        KlubFitnes mojKlub = new KlubFitnes();

        // 1. Tworzymy ludzi
        CzlonekKlubu adam = new CzlonekKlubu(1, "Adam", "Nowak", "open");
        CzlonekKlubu damian = new CzlonekKlubu(2, "Damian", "Wach", "nocny");

        // 2. Dodajemy ich do "bazy" klubu
        mojKlub.dodajCzlonka(adam);
        mojKlub.dodajCzlonka(damian);

        // 3. Tworzymy i dodajemy zajęcia do grafiku klubu
        ZajeciaFitnes zumba = new ZajeciaFitnes("Zumba", 18.0);
        mojKlub.dodajZajecia("Zumba", zumba);

        // 4. Zapisujemy kogoś na zajęcia, wyciągając je z mapy klubu
        ZajeciaFitnes wybraneZajecia = mojKlub.getZajecia("Zumba");
        if (wybraneZajecia != null) {
            wybraneZajecia.zapiszNaZajecia(adam);
            wybraneZajecia.zapiszNaZajecia(damian);
        }

        zumba.listaObecnosci();

    }
}