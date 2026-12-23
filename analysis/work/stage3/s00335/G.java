package net.badlion.a;
import mc.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.main.Launch;
import org.lwjgl.opengl.GL11;

@aBO
public class G {
   private static Method dj;
   private static Method dk;
   private static Boolean dl;
   private static Map<String, boq> dm = new HashMap<>();

   public static boolean hasLegacyHeartAnimation() {
      net.badlion.clientcommon.mods.render.f var0 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      return var0.isEnabled() && var0.bcK().isTrue();
   }

   public static boolean hasLegacyBlockAnimation() {
      net.badlion.clientcommon.mods.render.f var0 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      return var0.isEnabled() && var0.bcG().isTrue();
   }

   public static boolean hasLegacyDamageAnimation() {
      net.badlion.clientcommon.mods.render.f var0 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      return var0.isEnabled() && var0.bcI().isTrue();
   }

   public static void renderItemModelForEntity(zx var0, pr var1, bgr.b var2, bjh var3) {
      if (var1 instanceof wn) {
         aEq.uuid = var1.aK();
      }

      if (var0 != null && var1 != null) {
         boq var4 = var3.a().a(var0);
         if (var1 instanceof wn) {
            wn var5 = (wn)var1;
            zw var6 = var0.b();
            bov var7 = null;
            String var8 = null;
            if (var6 == zy.aR) {
               if (var5.bG == null) {
                  var8 = "fishing_rod";
               } else {
                  var8 = "fishing_rod_cast";
               }

               var7 = new bov(var8, "inventory");
            } else if (var6 == zy.f && var5.bS()) {
               int var9 = var0.l() - var5.bR();
               if (var9 >= 18) {
                  var8 = "bow_pulling_2";
                  var7 = new bov(var8, "inventory");
               } else if (var9 > 13) {
                  var8 = "bow_pulling_1";
                  var7 = new bov(var8, "inventory");
               } else if (var9 >= 0) {
                  var8 = "bow_pulling_0";
                  var7 = new bov(var8, "inventory");
               }
            }

            if (var7 != null) {
               var4 = var3.a().a().a(var7);
               var3.modelLocation = var7;
            }

            if (var8 != null && Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()) {
               boolean var16 = Wrapper.getInstance().getActiveModProfile().getAnimations().bcH().isTrue();
               boolean var10 = Wrapper.getInstance().getActiveModProfile().getAnimations().bcR().isTrue();
               boolean var11 = Launch.OPTIFINE_LOADED;
               String var12 = var8;
               switch (var8) {
                  case "fishing_rod":
                     if (var2 == bgr.b.c) {
                        var8 = var10 ? (var11 ? "7_opti_fishing_rod" : "7_fishing_rod") : var8;
                     }
                     break;
                  case "fishing_rod_cast":
                     if (var2 == bgr.b.c) {
                        var8 = var10 ? (var11 ? "7_opti_fishing_rod_cast" : "7_fishing_rod_cast") : var8;
                     }
                     break;
                  case "bow_pulling_2":
                     var8 = var16 ? (var11 ? "7_opti_bow_pulling_2" : "7_bow_pulling_2") : var8;
                     break;
                  case "bow_pulling_1":
                     var8 = var16 ? (var11 ? "7_opti_bow_pulling_1" : "7_bow_pulling_1") : var8;
                     break;
                  case "bow_pulling_0":
                     var8 = var16 ? (var11 ? "7_opti_bow_pulling_0" : "7_bow_pulling_0") : var8;
               }

               if (!var8.equalsIgnoreCase(var12)) {
                  var7 = new bov(var8, "inventory");
                  var4 = var3.a().a().a(var7);
               }
            }

            boolean var17 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
               && Wrapper.getInstance().getActiveModProfile().getAnimations().bcG().isTrue();
            boolean var18 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
               && Wrapper.getInstance().getActiveModProfile().getAnimations().bcL().isTrue();
            if (var2 == bgr.b.c) {
               if (var17 && var6 != null && var0.m() == aba.d && ((wn)var1).bR() > 0) {
                  db.iW.s(0.0F, 0.0F, 0.0035F);
               }

               if (var6 == zy.aR
                  && Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
                  && Wrapper.getInstance().getActiveModProfile().getAnimations().bcR().isTrue()) {
                  bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
               }
            } else if (var2 == bgr.b.b) {
               if (var17 && var6 != null && var0.m() == aba.d && ((wn)var1).bR() > 0) {
                  db.iW.A(-35.0F, 0.0F, 1.0F, 0.0F);
                  db.iW.A(-15.0F, 1.0F, 0.0F, 0.0F);
                  db.iW.A(-60.0F, 0.0F, 0.0F, 1.0F);
               } else if (var18) {
                  if (var6 != null && var6.w_()) {
                     db.iW.s(-0.01F, 0.0F, 0.098F);
                     db.iW.A(-15.0F, 1.0F, 0.0F, 0.0F);
                     db.iW.A(5.0F, 0.0F, 0.0F, 1.0F);
                  } else {
                     db.iW.z(0.0, 0.04F, 0.0);
                     db.iW.A(-14.0F, 1.0F, 0.0F, 0.0F);
                     db.iW.A(8.0F, 0.0F, 0.0F, 1.0F);
                     db.iW.A(-14.0F, 0.0F, 1.0F, 0.0F);
                  }
               }
            }
         }

         var3.a(var0, var4, var2);
         var3.modelLocation = null;
      }
   }

