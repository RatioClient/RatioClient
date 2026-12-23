package net.badlion.a;
import mc.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.clientcommon.util.Pair;

public class ahs implements ahH {

   @Override
   public java.util.List<net.badlion.clientcommon.util.Pair<agT, agT>> aBl() {
      return this.aBk();
   }

   @Override
   public Collection<ahC> aBm() {
      return this.aBj();
   }
   private final List<ahE> paths = new ArrayList<>();
   private Map<String, ahL> properties = new HashMap<>();
   private Deque<ahg> bfw = new ArrayDeque<>();
   private Deque<ahg> bfx = new ArrayDeque<>();
   private List<ahC> bfy = new ArrayList<>();
   private Set<Long> pauses = new HashSet<>();
   List<Pair<agT, agT>> bfz = new ArrayList<>();

   @Override
   public List<ahE> getPaths() {
      return this.paths;
   }

   @Override
   public ahE aBe() {
      ahq var1 = new ahq(this);
      this.paths.add(var1);
      return var1;
   }

   @Override
   public <T> aim<T> a(ahL<T> var1, long var2) {
      for (ahE var5 : this.paths) {
         if (var5.isActive()) {
            aim var6 = var5.a(var1, var2);
            if (var6.isPresent()) {
               return var6;
            }
         }
      }

      return aim.aCm();
   }

   @Override
   public void a(long var1, Object var3) {
      for (ahL var5 : this.properties.values()) {
         this.a(var1, var3, var5);
      }
   }

   private <T> void a(long var1, Object var3, ahL<T> var4) {
      aim<T> var5 = this.a(var4, var1);
      if (var5.isPresent()) {
         var4.b(var5.get(), var3);
      }
   }

   @Override
   public void f(ahL var1) {
      String var2 = (var1.aBu() == null ? "" : var1.aBu().getId() + ":") + var1.getId();
      this.properties.put(var2, var1);
   }

   @Override
   public ahL gl(String var1) {
      return this.properties.get(var1);
   }

   @Override
   public void a(ahg var1) {
      var1.a(this);
      this.b(var1);
   }

   @Override
   public void b(ahg var1) {
      this.bfw.push(var1);
      this.bfx.clear();
   }

   @Override
   public void aBf() {
      ahg var1 = this.bfw.pop();
      var1.b(this);
      this.bfx.push(var1);
   }

   @Override
   public void aBg() {
      ahg var1 = this.bfx.pop();
      var1.a(this);
      this.bfw.push(var1);
   }

   @Override
   public ahg aBh() {
      return this.bfw.peek();
   }

   @Override
   public ahg aBi() {
      return this.bfw.peek();
   }

   @Override
   public ahC b(long var1, long var3) {
      ahC var5 = null;

      for (ahC var7 : this.bfy) {
         if (var1 <= var7.getTime() && var3 >= var7.getTime()) {
            var5 = var7;
            break;
         }
      }

      return var5;
   }

   @Override
   public void a(ahC var1) {
      this.bfy.add(var1);
   }

   public List<ahC> aBj() {
      return this.bfy;
   }

   @Override
   public void c(Pair<agT, agT> var1) {
      this.bfz.add(var1);
   }

   public List<Pair<agT, agT>> aBk() {
      return this.bfz;
   }
}
