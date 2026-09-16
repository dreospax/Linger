package linger.algorithms;

import linger.ds.ResizableArray;
import linger.model.Track;

public final class SearchAlgorithms {
    private SearchAlgorithms() {}
    public static ResizableArray<Track> linearSearch(ResizableArray<Track> tracks, String keyword) {
        ResizableArray<Track> result=new ResizableArray<>(); String q=keyword==null?"":keyword.trim().toLowerCase();
        if(q.isEmpty()){for(Track t:tracks)result.add(t);return result;}
        for(Track t:tracks){if(t.getTitle().toLowerCase().contains(q)||t.getArtist().toLowerCase().contains(q)||t.getCategory().toLowerCase().contains(q)||t.getMoodTag().toLowerCase().contains(q))result.add(t);}return result;
    }
    public static int binarySearchByTitle(Track[] data,String target){int lo=0,hi=data.length-1;while(lo<=hi){int mid=(lo+hi)>>>1;int c=data[mid].getTitle().compareToIgnoreCase(target);if(c==0)return mid;if(c<0)lo=mid+1;else hi=mid-1;}return -1;}
}
