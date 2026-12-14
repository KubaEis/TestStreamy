void main() {
    System.out.println("Ukol 1:");

    List<Integer> orders = List.of(120, 499, 50, 1200, 999, 300, 75, 499, 1500);

    System.out.println("a)");
    List<Integer> delitelneTrema = orders.stream().filter((n) -> n % 3 == 0).sorted().toList();
    System.out.println(delitelneTrema);
    System.out.println("b)");
    List<Integer> celkovaCastka = Collections.singletonList(orders.stream().filter((n) -> n > 200).mapToInt(Integer::intValue).sum());
    System.out.println(celkovaCastka);
    System.out.println("----------\n");

    System.out.println("Ukol 2:");

    List<String> emails = List.of("ana.novak@skola.cz", "tomas@firma.com", "eva@skola.cz", "info@skola.cz", "x@y.cz", "jan.kral@firma.com");

    System.out.println("a)");
    List<String> domenaSkola = emails.stream().filter((n) -> n.split("@")[1].equals("skola.cz")).toList();
    System.out.println(domenaSkola);
    System.out.println("b)");
    List<String> uzivatelskaJmena = emails.stream().filter((n) -> n.split("@")[1].equals("skola.cz")).map(n -> n.split("@")[0]).toList();
    System.out.println(uzivatelskaJmena);
    System.out.println("----------\n");

    System.out.println("Ukol 3:");

    List<Integer> nums = List.of(18, 4, 27, 9, 12, 33, 5);

    System.out.println("a)");
    Optional<Integer> optimalNum = nums.stream().filter((n) -> n % 6 == 0).findFirst();
    System.out.println(optimalNum);

    System.out.println("b)");
    String optimalNumCheck = nums.stream().filter((n) -> n % 6 == 0).findFirst().map(n -> "OK: <"+n+">").orElse( "OK: <0>");
    System.out.println(optimalNumCheck);
    System.out.println("----------\n");

    System.out.println("Ukol 4:");

    List<Movie> movies = List.of(
            new Movie("Matrix", 8.7),
            new Movie("Avatar", 7.8),
            new Movie("Shreck", 7.9),
            new Movie("Interstelar", 8.6),
            new Movie("Cats", 2.7)
    );

    System.out.println("a)");
    List<Movie> moviesHodnoceni= movies.stream().filter(n -> n.getRating() >= 8.0).toList();
    System.out.println(moviesHodnoceni);

    System.out.println("b)");
    OptionalDouble moviesHodnoceniPrumer = movies.stream().mapToDouble(Movie::getRating).average();
    System.out.println(moviesHodnoceniPrumer);

    System.out.println("----------\n");

    System.out.println("Ukol 5:");

    List<String> tags = List.of("java", "stream", "api", "kolekce", "lambda", "map");

    System.out.println("a)");
    String spojene = tags.stream().filter(s -> s.length() >= 4).map(String::toUpperCase).collect(Collectors.joining(" | "));
    System.out.println(spojene);

    System.out.println("----------");




}
