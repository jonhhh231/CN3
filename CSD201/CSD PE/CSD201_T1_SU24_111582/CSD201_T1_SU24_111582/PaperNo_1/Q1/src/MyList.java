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
    Node search(String id) {
        Node current = head;
        if (head == null) {
            return null;
        } else {
            while (current != null) {
                if (current.info.id.trim().equals(id.trim())) {
                    return current;
                }
                current = current.next;
            }
        }
        return null;
    }

    void addLast(String xId, int xWeight, int xPrice) {
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        if (xWeight <= 0 || xPrice <= 0 || search(xId) != null) {
            return;
        } else {
            Phone x = new Phone(xId, xWeight, xPrice);
            Node current = head;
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
        Node v = new Node(new Phone("New", 8, 9));
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        Node current = head.next;
        v.next = current.next;
        current.next = v;
        //---------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    int findMax() {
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

    void delete() {
        if (head == null) {
            return;
        } else {
            int max = findMax();
            Node current = head.next;
            Node pre = head;
            if (head.info.weight == max) {
                head = head.next;
                return;
            } else {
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
    }

//==================================================================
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
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        delete();
        //---------------------------------------------------------
        ftraverse(f);
        f.close();
    }

//==================================================================
    int count() {
        Node current = head;
        int count = 0;
        if (head == null) {
            return 0;
        } else {
            while (current != null) {
                if (current.info.price > 5) {
                    count++;
                }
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
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        int k = count();
        f.writeBytes(k + "");
        // hint: you should write a new function named countSomeThing() for this question,
        // then assign int k = this.countSomeThing()
        // finally, you just call f.writeBytes(k + "") to complete this question.
        //---------------------------------------------------------
        f.close();
    }

//==================================================================
    void sort() {
        if (head == null) {
            return;
        } else {
            head = head.next;
            sortAll();
        }
    }
    
    int findlenght(){
        int count=0;
        Node current = head;
        while(current!=null){
            count++;
            current =current.next;
        }
        return count;
    }

    void sortAll() {
        if (head == null) {
            return;
        }
        // Bước 1: Lưu tối đa 5 node đầu tiên
        Node[] nodes = new Node[findlenght()];
        Node current = head;
        int count = 0;
        while (current != null && count < findlenght()) {
            nodes[count++] = current;
            current = current.next;
        }

        // Bước 2: Sắp xếp mảng theo info.color
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (nodes[i].info.weight < nodes[j].info.weight) {
                    // Hoán đổi info giữa nodes[i] và nodes[j]
                    Phone temp = nodes[i].info;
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
        //You should write here appropriate statements to complete this function.
        //--------------------------------------------------------
        sort();
        //---------------------------------------------------------
        ftraverse(f);
        f.close();
    }

}
