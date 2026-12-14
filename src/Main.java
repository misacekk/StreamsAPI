// Importujeme potřebné nástroje z knihoven Javy (seznamy, proudy dat, Optional atd.)
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
    // Hlavní metoda, kde celý program začíná
    public static void main(String[] args) {

        // 1. Vytvoříme jednoduchý seznam jmen
        List<String> names = Arrays.asList("Anna", "Petr", "Karel");

        // Převedeme seznam na "stream" (proud dat), vyfiltrujeme jen jména začínající na "A"
        // a každé nalezené jméno vypíšeme na obrazovku (vypíše: Anna)
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        // 2. Vytvoříme seznam čísel od 1 do 10
        List<Integer> cisla = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Vyfiltrujeme jen sudá čísla (zbytek po dělení dvěma je 0) a vypíšeme je (2, 4, 6, 8, 10)
        cisla.stream()
                .filter(c -> c % 2 == 0)
                .forEach(System.out::println);

        // 3. Automaticky vygenerujeme seznam čísel od 10 do 20 (včetně)
        // .boxed() převede základní čísla (int) na objekty (Integer), aby mohly jít do seznamu
        List<Integer> num = IntStream.rangeClosed(10, 20).boxed().toList();

        // Vyfiltrujeme čísla dělitelná třemi a vypíšeme je (12, 15, 18)
        num.stream()
                .filter(n -> n % 3 == 0)
                .forEach(System.out::println);

        // 4. Metoda .map() mění data – zde změní každé jméno na jeho délku (počet písmen)
        // Vypíše: 4, 4, 5
        names.stream()
                .map(String::length)
                .forEach(System.out::println);

        // 5. Kombinace více kroků:
        List<String> longUpperNames = names.stream()
                .filter(name -> name.length() >= 4) // Vybere jména se 4 a více písmeny
                .map(String::toUpperCase)           // Převede je na VELKÁ PÍSMENA
                .toList();                          // Uloží výsledek do nového seznamu
        System.out.println(longUpperNames);         // Vypíše: [ANNA, PETR, KAREL]

        // 6. Starší způsob uložení výsledku do seznamu (dnes se častěji používá kratší .toList())
        List<String> aNames = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());      // Výsledek: [Anna]

        // 7. Vezme každé jméno a "uřízne" z něj jen první písmeno (od pozice 0 do 1)
        // Výsledek v seznamu: ["A", "P", "K"]
        List<String> firstLetters = names.stream()
                .map(name -> name.substring(0, 1))
                .toList();

        // 8. Spojí všechna jména do jednoho textu a oddělí je čárkou a mezerou
        String joined = names.stream()
                .collect(Collectors.joining(", "));
        System.out.println(joined);                 // Vypíše: Anna, Petr, Karel

        // 9. Spočítá, kolik jmen má více než 3 písmena (výsledek uloží do proměnné, nevypisuje)
        long count = names.stream()
                .filter(name -> name.length() > 3)
                .count();                           // Výsledek: 3

        // 10. Spočítá, kolik jmen začíná na "A", a rovnou výsledek vypíše
        long aCount = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();
        System.out.println(aCount);                 // Vypíše: 1

        // 11. Zjistí (true/false), jestli ALESPOŇ JEDNO jméno v seznamu obsahuje písmeno "e"
        boolean nameE = names.stream()
                .anyMatch(name -> name.contains("e"));
        System.out.println(nameE);                  // Vypíše: true (protože Petr a Karel mají "e")

        // 12. Najde úplně první prvek v seznamu ("Anna") a pak zkontroluje, jestli má víc než 3 písmena.
        // Optional je "krabička", která může, ale nemusí obsahovat výsledek (chrání před pádem programu).
        Optional<String> first = names.stream()
                .findFirst()
                .filter(name -> name.length() > 3);

        // .get() vytáhne hodnotu z krabičky Optional (vypíše: Anna).
        // Poznámka: Kdyby první jméno mělo 3 a méně písmen, krabička by byla prázdná a .get() by vyhodilo chybu!
        System.out.println(first.get());
    }
}