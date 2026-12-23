/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.badlion.a.KE
 *  net.badlion.a.LC
 *  net.badlion.a.YB
 *  net.badlion.a.YC$a
 *  net.badlion.a.YD
 *  net.badlion.a.YE
 *  net.badlion.a.YG
 *  net.badlion.a.YH
 *  net.badlion.a.Yq
 *  net.badlion.a.Yt
 *  net.badlion.a.ZR
 *  net.badlion.a.ZS
 *  net.badlion.a.ZU
 *  net.badlion.a.ZW
 *  net.badlion.a.ZX
 *  net.badlion.a.ZY
 *  net.badlion.a.ZZ
 *  net.badlion.a.a
 *  net.badlion.a.aBP
 *  net.badlion.a.aBS
 *  net.badlion.a.aBX
 *  net.badlion.a.aGE
 *  net.badlion.a.aHH$a
 *  net.badlion.a.aHI
 *  net.badlion.a.aaU
 *  net.badlion.a.aaa
 *  net.badlion.a.aab
 *  net.badlion.a.aac
 *  net.badlion.a.aad
 *  net.badlion.a.aag
 *  net.badlion.a.aah
 *  net.badlion.a.aak
 *  net.badlion.a.aar
 *  net.badlion.a.atV
 *  net.badlion.a.dF
 *  net.badlion.a.db
 *  net.badlion.a.f
 *  net.badlion.a.fC
 *  net.badlion.a.gP
 *  net.badlion.a.qW
 *  net.badlion.a.yM
 *  net.badlion.clientcommon.event.Event
 *  net.badlion.clientcommon.hooks.e
 *  net.badlion.clientcommon.mods.importer.a
 *  net.badlion.clientcommon.mods.render.a
 *  net.badlion.clientcommon.mods.render.b
 *  net.badlion.clientcommon.mods.render.c
 *  net.badlion.clientcommon.mods.render.d
 *  net.badlion.clientcommon.redirect.e
 *  net.badlion.clientcommon.util.Pair
 *  net.badlion.clientcommon.util.aC
 *  net.badlion.clientcommon.util.aF
 *  net.badlion.clientcommon.util.aO
 *  net.badlion.clientcommon.util.ac
 *  net.badlion.clientcommon.util.ag
 *  net.badlion.clientcommon.util.bk$b
 *  net.badlion.clientcommon.util.cE
 *  net.badlion.clientcommon.util.cy
 *  net.badlion.clientcommon.util.h
 *  net.badlion.clientcommon.util.x
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import javax.imageio.ImageIO;
import net.badlion.a.KE;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.YC;
import net.badlion.a.YD;
import net.badlion.a.YE;
import net.badlion.a.YG;
import net.badlion.a.YH;
import net.badlion.a.YI;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.Yt;
import net.badlion.a.ZR;
import net.badlion.a.ZS;
import net.badlion.a.ZU;
import net.badlion.a.ZW;
import net.badlion.a.ZX;
import net.badlion.a.ZY;
import net.badlion.a.ZZ;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aGE;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aaU;
import net.badlion.a.aaa;
import net.badlion.a.aab;
import net.badlion.a.aac;
import net.badlion.a.aad;
import net.badlion.a.aag;
import net.badlion.a.aah;
import net.badlion.a.aak;
import net.badlion.a.aar;
import net.badlion.a.atV;
import net.badlion.a.dE;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.gP;
import net.badlion.a.qW;
import net.badlion.a.yM;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.hooks.e;
import net.badlion.clientcommon.mods.render.b;
import net.badlion.clientcommon.mods.render.c;
import net.badlion.clientcommon.mods.render.d;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aC;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aO;
import net.badlion.clientcommon.util.ac;
import net.badlion.clientcommon.util.ag;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.cE;
import net.badlion.clientcommon.util.cy;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class YC {
    public static final String aRp = "load-initial-profile";
    private static final Logger LOGGER = LogManager.getLogger(YC.class);
    private static final String aRq = "New Profile ";
    private static final String aRr = "Cloned Profile ";
    private static final String aRs = "Imported Profile ";
    private final YI modProvider;
    private final Gson ce;
    private final File aRt;
    private final List<String> aRu = new ArrayList<String>();
    private final ScheduledExecutorService aRv = Executors.newSingleThreadScheduledExecutor(runnable -> new Thread(runnable, "Config Saving Thread"));
    private final Set<UUID> aRw = Collections.synchronizedSet(new HashSet());
    private boolean aRx = false;
    private Yl aRy;
    private a aRz;
    private final List<YB> profiles = Collections.synchronizedList(new ArrayList());
    private final Map<String, YB> aRA = Collections.synchronizedMap(new HashMap());
    private final List<YB> aRB = Collections.synchronizedList(new ArrayList());
    private final Map<String, YB> aRC = Collections.synchronizedMap(new HashMap());
    private Map<String, aGE> aRD;
    private final Map<String, JsonElement> aRE = new HashMap<String, JsonElement>();
    private final Map<Integer, List<ZR>> aRF = new HashMap<Integer, List<ZR>>();
    private final Map<Integer, List<ZS>> aRG = new HashMap<Integer, List<ZS>>();
    private final net.badlion.a.a aRH = new net.badlion.a.a();
    private final Map<Class<? extends Yq>, String> aRI = new HashMap<Class<? extends Yq>, String>();
    private final Map<Class<? extends Yq>, Map<String, String>> aRJ = new HashMap<Class<? extends Yq>, Map<String, String>>();
    private String aRK = null;
    public static boolean aRL;
    private final net.badlion.clientcommon.mods.importer.a aRM;
    private final Lock aRN = new ReentrantLock();
    private WatchService PN;

    public YC(YI yI) {
        this.modProvider = yI;
        this.aRt = new File(db.minecraft.UE(), "BLClient-Mod-Profiles/");
        this.aRG.put(5, Collections.singletonList(new aac()));
        this.aRF.put(6, Collections.singletonList(new ZX()));
        this.aRF.put(7, Arrays.asList(new aaa(), new aab(), new ZY(), new ZZ()));
        this.aRG.put(9, Arrays.asList(new aad(yl -> yl.getSkyblockAddons().aDl()).y(132.0), new aad(yl -> yl.getSkyblockAddons().aDk()), new aad(yl -> yl.getSkyblockAddons().aCM()).y(105.0), new aad(yl -> yl.getSkyblockAddons().aDb()).y(374.0), new aad(Yl::getNewMiniMap).y(102.0)));
        this.aRF.put(9, Collections.singletonList(new ZW()));
        this.aRG.put(11, Arrays.asList(new aad(Yl::getToggleSprint).y(205.0), new aad(Yl::getToggleSneak).y(205.0)));
        this.aRG.put(12, Collections.singletonList(new aad(yl -> yl.getSkyblockAddons().aDk())));
        this.aRu.add("Default.zip");
        this.aRu.add("Survival.zip");
        this.aRu.add("PvP.zip");
        this.aRu.add("Bedwars.zip");
        this.aRu.add("Minigames.zip");
        this.aRu.add("Skyblock.zip");
        this.aRu.add("Survival_Games.zip");
        GsonBuilder gsonBuilder = aO.bBC();
        gsonBuilder.registerTypeAdapter(b.class, type -> yI.dh());
        gsonBuilder.registerTypeAdapter(aak.class, type -> yI.di());
        gsonBuilder.registerTypeAdapter(aah.class, type -> yI.dj());
        gsonBuilder.registerTypeAdapter(net.badlion.clientcommon.mods.render.a.class, type -> yI.dk());
        gsonBuilder.registerTypeAdapter(aar.class, type -> yI.dl());
        gsonBuilder.registerTypeAdapter(d.class, type -> yI.dm());
        gsonBuilder.registerTypeAdapter(c.class, type -> yI.dn());
        gsonBuilder.registerTypeAdapter(aag.class, type -> yI.cfr_renamed_0());
        gsonBuilder.registerTypeAdapter(Yl.class, type -> new Yl(yI));
        Supplier<atV> supplier = yI.dp();
        if (supplier != null) {
            gsonBuilder.registerTypeAdapter(atV.class, type -> (atV)supplier.get());
        }
        this.ce = gsonBuilder.create();
        this.aRM = new net.badlion.clientcommon.mods.importer.a(this);
        try {
            LOGGER.info("Setting up watch service for mod profiles");
            this.PN = FileSystems.getDefault().newWatchService();
            this.xk();
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch service for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    private void xk() {
        Path path = this.aRt.toPath();
        try {
            LOGGER.info("Setting up watch key for path " + path);
            WatchKey watchKey = path.register(this.PN, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW);
            this.aRv.scheduleAtFixedRate(() -> db.jp.m(() -> {
                if (!this.aRN.tryLock()) {
                    return;
                }
                try {
                    List<WatchEvent<?>> list = watchKey.pollEvents();
                    if (!list.isEmpty()) {
                        this.anV();
                        qW qW2 = (qW)db.getInstance().fI().r(qW.rb());
                        if (qW2 != null) {
                            qW2.sF();
                        }
                    }
                }
                finally {
                    this.aRN.unlock();
                }
            }), 0L, 1L, TimeUnit.SECONDS);
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch key for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void xl() {
        try {
            LOGGER.error("Closing watch service for mod profiles!");
            if (this.PN != null) {
                this.PN.close();
                this.PN = null;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to close watch service for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void anV() {
        File[] fileArray = this.aRt.listFiles();
        if (fileArray != null) {
            String string = this.aRy.getModProfileInfo().getName();
            Arrays.stream(fileArray).filter(file -> {
                String string2 = file.getName();
                String string3 = string2.replace(".zip", "");
                if (string3.equals(string)) {
                    return false;
                }
                return string2.endsWith(".zip") && !this.aRA.containsKey(string3);
            }).forEach(file -> {
                try {
                    this.n((File)file);
                }
                catch (IOException iOException) {
                    // empty catch block
                }
            });
            ArrayList arrayList = new ArrayList();
            this.aRA.entrySet().stream().filter(entry -> {
                String string2 = (String)entry.getKey();
                if (string2.equals(string)) {
                    return false;
                }
                return Arrays.stream(fileArray).noneMatch(file -> file.getName().replace(".zip", "").equals(string2));
            }).forEach(entry -> arrayList.add(entry.getValue()));
            arrayList.forEach(this::l);
            this.anX();
        }
    }

    public void anW() {
        a a2;
        if (!this.aRt.exists() && !this.aRt.mkdir()) {
            LOGGER.error("Failed to make mod profiles dir!");
        }
        dE dE2 = db.getInstance().fu();
        this.aRz = a2 = new a(null);
        a2.aRY = dE2.hN().toLowerCase(Locale.ROOT) + ".zip";
        File[] fileArray = this.aRt.listFiles();
        if (fileArray != null) {
            for (File iterator : fileArray) {
                Object object = iterator.getName().toLowerCase(Locale.ROOT);
                if (((String)object).endsWith(".json.old")) {
                    a2.aRV.add(iterator);
                    continue;
                }
                if (((String)object).endsWith(".json")) {
                    a2.Dv.add(iterator);
                    continue;
                }
                if (!((String)object).endsWith(".zip")) continue;
                a2.aRW.add(iterator);
                if (!((String)object).equals(a2.aRY)) continue;
                a2.aRX = iterator;
            }
        }
        for (File file : a2.Dv) {
            String string = file.getName().replace(".json", "");
            for (Object object : a2.aRW) {
                String string2 = ((File)object).getName().toLowerCase(Locale.ROOT).replace(".zip", "");
                if (!string.toLowerCase(Locale.ROOT).equals(string2)) continue;
                a2.Dv.remove(file);
                File file2 = new File(file.getParent(), string + " - old.json");
                if (file.renameTo(file2)) {
                    a2.Dv.add(file2);
                    continue;
                }
                LOGGER.error("Failed to rename old profile with same name as existing profile (" + ((File)object).getName() + ")");
            }
        }
        this.b(a2.Dv, a2.aRV, a2.aRW);
        db.jp.a(() -> {
            Yl yl;
            block8: {
                List list = a2.aRW;
                LOGGER.debug("Mod Profile Manager loading {} {}", (Object)list.size(), (Object)a2.aRY);
                while (!list.isEmpty()) {
                    block7: {
                        Object object;
                        Object object2;
                        if (a2.aRX == null) {
                            Object object3;
                            object2 = a2.aRY;
                            if (object2 != null) {
                                object3 = list.iterator();
                                while (object3.hasNext()) {
                                    File file = (File)object3.next();
                                    object = file.getName().toLowerCase(Locale.ROOT);
                                    if (!((String)object).startsWith((String)object2)) continue;
                                    a2.aRX = file;
                                    break;
                                }
                            }
                            if (a2.aRX == null) {
                                a2.aRX = object3 = (File)list.get(0);
                                LOGGER.info("Activating fallback profile " + ((File)object3).getName());
                            }
                        }
                        try {
                            object2 = a2.aRX;
                            list.remove(object2);
                            long l = System.currentTimeMillis();
                            object = this.n((File)object2);
                            if (object == null) break block7;
                            yl = this.i((YB)object);
                            LOGGER.info("Loaded initial profile in {} ms", (Object)(System.currentTimeMillis() - l));
                            if (yl == null) break block7;
                            break block8;
                        }
                        catch (Exception exception) {
                            LOGGER.catching((Throwable)exception);
                            a2.aRW.remove(a2.aRX);
                        }
                    }
                    a2.aRY = null;
                    a2.aRX = null;
                }
                LOGGER.info("Activating default profile");
                yl = this.anZ();
                a2.aSa = true;
            }
            a2.aRZ = yl;
            this.a(a2);
            return yl;
        }, aRp);
    }

    public void fw() {
        a a2 = Objects.requireNonNull(this.aRz, "Called before loading has began!");
        db.jp.cU(aRp);
        this.aRz = null;
        if (a2.aRZ == null) {
            a2.aRZ = this.aRy != null ? this.aRy : (this.profiles.isEmpty() ? this.anZ() : this.i(this.profiles.get(0)));
            LOGGER.warn("Active profile '{}' was null after loading", (Object)a2.aRY);
        }
        if (a2.aRZ == null) {
            a2.aRZ = this.anZ();
        }
        Yl yl = a2.aRZ;
        this.j(yl);
        boolean bl = a2.aSa;
        if (bl) {
            this.k(yl.getModProfileInfo());
        }
        db.jp.l(() -> {
            Yq yq2;
            this.C(yl);
            for (Yq yq2 : yl.getAllMods()) {
                if (!(yq2 instanceof Yt)) continue;
                db.jD.t(yq2);
            }
            this.aRM.aoY();
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            yq2 = db.getInstance().fu().is();
            if (yq2.booleanValue()) {
                dF2.getFpsBoost().setValue(true);
                dF2.getWorldOptimization().setValue(true);
                dF2.getAdvancedFpsBoost().setValue(true);
                dF2.getMultiCoreOptimization().setValue(true);
                yq2.setValue(false);
            }
        });
    }

    private void a(a a2) {
        db.jp.l(() -> {
            for (File file : a2.aRW) {
                try {
                    this.n(file);
                }
                catch (Exception exception) {
                    LOGGER.error("Failed to load profile " + file.getName());
                    LOGGER.catching((Throwable)exception);
                }
            }
            LOGGER.info("Loaded " + this.profiles.size() + " profiles");
            this.anX();
        });
    }

    /*
     * Loose catch block
     */
    private YB n(File file) {
        if (this.aRN.tryLock()) {
            try {
                try (ZipFile zipFile = new ZipFile(file);){
                    YB yB = this.a(file, zipFile);
                    if (yB != null) {
                        this.k(yB);
                    }
                    YB yB2 = yB;
                    return yB2;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                this.aRN.unlock();
            }
        }
        return null;
    }

    public void anX() {
        this.profiles.sort(Comparator.comparing(YB::getName));
    }

    public Yl i(JsonObject jsonObject) {
        return (Yl)this.ce.fromJson((JsonElement)jsonObject, Yl.class);
    }

    public Yl d(Reader reader) {
        return (Yl)this.ce.fromJson(reader, Yl.class);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public Yl i(YB yB) {
        if (this.aRy != null && yB.getName().equals(this.aRy.getModProfileInfo().getName())) {
            return null;
        }
        String string = yB.getName() + ".zip";
        this.aRN.lock();
        try {
            Yl yl;
            Throwable throwable;
            ZipFile zipFile;
            block25: {
                block26: {
                    Yl yl2;
                    block22: {
                        Yl yl3;
                        block23: {
                            block24: {
                                zipFile = new ZipFile(new File(this.aRt, FilenameUtils.getName((String)string)));
                                throwable = null;
                                yl2 = this.a(zipFile, yB);
                                if (yl2 != null) break block22;
                                yl3 = null;
                                if (zipFile == null) break block23;
                                if (throwable == null) break block24;
                                try {
                                    zipFile.close();
                                }
                                catch (Throwable throwable2) {
                                    throwable.addSuppressed(throwable2);
                                }
                                break block23;
                            }
                            zipFile.close();
                        }
                        return yl3;
                    }
                    yl2.setModProfileInfo(yB);
                    yl = yl2;
                    if (zipFile == null) break block25;
                    if (throwable == null) break block26;
                    try {
                        zipFile.close();
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    break block25;
                }
                zipFile.close();
            }
            return yl;
            catch (Throwable throwable4) {
                try {
                    try {
                        throwable = throwable4;
                        throw throwable4;
                    }
                    catch (Throwable throwable5) {
                        if (zipFile != null) {
                            if (throwable != null) {
                                try {
                                    zipFile.close();
                                }
                                catch (Throwable throwable6) {
                                    throwable.addSuppressed(throwable6);
                                }
                            } else {
                                zipFile.close();
                            }
                        }
                        throw throwable5;
                    }
                }
                catch (IOException iOException) {
                    LOGGER.catching((Throwable)iOException);
                    throwable = null;
                    return throwable;
                }
            }
        }
        finally {
            this.aRN.unlock();
        }
    }

    public boolean j(YB yB) {
        Yl yl = this.i(yB);
        if (yl == null) {
            return false;
        }
        this.j(yl);
        return true;
    }

    public void anY() {
        this.aRB.clear();
        this.aRC.clear();
        ArrayList<ag> arrayList = new ArrayList<ag>();
        for (String string : this.aRu) {
            arrayList.add(db.jp.l((Runnable)new YD(this, string)));
        }
        aC.w(arrayList).U((Runnable)new YE(this));
    }

    private Yl anZ() {
        try {
            return (Yl)Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, "Vanilla");
        }
        catch (Exception exception) {
            LOGGER.error("Something goes horribly wrong!", (Throwable)exception);
            return null;
        }
    }

    public void aoa() {
        Yl yl = this.anZ();
        if (yl == null) {
            return;
        }
        this.j(yl);
        this.k(yl.getModProfileInfo());
    }

    public void k(YB yB) {
        this.profiles.add(yB);
        this.aRA.put(yB.getName(), yB);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void j(Yl yl) {
        YC yC = this;
        synchronized (yC) {
            if (this.aRy != null) {
                this.aRy.deactivate();
                if (!this.aRx) {
                    this.c(this.aRy.getModProfileInfo(), this.aRy);
                }
                this.aRH.aF();
                db.jn.clearCache();
                db.customFontManager.clearCache();
            }
            yl.registerMods();
            Yl yl2 = this.aRy;
            this.aRy = yl;
            this.a(yl2, yl);
            yl.activate();
            db db2 = db.getInstance();
            db2.fu().Q(yl.getModProfileInfo().getName());
            db2.fB();
        }
        e.MinecraftHandleDisplayResize((int)db.minecraft.UH(), (int)db.minecraft.UI());
    }

    public void a(Yl yl, Yl yl2) {
        if (yl == null || yl2 == null) {
            return;
        }
        dF dF2 = yl.getBetterframesConfig();
        dF dF3 = yl2.getBetterframesConfig();
        if (dF2.getItemStitching().getValue() != dF3.getItemStitching().getValue()) {
            db.minecraft.q(() -> db.jg.cT());
        }
        if (dF2.getMultiCoreOptimization().getValue() != dF3.getMultiCoreOptimization().getValue()) {
            db.minecraft.q(() -> {
                if (net.badlion.clientcommon.redirect.e.cpU != null) {
                    net.badlion.clientcommon.redirect.e.cpU.boT();
                }
            });
        }
    }

    public void a(YB yB, Yl yl) {
        this.k(yB);
        this.anX();
        this.j(yl);
    }

    public void aob() {
        try {
            String string;
            int n = 1;
            while (new File(this.aRt, (string = aRq + n) + ".zip").exists() || this.aRA.containsKey(string)) {
                ++n;
            }
            Yl yl = (Yl)Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, string);
            YB yB = yl.getModProfileInfo();
            this.k(yB);
            this.j(yl);
            this.anX();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            LOGGER.catching((Throwable)reflectiveOperationException);
        }
    }

    public Yl aoc() {
        try {
            String string;
            int n = 1;
            while (new File(this.aRt, (string = aRs + n) + ".zip").exists() || this.aRA.containsKey(string)) {
                ++n;
            }
            return (Yl)Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, string);
        }
        catch (Exception exception) {
            LOGGER.debug("Failed to create default profile for importing", (Throwable)exception);
            return null;
        }
    }

    public void aod() {
        this.b(this.aRy.getModProfileInfo(), this.aRy);
    }

    public Yl b(YB yB, Yl yl) {
        return this.a(yB, yl, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Yl a(YB yB, Yl yl, ac<Yl> ac2) {
        String string;
        String string2 = aRr;
        if (yB.isPreset()) {
            string2 = yB.getName();
        }
        int n = 0;
        while (this.aRA.containsKey(string = string2 + (n == 0 ? "" : " (" + n + ")"))) {
            ++n;
        }
        Yl yl2 = null;
        try {
            String string3;
            block48: {
                if (yl != null) {
                    yl2 = yB.getName().equals(this.aRy.getModProfileInfo().getName()) ? this.aRy : yl;
                    string3 = this.ce.toJsonTree((Object)yl2);
                    yl2 = (Yl)this.ce.fromJson((JsonElement)string3, Yl.class);
                    yB = yl2.getModProfileInfo();
                } else {
                    if (yB.isPreset()) {
                        string3 = yB.getName().replace(" ", "_") + ".zip";
                        try (InputStream inputStream = x.getResourceAsStream((String)("/assets/minecraft/blc/modprofiles/" + string3));){
                            if (inputStream == null) break block48;
                            try (ZipInputStream zipInputStream = new ZipInputStream(inputStream, StandardCharsets.UTF_8);){
                                ZipEntry zipEntry = zipInputStream.getNextEntry();
                                while (zipEntry != null && !"data.json".equals(zipEntry.getName())) {
                                    zipEntry = zipInputStream.getNextEntry();
                                }
                                if (zipEntry != null) {
                                    yl2 = this.a(zipInputStream, Yl.class);
                                }
                                break block48;
                            }
                        }
                    }
                    string3 = yB.getName() + ".zip";
                    this.aRN.lock();
                    try (ZipFile zipFile = new ZipFile(new File(this.aRt, FilenameUtils.getName((String)string3)));){
                        yl2 = this.a(zipFile, yB);
                    }
                    finally {
                        this.aRN.unlock();
                    }
                }
            }
            if (yl2 == null) return yl2;
            string3 = new YB();
            string3.h(yB);
            string3.setName(string);
            yl2.setModProfileInfo((YB)string3);
            this.b((YB)string3, yl2, ac2);
            this.k((YB)string3);
            this.anX();
            return yl2;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to clone Badlion Client Mod Profile: " + yB.getName());
            LOGGER.catching((Throwable)exception);
        }
        return yl2;
    }

    public void a(Executor executor) {
        this.a(this.aRy.getModProfileInfo(), this.aRy, executor, null);
    }

    public void aoe() {
        this.c(this.aRy.getModProfileInfo(), this.aRy);
    }

    public void a(YB yB, Yl yl, Executor executor, ac<Yl> ac2) {
        if (yB.isPreset()) {
            return;
        }
        if (yB.getName() == null) {
            LOGGER.catching((Throwable)new RuntimeException("Null profile"));
        }
        executor.execute((Runnable)new YG(this, yB, yl, ac2));
    }

    public void c(YB yB, Yl yl) {
        this.b(yB, yl, (ac<Yl>)((ac)null));
    }

    public void b(YB yB, Yl yl, ac<Yl> ac2) {
        this.a(yB, yl, this.aRv, ac2);
    }

    public void shutdown() {
        this.xl();
        this.aRv.shutdown();
        try {
            if (!this.aRv.awaitTermination(1L, TimeUnit.MINUTES)) {
                LOGGER.error("Config save thread failed to finish in time");
            }
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
    }

    public void b(YB yB, String string) {
        File file;
        if (string.equals(yB.getName())) {
            return;
        }
        if (!new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".zip"))).renameTo(new File(this.aRt, FilenameUtils.getName((String)(string + ".zip"))))) {
            LOGGER.error("Failed to move profile for rename!");
        }
        if ((file = new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".png")))).isFile() && !file.renameTo(new File(this.aRt, FilenameUtils.getName((String)(string + ".png"))))) {
            LOGGER.error("Failed to move image for rename!");
        }
        this.aRA.remove(yB.getName());
        yB.setName(string);
        this.aRA.put(string, yB);
        this.c(yB, null);
        this.anX();
    }

    public void l(YB yB) {
        String string = yB.getName();
        if (string.equals(this.aRy.getModProfileInfo().getName())) {
            try {
                this.aRx = true;
                this.aof();
            }
            finally {
                this.aRx = false;
            }
            return;
        }
        this.profiles.remove(yB);
        this.aRA.remove(string);
        if (!new File(this.aRt, FilenameUtils.getName((String)(string + ".zip"))).delete()) {
            LOGGER.error("Failed to delete mod profile zip file for profile: {}", (Object)yB.getName());
        }
        if (!new File(this.aRt, FilenameUtils.getName((String)(string + ".png"))).delete()) {
            LOGGER.error("Failed to delete mod profile icon for profile: {}", (Object)yB.getName());
        }
        this.anX();
    }

    public void aof() {
        Yl yl = this.aRy;
        YB yB = yl.getModProfileInfo();
        String string = yB.getName();
        YB yB2 = null;
        for (YB yB3 : this.profiles) {
            if (yB3.getName().equals(string)) continue;
            yB2 = yB3;
            break;
        }
        if (yB2 != null) {
            boolean bl = this.j(yB2);
            if (!bl) {
                if (db.jl != null) {
                    db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b((String)"Mod Profiles", (Object[])new Object[0])).lN("Failed to delete mod profile!").byS());
                }
                return;
            }
            this.profiles.remove(yB);
            this.aRA.remove(string);
        } else {
            this.profiles.remove(yB);
            this.aRA.remove(string);
            this.aoa();
        }
        if (!new File(this.aRt, FilenameUtils.getName((String)(string + ".zip"))).delete()) {
            LOGGER.error("Failed to delete active mod profile zip file: {}", (Object)string);
        }
        if (!new File(this.aRt, FilenameUtils.getName((String)(string + ".png"))).delete()) {
            LOGGER.error("Failed to delete active mod profile icon: {}", (Object)string);
        }
        this.anX();
    }

    public String m(YB yB) {
        String string = yB.getName();
        if (!this.aRA.containsKey(string)) {
            return string;
        }
        int n = 1;
        while (this.aRA.containsKey(string + " " + n)) {
            ++n;
        }
        return string + " " + n;
    }

    @aBP
    public static void callRenderGame() {
        yM yM2;
        boolean bl;
        boolean bl2;
        aRL = true;
        boolean bl3 = bl2 = db.getInstance().fr().ordinal() < aBS.v1_16_5.ordinal();
        if (bl2) {
            db.iW.aep();
            db.iW.adX();
        }
        if (bl = db.getInstance().fr().is1_21_6AndUp()) {
            aF.glPushMatrix();
            aF.identity();
        }
        db.jn.b(bk.b.GUI_INGAME_BLUR);
        if (bl) {
            aF.glPopMatrix();
        }
        if ((yM2 = db.getInstance().fI().Ac()) != null) {
            yM2.aE(true);
        }
        db.iY.afs().bCq();
        aF.glTranslatef((float)0.0f, (float)0.0f, (float)900.0f);
        fC fC2 = new fC();
        db.getInstance().getWrapper().getActiveModProfile().passEvent((Event)fC2);
        db.iW.aeq();
        aF.glTranslatef((float)0.0f, (float)0.0f, (float)-900.0f);
        db.iW.adT();
        h.cCx = db.jn.Mm();
        db.jn.b(bk.b.GUI_INGAME);
        h.cCx = false;
        db.iW.adY();
        KE.Lf();
        if (bl2) {
            db.iW.aeo();
        }
        aRL = false;
        aaU aaU2 = db.getInstance().getWrapper().getActiveModProfile().getDebugOverlayMod();
        if (aaU2.isEnabled() && aaU2.apU()) {
            aaU2.apT();
        }
        if (db.getInstance().fr().is1_21AndUp()) {
            db.iW.aea();
        }
    }

    public void a(YB yB, BufferedImage bufferedImage) {
        try (FileOutputStream fileOutputStream = new FileOutputStream(new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".png"))));){
            ImageIO.write((RenderedImage)bufferedImage, "png", fileOutputStream);
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to save mod profile icon for '" + yB.getName() + "' : " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void n(YB yB) {
        if (yB.kr() != null) {
            return;
        }
        String string = "mod-profile-" + yB.randomUUID();
        if (db.jl.md(string)) {
            yB.fb(string);
            return;
        }
        File file = new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".png")));
        if (file.isFile()) {
            try {
                BufferedImage bufferedImage = ImageIO.read(file);
                if (bufferedImage != null) {
                    db.jl.e(string, bufferedImage);
                    yB.fb(string);
                    return;
                }
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        }
        if (yB.anR() != null) {
            db.jl.d(string, yB.anR(), true);
            yB.fb(string);
        } else {
            yB.fb(gP.wE.nz());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(File file, String string, String string2) {
        this.aRN.lock();
        File file2 = null;
        try {
            if (file.isFile()) {
                file2 = new File(this.aRt, FilenameUtils.getName((String)(file.getName() + ".BACKUP")));
                if (file2.exists()) {
                    file2.delete();
                }
                Files.copy(file.toPath(), file2.toPath(), new CopyOption[0]);
            }
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("create", "true");
            URI uRI = new URI("jar:file", null, "//" + cE.u((String)file.getAbsolutePath(), (boolean)false), null);
            try (FileSystem fileSystem = FileSystems.newFileSystem(uRI, hashMap);){
                Path path;
                if (string != null) {
                    path = fileSystem.getPath("/info.json", new String[0]);
                    Files.write(path, string.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
                if (string2 != null) {
                    path = fileSystem.getPath("/data.json", new String[0]);
                    Files.write(path, string2.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
            }
            catch (Throwable throwable) {
                if (file2 != null) {
                    Files.copy(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
                throw new Exception("Failed to write to zip file, Mostly likely it got corrupted", throwable);
            }
        }
        finally {
            this.aRN.unlock();
            if (file2 != null) {
                Files.delete(file2.toPath());
            }
        }
    }

    public YB a(File file, ZipFile zipFile) {
        try {
            YB yB;
            ZipEntry zipEntry = zipFile.getEntry("info.json");
            try (Object object = zipFile.getInputStream(zipEntry);){
                yB = this.a((InputStream)object, YB.class);
            }
            if (yB != null) {
                if (!file.getName().equals(yB.getName() + ".zip")) {
                    object = db.getInstance().fu();
                    boolean bl = ((dE)object).hN().equals(yB.getName());
                    yB.setName(file.getName().replace(".zip", ""));
                    if (bl) {
                        ((dE)object).Q(yB.getName());
                        db.getInstance().fB();
                    }
                    this.c(yB, null);
                }
                return yB;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read " + zipFile.getName());
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Yl a(ZipFile zipFile, YB yB) {
        try {
            ZipEntry zipEntry = zipFile.getEntry("data.json");
            try (InputStream inputStream = zipFile.getInputStream(zipEntry);){
                if (yB.anI() != 12) {
                    JsonObject jsonObject = this.a(inputStream, JsonObject.class);
                    Pair<Boolean, JsonObject> pair = this.a(null, jsonObject, yB);
                    if (!((Boolean)pair.getA()).booleanValue()) {
                        LOGGER.error("Failed to migrate " + zipFile.getName());
                        Yl yl = null;
                        return yl;
                    }
                    boolean bl = false;
                    if (pair.getB() != null) {
                        jsonObject = (JsonObject)pair.getB();
                        bl = true;
                    }
                    Yl yl = (Yl)this.ce.fromJson((JsonElement)jsonObject, Yl.class);
                    if (bl) {
                        yB.k(Integer.valueOf(12));
                        this.c(yB, yl);
                    }
                    Yl yl2 = yl;
                    return yl2;
                }
                Yl yl = this.a(inputStream, Yl.class);
                return yl;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read " + zipFile.getName(), (Throwable)exception);
            return null;
        }
    }

    public <T> T a(InputStream inputStream, Class<T> clazz) {
        return (T)this.ce.fromJson((Reader)x.j((InputStream)inputStream), clazz);
    }

    private String k(Yl yl) {
        try {
            return this.ce.toJson((Object)yl);
        }
        catch (Exception exception) {
            LOGGER.error("Could not serialize mod profile");
            LOGGER.catching((Throwable)exception);
            if (exception instanceof IllegalArgumentException && exception.getMessage().contains("NaN")) {
                for (f f2 : yl.getBoxes()) {
                    try {
                        LOGGER.warn("NAN DEBUG > " + f2.getIdentifier() + " > " + this.ce.toJson((Object)f2));
                    }
                    catch (Exception exception2) {
                        LOGGER.error("NaN debug failed: " + f2.getIdentifier() + " > " + exception2.getMessage(), (Throwable)exception2);
                    }
                }
            }
            return null;
        }
    }

    public void fd(String string) {
        try {
            JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
            ArrayList<String> arrayList = new ArrayList<String>();
            this.aRy.resetForcableValues();
            block4: for (Map.Entry entry : jsonObject.entrySet()) {
                String string2 = (String)entry.getKey();
                String string3 = (String)ZW.aSQ.get(string2);
                if (string3 != null) {
                    string2 = string3;
                }
                this.aRE.put(string2, (JsonElement)entry.getValue());
                for (Yq yq : this.getActiveModProfile().getAllMods()) {
                    if (!yq.getName().equalsIgnoreCase(string2)) continue;
                    JsonObject jsonObject2 = ((JsonElement)entry.getValue()).getAsJsonObject();
                    if (jsonObject2.has("disabled") && jsonObject2.get("disabled").getAsBoolean()) {
                        yq.setForceDisabled(true);
                        arrayList.add(yq.getDisplayName());
                    }
                    if (jsonObject2.has("extra_data")) {
                        for (Map.Entry entry2 : jsonObject2.getAsJsonObject("extra_data").entrySet()) {
                            JsonObject jsonObject3 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                            if (jsonObject3.has("disabled") && jsonObject3.get("disabled").getAsBoolean()) {
                                yq.handleForce((String)entry2.getKey(), false);
                                continue;
                            }
                            if (!jsonObject3.has("forced") || !jsonObject3.get("forced").getAsBoolean()) continue;
                            yq.handleForce((String)entry2.getKey(), true);
                        }
                    }
                    if (!jsonObject2.has("settings")) continue block4;
                    for (Map.Entry entry2 : jsonObject2.getAsJsonObject("settings").entrySet()) {
                        yq.handleModServerSetting((String)entry2.getKey(), (JsonElement)entry2.getValue(), true);
                    }
                    continue block4;
                }
            }
            if (arrayList.size() > 0) {
                try {
                    db.getInstance().fJ().a(new aHI().lM(LC.b((String)"Disabled Mods", (Object[])new Object[0])).lN(LC.b((String)"The following mods are disabled on this server: {0}", (Object[])new Object[]{StringUtils.join(arrayList, (String)", ")})).a(aHH.a.INFO).byS());
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to parse disabled mods: " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void aog() {
        if (!this.aRE.isEmpty()) {
            block0: for (Map.Entry<String, JsonElement> entry : this.aRE.entrySet()) {
                this.aRE.put(entry.getKey(), entry.getValue());
                String string = entry.getKey();
                for (Yq yq : this.getActiveModProfile().getAllMods()) {
                    if (!yq.getName().equalsIgnoreCase(string)) continue;
                    JsonObject jsonObject = entry.getValue().getAsJsonObject();
                    if (jsonObject.has("disabled") && jsonObject.get("disabled").getAsBoolean()) {
                        yq.setForceDisabled(true);
                    }
                    if (jsonObject.has("extra_data")) {
                        for (Map.Entry entry2 : jsonObject.getAsJsonObject("extra_data").entrySet()) {
                            JsonObject jsonObject2 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                            if (jsonObject2.has("disabled") && jsonObject2.get("disabled").getAsBoolean()) {
                                yq.handleForce((String)entry2.getKey(), false);
                                continue;
                            }
                            if (!jsonObject2.has("forced") || !jsonObject2.get("forced").getAsBoolean()) continue;
                            yq.handleForce((String)entry2.getKey(), true);
                        }
                    }
                    if (!jsonObject.has("settings")) continue block0;
                    for (Map.Entry entry2 : jsonObject.getAsJsonObject("settings").entrySet()) {
                        yq.handleModServerSetting((String)entry2.getKey(), (JsonElement)entry2.getValue(), false);
                    }
                    continue block0;
                }
            }
        }
    }

    public void aoh() {
        if (this.aRD != null) {
            this.aRD = null;
            for (Yq yq : this.getActiveModProfile().getAllMods()) {
                yq.handleDisallowedMods(null);
            }
        }
    }

    public Map<String, aGE> aoi() {
        return this.aRD;
    }

    public void i(Map<String, aGE> map) {
        this.aRD = map;
    }

    public Map<String, JsonElement> aoj() {
        return this.aRE;
    }

    private void b(List<File> list, List<File> list2, List<File> list3) {
        ArrayList<ag> arrayList = new ArrayList<ag>();
        for (File object : list) {
            arrayList.add(db.jp.b((Callable)new YH(this, object, list2)));
        }
        for (Future future : arrayList) {
            try {
                Yl yl = (Yl)future.get();
                if (yl == null) continue;
                YB yB = yl.getModProfileInfo();
                File file = new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".zip")));
                this.a(file, this.ce.toJson((Object)yB), this.ce.toJson((Object)yl));
                File file2 = new File(this.aRt, FilenameUtils.getName((String)(yB.getName() + ".json")));
                File file3 = new File(this.aRt, FilenameUtils.getName((String)(file2.getName() + ".MIGRATED")));
                boolean bl = file2.renameTo(file3);
                if (!bl) {
                    LOGGER.error("Failed to move migrated json");
                    continue;
                }
                list3.add(file);
            }
            catch (Exception exception) {
                LOGGER.warn("Error loading mod profile async");
                LOGGER.catching((Throwable)exception);
            }
        }
    }

    private Pair<Boolean, Yl> o(File file) {
        YB yB;
        JsonObject jsonObject;
        Pair<Boolean, JsonObject> pair;
        try {
            pair = x.w((File)file);
            Throwable throwable = null;
            try {
                LOGGER.error("Loading from file the following profile: " + file.getName());
                jsonObject = (JsonObject)this.ce.fromJson((Reader)pair, JsonObject.class);
                yB = (YB)this.ce.fromJson((JsonElement)jsonObject, YB.class);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (pair != null) {
                    if (throwable != null) {
                        try {
                            pair.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        pair.close();
                    }
                }
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load Badlion Client Mod Profile: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return new Pair((Object)Boolean.FALSE, null);
        }
        try {
            pair = this.a(file, jsonObject, yB);
            if (!((Boolean)pair.getA()).booleanValue()) {
                return Pair.of((Object)Boolean.FALSE, null);
            }
            boolean bl = false;
            if (pair.getB() != null) {
                jsonObject = (JsonObject)pair.getB();
                bl = true;
            }
            Yl yl = (Yl)this.ce.fromJson((JsonElement)jsonObject, Yl.class);
            yl.setModProfileInfo(yB);
            if (bl) {
                yB.k(Integer.valueOf(12));
            }
            yB.setName(file.getName().replace(".json", "").replace(".backup", ""));
            return new Pair((Object)Boolean.TRUE, (Object)yl);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load migrated Badlion Client Mod Profile: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return new Pair((Object)Boolean.FALSE, null);
        }
    }

    public Pair<Boolean, JsonObject> a(File file, JsonObject jsonObject, YB yB) {
        int n = 1;
        int n2 = 3;
        if (yB.anI() != null) {
            n = yB.anI();
        }
        if (yB.anJ() != null) {
            n2 = yB.anJ();
        }
        if (n < 3) {
            if (file != null && !file.renameTo(new File(this.aRt, FilenameUtils.getName((String)(file.getName() + ".OUTDATED"))))) {
                LOGGER.error("Failed to rename profile to outdated!");
            }
            return Pair.of((Object)Boolean.FALSE, null);
        }
        if (n > 12 && n2 > 12) {
            if (file != null) {
                LOGGER.error(file.getName() + " is made for a newer version!");
            }
            return Pair.of((Object)Boolean.FALSE, null);
        }
        if (n < 12) {
            if (file != null) {
                LOGGER.info(file.getName() + " is outdated and will be migrated");
            }
            for (int i = n + 1; i <= 12; ++i) {
                if ((jsonObject = this.a(i, jsonObject)) != null) continue;
                return new Pair((Object)Boolean.FALSE, null);
            }
            return Pair.of((Object)Boolean.TRUE, (Object)jsonObject);
        }
        return Pair.of((Object)Boolean.TRUE, null);
    }

    private JsonObject a(int n, JsonObject jsonObject) {
        LOGGER.info("Migrate to version " + n);
        List<ZR> list = this.aRF.get(n);
        if (list != null) {
            for (ZR object2 : list) {
                jsonObject = object2.j(jsonObject);
            }
        }
        Object object3 = (Yl)this.ce.fromJson((JsonElement)jsonObject, Yl.class);
        List<ZS> list2 = this.aRG.get(n);
        if (list2 != null) {
            for (ZS zS : list2) {
                object3 = zS.r((Yl)object3);
            }
        }
        if (!this.a(object3, n)) {
            return null;
        }
        return (JsonObject)this.ce.toJsonTree(object3);
    }

    private boolean a(Object object, int n) {
        if (object.getClass() == null || object.getClass().getPackage() == null || !object.getClass().getPackage().getName().contains("net.badlion")) {
            return true;
        }
        boolean bl = true;
        try {
            Class<?> clazz = object.getClass();
            if (clazz.equals(Yl.class)) {
                clazz = object.getClass().getSuperclass();
            }
            if (clazz.isEnum()) {
                return true;
            }
            for (Field field : clazz.getDeclaredFields()) {
                Object object2;
                Object object3;
                if (Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers())) continue;
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                Object object4 = field.get(object);
                if (field.isAnnotationPresent(ZU.class)) {
                    object3 = field.getAnnotation(ZU.class);
                    if (object3.apb() == n) {
                        object2 = new Object[object3.apd().length];
                        int n2 = 0;
                        for (String string : object3.apd()) {
                            Field field2 = object.getClass().getDeclaredField(string);
                            if (!field2.isAccessible()) {
                                field2.setAccessible(true);
                            }
                            object2[n2++] = field2.get(object);
                        }
                        field.set(object, object3.apc().migration().e(object2));
                    }
                } else if (object4 instanceof Collection) {
                    object3 = ((Collection)object4).iterator();
                    while (object3.hasNext() && (bl = this.a(object2 = object3.next(), n))) {
                    }
                } else if (object4 != null) {
                    bl = this.a(object4, n);
                }
                if (bl) {
                    continue;
                }
                break;
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return bl;
    }

    public boolean C(Object object) {
        if (object.getClass() == null || object.getClass().getPackage() == null || !object.getClass().getPackage().getName().contains("net.badlion")) {
            return true;
        }
        if (this.aRy == null) {
            return true;
        }
        boolean bl = true;
        try {
            aBX aBX2;
            Class<?> clazz = object.getClass();
            if (clazz.equals(Yl.class)) {
                clazz = object.getClass().getSuperclass();
            }
            if (clazz.isEnum()) {
                return true;
            }
            if (clazz.isAnnotationPresent(aBX.class) && (aBX2 = clazz.getAnnotation(aBX.class)).bpW().startsWith("4.4")) {
                this.aRI.put(clazz, aBX2.bpW());
            }
            for (aBX aBX3 : clazz.getDeclaredFields()) {
                Object object2;
                Object object3;
                if (Modifier.isStatic(aBX3.getModifiers()) || Modifier.isTransient(aBX3.getModifiers())) continue;
                if (!aBX3.isAccessible()) {
                    aBX3.setAccessible(true);
                }
                Object object4 = aBX3.get(object);
                if (aBX3.isAnnotationPresent(aBX.class)) {
                    object3 = aBX3.getAnnotation(aBX.class);
                    if (object3.bpW().startsWith("4.4")) {
                        object2 = this.aRJ.get(clazz);
                        if (object2 == null) {
                            object2 = new HashMap();
                            this.aRJ.put((Class<? extends Yq>)clazz, (Map<String, String>)object2);
                        }
                        if (!object3.bpX().isEmpty()) {
                            MutableBoolean mutableBoolean;
                            Field field = clazz.getDeclaredField(object3.bpX());
                            field.setAccessible(true);
                            Object object5 = field.get(object);
                            if (object5 instanceof MutableBoolean && (mutableBoolean = (MutableBoolean)object5).isFalse()) continue;
                        }
                        object2.put((String)aBX3.getName(), (String)object3.bpW());
                    }
                } else if (object4 instanceof Collection) {
                    object3 = ((Collection)object4).iterator();
                    while (object3.hasNext() && (bl = this.C(object2 = object3.next()))) {
                    }
                } else if (object4 != null) {
                    bl = this.C(object4);
                }
                if (bl) {
                    continue;
                }
                break;
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return bl;
    }

    public Map<Class<? extends Yq>, String> aok() {
        return this.aRI;
    }

    public Set<Class<? extends Yq>> aol() {
        String string = this.aRK == null ? db.getInstance().fu().gS() : this.aRK;
        boolean bl = !string.startsWith("4.4");
        HashSet<Class<? extends Yq>> hashSet = new HashSet<Class<? extends Yq>>();
        for (Map.Entry<Class<? extends Yq>, String> entry : this.aRI.entrySet()) {
            if (!bl && !cy.ag((String)string, (String)entry.getValue())) continue;
            hashSet.add(entry.getKey());
        }
        for (Map.Entry<Class<? extends Yq>, Object> entry : this.aRJ.entrySet()) {
            if (((Map)entry.getValue()).isEmpty()) continue;
            boolean bl2 = bl;
            if (!bl2) {
                for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                    if (!cy.ag((String)string, (String)((String)entry2.getValue()))) continue;
                    bl2 = true;
                    break;
                }
            }
            if (!bl2) continue;
            hashSet.add(entry.getKey());
        }
        return hashSet;
    }

    public Map<Class<? extends Yq>, Map<String, String>> aom() {
        return this.aRJ;
    }

    public boolean v(Class<? extends Yq> clazz) {
        Map<String, String> map = this.aRJ.get(clazz);
        return map != null && !map.isEmpty();
    }

    public net.badlion.a.a aon() {
        return this.aRH;
    }

    public File aoo() {
        return this.aRt;
    }

    public Yl getActiveModProfile() {
        return this.aRy;
    }

    public List<YB> wa() {
        return this.profiles;
    }

    public List<YB> aop() {
        return this.aRB;
    }

    public Gson aoq() {
        return this.ce;
    }

    public void fe(String string) {
        this.aRK = string;
    }

    static /* synthetic */ List a(YC yC) {
        return yC.aRB;
    }

    static /* synthetic */ Map b(YC yC) {
        return yC.aRC;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ Set c(YC yC) {
        return yC.aRw;
    }

    static /* synthetic */ File d(YC yC) {
        return yC.aRt;
    }

    static /* synthetic */ String a(YC yC, Yl yl) {
        return yC.k(yl);
    }

    static /* synthetic */ Gson e(YC yC) {
        return yC.ce;
    }

    static /* synthetic */ Pair a(YC yC, File file) {
        return yC.o(file);
    }
}
