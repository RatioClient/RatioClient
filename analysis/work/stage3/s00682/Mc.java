package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class Mc {
   private OP dS;
   private final FloatBuffer aua = Ny.createDirectFloatBuffer(16);
   private final LU aub = new LW();
   private Boolean auc = null;
   private Boolean aud = null;
   private Mc.a aue = null;
   public static boolean enabled = true;
   private boolean atO;
   private int auf;
   private float atQ;
   private float atR = 0.0F;
   private float atS = 0.0F;
   private float aug;
   private float auh;
   private float aui;
   private float auj;

   public Mc() {
      this.Nc();
   }

   public void Nc() {
      this.aue = this.Nh();
      if (this.dS == null) {
         if (!db.iW.aeD()) {
            this.dS = null;
         } else {
            this.dS = new OP(LV.getVertexShader(), LV.MW(), false);
            if (this.dS.getProgram() != -1) {
               this.dS.enable();
               this.dS.dp("projectionMatrix");
               this.dS.dp("modelViewMatrix");
               this.dS.dp("defaultSampler");
               this.dS.dp("lightmapSampler");
               this.dS.dp("fogStart");
               this.dS.dp("fogEnd");
               this.dS.dp("fogColor");
               this.dS.dp("fogType");
               this.dS.dp("fogDensity");
               this.dS.dp("bedColor");
               this.dS.dp("override");
               this.dS.dp("skip");
               this.dS.dp("uv");
               GL20.glUniform1i(this.dS.dq("defaultSampler"), 0);
               GL20.glUniform1i(this.dS.dq("lightmapSampler"), 1);
               this.dS.disable();
            }
         }
      }
   }

   public void dispose() {
      LW var1 = (LW)this.aub;
      var1.MT();
      OP var2 = var1.getShaderProgram();
      if (var2 != null) {
         var2.disable();
         var2.delete();
      }

      if (this.dS != null) {
         this.dS.disable();
         this.dS.delete();
      }
   }

   public void a(MutableInt var1, Matrix4f var2) {
      ((Buffer)this.aua).position(0);
      db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, var2.get(this.aua));
      if (var1.intValue() == -1) {
         var1.setValue(GL30.glGenVertexArrays());
         GL30.glBindVertexArray(var1.intValue());
         this.MX();
      } else {
         GL30.glBindVertexArray(var1.intValue());
      }
   }

   public void MX() {
      byte var1 = 20;
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 4, 5122, false, var1, 0L);
      GL20.glEnableVertexAttribArray(1);
      GL20.glVertexAttribPointer(1, 4, 5121, true, var1, 8L);
      GL20.glEnableVertexAttribArray(2);
      GL20.glVertexAttribPointer(2, 2, 5123, true, var1, 12L);
      GL20.glEnableVertexAttribArray(3);
      GL20.glVertexAttribPointer(3, 4, 5121, true, var1, 16L);
   }

   public void Nd() {
      GL30.glBindVertexArray(db.iW.aeI());
      db.getInstance().fS().RD();
   }

   public boolean Ne() {
      if (db.getInstance().fr().is1_21_5AndUp()) {
         return false;
      } else if (awE.bkL()) {
         return false;
      } else {
         return (this.dS != null || db.getInstance().fr().is1_18AndUp()) && db.minecraft.getGameSettings().ahu() && enabled
            ? db.getInstance().getWrapper().getActiveModProfile() != null
               && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().booleanValue()
               && !this.aue.Nj()
            : false;
      }
   }

   public List<String> Nf() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().booleanValue()) {
         return null;
      } else if (db.getInstance().fr().is1_12AndUp() && !db.getInstance().fr().is1_18AndUp()) {
         return null;
      } else {
         ArrayList var1 = new ArrayList();
         boolean var2 = db.iW.aeD();
         if (!db.minecraft.getGameSettings().ahu()) {
            var1.add(LC.b("VBOs must be enabled"));
         }

         if (!var2) {
            var1.add(LC.b("Computer does not support OpenGL 3.3"));
         }

         if (!db.getInstance().fr().is1_18AndUp() && var2 && this.dS == null) {
            var1.add(LC.b("Failed to compile shader"));
         }

         Mc.a var3 = this.aue;
         if (var3.isRenderRegions) {
            var1.add(LC.b("Render Regions is active"));
         }

         if (var3.auk) {
            var1.add(LC.b("Shaders is active"));
         }

         if (var3.aul) {
            var1.add(LC.b("Antialiasing is active"));
         }

         if (var3.aum) {
            var1.add(LC.b("Anisotropic Filtering is active"));
         }

         return var1;
      }
   }

   public void Ng() {
      net.badlion.clientcommon.util.az var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization();
      if (this.auc == null) {
         this.auc = var1.booleanValue();
      } else {
         boolean var2 = false;
         if (!this.auc.equals(var1.booleanValue())) {
            this.auc = var1.booleanValue();
            var2 = true;
         }

         Mc.a var3 = this.Nh();
         if (!this.aue.equals(var3)) {
            this.aue = var3;
            var2 = true;
         }

         if (this.Ni() != null && this.Ni() instanceof LW) {
            if (this.aud == null) {
               this.aud = true;
            } else if (!this.aud) {
               this.aud = true;
               var2 = true;
            }
         }

         if (var2) {
            db.minecraft.Vg();
         }
      }
   }

   private Mc.a Nh() {
      return new Mc.a(WF.aid(), WF.aif(), WF.aie(), WF.aih());
   }

   public LU Ni() {
      return this.aub;
   }

   public static class a {
      boolean isRenderRegions;
      boolean auk;
      boolean aul;
      boolean aum;

      public a(boolean var1, boolean var2, boolean var3, boolean var4) {
         this.isRenderRegions = var1;
         this.auk = var2;
         this.aul = var3;
         this.aum = var4;
      }

      public boolean Nj() {
         return this.isRenderRegions || this.auk || this.aul || this.aum;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Mc.a)) {
            return false;
         } else {
            Mc.a var2 = (Mc.a)var1;
            if (this.isRenderRegions != var2.isRenderRegions) {
               return false;
            } else if (this.auk != var2.auk) {
               return false;
            } else {
               return this.aul != var2.aul ? false : this.aum == var2.aum;
            }
         }
      }
   }
}
