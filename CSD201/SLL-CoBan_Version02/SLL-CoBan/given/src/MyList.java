
import java.util.*;
import java.io.*;
import java.lang.reflect.Array;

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

    void addLast(int n) {
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Node current = head;
        if (head == null) {
            head = new Node(n);
        } else {
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(n);
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
    }

    // f1: ham nay se goi ham addLast nhieu lan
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

    // f2: ham addFirst ==> du lieu nhap tu ban phim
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
        Scanner input = new Scanner(System.in);
        System.out.println("nhap du lieu cho Node");
        int n = input.nextInt();
        Node x = new Node(n);
        if (head == null) {
            head = x;
        } else {
            x.next = head;
            head = x;
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // f3: ham addPos ==> them node vao vi tri thu pos
    // luu y: vi tri dau tien la vi tri thu 0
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
        System.out.println("Nhap vi tri muon them vao");
        Scanner input = new Scanner(System.in);
        int index = input.nextInt();
        System.out.println("Nhap du lieu cho Node");
        int value = input.nextInt();
        Node current = head;
        int count = 0;
        while (current.next != null) {
            current = current.next;
            count++;
        }
        if (count < index) {
            System.out.println("Vi tri muon themn vuot qua pham vi cua List");
        } else {
            Node y = new Node(value);
            current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            y.next = current.next;
            current.next = y;
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // f4: removeFirst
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
        if (head == null) {
            return;
        } else {
            head = head.next;
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // f5: removeLast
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
        Node current = head;
        if (head == null) {
            return;
        } else {
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // tim kiem tat ca cac gia tri > 5, sau do xuat ket qua ra file 
    void f6() throws Exception {
        clear();
        loadData(0);
        String fname = "f6.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Node current = head;
        if (head == null) {
            return;
        } else {
            while (current.next != null) {
                if (current.info > 5) {
                    f.writeBytes(current.info + " ");
                }
                current = current.next;
            }
        }
        f.writeBytes("\r\n");
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // dem so luong phan tu trong list bang 1 vong lap while
    void f7() throws Exception {
        clear();
        loadData(0);
        String fname = "f7.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        int count = 0;
        Node current = head;
        if (head == null) {
            System.out.println(0);
        } else {
            while (current.next != null) {
                current = current.next;
                count++;
            }
            System.out.println(count);
        }
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // dem so luong gia tri khac nhau trong list
    void f8() throws Exception {
        clear();
        loadData(0);
        String fname = "f8.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Node current = head;
        Node temp = head;
        int count = 0;
        int c = 0;
        if (head == null) {
            return;
        } else {
            while (temp != null) {
                count = 0;
                current = head;
                while (current.next != null) {
                    if (current.info != temp.info) {
                        count++;
                        temp = temp.next;
                    }
                    current = current.next;
                }
                if (count == 0) {
                    c++;
                }
                temp = temp.next;
            }
        }
        System.out.println(c);
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // xoa phan tu lon nhat trong list
    // (gia su chi co duy nhat 1 phan tu lon nhat)
    void f9() throws Exception {
        clear();
        loadData(0);
        String fname = "f9.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Node current = head;
        int large;
        if (head == null) {
            return;
        } else {
            large = head.info;
            while (current.next != null) {
                if (current.info > large) {
                    large = current.info;
                }
                current = current.next;
            }
            if (head.info == large) {
                f4();
            } else {
                current = head;
                while (current.next != null) {
                    if (current.next.info == large) {
                        current.next = current.next.next;  // delete the node
                        return;
                    }
                    current = current.next;
                }
            }
            //------ End your code here-----------------------------------------------------------
            //------------------------------------------------------------------------------------
            ftraverse(f);
            f.close();
        }
    }
    // doi cho phan tu lon nhat va nho nhat trong list
    // (gia su chi co 1 phan tu lon nhat va 1 phan tu nho nhat)

    void f10() throws Exception {
        clear();
        loadData(0);
        String fname = "f10.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Node min = head;
        Node max = head;
        Node current = head;
        while (current.next != null) {
            if (min.info > current.info) {
                min = current;
            }
            if (max.info < current.info) {
                max = current;
            }
            current = current.next;
        }
        int xxx = max.info;
        max.info = min.info;
        min.info = xxx;
        
//        current = head;
//        Node temp = max;
//        while(current.next!=null){
//            if(current.next==min){
//                max.next=current.next.next;
//                current.next=max;
//            }
//            current=current.next;
//        }
//        current = head;
//        while(current.next!=null){
//            if(current.next==temp){
//                temp.next=current.next.next;
//                current.next=temp;
//            }
//            current=current.next;
//        }
        

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

}
