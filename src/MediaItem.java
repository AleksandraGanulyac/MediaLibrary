public abstract class MediaItem {
    public String title;
    public String author;
    public int year;

    MediaItem(String title, String author, int year){
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void displayInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("Duration: " + getDuration());
    }
    public abstract int getDuration();
}
