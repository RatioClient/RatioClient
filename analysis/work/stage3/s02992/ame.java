package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class ame {
   private final amd bxb;
   private final Map<String, Pair<int[], amu>> bxc = new HashMap<>();
   @Nullable
   private amb bxd = null;

   public ame(amd var1) {
      this.bxb = var1;
   }

   public void startRecording() {
      this.bxd = new amb();
      this.bxc.clear();
   }

   public void aMK() {
      this.bxd = null;
      this.bxc.clear();
   }

   public Optional<amb> J(String var1, String var2) {
      Optional var3 = Optional.ofNullable(this.bxd);
      if (this.bxd != null) {
         this.bxd.a(this.aML());
         ais.biq.a(this.bxd, var1, var2);
         this.bxd = null;
         this.bxc.clear();
      }

      return var3;
   }

   private amu aML() {
      amu var1 = amu.NONE;

      for (Pair var3 : this.bxc.values()) {
         int[] var4 = (int[])var3.getA();
         amu var5 = (amu)var3.getB();
         if (var5 != amu.NONE && var1 == amu.NONE) {
            var1 = amu.ANY;
         }

         if (var5.ordinal() > var1.ordinal()
            && (
               this.bxc.containsKey(var4[0] + 1 + "," + var4[1] + "," + var4[2])
                  || this.bxc.containsKey(var4[0] - 1 + "," + var4[1] + "," + var4[2])
                  || this.bxc.containsKey(var4[0] + "," + (var4[1] + 1) + "," + var4[2])
                  || this.bxc.containsKey(var4[0] + "," + (var4[1] - 1) + "," + var4[2])
                  || this.bxc.containsKey(var4[0] + "," + var4[1] + "," + (var4[2] + 1))
                  || this.bxc.containsKey(var4[0] + "," + var4[1] + "," + (var4[2] - 1))
            )) {
            var1 = var5;
         }
      }

      return var1;
   }

   public void a(int[] var1, aml var2) {
      if (this.bxd != null) {
         amh var3 = this.bxd.aMe();
         this.a(var1, var2, var3);
      }
   }

   public void a(int[] var1, aml var2, amh var3) {
      if (this.bxd != null) {
         Optional var4 = this.bxb.aMF();
         if (var4.isPresent() && ((alH)var4.get()).aLS()) {
            int[] var5 = ((alH)var4.get()).i(var1);
            if (!var3.b(var2, var5)) {
               var3.a(var2, var5);
               if (var2.isSectionSeporator()) {
                  this.bxd.aMg();
               }

               if (var2 == aml.ETHERWARP) {
                  this.bxd.aMi();
               }
            }
         }
      }
   }

   public void a(amu var1, int[] var2) {
      if (this.bxd != null) {
         this.bxc.put(var2[0] + "," + var2[1] + "," + var2[2], Pair.of(var2, var1));
      }
   }

   public void aMM() {
      if (this.bxd != null) {
         this.bxd.aMj();
      }
   }

   public void aMN() {
      if (this.bxd != null) {
         this.bxd.aMk();
      }
   }

   public void KO() {
      UP var1 = db.minecraft.UP();
      if (this.bxd != null && var1 != null) {
         Optional var2 = this.bxb.aMF();
         if (var2.isPresent() && ((alH)var2.get()).aLS()) {
            int[] var3 = new int[]{(int)Math.floor(var1.lO()), (int)var1.lP(), (int)Math.floor(var1.lQ())};
            int[] var4 = ((alH)var2.get()).i(var3);
            this.bxd.aMe().n(var4);
         }
      }
   }

   public Optional<amb> aMO() {
      return Optional.ofNullable(this.bxd);
   }

   public boolean aMP() {
      return this.bxd != null;
   }

   public Optional<amh> aMQ() {
      return this.aMO().map(amb::aMe);
   }
}
