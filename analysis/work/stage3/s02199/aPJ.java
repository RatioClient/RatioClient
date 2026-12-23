package net.badlion.a;
import mc.*;

public class aPJ implements blb<bet> {
   private final bln cVO;

   public aPJ(bln var1) {
      this.cVO = var1;
   }

   public void b(bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (abL.g(var1.getBadlionEntity())) {
         a(this.cVO.g(), true);
         int var9 = var1.b(var4);
         db.getInstance().fc().a(var1.getBadlionEntity(), this.cVO.a, o.cl != var1, 655360, var9);
      }
   }

   public boolean b() {
      return true;
   }

   public static void a(bbr var0, boolean var1) {
      if (abL.asc()) {
         var0.f.j = abL.b(Wa.a.BIPED_HEADWEAR) ? var1 : var0.f.j;
         var0.b.j = abL.b(Wa.a.PLAYER_RIGHT_ARMWEAR) ? var1 : var0.b.j;
         var0.a.j = abL.b(Wa.a.PLAYER_LEFT_ARMWEAR) ? var1 : var0.a.j;
         var0.d.j = abL.b(Wa.a.PLAYER_RIGHT_LEGWEAR) ? var1 : var0.d.j;
         var0.c.j = abL.b(Wa.a.PLAYER_LEFT_LEGWEAR) ? var1 : var0.c.j;
         var0.v.j = abL.b(Wa.a.PLAYER_BODY_WEAR) ? var1 : var0.v.j;
      }
   }
}
