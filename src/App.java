
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.chrono.HijrahDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class App {

    static int age = 25;              // variable
    static final double PI = 3.14;    // constante
    static String nom = "Hassan";
    static final int NUMBER = 42;     // constante
    static char letter = '@';        // variable
    static char a = '\u0040';
    static String txt = "Bonjour Hassan";

    static LocalDate date = LocalDate.now();
    static LocalTime time = LocalTime.now();
    static LocalDateTime dateTime = LocalDateTime.now();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    static LocalDate today = LocalDate.now();
    static HijrahDate hijriDate = HijrahDate.from(today);

    static String formattedDateTime = dateTime.format(formatter);

    static LocalDate parsedDate = LocalDate.parse("2025-12-17");
    static LocalDate d = LocalDate.of(2025, 12, 17);
    static String mois = d.getMonth()
            .getDisplayName(TextStyle.FULL, Locale.FRENCH);

    //static String jour = d.getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("ar", "Maroc"));
    static String jour = d.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("ar-MA"));

    //static  Scanner sc = new Scanner(System.in);
    //static String s = sc.nextLine();
    //static LocalDate d1 = LocalDate.parse(s);
    static int ab = 10, bc = 3;

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("Age: " + age);
        System.out.println("PI: " + PI);
        System.out.println("Nom: " + nom);
        System.out.println("Number: " + NUMBER);
        System.out.println("Letter: " + letter);
        System.out.println("Character a: " + a);
        System.out.println("Text: " + txt.length() + " " + txt.toUpperCase() + " " + txt.toLowerCase() + " " + txt.contains("Hassan") + " " + txt.startsWith("Bon")
                + " " + txt.endsWith("an") + " " + txt.substring(0, 7) + " " + txt.replace("Hassan", "Ahmed") + " " + txt.trim() + " " + txt.toLowerCase() + " " + txt.toUpperCase() + " " + txt.indexOf("H"));
        System.out.println("============================== ");
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("DateTime: " + dateTime);
        System.out.println("Formatted DateTime: " + formattedDateTime);
        System.out.println("Formatted DateTime: " + dateTime.format(formatter));
        System.out.println("Date Hijri (raw): " + hijriDate);
        System.out.println("Parsed Date: " + parsedDate.toString());
        System.out.println(mois);
        System.out.println(jour);
        System.out.print("دخل التاريخ (yyyy-mm-dd): ");
        //System.out.println("التاريخ: " + d1);
        //sc.close();
        System.out.println("a + b = " + (ab + bc)); // 13
        System.out.println("a - b = " + (ab - bc)); // 7
        System.out.println("a * b = " + (ab * bc)); // 30
        System.out.println("a / b = " + (ab / bc)); // 3 (division entière)
        System.out.println("a % b = " + (ab % bc)); // 1
        System.out.println("a++ = " + (ab++));     // 10, puis a=11
        System.out.println("a++ = " + (ab));
        System.out.println("a++ = " + (++ab));
        System.out.println("++b = " + (++bc));
        System.out.println("============================== ");
        int nombre1 = -5;
        String message = (nombre1 > 0) ? "Positif" : (nombre1 < 0) ? "Négatif" : "Nul";
        System.out.println(message);
        System.out.println("============================== ");
        System.out.println("=============boucle for================= ");
        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i);
        }
        System.out.println("=============boucle for Each================= ");
        int[] nombres = {1, 2, 3, 4, 5};
        for (int nombre : nombres) {
            System.out.println("Nombre: " + nombre);
        }
        System.out.println("============= boucle While================= ");
        // While
        int i = 0;
        while (i < 5) {
            System.out.println("i = " + i);
            i++;
        }
        System.out.println("=============boucle Do-while================= ");
        // Do-while
        int j = 0;
        do {
            System.out.println("j = " + j);
            j++;
        } while (j < 3);
        System.out.println("=============boucle avec Contunie et break================= ");
        // Continue
        for (int m = 0; m < 10; m++) {
            if (m % 2 == 0) {
                continue; // Ignore les nombres pairs
            }
            System.out.println("Impair: " + m);
        }

        // Break
        for (int n = 0; n < 10; n++) {
            if (n == 5) {
                break; // Sort de la boucle
            }
            System.out.println("n = " + n);
        }
        System.out.println("============================== ");
        outer:
        for (int e = 1; e <= 3; e++) {
            for (int f = 1; f <= 3; f++) {
                if (f == 2) {
                    continue outer;
                }
                System.out.println("e=" + e + ", f=" + f);
            }
        }
        System.out.println("============================== ");
        int[] nombres1 = {50, 10, 40, 30, 20};
        int[] copie = Arrays.copyOf(nombres1, 7); // Copie + agrandit
        System.out.println("Copie agrandie : " + Arrays.toString(copie));
        System.out.println("============================== ");
        Runnable r = () -> System.out.println("Hello Lambda");
        r.run();
        System.out.println("------------------------------ ");
        Consumer<String> afficher = s -> System.out.println(s);
        afficher.accept("Bonjour Hassan");
        System.out.println("------------------------------ ");
        BiFunction<Integer, Integer, Integer> somme = (a, b) -> a + b;
        System.out.println(somme.apply(3, 5));
        System.out.println("------------------------------ ");
        Predicate<Integer> pair = h -> h % 2 == 0;
        System.out.println(pair.test(4)); // true
        System.out.println("------------------------------ ");
        List<String> noms = Arrays.asList("Ali", "Sara", "Hassan");
        noms.forEach(n -> System.out.println(n));
        System.out.println("------------------------------ ");
        List<Integer> nums = Arrays.asList(5, 1, 3);
        nums.sort((a, b) -> a - b);
        System.out.println(nums);
        System.out.println("------------------------------ ");
        List<Integer> nums1 = Arrays.asList(1, 2, 3, 4);
        nums1.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));
        System.out.println("------------------------------ ");
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("C#");
        list.add("Java");
        list.removeIf(s1 -> s1.equals("Java"));
        System.out.println(list);
        System.out.println("------------------------------ ");
        List<Integer> l = new LinkedList<>();
        l.add(10);
        l.add(30);
        l.add(25);
        l.add(40);
        System.out.println(l);
        System.out.println(l.get(1));
        l.remove(2);
        System.out.println(l.size());
        System.out.println("------------------------------ ");
        List<Object> mixedList = new ArrayList<>();
        mixedList.add("Hello");
        mixedList.add(100);
        mixedList.add(45.67);
        for (Object obj : mixedList) {
            System.out.println(obj);
        }
        System.out.println("----------------Set-------------- ");
        Set<String> hs = new HashSet<>();
        hs.add("B");
        hs.add("A");
        hs.add("A");
        System.out.println(hs);
        System.out.println("---------------LinkedHashSet--------------- ");
        LinkedHashSet<String> hs1 = new LinkedHashSet<>();
        hs1.add("C");
        hs1.add("B");
        hs1.add("C");
        System.out.println(hs1);
        hs1.forEach(name -> System.out.println(name));
        System.out.println("--------------TreeSet---------------- ");
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(30);
        ts.add(10);
        ts.add(20);
        ts.add(10);  // مكرر → ما غاديش يتحط
        System.out.println(ts);
        System.out.println("------------------Queue------------ ");
        Queue<String> q = new LinkedList<>();
        q.add("C");
        q.add("A");
        q.add("B");
        q.add("B");
        System.out.println(q); 
        System.out.println(q.poll()); // C
        System.out.println(q); 
        System.out.println("----------------PriorityQueue-------------- ");
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(20);
        pq.add(10);
        pq.add(30);
        System.out.println(pq.poll()); // 10
        System.out.println(pq);
        System.out.println("----------------Deque-------------- ");
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.pop();
        //stack.peek();
        System.out.println(stack.peek()); // 20
        System.out.println("----------------Map-------------- ");
        Map<Integer, String> map = new HashMap<>();
        map.put(3, "C");
        map.put(1, "A");
        map.put(2, "B");
        map.put(4, "D");
        System.out.println(map);
        System.out.println(map.get(2)); // B   // الوصول
        map.remove(3);
        System.out.println(map);// حذف عنصر
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }// Iteration
        //map.forEach((k, v) -> System.out.println(k + " => " + v));
        System.out.println("----------------LinkedHashMap-------------- ");
        Map<Integer, String> map1 = new LinkedHashMap<>();

        map1.put(3, "C");
        map1.put(1, "A");
        map1.put(2, "B");
        map1.put(4, "D");
        System.out.println(map1);
        System.out.println(map1.get(2)); // B // الوصول
        map1.remove(3);// حذف عنصر
        System.out.println(map1);  
        map1.forEach((k, v) -> System.out.println(k + " => " + v));// Iteration
        System.out.println("----------------TreeMap-------------- ");
        Map<Integer, String> map2Map = new TreeMap<>();
        map2Map.put(3, "C");
        map2Map.put(1, "A");
        map2Map.put(2, "B");
        map2Map.put(4, "D");
        System.out.println(map2Map);
        // الوصول
        System.out.println(map2Map.get(2)); // B
        // حذف عنصر
        map2Map.remove(3);
        System.out.println(map2Map);
        // Iteration
        map2Map.forEach((k, v) -> System.out.println(k + " => " + v));
        System.out.println("----------------enum-------------- ");
        enum Day {
            MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
        }
        //Day today = Day.WEDNESDAY;
        for (Day d : Day.values()) {
            System.out.println(" => Day's : " +d);
            System.out.println(" => Ordre the Day's : " +d.ordinal());
            System.out.println(" => valueOf the Day's : " +d.valueOf("MONDAY"));
        }
        System.out.println("------------------------------ ");
        String s = "Java";
        s.concat(" Language");
        System.out.println(s);
        StringBuilder sb = new StringBuilder("Bonjour");
        // append
        sb.append(" Hassan");
        System.out.println("append: " + sb); 
        // Bonjour Hassan

        // insert
        sb.insert(8, "Mr ");
        System.out.println("insert: " + sb); 
        // Bonjour Mr Hassan

        // delete (من index 0 حتى 3 غير داخلة)
        sb.delete(0, 3);
        System.out.println("delete: " + sb); 
        // jour Mr Hassan

        // deleteCharAt
        sb.deleteCharAt(2);
        System.out.println("deleteCharAt: " + sb); 
        // jor Mr Hassan

        // replace
        sb.replace(0, 3, "Salut ");
        System.out.println("replace: " + sb); 
        // Salut Mr Hassan

        // reverse
        sb.reverse();
        System.out.println("reverse: " + sb); 
        // nassaH rM tulaS

        // toString
        String result = sb.toString();
        System.out.println("toString: " + result);



    }
}
