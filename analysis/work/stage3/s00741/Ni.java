package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class Ni {
   private static final Logger LOGGER = LogManager.getLogger(Ni.class);
   private final PN jN = new PN(9, 9);
   public boolean aAr;
   private int aAs;
   private int aAt;
   private final Map<Ni.b, Ni.a> aAu = new HashMap<>();
   private final boolean aAv = db.getInstance().fr().is1_17AndUp();

   public Ni() {
      for (Ni.b var4 : Ni.b.values()) {
         this.aAu.put(var4, new Ni.a(null));
      }
   }

   public void a(Ni.b var1) {
      if (this.Mm()) {
         if (this.aAs != this.jN.getTextureWidth() || this.aAt != this.jN.getTextureHeight()) {
            this.aAs = this.jN.getTextureWidth();
            this.aAt = this.jN.getTextureHeight();

            for (Ni.a var3 : this.aAu.values()) {
               var3.aql = true;
            }
         }

         this.aAu.get(var1).render();
      }
   }

   public void a(Ni.b var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11) {
      this.aAu.get(var1).a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public void a(Nl var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11) {
      this.aAu.get(Ni.b.GUI_INGAME_OVERLAY).a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public void a(Nl var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, true);
   }

   public boolean Mm() {
      if (!this.aAr && !db.getInstance().fr().is1_20_2AndUp()) {
         Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
         boolean var2 = aaW.aUy == aaW.c.HOTBAR && aaW.e(aaW.c.HOTBAR);
         return var1.getBetterframesConfig().getFpsBoost().booleanValue() && db.iW.aey() && !var2;
      } else {
         return false;
      }
   }

   public void a(String var1, int[] var2, int var3, int var4) {
      this.jN.b(var1, var2, var3, var4);
   }

   public void a(String var1, BufferedImage var2) {
      this.jN.b(var1, var2);
   }

   public boolean dj(String var1) {
      return this.jN.dv(var1) != null;
   }

   public void Qi() {
      this.jN.reset();
   }

   private class a {
      private List<Nl> aAw = new ArrayList<>();
      private List<Nl> aqk = new ArrayList<>();
      private int asO;
      private final net.badlion.clientcommon.util.bg aAx;
      private final net.badlion.clientcommon.util.aK aAy;
      private boolean aql = false;

      private a() {
         this.aAy = new net.badlion.clientcommon.util.aK(2048);
         this.aAy.flip();
         this.aAx = new net.badlion.clientcommon.util.bg(34962, 35048);
         if (Ni.this.aAv) {
            this.asO = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.asO);
            GL20.glEnableVertexAttribArray(0);
            GL20.glEnableVertexAttribArray(1);
            GL20.glEnableVertexAttribArray(2);
            this.aAx.aWD();
            GL20.glVertexAttribPointer(0, 3, 5126, false, 36, 0L);
            GL20.glVertexAttribPointer(1, 2, 5126, false, 36, 12L);
            GL20.glVertexAttribPointer(2, 4, 5126, false, 36, 20L);
            GL30.glBindVertexArray(db.iW.aeI());
         }
      }

      private void render() {
         if (this.aAw.size() != 0) {
            if (this.aql || !this.aqk.isEmpty()) {
               this.Qk();
               this.aql = false;
            }

            db.iW.adZ();
            db.iW.n(770, 771, 1, 0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            Ni.this.jN.Ti();
            if (Ni.this.aAv) {
               GL30.glBindVertexArray(this.asO);
               int var1 = this.aAw.size() * 6;
               Pair var2 = db.jh.dc(var1);
               GL15.glBindBuffer(34963, (Integer)var2.getA());
               Nk.Ql().bind();
               GL11.glDrawElements(4, var1, (Integer)var2.getB(), 0L);
               Nk.Ql().My();
               GL30.glBindVertexArray(db.iW.aeI());
            } else {
               this.aAx.aWD();
               GL11.glEnableClientState(32884);
               GL11.glEnableClientState(32886);
               GL11.glEnableClientState(32888);
               GL11.glVertexPointer(3, 5126, 36, 0L);
               GL11.glTexCoordPointer(2, 5126, 36, 12L);
               GL11.glColorPointer(4, 5126, 36, 20L);
               GL11.glDrawArrays(7, 0, this.aAw.size() * 4);
               GL11.glDisableClientState(32888);
               GL11.glDisableClientState(32886);
               GL11.glDisableClientState(32884);
               GL15.glBindBuffer(34962, db.iW.aeJ());
            }

            List var3 = this.aAw;
            List var4 = this.aqk;
            this.aqk = var3;
            var4.clear();
            this.aAw = var4;
         }
      }

      private void Qk() {
         this.aAy.clear();

         for (Nl var2 : this.aAw) {
            var2.aB(Ni.this.jN.getTextureWidth(), Ni.this.jN.getTextureHeight());
            this.aAy.d(var2.Qp());
         }

         this.aAy.flip();
         this.aAx.d(this.aAy.bBz());
         this.aAx.restore();
      }

      private void a(String var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
         PM var11 = Ni.this.jN.dv(var1);
         if (var11 != null) {
            Nl var12 = new Nl(null, var1, false);
            var12.a(var11);
            var12.a(var2, var3, 0, var4, var5, var6, var7, var8, var9, var10);
            this.aAw.add(var12);
            this.aql = true;
         }
      }

      private void a(Nl var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11) {
         WJ var12 = var1.Qo();
         String var13 = "/assets/" + var12.ait() + "/" + var12.ais();

         try {
            PM var14 = Ni.this.jN.dv(var13);
            if (var14 != null && (var1.Qq() == null || !var1.Qq().equals(var14))) {
               var1.a(var14);
               var1.a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
               this.aAw.add(var1);
               this.aql = true;
               return;
            }

            if (var14 == null) {
               WI var25 = db.minecraft.UN().o(var12);
               if (var25 == null) {
                  Ni.LOGGER.error("Error loading quad texture {}", var12);
                  return;
               }

               InputStream var16 = var25.getInputStream();

               try {
                  BufferedImage var17 = ImageIO.read(var16);
                  if (var17 != null) {
                     var14 = Ni.this.jN.b(var13, var17);
                     var1.a(var14);
                     var1.a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
                     this.aAw.add(var1);
                     this.aql = true;
                  }
               } finally {
                  IOUtils.closeQuietly(var16);
               }

               return;
            }
         } catch (Exception var22) {
            Ni.LOGGER.info("Error loading quad texture... {}", var22.getMessage());
            Ni.LOGGER.catching(var22);
            return;
         }

         this.aAw.add(var1);
         boolean var23 = var1.a(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         if (var23) {
            this.aql = true;
         }

         boolean var15 = this.aqk.remove(var1);
         if (!var15) {
            this.aql = true;
         }
      }
   }

   public static enum b {
      GUI_INGAME_OVERLAY,
      CONTAINER;
   }
}
