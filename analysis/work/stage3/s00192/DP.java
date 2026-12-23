package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

public abstract class DP extends Ab<DP> {
   protected boolean Hx;
   protected Ab<?> adb;
   protected final zt adc;
   protected final Ah<?> add;

   public DP(String var1, String var2, WJ var3, String var4, aCN var5, aCN var6, aGb.a var7) {
      this.bT("friends-menu-friends-container-entry")
         .d(
            new zu[]{
               this.adb = new Ab<Ab<Ab<?>>>()
                  .bT("friends-menu-friends-container-entry-container")
                  .d(new zu[]{new DZ(var3, var5).bT("friends-menu-friends-container-entry-head")})
            }
         );
      if (var7 != null) {
         aCW var8;
         if (var7.getId() > 0) {
            var8 = new aCW(var7.getId(), aNH.INSIDER_NAMETAG_ICON);
         } else {
            var8 = new aCW(1, aNH.BLC_NAMETAG_ICON);
         }

         aCX var9 = db.getInstance().eY();
         aNM var10 = var9.bsD().get(var8);
         String var11 = var9.a(var10);
         if (!var9.a(var8, var11)) {
            var9.Q(new aCU(var8));
         }

         aCN var12 = new aCN();
         aCU.a(var12, aNH.INSIDER_NAMETAG_ICON, var7.getId(), (JsonObject)db.iR.fromJson(var7.bxu(), JsonObject.class));
         this.adb.y((zu<?>)((Ae)new Ae(var11).bT("friends-menu-friends-container-entry-insider")).a(var12));
      }

      this.adb
         .d(
            new zu[]{
               ((Ab)new Ab().bT("friends-menu-friends-container-text-container"))
                  .d(
                     new zu[]{
                        ((Ah)((Ah)new Ah(var2).bT("friends-menu-friends-container-entry-name")).bT(var1 + "-friends-menu-friends-container-entry-name"))
                           .e(new DQ(this, var6)),
                        this.adc = new zt()
                           .bT("friends-menu-friends-container-entry-status-anchor")
                           .d(
                              new zu[]{
                                 this.add = new Ah<Ah<Ah<?>>>(var4)
                                    .bT("friends-menu-friends-container-entry-status")
                                    .bT(var1 + "-friends-menu-friends-container-entry-status")
                              }
                           )
                     }
                  )
            }
         );
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER, Kc.MOUSE_CLICK});
   }

   @Override
   public void a(IR var1) {
      if (this.Hx) {
         aCN var2 = this.nv().oh();
         gI.a(this.x, this.y, this.width, this.height, var2);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         return this.Hx = this.H(var1, var2);
      }
   }
}
