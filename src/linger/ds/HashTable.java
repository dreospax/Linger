package linger.ds;

import java.io.Serializable;

public class HashTable<K,V> implements Serializable {
    private static class Entry<K,V> implements Serializable { K key; V value; Entry<K,V> next; Entry(K k,V v,Entry<K,V> n){key=k;value=v;next=n;} }
    private Entry<K,V>[] buckets;
    private int size;
    @SuppressWarnings("unchecked") public HashTable() { buckets=(Entry<K,V>[])new Entry[31]; }
    public void put(K key,V value){ int i=index(key); Entry<K,V> e=buckets[i]; while(e!=null){if(eq(e.key,key)){e.value=value;return;}e=e.next;} buckets[i]=new Entry<>(key,value,buckets[i]);size++; }
    public V get(K key){ Entry<K,V> e=buckets[index(key)]; while(e!=null){if(eq(e.key,key))return e.value;e=e.next;}return null; }
    public V remove(K key){ int i=index(key); Entry<K,V> prev=null,e=buckets[i];while(e!=null){if(eq(e.key,key)){if(prev==null)buckets[i]=e.next;else prev.next=e.next;size--;return e.value;}prev=e;e=e.next;}return null; }
    public boolean containsKey(K key){return get(key)!=null;}
    public int size(){return size;}
    private int index(K key){return (key==null?0:(key.hashCode()&0x7fffffff)%buckets.length);}
    private boolean eq(Object a,Object b){return a==b||(a!=null&&a.equals(b));}
}
