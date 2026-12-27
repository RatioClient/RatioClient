package net.badlion.a;
import mc.*;


import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ri extends yM {
   static YB a(ri var0) {
      return var0.Mb;
   }

   static void a(ri var0, YB var1) {
      var0.c(var1);
   }

   static YB b(ri var0, YB var1) {
      var0.Mb = var1;
      return var1;
   }

   static Gw b(ri var0) {
      return var0.LY;
   }

   static void c(ri var0, YB var1) {
      var0.d(var1);
   }

   private static final Map<String, gN> LW = ImmutableMap.<String, gN>builder()
      .put("Default", gP.zs)
      .put("Survival", gP.zt)
      .put("PvP", gP.zu)
      .put("Bedwars", gP.zv)
      .put("Minigames", gP.zw)
      .put("Skyblock", gP.zx)
      .build();
   private final zt LX;
   private final Gw<?> LY;
   private Ah<?> LZ;
   private Ah<?> Ma;
   private YB Mb = null;

   public ri() {
      zu var1 = ((Ab)new Ab().bT("lite-profile-intro-main"))
         .d(
            new zu[]{
               new Aa(LC.b("Pick first time profile")).BU(),
               ((Ab)new Ab().bT("lite-profile-intro-content"))
                  .d(
                     new zu[]{
                        this.LX = new zt().bT("lite-profile-intro-content-left"), this.LY = new Gw<Gw<Gw<?>>>().bT("lite-profile-intro-content-image").cp(true)
                     }
                  ),
               ((Ab)new Ab().bT("lite-profile-intro-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO("lite-profile-intro-footer", LC.b("Confirm")).bT("lite-profile-intro-footer-highlight")).f(new rj(this)),
                        new AO("lite-profile-intro-footer", LC.b("Skip")).f(new rk(this))
                     }
                  )
            }
         );
      this.vQ();
      this.zy().be(true);
      this.zy().bg(false);
      this.zy().bf(true);
      this.a(new yX(zc.CENTER, 100L));
      this.aR(true);
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private zu<?> vP() {
      return ((Ab)new Ab().bT("lite-profile-intro-content-image-text-container"))
         .d(
            new zu[]{
               new zz()
                  .bT("lite-profile-intro-content-image-text-container-gradient")
                  .d(
                     new zu[]{
                        this.LZ = new Ah<Ah<?>>(LC.b("Loading...")).bT("lite-profile-intro-content-image-title"),
                        this.Ma = new Ah<Ah<?>>(LC.b("Loading...")).bT("lite-profile-intro-content-image-description")
                     }
                  )
            }
         );
   }

   private void vQ() {
      List var1 = db.getInstance().getWrapper().getModProfileManager().aop();
      Collections.sort(var1, new rl(this));
      int var2 = 0;

      for (YB var4 : (Iterable<YB>)(var1)) {
         int var5 = var2++;
         if (var5 == 0) {
            this.Mb = var4;
         }

         this.LX.y(new IH("lite-profile-intro-content-left", (String)null, var4.getName()).s(new rn(this, var5)).f(new rm(this, var4, var5)));
         this.LY.cx(e(var4).nz());
      }
   }

   private void b(YB var1) {
      this.LZ.ca(var1.getName());
      this.Ma.ca(var1.getDescription());
   }

   private void c(YB var1) {
      if (var1 != null) {
         db.getInstance().getWrapper().getModProfileManager().a(var1, null, new ro(this));
      }
   }

   private void d(YB var1) {
      db.minecraft.q(new rp(this, var1));
   }

   private static gN e(YB var0) {
      gN var1 = LW.get(var0.getName());
      return var1 != null ? var1 : gP.zs;
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
   }
}
