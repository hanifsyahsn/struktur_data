
public class DataStructure {
    public static void main(String[] args) {
        SingleLinkedList list = createList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.display();
        list.insertAtBeginning(0);
        list.display();
        list.deleteByValue(20);
        list.display();
    }

    public static SingleLinkedList createList() {
        SingleLinkedList singleLinkedList = new SingleLinkedList();
        return singleLinkedList;
    }
}

class Node {
    public int data;
    public Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList {
    public Node head;

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void deleteByValue(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        Node prev = null;
        while (temp != null && temp.data != data) {
            prev = temp;
            temp = temp.next;
        }
        prev.next = temp.next;
    }

    public void display() {
        if (head == null) {
            System.out.println("[]");
        }
        System.out.print("[");
        Node temp = head;
        while (temp != null) {
            if  (temp.next != null) {
                System.out.print(temp.data + ", ");
            } else {
                System.out.print(temp.data);
            }
            temp = temp.next;
        }
        System.out.println("]");
    }

}

//  1. Bagaimana memori untuk list dialokasikan dan dikelola dalam metode createList?
//  Jadi saat list dibuat SingleLinkedList singleLinkedList = new SingleLinkedList(); dari methode createList(), object list akan di simpan di memory
//  Memory:
//  SingleLinkedList@A: head = -> null
//  caat kita tambah dia dengan value baru lewat list.insertAtEnd(10); dan kerena head = null dan kita membuat node baru di dalam fungsi dengan
//  Node newNode = new Node(data);
//  Maka kita menyimpan node baru di memory
//  Memory:
//  SingleLinkedList@A: head = -> null
//  Node@A: data = 10, next = -> null
//  dan saat kita point head kita ke node@A maka akan terjadi perubahan di memory
//  Memory:
//  SingleLinkedList@A: head = -> node@A
//  Node@A: data = 10, next = -> null
//  Lalu jika kita melakukan operasi list.insertAtBeginning(0); maka akan ada pembuatan node baru
//  karena di dalam fungsi ini kita memanggil Node newNode = new Node(data);
//  Perubahan di memory sekarang adalah
//  Memory:
//  SingleLinkedList@A: head = -> node@A
//  Node@A: data = 10, next = -> null
//  Node@B: data = 0, next = -> null
//  Karena kita point node@B next sebagai node kosong ke head kita dengan newNode.next = head;
//  Maka akan ada perubahan di dalam memory
//  Memory
//  SingleLinkedList@A: head = -> node@A
//  Node@A: data = 10, next = -> null
//  Node@B: data = 0, next = -> node@A
//  Setelahnya kita point head kita ke node@B dengan head = newNode; untuk mendapatkan hasil yang sesuai
//  Memory
//  SingleLinkedList@A: head = -> node@B
//  Node@A: data = 10, next = -> null
//  Node@B: data = 0, next = -> node@A
//  Tetapi lain hal dengan list.deleteByValue(10);, kita akan melepas value 20 dari list,
//  Maka kita bisa menggunakan methode untuk 'Point node yang valuenya 10 ke node setelah 10'
//  dengan operasi
//  Node temp = head;
//  Node prev = null;
//      while (temp != null && temp.data != data) {
//          prev = temp;
//          temp = temp.next;
//      }
//  prev.next = temp.next;
//  Maka perubahan di dalam memory akan terjadi
//  prev yang menunjuk ke node@B dengan value 0, melalui next maka kita mengakses next yang menunjuk ke node@A
//  untuk menunjuk ke next yang dimiliki oleh node@A yaitu pointer kosong next = null
//  maka sekarang di dalam memory akan ada perubahan
//  Memory
//  SingleLinkedList@: head = -> node@B
//  Node@A: data = 10, next = null
//  Node@B: data = 0, next = -> null
//  Lalu karena node@A tidak terpakai, maka dari itulah GC memberishkannya agar memory efisien
//  Memory
//  SingleLinkedList@A: head = -> node@B
//  Node@B: data = 0, next = -> null
//  2. Apa yang akan terjadi pada memori yang dialokasikan untuk list setelah metode createList selesai dieksekusi?
//  Saat main berjalan ada pembanggilan methode createList() yang akan melakukan instasiasi SingleLinkedList dengan
//  variable singleLinkedList
//  maka di background akan ada stack karena pemanggilan methode SingleLinkedList list = createList();
//  Stack
//  -main
//      -createList()
//  setelah pembacaan code SingleLinkedList singleLinkedList = new SingleLinkedList(); kita akan memiliki
//  Stack
//  -main
//      -createList()
//          - singleLingkedList -> SingleLinkedList@A (ponting to SingleLinkedList@A in memory)
//  dan juga kita akan memiliki SingleLinkedList di memory karena SingleLinkedList singleLinkedList = new SingleLinkedList();
//  Memory
//  SingleLinkedList@A: head = -> null
//  Setelah di return ke list maka, referensi SingleLinkedList@A dikembalikan ke pemanggil createList() yaitu list
//  Stack
//      -main
//          list -> SingleLinkedList@A
//  Memory
//  SingleLinkedList@A: head = -> null
//  Karena methode createList() selesai maka stack createList() akan dihapus oleh thread setelah melakukan return,
//  dan list akan tetap pointing ke SingleLinkedList@A karena stack main masih berjalan
//  Disaat program selesai, maka stack main akan dihapus
//  karena tidak ada lagi yang pointing ke SingleLinkedList@A, maka SingleLinkedList@A juga akan dihapus oleh GC

