import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> x = new ArrayList();
        List<Integer> y = new ArrayList();
        List<Integer> xPlusY = new ArrayList(); //a
        Set<Integer> zSet = new TreeSet(); //b
        List<Integer> xMinusY = new ArrayList();//c
        int p = 4;
        List<Integer> xPlusYLimitedByP = new ArrayList(); //d

        java.util.Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            int nr = rand.nextInt(10);
            x.add(nr);

            if (zSet.contains(nr) != true) {
                zSet.add(nr);
            }
            if (nr <= 4) {
                xPlusYLimitedByP.add(nr);
            }
        }

        for (int i = 0; i < 7; i++) {
            int nr = rand.nextInt(10);
            y.add(nr);
            if (zSet.contains(nr) != true) {
                zSet.add(nr);
            }
            if (nr <= 4) {
                xPlusYLimitedByP.add(nr);
            }
        }
        Collections.sort(x);
        Collections.sort(y);
        Collections.sort(xPlusYLimitedByP);

        xPlusY.addAll(x);
        xPlusY.addAll(y);

        xMinusY.addAll(x);
        xMinusY.removeAll(y);

        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("xPlusY: " + xPlusY);
        System.out.println("zSet: " + zSet);
        System.out.println("xMinusY: " + xMinusY);
        System.out.println("xPlusYLimitedByP: " + xPlusYLimitedByP);


        List<Student> studenti = new ArrayList<>();
        studenti.add(new Student("Popescu" ,"Marian", "225_3"));
        studenti.add(new Student("Popescu", "Maria", "225_3"));
        studenti.add(new Student("Popa", "Marian", "225_3"));
        studenti.add(new Student("Bica", "Irina", "225_3"));
        studenti.add(new Student("Badea", "Ion", "225_1"));
        studenti.add(new Student("Cacoveanu", "Andreea", "225_1"));
        studenti.add(new Student("Onofrei", "Mircea", "225_1"));

        for (Student s : studenti) {
            for (int i = 0; i < 5; i++) {
                s.adaugaNota(rand.nextInt(7) + 4);
            }
        }

        List<Student> integralisti = studenti.stream()
                .filter(Student::esteIntegralist)
                .collect(Collectors.toList());

        List<Student> restantieri = studenti.stream()
                .filter(s -> !s.esteIntegralist())
                .collect(Collectors.toList());

        studenti.sort(Comparator
                .comparing(Student::getGrupa)
                .thenComparing(Student::getNume)
                .thenComparing(Student::getPrenume));

        System.out.println("toti studentii: ");
        studenti.forEach(System.out::println);

        // b2) integraliști - descrescător după medie
        integralisti.sort((a, b) -> Double.compare(b.medie(), a.medie()));
        System.out.println("studentii integralisti:");
        integralisti.forEach(System.out::println);

        // b3) restanțieri - crescător după nr. restanțe
        restantieri.sort(Comparator.comparingLong(Student::nrRestante));
        System.out.println("studentii restantieri: ");
        restantieri.forEach(System.out::println);
    }
    ;}