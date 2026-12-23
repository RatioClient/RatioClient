package net.badlion.a;
import mc.*;

import java.util.function.Consumer;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class Mb {
   private static Mb atW;
   private boolean atX = false;
   private boolean atY = false;
   public static Consumer<Integer> atZ;

   public void setup() {
      if (!this.atX) {
         this.atX = true;
         WJ var1 = db.jd.dY("minecraft:textures/atlas/blocks.png");
         db.iW.cw(db.minecraft.UM().b(var1, false));
         int var2 = this.Na();
         GL11.glTexParameteri(3553, 33082, var2);
      }
   }

   public void MY() {
      this.atX = false;
   }

   public void MZ() {
      MutableInt var1 = db.getInstance().fu().gP();
      if (var1.getValue() == -1) {
         var1.setValue(db.minecraft.getGameSettings().ahN());
      }

      int var2 = this.Na();
      if (db.minecraft.getGameSettings().ahN() < var2) {
         this.atY = true;
         db.minecraft.getGameSettings().dE(var2);
         this.atY = false;
         if (!db.getInstance().fr().is1_16AndUp()) {
            atZ.accept(Math.max(var1.getValue(), var2));
         } else {
            db.minecraft.Vh();
         }
      } else if (var2 < db.minecraft.getGameSettings().ahN() && var1.getValue() < db.minecraft.getGameSettings().ahN()) {
         this.atY = true;
         db.minecraft.getGameSettings().dE(Math.max(var1.getValue(), var2));
         this.atY = false;
         if (!db.getInstance().fr().is1_16AndUp()) {
            atZ.accept(Math.max(var1.getValue(), var2));
         } else {
            db.minecraft.Vh();
         }
      }

      this.atX = false;
   }

   public void bG(int var1) {
      if (!this.atY) {
         MutableInt var2 = db.getInstance().fu().gP();
         var2.setValue(var1);
         Yl var3 = db.getInstance().getActiveModProfile();
         if (var3 != null && var2.getValue() < this.Na()) {
            var3.getBetterframesConfig().getMinLod().setValue(var2.getValue());
         }
      }
   }

   public int Na() {
      int var1 = 0;
      Yl var2 = db.getInstance().getActiveModProfile();
      if (var2 != null) {
         double var3 = var2.getBetterframesConfig().getMinLod().getValue();
         var1 = XG.O((int)var3, 0, 4);
      }

      return var1;
   }

   public static Mb Nb() {
      if (atW == null) {
         atW = new Mb();
      }

      return atW;
   }
}
