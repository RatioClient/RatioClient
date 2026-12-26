package net.badlion.a;
import mc.*;


import java.util.Map.Entry;

class Tj implements SZ.a<Entry<String, aNr>> {
    final SZ aJK;
   private final Uh aHG;
   Tj(SZ var1, Uh var2) {
      this.aJK = var1;
      this.aHG = var2;
   }

   public boolean a(Qa var1, PP.a var2, Entry<String, aNr> var3) {
      String var4 = SZ.a(this.aJK, "screen." + (String)var3.getKey(), (String)var3.getKey(), this.aHG);
      SZ.b(this.aJK).a(var4, var1, var2, new Tk(this, var3));
      String var5 = SZ.a(this.aJK, "screen." + (String)var3.getKey() + ".comment", null, this.aHG);
      if (var5 != null) {
         String[] var6 = var5.split("\\.\\s+");
         SZ.b(this.aJK).a(false, var6);
      }

      return true;
   }
}
