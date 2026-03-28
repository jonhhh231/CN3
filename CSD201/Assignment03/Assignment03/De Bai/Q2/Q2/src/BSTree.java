/* This program contains 2 parts: (1) and (2)
   YOUR TASK IS TO COMPLETE THE PART  (2)  ONLY
 */
//(1)==============================================================
import java.io.*;
import java.util.*;

class BSTree {

    Node root;

    BSTree() {
        root = null;
    }

    boolean isEmpty() {
        return (root == null);
    }

    void clear() {
        root = null;
    }

    void fvisit(Node p, RandomAccessFile f) throws Exception {
        //System.out.println(p);
        if (p != null) {
            f.writeBytes(p.info + " ");
        }
    }

    void preOrder(Node p, RandomAccessFile f) throws Exception {
        if (p == null) {
            return;
        }
        fvisit(p, f);
        preOrder(p.left, f);
        preOrder(p.right, f);
    }

    void inOrder(Node p, RandomAccessFile f) throws Exception {
        if (p == null) {
            return;
        }
        inOrder(p.left, f);
        fvisit(p, f);
        inOrder(p.right, f);
    }

    void postOrder(Node p, RandomAccessFile f) throws Exception {
        if (p == null) {
            return;
        }
        postOrder(p.left, f);
        postOrder(p.right, f);
        fvisit(p, f);
    }

    void breadth(Node p, RandomAccessFile f) throws Exception {
        if (p == null) {
            return;
        }
        Queue q = new Queue();
        q.enqueue(p);
        Node r;
        while (!q.isEmpty()) {
            r = q.dequeue();
            fvisit(r, f);
            if (r.left != null) {
                q.enqueue(r.left);
            }
            if (r.right != null) {
                q.enqueue(r.right);
            }
        }
    }

    void loadData(int k) //do not edit this function
    {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int[] b = Lib.readLineToIntArray("data.txt", k + 1);
        int[] c = Lib.readLineToIntArray("data.txt", k + 2);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            insert(a[i], b[i], c[i]);
        }
    }

//===========================================================================
//(2)===YOU CAN EDIT OR EVEN ADD NEW FUNCTIONS IN THE FOLLOWING PART========
//===========================================================================
    void insert(String xName, int xAge, int xId) {
        //You should insert here statements to complete this function
        if (xAge > 0 && searchID(root, xId) == null) {
            User x = new User(xName, xAge, xId);
            Node node = new Node(x);
            root = insertRec(root, node);
        }

    }

    Node insertRec(Node t, Node newNode) {
        if (t == null) {
            return newNode;
        }
        if (newNode.info.getId() < t.info.getId()) {
            t.left = insertRec(t.left, newNode);
        } else {
            t.right = insertRec(t.right, newNode);
        }

        return t;
    }

    Node searchID(Node root, int id) {
        if (root == null) {
            return null;
        }

        if (root.info.getId() == id) {
            return root;
        } else if (id < root.info.getId()) {
            return searchID(root.left, id);
        } else {
            return searchID(root.right, id);
        }
    }

    void f1() throws Exception {/* You do not need to edit this function. Your task is to complete insert  function
        above only.
         */
        clear();
        loadData(1);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        breadth(root, f);
        f.writeBytes("\r\n");
        inOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    void postOrderAgeLessThan25(Node p, RandomAccessFile f) throws Exception {
        if (p == null) {
            return;
        }

        postOrderAgeLessThan25(p.left, f);
        postOrderAgeLessThan25(p.right, f);
        if (p.info.getAge() < 25) {
            fvisit(p, f);
        }
    }

//=============================================================
    void f2() throws Exception {
        clear();
        loadData(5);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        preOrder(root, f);
        f.writeBytes("\r\n");
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/

        postOrderAgeLessThan25(root, f);

        //------------------------------------------------------------------------------------
        f.writeBytes("\r\n");
        f.close();
    }

    void updateAgeForNodesWithOneChild(Node p) {
        if (p == null) {
            return;
        }
        boolean hasLeft = (p.left != null);
        boolean hasRight = (p.right != null);
        if ((hasLeft && !hasRight) || (!hasLeft && hasRight)) {
            p.info.setAge(p.info.getAge() + 3);
        }
        updateAgeForNodesWithOneChild(p.left);
        updateAgeForNodesWithOneChild(p.right);
    }
// f.writeBytes(" k = " + k + "\r\n");
//=============================================================

    void f3() throws Exception {
        clear();
        loadData(9);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        breadth(root, f);
        f.writeBytes("\r\n");
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        updateAgeForNodesWithOneChild(root);

        //------------------------------------------------------------------------------------
        breadth(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    int computeHeight(Node root) {
        if (root == null) {
            return 0;
        }
        if (computeHeight(root.left) > computeHeight(root.right)) {
            return computeHeight(root.left) + 1;
        } else {
            return computeHeight(root.right) + 1;
        }
    }
//=============================================================

    void f4() throws Exception {
        clear();
        loadData(13);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        preOrder(root, f);
        f.writeBytes("\r\n");
        int h = 0;//Height of the last node
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        h = computeHeight(root);
        //------------------------------------------------------------------------------------
        f.writeBytes(h + "");
        f.writeBytes("\r\n");
        f.close();
    }

    void setLeft(Node root) {
        if (root == null) {
            return;
        }
        root.info.setAge(0);
        setLeft(root.left);
        setLeft(root.right);
    }
//=============================================================    

    void f5() throws Exception {
        clear();
        loadData(17);
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        inOrder(root, f);
        f.writeBytes("\r\n");

        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        setLeft(root.left);
        //------------------------------------------------------------------------------------
        inOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    Node findRightMost(Node root) {
        if (root == null) {
            return null;
        }
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }
//=============================================================

    void f6() throws Exception {
        clear();
        loadData(21);
        String fname = "f6.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        inOrder(root, f);
        f.writeBytes("\r\n");
        Node right_most = null;//right_most node
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        right_most = findRightMost(root);
        //------------------------------------------------------------------------------------
        fvisit(right_most, f);
        f.writeBytes("\r\n");
        f.close();
    }

    //=============================================================
    void f7() throws Exception {
        clear();
        loadData(25);
        String fname = "f7.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        inOrder(root, f);
        f.writeBytes("\r\n");

        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        //------------------------------------------------------------------------------------
        inOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    int countImbalanced(Node p) {
        if (p == null) {
            return 0;
        }
        int leftH = computeHeight(p.left);
        int rightH = computeHeight(p.right);
        int count = 0;
        if (Math.abs(leftH - rightH) > 1) {
            count = 1;
        }
        return count + countImbalanced(p.left) + countImbalanced(p.right);
    }

    //=============================================================
    void f8() throws Exception {
        clear();
        loadData(29);
        String fname = "f8.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        inOrder(root, f);
        f.writeBytes("\r\n");
        int k = 0;
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
        Your task is to insert statements here, just after this comment,
        to complete the question in the exam paper.*/
        k=countImbalanced(root);
        //------------------------------------------------------------------------------------
        f.writeBytes(k + "\r\n");
        f.close();
    }
}
