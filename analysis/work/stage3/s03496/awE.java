package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class awE extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(awE.class);
   public static final awD ckT;
   public static boolean ckU = false;
   public static Vector3d ckV = new Vector3d();
   public static awP ckW = null;
   public static XH ckX = new XH();
   public static XH ckY = new XH();
   public static XH ckZ = new XH();
   public static XH cla = new XH();
   public static Xe clb = Xe.UP;
   public static Xe clc = Xe.UP;
   public static Xe cld = null;
   private static int cle = 0;
   @aBP
   public final MutableBoolean enableAlpha = new MutableBoolean(false);
   @aBP
   public final MutableDouble alpha = new MutableDouble(1.0);
   @aBP
   public final MutableBoolean highlight = new MutableBoolean(true);
   @aBP
   public final MutableBoolean highlightAir = new MutableBoolean(true);
   @aBP
   public final MutableDouble blockDelta = new MutableDouble(0.005);
   @aBP
   public final MutableDouble renderDistance = new MutableDouble(8.0);
   @aBP
   public final MutableDouble timeout = new MutableDouble(10.0);
   @aBP
   public final MutableDouble placeDistance = new MutableDouble(5.0);
   @aBP
   public final MutableBoolean placeInstantly = new MutableBoolean(false);
   @aBP
   public final MutableBoolean destroyBlocks = new MutableBoolean(false);
   @aBP
   public final MutableBoolean destroyInstantly = new MutableBoolean(false);
   @aBP
   public final MutableBoolean placeAdjacent = new MutableBoolean(true);
   @aBP
   private final MutableDouble placeDelay = new MutableDouble(1.0);
   public final transient Queue<Integer> clf = new ArrayDeque<>();
   private final transient Queue<awU> arS = new ConcurrentLinkedQueue<>();
   @aBP
   private final transient net.badlion.clientcommon.util.az printerEnabled = new net.badlion.clientcommon.util.az(false);
   @aBP
   public final transient net.badlion.clientcommon.util.az headRotationEnabled = new net.badlion.clientcommon.util.az(true);
   private transient int adj = -1;

   public awE() {
      super(LC.cW("Schematica"), LC.cW("Display a hologram for easier rebuilding"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991799-Schematica-Mod");
      this.clf.offer(5);
      this.clf.offer(6);
      this.clf.offer(7);
      this.clf.offer(8);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      super.init();
   }

   @Override
   public void reset() {
      this.enableAlpha.setValue(false);
      this.alpha.setValue(1.0);
      this.highlight.setValue(true);
      this.highlightAir.setValue(true);
      this.blockDelta.setValue(0.005);
      this.renderDistance.setValue(8.0);
      this.timeout.setValue(10.0);
      this.placeDistance.setValue(5.0);
      this.placeInstantly.setValue(false);
      this.destroyBlocks.setValue(false);
      this.destroyInstantly.setValue(false);
      this.placeAdjacent.setValue(true);
      this.placeDelay.setValue(1.0);
      this.printerEnabled.setValue(false);
      this.headRotationEnabled.setValue(true);
      super.reset();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (ckW != null) {
         if (!var1 && ckW.ei()) {
            ckW.ek();
         } else if (var1 && !ckW.ei()) {
            ckW.ek();
         }
      }
   }

   public static boolean bkL() {
      return df.gf().lc;
   }

   public static void gI(boolean var0) {
      df.gf().lc = var0;
   }

   public static void b(UP var0, float var1) {
      ckV.x = var0.Xu() + (var0.lO() - var0.Xu()) * var1;
      ckV.y = var0.Xv() + (var0.lP() - var0.Xv()) * var1;
      ckV.z = var0.Xw() + (var0.lQ() - var0.Xw()) * var1;
      cld = u(var0);
      cle = XG.w(var0.WG() / 90.0F) & 3;
   }

   private static Xe u(UP var0) {
      if (var0.WH() > 45.0F) {
         return Xe.DOWN;
      } else if (var0.WH() < -45.0F) {
         return Xe.UP;
      } else {
         switch (XG.w(var0.WG() / 90.0 + 0.5) & 3) {
            case 0:
               return Xe.SOUTH;
            case 1:
               return Xe.WEST;
            case 2:
               return Xe.NORTH;
            case 3:
               return Xe.EAST;
            default:
               return null;
         }
      }
   }

   public static void c(awP var0) {
      if (var0 != null) {
         XH var1 = var0.em();
         UP var2 = db.minecraft.UP();
         var1.Q(XG.w(var2.lO()), XG.w(var2.lP()), XG.w(var2.lQ()));
         switch (cle) {
            case 0:
               var1.Q(var1.getX() - var0.eh().getWidth(), var1.getY(), var1.getZ() + 1);
               break;
            case 1:
               var1.Q(var1.getX() - var0.eh().getWidth(), var1.getY(), var1.getZ() - var0.eh().getLength());
               break;
            case 2:
               var1.Q(var1.getX() + 1, var1.getY(), var1.getZ() - var0.eh().getLength());
               break;
            case 3:
               var1.Q(var1.getX() + 1, var1.getY(), var1.getZ() + 1);
         }
      }
   }

   public static void c(XH var0) {
      var0.Q((int)Math.floor(ckV.x), (int)Math.floor(ckV.y), (int)Math.floor(ckV.z));
      switch (cle) {
         case 0:
            var0.dW(var0.getX() - 1);
            var0.dY(var0.getZ() + 1);
            break;
         case 1:
            var0.dW(var0.getX() - 1);
            var0.dY(var0.getZ() - 1);
            break;
         case 2:
            var0.dW(var0.getX() + 1);
            var0.dY(var0.getZ() - 1);
            break;
         case 3:
            var0.dW(var0.getX() + 1);
            var0.dY(var0.getZ() + 1);
      }
   }

   public static void bkM() {
      ckZ.Q(Math.min(ckX.getX(), ckY.getX()), Math.min(ckX.getY(), ckY.getY()), Math.min(ckX.getZ(), ckY.getZ()));
      cla.Q(Math.max(ckX.getX(), ckY.getX()), Math.max(ckX.getY(), ckY.getY()), Math.max(ckX.getZ(), ckY.getZ()));
   }

   public static boolean a(UP var0, File var1, String var2, String var3, Yc var4, Xk var5, Xk var6) {
      try {
         String var7 = "";

         try {
            String[] var8 = var2.split(";");
            if (var8.length == 2) {
               var7 = var8[0];
               var2 = var8[1];
            }
         } catch (Exception var19) {
            LOGGER.error("Failed to parse icon data!", var19);
         }

         int var21 = Math.min(var5.getX(), var6.getX());
         int var9 = Math.max(var5.getX(), var6.getX());
         int var10 = Math.min(var5.getY(), var6.getY());
         int var11 = Math.max(var5.getY(), var6.getY());
         int var12 = Math.min(var5.getZ(), var6.getZ());
         int var13 = Math.max(var5.getZ(), var6.getZ());
         short var14 = (short)(Math.abs(var9 - var21) + 1);
         short var15 = (short)(Math.abs(var11 - var10) + 1);
         short var16 = (short)(Math.abs(var13 - var12) + 1);
         net.badlion.a.axa var17 = new net.badlion.a.axa(awY.kV(var7), var14, var15, var16);
         awU var18 = new awU(var17, var0, var4, new File(var1, var2), var3, var21, var9, var10, var11, var12, var13);
         db.getInstance().getWrapper().getActiveModProfile().getSchematica().arS.offer(var18);
         return true;
      } catch (Exception var20) {
         LOGGER.error("Failed to save schematic!", var20);
         return false;
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      dX var4 = db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings();
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Enable Alpha"), this.enableAlpha),
            new Zh(LC.b("Highlight"), this.highlight),
            new Zh(LC.b("Highlight Air"), this.highlightAir),
            new Zp(LC.b("Load Key"), var4.jB()),
            new Zp(LC.b("Move Key"), var4.jC()),
            new Zp(LC.b("Export Key"), var4.jD()),
            new Zl(LC.b("Alpha"), this.alpha, 0.0F, 1.0F, 0.01F),
            new Zl(LC.b("Block Delta"), this.blockDelta, 0.0F, 0.2F, 0.01F)
         );
      if (db.getInstance().fr() != aBS.v1_7) {
         var3.a(YJ.GENERAL).a(new Zl(LC.b("Render Distance"), this.renderDistance, 2.0F, 16.0F, 1.0F));
      }

      var3.fg(LC.b("Blocks"))
         .a(
            new Zh(LC.b("Place Instantly"), this.placeInstantly),
            new Zh(LC.b("Destroy Blocks"), this.destroyBlocks),
            new Zh(LC.b("Destroy Instantly"), this.destroyInstantly),
            new Zh(LC.b("Place Adjacent"), this.placeAdjacent),
            new Zl(LC.b("Place Delay"), this.placeDelay, 0.0F, 20.0F, 1.0F),
            new Zl(LC.b("Place Distance"), this.placeDistance, 1.0F, 5.0F, 1.0F),
            new Zl(LC.b("Timeout"), this.timeout, 0.0F, 100.0F, 1.0F)
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq) {
         UP var2 = db.minecraft.UP();
         if (var2 != null && !this.arS.isEmpty()) {
            awU var3 = this.arS.poll();
            if (var3.hasNext()) {
               if (var3.isFirst()) {
                  var3.ri.f(net.badlion.clientcommon.util.ab.mp("Started saving " + var3.clo + " chunks into " + var3.file.getName() + "."));
               }

               var3.next();
            }

            if (var3.hasNext()) {
               this.arS.offer(var3);
            } else {
               awW.a(var3.file, var3.format, var3.gO, var3.ri);
            }
         }

         if (!db.minecraft.Vs() && this.isEnabled()) {
            Yc var6 = db.minecraft.kA();
            awP var4 = ckW;
            if (var6 != null && var2 != null && var4 != null && var4.ei()) {
               awI var5 = ckT.getPrinter();
               if ((this.printerEnabled.isTrue() || db.minecraft.Vt()) && var5.dV() && this.adj-- < 0) {
                  this.adj = this.placeDelay.intValue();
                  var5.a(var6, var2);
               }
            }
         }
      } else if (var1 instanceof fI) {
         ckW = null;
         ckT.getRenderSchematic().ec();
         ckT.getPrinter().a(null);
      }

      super.onEvent(var1);
   }

   @Override
   public void handleForce(String var1, boolean var2) {
      super.handleForce(var1, var2);
      if ("printerEnabled".equals(var1) && var2) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Schematica")).lN(LC.b("Printer is enabled on this server.")).a(aHH.a.INFO).byS());
      }
   }

   static {
      awD var0;
      try {
         var0 = (awD)Class.forName("net.badlion.client.mods.render.schematica.SchematicaImpl").newInstance();
      } catch (Exception var2) {
         var0 = null;
      }

      ckT = var0;
   }
}
