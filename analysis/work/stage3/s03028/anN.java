/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.Vg
 *  net.badlion.a.ais
 *  net.badlion.a.ajX
 *  net.badlion.a.anI
 *  net.badlion.a.anI$a
 *  net.badlion.a.anM
 *  net.badlion.a.aoH
 *  net.badlion.a.db
 *  net.badlion.clientcommon.util.cm
 *  net.badlion.clientcommon.util.x
 */
package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.Vg;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.anI;
import net.badlion.a.anM;
import net.badlion.a.aoH;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cm;
import net.badlion.clientcommon.util.x;

public class anN {
    private static final anI bCi = anN.aQu();
    private static Map<String, anN> bCj = null;
    private final String bCk;
    private final String petName;
    private final anM bCl;
    private final int bCm;
    private final float bCn;

    private anN(String string, anM anM2) {
        this.bCk = string;
        this.petName = anN.cfr_renamed_0(string);
        this.bCl = anM2;
        this.bCm = anN.ig(string);
        this.bCn = anN.ih(string);
    }

    private static String cfr_renamed_0(String string) {
        return anN.bCi.bBG.getOrDefault(string, cm.toTitleCase((String)string.replace("_", " ").toLowerCase()));
    }

    private static int ig(String string) {
        anI.a a2 = (anI.a)anN.bCi.bBE.get(string);
        if (a2 != null && a2.bBJ != null) {
            return a2.bBJ;
        }
        return 100;
    }

    private static float ih(String string) {
        anI.a a2 = (anI.a)anN.bCi.bBE.get(string);
        if (a2 != null && a2.bBK != null) {
            return a2.bBK.floatValue();
        }
        return 1.0f;
    }

    public static synchronized void aQs() {
        if (anN.isLoaded() || !ais.bhx.aGh()) {
            return;
        }
        bCj = anN.a(bCi);
    }

    public static boolean isLoaded() {
        return bCj != null;
    }

    public static anN[] aQt() {
        return bCj.values().toArray(new anN[0]);
    }

    public static Optional<anN> ofId(String string) {
        return Optional.ofNullable(bCj.get(string));
    }

    public static Optional<anN> ii(String string) {
        return Arrays.stream(anN.aQt()).filter(anN2 -> anN2.getName().equalsIgnoreCase(string)).findAny();
    }

    public static Optional<anN> ij(String string) {
        return Arrays.stream(anN.aQt()).filter(anN2 -> anN2.getName().equals(string)).findAny();
    }

    private static Map<String, anN> a(anI anI2) {
        HashMap hashMap = new HashMap(anI2.bBF.size());
        for (Map.Entry object : anI2.bBF.entrySet()) {
            hashMap.put(object.getKey(), new anN((String)object.getKey(), anM.ie((String)((String)object.getValue()))));
        }
        Map map = ais.bhx.aFK();
        for (aoH aoH2 : map.values()) {
            Vg vg = aoH2.BB();
            List list = vg.dB(false);
            String string = aoH2.getInternalName().split(";")[0];
            if (!vg.getDisplayName().contains("[Lvl ") || list.size() <= 0 || ((String)list.get(0)).contains("Pet") || hashMap.containsKey(string)) continue;
            hashMap.put(string, new anN(string, anM.aQr()));
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static anI aQu() {
        InputStream inputStream = x.getResourceAsStream((String)"blc/skyblock/pets.json");
        if (inputStream == null) throw new IllegalStateException("Unable to load the pet data file!");
        try (BufferedReader bufferedReader = x.j((InputStream)inputStream);){
            anI anI2 = (anI)db.iQ.fromJson((Reader)bufferedReader, anI.class);
            return anI2;
        }
        catch (Exception exception) {
            throw new IllegalStateException("Unable to load the pet data file!", exception);
        }
    }

    public boolean gS(String string) {
        return this.getId().equals(string);
    }

    public String getId() {
        return this.bCk;
    }

    public String getName() {
        return this.petName;
    }

    public boolean d(ajX ajX2) {
        return this.bCl.b(ajX2);
    }

    public boolean e(ajX ajX2) {
        return this.bCl.c(ajX2);
    }

    public int aQv() {
        return this.bCm;
    }

    public float aQw() {
        return this.bCn;
    }
}
