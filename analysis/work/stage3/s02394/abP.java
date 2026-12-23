package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

@aBX(
   bpW = "3.11.1"
)
public class abP extends Ys implements Yt {
   private static final Logger LOGGER = LogManager.getLogger(abP.class);
   private static final Map<UUID, abP.b> aUZ = new ConcurrentHashMap<>();
   private static final List<abP.b> aqj = new ArrayList<>();
   private static final Map<UUID, Long> aVa = new ConcurrentHashMap<>();
   private static final Map<UUID, Long> aVb = new ConcurrentHashMap<>();
   @aBP
   @aBX(
      bpW = "3.11.1"
   )
   private final MutableDouble iconSize = new MutableDouble(1.0);
   @aBP
   @aBX(
      bpW = "3.11.1"
   )
   private final MutableBoolean hideWhenNear = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.11.1"
   )
   private final MutableBoolean showDistance = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.11.1"
   )
   private final MutableBoolean showFadeAnimation = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.11.1"
   )
   private final MutableDouble animationFadeSpeedSeconds = new MutableDouble(0.5);
   private transient String textureKey;
   private transient Yc aVc = null;
   private final transient Function<aHF, Float> aVd = new abQ(this);
   private final transient Runnable aVe = () -> {
      for (abP.b var2 : aqj) {
         Vw var3 = db.minecraft.getRenderManager();
         int var4 = (int)(255.0F * var2.getOpacity()) + 10;
         if (var4 > 50) {
            aBS var5 = db.getInstance().fr();
            UP var6 = this.r(var2.ase());
            var4 = Math.min(var4, 255);
            int var7 = net.badlion.clientcommon.util.W.S(var4, 255, 255, 255);
            double var8 = this.a(var2);
            String var10 = (int)var8 + "M";
            int var11 = db.minecraft.UO().cq(var10);
            int var12 = var11 / 2;
            double var13 = var2.getX() - var3.acs();
            double var15 = var2.getY() - var3.act() - 3.0;
            double var17 = var2.lg() - var3.acu();
            double var19 = 0.5 + aEI.a(var15, var5, var6);
            db.iW.aes();
            aEI.a(var13, var6 == null ? 0.0 : var19, var17, var5);
            db.minecraft.UO().dD(true);
            db.minecraft.UO().a(var10, (float)(-var12), var6 == null ? -2.0F : 0.0F, var7, true, 0);
            db.minecraft.UO().dD(false);
            db.iW.aea();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aet();
         }
      }
   };

   public abP() {
      super(LC.cW("Team Marker"), LC.cW("See where your BLC Party teammates are."), false);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
   }

   @Override
   public void reset() {
      super.reset();
      this.iconSize.setValue(1.0);
      this.hideWhenNear.setValue(true);
      this.showDistance.setValue(true);
      this.showFadeAnimation.setValue(true);
      this.animationFadeSpeedSeconds.setValue(0.5);
      this.refreshSettingsPage();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(
         new Zl(LC.b("Icon Size"), this.iconSize, 0.5F, 2.0F, 0.1F),
         new Zh(LC.b("Hide when in sight"), this.hideWhenNear),
         new Zh(LC.b("Show distance above team markers"), this.showDistance),
         new Zh(LC.b("Show marker fading animation"), this.showFadeAnimation, var1x -> this.refreshSettingsPage())
      );
      if (this.showFadeAnimation.booleanValue()) {
         var4.a(new Zl(LC.b("Fading animation speed (seconds)"), this.animationFadeSpeedSeconds, 0.25F, 1.0F, 0.05F));
      }

      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_RENDER) {
         synchronized (aUZ) {
            for (abP.b var4 : aUZ.values()) {
               var4.setOpacity(this.s(var4.ase()));
               UP var5 = this.r(var4.ase());
               if (var5 == null || this.hideWhenNear.booleanValue() && this.h(var5)) {
                  aqj.remove(var4);
               }
            }

            aHE.a(aqj, false, 1.0F, this.aVd, this.showDistance.booleanValue() ? this.aVe : null);
            aqj.clear();
         }
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_RENDER_LAST) {
         synchronized (aUZ) {
            for (abP.b var13 : aUZ.values()) {
               if (!var13.asf()) {
                  Long var14 = aVb.get(var13.ase());
                  if (var14 == null) {
                     aVb.put(var13.ase(), System.currentTimeMillis());
                  } else if (var14 == -1L) {
                     continue;
                  }
               }

               aqj.add(var13);
            }
         }
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.SERVER_DISCONNECT) {
         this.aqV();
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.TICK_EVENT) {
         Yc var11 = db.minecraft.kA();
         if (this.aVc != var11) {
            this.aqV();
            this.aVc = var11;
         }
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.WORLD_SWITCH) {
         asd();
      }
   }

   private UP r(UUID var1) {
      for (UP var3 : db.minecraft.kA().ang()) {
         if (var3.WI().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private boolean h(UP var1) {
      UP var2 = db.minecraft.UP();
      Xw var3 = db.minecraft
         .kA()
         .a(new Vector3d(var2.lO(), var2.lP() + var2.getHeight() * 0.85F, var2.lQ()), new Vector3d(var1.lO(), var1.lP() + var1.getHeight() * 0.85F, var1.lQ()));
      return var3 == null || var3.ajU() != Xw.a.BLOCK;
   }

   public void a(UUID var1, double var2, double var4, double var6) {
      synchronized (aUZ) {
         abP.b var9 = aUZ.get(var1);
         if (var9 != null) {
            aBS var10 = db.getInstance().fr();
            UP var11 = this.r(var1);
            double var12 = aEI.a(var4, var10, var11);
            var9.G(var2, var12, var6);
         }
      }
   }

   public void a(UUID var1, String var2, aHW var3) {
      if (!var1.equals(Launch.BADLION_UUID)) {
         synchronized (aUZ) {
            abP.a var5;
            try {
               var5 = (abP.a)db.iR.fromJson(var2, abP.a.class);
            } catch (Exception var9) {
               LOGGER.info("Party member version mismatch!");
               LOGGER.catching(var9);
               return;
            }

            var1 = var5.aVg;
            abP.b var6 = aUZ.get(var1);
            Vector3d var7 = var5.aVh;
            if (var6 == null) {
               aUZ.put(var1, new abP.b(var1, var7, new net.badlion.clientcommon.util.U(var3.getColor())));
               aVa.put(var1, System.currentTimeMillis());
            } else {
               var6.b(var7);
            }
         }
      }
   }

   public static void asd() {
      UP var0 = db.minecraft.UP();
      if (var0 != null) {
         OG var1 = db.getInstance().fl();
         Vector3d var2 = var0.Zm();
         var2.add(0.0, 2.5, 0.0);
         abP.a var3 = new abP.a(var0.WI(), var2);
         var1.Rx().a(var1.Rv(), new aHY("team-marker-position", db.iR.toJson(var3)));
      }
   }

   @Override
   public void h(JsonObject var1) {
      JsonElement var2 = var1.get("locations");
      if (var2 != null) {
         List var3 = (List)db.iR.fromJson(var2, new abR(this).getType());
         synchronized (aUZ) {
            aUZ.clear();

            for (net.badlion.clientcommon.util.bm.b var6 : var3) {
               aUZ.put(var6.getUuid(), new abP.b(var6.getUuid(), var6.getX(), var6.getY(), var6.lg(), new net.badlion.clientcommon.util.U(var6.getColor())));
               aVa.put(var6.getUuid(), System.currentTimeMillis());
            }
         }
      }
   }

   @Override
   public void anD() {
      this.aqV();
   }

   private void aqV() {
      synchronized (aUZ) {
         aUZ.clear();
         aqj.clear();
         aVa.clear();
         aVb.clear();
      }
   }

   private double a(abP.b var1) {
      Vw var2 = db.minecraft.getRenderManager();
      double var3 = var1.getX() - var2.acs();
      double var5 = var1.getY() - var2.act();
      double var7 = var1.lg() - var2.acu();
      return Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
   }

   private double b(abP.b var1) {
      UP var2 = this.r(var1.ase());
      if (var2 == null) {
         return 0.0;
      } else {
         aBS var3 = db.getInstance().fr();
         Wx var4 = var2.YV().dr(2);
         if (var4 != null) {
            double var5;
            if (var3.is1_14AndUp()) {
               var5 = db.minecraft.getRenderManager().g(var2);
            } else {
               var5 = var2.f(db.minecraft.Vj());
            }

            if (var5 < 100.0) {
               return 0.27;
            }
         }

         return 0.0;
      }
   }

   public float s(UUID var1) {
      float var2 = 1.0F;
      long var3 = (long)(this.animationFadeSpeedSeconds.doubleValue() * 1000.0);
      boolean var5 = true;
      Long var6 = aVb.get(var1);
      if (var6 != null) {
         var5 = false;
         if (var6 == -1L) {
            var2 = 0.0F;
         }
      } else {
         var6 = aVa.get(var1);
         if (var6 == null || var6 > var3) {
            aVa.remove(var1);
            return var2;
         }
      }

      if (!this.showFadeAnimation.booleanValue()) {
         return !var5 ? 0.0F : var2;
      } else {
         long var7 = System.currentTimeMillis();
         long var9 = var7 - var6;
         if (var9 < var3) {
            var2 = (float)var9 / (float)var3;
            if (!var5) {
               var2 = 1.0F - var2;
            }
         } else if (!var5) {
            aVb.remove(var1);
            aUZ.remove(var1);
         }

         return var2;
      }
   }

   private static class a {
      public final UUID aVg;
      public final Vector3d aVh;

      public a(UUID var1, Vector3d var2) {
         this.aVg = var1;
         this.aVh = var2;
      }
   }

   private class b extends aHF {
      private final UUID aVi;
      private long tL = System.currentTimeMillis();
      private float opacity = 1.0F;

      public b(UUID var2, Vector3d var3, net.badlion.clientcommon.util.U var4) {
         this(var2, var3.x, var3.y, var3.z, var4);
      }

      public b(UUID var2, double var3, double var5, double var7, net.badlion.clientcommon.util.U var9) {
         super(var3, var5, var7, var9);
         this.aVi = var2;
      }

      public UUID ase() {
         return this.aVi;
      }

      @Override
      public void cM(float var1) {
         super.cM(this.opacity);
      }

      @Override
      public String getTexture() {
         if (abP.this.textureKey == null) {
            abP.this.textureKey = db.jl.ad("team-view-icon", "blc/textures/mod/marker/teammate.png");
         }

         return abP.this.textureKey;
      }

      @Override
      public void b(Vector3d var1) {
         super.b(var1);
         this.tL = System.currentTimeMillis();
      }

      @Override
      public void G(double var1, double var3, double var5) {
         super.G(var1, var3, var5);
         this.tL = System.currentTimeMillis();
      }

      public boolean asf() {
         return System.currentTimeMillis() - this.tL < 5000L;
      }

      public void setOpacity(float var1) {
         this.opacity = var1;
      }

      public float getOpacity() {
         return this.opacity;
      }
   }
}
