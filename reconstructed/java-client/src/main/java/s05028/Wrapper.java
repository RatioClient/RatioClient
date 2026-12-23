package net.badlion.client;
import mc.*;


import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.E;
import net.badlion.a.LC;
import net.badlion.a.M;
import net.badlion.a.Mb;
import net.badlion.a.Nq;
import net.badlion.a.Us;
import net.badlion.a.WJ;
import net.badlion.a.Wi;
import net.badlion.a.Wk;
import net.badlion.a.Xl;
import net.badlion.a.YC;
import net.badlion.a.Yl;
import net.badlion.a.aBK;
import net.badlion.a.aBL;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBh;
import net.badlion.a.aGB;
import net.badlion.a.aGF;
import net.badlion.a.aKx;
import net.badlion.a.aPB;
import net.badlion.a.aPC;
import net.badlion.a.aPD;
import net.badlion.a.aPK;
import net.badlion.a.aPM;
import net.badlion.a.aPs;
import net.badlion.a.aQI;
import net.badlion.a.aQi;
import net.badlion.a.aQl;
import net.badlion.a.aQu;
import net.badlion.a.aaP;
import net.badlion.a.aaR;
import net.badlion.a.an;
import net.badlion.a.asw;
import net.badlion.a.cN;
import net.badlion.a.cQ;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.dm;
import net.badlion.a.pJ;
import net.badlion.a.t;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.AWTUtils;
import net.badlion.clientcommon.util.aS;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.z;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

@aBP
public class Wrapper implements dh {
   private static final Logger LOGGER = LogManager.getLogger(Wrapper.class);
   private boolean disableDebug = true;
   private boolean wasConnected;
   private boolean globalMouseButtonHandle;
   public String currentPremiumConnection;
   public ek networkManager;
   private String connectIpAddress;
   private boolean loadedSettings;
   private boolean connecting;
   private int connectPort;
   public int mouse_wheel;
   private boolean loaded;
   private int tabTipBACTicks;
   private boolean fancyGraphics;
   public String currentIp;
   public String connectingHostname;
   private aBL buildType;
   private String currentConnection;
   private boolean edit;
   private bF editMod;
   public static String key;
   private static String version = "v4.5.12-PRODUCTION";
   private static int jsonVersion = 15;
   public boolean premium;
   private boolean connected;
   private int failSafe;
   public boolean flags;
   private int lastDisplayX;
   private int lastDisplayY;
   private List<aBK> bacServers = new ArrayList<>();
   private final List<String> permissions = new ArrayList<>();
   private db badlionClient;
   private aKx hypixelModAPILoader;
   @aBP
   private static Wrapper instance;
   private boolean displayResourcePackWarning;
   private boolean displayedResourcePackWarning;

   public boolean shouldDisableDebug() {
      return this.disableDebug;
   }

   public Wrapper(Us var1) {
      LOGGER.info("WRAPPER INIT");
      instance = this;
      cQ.init();
      db.minecraft = var1;
      db.iW = new aPD();
      db.iY = new aPM();
      db.iZ = new aQI();
      db.ja = new aPK();
      db.jb = new Wi(db.ja);
      db.je = new aPB();
      db.jI = new E();
      db.jf = new aPs();
      db.jg = new M();
      db.jh = new aPC();
      db.ji = new t();
      db.jj = new aQi();
      Mb.atZ = var0 -> {
         ave var1x = ave.A();
         var1x.T().a(var0);
         var1x.P().a(bmh.g);
         var1x.T().a(false, var0 > 0);
         var1x.B();
      };
      aBh.lt("WRAPPER_SET_FIELDS");
      LOGGER.info("Badlion Client INIT");
      this.badlionClient = new db(this, aBS.v1_8, Launch.OPTIFINE_LOADED);
      aBh.lt("WRAPPER_CREATE_CLIENT");
      LOGGER.info("Badlion Client POST INIT");
      this.badlionClient.a(new an());
      LOGGER.info("Badlion Client 1");
      this.badlionClient.a(new net.badlion.client.mods.misc.a());
      LOGGER.info("Badlion Client 3");
      ((org.apache.logging.log4j.core.Logger)LogManager.getLogger()).setLevel(Level.INFO);
      LOGGER.info("LogManager Set Level");

      try {
         this.buildType = aBL.valueOf(version.split("-")[2]);
      } catch (Exception var5) {
         this.buildType = aBL.TEST;
      }

      LOGGER.info("Build type");
      JsonObject var2 = new JsonObject();
      var2.add("key", new JsonPrimitive(Launch.TOKEN));
      var2.add("port", new JsonPrimitive(Launch.BADLION_PORT));
      var2.add("path", new JsonPrimitive(Launch.BADLION_PATH));
      Launch.TOKEN = var2.toString();
      aBh.bpM();
      LOGGER.info("[DEBUG] Loading Lib Start");

      while (!this.load()) {
         LOGGER.info("[DEBUG] Load failed, trying again");

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var4) {
            var4.printStackTrace();
         }
      }

