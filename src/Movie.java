public class Movie {
    private String nazev;
    private double rating;

    public Movie(String nazev, double rating) {
        this.nazev = nazev;
        this.rating = rating;
    }

    public String getTitle() {
        return nazev;
    }

    public void setTitle(String title) {
        this.nazev = title;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
    @Override
    public String toString() {
        return "Movie [nazev=" + nazev + ", rating=" + rating + "]";
    }
}
