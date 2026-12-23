package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.XG;
import net.badlion.a.ahS;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public enum a {
   EASE(0.25F, 0.1F, 0.25F, 1.0F, LC.cW("Ease")),
   LINEAR(0.0F, 0.0F, 1.0F, 1.0F, LC.cW("Linear")),
   EASE_IN(0.42F, 0.0F, 1.0F, 1.0F, LC.cW("Ease in")),
   EASE_OUT(0.0F, 0.0F, 0.58F, 1.0F, LC.cW("Ease out")),
   EASE_IN_OUT(0.42F, 0.0F, 0.58F, 1.0F, LC.cW("Ease in out"));

   private static final Vector3dc p0 = new Vector3d(0.0, 0.0, 0.0);
   private static final Vector3dc p3 = new Vector3d(1.0, 1.0, 0.0);
   private final Vector3dc p1;
   private final Vector3dc p2;
   private final String name;

   private a(float var3, float var4, float var5, float var6, String var7) {
      this.p1 = new Vector3d(var3, var4, 0.0);
      this.p2 = new Vector3d(var5, var6, 0.0);
      this.name = var7;
   }

   public float compute(float var1) {
      return XG.v((float)ahS.a(p0, this.p1, this.p2, p3, var1).y(), 0.0F, 1.0F);
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
