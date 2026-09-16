package linger.persistence;

import java.io.*;
import java.nio.file.*;
import linger.ds.ResizableArray;
import linger.model.*;

public class PersistenceManager {
    private final Path dir = Paths.get(System.getProperty("user.home"), ".linger");
    private final Path tracksFile=dir.resolve("tracks.dat"), mixtapesFile=dir.resolve("mixtapes.dat"), reflectionsFile=dir.resolve("reflections.dat"), playbackFile=dir.resolve("playback.dat");
    public PersistenceManager(){try{Files.createDirectories(dir);}catch(IOException e){throw new RuntimeException(e);}}
    public ResizableArray<Track> loadTracks(){return read(tracksFile,new ResizableArray<>());}
    public ResizableArray<Mixtape> loadMixtapes(){return read(mixtapesFile,new ResizableArray<>());}
    public ResizableArray<Reflection> loadReflections(){return read(reflectionsFile,new ResizableArray<>());}
    public PlaybackState loadPlaybackState(){return read(playbackFile,null);}
    public void saveTracks(ResizableArray<Track> v){write(tracksFile,v);} public void saveMixtapes(ResizableArray<Mixtape> v){write(mixtapesFile,v);}
    public void saveReflections(ResizableArray<Reflection> v){write(reflectionsFile,v);} public void savePlaybackState(PlaybackState v){write(playbackFile,v);}
    private <T> T read(Path p,T fallback){if(!Files.exists(p))return fallback;try(ObjectInputStream in=new ObjectInputStream(Files.newInputStream(p))){return (T)in.readObject();}catch(Exception e){return fallback;}}
    private void write(Path p,Object o){try{Path tmp=p.resolveSibling(p.getFileName()+".tmp");try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(tmp))){out.writeObject(o);}Files.move(tmp,p,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(Exception e){try{Path tmp=p.resolveSibling(p.getFileName()+".tmp");try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(tmp))){out.writeObject(o);}Files.move(tmp,p,StandardCopyOption.REPLACE_EXISTING);}catch(Exception ignored){throw new RuntimeException("Unable to save Linger data",e);}}}
}
