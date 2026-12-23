/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  afi
 *  agi
 *  agi$b
 *  agt
 *  agu
 *  agw
 *  ajm
 *  akc
 *  alz
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  jy
 *  mq
 *  mw
 *  na
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.Level
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.core.Logger
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  oshi.SystemInfo
 *  oshi.hardware.Processor
 */
package net.badlion.client;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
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
import net.badlion.a.Ys;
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
import net.badlion.client.b;
import net.badlion.client.c;
import net.badlion.client.mods.misc.a;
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
import org.apache.logging.log4j.core.Logger;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

@aBP
public class Wrapper
implements dh {
    private static final org.apache.logging.log4j.Logger LOGGER = LogManager.getLogger(Wrapper.class);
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
    private static String version;
    private static int jsonVersion;
    public boolean premium;
    private boolean connected;
    private int failSafe;
    public boolean flags;
    private int lastDisplayX;
    private int lastDisplayY;
    private List<aBK> bacServers = new ArrayList<aBK>();
    private final List<String> permissions = new ArrayList<String>();
    private db badlionClient;
    private aKx hypixelModAPILoader;
    @aBP
    private static Wrapper instance;
    private boolean displayResourcePackWarning;
    private boolean displayedResourcePackWarning;

    public boolean shouldDisableDebug() {
        return this.disableDebug;
    }

    public Wrapper(Us us2) {
        LOGGER.info("WRAPPER INIT");
        instance = this;
        cQ.init();
        db.minecraft = us2;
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
        Mb.atZ = n2 -> {
            ave ave2 = ave.A();
            ave2.T().a((int)n2);
            ave2.P().a(bmh.g);
            ave2.T().a(false, n2 > 0);
            ave2.B();
        };
        aBh.lt("WRAPPER_SET_FIELDS");
        LOGGER.info("Badlion Client INIT");
        this.badlionClient = new db(this, aBS.v1_8, Launch.OPTIFINE_LOADED);
        aBh.lt("WRAPPER_CREATE_CLIENT");
        LOGGER.info("Badlion Client POST INIT");
        this.badlionClient.a(new an());
        LOGGER.info("Badlion Client 1");
        this.badlionClient.a(new a());
        LOGGER.info("Badlion Client 3");
        ((Logger)LogManager.getLogger()).setLevel(Level.INFO);
        LOGGER.info("LogManager Set Level");
        try {
            this.buildType = aBL.valueOf(version.split("-")[2]);
        }
        catch (Exception exception) {
            this.buildType = aBL.TEST;
        }
        LOGGER.info("Build type");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("key", (JsonElement)new JsonPrimitive(Launch.TOKEN));
        jsonObject.add("port", (JsonElement)new JsonPrimitive((Number)Launch.BADLION_PORT));
        jsonObject.add("path", (JsonElement)new JsonPrimitive(Launch.BADLION_PATH));
        Launch.TOKEN = jsonObject.toString();
        aBh.bpM();
        LOGGER.info("[DEBUG] Loading Lib Start");
        while (!this.load()) {
            LOGGER.info("[DEBUG] Load failed, trying again");
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        aBh.lt("WRAPPER_LOAD_NATIVES");
    }

    public void loadModProfile() {
        this.badlionClient.a(new net.badlion.client.a());
    }

    public void init() {
        z.doStart();
        aBh.lt("watchdog");
        if (!GLContext.getCapabilities().OpenGL15) {
            AWTUtils.lU(LC.b("Your OpenGL version is outdated. Please update your graphic card drivers to use Badlion Client.", new Object[0]));
            System.exit(0);
        }
        this.badlionClient.b(new net.badlion.client.a());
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
    public void setBacServers(List<aBK> list) {
        this.bacServers = list;
    }

    @Override
    public Yl getActiveModProfile() {
        YC yC2 = this.getModProfileManager();
        if (yC2 == null || yC2.getActiveModProfile() == null) {
            return null;
        }
        return yC2.getActiveModProfile();
    }

    @Override
    public boolean hasLoadedSettings() {
        return this.loadedSettings;
    }

    public void setCurrentConnection(String string) {
        this.currentConnection = string;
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
    public void setDisplayedResourcePackWarning(boolean bl2) {
        this.displayedResourcePackWarning = bl2;
    }

    @Override
    public void checkResourcePacks() {
    }

    public void showBACTabTip() {
        this.tabTipBACTicks += 3;
        if ((double)this.tabTipBACTicks > (double)db.minecraft.UL() * 0.5) {
            this.tabTipBACTicks = (int)((double)db.minecraft.UL() * 0.5);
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

    public void sendClientToServer(String string, int n2) {
        this.badlionClient.fW().a(new aS(string, n2));
    }

    public void sendServerToClient(String string, int n2) {
        this.badlionClient.fV().a(new aS(string, n2));
    }

    public void updateConnection(boolean bl2) {
        new Nq().send();
        if (!bl2) {
            this.connected = false;
            this.getModProfileManager().aoh();
        }
        String string = db.iR.toJson((Object)new aGB(bl2 ? 2 : 1));
        LOGGER.info("Update connection state: '" + string + "'");
        this.updateConnectionStatus(string);
    }

    public void updateConnection(int n2, String string) {
        String string2;
        new Nq().send();
        if (ave.A().E()) {
            LOGGER.info("Update Connection State: 4");
            string2 = db.iR.toJson((Object)new aGB(4));
        } else {
            LOGGER.info("Update Connection State: 3");
            LOGGER.info("Update Connection Server: " + string);
            aGB aGB2 = new aGB(3);
            aGB2.a(new aGF(string));
            string2 = db.iR.toJson((Object)aGB2);
        }
        LOGGER.info("Update connection status json2: '" + string2 + "'");
        this.updateConnectionStatus(string2);
    }

    public boolean frameTick() {
        awz awz2;
        boolean bl2;
        db.getInstance().fy();
        if (db.minecraft.getGameSettings().agt() != this.fancyGraphics) {
            this.fancyGraphics = !this.fancyGraphics;
            db.minecraft.Vg();
        }
        this.badlionClient.eW().tick();
        if (!(db.minecraft.kA() != null || db.minecraft.US() != null && db.minecraft.US().afJ().equals((Object)Wk.CONNECTING))) {
            this.currentConnection = null;
        }
        db.minecraft.getRenderManager().dG(this.getActiveModProfile().getHitboxes().isEnabled());
        if (db.minecraft.UH() != this.lastDisplayX || db.minecraft.UI() != this.lastDisplayY) {
            this.lastDisplayX = db.minecraft.UH();
            this.lastDisplayY = db.minecraft.UI();
        }
        boolean bl3 = bl2 = this.connected && this.premium && db.minecraft.UY() != null;
        if (bl2 != this.wasConnected) {
            this.wasConnected = bl2;
            if (bl2) {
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
        if (db.minecraft.US() != null && db.minecraft.US().afJ().equals((Object)Wk.CONNECTING) && (awz2 = (awz)ave.A().m).getIP() != null && awz2.getPort() != 0 && !awz2.isConnecting()) {
            awz2.a(awz2.getIP(), awz2.getPort());
        }
        db.getInstance().fp().tick();
        db.getInstance().fq().tick();
        return true;
    }

    public boolean load() {
        if (this.loaded) {
            return true;
        }
        try {
            LOGGER.info("Loading BLC START...............");
            System.loadLibrary("badlion_electron");
            if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
                LOGGER.info("Loading MAC/LINUX........");
                this.Init();
            }
            LOGGER.info("Loading BLC END...............");
            boolean bl2 = this.Unlock(Launch.TOKEN);
            if (!bl2) {
                LOGGER.info("Unlock failed shutting down.");
                System.exit(-1);
                return false;
            }
            this.loaded = true;
            return true;
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            LOGGER.catching((Throwable)unsatisfiedLinkError);
            AWTUtils.lU(LC.b("Please use the Badlion launcher!  If you are seeing this error constantly, please fully restart the Badlion Client and launcher.", new Object[0]));
            System.exit(0);
            LOGGER.info("[DEBUG] Loading failed loaded: " + this.loaded);
            return false;
        }
    }

    @aBP
    public static boolean checkClearglassBlock(alz alz2, adq adq2, cj cj2) {
        afh afh2 = alz2.c();
        return Wrapper.checkClearglassBlock(afh2, adq2, cj2);
    }

    @aBP
    public static boolean checkClearglassBlock(afh afh2, adq adq2, cj cj2) {
        Object object;
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (afh2 instanceof akc && dF2.getDisableTallGrass().booleanValue()) {
            return true;
        }
        if (afh2 instanceof agw && dF2.getDisableFlowers().booleanValue()) {
            return true;
        }
        boolean bl2 = dF2.getDisableDoubleTallGrass().booleanValue();
        boolean bl3 = dF2.getDisableDoubleTallFlowers().booleanValue();
        if (afh2 instanceof agi && (bl3 || bl2) && ((object = ((agi)afh2).e(adq2, cj2)) == agi.b.d || object == agi.b.c ? bl2 : bl3)) {
            return true;
        }
        if (afh2 instanceof agt && dF2.getDisableFences().isTrue()) {
            return true;
        }
        if (afh2 instanceof agu && dF2.getDisableFenceGates().isTrue()) {
            return true;
        }
        if (afh2 instanceof ajm && dF2.getDisableSkulls().isTrue()) {
            return true;
        }
        object = aaR.apO();
        if (object != null && ((Ys)object).isEnabled() && ((aaR)object).apP().isFalse()) {
            if (((aaR)object).apQ().isTrue() && (afh2 == afi.w || afh2 == afi.bj)) {
                return true;
            }
            return ((aaR)object).apR().isTrue() && (afh2 == afi.cG || afh2 == afi.cH);
        }
        return false;
    }

    @Override
    public void handleFullScreen() {
        if (SystemUtils.IS_OS_MAC_OSX) {
            return;
        }
        if (this.getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
            if (ave.A().K()) {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
                Display.setDisplayMode((DisplayMode)Display.getDesktopDisplayMode());
                Display.setLocation((int)0, (int)0);
                Display.setFullscreen((boolean)false);
                Display.setResizable((boolean)false);
            } else {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
                Display.setDisplayMode((DisplayMode)new DisplayMode(ave.A().d, ave.A().e));
                Display.setResizable((boolean)false);
                Display.setResizable((boolean)true);
            }
        } else {
            Display.setFullscreen((boolean)ave.A().K());
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
            Display.setResizable((boolean)false);
            Display.setResizable((boolean)true);
        }
    }

    @Override
    public int getShaderIndex() {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Field field = bfk.class.getDeclaredField("ac");
                field.setAccessible(true);
                return field.getInt(ave.A().o);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                try {
                    Field field = bfk.class.getDeclaredField("shaderIndex");
                    field.setAccessible(true);
                    return field.getInt(ave.A().o);
                }
                catch (Exception exception) {
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                    LOGGER.info("Error getting field ac: " + reflectiveOperationException.getMessage());
                    LOGGER.info("Error getting field ac: " + reflectiveOperationException.getMessage());
                    return 0;
                }
            }
        }
        return db.minecraft.Va().getShaderIndex();
    }

    @Override
    public void setShaderIndex(int n2) {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Field field = bfk.class.getDeclaredField("ac");
                field.setAccessible(true);
                field.set(ave.A().o, n2);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                try {
                    Field field = bfk.class.getDeclaredField("shaderIndex");
                    field.setAccessible(true);
                    field.set(ave.A().o, n2);
                }
                catch (Exception exception) {
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                    LOGGER.info("Error setting field ac: " + reflectiveOperationException.getMessage());
                }
            }
        } else {
            db.minecraft.Va().setShaderIndex(n2);
        }
    }

    @Override
    public void loadShader(WJ wJ2) {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Method method = bfk.class.getDeclaredMethod("a", jy.class);
                method.setAccessible(true);
                method.invoke((Object)ave.A().o, ((aQl)wJ2).getResourceLocation());
            }
            catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
                try {
                    Method method = bfk.class.getDeclaredMethod("loadShader", jy.class);
                    method.setAccessible(true);
                    method.invoke((Object)ave.A().o, ((aQl)wJ2).getResourceLocation());
                }
                catch (Exception exception) {
                    LOGGER.info("Error invoking method load shader: " + reflectiveOperationException.getMessage());
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                }
            }
        } else {
            db.minecraft.Va().loadShader(wJ2);
        }
    }

    public boolean shouldRenderChunk(bht bht2) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
            return true;
        }
        cj cj2 = bht2.j();
        int n2 = Math.abs(((int)ave.A().h.s >> 4) - (cj2.n() >> 4));
        int n3 = Math.abs(((int)ave.A().h.u >> 4) - (cj2.p() >> 4));
        return d.SERVER_VIEW_DISTANCE == -1 || n2 <= d.SERVER_VIEW_DISTANCE && n3 <= d.SERVER_VIEW_DISTANCE;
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
        return (double)this.tabTipBACTicks > 0.25 * (double)db.minecraft.UL();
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
    public boolean hasPerm(String string) {
        return this.permissions.contains(string);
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
    public boolean isOneShotStat(Xl xl2) {
        return na.a((String)xl2.ajo()) != null;
    }

    @Override
    public ArrayList oneShotStatFormattedStringList(Xl xl2) {
        mw mw2 = na.a((String)xl2.ajo());
        aQu aQu2 = new aQu(mw2.e());
        Xl xl3 = db.jd.e("stats.tooltip.type." + (mw2.d() ? "achievement" : "statistic"), new Object[0]);
        xl3.ajw().es(true);
        String string = mw2 instanceof mq ? ((mq)mw2).f() : null;
        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{((Xl)aQu2).ajq(), xl3.ajq()});
        if (string != null) {
            arrayList.addAll(db.minecraft.UO().l(string, 150));
        }
        return arrayList;
    }

    @Override
    public String minecraftVersionString() {
        return "1.8";
    }

    @Override
    public void openRealmsMenu() {
    }

    public static void bossBarRender(avo avo2) {
        if (aaP.apN()) {
            if (bfc.c != null && bfc.b > 0) {
                --bfc.b;
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            ave.A().P().a(avo.d);
            return;
        }
        if (bfc.c != null && bfc.b > 0) {
            --bfc.b;
            avr avr2 = new avr(ave.A());
            int n2 = avr2.a();
            int n3 = 182;
            int n4 = n2 / 2 - n3 / 2;
            int n5 = (int)(bfc.a * (float)(n3 + 1));
            int n6 = 12;
            if (Wrapper.getInstance().getActiveModProfile().getBossBar().apK()) {
                avo2.b(n4, n6, 0, 74, n3, 5);
                avo2.b(n4, n6, 0, 74, n3, 5);
                if (n5 > 0) {
                    avo2.b(n4, n6, 0, 79, n5, 5);
                }
            }
            String string = bfc.c;
            if (Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDb().isEnabled() && asw.getCurrentLocation() != null && (asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT)) {
                Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDb().jI(string);
            }
            if (Wrapper.getInstance().getActiveModProfile().getBossBar().apL()) {
                if (db.jn.Mm()) {
                    db.jn.a(bfc.stringRenderId, string, n2 / 2 - avo2.f().a(string) / 2, n6 - 10, 0xFFFFFF, true);
                } else {
                    avo2.f().a(string, (float)n2 / 2.0f - (float)avo2.f().a(string) / 2.0f, (float)(n6 - 10), 0xFFFFFF);
                }
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            ave.A().P().a(avo.d);
        }
    }

    @Override
    public String getCurrentPremiumConnection() {
        return this.currentPremiumConnection;
    }

    @Override
    public void setCurrentPremiumConnection(String string) {
        this.currentPremiumConnection = string;
    }

    @Override
    public String getCurrentIp() {
        return this.currentIp;
    }

    @Override
    public void setCurrentIp(String string) {
        this.currentIp = string;
    }

    @Override
    public String getConnectingHostname() {
        return this.connectingHostname;
    }

    @Override
    public void setConnectingHostname(String string) {
        this.connectingHostname = string;
    }

    @Override
    public boolean isPremium() {
        return this.premium;
    }

    @Override
    public void setPremium(boolean bl2) {
        this.premium = bl2;
    }

    @Override
    public dm getGlData() {
        ContextCapabilities contextCapabilities = GLContext.getCapabilities();
        dm dm2 = new dm();
        dm2.c(dm.lL, contextCapabilities.OpenGL11);
        dm2.c(dm.lM, contextCapabilities.OpenGL12);
        dm2.c(dm.lN, contextCapabilities.OpenGL13);
        dm2.c(dm.lO, contextCapabilities.OpenGL14);
        dm2.c(dm.lP, contextCapabilities.OpenGL15);
        dm2.c(dm.lQ, contextCapabilities.OpenGL20);
        dm2.c(dm.lR, contextCapabilities.OpenGL21);
        dm2.c(dm.lS, contextCapabilities.OpenGL30);
        dm2.c(dm.lT, contextCapabilities.OpenGL31);
        dm2.c(dm.lU, contextCapabilities.OpenGL32);
        dm2.c(dm.lV, contextCapabilities.OpenGL33);
        dm2.c(dm.lW, contextCapabilities.OpenGL40);
        dm2.c(dm.lX, contextCapabilities.OpenGL41);
        dm2.c(dm.lY, contextCapabilities.OpenGL42);
        dm2.c(dm.lZ, contextCapabilities.OpenGL43);
        dm2.c(dm.ma, contextCapabilities.OpenGL44);
        dm2.c(dm.mb, contextCapabilities.OpenGL45);
        dm2.c(dm.me, contextCapabilities.GL_ARB_vertex_shader);
        dm2.c(dm.mf, contextCapabilities.GL_ARB_fragment_shader);
        dm2.c(dm.mg, contextCapabilities.GL_ARB_shader_objects);
        dm2.c(dm.mh, contextCapabilities.GL_ARB_framebuffer_object);
        dm2.c(dm.mi, contextCapabilities.GL_EXT_framebuffer_object);
        try {
            Processor processor = new SystemInfo().getHardware().getProcessors()[0];
            dm2.cpu = processor.getName();
            dm2.cpuVendor = processor.getVendor();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        dm2.glRenderer = GL11.glGetString((int)7937);
        dm2.glVer = GL11.glGetString((int)7938);
        dm2.glVendor = GL11.glGetString((int)7936);
        return dm2;
    }

    @Override
    public void closeLoginPopup(boolean bl2) {
        if (bl2) {
            axu axu2 = ave.A().m;
            if (axu2 instanceof awz) {
                ((awz)axu2).g.a((eu)((Object)new fa("~~MAGIC~~RETRY~~")));
            }
        } else {
            db.getInstance().fI().l(pJ.class);
        }
    }

    @Override
    public void suggestCommand(String string) {
        if (!(ave.A().m instanceof awv)) {
            ave.A().a(new awv());
        }
        ((awv)ave.A().m).a.a(string);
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
        db.jp.a((Runnable)new b(), "bootstrap");
        db.jp.l(new c());
        boolean bl2 = false;
        if (bl2) {
            Thread thread = new Thread(db.jQ, "Badlion Allocation Rate");
            thread.setDaemon(true);
            thread.start();
        }
    }

    @aBP
    public static Wrapper getInstance() {
        return instance;
    }

    @aBP
    public String getPlayerUUID() {
        if (db.minecraft.lT() == null || db.minecraft.lT().adu() == null) {
            return "Error";
        }
        return db.minecraft.lT().adu();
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
    public native int updateMumblePosition(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18);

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

    static {
        version = "v4.4.4-d239cc2-PRODUCTION4";
        jsonVersion = 15;
    }
}

