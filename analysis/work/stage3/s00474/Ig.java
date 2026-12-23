package net.badlion.a;
import mc.*;

public class Ig<T extends Ig<?>> extends Fj<T> {
   public Ig(aIR.w var1) {
      this(null, var1);
   }

   public Ig(aIR var1, aIR.w var2) {
      this.aG((float)var2.expPercent);
      if (var1 != null && var1.missingData.contains("SKILLS")) {
         this.y(new II(WY.RED + LC.b("Missing data."), "sba-profile-viewer").a(IJ.a.UP));
      } else {
         this.y(
            new II(
                  LC.b(
                        "Progress: {0}",
                        var2.maxed
                           ? LC.b("Maxed")
                           : net.badlion.clientcommon.util.bv.ax(var2.currentExperience) + " / " + net.badlion.clientcommon.util.bv.ax(var2.requiredExperience)
                     )
                     + "\n"
                     + LC.b("Total XP: {0}", net.badlion.clientcommon.util.bv.ax(var2.totalExperience)),
                  "sba-profile-viewer"
               )
               .a(IJ.a.UP)
         );
      }
   }

   public Ig(aIR.o var1) {
      boolean var2 = var1.totalLevel == 500L;
      long var3 = var1.totalExperience;
      long var5 = var3 % 100L;
      float var7 = var2 ? 1.0F : (float)var5 / 100.0F;
      this.aG(var7);
      String var8 = LC.b("Total Experience: {0}", String.valueOf(var1.totalExperience));
      String var9 = LC.b("Progress: {0}", var2 ? LC.b("Maxed") : net.badlion.clientcommon.util.bv.ax(var5) + " / 100");
      this.d(new zu[]{new II(var8 + "\n\n" + var9, "sba-profile-viewer").a(IJ.a.UP)});
   }

   public Ig(aIR.a var1) {
      this.aG((float)var1.progress);
      this.y(
         new II(
               LC.b("Total Kills: {0}", net.badlion.clientcommon.util.bv.aJ(var1.totalKills))
                  + "\n"
                  + LC.b("Kills until next level: {0}", net.badlion.clientcommon.util.bv.aJ(var1.killsToNextLevel)),
               "sba-profile-viewer"
            )
            .a(IJ.a.UP)
      );
   }

   public Ig(double var1, double var3, double var5, boolean var7) {
      this.aG((float)var1);
      this.d(
         new zu[]{
            new II(
                  LC.b("Progress: {0}", var7 ? LC.b("Maxed") : net.badlion.clientcommon.util.bv.ax(var3) + " / " + net.badlion.clientcommon.util.bv.ax(var5)),
                  "sba-profile-viewer"
               )
               .a(IJ.a.UP)
         }
      );
   }

   public Ig(double var1, int var3, boolean var4) {
      this.aG((float)var1);
      this.d(new zu[]{new II(LC.b("Level: {0}", var4 ? LC.b("Maxed") : var3), "sba-profile-viewer").a(IJ.a.UP)});
   }
}
