package com.enlatadosmg.structures.avl;

public class AVLTree<T> {

    private NodoAVL<T> root;

    // 🔹 Obtener altura
    private int height(NodoAVL<T> node) {
        return node == null ? 0 : node.height;
    }

    // 🔹 Obtener balance
    private int getBalance(NodoAVL<T> node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    // 🔹 Rotación derecha
    private NodoAVL<T> rightRotate(NodoAVL<T> y) {
        NodoAVL<T> x = y.left;
        NodoAVL<T> T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // 🔹 Rotación izquierda
    private NodoAVL<T> leftRotate(NodoAVL<T> x) {
        NodoAVL<T> y = x.right;
        NodoAVL<T> T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // 🔹 Insertar
    public void insert(int key, T data) {
        root = insertRec(root, key, data);
    }

    private NodoAVL<T> insertRec(NodoAVL<T> node, int key, T data) {

        if (node == null)
            return new NodoAVL<>(key, data);

        if (key < node.key)
            node.left = insertRec(node.left, key, data);
        else if (key > node.key)
            node.right = insertRec(node.right, key, data);
        else
            return node; // no duplicados

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // 🔥 Casos de rotación

        // Izquierda Izquierda
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // Derecha Derecha
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // Izquierda Derecha
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Derecha Izquierda
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // 🔍 Buscar
    public T search(int key) {
        NodoAVL<T> node = searchRec(root, key);
        return node != null ? node.data : null;
    }

    private NodoAVL<T> searchRec(NodoAVL<T> node, int key) {
        if (node == null || node.key == key)
            return node;

        if (key < node.key)
            return searchRec(node.left, key);

        return searchRec(node.right, key);
    }

    // ❌ Eliminar
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private NodoAVL<T> deleteRec(NodoAVL<T> root, int key) {

        if (root == null)
            return root;

        if (key < root.key)
            root.left = deleteRec(root.left, key);
        else if (key > root.key)
            root.right = deleteRec(root.right, key);
        else {

            if ((root.left == null) || (root.right == null)) {
                NodoAVL<T> temp = (root.left != null) ? root.left : root.right;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else
                    root = temp;
            } else {
                NodoAVL<T> temp = minValueNode(root.right);
                root.key = temp.key;
                root.data = temp.data;
                root.right = deleteRec(root.right, temp.key);
            }
        }

        if (root == null)
            return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        // Balanceo

        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private NodoAVL<T> minValueNode(NodoAVL<T> node) {
        NodoAVL<T> current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    // 📋 Recorrido InOrder (ordenado)
    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(NodoAVL<T> node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println(node.key + " -> " + node.data);
            inOrderRec(node.right);
        }
    }

    // 🔥 Generar DOT (Graphviz)
    public String generarDot() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph AVL {\n");
        generarDotRec(root, sb);
        sb.append("}");
        return sb.toString();
    }

    private void generarDotRec(NodoAVL<T> node, StringBuilder sb) {
        if (node != null) {
            if (node.left != null) {
                sb.append(node.key + " -> " + node.left.key + ";\n");
                generarDotRec(node.left, sb);
            }
            if (node.right != null) {
                sb.append(node.key + " -> " + node.right.key + ";\n");
                generarDotRec(node.right, sb);
            }
        }
    }

    public NodoAVL<T> getRoot() {
        return root;
    }
}