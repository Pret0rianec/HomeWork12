//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author jackPoll = new Author("Jack", "Poll");
        Author debySinn = new Author("Deby", "Sinn");
        Book fire = new Book("Fire", jackPoll, 1987);
        Book flood = new Book("Flood", debySinn, 2009);
    }
}
