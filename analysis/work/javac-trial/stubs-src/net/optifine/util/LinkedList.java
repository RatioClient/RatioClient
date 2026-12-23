package net.optifine.util;

public class LinkedList<T> {
   public static class Node<T> {
      private T item;
      private Node<T> prev;
      private Node<T> next;
      public Node(T item) { this.item = item; }
      public T getItem() { return this.item; }
      public void setItem(T item) { this.item = item; }
      public Node<T> getPrev() { return this.prev; }
      public Node<T> getNext() { return this.next; }
   }
   private Node<T> first;
   private Node<T> last;
   private int size;
   public void addFirst(Node<T> node) { this.size++; this.first = node; }
   public void addLast(Node<T> node) { this.size++; this.last = node; }
   public Node<T> removeFirst() { this.size = Math.max(0, this.size - 1); return this.first; }
   public Node<T> removeLast() { this.size = Math.max(0, this.size - 1); return this.last; }
   public boolean contains(T item) { return false; }
   public boolean remove(Node<T> node) { this.size = Math.max(0, this.size - 1); return true; }
   public Node<T> getFirst() { return this.first; }
   public Node<T> getLast() { return this.last; }
   public int getSize() { return this.size; }
   public boolean isEmpty() { return this.size == 0; }
   public int size() { return this.size; }
}