   public static void resetCustomItems() {
      dl = null;
      dm.clear();
   }

   private static boolean isCustomItems() {
      if (!Launch.OPTIFINE_LOADED) {
         return false;
      } else if (dl != null) {
         return dl;
      } else {
         try {
            if (dj == null) {
               Class var0;
               try {
                  var0 = Class.forName("Config");
               } catch (ClassNotFoundException var2) {
                  var0 = Class.forName("net.optifine.Config");
               }

               dj = var0.getDeclaredMethod("isCustomItems");
            }

            dl = (Boolean)dj.invoke(null);
            return dl;
         } catch (IllegalAccessException | NoSuchMethodException | ClassNotFoundException | InvocationTargetException var3) {
            var3.printStackTrace();
            return false;
         }
      }
   }

   private static boq getCustomItemModel(zx var0, boq var1, bov var2, String var3) {
      boq var4 = dm.get(var3);
      if (var4 != null) {
         return var4;
      } else {
         try {
            if (dk == null) {
               Class var5 = Class.forName("net.optifine.CustomItems");
               dk = var5.getDeclaredMethod("getCustomItemModel", zx.class, boq.class, jy.class, boolean.class);
            }

            boq var7 = (boq)dk.invoke(null, var0, var1, var2, true);
            var7 = var7 != null ? var7 : var1;
            dm.put(var3, var7);
            return var7;
         } catch (IllegalAccessException | NoSuchMethodException | ClassNotFoundException | InvocationTargetException var6) {
            var6.printStackTrace();
            return null;
         }
      }
   }

