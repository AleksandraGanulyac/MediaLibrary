public class Book extends MediaItem{
    private int numberOfPage;

    Book(String title, String author, int numberOfPage, int year){
        super(title, author, year);
        this.numberOfPage = numberOfPage;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Количество страниц: " + numberOfPage);
        System.out.println();
    }

    @Override
    public int getDuration(){
        if(numberOfPage <=0 ){
            System.out.println("Книги не существует");
            return 0;
        }
        return numberOfPage * 3;
    }
}
