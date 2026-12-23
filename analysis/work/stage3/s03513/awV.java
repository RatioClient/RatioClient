package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awV extends awW {
   private static final Logger LOGGER = LogManager.getLogger(awV.class);

   @Override
   public awF v(VN var1) {
      Vg var2 = awY.w(var1);
      byte[] var3 = var1.getByteArray("Blocks");
      byte[] var4 = var1.getByteArray("Data");
      boolean var5 = false;
      byte[] var6 = null;
      if (var1.ej("AddBlocks")) {
         var5 = true;
         byte[] var7 = var1.getByteArray("AddBlocks");
         var6 = new byte[var7.length * 2];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var6[var8 * 2] = (byte)(var7[var8] >> 4 & 15);
            var6[var8 * 2 + 1] = (byte)(var7[var8] & 15);
         }
      } else if (var1.ej("Add")) {
         var5 = true;
         var6 = var1.getByteArray("Add");
      }

      short var25 = var1.getShort("Width");
      short var9 = var1.getShort("Length");
      short var10 = var1.getShort("Height");
      HashMap var12 = new HashMap();
      String var13 = null;
      if (var1.ej("SchematicaMapping")) {
         var13 = "SchematicaMapping";
      } else if (var1.ej("SchematicMapping")) {
         var13 = "SchematicMapping";
      }

      if (var13 != null) {
         VN var14 = var1.en(var13);

         for (String var17 : var14.ady()) {
            String var18 = var17.toLowerCase(Locale.ROOT);
            if (!var18.contains(":")) {
               var18 = "minecraft:" + var18;
            }

            short var19 = var14.getShort(var17);
            if (db.getInstance().fr().is1_14AndUp() && var19 != 31) {
               var12.put(var19, (short)db.minecraft.UW().a(db.minecraft.UW().l(db.jd.dY(var18))));
            }
         }
      }

      XH var26 = new XH();
      net.badlion.a.axa var27 = new net.badlion.a.axa(var2, var25, var10, var9);

      for (int var28 = 0; var28 < var25; var28++) {
         for (int var30 = 0; var30 < var10; var30++) {
            for (int var32 = 0; var32 < var9; var32++) {
               int var34 = var28 + (var30 * var9 + var32) * var25;
               int var20 = var3[var34] & 255 | (var5 ? (var6[var34] & 255) << 8 : 0);
               int var21 = var4[var34] & 15;
               Short var11;
               if ((var11 = (Short)var12.get((short)var20)) != null) {
                  var20 = var11;
               }

               var26.Q(var28, var30, var32);

               try {
                  XX var22 = db.minecraft.UW().aR(var20, var21);
                  var27.a(var26, var22);
               } catch (Exception var24) {
                  LOGGER.error("Could not set block state at {} to {} with metadata {}", var26, var20, var21, var24);
               }
            }
         }
      }

      VO var29 = var1.n("TileEntities", 10);

      for (int var31 = 0; var31 < var29.adA(); var31++) {
         try {
            UT var33 = db.minecraft.Vp().f(var29.cY(var31));
            if (var33 != null) {
               var27.a(var33.ZB(), var33);
            }
         } catch (Exception var23) {
            LOGGER.error("TileEntity failed to load properly!", var23);
         }
      }

      return var27;
   }

   @Override
   public boolean a(VN var1, awF var2) {
      VN var3 = db.minecraft.Vp().adw();
      Vg var4 = var2.getIcon();
      var4.d(var3);
      var1.a("Icon", var3);
      var1.setShort("Width", (short)var2.getWidth());
      var1.setShort("Length", (short)var2.getLength());
      var1.setShort("Height", (short)var2.getHeight());
      int var5 = var2.getWidth() * var2.getLength() * var2.getHeight();
      byte[] var6 = new byte[var5];
      byte[] var7 = new byte[var5];
      byte[] var8 = new byte[var5];
      byte[] var9 = new byte[(int)Math.ceil(var5 / 2.0)];
      boolean var10 = false;
      XH var11 = new XH();
      HashMap var12 = new HashMap();

      for (int var13 = 0; var13 < var2.getWidth(); var13++) {
         for (int var14 = 0; var14 < var2.getHeight(); var14++) {
            for (int var15 = 0; var15 < var2.getLength(); var15++) {
               int var16 = var13 + (var14 * var2.getLength() + var15) * var2.getWidth();
               XX var17 = var2.k(var11.Q(var13, var14, var15));
               XW var18 = var17.alW();
               int var19 = db.minecraft.UW().a(var18);
               var6[var16] = (byte)var19;
               var7[var16] = (byte)db.minecraft.UW().a(var18, var17);
               if ((var8[var16] = (byte)(var19 >> 8)) > 0) {
                  var10 = true;
               }

               String var20 = String.valueOf(db.minecraft.UW().b(var18));
               if (!var12.containsKey(var20)) {
                  var12.put(var20, (short)var19);
               }
            }
         }
      }

      int var24 = 20;
      VO var25 = db.minecraft.Vp().adx();

      for (UT var29 : var2.bkN()) {
         try {
            VN var31 = db.minecraft.Vp().b(var29);
            var25.g(var31);
         } catch (Exception var23) {
            Xk var34 = var29.ZB();
            int var37 = var34.getX() + (var34.getY() * var2.getLength() + var34.getZ()) * var2.getWidth();
            if (--var24 > 0) {
               XX var40 = var2.k(var34);
               XW var21 = var40.alW();
               LOGGER.error(
                  "Block {}[{}] with TileEntity {} failed to save! Replacing with bedrock...",
                  var21,
                  var21 != null ? db.minecraft.UW().b(var21) : "?",
                  var29.getClass().getName(),
                  var23
               );
            }

            var6[var37] = (byte)db.minecraft.UW().c(UX.BEDROCK);
            var7[var37] = 0;
            var8[var37] = 0;
         }
      }

      for (int var27 = 0; var27 < var9.length; var27++) {
         if (var27 * 2 + 1 < var8.length) {
            var9[var27] = (byte)(var8[var27 * 2] << 4 | var8[var27 * 2 + 1]);
         } else {
            var9[var27] = (byte)(var8[var27 * 2] << 4);
         }
      }

      VO var28 = db.minecraft.Vp().adx();

      for (UI var35 : var2.getEntities()) {
         try {
            VN var38 = db.minecraft.Vp().j(var35);
            if (var38 != null) {
               var28.g(var38);
            }
         } catch (Throwable var22) {
            LOGGER.error("Entity {} failed to save, skipping!", var35, var22);
         }
      }

      VN var33 = db.minecraft.Vp().adw();

      for (Entry var39 : var12.entrySet()) {
         var33.setShort((String)var39.getKey(), (Short)var39.getValue());
      }

      var1.setString("Materials", "Alpha");
      var1.setByteArray("Blocks", var6);
      var1.setByteArray("Data", var7);
      if (var10) {
         var1.setByteArray("AddBlocks", var9);
      }

      var1.a("Entities", var28);
      var1.a("TileEntities", var25);
      var1.a("SchematicMapping", var33);
      return true;
   }

   @Override
   public String getName() {
      return "Alpha (standard)";
   }

   @Override
   public String getExtension() {
      return ".schematic";
   }
}
