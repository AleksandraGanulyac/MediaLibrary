public class MediaLibrary {
    MediaItem[] mediaItems = new MediaItem[3];
    private int nextID = 0;

    //addMediaItem()
    //showAllMedia()
    //showTotalDuration()

    public void addMediaItem(MediaItem item){
        mediaItems[nextID] = item;
        nextID++;
    }

    public void showAllMedia(){
        int number = 1;
        for(MediaItem item : mediaItems){
            System.out.println(number + ". " + item.getClass());
            item.displayInfo();
            System.out.println();
            number++;
        }
    }

    public int showTotalDuration(){
        int minutes = 0;
        for(MediaItem item : mediaItems){
            minutes += item.getDuration();
        }
        return minutes;
    }
}
