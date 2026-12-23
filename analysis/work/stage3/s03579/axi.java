package net.badlion.a;
import mc.*;

public class axi extends net.badlion.a.axh {
   @aBP
   private final aCN category = new aCN(-1);
   @aBP
   private final aCN gameVersion = new aCN(-1);
   @aBP
   private final aCN dimension = new aCN(-1);
   @aBP
   private final aCN biome = new aCN(-1);
   private final transient net.badlion.clientcommon.util.bU clE = new net.badlion.clientcommon.util.bU(4);

   public axi() {
      super("Info", l.TOP_LEFT, 10, 10, 200, 80);
   }

   @Override
   protected void a(alo<?> var1) {
      var1.b(
         new Zj(LC.b("Speedrun Category"), this.category).eA(true),
         new Zj(LC.b("Game Version"), this.gameVersion).eA(true),
         new Zj(LC.b("Dimension"), this.dimension).eA(true),
         new Zj(LC.b("Biome"), this.biome).eA(true)
      );
   }

   @Override
   protected void eF(boolean var1) {
      int var2 = 0;
      int var3 = 2;
      int var4 = 0;
      Vt var5 = db.minecraft.UO();
      boolean var7 = this.blf().blc() != -1L;
      if (!this.blf().isRunning()) {
         String var6;
         if (var7) {
            var6 = WY.GREEN + "Speedrun Completed!";
         } else {
            var6 = WY.RED + "Speedrun Inactive";
         }

         this.b(this.clE.iC(var4++), 2.0F, var3, var6, aCN.afV);
         var2 = Math.max(var2, var5.cq(var6));
         var3 += 20;
      }

      if ((this.blf().isRunning() || var7) && (this.category.isEnabled() || var7)) {
         net.badlion.a.axe var8 = this.blf().bkY();
         boolean var9 = this.blf().bla().isTrue();
         String var14 = var8.toString();
         if (var8 == net.badlion.a.axe.ANY && var9) {
            var14 = var14 + " Glitchless";
         }

         this.b(this.clE.iC(var4++), 2.0F, var3, var14, this.category);
         var2 = Math.max(var2, var5.cq(var14));
         var3 += 20;
         if (var8 != net.badlion.a.axe.ANY) {
            var14 = this.blf().bkZ().getShortName() + (var9 ? "G" : "");
         } else {
            var14 = this.blf().bkZ().getName();
         }

         this.b(this.clE.iC(var4++), 2.0F, var3, var14, this.category);
         var2 = Math.max(var2, var5.cq(var14));
         var3 += 20;
      }

      if (this.gameVersion.isEnabled()) {
         String var16 = db.getInstance().fr().toFormattedString();
         this.b(this.clE.iC(var4++), 2.0F, var3, var16, this.gameVersion);
         var2 = Math.max(var2, var5.cq(var16));
         var3 += 20;
      }

      if (!var7) {
         if (this.dimension.isEnabled()) {
            String var17 = this.blg();
            this.b(this.clE.iC(var4++), 2.0F, var3, var17, this.dimension);
            var2 = Math.max(var2, var5.cq(var17));
            var3 += 20;
         }

         if (this.biome.isEnabled()) {
            String var18 = this.blh();
            this.b(this.clE.iC(var4++), 2.0F, var3, var18, this.biome);
            var2 = Math.max(var2, var5.cq(var18));
            var3 += 20;
         }
      }

      this.clC = var2 * 2 + 5;
      this.clD = var3;
   }

   private String blg() {
      UP var1 = db.minecraft.UP();
      switch (var1.kA().ani()) {
         case UNKNOWN:
            return "Dimension: " + WY.GRAY + "Unknown??";
         case NETHER:
            return "Dimension: " + WY.RED + "Nether";
         case END:
            return "Dimension: " + WY.DARK_PURPLE + "End";
         case OVERWORLD:
         default:
            return "Dimension: " + WY.GREEN + "Overworld";
      }
   }

   private String blh() {
      UP var1 = db.minecraft.UP();
      int var2 = (int)var1.lO();
      int var3 = (int)var1.lP();
      int var4 = (int)var1.lQ();
      String var5 = var1.kA().R(var2, var3, var4);
      String var6 = var1.kA().S(var2, var3, var4);
      WY var7 = net.badlion.clientcommon.util.A.mm(var6);
      if (var7 == null) {
         var7 = WY.GRAY;
      }

      return "Biome: " + var7 + var5;
   }

   @Override
   public void reset() {
      super.reset();
      this.category.setColor(-1);
      this.category.setEnabled(true);
      this.gameVersion.setColor(-1);
      this.gameVersion.setEnabled(true);
      this.dimension.setColor(-1);
      this.dimension.setEnabled(true);
      this.biome.setColor(-1);
      this.biome.setEnabled(true);
   }
}
