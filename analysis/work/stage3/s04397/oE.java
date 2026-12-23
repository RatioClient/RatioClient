package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class oE extends yM {
   private static apt Ia;
   private boolean Ib = false;
   private final MutableBoolean Ic = new MutableBoolean(false);
   private final Aw Id;
   private Long Ie = 0L;
   public boolean If = false;

   public oE(Map<apt, apu> var1) {
      this.aH(false);
      this.aI(false);
      zt var2 = new zt().bT("sba-fw");
      var2.d(
         new zu[]{
            new Ah(LC.b("Click a warp point to travel there!")).bT("sba-fw-top-line"),
            new Ah(LC.b("Must have the specific scroll unlocked.")).bT("sba-fw-second-line"),
            new zt()
               .bT("sba-fw-first-anchor")
               .d(new zu[]{new Ah(LC.b("Advanced Mode")).bT("sba-fw-toggle-text"), this.Id = new Aw(this.Ic, new oF(this)).bT("sba-fw-toggle")}),
            new zt()
               .bT("sba-fw-second-anchor")
               .d(
                  new zu[]{
                     new Ah(LC.b("Double Warp")).bT("sba-fw-toggle-text"),
                     new Aw(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyWarpMenuDoubleWarp).bT("sba-fw-toggle")
                  }
               )
         }
      );
      float var3 = db.minecraft.UI() - 200;
      var3 -= var3 % 100.0F;
      float var4 = var3 / 8.0F * 12.0F;
      float var5 = db.minecraft.UH();
      if (var4 > var5) {
         var4 = var5 - var5 % 100.0F;
         var3 = var4 / 12.0F * 8.0F;
      }

      Kb var6 = db.getInstance().fu().hy();
      var4 /= var6.getScaleFactor();
      var3 /= var6.getScaleFactor();
      zt var7 = new zt().p(var4, var3).bT("sba-fw-island-anchor");
      EnumMap var8 = new EnumMap<>(aps.class);

      for (Entry var10 : var1.entrySet()) {
         aps var11 = ((apt)var10.getKey()).getIsland();
         apu var12 = (apu)var8.get(var11);
         apu var13 = (apu)var10.getValue();
         if (var12 == null || var13.ordinal() > var12.ordinal()) {
            var8.put(var11, var13);
         }
      }

      for (Entry var19 : var8.entrySet()) {
         float var20 = ((aps)var19.getKey()).getX();
         float var21 = ((aps)var19.getKey()).getY();
         float var22 = ((aps)var19.getKey()).getW();
         float var14 = ((aps)var19.getKey()).getH();
         var22 *= var4;
         var14 *= var22;
         var7.y(new Gc((aps)var19.getKey(), (apu)var19.getValue(), var1).n(var20, var21).p(var22, var14));
      }

      this.c(new zu[]{var7, var2});
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void render() {
      db.iY.i(0, 0, db.minecraft.UH(), db.minecraft.UI(), -1072689136, -804253680);
      super.render();
   }

   @Override
   public void tick() {
      super.tick();
      if (db.minecraft.US() != null && db.minecraft.US().afN() && !this.Ib) {
         Vg var1 = db.minecraft.US().afP().cJ(50);
         if (!var1.isEmpty() && apr.bFG) {
            this.If = true;
            if (var1.aaW()) {
               this.Ib = true;
               this.Ic.setValue(true);
            } else if (var1.aaX()) {
               this.Ib = true;
               this.Ic.setValue(false);
            }

            this.Id.L(this.Ic);
         } else {
            this.If = false;
         }
      }
   }

   public boolean tw() {
      return this.Ie + 350L > System.currentTimeMillis();
   }

   public static apt tx() {
      return Ia;
   }

   public static void a(apt var0) {
      Ia = var0;
   }

   public MutableBoolean ty() {
      return this.Ic;
   }

   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (var2 == db.jG.j(Xv.a.KEY_ESCAPE)) {
         db.minecraft.UP().Zi();
         if (this.isOpen()) {
            this.close(false);
         }

         return true;
      } else {
         return false;
      }
   }
}