   public static void doFirstPersonTransformations(zx var0, float var1, float var2) {
      boolean var3 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcL().isTrue();
      boolean var4 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcQ().isTrue();
      float var5 = 0.6F;
      if (var4) {
         var5 = 0.65F;
      }

      if (var3) {
         UP var6 = db.minecraft.UP();
         if (var6 != null) {
            Vg var7 = var6.YE();
            if (!var7.isEmpty()) {
               Ve var8 = var7.kC();
               boolean var9 = var8 != null && var8.aac();
               if (var9) {
                  db.iW.s(0.172F, 0.0F, -0.163F);
               }
            }
         }

         db.iW.s(-0.0135F, -0.01F, -0.01300003F);
         db.iW.s(0.561F, -0.5187F, -0.72F);
         db.iW.A(50.0F, 0.0F, 1.0F, 0.0F);
         db.iW.s(0.0F, var1 * -var5, 0.0F);
      } else {
         db.iW.s(0.56F, -0.52F, -0.72F);
         db.iW.s(0.0F, var1 * -0.6F, 0.0F);
         db.iW.A(45.0F, 0.0F, 1.0F, 0.0F);
      }

      boolean var10 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcS().isTrue();
      if (var10) {
         GL11.glEnable(32826);
         if (var2 < 0.0F) {
            var2 = 0.0F;
         } else if (var2 > 1.0) {
            var2 = 1.0F;
         }

         float var11 = ns.a(var2 * var2 * (float) Math.PI);
         float var13 = ns.a(ns.c(var2) * (float) Math.PI);
         GL11.glTranslatef(0.045F * var13, -0.0042F * var13, -0.04F * var13);
         GL11.glRotatef(2.71F * var13, 1.0F, 0.0F, 0.0F);
         GL11.glRotatef(-4.28F * var13, 0.0F, 1.0F, 0.0F);
         GL11.glRotatef(-5.71F * var13, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(-var11 * 20.0F, 0.0F, 1.0F, 0.0F);
         GL11.glRotatef(-var13 * 20.0F, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(-var13 * 80.0F, 1.0F, 0.0F, 0.0F);
      } else {
         float var12 = ns.a(var2 * var2 * (float) Math.PI);
         float var14 = ns.a(ns.c(var2) * (float) Math.PI);
         bfl.b(var12 * -20.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(var14 * -20.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(var14 * -80.0F, 1.0F, 0.0F, 0.0F);
      }

      bfl.a(0.4F, 0.4F, 0.4F);
   }

   public static void doBlockTransformations() {
      boolean var0 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcG().isTrue();
      if (var0) {
         db.iW.s(-0.45F, 0.35F, -0.03F);
         db.iW.A(25.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(-80.0F, 1.0F, 0.0F, 0.0F);
         db.iW.A(65.0F, 0.0F, 1.0F, 0.0F);
      } else {
         db.iW.s(-0.5F, 0.3F, 0.0F);
         db.iW.A(30.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(-80.0F, 1.0F, 0.0F, 0.0F);
         db.iW.A(60.0F, 0.0F, 1.0F, 0.0F);
      }
   }

   public static void doEatTransformations() {
      boolean var0 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcJ().isTrue();
      if (var0) {
         db.iW.s(0.08F, -0.05F, 0.03F);
      }
   }

   public static boolean doBowTransformation(float var0) {
      if (Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcH().isTrue()
         )
       {
         db.iW.A(-18.0F, 0.0F, 0.0F, 1.0F);
         db.iW.A(-12.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(-8.0F, 1.0F, 0.0F, 0.0F);
         db.iW.s(-0.9F, 0.2F, 0.0F);
         float var1 = var0 / 20.0F;
         var1 = (var1 * var1 + var1 * 2.0F) / 3.0F;
         if (var1 > 1.0F) {
            var1 = 1.0F;
         }

         if (var1 > 0.1F) {
            db.iW.s(0.0F, ns.a((var0 - 0.1F) * 1.3F) * 0.01F * (var1 - 0.1F), 0.0F);
         }

         db.iW.s(0.0F, 0.0F, var1 * 0.1F);
         db.iW.A(-335.0F, 0.0F, 0.0F, 1.0F);
         db.iW.A(-50.0F, 0.0F, 1.0F, 0.0F);
         db.iW.s(0.0F, 0.5F, 0.0F);
         float var2 = 1.0F + var1 * 0.2F;
         db.iW.r(1.0F, 1.0F, var2);
         db.iW.s(0.0F, -0.5F, 0.0F);
         db.iW.A(50.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(335.0F, 0.0F, 0.0F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   public static void doItemSwingTransformations(float var0) {
      abh var1 = db.getInstance().getActiveModProfile().getItemSize();
      float var2 = var1.aqt();
      boolean var3 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcS().isTrue();
      if (var3) {
         float var4 = ns.a(var0 * (float) Math.PI);
         float var5 = ns.a(ns.c(var0) * (float) Math.PI);
         float var6 = -var5 * 0.4F / 0.8F * var2;
         float var7 = ns.a(ns.c(var0) * (float) Math.PI * 2.0F) * 0.2F / 0.8F * var2;
         float var8 = -var4 * 0.2F / 0.8F * var2;
         GL11.glTranslatef(var6, var7, var8);
      } else {
         float var9 = -0.4F * ns.a(ns.c(var0) * (float) Math.PI) * var2;
         float var10 = 0.2F * ns.a(ns.c(var0) * (float) Math.PI * 2.0F) * var2;
         float var11 = -0.2F * ns.a(var0 * (float) Math.PI) * var2;
         bfl.b(var9, var10, var11);
      }
   }
}
