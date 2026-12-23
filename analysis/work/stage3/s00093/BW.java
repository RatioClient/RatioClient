package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class BW extends zu<BW> {
   private final aFz aab;
   private List<aCU> aac = new ArrayList<>();
   private WJ aad;
   private final float aae;
   private boolean aaf;

   public BW() {
      this(0.0F);
   }

   public BW(float var1, boolean var2) {
      this(var1, var2, false);
   }

   public BW(float var1, boolean var2, boolean var3) {
      this(var1);
      this.aab.hq(var2);
      this.aaf = var3;
   }

   public BW(float var1) {
      this.aab = new aFz(true);
      this.aae = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_MOVE, Kc.MOUSE_ACTION, Kc.TICK});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.aab.setWidth((int)Math.floor(this.width));
      this.aab.setHeight((int)Math.floor(this.height));
      WJ var2 = db.getInstance().fa().G(db.minecraft.lT().getPlayerUUID());
      if (this.aad != null) {
         var2 = this.aad;
      }

      boolean var3 = false;

      for (aCU var5 : this.aac) {
         aNH var6 = var5.brv();
         if (var6 == aNH.SWORD || var6 == aNH.BOW) {
            var3 = true;
            break;
         }
      }

      this.aab.a((int)Math.floor(this.x), (int)Math.floor(this.y), this.aae, aFw.a.SKIN, var2, this.aac, var3, this.aaf);
   }

   @Override
   public void tick() {
      super.tick();
      this.aab.tick();
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      return var4 == Kd.a.PRESS && this.aab.bR(var1, var2) ? true : super.a(var1, var2, var3, var4);
   }

   @Override
   public void G(int var1, int var2) {
      this.aab.bS(var1, var2);
      super.G(var1, var2);
   }

   public void o(List<aCU> var1) {
      this.aac = var1;
   }

   public void h(WJ var1) {
      this.aad = var1;
   }

   public BW bO(boolean var1) {
      this.aab.hp(var1);
      return this;
   }

   public BW bP(boolean var1) {
      this.aab.cT(var1);
      return this;
   }

   public BW ay(float var1) {
      this.aab.ai(var1);
      return this;
   }

   public BW bQ(boolean var1) {
      this.aab.hr(var1);
      return this;
   }

   public BW ce(String var1) {
      this.aab.lG(var1);
      return this;
   }

   public boolean isPaused() {
      return this.aab.isPaused();
   }

   public aFz CK() {
      return this.aab;
   }
}
