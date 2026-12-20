public class Audiobook extends  MediaItem{
    private String teller;
    private int minute;

    Audiobook(String title, String author, int year, String teller, int minute){
        super(title, author, year);
        this.teller = teller;
        this.minute = minute;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Teller: " + teller);
    }

    @Override
    public int getDuration(){
        return minute;
    }
}
