package linger.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public final class Track implements Serializable {
    private final String id, title, artist, category, moodTag, filePath;
    private final long durationSeconds;
    private final LocalDateTime dateAdded;

    public Track(String id, String title, String artist, long durationSeconds, String category, String moodTag, String filePath, LocalDateTime dateAdded) {
        this.id=id; this.title=title; this.artist=artist; this.durationSeconds=durationSeconds; this.category=category; this.moodTag=moodTag; this.filePath=filePath; this.dateAdded=dateAdded;
    }
    public String getId(){return id;} public String getTitle(){return title;} public String getArtist(){return artist;}
    public long getDurationSeconds(){return durationSeconds;} public String getCategory(){return category;} public String getMoodTag(){return moodTag;}
    public String getFilePath(){return filePath;} public LocalDateTime getDateAdded(){return dateAdded;}
    public Track withMetadata(String newTitle,String newArtist,String newCategory,String newMood){return new Track(id,newTitle,newArtist,durationSeconds,newCategory,newMood,filePath,dateAdded);}
}
