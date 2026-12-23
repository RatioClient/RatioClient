package net.badlion.clientcommon.util;
import mc.*;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public final class ch<T> implements List<T> {
   private int cJi;

   @Override
   public int size() {
      return 0;
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   public boolean contains(Object var1) {
      return false;
   }

   @Override
   public Iterator<T> iterator() {
      return Collections.emptyIterator();
   }

   @Override
   public Object[] toArray() {
      return new Object[0];
   }

   @Override
   public <T1> T1[] toArray(T1[] var1) {
      return (T1[])var1;
   }

   @Override
   public boolean add(T var1) {
      this.cJi++;
      return true;
   }

   @Override
   public boolean remove(Object var1) {
      return false;
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      return var1.isEmpty();
   }

   @Override
   public boolean addAll(Collection<? extends T> var1) {
      this.cJi = this.cJi + var1.size();
      return true;
   }

   @Override
   public boolean addAll(int var1, Collection<? extends T> var2) {
      this.cJi = this.cJi + var2.size();
      return true;
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void clear() {
      this.cJi = 0;
   }

   @Override
   public T get(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public T set(int var1, T var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(int var1, T var2) {
      this.cJi++;
   }

   @Override
   public T remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int indexOf(Object var1) {
      return -1;
   }

   @Override
   public int lastIndexOf(Object var1) {
      return -1;
   }

   @Override
   public ListIterator<T> listIterator() {
      return Collections.emptyListIterator();
   }

   @Override
   public ListIterator<T> listIterator(int var1) {
      if (var1 != 0) {
         throw new UnsupportedOperationException();
      } else {
         return Collections.emptyListIterator();
      }
   }

   @Override
   public List<T> subList(int var1, int var2) {
      if (var1 == 0 && var2 == 0) {
         return Collections.emptyList();
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public int bDc() {
      return this.cJi;
   }

   public void reset() {
      this.cJi = 0;
   }
}
