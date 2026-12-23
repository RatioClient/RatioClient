package net.badlion.clientcommon.emotes.emotes.anime;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector3d;

@aBP
public class CaptureEmote extends PropEmote {
   private transient boolean spawnedPig = false;
   private transient UI pig;

   public CaptureEmote() {
      this.props(new String[]{"prop_pokeball"});
   }

   @Override
   public void startAnimation(eH var1) {
      UI var2 = var1.cF();
      Vector3d var3 = var2.WJ().normalize(new Vector3d());
      var3 = var3.add(var3.x() * 2.0, 0.0, var3.z() * 2.0, new Vector3d());
      this.spawnPig((float)(var2.lO() + var3.x()), (float)var2.lP(), (float)(var2.lQ() + var3.z()));
      super.startAnimation(var1);
   }

   @Override
   public void stopAnimation(eH var1) {
      this.despawnPig();
      super.stopAnimation(var1);
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 22) {
         for (int var5 = 0; var5 < 3; var5++) {
            var1.a(aOk.SMOKE, Math.random() + this.pig.lO() - 0.5, Math.random() + this.pig.lP() - 0.5, Math.random() + this.pig.lQ() - 0.5, 0.0, 0.0, 0.0);
         }

         this.despawnPig();
      }
   }

   private void spawnPig(float var1, float var2, float var3) {
      if (!this.spawnedPig) {
         this.pig = db.minecraft.kA().z(var1, var2, var3);
         this.spawnedPig = true;
      }
   }

   private void despawnPig() {
      if (this.spawnedPig) {
         db.minecraft.kA().m(this.pig);
         this.spawnedPig = false;
      }
   }
}