      aBh.lt("WRAPPER_LOAD_NATIVES");
   }

   public void loadModProfile() {
      this.badlionClient.a(new a());
   }

   public void init() {
      z.doStart();
      aBh.lt("watchdog");
      if (!GLContext.getCapabilities().OpenGL15) {
         AWTUtils.lU(LC.b("Your OpenGL version is outdated. Please update your graphic card drivers to use Badlion Client."));
         System.exit(0);
      }

      this.badlionClient.b(new a());
   }

   @Override
   public List<aBK> getBacServers() {
      return this.bacServers;
   }

   public void releaseMouse() {
      this.globalMouseButtonHandle = false;
   }

   public boolean getGlobalMouseState() {
      return this.globalMouseButtonHandle;
   }

   public void toggleButtonStatus() {
      this.globalMouseButtonHandle = true;
   }

   @Override
   public YC getModProfileManager() {
      return this.badlionClient.getModProfileManager();
   }

   @Override
   public void setBacServers(List<aBK> var1) {
      this.bacServers = var1;
   }

   @Override
   public Yl getActiveModProfile() {
      YC var1 = this.getModProfileManager();
      return var1 != null && var1.getActiveModProfile() != null ? var1.getActiveModProfile() : null;
   }

   @Override
   public boolean hasLoadedSettings() {
      return this.loadedSettings;
   }

   public void setCurrentConnection(String var1) {
      this.currentConnection = var1;
   }

   @Override
   public String getCurrentConnection() {
      return this.currentConnection;
   }

   @Override
   public boolean shouldDisplayResourcePackWarning() {
      return this.displayResourcePackWarning;
   }

   private void displayResourcePackWarning() {
      this.displayResourcePackWarning = true;
   }

   @Override
   public void hideResourcePackWarning() {
      this.displayResourcePackWarning = false;
      this.displayedResourcePackWarning = false;
   }

   @Override
   public boolean hasDisplayedResourcePackWarning() {
      return this.displayedResourcePackWarning;
   }

   @Override
   public void setDisplayedResourcePackWarning(boolean var1) {
      this.displayedResourcePackWarning = var1;
   }

   @Override
   public void checkResourcePacks() {
   }

   public void showBACTabTip() {
      this.tabTipBACTicks += 3;
      if (this.tabTipBACTicks > db.minecraft.UL() * 0.5) {
         this.tabTipBACTicks = (int)(db.minecraft.UL() * 0.5);
      }
   }

   public int getRealScaleFactor() {
      return Math.max(2, cb.bCT());
   }

   public static int getJsonVersion() {
      return jsonVersion;
   }

   public static String getVersion() {
      return version;
   }

   public void sendClientToServer(String var1, int var2) {
      this.badlionClient.fW().a(new aS(var1, var2));
   }

   public void sendServerToClient(String var1, int var2) {
      this.badlionClient.fV().a(new aS(var1, var2));
   }

   public void updateConnection(boolean var1) {
      new Nq().send();
      if (!var1) {
         this.connected = false;
         this.getModProfileManager().aoh();
      }

      String var2 = db.iR.toJson(new aGB(var1 ? 2 : 1));
      LOGGER.info("Update connection state: '" + var2 + "'");
      this.updateConnectionStatus(var2);
   }

   public void updateConnection(int var1, String var2) {
      new Nq().send();
      String var3;
      if (ave.A().E()) {
         LOGGER.info("Update Connection State: 4");
         var3 = db.iR.toJson(new aGB(4));
      } else {
         LOGGER.info("Update Connection State: 3");
         LOGGER.info("Update Connection Server: " + var2);
         aGB var4 = new aGB(3);
         var4.a(new aGF(var2));
         var3 = db.iR.toJson(var4);
      }

      LOGGER.info("Update connection status json2: '" + var3 + "'");
      this.updateConnectionStatus(var3);
   }

   public boolean frameTick() {
      db.getInstance().fy();
      if (db.minecraft.getGameSettings().agt() != this.fancyGraphics) {
         this.fancyGraphics = !this.fancyGraphics;
         db.minecraft.Vg();
      }

      this.badlionClient.eW().tick();
      if (db.minecraft.kA() == null && (db.minecraft.US() == null || !db.minecraft.US().afJ().equals(Wk.CONNECTING))) {
         this.currentConnection = null;
      }

      db.minecraft.getRenderManager().dG(this.getActiveModProfile().getHitboxes().isEnabled());
      if (db.minecraft.UH() != this.lastDisplayX || db.minecraft.UI() != this.lastDisplayY) {
         this.lastDisplayX = db.minecraft.UH();
         this.lastDisplayY = db.minecraft.UI();
      }

      boolean var1 = this.connected && this.premium && db.minecraft.UY() != null;
      if (var1 != this.wasConnected) {
         this.wasConnected = var1;
         if (var1) {
            this.updateConnection(true);
         }
      }

      if (this.connected && db.minecraft.UY() == null) {
         this.updateConnection(false);
      }

      if (!this.connected && db.minecraft.UY() != null && db.minecraft.UP() != null && db.minecraft.kA() != null) {
         this.connected = true;
         if (!this.premium) {
            this.updateConnection(3, this.connectingHostname);
         }
      }

      if (db.minecraft.US() != null && db.minecraft.US().afJ().equals(Wk.CONNECTING)) {
         awz var2 = (awz)ave.A().m;
         if (var2.getIP() != null && var2.getPort() != 0 && !var2.isConnecting()) {
            var2.a(var2.getIP(), var2.getPort());
         }
      }

      db.getInstance().fp().tick();
      db.getInstance().fq().tick();
      return true;
   }

   public boolean load() {
      if (this.loaded) {
         return true;
      } else {
         try {
            LOGGER.info("Loading BLC START...............");
            System.loadLibrary("badlion_electron");
            if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
               LOGGER.info("Loading MAC/LINUX........");
               this.Init();
            }

            LOGGER.info("Loading BLC END...............");
            boolean var1 = WingOfflineRuntime.unlock(this, Launch.TOKEN);
            if (!var1) {
               LOGGER.info("Unlock failed shutting down.");
               System.exit(-1);
               return false;
            } else {
               this.loaded = true;
               return true;
            }
         } catch (UnsatisfiedLinkError var2) {
            LOGGER.catching(var2);
            AWTUtils.lU(
               LC.b("Please use the Badlion launcher!  If you are seeing this error constantly, please fully restart the Badlion Client and launcher.")
            );
            System.exit(0);
            LOGGER.info("[DEBUG] Loading failed loaded: " + this.loaded);
            return false;
         }
      }
   }

   @aBP
   public static boolean checkClearglassBlock(alz var0, adq var1, cj var2) {
      afh var3 = var0.c();
      return checkClearglassBlock(var3, var1, var2);
   }

   @aBP
   public static boolean checkClearglassBlock(afh var0, adq var1, cj var2) {
      dF var3 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      if (var0 instanceof akc && var3.getDisableTallGrass().booleanValue()) {
         return true;
      } else if (var0 instanceof agw && var3.getDisableFlowers().booleanValue()) {
         return true;
      } else {
         boolean var4 = var3.getDisableDoubleTallGrass().booleanValue();
         boolean var5 = var3.getDisableDoubleTallFlowers().booleanValue();
         if (var0 instanceof agi && (var5 || var4)) {
            agi.b var6 = ((agi)var0).e(var1, var2);
            if (var6 != agi.b.d && var6 != agi.b.c) {
               if (var5) {
                  return true;
               }
            } else if (var4) {
               return true;
            }
         }

         if (var0 instanceof agt && var3.getDisableFences().isTrue()) {
            return true;
         } else if (var0 instanceof agu && var3.getDisableFenceGates().isTrue()) {
            return true;
         } else if (var0 instanceof ajm && var3.getDisableSkulls().isTrue()) {
            return true;
         } else {
            aaR var7 = aaR.apO();
            if (var7 != null && var7.isEnabled() && var7.apP().isFalse()) {
               return !var7.apQ().isTrue() || var0 != afi.w && var0 != afi.bj ? var7.apR().isTrue() && (var0 == afi.cG || var0 == afi.cH) : true;
            } else {
               return false;
            }
         }
      }
   }

   @Override
   public void handleFullScreen() {
      if (!SystemUtils.IS_OS_MAC_OSX) {
         if (this.getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
            if (ave.A().K()) {
               System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
               Display.setDisplayMode(Display.getDesktopDisplayMode());
               Display.setLocation(0, 0);
               Display.setFullscreen(false);
               Display.setResizable(false);
            } else {
               System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
               Display.setDisplayMode(new DisplayMode(ave.A().d, ave.A().e));
               Display.setResizable(false);
               Display.setResizable(true);
            }
         } else {
            Display.setFullscreen(ave.A().K());
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
            Display.setResizable(false);
            Display.setResizable(true);
         }
      }
   }

   @Override
   public int getShaderIndex() {
      if (Launch.OPTIFINE_LOADED) {
         try {
            Field var6 = bfk.class.getDeclaredField("ac");
            var6.setAccessible(true);
            return var6.getInt(ave.A().o);
         } catch (IllegalAccessException | NoSuchFieldException var5) {
            try {
               Field var1 = bfk.class.getDeclaredField("shaderIndex");
               var1.setAccessible(true);
               return var1.getInt(ave.A().o);
            } catch (Exception var4) {
               var5.printStackTrace();
               var4.printStackTrace();
               LOGGER.info("Error getting field ac: " + var5.getMessage());
               LOGGER.info("Error getting field ac: " + var5.getMessage());
               return 0;
            }
         }
      } else {
         return db.minecraft.Va().getShaderIndex();
      }
   }

   @Override
   public void setShaderIndex(int var1) {
      if (Launch.OPTIFINE_LOADED) {
         try {
            Field var7 = bfk.class.getDeclaredField("ac");
            var7.setAccessible(true);
            var7.set(ave.A().o, var1);
         } catch (IllegalAccessException | NoSuchFieldException var6) {
            try {
               Field var2 = bfk.class.getDeclaredField("shaderIndex");
               var2.setAccessible(true);
               var2.set(ave.A().o, var1);
            } catch (Exception var5) {
               var6.printStackTrace();
               var5.printStackTrace();
               LOGGER.info("Error setting field ac: " + var6.getMessage());
            }
         }
      } else {
         db.minecraft.Va().setShaderIndex(var1);
      }
   }

   @Override
   public void loadShader(WJ var1) {
      if (Launch.OPTIFINE_LOADED) {
         try {
            Method var2 = bfk.class.getDeclaredMethod("a", jy.class);
            var2.setAccessible(true);
            var2.invoke(ave.A().o, ((aQl)var1).getResourceLocation());
         } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException var5) {
            try {
               Method var3 = bfk.class.getDeclaredMethod("loadShader", jy.class);
               var3.setAccessible(true);
               var3.invoke(ave.A().o, ((aQl)var1).getResourceLocation());
            } catch (Exception var4) {
               LOGGER.info("Error invoking method load shader: " + var5.getMessage());
               var5.printStackTrace();
               var4.printStackTrace();
            }
         }
      } else {
         db.minecraft.Va().loadShader(var1);
      }
   }

   public boolean shouldRenderChunk(bht var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
         return true;
      } else {
         cj var2 = var1.j();
         int var3 = Math.abs(((int)ave.A().h.s >> 4) - (var2.n() >> 4));
         int var4 = Math.abs(((int)ave.A().h.u >> 4) - (var2.p() >> 4));
         return d.SERVER_VIEW_DISTANCE == -1 || var3 <= d.SERVER_VIEW_DISTANCE && var4 <= d.SERVER_VIEW_DISTANCE;
      }
   }

   @Override
   public String getBlcVersion() {
      return version;
   }

   public void hideBACTooltip() {
      this.tabTipBACTicks = 0;
   }

   public boolean isBACTooltipShowing() {
      if (this.tabTipBACTicks-- < 0) {
         this.tabTipBACTicks = 0;
      }

      return this.tabTipBACTicks > 0.25 * db.minecraft.UL();
   }

   @Override
   public aBL getBuildType() {
      return this.buildType;
   }

   @Override
   public List<String> getPermissions() {
      return this.permissions;
   }

   @Override
   public boolean hasPerm(String var1) {
      return this.permissions.contains(var1);
   }

   @Override
   public void sortMods() {
      this.getActiveModProfile().sortMods();
   }

   @Override
   public String getBadlionUsername() {
      return Launch.BADLION_USERNAME;
   }

   @Override
   public UUID getBadlionUUID() {
      return Launch.BADLION_UUID;
   }

   @Override
   public String getBadlionPath() {
      return Launch.BADLION_PATH;
   }

   @Override
   public boolean isOneShotStat(Xl var1) {
      return na.a(var1.ajo()) != null;
   }

   @Override
   public ArrayList oneShotStatFormattedStringList(Xl var1) {
      mw var2 = na.a(var1.ajo());
      aQu var3 = new aQu(var2.e());
      Xl var4 = db.jd.e("stats.tooltip.type." + (var2.d() ? "achievement" : "statistic"));
      var4.ajw().es(Boolean.valueOf(true));
      String var5 = var2 instanceof mq ? ((mq)var2).f() : null;
      ArrayList var6 = Lists.newArrayList(new String[]{var3.ajq(), var4.ajq()});
      if (var5 != null) {
         var6.addAll(db.minecraft.UO().l(var5, 150));
      }

      return var6;
   }

   @Override
   public String minecraftVersionString() {
      return "1.8";
   }

   @Override
   public void openRealmsMenu() {
   }

   public static void bossBarRender(avo var0) {
      if (aaP.apN()) {
         if (bfc.c != null && bfc.b > 0) {
            bfc.b--;
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         ave.A().P().a(avo.d);
      } else {
         if (bfc.c != null && bfc.b > 0) {
            bfc.b--;
            avr var1 = new avr(ave.A());
            int var2 = var1.a();
            short var3 = 182;
            int var4 = var2 / 2 - var3 / 2;
            int var5 = (int)(bfc.a * (var3 + 1));
            byte var6 = 12;
            if (getInstance().getActiveModProfile().getBossBar().apK()) {
               var0.b(var4, var6, 0, 74, var3, 5);
               var0.b(var4, var6, 0, 74, var3, 5);
               if (var5 > 0) {
                  var0.b(var4, var6, 0, 79, var5, 5);
               }
            }

            String var7 = bfc.c;
            if (getInstance().getActiveModProfile().getSkyblockAddons().aDb().isEnabled()
               && asw.getCurrentLocation() != null
               && (asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT)) {
               getInstance().getActiveModProfile().getSkyblockAddons().aDb().jI(var7);
            }

            if (getInstance().getActiveModProfile().getBossBar().apL()) {
               if (db.jn.Mm()) {
                  db.jn.a(bfc.stringRenderId, var7, var2 / 2 - var0.f().a(var7) / 2, var6 - 10, 16777215, true);
               } else {
                  var0.f().a(var7, var2 / 2.0F - var0.f().a(var7) / 2.0F, (float)(var6 - 10), 16777215);
               }
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            ave.A().P().a(avo.d);
         }
      }
   }

   @Override
   public String getCurrentPremiumConnection() {
      return this.currentPremiumConnection;
   }

   @Override
   public void setCurrentPremiumConnection(String var1) {
      this.currentPremiumConnection = var1;
   }

   @Override
   public String getCurrentIp() {
      return this.currentIp;
   }

   @Override
   public void setCurrentIp(String var1) {
      this.currentIp = var1;
   }

   @Override
   public String getConnectingHostname() {
      return this.connectingHostname;
   }

   @Override
   public void setConnectingHostname(String var1) {
      this.connectingHostname = var1;
   }

   @Override
   public boolean isPremium() {
      return this.premium;
   }

   @Override
   public void setPremium(boolean var1) {
      this.premium = var1;
   }

   @Override
   public dm getGlData() {
      ContextCapabilities var1 = GLContext.getCapabilities();
      dm var2 = new dm();
      var2.c(dm.lL, var1.OpenGL11);
      var2.c(dm.lM, var1.OpenGL12);
      var2.c(dm.lN, var1.OpenGL13);
      var2.c(dm.lO, var1.OpenGL14);
      var2.c(dm.lP, var1.OpenGL15);
      var2.c(dm.lQ, var1.OpenGL20);
      var2.c(dm.lR, var1.OpenGL21);
      var2.c(dm.lS, var1.OpenGL30);
      var2.c(dm.lT, var1.OpenGL31);
      var2.c(dm.lU, var1.OpenGL32);
      var2.c(dm.lV, var1.OpenGL33);
      var2.c(dm.lW, var1.OpenGL40);
      var2.c(dm.lX, var1.OpenGL41);
      var2.c(dm.lY, var1.OpenGL42);
      var2.c(dm.lZ, var1.OpenGL43);
      var2.c(dm.ma, var1.OpenGL44);
      var2.c(dm.mb, var1.OpenGL45);
      var2.c(dm.me, var1.GL_ARB_vertex_shader);
      var2.c(dm.mf, var1.GL_ARB_fragment_shader);
      var2.c(dm.mg, var1.GL_ARB_shader_objects);
      var2.c(dm.mh, var1.GL_ARB_framebuffer_object);
      var2.c(dm.mi, var1.GL_EXT_framebuffer_object);

      try {
         Processor var3 = new SystemInfo().getHardware().getProcessors()[0];
         var2.cpu = var3.getName();
         var2.cpuVendor = var3.getVendor();
      } catch (Throwable var4) {
      }

      var2.glRenderer = GL11.glGetString(7937);
      var2.glVer = GL11.glGetString(7938);
      var2.glVendor = GL11.glGetString(7936);
      return var2;
   }

   @Override
   public void closeLoginPopup(boolean var1) {
      if (var1) {
         axu var2 = ave.A().m;
         if (var2 instanceof awz) {
            ((awz)var2).g.a(new fa("~~MAGIC~~RETRY~~"));
         }
      } else {
         db.getInstance().fI().l(pJ.class);
      }
   }

   @Override
   public void suggestCommand(String var1) {
      if (!(ave.A().m instanceof awv)) {
         ave.A().a(new awv());
      }

      ((awv)ave.A().m).a.a(var1);
   }

   @Override
   public String getVersionName() {
      return version;
   }

   @Override
   public aKx getHypixelApiLoader() {
      if (this.hypixelModAPILoader == null) {
         this.hypixelModAPILoader = new cN();
      }

      return this.hypixelModAPILoader;
   }

   public static void loadBootstrap() {
      db.jp.a(new net.badlion.client.b(), "bootstrap");
      db.jp.l(new c());
      boolean var0 = false;
      if (var0) {
         Thread var1 = new Thread(db.jQ, "Badlion Allocation Rate");
         var1.setDaemon(true);
         var1.start();
      }
   }

   @aBP
   public static Wrapper getInstance() {
      return instance;
   }

   @aBP
   public String getPlayerUUID() {
      return db.minecraft.lT() != null && db.minecraft.lT().adu() != null ? db.minecraft.lT().adu() : "Error";
   }

   @aBP
   public void killMinecraft() {
      System.exit(0);
   }

   @Override
   public native String getAvailableProfiles(String var1);

   @Override
   public native String refreshProfile(String var1, String var2);

   @Override
   public native String loginProfile(String var1, String var2, String var3);

   @Override
   public native String saveProfile(String var1, String var2, String var3, String var4, String var5);

   @Override
   public native String deleteProfile(String var1, String var2);

   @Override
   public native String disableCosmetic(String var1);

   @Override
   public native String enableCosmetic(String var1);

   @Override
   public native String disableCosmeticBulk(String var1);

   @Override
   public native String enableCosmeticsBulk(String var1);

   @Override
   public native String getAvailableCosmetics(String var1);

   @Override
   public native String checkCosmeticsBulk(String var1);

   @Override
   public native String getStoreItems();

   @Override
   public native String updateCosmetic(String var1);

   @Override
   public native boolean Unlock(String var1);

   @Override
   public native void verifyLogin(String var1);

   @Override
   public native String chatChangeColor(String var1);

   @Override
   public native String chatGetPendingMessages();

   @Override
   public native String chatSendMessage(String var1);

   @Override
   public native String chatModifyMessage(String var1);

   @Override
   public native String chatFetchMessage(String var1);

   @Override
   public native String chatSelectChannels(String var1);

   @Override
   public native String chatMuteUser(String var1);

   @Override
   public native String friendsGetPendingUpdates();

   @Override
   public native String friendsList(String var1);

   @Override
   public native String friendsCheck(String var1);

   @Override
   public native String friendsSettingsUpdate(String var1);

   @Override
   public native String friendsStateChange(String var1);

   @Override
   public native String getBACServers();

   @Override
   public native String getWebPermissions();

   @Override
   public native String getMenu();

   @Override
   public native void sendClientToServerComparisonHash(String var1, int var2);

   @Override
   public native void sendServerToClientComparisonHash(String var1, int var2);

   @Override
   public native int doesServerHaveBACEnabled(String var1, int var2);

   @Override
   public native String isServerBACEnabled(String var1, int var2);

   @Override
   public native String sendInitialHeartbeat(String var1, int var2, String var3);

   @Override
   public native boolean submitHash(String var1, String var2);

   @Override
   public native String uploadImage(String var1);

   @Override
   public native void updateConnectionStatus(String var1);

   @Override
   public native void sendClientAnalytics(String var1);

   @Override
   public native String getLevelHeadBulk(String var1);

   @Override
   public native String getHypixelData(String var1);

   @Override
   public native String getPendingSpotifyUpdate();

   @Override
   public native String spotifyRequest(String var1);

   @Override
   public native String playCosmetic(String var1);

   @Override
   public native String sendPlayerUpdate(String var1);

   @Override
   public native String getPendingPlayerUpdate();

   @Override
   public native int initMumble();

   @Override
   public native int updateMumbleContext(String var1, String var2);

   @Override
   public native int updateMumblePosition(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18
   );

   public native void Init();

   @Override
   public native String createOrUpdateModProfile(String var1);

   @Override
   public native String getModProfiles(String var1);

   @Override
   public native String trackModProfileDownload(String var1);

   @Override
   public native String browseModProfiles(String var1);

   @Override
   public native String openFileSelector(int var1);

   @Override
   public native String contactOnlineResourcePacks(String var1);

   @Override
   public native String getSkins(String var1);

   @Override
   public native String setCursor(String var1);

   @Override
   public native void crashData(String var1);

   @Override
   public native String copyImage(String var1);

   @Override
   public native String loginMicrosoftProfile();

   @Override
   public native void cancelLoginMicrosoftProfile();

   @Override
   public native ByteBuffer[] loadResource(ByteBuffer var1, AVIFInfo var2);

   @Override
   public native void deleteResource(ByteBuffer var1);

   @Override
   public native String searchDataPacks(String var1);

   @Override
   public native String incrementPackStat(String var1);

   @Override
   public native String sendStreamsMessage(String var1);

   @Override
   public native String getStreamsMessage();
}
