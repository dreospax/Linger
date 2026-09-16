package linger.playback;

import javax.sound.sampled.*;
import java.io.File;
import linger.model.*;
import linger.ds.DoublyLinkedList;

public class PlaybackController {
    public interface Listener { void changed(); void finished(); void error(String message); }
    private Mixtape mixtape; private DoublyLinkedList.Node<Track> currentNode; private int currentIndex=-1; private Clip clip; private boolean paused; private Listener listener;
    public void setListener(Listener l){listener=l;}
    public void loadMixtape(Mixtape m){stop();mixtape=m;if(m!=null&&m.getTrackCount()>0){currentNode=m.getTracks().getHead();currentIndex=0;}notifyChanged();}
    public void play(){if(currentNode==null){error("This mixtape has no tracks.");return;}try{openClip(currentNode.data);clip.start();paused=false;notifyChanged();}catch(Exception e){error("This audio file cannot be played by Java Sound. WAV, AIFF, and AU are supported in this JDK-only version.");}}
    private void openClip(Track t)throws Exception{if(clip!=null){clip.stop();clip.close();}AudioInputStream ais=AudioSystem.getAudioInputStream(new File(t.getFilePath()));clip=AudioSystem.getClip();clip.open(ais);clip.addLineListener(ev->{if(ev.getType()==LineEvent.Type.STOP&&clip!=null&&!paused&&clip.getMicrosecondPosition()>=clip.getMicrosecondLength()-10000){advance();}});}
    public void pause(){if(clip!=null&&clip.isRunning()){clip.stop();paused=true;notifyChanged();}}
    public void resume(){if(clip!=null&&paused){clip.start();paused=false;notifyChanged();}else play();}
    public void stop(){if(clip!=null){clip.stop();clip.close();clip=null;}paused=false;}
    private void advance(){if(currentNode!=null&&currentNode.next!=null){currentNode=currentNode.next;currentIndex++;play();}else{stop();if(listener!=null)listener.finished();}}
    public Track getCurrentTrack(){return currentNode==null?null:currentNode.data;} public int getCurrentIndex(){return currentIndex;} public int getTotalTracks(){return mixtape==null?0:mixtape.getTrackCount();}
    public long getPositionMillis(){return clip==null?0:clip.getMicrosecondPosition()/1000;} public long getLengthMillis(){return clip==null?0:clip.getMicrosecondLength()/1000;}
    public boolean isPaused(){return paused;} public boolean isPlaying(){return clip!=null&&clip.isRunning();}
    public PlaybackState getState(){return mixtape==null?null:new PlaybackState(mixtape.getId(),Math.max(0,currentIndex),getPositionMillis(),paused);}
    private void notifyChanged(){if(listener!=null)listener.changed();} private void error(String s){if(listener!=null)listener.error(s);}
}
