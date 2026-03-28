/* This program contains 2 parts: (1) and (2)
   YOUR TASK IS TO COMPLETE THE PART  (2)  ONLY
 */
//(1)==============================================================
import com.sun.org.apache.bcel.internal.generic.AALOAD;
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
/* 
   Khong su dung tieng Viet co dau de viet ghi chu.
   Neu dung khi chay truc tiep se bao loi va nhan 0 diem
     */
    void addLast(String xPlace, int xDepth, int xType) {
        //You should write here appropriate statements to complete this function.
        Box x = new Box(xPlace, xDepth, xType);
        if (x.place.charAt(0) == 'B') {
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

    void add4th(Node x) {
        Node current = head;
        for (int i = 0; i < 1; i++) {
            current = current.next;
        }
        x.next = current.next;
        current.next = x;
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
        Box x, y;
        x = new Box("X", 1, 2);
        y = new Box("Y", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        Node x4th = new Node(y);
        add4th(x4th);
        Node y1st = new Node(x);
        y1st.next = head;
        head = y1st;

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    int findmax() {
        int max = Integer.MIN_VALUE;
        Node current = head;
        while (current != null) {
            if (current.info.depth > max) {
                max = current.info.depth;
            }
            current = current.next;
        }
        return max;
    }

    void replace(int max) {
        Node current = head;
        while (current != null) {
            if (current.info.depth == max) {
                current.info.place = "XX";
                return;
            }
            current = current.next;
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
        replace(findmax());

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

    void sortFirst5ByColor() {
        if (head == null) {
            return;
        }

        // Bước 1: Lưu tối đa 5 node đầu tiên
        Node[] nodes = new Node[5];
        Node current = head;
        for(int i =0;i<2;i++){
            current= current.next;
        }
        int count = 0;

        while (current != null && count < 4) {
            nodes[count++] = current;
            current = current.next;
        }

        // Bước 2: Sắp xếp mảng theo info.color
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (nodes[i].info.depth > nodes[j].info.depth) {
                    // Hoán đổi info giữa nodes[i] và nodes[j]
                    Box temp = nodes[i].info;
                    nodes[i].info = nodes[j].info;
                    nodes[j].info = temp;
                }
            }
        }
        
    }

}
