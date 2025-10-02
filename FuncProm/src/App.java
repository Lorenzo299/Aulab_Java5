import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {

        // List<Person> persone = List.of(
        // new Person("Lollooo", Gender.MALE),
        // new Person("BOO", Gender.MALE),
        // new Person("AAA", Gender.MALE),
        // new Person("LELLA", Gender.FEMALE),
        // new Person("BELLA", Gender.FEMALE));

        // List<Person> femmenee = new ArrayList<>();

        // for (Person fem : persone) {
        // if (fem.gender.equals(Gender.FEMALE)) {
        // femmenee.add(fem);
        // System.out.println(fem.getName());
        // }
        // }

        // APPROCCIO DICHIARATIVO LISTA PERSONE
        // List<Person> femmenee = persone.stream()
        // .filter(p -> p.gender.equals(Gender.FEMALE)).toList();

        // for (var fem : femmenee) {
        // System.out.println(fem.getName());
        // }

        // APPROCCIO DICHIARATIVO LISTA INT
        // List<Integer> numeri = List.of(1, 2, 3, 4, 5, 6);
        // Integer result = numeri.stream()
        // .filter(n -> n % 2 == 0)
        // .map(n -> n * n)
        // .reduce(0, Integer::sum);

        // System.out.println(result);

        // LAMBDA CON IN UNA PRADICATE CHE RITORNA TUTTI I NUMERI PARI

        // List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        // Predicate<Integer> check = n -> n % 2 == 0;
        // List<Integer> result =
        // nums.stream().filter(check).collect(Collectors.toList());

        // for (Integer num : result) {
        // System.out.println(num);
        // }

        List<Apple> apples = List.of(
                new Apple(Color.GREEN, 20),
                new Apple(Color.GREEN, 170),
                new Apple(Color.GREEN, 30),
                new Apple(Color.RED, 200),
                new Apple(Color.RED, 230));

        // APPLICAZIONE METODI COLORI DIRETTI
        // List<Apple> greenApple = getGreenApple(apples);
        // List<Apple> redApple = getRedApple(apples);

        // System.out.println(greenApple.size());
        // System.out.println(redApple.size());

        // for (var app : greenApple) {
        // System.out.println(app.color);
        // }
        // for (var app : redApple) {
        // System.out.println(app.color);
        // }

        // APPLICAZIONE METODO UNICO
        // List<Apple> rosse = getApple(apples, Color.RED);
        // System.out.println(rosse.size());

        // APPLICAZIONE METODO PREDICATE
        // List<Apple> greenApples = appleList(apples, new PredicateGreen());
        // List<Apple> redApples = appleList(apples, new PredicateRed());
        // List<Apple> lightApples = appleList(apples, new PredicateLight());
        // List<Apple> heavyApples = appleList(apples, new PredicateHeavy());

        // System.out.println(
        // greenApples.size() + "/n" + redApples.size() + "/n" + lightApples.size() +
        // "/n" + heavyApples.size());

        // QUI METODO DIRETTO CHE NO C'è A LEZIONE... APPLICARE LE LAMBADA DIRETTAMENTE
        // ALLA LISTA, SENZA UTILIZZARE IL METODO
        List<Apple> greenApples = apples.stream().filter(a -> a.color.equals(Color.GREEN)).toList();
        List<Apple> redApples = apples.stream().filter(a -> a.color.equals(Color.RED)).toList();
        List<Apple> lightApples = apples.stream().filter(a -> a.getWeight() < 150).toList();
        List<Apple> heavyApples = apples.stream().filter(a -> a.getWeight() >= 150).toList();

        System.out.println(greenApples.size());
        System.out.println(redApples.size());
        System.out.println(lightApples.size());
        System.out.println(heavyApples.size());

        //
    }

    // METODO PER VERDI
    // public static List<Apple> getGreenApple(List<Apple> apple) {
    // List<Apple> green = new ArrayList<>();
    // for (Apple app : apple) {
    // if (app.color.equals(Color.GREEN)) {
    // green.add(app);
    // }
    // }
    // return green;
    // }

    // METODO PER ROSSE
    // public static List<Apple> getRedApple(List<Apple> apple) {
    // List<Apple> red = new ArrayList<>();
    // for (Apple app : apple) {
    // if (app.color.equals(Color.RED)) {
    // red.add(app);
    // }
    // }
    // return red;
    // }

    // METODO GENERICO
    // public static List<Apple> getApple(List<Apple> apple, Color color) {
    // List<Apple> gen = new ArrayList<>();
    // for (Apple app : apple) {
    // if (app.color.equals(color)) {
    // gen.add(app);
    // }
    // }
    // return gen;
    // }

    // METODO PER PESO
    // public static List<Apple> appleHeavy(List<Apple> apple, int weight) {
    // List<Apple> app = new ArrayList<>();
    // for (var a : apple) {
    // if (weight < a.getWeight()) {
    // app.add(a);
    // }
    // }
    // return app;
    // }

    // METODO PREDICATE
    public static List<Apple> appleList(List<Apple> apple, PredicateInterface predicate) {
        List<Apple> apples = new ArrayList<>();
        for (var app : apple) {
            if (predicate.test(app)) {
                apples.add(app);
            }
        }
        return apples;
    }

    // STESSO METODO CON LA CLASSE PREDICATE
    public static List<Apple> appleList(List<Apple> apple, Predicate<Apple> predicate) {
        List<Apple> apples = new ArrayList<>();
        for (var app : apple) {
            if (predicate.test(app)) {
                apples.add(app);
            }
        }
        return apples;
    }
}
