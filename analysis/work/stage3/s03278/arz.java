package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;

public class arz extends aiP {
   private final transient List<arz.a> bIN = new ArrayList<>();
   private final transient asC<UI> bTO = new asC<>(1);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);

   public arz() {
      super(aiO.MINING_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("(Approximate) Key Guardian Timer"), this.enabled);
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.isTrue() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isCrystalHollows();
   }

   @aiG
   private void e(eV var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null && var1.kw().WL() && !(var1.kw().f(var2) > 225.0)) {
         this.bTO.add(var1.kw());
      }
   }

   @aiG
   private void f(fT var1) {
      for (UI var3 : this.bTO.bbf()) {
         if (!var3.WM() || !WY.getTextWithoutFormattingCodes(var3.WN()).contains("Key Guardian")) {
            return;
         }

         this.d(new Vector3i((int)var3.lO(), (int)var3.lP(), (int)var3.lQ())).aZo();
      }
   }

   @aiG
   private void d(fY var1) {
      this.bIN.forEach(var1x -> var1x.cM(var1.lY()));
   }

   private arz.a d(Vector3i var1) {
      for (arz.a var3 : this.bIN) {
         if (var3.e(var1)) {
            var3.f(var1);
            return var3;
         }
      }

      arz.a var4 = new arz.a(var1);
      this.bIN.add(var4);
      return var4;
   }

   @aiG
   private void f(fX var1) {
      this.bTO.clear();
      this.bIN.clear();
   }

   @aiK(
      aDT = 20
   )
   private void NL() {
      long var1 = System.currentTimeMillis();
      this.bIN.removeIf(var2 -> var2.aj(var1));
   }

   private static class a {
      private Vector3i bTP;
      private long bTQ;

      public a(Vector3i var1) {
         this.bTP = var1;
      }

      public void aZo() {
         if (System.currentTimeMillis() - this.bTQ >= 10000L) {
            this.bTQ = System.currentTimeMillis();
         }
      }

      private long aZp() {
         return this.bTQ + 110000L;
      }

      public boolean aj(long var1) {
         return this.bTQ + 300000L < var1;
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(this.bTP.x() + 0.5, this.bTP.y(), this.bTP.z() + 0.5, this.ak(this.aZp()), false, true, false, var1);
      }

      private String ak(long var1) {
         long var3 = System.currentTimeMillis();
         return var3 > var1 ? WY.GREEN + "READY! (Approx)" : WY.YELLOW + net.badlion.clientcommon.util.ct.formatTime(var1 - var3);
      }

      public boolean e(Vector3i var1) {
         return this.bTP.distanceSquared(var1) < 100L;
      }

      public void f(Vector3i var1) {
         this.bTP = var1;
      }
   }
}
