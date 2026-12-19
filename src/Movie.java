public class Movie extends MediaItem{
    private int minute;


    Movie(String title, String author, int minute, int year){
        super(title, author, year);
        this.minute = minute;
    }

    @Override
    public int getDuration(){
        return minute;
    }
}
