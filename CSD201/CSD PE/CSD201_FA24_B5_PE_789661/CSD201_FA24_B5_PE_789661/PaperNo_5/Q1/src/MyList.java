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
    void addLast(String xOwner, int xPrice, int xColor) {
        //You should write here appropriate statements to complete this function.
        Node current = head;
        Pen x = new Pen(xOwner, xPrice, xColor);
        if (head == null) {
            head = new Node(x);
            return;
        }
        while (current.next != null) {
            current = current.next;
        }
        current.next = new Node(x);
    }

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

    void addFirst(Pen x) {
        Node n = new Node(x);
        n.next = head;
        head = n;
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
        Pen x, y;
        x = new Pen("X", 1, 2);
        y = new Pen("Y", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        addFirst(x);
        addFirst(y);
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void remove() {
        Node current = head;
        if (head.info.color < 6) {
            head = head.next;
            if (head == null) {
                tail = null; // Sửa lỗi khi xóa node duy nhất
            }
            return;
        }
        current = head.next;
        Node pre = head;
        while (current.next != null) {
            if (current.info.color < 6) {
                pre.next = current.next;
                return;
            }
            current = current.next;
            pre = pre.next;
        }
        if (tail.info.color < 6) {
            pre.next = null;
            tail = pre;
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
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        remove();
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

//==================================================================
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
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        sortFirst5ByColor();
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void sort() {
        if (head == null || head.next == null) {
            return;
        }
        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                if (i.info.color > j.info.color) {
                    // Hoán đổi dữ liệu giữa node i và j
                    Pen temp = i.info;
                    i.info = j.info;
                    j.info = temp;
                }
            }
        }
    }
    
    void sortFirst5ByColor() {
    if (head == null) return;

    // Bước 1: Lưu tối đa 5 node đầu tiên
    Node[] nodes = new Node[5];
    Node current = head;
    int count = 0;

    while (current != null && count < 5) {
        nodes[count++] = current;
        current = current.next;
    }

    // Bước 2: Sắp xếp mảng theo info.color
    for (int i = 0; i < count - 1; i++) {
        for (int j = i + 1; j < count; j++) {
            if (nodes[i].info.color > nodes[j].info.color) {
                // Hoán đổi info giữa nodes[i] và nodes[j]
                Pen temp = nodes[i].info;
                nodes[i].info = nodes[j].info;
                nodes[j].info = temp;
            }
        }
    }
}
}
