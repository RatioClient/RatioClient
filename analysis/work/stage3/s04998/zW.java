package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class zW extends Ab<zW> {
   private final List<zW.a> Xq = new ArrayList<>();

   public zW(int var1) {
      zt var2 = new zt();
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var1; var4++) {
         AC var5 = new AC(gP.vx);
         zW.a var6 = new zW.a(null);
         var6.index = var4;
         ((AC)((AC)((AC)var5.p(20.0F, 20.0F)).a(new Jg())).f(() -> this.a(var6))).h(() -> var6.enabled ? new aCN(-741078) : aCN.afV);
         var3.add(var5);
         this.Xq.add(var6);
      }

      var2.bT("poll-menu-star").l(var3);
      this.d(new zu[]{var2});
   }

   private void a(zW.a var1) {
      int var2 = this.Xq.size();
      if (var1.index >= var2 || !var1.enabled) {
         var1.enabled = !var1.enabled;
      }

      int var3 = var1.index;

      for (zW.a var5 : this.Xq) {
         var5.enabled = var5.index <= var3;
      }
   }

   public int BT() {
      return this.Xq.stream().mapToInt(var0 -> var0.enabled ? 1 : 0).sum();
   }

   private static class a {
      int index;
      boolean enabled;

      private a() {
      }
   }
}
