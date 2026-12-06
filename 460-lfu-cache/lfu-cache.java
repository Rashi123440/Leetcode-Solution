class LFUCache {
    class Node{
        int key , freq, value;
        Node prev  , next;
        Node(int key , int value){
            this.freq=1;
            this.key=key;
            this.value=value;
        }
    }
    class DLL{
        Node head,tail;
        int size;
        DLL(){
            head = new Node(0,0);
            tail= new Node(0,0);
            head.next=tail;
            tail.prev=head;
        }
        void add(   Node node){
            node.next=head.next;
            node.prev =head;
            head.next.prev= node;
            head.next = node;
            size++;
        }
        void remove(Node node){
            node.prev.next=node.next;
            node.next.prev=node.prev;
            size--;
        }
        Node removeLast(){
            if(size==0) return null;
            Node node =tail.prev;
            remove (node);
            return node;
        }
    }
    HashMap<Integer, Node> map;
    HashMap<Integer,DLL> freqMap;
    int capacity;
    int minfreq;


    public LFUCache(int capacity) {
        this.capacity = capacity;
        minfreq=0;
        map = new HashMap<>();
        freqMap= new HashMap<>();  
    }

    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        Node node =map.get(key);
        updatefreq(node);
        return node.value;
        
    }
    public void put(int key, int value) {
        if(capacity ==0) return;
        if(map.containsKey(key)){
            Node node =map.get(key);
            node.value= value;
            updatefreq(node);
            return ;
        }
        if(map.size()==capacity){
            DLL list= freqMap.get(minfreq);
            Node removed = list.removeLast();
            map.remove(removed.key);
        }
        Node node = new Node(key,value);
        map.put(key,node);
        freqMap.putIfAbsent(1,new DLL());
        freqMap.get(1).add(node);
        minfreq=1;
    }
    private void updatefreq(Node node){
        int oldfreq = node.freq;
        DLL oldlist=freqMap.get(oldfreq);
        oldlist.remove(node);
        if(oldfreq== minfreq && oldlist.size==0){
            minfreq++;
        }
        node.freq++;
        freqMap.putIfAbsent(
            node.freq,new DLL()
        );
        freqMap.get(node.freq ).add(node);
        
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */