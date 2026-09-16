package linger.model;

import java.io.Serializable;

public class Action implements Serializable {
    public enum Type { ADD_TRACK, REMOVE_TRACK, MOVE_UP, MOVE_DOWN, EDIT_TITLE }
    private final Type type; private final String trackId; private final int oldIndex, newIndex; private final Track track; private final String oldTitle, newTitle;
    public Action(Type type,String trackId,int oldIndex,int newIndex,Track track,String oldTitle,String newTitle){this.type=type;this.trackId=trackId;this.oldIndex=oldIndex;this.newIndex=newIndex;this.track=track;this.oldTitle=oldTitle;this.newTitle=newTitle;}
    public Type getType(){return type;} public String getTrackId(){return trackId;} public int getOldIndex(){return oldIndex;} public int getNewIndex(){return newIndex;} public Track getTrack(){return track;} public String getOldTitle(){return oldTitle;} public String getNewTitle(){return newTitle;}
}
