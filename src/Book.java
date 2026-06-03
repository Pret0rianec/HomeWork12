public class Book {
    private String title;
    private Author nameAuthor;
    private int yearPublic;

    public Book(String title, Author nameAuthor, int yearPublic) {
        this.title = title;
        this.nameAuthor = nameAuthor;
        this.yearPublic = yearPublic;
    }

    public String getTitle() {
        return this.title;
    }

    public Author getNameAuthor() {
        return this.nameAuthor;
    }

    public int getYearPublic() {
        return this.yearPublic;
    }

    public void setYearPublic(int yearPublic) {
        this.yearPublic = yearPublic;
    }

    public String toString() {
        return title + ", " + nameAuthor + ", " + yearPublic;
    }
}
