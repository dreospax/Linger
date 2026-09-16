package linger.algorithms;

import java.util.Comparator;
import linger.model.Track;

public final class SortAlgorithms {
    private SortAlgorithms() {}
    public static void mergeSort(Track[] data, Comparator<Track> comparator){if(data.length<2)return;Track[] temp=new Track[data.length];mergeSort(data,temp,0,data.length-1,comparator);}
    private static void mergeSort(Track[] a,Track[] temp,int left,int right,Comparator<Track> c){if(left>=right)return;int mid=(left+right)>>>1;mergeSort(a,temp,left,mid,c);mergeSort(a,temp,mid+1,right,c);int i=left,j=mid+1,k=left;while(i<=mid&&j<=right)temp[k++]=c.compare(a[i],a[j])<=0?a[i++]:a[j++];while(i<=mid)temp[k++]=a[i++];while(j<=right)temp[k++]=a[j++];for(i=left;i<=right;i++)a[i]=temp[i];}
}
