
import java.util.*;
import java.io.*;

class ItemList {

    Node head, tail;

    ItemList() {
        head = tail = null;
    }

    boolean isEmpty() {
        return (head == null);
    }

    void clear() {
        head = tail = null;
    }

    Node deleteFirstFragile() {
        Node result = null;
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        if (this.isEmpty()) {
            return result;
        }
        Node current = head.next;
        Node pre = head;
        if (head.info.getFragile() == 1) {
            result = head;
            head = head.next;
            return result;
        }
        while (current != null) {
            if (current.info.getFragile() == 1) {
                result = current;
                pre.next = current.next;

                // Nếu xóa node cuối thì cập nhật tail
                if (current == tail) {
                    tail = pre;
                }

                return result;
            }

            pre = current;
            current = current.next;
        }
        //----------------------------------------------------------------------
        return result;
    }

    void loadItemList(int k) //do not edit this function
    {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int[] b = Lib.readLineToIntArray("data.txt", k + 1);
        int[] c = Lib.readLineToIntArray("data.txt", k + 2);
        int[] d = Lib.readLineToIntArray("data.txt", k + 3);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            addLast(a[i], b[i], c[i], d[i]);
        }
    }

    void addLast(String name, int weight, int length, int fragile) {
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        Item x = new Item(name, weight, length, fragile);
        if(x.getFragile()<=0 || x.getLength()<=0 || (x.getFragile()!=0 && x.getFragile()!=1)){
            return;
        }
        Node current = head;
        if (head == null) {
            head = new Node(x);
        } else {
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(x);
        }
        //----------------------------------------------------------------------
    }

}

class Truck {

    Node head;

    Truck() {
        head = null;
    }

    boolean isEmpty() {
        return (head == null);
    }

    void clear() {
        head = null;
    }

    void loadTruck(int k) //do not edit this function
    {
        String[] a = Lib.readLineToStrArray("data.txt", k + 4);
        int[] b = Lib.readLineToIntArray("data.txt", k + 5);
        int[] c = Lib.readLineToIntArray("data.txt", k + 6);
        int[] d = Lib.readLineToIntArray("data.txt", k + 7);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            push(a[i], b[i], c[i], d[i]);
        }
    }

    void push(String name, int weight, int length, int fragile) {
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        Item x = new Item(name, weight, length, fragile);
        Node y = new Node(x);
        push(y);
        //----------------------------------------------------------------------
    }

    void push(Node q) {
        if (this.isEmpty()) {
            head = q;
        } else {
            q.next = head;
            head = q;
        }
    }

    Node pop() {
        if (isEmpty()) {
            return null;
        }
        Node tmp = head;
        head = head.next;
        return tmp;
    }
}

class House {

    ItemList list = new ItemList();
    Truck truck = new Truck();

    House() {
    }

    void fvisit(Node p, RandomAccessFile f) throws Exception {
        if (p != null) {
            f.writeBytes(p.info + " ");
        }
    }

    void ftraverse(RandomAccessFile f) throws Exception {
        Node p = list.head;
        f.writeBytes("ItemList Inventory: ");
        if (p == null) {
            f.writeBytes("Empty");
        }
        while (p != null) {
            fvisit(p, f);
            p = p.next;
        }
        f.writeBytes("\r\n");

        f.writeBytes("Truck Contents: ");
        p = truck.head;
        if (p == null) {
            f.writeBytes("Empty");
        }
        while (p != null) {
            fvisit(p, f);
            p = p.next;
        }
        f.writeBytes("\r\n");
    }

    void load(int k) throws Exception //do not edit this function
    {
        list.loadItemList(k);
        truck.loadTruck(k);
    }

    void f1() throws Exception {
        load(1);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        f.close();
    }

    void f2() throws Exception {
        load(1);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        truck.push(list.deleteFirstFragile());
        //----------------------------------------------------------------------
        ftraverse(f);
        f.close();

    }

    void f3() throws Exception {
        load(1);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        Node current = list.head;
        Node add = null;
        while (current.next != null) {
            add = list.deleteFirstFragile();
            if (add != null) {
                truck.push(add);
            }
            current = current.next;
        }
        //----------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void anotherWay() {
        Node pre = null;
        Node current = list.head;

        while (current != null) {
            if (current.info.getFragile() == 1) {
                // Xoá node fragile
                if (pre == null) {
                    // Node đầu là fragile
                    list.head = current.next;
                } else {
                    pre.next = current.next;
                }
                // Nếu node cuối bị xoá, cập nhật tail
                if (current == list.tail) {
                    list.tail = pre;
                }
                // Đẩy vào stack
                truck.push(current);

                // Tiếp tục với node kế tiếp (không cập nhật pre)
                current = (pre == null) ? list.head : pre.next;
            } else {
                pre = current;
                current = current.next;
            }
        }
    }

    void f4() throws Exception {
        load(1);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        int totalWeight = 0;
        //You should write here appropriate statements to complete this function.
        //----------------------------------------------------------------------
        Node current = list.head;
        Node add = null;
        while (current.next != null) {
            add = list.deleteFirstFragile();
            if (add != null) {
                truck.push(add);
            }
            current = current.next;
        }
        current =truck.head;
        while(current!=null){
            totalWeight+=current.info.getWeight();
            current = current.next;
        }
        //----------------------------------------------------------------------
        ftraverse(f);
        f.writeBytes("Total weight: " + totalWeight + " ");
        f.close();
    }

}
