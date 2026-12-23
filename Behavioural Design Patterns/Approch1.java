import java.util.*;
class Video{
    private String title;

    public Video(String s){
        this.title = s;
    }
    public String getVideo(){
        return this.title;
    }
}

class YoutubePlaylist{
    private List<Video> videos = new ArrayList<>();

    public YoutubePlaylist(){
    }

    public void addVideo(Video v){
        videos.add(v);
    }
    public List<Video> getVideos(){
        return videos;
    }
    
}
interface PlaylistIterator{
    boolean hasNext();
    Video next();
}

class YouTubePlaylistIterator implements PlaylistIterator{
    private List<Video> videos;
    private int pos;

    public YouTubePlaylistIterator(List<Video> videos){
        this.videos = videos;
        pos = 0;
    }

    @Override
    public boolean hasNext(){
        return pos < videos.size();
    }
    public Video next(){
        if(hasNext())
            return videos.get(pos++);
        return null;
    }
}
class Approch1{
    public static void main(String[] args) {
        YoutubePlaylist yt = new YoutubePlaylist();
        yt.addVideo(new Video("Video 1"));
        yt.addVideo(new Video("Video 2"));


        PlaylistIterator pt = new YouTubePlaylistIterator(yt.getVideos());

        while (pt.hasNext()) {
            System.out.println(pt.next().getVideo());
        }
    }
}