package net.badlion.clientcommon.util;
import mc.*;

import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;

public final class I {
   public final H<Vector2f> cDG = new J(this);
   public final H<Vector2i> cDH = new K(this);
   public final H<Vector3f> cDI = new L(this);
   public final H<Vector3i> cDJ = new M(this);
   public final H<Vector3d> cDK = new N(this);
   public final H<Vector4f> cDL = new O(this);
   public final H<Quaternionf> cDM = new P(this);
   public final H<AxisAngle4f> cDN = new Q(this);
   public final H<Matrix4f> cDO = new R(this);

   public void reset() {
      this.cDG.reset();
      this.cDH.reset();
      this.cDI.reset();
      this.cDJ.reset();
      this.cDK.reset();
      this.cDL.reset();
      this.cDM.reset();
      this.cDN.reset();
      this.cDO.reset();
   }
}
