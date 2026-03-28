/* This program contains 2 parts: (1) and (2)
   YOUR TASK IS TO COMPLETE THE PART  (2)  ONLY
 */
//(1)==============================================================
import java.util.*;
import java.io.*;

public class MyList {

    Node head, tail;

    MyList() {
        head = tail = null;
    }

    boolean isEmpty() {
        return (head == null);
    }

    void clear() {
        head = tail = null;
    }

    void fvisit(Node p, RandomAccessFile f) throws Exception {
        if (p != null) {
            f.writeBytes(p.info + " ");
        }
    }

    void ftraverse(RandomAccessFile f) throws Exception {
        Node p = head;
        while (p != null) {
            fvisit(p, f); // You will use this statement to write information of the node p to the file
            p = p.next;
        }
        f.writeBytes("\r\n");
    }

    void loadData(int k) { //do not edit this function
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int[] b = Lib.readLineToIntArray("data.txt", k + 1);
        int[] c = Lib.readLineToIntArray("data.txt", k + 2);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            addLast(a[i], b[i], c[i]);
        }
    }

//===========================================================================
//(2)===YOU CAN EDIT OR EVEN ADD NEW FUNCTIONS IN THE FOLLOWING PART========
//===========================================================================
/* 
   Khong su dung tieng Viet co dau de viet ghi chu.
   Neu dung khi chay truc tiep se bao loi va nhan 0 diem
     */
    void addLast(String xProducer, int xWeight, int xPrice) { //f1
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        Node current = head;
        if (xWeight <= 3 || xPrice <= 3) {
            return;
        } else {
            Laptop x = new Laptop(xProducer, xWeight, xPrice);
            if (head == null) {
                head = new Node(x);
            } else {
                while (current.next != null) {
                    current = current.next;
                }
                current.next = new Node(x);
            }
        }
        //---------------------------------------------------------
    }

    //==================================================================
    //You do not need to edit this function. Your task is to complete the addLast function above only.
    void f1() throws Exception {
        clear();
        loadData(1);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        f.close();
    }

//==================================================================
    void f2() throws Exception {
        clear();
        loadData(5);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        Node v = new Node(new Laptop("V", 8, 9));
        Node w = new Node(new Laptop("W", 6, 7));
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        v.next = head;
        head = v;
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = w;
        tail = w;
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

//==================================================================
    int findmax() {
        if (head == null) {
            return 0;
        } else {
            Node current = head;
            int max = head.info.weight;
            while (current != null) {
                if (current.info.weight > max) {
                    max = current.info.weight;
                }
                current = current.next;
            }
            return max;
        }
    }

    void deleteFirstMax() {
        int max = findmax();
        if (max == 0) {
            return;
        } else {
            if (head.info.weight == max) {
                head = head.next;
                return;
            }
            Node current = head.next;
            Node pre = head;
            while (current != null) {
                if (current.info.weight == max) {
                    pre.next = current.next;
                    if (current == tail) {
                        tail = pre;
                    }
                    return;
                }
                pre = pre.next;
                current = current.next;
            }
        }
    }

    void f3() throws Exception {
        clear();
        loadData(9);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        deleteFirstMax();
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

//==================================================================
    int count() {
        Node current = head;
        if (head == null) {
            return 0;
        } else {
            int count = 0;
            while (current != null) {
                count++;
                current = current.next;
            }
            return count;
        }
    }

    void f4() throws Exception {
        clear();
        loadData(13);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        int result = 0;
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/

        // hint: you should create a function named "countNode()",  
        // then just call "result = this.countNode()" to complete this requirement 
        result = this.count();
        //------------------------------------------------------------------------------------
        f.writeBytes(result + "");
        f.close();
    }

//==================================================================
    void sort() {
        if (head == null) {
            return;
        } else {
            head = head.next.next;
            sortAll();
        }
    }

    int findlenght() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    void sortAll() {
        if (head == null) {
            return;
        }
        // Bước 1: Lưu tối đa 5 node đầu tiên
        int findLeght = findlenght();
        Node[] nodes = new Node[findLeght];
        Node current = head;
        int count = 0;
        while (current != null && count < findLeght) {
            nodes[count++] = current;
            current = current.next;
        }

        // Bước 2: Sắp xếp mảng theo info.color
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (nodes[i].info.weight > nodes[j].info.weight) {
                    // Hoán đổi info giữa nodes[i] và nodes[j]
                    Laptop temp = nodes[i].info;
                    nodes[i].info = nodes[j].info;
                    nodes[j].info = temp;
                }
            }
        }
    }

    void f5() throws Exception {
        clear();
        loadData(17);
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        sort();
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

}
