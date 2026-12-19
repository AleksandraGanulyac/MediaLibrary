public class Main {
    public static void main(String[] args){
        Book book = new Book("ssef", "sdsd", 1000, 1900);
        Movie movie = new Movie("sdf", "sdfs", 120, 1988);
        Audiobook audiobook = new Audiobook("ssd", "sdds", 1990, "sdfsf", 400);
        MediaLibrary mediaLibrary = new MediaLibrary();

        mediaLibrary.addMediaItem(book);
        mediaLibrary.addMediaItem(movie);
        mediaLibrary.addMediaItem(audiobook);

        mediaLibrary.showAllMedia();
        System.out.println(mediaLibrary.showTotalDuration());
    }
}
