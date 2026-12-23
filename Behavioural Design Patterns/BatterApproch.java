import java.util.*;

class Video{
    private String title;
    
    public Video(String s){
        this.title = s;
    }
    public String getTitle(){
        return this.title;
    }
}

interface Playlist{
    PlaylistIterator createItrator();
}
interface PlaylistIterator{
    boolean hasNext();
    Video next();
}
class YouTubePlaylistIterator implements PlaylistIterator{
    private List<Video> videos;
    private int position;

    public YouTubePlaylistIterator(List<Video> videos) {
        this.videos = videos;
        this.position = 0;
    }

    // Check if more videos are left
    @Override
    public boolean hasNext() {
        return position < videos.size();
    }

    // Return the next video in the playlist
    @Override
    public Video next() {
        return hasNext() ? videos.get(position++) : null;
    }

}
class YouTubePlaylist implements Playlist{
    private List<Video> videos = new ArrayList<>();

    public void addVideo(Video v){
        videos.add(v);
    }
    @Override
    public PlaylistIterator createItrator(){
        return new YouTubePlaylistIterator(videos);
    }
}
class BatterApproch{
    public static void main(String[] args) {
        YouTubePlaylist yt = new YouTubePlaylist();
        yt.addVideo(new Video("LLD Tutorial"));
        yt.addVideo(new Video("System Design Basics"));

        PlaylistIterator ptr = yt.createItrator();
        while (ptr.hasNext()) {
            System.out.println(ptr.next().getTitle());

        }
    }
}