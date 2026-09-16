package linger.model;

import java.io.Serializable;

public class PlaybackState implements Serializable {
    private final String mixtapeId; private final int trackIndex; private final long positionMillis; private final boolean paused;
    public PlaybackState(String mixtapeId,int trackIndex,long positionMillis,boolean paused){this.mixtapeId=mixtapeId;this.trackIndex=trackIndex;this.positionMillis=positionMillis;this.paused=paused;}
    public String getMixtapeId(){return mixtapeId;} public int getTrackIndex(){return trackIndex;} public long getPositionMillis(){return positionMillis;} public boolean isPaused(){return paused;}
}
