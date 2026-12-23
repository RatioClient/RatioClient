package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector2f;

public class Fc extends Ab<Fc> {
   private final aFw ZQ;
   private float afx = 0.0F;
   private boolean afy;
   private int afz;

   public Fc(Emote var1) {
      this.ZQ = new aFw();
      this.ZQ.cym.e(var1);
      this.a(new Kc[]{Kc.RENDER, Kc.TICK, Kc.MOUSE_ACTION});
   }

   @Override
   public void a(IR var1) {
      this.Ev();
      Vector2f var2 = this.Eu();
      this.ZQ.cym.position.set(this.x + this.width / 2.0F, this.height / 2.0F + var2.y(), 0.0F);
      net.badlion.a.Wj.aLN.setup();
      if (WF.aie() && db.getInstance().fr().is1_16AndUp()) {
         this.ZQ.cym.ab(var2.x(), this.afx);
      }

      db.iW.dd(516);
      this.ZQ.cym.ab(var2.x(), this.afx);
      db.iW.dd(515);
      net.badlion.a.Wj.aLN.clear();
   }

   @Override
   public void tick() {
      super.tick();
      this.ZQ.cym.bwc();
   }

   public void e(Emote var1) {
      this.afx = 0.0F;
      this.ZQ.cym.e(var1);
   }

   private Vector2f Eu() {
      if (this.height <= 600.0F) {
         return new Vector2f(1.5F, 160.0F);
      } else {
         return this.height <= 800.0F ? new Vector2f(1.8F, 200.0F) : new Vector2f(2.5F, 350.0F);
      }
   }

   private void Ev() {
      if (this.afy) {
         if (db.minecraft.cG(0)) {
            int var1 = this.afz - db.minecraft.kY();
            this.afz = db.minecraft.kY();
            this.afx += var1 / 5.0F;
            this.afx %= 360.0F;
            if (this.afx < 0.0F) {
               this.afx += 360.0F;
            }
         } else {
            this.afy = false;
         }
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS && this.H(var1, var2)) {
         this.afy = true;
         this.afz = var1;
         return true;
      } else {
         return super.a(var1, var2, var3, var4);
      }
   }
}
