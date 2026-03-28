
import java.util.*;
import java.io.*;

public class MyList {

    Node head;

    MyList() {
        this.head = null;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public void clear() {
        this.head = null;
    }

    void ftraverse(RandomAccessFile f) throws Exception {
        Node p = head;
        while (p != null) {
            f.writeBytes(p.info + " "); // write data in the node p to the file f
            p = p.next;
        }

        f.writeBytes("\r\n");

    }

    void loadData(int k) {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int n = a.length;

        for (int i = 0; i < n; i++) {
            int number = Integer.parseInt(a[i]);
            addLast(number);
        }
    }

    void addLastRec(int n, Node t) {
        if (t.next == null) {
            t.next = new Node(n);
        } else {
            addLastRec(n, t.next);
        }
    }

    void addLast(int n) {
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        if (isEmpty()) {
            head = new Node(n);
        } else {
            addLastRec(n, head);
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
    }

    void f1() throws Exception {
        clear();
        loadData(0);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        f.close();
    }

    int sumFor() {
        int s = 0;
        for (Node t = head; t != null; t = t.next) {
            s += t.info;
        }
        return s;
    }

    int sumWhile() {
        int s = 0;
        Node t = head;
        while (t != null) {
            s += t.info;
            t = t.next;
        }
        return s;
    }

    int sumRec(Node t) {
        if (t == null) {
            return 0;
        }
        return t.info + sumRec(t.next);
    }

    // f2: Tinh tong cac gia tri trong list
    void f2() throws Exception {
        clear();
        loadData(0);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");

        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        int sF = sumFor();
        f.writeBytes("Sum with For Loop:   " + sF + "\n");
        int sW = sumWhile();
        f.writeBytes("Sum with While Loop:   " + sW + "\n");
        int sR = sumRec(head);
        f.writeBytes("Sum with Recursion:   " + sR + "\n");

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    int countWhile() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    int countFor() {
        int count = 0;
        for (Node t = head; t != null; t = t.next) {
            count++;
        }
        return count;
    }

    int countRec(Node t) {
        int count = 1;
        if (t == null) {
            return 0;
        }
        return count + countRec(t.next);
    }

    // f3: dem so luong node co trong list
    void f3() throws Exception {
        clear();
        loadData(0);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");

        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        int sF = countFor();
        f.writeBytes("Count with For Loop:   " + sF + "\n");
        int sW = countWhile();
        f.writeBytes("Count with While Loop:   " + sW + "\n");
        int sR = countRec(head);
        f.writeBytes("Sum with Recursion:   " + sR + "\n");
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    int largeFor() {
        int large = head.info;
        for (Node t = head; t != null; t = t.next) {
            if (large < t.info) {
                large = t.info;
            }
        }
        return large;
    }

    int largeWhile() {
        int large = head.info;
        Node t = head;
        while (t != null) {
            if (large < t.info) {
                large = t.info;
            }
            t = t.next;
        }
        return large;
    }

    int largeRec(Node t) {
        // tim max trong khoang tu node toi cuoi
        if (t.next == null) {
            return t.info;
        }
        if (t.info > largeRec(t.next)) {
            return t.info;
        } else {
            return largeRec(t.next);
        }
    }

    // f4: tim gia tri lon nhat trong list
    void f4() throws Exception {
        clear();
        loadData(0);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");

        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        int sF = largeFor();
        f.writeBytes("Large with For Loop:   " + sF + "\n");
        int sW = largeWhile();
        f.writeBytes("Large with While Loop:   " + sW + "\n");
        int sR = largeRec(head);
        f.writeBytes("Large with Recursion:   " + sR + "\n");
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void printRec1(RandomAccessFile f, Node t) throws Exception {
        //code here:
        if (t != null) {
            f.writeBytes(t.info + " ");
            printRec1(f, t.next);
        }
    }

    void printRec2(RandomAccessFile f, Node t) throws Exception {
        // code here:
        if (t != null) {
            printRec2(f, t.next);
            f.writeBytes(t.info + " ");
        }
    }

    // f5: xuat cac gia tri trong list theo thu tu tu truoc ra sau,
    // va sau do tu sau ra truoc
    // (con goi la de quy duoi - tail recursion)
    void f5() throws Exception {
        clear();
        loadData(0);
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        f.writeBytes("Tu truoc ra sau:\r\n");
        printRec1(f, head);
        f.writeBytes("\r\n");
        f.writeBytes("Tu sau ra truoc:\r\n");
        printRec2(f, head);
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------

        f.close();
    }

}
