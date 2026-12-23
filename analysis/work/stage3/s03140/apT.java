package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class apT extends aiQ {
   private final transient Ky apf = new KD(
      new KE(new KI(new KG(KG.a.CENTER).b(new KF().cJ("EPOCH_CAKE_RED").cV(true).j(1.5)).b(new KJ().r(() -> " " + this.bMN).t(() -> this.bMO))).bx(4.0F))
         .h(this::aVD)
   );
   private transient String bMN = "";
   private transient WY bMO = WY.AQUA;
   private final transient Map<String, Map<apS, Long>> bMP = new apU(this);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aiG
   private final transient ajZ.a bMQ = new ajZ.a()
      .aHW()
      .b(Pattern.compile("(?:Big )?Yum! You (?:gain|refresh) \\+\\d+. (.+) for 48 hours!"))
      .a((var1, var2) -> {
         String var3 = var2.group(1);
         apS.fromName(var3).ifPresent(var1x -> {
            Long var10000 = this.aVC().put(var1x, System.currentTimeMillis() + 172800000L);
         });
      });

   public apT() {
      super("CenturyCakeTimer", aiO.HUD_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Century Cake Timer"), this.enabled);
   }

   private Map<apS, Long> aVC() {
      return this.bMP.computeIfAbsent(asw.getProfileName(), var0 -> new HashMap<>());
   }

   private long a(apS var1) {
      return Math.max(0L, this.aVC().getOrDefault(var1, 0L) - System.currentTimeMillis() / 1000L * 1000L);
   }

   @aiG
   private void a(fC var1) {
      this.e(this.apf);
   }

   private String aVD() {
      int var1 = 0;

      for (apS var5 : apS.values()) {
         int var6 = db.minecraft.UO().cq(var5.getStat());
         if (var6 > var1) {
            var1 = var6;
         }
      }

      StringBuilder var11 = new StringBuilder();
      boolean var12 = true;

      for (apS var7 : apS.values()) {
         if (!var12) {
            var11.append("\n");
         }

         var12 = false;
         var11.append(var7.getColor());
         var11.append(var7.getStat());
         var11.append(WY.GRAY);
         var11.append(": ");
         int var8 = db.minecraft.UO().cq(var7.getStat());
         this.a(var1 - var8, var11);
         long var9 = this.a(var7);
         var11.append(this.ag(var9));
         var11.append(this.af(var9));
      }

      return var11.toString();
   }

   private void a(int var1, StringBuilder var2) {
      int var3 = db.minecraft.UO().cq(" ");
      int var4 = var1 / var3;
      int var5 = var1 % var3;
      var2.append(WY.BOLD);

      for (int var6 = 0; var6 < var5; var6++) {
         var2.append(' ');
      }

      var2.append(WY.RESET);

      for (int var7 = 0; var7 < var4 - var5; var7++) {
         var2.append(' ');
      }
   }

   @aiK(
      aDT = 20
   )
   private void aVE() {
      long var1 = 172800000L;

      for (apS var6 : apS.values()) {
         long var7 = this.a(var6);
         if (var7 < var1) {
            var1 = var7;
         }
      }

      this.bMO = this.ag(var1);
      this.bMN = this.af(var1);
   }

   private String af(long var1) {
      return var1 <= 0L ? LC.b("Expired!") : net.badlion.clientcommon.util.ct.formatTime(var1);
   }

   private WY ag(long var1) {
      if (var1 <= 0L) {
         return WY.RED;
      } else {
         return var1 <= 3600000L ? WY.YELLOW : WY.GREEN;
      }
   }

   @Override
   protected f aDX() {
      return new d(l.TOP_RIGHT, 0.9953125F, 0.56666666F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Century Cake Timer");
   }

   @Override
   public void disable() {
      this.enabled.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.isTrue();
   }
}
