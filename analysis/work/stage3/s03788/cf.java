package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class cf extends bcz implements amv {
   private final ce gi;
   private final amy gT;
   private final Map<Long, ch> gU = new ConcurrentHashMap<>();

   public cf(ce var1) {
      super(var1);
      this.gi = var1;
      this.gT = new cg(this, var1, 0, 0);
   }

   @Override
   public boolean a(int var1, int var2) {
      return var1 >= 0 && var2 >= 0 && var1 < this.gi.eh().getWidth() && var2 < this.gi.eh().getLength();
   }

   @Override
   public amy d(int var1, int var2) {
      if (!this.a(var1, var2)) {
         return this.gT;
      } else {
         long var3 = adg.a(var1, var2);
         ch var5 = this.gU.get(var3);
         if (var5 == null) {
            var5 = new ch(this.gi, var1, var2);
            this.gU.put(var3, var5);
         }

         return var5;
      }
   }

   @Override
   public amy a(cj var1) {
      return this.d(var1.n() >> 4, var1.p() >> 4);
   }

   @Override
   public void a(amv var1, int var2, int var3) {
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      return false;
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      return true;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean e() {
      return false;
   }

   @Override
   public String f() {
      return "SchematicChunkCache";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      return null;
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return null;
   }

   @Override
   public int g() {
      return this.gi.eh().getWidth() * this.gi.eh().getLength();
   }

   @Override
   public void a(amy var1, int var2, int var3) {
   }

   @Override
   public void c() {
   }
}
