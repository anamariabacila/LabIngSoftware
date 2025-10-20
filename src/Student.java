import java.util.*;

public class Student {
    private String nume;
    private String prenume;
    private String grupa;
    private List<Integer> note;

    public Student(String nume, String prenume, String grupa) {
        this.nume = nume;
        this.prenume = prenume;
        this.grupa = grupa;
        this.note = new ArrayList<>();
    }

    public String getNume() { return nume; }
    public String getPrenume() { return prenume; }
    public String getGrupa() { return grupa; }

    public void adaugaNota(int nota) {
        note.add(nota);
    }

    public boolean esteIntegralist() {
        return note.stream().allMatch(n -> n >= 5);
    }

    public double medie() {
        return note.stream().mapToInt(n -> n).average().orElse(0);
    }

    public long nrRestante() {
        return note.stream().filter(n -> n < 5).count();
    }

    @Override
    public String toString() {
        return String.format("%s | %-10s %-10s | Medie: %.2f | Note: %s",
                grupa, nume, prenume, medie(), note);
    }
}
