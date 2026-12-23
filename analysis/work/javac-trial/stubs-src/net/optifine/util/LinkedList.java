package net.optifine.util;

public class LinkedList<T> {
   public static class Node<T> {
      private T item;
      public Node(T item) { this.item = item; }
      public T getItem() { return this.item; }
      public void setItem(T item) { this.item = item; }
   }
   public void addFirst(Node<T> node) {}
   public void addLast(Node<T> node) {}
   public Node<T> removeFirst() { return null; }
   public Node<T> removeLast() { return null; }
   public boolean isEmpty() { return true; }
   public int size() { return 0; }
}
