public class App {
    public static void main(String[] args) {
        Author jackPoll = new Author("Jack", "Poll");
        Author debySinn = new Author("Deby", "Sinn");
        Book fire = new Book("Fire", jackPoll, 1987);
        Book flood = new Book("Flood", debySinn, 2009);
        System.out.println("Library reference");
        System.out.println(fire);
        System.out.println(flood);

        fire.setYearPublic(2001);
        System.out.println("Library reference with change year");
        System.out.println(fire);
        System.out.println(flood);
    }
}
