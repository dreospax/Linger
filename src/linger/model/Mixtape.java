package linger.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import linger.ds.DoublyLinkedList;
import linger.ds.Stack;

public class Mixtape implements Serializable {
    private final String id;
    private String title;
    private final DoublyLinkedList<Track> tracks = new DoublyLinkedList<>();
    private final Stack<Action> undoStack = new Stack<>();
    private final Stack<Action> redoStack = new Stack<>();
    private final LocalDateTime createdDate;
    private LocalDateTime modifiedDate;
    private boolean completed;
    private LocalDateTime lastCompleted;

    public Mixtape(String id,String title){this.id=id;this.title=title;createdDate=LocalDateTime.now();modifiedDate=createdDate;}
    public String getId(){return id;} public String getTitle(){return title;} public LocalDateTime getCreatedDate(){return createdDate;} public LocalDateTime getModifiedDate(){return modifiedDate;}
    public boolean isCompleted(){return completed;} public LocalDateTime getLastCompleted(){return lastCompleted;}
    public void setTitle(String title){this.title=title;modifiedDate=LocalDateTime.now();}
    public int getTrackCount(){return tracks.size();} public Track getTrack(int i){return tracks.get(i);} public DoublyLinkedList<Track> getTracks(){return tracks;}
    public boolean canUndo(){return !undoStack.isEmpty();} public boolean canRedo(){return !redoStack.isEmpty();}
    public void addTrack(Track t){tracks.add(t);undoStack.push(new Action(Action.Type.ADD_TRACK,t.getId(),-1,tracks.size()-1,t,null,null));redoStack.clear();touch();}
    public void removeTrack(int index){Track t=tracks.get(index);tracks.remove(index);undoStack.push(new Action(Action.Type.REMOVE_TRACK,t.getId(),index,-1,t,null,null));redoStack.clear();touch();}
    public void moveUp(int index){if(index<=0)return;Track t=tracks.get(index);tracks.moveUp(index);undoStack.push(new Action(Action.Type.MOVE_UP,t.getId(),index,index-1,t,null,null));redoStack.clear();touch();}
    public void moveDown(int index){if(index<0||index>=tracks.size()-1)return;Track t=tracks.get(index);tracks.moveDown(index);undoStack.push(new Action(Action.Type.MOVE_DOWN,t.getId(),index,index+1,t,null,null));redoStack.clear();touch();}
    public void undo(){if(undoStack.isEmpty())return;Action a=undoStack.pop();applyInverse(a);redoStack.push(a);touch();}
    public void redo(){if(redoStack.isEmpty())return;Action a=redoStack.pop();applyForward(a);undoStack.push(a);touch();}
    private void applyInverse(Action a){int idx=indexOf(a.getTrackId());switch(a.getType()){case ADD_TRACK: if(idx>=0)tracks.remove(idx); break; case REMOVE_TRACK: tracks.add(Math.max(0,Math.min(a.getOldIndex(),tracks.size())),a.getTrack()); break; case MOVE_UP: if(idx>=0)tracks.moveDown(idx); break; case MOVE_DOWN: if(idx>=0)tracks.moveUp(idx); break; case EDIT_TITLE: setTitle(a.getOldTitle()); break;}}
    private void applyForward(Action a){int idx=indexOf(a.getTrackId());switch(a.getType()){case ADD_TRACK: if(idx<0)tracks.add(a.getTrack()); break; case REMOVE_TRACK: if(idx>=0)tracks.remove(idx); break; case MOVE_UP: if(idx>0)tracks.moveUp(idx); break; case MOVE_DOWN: if(idx>=0&&idx<tracks.size()-1)tracks.moveDown(idx); break; case EDIT_TITLE: setTitle(a.getNewTitle()); break;}}
    private int indexOf(String id){for(int i=0;i<tracks.size();i++)if(tracks.get(i).getId().equals(id))return i;return -1;}
    private void touch(){modifiedDate=LocalDateTime.now();}
    public void markCompleted(){completed=true;lastCompleted=LocalDateTime.now();touch();}
}
