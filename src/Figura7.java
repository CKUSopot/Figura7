/**
 * 6. Wzorując się na przykładzie 3 utwórz program Figura7 rozszerzając funkcjonalności
 * programu Figura6:
 * • dopisz nowy prywatny atrybut typu String nazwa,
 * • dodaj nowy konstruktor uwzgledniający nazwę obiektu
 * • dodaj setter i getter obsługujące pole nazwa
 * • dodaj metodę wypisz() wypisującą nazwę obiektu
 * • dodaj kolejną metodę wypisz(String opis) wypisującą opis oraz nazwę obiektu
 */


class Trojkat {
    private float bokA; // private float bokA, bokB, bokC
    private float bokB;
    private float bokC;

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    private String nazwa;

    public float getBokA() {
        return bokA;
    }

    public void setBokA(float bokA) {
        if(bokA<0) bokA = -bokA;
        this.bokA = bokA;
    }

    public float getBokB() {
        return bokB;
    }

    public void setBokB(float bokB) {
        if(bokB<0) bokB = -bokB;
        this.bokB = bokB;
    }

    public float getBokC() {
        return bokC;
    }

    public void setBokC(float bokC) {
        if(bokC<0) bokC = -bokC;
        this.bokC = bokC;
    }

    public Trojkat(float bokA, float bokB, float bokC) {
        this.setBokA(bokA);
        this.setBokB(bokB);
        this.setBokC(bokC);
        this.setNazwa(nazwa);
    }

    public float obliczPole() {
        //float polowaObwod = (bokA+bokB+bokC)/2;
        float polowaObwod = this.obliczObwod()/2;
        float pole = (float) Math.sqrt(polowaObwod*(polowaObwod-bokA)*(polowaObwod-bokB)*(polowaObwod-bokC));
        return pole;
    }

    public float obliczObwod() {
        return this.bokA + this.bokB + this.bokC;
    }

    public void wypisz() {
        System.out.print(this.nazwa);
    }

    public void wypisz(String opis) {
        System.out.printf("%s %s %.2f, %.2f, %.2f", opis, this.nazwa, this.bokA, this.bokB, this.bokC);
    }
}
public class Figura7 {
    public static void main(String[] args) {
        Trojkat trojkat = new Trojkat(23, -34, 56);
        trojkat.setNazwa("Trojkat o bokach ");
        float pole = trojkat.obliczPole();
        float obwod = trojkat.obliczObwod();
        trojkat.wypisz();
        System.out.printf("%.2f, %.2f, %.2f  ------>  pole %.2f oraz obwod %.2f\n", trojkat.getBokA(), trojkat.getBokB(),trojkat.getBokC(), pole, obwod);
        trojkat.wypisz("Opisanie: ");
    }
}
