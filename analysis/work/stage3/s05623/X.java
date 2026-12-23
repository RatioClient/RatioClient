package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import net.badlion.a.db;

public class X {
   private final int cEh;
   private final int cEi;
   private final int cEj;
   private final int cEk;
   private long cEl = 0L;
   private long cEm = 0L;
   private int cEn = 0;
   private boolean running = false;
   private final PriorityQueue<X.a> cEo = new PriorityQueue<>();

   public X(int var1) {
      this(var1, 0, 0, 0);
   }

   public X(int var1, int var2, int var3, int var4) {
      if (var1 < 0) {
         throw new IllegalArgumentException("frequencyMs must be greater than or equal to 0.");
      } else if (var2 < 0) {
         throw new IllegalArgumentException("burstFrequency must be greater than or equal to 0.");
      } else if (var4 < 0) {
         throw new IllegalArgumentException("burstResetFrequency must be greater than or equal to 0.");
      } else {
         this.cEh = var1;
         this.cEi = var2;
         this.cEj = var3;
         this.cEk = var4;
      }
   }

   public void push(String var1) {
      this.E(var1, 0);
   }

   public void E(String var1, int var2) {
      if (var1 != null) {
         if (!var1.startsWith("/")) {
            var1 = "/" + var1;
         }

         synchronized (this) {
            this.cEo.add(new X.a(var1, var2));
            if (!this.running) {
               this.running = true;
               db.jp.l(new Y(this));
            }
         }
      }
   }

   public void clear() {
      synchronized (this) {
         this.cEo.clear();
      }
   }

   public int size() {
      synchronized (this) {
         return this.cEo.size();
      }
   }

   public List<X.a> getAll() {
      synchronized (this) {
         return Arrays.asList(this.cEo.toArray(new X.a[0]));
      }
   }

   private boolean bAX() {
      return this.cEj - this.cEn > 0;
   }

   private int bAY() {
      long var1 = new Date().getTime();
      if (this.cEk - (var1 - this.cEm) <= 0L) {
         this.cEm = var1;
         this.cEn = 0;
      }

      return this.bAX() ? (int)Math.max(0L, this.cEi - (var1 - this.cEl)) : (int)Math.max(0L, this.cEh - (var1 - this.cEl));
   }

   public static class a implements Comparable<X.a> {
      final String command;
      final int priority;

      a(String var1, int var2) {
         this.command = Objects.requireNonNull(var1);
         this.priority = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (!(var1 instanceof X.a)) {
            return false;
         } else {
            X.a var2 = (X.a)var1;
            return var2.command.equals(this.command) && var2.priority == this.priority;
         }
      }

      @Override
      public int hashCode() {
         return this.command.hashCode() ^ this.priority;
      }

      public int a(X.a var1) {
         return var1.priority - this.priority == 0 ? this.command.compareTo(var1.command) : var1.priority - this.priority;
      }

      public String getCommand() {
         return this.command;
      }
   }
}
