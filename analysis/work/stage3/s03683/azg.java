package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azg extends azf {
   private static final Logger LOGGER = LogManager.getLogger(azg.class);
   private final AtomicInteger coR;
   private UP coS;
   private boolean coT = false;

   public azg(azi var1) {
      super(var1);
      this.coR = new AtomicInteger(0);
   }

   @Override
   protected void update() {
      if (this.bnK()) {
         this.coM = null;
         this.bnP();
      } else {
         if (this.coI != -1L) {
            this.bnQ();
            this.coB.bof().UpdateProximityData(this.coM.slice());
            float var1 = this.bnR();
            float var2 = this.bnS();
            float var3 = this.bnT();
            if (var1 != this.coN || var2 != this.coO || var3 != this.coP) {
               this.coN = var1;
               this.coO = var2;
               this.coP = var3;
               net.badlion.a.aza.cox.execute(() -> {
                  long var4 = this.coI;
                  if (this.coB.boa() && var4 != -1L) {
                     this.coB.bof().UpdatePosition(var4, var1, var2, var3);
                  }
               });
            }
         } else if (!this.coT) {
            db.minecraft.b("badlion:vp", new byte[]{1});
            this.coT = true;
         }
      }
   }

   @Override
   public boolean bnK() {
      return !net.badlion.a.azd.atA() && db.minecraft.kA() != null && !db.minecraft.Vt() ? !net.badlion.a.aza.bnA().bnw().isTrue() : true;
   }

   @Override
   public void bnP() {
      super.bnP();
      this.coS = null;
      this.coT = false;
   }

   public void c(net.badlion.a.aza var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != this.coS) {
         this.coS = var2;
         this.coT = false;
         if (var1.bnw().isTrue() && !db.iS.atA()) {
            if (this.coI != -1L) {
               this.lj("leaveProximity");
               super.bnP();
            }

            db.minecraft.b("badlion:vp", new byte[]{1});
            this.coT = true;
         }
      }
   }

   public void a(String var1, String var2, float var3) {
      this.lj("joinProximityPre");
      int var4 = this.coR.incrementAndGet();
      net.badlion.a.aza.bnz().a(new azN(var1, var2, null), azz.class, var3x -> db.jp.m(() -> {
         if (!var3x.isSuccess()) {
            LOGGER.error("ProximityTokenRequest ERROR: {}", var3x.getError());
         } else if (var4 == this.coR.get()) {
            if (!this.bnK() && this.coB.boa()) {
               long var4x = this.coB.bof().JoinRoom(var3x.bow(), 0.0F, 0.0F, 0.0F, true, true);
               this.lj("joinProximityPost -> " + var4x);
               if (var4x == -1L) {
                  LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
               }

               this.coI = var4x;
               this.dH(var3);
            }
         }
      }));
   }

   public void dI(float var1) {
      if (this.coI != -1L) {
         this.dH(var1);
      }
   }
}
