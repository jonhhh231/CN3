
import java.io.*;
import java.util.*;

public class BSTree {

    Node root;

    // Default constructor
    BSTree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    public void clear() {
        this.root = null;
    }

    public void visit(Node p) {
        System.out.print("p.info: ");
        if (p != null) {
            System.out.println(p.getInfo() + " ");
        }
    }

    public void fvisit(Node p, RandomAccessFile f) throws Exception {
        if (p != null) {
            f.writeBytes(p.getInfo() + " ");
        }
    }

    public void breadth(Node p, RandomAccessFile f) throws Exception {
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

    public void preOrder(Node p, RandomAccessFile f) throws Exception {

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

    /**
     * Do NOT modify this method Load 3 lines of data from file: line k (for
     * owner), and line k+1 (for price), and line k+2 (for color)
     *
     * @param k the k-th line where data is started to be loaded
     */
    void loadData(int k) {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int[] b = Lib.readLineToIntArray("data.txt", k + 1);
        int[] c = Lib.readLineToIntArray("data.txt", k + 2);

        int n = a.length;
        for (int i = 0; i < n; i++) {
            insert(a[i], b[i], c[i]); // insert the new Node(a[i], b[i], c[i]) into the BST
        }
    }

    /**
     * Luy y: 1. SV KHONG su dung tieng Viet co dau trong bai lam de tranh Error
     * khi run chuong trinh. 2. Neu khong tuan thu se nhan diem 0 (khong).
     *
     * Question 1: use Bird’s price as the key attribute when building a BST.
     * implement the 'insert' method that inserts a new Node into the BST if the
     * attribute 'Price' of Bird is higher than zero (>0). The output of this
     * method will be written into the file 'f1.txt'. Therefore you should open
     * this file to see/test your code output. Example: with the content given
     * in the file 'data.txt', the content of 'f1.txt' after insertion should be
     * (A,7,9) (C,4,3) (B,9,4) (E,2,5) (Y,6,-7) (D,8,6) (E,2,5) (C,4,3) (Y,6,-7)
     * (A,7,9) (D,8,6) (B,9,4)
     *
     *
     * @param xOwner the owner of the input Bird
     * @param xPrice the price of the input Bird
     * @param xColor the color of the input Bird
     */
    void insert(String xOwner, int xPrice, int xColor) {
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------
        if (xPrice <= 0) {
            return; // Chỉ chèn nếu giá trị dương hợp lệ
        }
        Bird newBird = new Bird(xOwner, xPrice, xColor);
        root = insertAVL(root, newBird);

        //------ End your code here--------------------------------------------------------------
    }

    Node insertAVL(Node t, Bird bird) {
        if (t == null) {
            return new Node(bird);
        }

        if (bird.getPrice() < t.getInfo().getPrice()) {
            t.left = insertAVL(t.left, bird);

            if (Height(t.left) - Height(t.right) == 2) {
                if (bird.getPrice() < t.left.getInfo().getPrice()) {
                    t = SingleRotateLeft(t); // LL case
                } else {
                    t = DoubleRotatewithLeft(t); // LR case
                }
            }
        } else if (bird.getPrice() > t.getInfo().getPrice()) {
            t.right = insertAVL(t.right, bird);

            if (Height(t.right) - Height(t.left) == 2) {
                if (bird.getPrice() > t.right.getInfo().getPrice()) {
                    t = SingleRotateRight(t); // RR case
                } else {
                    t = DoubleRotatewithRight(t); // RL case
                }
            }
        } else {
            // Trùng giá -> không chèn
            return t;
        }

        t.setHeight(Math.max(Height(t.left), Height(t.right)) + 1); // Cập nhật lại chiều cao
        return t;
    }

    public Node DoubleRotatewithRight(Node Z) {
        Z.right = SingleRotateLeft(Z.right);
        return SingleRotateRight(Z);
    }

    public Node SingleRotateRight(Node X) {
        Node W = X.left;
        X.left = W.right;
        W.right = X;
        X.setHeight(Math.max(Height(X.left), Height(X.right)) + 1);
        W.setHeight(Math.max(Height(W.left), X.height) + 1);
        return W;
    }

    public Node SingleRotateLeft(Node W) {
        Node X = W.right;
        W.right = X.left;
        X.left = W;
        W.setHeight(Math.max(Height(W.right), Height(W.left)) + 1);
        X.setHeight(Math.max(Height(X.right), W.height) + 1);
        return X;
    }

    public Node DoubleRotatewithLeft(Node Z) {
        Z.left = SingleRotateRight(Z.left);
        return SingleRotateLeft(Z);
    }

    public int Height(Node root) {
        if (root == null) {
            return -1;
        } else {
            return root.getHeight();
        }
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

    Node insertRec(Node t, String xOwner, int xPrice, int xColor) {
        if (xPrice > 0) {
            Bird tmp = new Bird(xOwner, xPrice, xColor);
            if (t == null) {
                t = new Node(tmp);
            } else if (xPrice < t.getInfo().getPrice()) {
                t.left = insertRec(t.left, xOwner, xPrice, xColor);
            }
            if (xPrice > t.getInfo().getPrice()) {
                t.right = insertRec(t.right, xOwner, xPrice, xColor);
            }
        }
        return t;
    }

    /**
     * Do NOT modify this method This is a helper method for writing data
     * (node's info) stored in the BST to file
     *
     * @throws Exception
     */
    void f1() throws Exception {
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

    // This method is used for Question 2
    void f2() throws Exception {
        clear();
        loadData(5);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        breadth(root, f);
        f.writeBytes("\r\n");

        /**
         * Question 2: Perform breadth-first-search on the BST, but ONLY visit
         * nodes that has Bird's color higher than 5. Hint: This method is
         * similar to the method 'breadth' (provided in this class already). You
         * should create a new method which body is similar to 'breadth' for
         * doing BFS but considering only color higher than 5. The output f2()
         * will be written into the file 'f2.txt'. Therefore you should open
         * this file to see/test your code output. Example: With the data
         * provided in 'data.txt', the content of 'f2.txt' after running this
         * method is: (C,8,2) (D,6,1) (E,9,4) (F,2,3) (G,7,8) (H,1,7) (I,3,9)
         * (J,5,5) (K,4,6) (G,7,8) (H,1,7) (I,3,9) (K,4,6)
         */
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------ 
        Node node = root;
        
        traver(node);
        
        
        
        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        f.writeBytes("\r\n");
        f.close();
    }
    
    void traver(Node node){
        if (node == null) {
            return;
        }
        Queue q = new Queue();
        q.enqueue(node);
        Node r;
        while (!q.isEmpty()) {
            r = q.dequeue();
            if (r.left != null) {
                q.enqueue(r.left);
            }
            if (r.right != null) {
                q.enqueue(r.right);
            }
        }
    }

    // This method is used for Question 3
    void f3() throws Exception {
        clear();
        loadData(9);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        postOrder(root, f);
        f.writeBytes("\r\n");
        /**
         * Question 3: Insert into the current tree a new Bird which Onwer =
         * 'XYZ', price = 100k, color = 200k, where k is height of the current
         * tree before insertion Hint: (1) Implement a method to calculate the
         * tree's height (2) Insert the new Bird('XYZ', 100*Tree Height,
         * 200*Tree Height) into the current tree The output f3() will be
         * written into the file 'f3.txt'. Therefore you should open this file
         * to see/test your code output. Example: With the data provided in
         * 'data.txt', the content of 'f3.txt' after running this method is
         * (H,1,7) (K,4,6) (J,5,5) (I,3,9) (F,2,3) (G,7,8) (D,6,1) (E,9,4)
         * (C,8,2) (H,1,7) (K,4,6) (J,5,5) (I,3,9) (F,2,3) (G,7,8) (D,6,1)
         * (XYZ,600,1200) (E,9,4) (C,8,2)
         */
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------

        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        postOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    // This method is used for Question 4
    void f4() throws Exception {
        clear();
        loadData(13);;
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        postOrder(root, f);
        f.writeBytes("\r\n");
        /**
         * Question 4: Reset the Bird's color of all leaf Nodes to 100 Hint:
         * Leaf nodes have neither left child nor right child The output f4()
         * will be written into the file 'f4.txt'. Therefore you should open
         * this file to see/test your code output. Example: With the data
         * provided in 'data.txt', the content of 'f4.txt' after running this
         * method is (H,1,7) (K,4,6) (J,5,5) (I,3,9) (F,2,3) (G,7,8) (D,6,1)
         * (E,9,4) (C,8,2) (H,1,100) (K,4,100) (J,5,5) (I,3,9) (F,2,3) (G,7,100)
         * (D,6,1) (E,9,100) (C,8,2)
         */
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------

        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        postOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    // This method is used for Question 5
    void f5() throws Exception {
        clear();
        loadData(13);;
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        postOrder(root, f);
        f.writeBytes("\r\n");

        //Question 5: perform the left single rotation from the root node.
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------
        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        postOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    // This method is used for Question 6
    void f6() throws Exception {
        clear();
        loadData(13);;
        String fname = "f6.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        postOrder(root, f);
        f.writeBytes("\r\n");

        //Question 6: perform the double rotation for the left-right case (from the root node).
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------
        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        postOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

    // This method is used for Question 7
    void f7() throws Exception {
        clear();
        loadData(13);;
        String fname = "f7.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        postOrder(root, f);
        f.writeBytes("\r\n");

        //Question 7: delete all nodes with the price = 8.
        //---------------------------------------------------------------------------------------
        //------ Start your code here------------------------------------------------------------
        //------ End your code here--------------------------------------------------------------
        //---------------------------------------------------------------------------------------
        postOrder(root, f);
        f.writeBytes("\r\n");
        f.close();
    }

}
