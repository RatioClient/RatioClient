/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.badlion.a.Ae
 *  net.badlion.a.Ay
 *  net.badlion.a.CF
 *  net.badlion.a.CI
 *  net.badlion.a.Cs
 *  net.badlion.a.Cs$a
 *  net.badlion.a.Ct
 *  net.badlion.a.Ct$a
 *  net.badlion.a.Cu
 *  net.badlion.a.Cx
 *  net.badlion.a.Cz
 *  net.badlion.a.Fr
 *  net.badlion.a.II
 *  net.badlion.a.IR
 *  net.badlion.a.JV
 *  net.badlion.a.Kj
 *  net.badlion.a.Kp
 *  net.badlion.a.LC
 *  net.badlion.a.UI
 *  net.badlion.a.UO
 *  net.badlion.a.Vg
 *  net.badlion.a.WC
 *  net.badlion.a.Wf$a
 *  net.badlion.a.XG
 *  net.badlion.a.Xw
 *  net.badlion.a.Xw$a
 *  net.badlion.a.YJ
 *  net.badlion.a.YM
 *  net.badlion.a.YN
 *  net.badlion.a.YO
 *  net.badlion.a.YQ
 *  net.badlion.a.Yq
 *  net.badlion.a.Ys
 *  net.badlion.a.Yv
 *  net.badlion.a.Ze
 *  net.badlion.a.Zh
 *  net.badlion.a.Zj
 *  net.badlion.a.Zl
 *  net.badlion.a.Zn
 *  net.badlion.a.Zs
 *  net.badlion.a.aBP
 *  net.badlion.a.aBX
 *  net.badlion.a.aCN
 *  net.badlion.a.aCN$a
 *  net.badlion.a.aHH$a
 *  net.badlion.a.aHI
 *  net.badlion.a.aaW
 *  net.badlion.a.aaW$b
 *  net.badlion.a.aaW$c
 *  net.badlion.a.db
 *  net.badlion.a.fC
 *  net.badlion.a.fT
 *  net.badlion.a.gI
 *  net.badlion.a.gP
 *  net.badlion.a.nd
 *  net.badlion.a.qk
 *  net.badlion.a.yM
 *  net.badlion.a.zt
 *  net.badlion.a.zu
 *  net.badlion.a.zw$b
 *  net.badlion.a.zw$c
 *  net.badlion.clientcommon.event.Event
 *  net.badlion.clientcommon.event.a
 *  net.badlion.clientcommon.mods.render.aq$a
 *  net.badlion.clientcommon.mods.render.aq$b
 *  net.badlion.clientcommon.mods.render.ar
 *  net.badlion.clientcommon.mods.render.crosshair.Preset
 *  net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot
 *  net.badlion.clientcommon.mods.render.crosshair.a
 *  net.badlion.clientcommon.mods.render.crosshair.b
 *  net.badlion.clientcommon.util.F
 *  net.badlion.clientcommon.util.U
 *  net.badlion.clientcommon.util.W
 *  net.badlion.clientcommon.util.aF
 *  net.badlion.clientcommon.util.aU
 *  net.badlion.clientcommon.util.ap
 *  net.badlion.clientcommon.util.az
 *  net.badlion.clientcommon.util.cb
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.io.File;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.CF;
import net.badlion.a.CI;
import net.badlion.a.Cs;
import net.badlion.a.Ct;
import net.badlion.a.Cu;
import net.badlion.a.Cx;
import net.badlion.a.Cz;
import net.badlion.a.Fr;
import net.badlion.a.II;
import net.badlion.a.IR;
import net.badlion.a.JV;
import net.badlion.a.Kj;
import net.badlion.a.Kp;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.Vg;
import net.badlion.a.WC;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YM;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zn;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.nd;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aq;
import net.badlion.clientcommon.mods.render.ar;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;
import net.badlion.clientcommon.util.F;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.lwjgl.opengl.GL11;

/*
 * Exception performing whole class analysis ignored.
 */
public class aq
extends Ys {
    public static final int cbc = 16;
    public static final int cbd = 64;
    private static final Preset cbe = new Preset("blc/crosshair/crosshair1.png");
    private static final ImmutableList<Preset> cbf = ImmutableList.builder().add((Object)cbe).addAll(aq.bdY()).build();
    private static final long cbg = TimeUnit.SECONDS.toMillis(20L);
    @aBP
    private final MutableDouble widthS = new MutableDouble(5.0);
    @aBP
    public float width;
    @aBP
    private final MutableDouble heightS = new MutableDouble(5.0);
    @aBP
    public float height;
    @aBP
    private final MutableDouble gapS = new MutableDouble(0.0);
    @aBP
    public float gap;
    @aBP
    private final MutableDouble thicknessS = new MutableDouble(2.0);
    @aBP
    public float thickness;
    @aBP
    public final MutableDouble outlineThickness = new MutableDouble(1.0);
    @aBP
    public final MutableDouble dotSize = new MutableDouble(1.0);
    @aBP
    public final MutableDouble multiplier = new MutableDouble(1.0);
    @aBP
    private final az visibleHideGui = new az(true);
    @aBP
    private final az visibleDebugScreen = new az(true);
    @aBP
    private final az visibleSpectatorMode = new az(true);
    @aBP
    private final az visibleThirdPerson = new az(false);
    @aBP
    private final az highlightPlayer = new az(false);
    @aBP
    private final az highlightHostile = new az(false);
    @aBP
    private final az highlightPassive = new az(false);
    @aBP
    private final az dynamicBow = new az(false);
    @aBP
    private final az dynamicAttack = new az(false);
    @aBP
    public final az outline = new az(true);
    @aBP
    public final az dotOutline = new az(false);
    @aBP
    public final az dot = new az(false);
    @aBP
    public final az vanillaBlendering = new az(false);
    @aBP
    public aCN crosshairColor = new aCN(-15732736);
    @aBP
    private aCN playerColor = new aCN(-16777216);
    @aBP
    private aCN hostileColor = new aCN(-16777216);
    @aBP
    private aCN passiveColor = new aCN(-16777216);
    @aBP
    public aCN outlineColor = new aCN(-16777216);
    @aBP
    public aCN dotColor = new aCN(-16777216);
    @aBP
    private aCN shiftColor = new aCN(-261373, false);
    @aBP
    private final MutableDouble shiftThreshold = new MutableDouble(4.5);
    @aBP
    public b selected = b.CROSS;
    @aBP
    public a dotType = a.CIRCLE;
    @aBP
    public final MutableBoolean useGuiModScale = new MutableBoolean(false);
    @aBX(bpW="3.10")
    @aBP
    private net.badlion.clientcommon.mods.render.crosshair.a mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
    @aBX(bpW="3.10")
    @aBP
    private final aCN presetColor = new aCN(-1);
    @aBX(bpW="3.10")
    @aBP
    private Preset preset = cbe;
    @aBP
    private final List<Preset> savedPresets = new ArrayList<Preset>();
    @aBP
    private final Set<Preset> favourites = new HashSet<Preset>();
    @aBP
    private final Set<Preset> favouritesSaved = new HashSet<Preset>();
    @aBX(bpW="3.10")
    @aBP
    private net.badlion.clientcommon.mods.render.crosshair.b scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
    @aBX(bpW="3.10")
    @aBP
    private final MutableDouble bonusScale = new MutableDouble(0.0);
    @aBX(bpW="3.10")
    @aBP
    private final MutableBoolean presetVanillaBlending = new MutableBoolean(false);
    @aBX(bpW="4.0")
    @aBP
    private String currentCanvasCrosshair;
    @aBX(bpW="4.0")
    @aBP
    private int canvasSize = 16;
    @aBX(bpW="4.0")
    @aBP
    private aCN pencilColor = new aCN(-1);
    @aBX(bpW="4.0")
    @aBP
    private Cs.a mirrorType = Cs.a.NONE;
    private transient Ct aaN;
    private transient Ct.a cbh;
    @aBP
    private boolean migratedBlending = false;
    private transient aCN caB;
    private final transient aCN cbi = new aCN(-1, false);
    private transient long cbj = -1L;
    public transient boolean cbk = false;

    private static List<Preset> bdY() {
        ArrayList<Preset> arrayList = new ArrayList<Preset>();
        int n = 2;
        while (aq.class.getResource("/assets/minecraft/blc/crosshair/crosshair" + n + ".png") != null) {
            arrayList.add(new Preset("blc/crosshair/crosshair" + n + ".png"));
            ++n;
        }
        return arrayList;
    }

    public aq() {
        super(LC.cW((String)"Crosshair"), LC.cW((String)"Customize your in-game crosshair"), false, new Yv[]{Yv.POPULAR, Yv.PVP});
        this.iconDimension = new aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931700-Crosshair-Mod");
        this.names.addAll(Arrays.asList("Reticle", "+", "Aim"));
        this.forceAddMod = true;
    }

    public void init() {
        if (this.selected == null) {
            this.selected = b.CROSS;
        }
        if (this.mode == null) {
            this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
        }
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
        this.width = this.widthS.floatValue();
        this.height = this.heightS.floatValue();
        this.gap = this.gapS.floatValue();
        this.thickness = this.thicknessS.floatValue();
        if (!this.migratedBlending) {
            this.migratedBlending = true;
            this.presetColor.setEnabled(!this.presetVanillaBlending.booleanValue());
            this.crosshairColor.setEnabled(!this.vanillaBlendering.booleanValue());
        }
        az az2 = db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5();
        if (this.visibleThirdPerson.getValue() != az2.getValue()) {
            az2.setValue(this.visibleThirdPerson.getValue());
        }
        this.aaN = new Ct(this);
        this.aaN.CV();
        if (this.currentCanvasCrosshair != null) {
            this.cbh = (Ct.a)this.aaN.CZ().get(this.currentCanvasCrosshair);
        }
        if (this.cbh == null) {
            this.currentCanvasCrosshair = null;
        }
    }

    public void reset() {
        this.crosshairColor = new aCN(-16711936);
        this.playerColor = new aCN(-16777216);
        this.hostileColor = new aCN(-16777216);
        this.passiveColor = new aCN(-16777216);
        this.outlineColor = new aCN(-16777216);
        this.dotColor = new aCN(-16777216);
        this.shiftColor = new aCN(-261373, false);
        this.selected = b.CROSS;
        this.visibleDebugScreen.setValue(true);
        this.visibleSpectatorMode.setValue(true);
        this.visibleThirdPerson.setValue(false);
        db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(false);
        this.highlightPlayer.setValue(false);
        this.highlightHostile.setValue(false);
        this.highlightPassive.setValue(false);
        this.dynamicBow.setValue(false);
        this.dynamicAttack.setValue(false);
        this.outline.setValue(true);
        this.dotOutline.setValue(false);
        this.dot.setValue(false);
        this.vanillaBlendering.setValue(false);
        this.dotType = a.CIRCLE;
        this.dotSize.setValue(1.0);
        this.width = 5.0f;
        this.widthS.setValue(5.0);
        this.height = 5.0f;
        this.heightS.setValue(5.0);
        this.gap = 0.0f;
        this.gapS.setValue(0.0);
        this.thickness = 2.0f;
        this.thicknessS.setValue(2.0);
        this.outlineThickness.setValue(1.0);
        this.multiplier.setValue(1.0);
        this.shiftThreshold.setValue(4.5);
        this.useGuiModScale.setValue(false);
        this.mode = net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM;
        this.presetColor.setEnabled(true);
        this.presetColor.setColor(-1);
        this.presetColor.d(aCN.a.STATIC);
        this.preset = cbe;
        this.scale = net.badlion.clientcommon.mods.render.crosshair.b.AUTO;
        this.bonusScale.setValue(0.0);
        this.favourites.clear();
        this.favouritesSaved.clear();
        this.savedPresets.clear();
        this.presetVanillaBlending.setValue(false);
        this.cbj = -1L;
        this.visibleHideGui.setValue(true);
        super.reset();
    }

    public Map<String, Map<zu<?>, String>> getSettings(IR iR, float f) {
        if (this.mode.isPreset()) {
            return this.cfr_renamed_0(f);
        }
        switch (ar.cbl[this.mode.ordinal()]) {
            case 1: {
                return this.dp(f);
            }
            case 2: {
                return this.cfr_renamed_0(f);
            }
            case 3: {
                return this.dn(f);
            }
        }
        throw new UnsupportedOperationException("Unsupported mode " + this.mode);
    }

    private void a(float f, YQ yQ2) {
        yQ2.b(LC.b((String)"Mode", (Object[])new Object[0]), (zu)new Cx(f, this.mode, a2 -> {
            this.mode = a2;
            this.refreshSettingsPage();
        }));
    }

    public Map<String, Map<zu<?>, String>> dn(float f) {
        boolean bl;
        Object object;
        YO yO = new YO((Ys)this, f);
        this.a(f, yO.a(YJ.NONE));
        YQ yQ2 = yO.a(YJ.NONE);
        int[] nArray = null;
        if (this.cbh != null) {
            this.canvasSize = this.cbh.getWidth();
            object = this.cbh.Db();
            nArray = new int[((int[])object).length];
            System.arraycopy(object, 0, nArray, 0, ((int[])object).length);
        }
        object = (Cs)new Cs(this.canvasSize, this.canvasSize, nArray, this.pencilColor, this.aaN, this::bel, this).R(18.0f);
        Cz cz = new Cz(() -> this.c((Cs)object));
        object.d(new zu[]{cz});
        yQ2.K((zu)object);
        float f2 = f;
        float f3 = -32.0f;
        boolean bl2 = bl = db.getInstance().fu().hl() != nd.CENTER;
        if (bl) {
            f2 += 295.0f;
            f3 = -24.0f;
        }
        Fr fr = new Fr(f2 - 295.0f);
        fr.d(new zu[]{(zu)new Ze(LC.b((String)"Canvas size", (Object[])new Object[0]), (Object)this.canvasSize, (Object[])this.bdZ(), arg_0 -> this.a((Cs)object, arg_0), n -> n + "x").a((Yq)this, f2 - 295.0f).getValue(), (zu)new Ze(LC.b((String)"Mirror", (Object[])new Object[0]), (Object)this.mirrorType, (Object[])Cs.a.VALUES, a2 -> {
            this.mirrorType = a2;
        }, Cs.a::getNameName).a((Yq)this, f2 - 295.0f).getValue(), (zu)new Zj(LC.b((String)"Pencil Color", (Object[])new Object[0]), this.pencilColor).aoK().a((Yq)this, f2 - 295.0f).getValue(), ((zt)((zt)((zt)((zt)new zt().R(8.0f)).a((Kj)new Kp(f2 - 295.0f + f3), (Kj)new Kp(40.0f))).a(new JV(zw.b.ROW, zw.c.FLEX_END))).Bb()).d(new zu[]{nArray != null ? ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d(new zu[]{(zu)((Ae)new Ae(gP.vt).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b((String)"New", (Object[])new Object[0]), new String[0])})).f(() -> this.b((Cs)object)) : null, ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d(new zu[]{(zu)((Ae)new Ae(gP.vJ).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b((String)"Save", (Object[])new Object[0]), new String[0])})).f(() -> this.a((Cs)object)), nArray != null ? ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d(new zu[]{(zu)((Ae)new Ae(gP.vk).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b((String)"Delete", (Object[])new Object[0]), new String[0])})).f(() -> {
            this.aaN.a(this.cbh);
            this.bec();
        }) : null, ((Ay)((Ay)((Ay)new Ay().p(40.0f, 40.0f)).R(8.0f)).d(new zu[]{(zu)((Ae)new Ae(gP.vd).p(24.0f, 24.0f)).m(8.0f, 8.0f), new II(LC.b((String)"Open Folder", (Object[])new Object[0]), new String[0])})).f(() -> {
            File file = this.aaN.CY();
            if (file != null) {
                db.minecraft.k(file);
            }
        })})});
        yQ2.K((zu)fr);
        Map map = this.aaN.CZ();
        if (!map.isEmpty()) {
            YQ yQ3 = yO.fg(LC.cW((String)"Saved Crosshairs"));
            zt zt2 = (zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START))).h(f - 20.0f, 1.0f, f, Float.MAX_VALUE);
            yQ3.K((zu)zt2);
            for (Ct.a a3 : map.values()) {
                zt2.y((zu)((Ay)((Ay)((Ay)new Ay().y((zu)((Ae)new Ae(a3.getKey()).p(64.0f, 64.0f)).m(4.0f, 4.0f))).p(72.0f, 72.0f)).i(8.0f, 2.0f, 8.0f, 8.0f)).f(() -> this.a(a3, (Cs)object)));
            }
        }
        return yO.r((Yq)this);
    }

    private Integer[] bdZ() {
        int n = (int)(1.0 + XG.log2((double)64.0) - XG.log2((double)16.0));
        Integer[] integerArray = new Integer[n];
        for (int i = 0; i < n; ++i) {
            integerArray[i] = (int)Math.pow(2.0, (double)i + XG.log2((double)16.0));
        }
        return integerArray;
    }

    public Map<String, Map<zu<?>, String>> cfr_renamed_0(float f) {
        YO yO = new YO((Ys)this, f);
        this.a(f, yO.a(YJ.NONE));
        if (db.eX()) {
            yO.a(YJ.NONE).K((zu)new Cu(false, false));
        }
        if (this.preset != null && this.preset.getSnapshot() == null) {
            yO.a(YJ.GENERAL).a(new YN[]{new Zj(LC.b((String)"Color", (Object[])new Object[0]), this.presetColor).aoK().a(new MutableBoolean(this.presetColor.isEnabled()), bl -> this.presetVanillaBlending.setValue(!this.presetColor.isEnabled())), new Zn(LC.b((String)"Scale", (Object[])new Object[0]), LC.b((String)"Use slider for extra scaling", (Object[])new Object[0]), this.bonusScale, -0.5f, 0.5f, 0.01f).a(this.scale).N(b2 -> {
                this.scale = b2;
            })});
        }
        yO.fg(LC.cW((String)"Presets")).b(LC.b((String)"Presets", (Object[])new Object[0]), (zu)new CF(this, f, this.favourites, cbf, preset -> {
            this.preset = preset;
        }));
        if (!this.savedPresets.isEmpty()) {
            yO.fg(LC.cW((String)"Saved Presets")).K((zu)new CF(this, f, this.favouritesSaved, this.savedPresets, preset -> {
                this.preset = preset;
            }));
        }
        return yO.r((Yq)this);
    }

    public Map<String, Map<zu<?>, String>> dp(float f2) {
        YO yO = new YO((Ys)this, f2);
        this.a(f2, yO.a(YJ.NONE));
        YQ yQ2 = yO.a(db.eX() ? YJ.NONE : YJ.GENERAL);
        boolean bl2 = db.eX();
        if (bl2) {
            yQ2.K((zu)new Cu(true, true));
        }
        YQ yQ3 = yO.a(YJ.ADVANCED);
        yQ2.a(new YN[]{bl2 ? null : new Zh(LC.b((String)"Gui Mod Crosshair Scale", (Object[])new Object[0]), this.useGuiModScale), bl2 ? null : new Zh(LC.b((String)"Crosshair Dot Outline", (Object[])new Object[0]), (MutableBoolean)this.dotOutline), new Ze(LC.b((String)"Crosshair Type", (Object[])new Object[0]), (Object)this.selected, (Object[])b.values(), b2 -> {
            this.selected = b2;
        }), bl2 ? null : new Ze(LC.b((String)"Dot Type", (Object[])new Object[0]), (Object)this.dotType, (Object[])a.values(), a2 -> {
            this.dotType = a2;
        }), new Zl(LC.b((String)"Width", (Object[])new Object[0]), (iq, f) -> {
            this.width = f;
            this.widthS.setValue((double)f);
        }, this.widthS.floatValue(), 1.0f, 40.0f, 1.0f), new Zl(LC.b((String)"Height", (Object[])new Object[0]), (iq, f) -> {
            this.height = f;
            this.heightS.setValue((double)f);
        }, this.heightS.floatValue(), 1.0f, 40.0f, 1.0f), new Zl(LC.b((String)"Gap", (Object[])new Object[0]), (iq, f) -> {
            this.gap = f;
            this.gapS.setValue((double)f);
        }, this.gapS.floatValue(), 0.0f, 40.0f, 1.0f), new Zl(LC.b((String)"Thickness", (Object[])new Object[0]), (iq, f) -> {
            this.thickness = f;
            this.thicknessS.setValue((double)f);
        }, this.thicknessS.floatValue(), 1.0f, 10.0f, 1.0f)});
        if (!bl2) {
            yQ2.a(new YN[]{new Zl(LC.b((String)"Dot Size", (Object[])new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f)});
            yO.a(YJ.COLOR).a(new YN[]{new Zj(LC.b((String)"Crosshair", (Object[])new Object[0]), this.crosshairColor).aoK().a(new MutableBoolean(this.crosshairColor.isEnabled()), bl -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new Zs(LC.b((String)"Outline", (Object[])new Object[0]), this.outlineColor, (MutableBoolean)this.outline).aoK(), new Zs(LC.b((String)"Dot", (Object[])new Object[0]), this.dotColor, (MutableBoolean)this.dot).aoK()});
        }
        if (bl2) {
            yQ2.a(new YN[]{new Zj(LC.b((String)"Color", (Object[])new Object[0]), this.crosshairColor).aoK().a(new MutableBoolean(this.crosshairColor.isEnabled()), bl -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new Zs(LC.b((String)"Outline", (Object[])new Object[0]), this.outlineColor).aoK().a((MutableBoolean)this.outline, bl -> this.refreshSettingsPage()), !this.outlineColor.isEnabled() ? null : new Zl(LC.b((String)"Outline Size", (Object[])new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new Zs(LC.b((String)"Dot", (Object[])new Object[0]), this.dotColor).aoK().a((MutableBoolean)this.dot, bl -> this.refreshSettingsPage()), !this.dotColor.isEnabled() ? null : new Zl(LC.b((String)"Dot Size", (Object[])new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f)});
            nd nd2 = db.getInstance().fu().hl();
            float f3 = nd2 != nd.CENTER ? f2 : f2 / 2.0f - 36.0f;
            Fr fr = new Fr(f3);
            Iterator iterator = yQ2.getElements().iterator();
            while (iterator.hasNext()) {
                YM yM2 = (YM)iterator.next();
                if (!(yM2 instanceof YN)) continue;
                iterator.remove();
                zu zu2 = (zu)yM2.a((Yq)this, f3).getValue();
                fr.G(zu2);
            }
            yQ2.K((zu)fr);
        }
        yQ3.a(new YN[]{!bl2 ? null : new Ze(LC.b((String)"Dot Type", (Object[])new Object[0]), (Object)this.dotType, (Object[])a.values(), a2 -> {
            this.dotType = a2;
        }), !bl2 ? null : new Zh(LC.b((String)"Gui Mod Crosshair Scale", (Object[])new Object[0]), this.useGuiModScale), !bl2 ? null : new Zh(LC.b((String)"Crosshair Dot Outline", (Object[])new Object[0]), (MutableBoolean)this.dotOutline), new Zh(LC.b((String)"Show in Third Person", (Object[])new Object[0]), (MutableBoolean)this.visibleThirdPerson, mutableBoolean -> db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(mutableBoolean.getValue())), new Zh(LC.b((String)"Highlight Hostile Mobs", (Object[])new Object[0]), (MutableBoolean)this.highlightHostile), new Zh(LC.b((String)"Highlight Passive Mobs", (Object[])new Object[0]), (MutableBoolean)this.highlightPassive), new Zh(LC.b((String)"Highlight Players", (Object[])new Object[0]), (MutableBoolean)this.highlightPlayer), new Zh(LC.b((String)"Visible in Debug Screen", (Object[])new Object[0]), (MutableBoolean)this.visibleDebugScreen), new Zh(LC.b((String)"Visible in Spectator Mode", (Object[])new Object[0]), (MutableBoolean)this.visibleSpectatorMode), new Zh(LC.b((String)"Visible in Hide GUI", (Object[])new Object[0]), (MutableBoolean)this.visibleHideGui), new Zh(LC.b((String)"Dynamic Bow Animation", (Object[])new Object[0]), (MutableBoolean)this.dynamicBow), new Zh(LC.b((String)"Dynamic Attack Animation", (Object[])new Object[0]), (MutableBoolean)this.dynamicAttack), bl2 ? null : new Zh(LC.b((String)"Vanilla Blending", (Object[])new Object[0]), LC.b((String)"Makes the crosshair color change depending on what you are looking at.", (Object[])new Object[0]), (MutableBoolean)this.vanillaBlendering), new Zs(LC.b((String)"Health Color Shift", (Object[])new Object[0]), this.shiftColor).aoK(), new Zj(LC.b((String)"Player Color", (Object[])new Object[0]), this.playerColor).aoK(), new Zj(LC.b((String)"Hostile Color", (Object[])new Object[0]), this.hostileColor).aoK(), new Zj(LC.b((String)"Passive Color", (Object[])new Object[0]), this.passiveColor).aoK(), bl2 ? null : new Zl(LC.b((String)"Outline Thickness", (Object[])new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b((String)"Size Multiplier", (Object[])new Object[0]), this.multiplier, 1.0f, 4.0f, 1.0f), new Zl(LC.b((String)"Health Color Shift Threshold", (Object[])new Object[0]), this.shiftThreshold, 0.5f, 9.5f, 1.0f)});
        this.crosshairColor.init();
        this.playerColor.init();
        this.hostileColor.init();
        this.passiveColor.init();
        this.outlineColor.init();
        this.dotColor.init();
        this.shiftColor.init();
        return yO.r((Yq)this);
    }

    public void bea() {
        qk qk2 = new qk(LC.b((String)"Save to Presets", (Object[])new Object[0]), LC.b((String)"Are you sure you want to save this crosshair to Presets?", (Object[])new Object[0]), LC.b((String)"Yes", (Object[])new Object[0]), LC.b((String)"No", (Object[])new Object[0]), bl -> {
            if (bl.booleanValue()) {
                long l = System.currentTimeMillis() - this.cbj;
                if (l < cbg) {
                    l = (long)Math.ceil((double)(cbg - l) / 1000.0);
                    db.getInstance().fJ().a(new aHI().lM(LC.b((String)"Crosshair", (Object[])new Object[0])).lN(LC.b((String)"Please wait {0} seconds before saving another crosshair to Presets", (Object[])new Object[]{l})).a(aHH.a.ERROR).byS());
                    return;
                }
                PresetSnapshot presetSnapshot = new PresetSnapshot(this.selected, this.dotType, this.widthS.floatValue(), this.heightS.floatValue(), this.gapS.floatValue(), this.thicknessS.floatValue(), this.outlineThickness.floatValue(), this.dotSize.floatValue(), this.multiplier.floatValue(), this.outline.booleanValue(), this.dot.booleanValue(), this.dotOutline.booleanValue(), this.useGuiModScale.booleanValue(), this.crosshairColor.brk(), this.outlineColor.brk(), this.dotColor.brk());
                Preset preset = new Preset(String.valueOf(presetSnapshot.hashCode()), presetSnapshot);
                if (this.savedPresets.contains(preset)) {
                    db.getInstance().fJ().a(new aHI().lM(LC.b((String)"Crosshair", (Object[])new Object[0])).lN(LC.b((String)"You already have that crosshair saved in Presets!", (Object[])new Object[0])).a(aHH.a.ERROR).byS());
                    return;
                }
                this.savedPresets.add(preset);
                this.cbj = System.currentTimeMillis();
            }
        });
        db.getInstance().fI().a((yM)qk2, true);
    }

    public void onEvent(Event event) {
        if (event instanceof fC) {
            if (this.isEnabled()) {
                if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && db.minecraft.getGameSettings().ahf() > 0) {
                    return;
                }
                this.a(false, false, null);
                db.iW.ci(1.0f);
            }
        } else if (event instanceof fT) {
            this.crosshairColor.awq();
            if (this.shiftColor.isEnabled()) {
                this.shiftColor.awq();
            }
            this.playerColor.awq();
            this.hostileColor.awq();
            this.passiveColor.awq();
            this.outlineColor.awq();
            this.dotColor.awq();
            this.presetColor.awq();
            for (Preset preset : this.savedPresets) {
                if (preset.getSnapshot() == null) continue;
                preset.getSnapshot().tickColors();
            }
        }
        super.onEvent(event);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(boolean bl, boolean bl2, PresetSnapshot presetSnapshot) {
        boolean bl3;
        if (this.mode == net.badlion.clientcommon.mods.render.crosshair.a.CANVAS && this.currentCanvasCrosshair != null) {
            this.beb();
            return;
        }
        boolean bl4 = bl3 = this.mode.isPreset() && this.preset != null;
        if (bl3 && presetSnapshot == null && this.preset.getSnapshot() == null) {
            this.gm(bl && !bl2);
            return;
        }
        PresetSnapshot presetSnapshot2 = presetSnapshot != null ? presetSnapshot : (bl3 ? this.preset.getSnapshot() : null);
        boolean bl5 = this.vanillaBlendering.booleanValue();
        if (presetSnapshot2 != null) {
            presetSnapshot2.apply(this);
            if (bl && bl2) {
                this.thickness /= 2.0f;
                this.thickness = Math.max(2.0f, this.thickness);
                this.outlineThickness.setValue((double)(this.outlineThickness.floatValue() / 2.0f));
                this.vanillaBlendering.setValue(false);
            } else {
                this.vanillaBlendering.setValue(this.presetVanillaBlending.booleanValue());
            }
        }
        double d = this.multiplier.doubleValue();
        try {
            if (bl && !bl2) {
                this.multiplier.setValue(1.0);
            }
            this.gl(bl);
        }
        finally {
            this.multiplier.setValue(d);
            if (presetSnapshot2 != null) {
                presetSnapshot2.restore(this);
                this.vanillaBlendering.setValue(bl5);
            }
        }
    }

    public void gl(boolean bl) {
        boolean bl2;
        boolean bl3;
        aaW aaW2;
        cb cb2 = new cb();
        float f = this.multiplier.floatValue();
        if (db.getInstance().fr().is1_17AndUp()) {
            f /= (float)cb2.getScaleFactor();
        }
        if (this.useGuiModScale.booleanValue() && (aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod()).isEnabled()) {
            f *= (float)F.ig((int)aaW2.aqg());
            if (aaW2.aqh() != 0.0) {
                f = (float)((double)f + (double)f * aaW2.aqh());
            }
        }
        float f2 = (float)db.minecraft.UH() / 2.0f;
        float f3 = (float)db.minecraft.UI() / 2.0f;
        if (this.thickness % 2.0f != 0.0f) {
            if (f2 % 2.0f == 0.0f) {
                f2 += 1.0f;
            }
            if (f3 % 2.0f == 0.0f) {
                f3 -= 1.0f;
            }
        }
        if (bl) {
            f2 = 0.0f;
            f3 = 0.0f;
            f = 1.0f;
        }
        db.iW.aes();
        boolean bl4 = bl3 = db.minecraft.getGameSettings().ahf() > 0;
        if (this.vanillaBlendering.isTrue() && (!bl3 || this.visibleThirdPerson.getValue().booleanValue())) {
            db.iW.adZ();
            db.iW.o(775, 769, 1, 0);
        }
        boolean bl5 = bl2 = this.isEnabled() && (bl3 && this.visibleThirdPerson.getValue() != false || !bl3 && (!db.minecraft.getGameSettings().isHideGUI() || this.visibleHideGui.getValue() != false));
        if (bl || bl2) {
            float f4;
            UI uI;
            Object object;
            float f5 = 1.0f / (float)cb.bCT();
            if (!bl && !db.getInstance().fr().is1_17AndUp()) {
                aF.glPushMatrix();
                aF.identity();
                aF.glScaled((double)f5, (double)f5, (double)1.0);
                aF.glTranslatef((float)0.0f, (float)0.0f, (float)-2000.0f);
            } else if (bl) {
                aF.glPushMatrix();
            }
            if (!bl && db.minecraft.getGameSettings().isHideGUI()) {
                object = ap.bBm();
                GL11.glClear((int)256);
                aF.matrixMode((int)5889);
                aF.identity();
                aF.glOrtho((float)0.0f, (float)((float)object[0]), (float)((float)object[1]), (float)0.0f, (float)1000.0f, (float)3000.0f);
                aF.matrixMode((int)5888);
                aF.identity();
                db.iW.s(0.0f, 0.0f, -2000.0f);
            }
            this.caB = this.shiftColor.isEnabled() && this.gameInstance.UP().Xs() < this.shiftThreshold.floatValue() * 2.0f ? this.shiftColor : this.crosshairColor;
            object = this.caB.Ay();
            float f6 = this.gap;
            Xw xw = db.minecraft.UU();
            if (!bl && xw != null && xw.ajU() == Xw.a.ENTITY) {
                uI = xw.ajV();
                if (uI.Wz() && this.highlightPlayer.getValue().booleanValue() && !uI.zM()) {
                    object = this.playerColor.Ay();
                } else if (uI.WA()) {
                    if (this.highlightHostile.getValue().booleanValue() && uI.WC() && !uI.zM()) {
                        object = this.hostileColor.Ay();
                    } else if (this.highlightPassive.getValue().booleanValue() && !uI.zM()) {
                        object = this.passiveColor.Ay();
                    }
                }
            }
            if (!bl) {
                float f7;
                if (!db.minecraft.UP().YD().isEmpty() && this.dynamicBow.getValue().booleanValue() && db.minecraft.UP().YD().kC().aaa() && db.minecraft.UP().YH() > 0) {
                    uI = db.minecraft.UP().YD();
                    f4 = db.minecraft.UP().YH();
                    if (!db.getInstance().fr().is1_14AndUp()) {
                        f4 = (float)uI.kC().a((Vg)uI, (UO)db.minecraft.UP()) - f4;
                    }
                    if ((f4 /= 20.0f) > 1.0f) {
                        f4 = 1.0f;
                    }
                    f6 = this.gap + (float)((int)((1.0f - f4) * (this.gap + 5.0f) * 2.0f));
                } else if (this.dynamicAttack.getValue().booleanValue() && (f7 = db.minecraft.UP().cf(db.minecraft.UR().ake())) != 0.0f) {
                    f6 = this.gap + (float)((int)((1.0f - f7) * (this.gap + 5.0f) * 2.0f));
                }
            }
            if (bl || !db.minecraft.getGameSettings().ahg() || db.minecraft.getGameSettings().ahg() && this.visibleDebugScreen.getValue().booleanValue()) {
                if (!bl && db.getInstance().fr().is1_17AndUp()) {
                    f2 = (float)cb2.bCO() / 2.0f;
                    f3 = (float)cb2.bCP() / 2.0f;
                }
                if (this.dot.getValue().booleanValue() && this.selected != b.DOT && this.selected != b.CIRCLE_DOT) {
                    U u = this.dotColor.Ay();
                    if (this.vanillaBlendering.isTrue()) {
                        u = W.ij((int)-1);
                        db.iW.adZ();
                        db.iW.o(775, 769, 1, 0);
                    }
                    f4 = f * this.dotSize.floatValue();
                    float f8 = f2 - f4 / 2.0f;
                    float f9 = f3 - f4 / 2.0f;
                    float f10 = f2 + f4 / 2.0f;
                    float f11 = f3 + f4 / 2.0f;
                    if (this.dotType == a.SQUARE) {
                        if (this.dotOutline.booleanValue()) {
                            ap.e((float)(f8 - this.outlineThickness.floatValue()), (float)(f9 - this.outlineThickness.floatValue()), (float)(f10 + this.outlineThickness.floatValue()), (float)(f11 + this.outlineThickness.floatValue()), (U)this.outlineColor.Ay(), (boolean)this.vanillaBlendering.isTrue());
                        }
                        ap.e((float)f8, (float)f9, (float)f10, (float)f11, (U)u, (boolean)this.vanillaBlendering.isTrue());
                    } else {
                        db.iW.adZ();
                        if (bl) {
                            f4 *= this.multiplier.floatValue();
                        }
                        if (db.getInstance().fr().is1_17AndUp()) {
                            float f12;
                            float f13;
                            int n;
                            float f14 = f8 + (f10 - f8) / 2.0f;
                            float f15 = f9 + (f11 - f9) / 2.0f;
                            if (!bl && this.thickness % 2.0f != 0.0f && this.multiplier.intValue() == 1) {
                                f14 -= 0.25f * f;
                                f15 += 0.25f * f;
                            }
                            int n2 = 30;
                            if (this.dotOutline.booleanValue()) {
                                db.ja.a(6, Wf.a.POSITION_COLOR);
                                db.ja.A((double)f14, (double)f3, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                for (n = 0; n <= n2; ++n) {
                                    f13 = (float)((double)f14 + (double)((f4 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * XG.sin((double)((double)(n * 2) * Math.PI / (double)n2)));
                                    f12 = (float)((double)f15 + (double)((f4 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * XG.cos((double)((double)(n * 2) * Math.PI / (double)n2)));
                                    db.ja.A((double)f13, (double)f12, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                }
                                db.ja.RH();
                            }
                            db.ja.a(6, Wf.a.POSITION_COLOR);
                            db.ja.A((double)f14, (double)f3, 0.0).p(u.getRed(), u.getGreen(), u.getBlue(), u.getAlpha()).endVertex();
                            for (n = 0; n <= n2; ++n) {
                                f13 = (float)((double)f14 + (double)(f4 / 2.0f) * XG.sin((double)((double)(n * 2) * Math.PI / (double)n2)));
                                f12 = (float)((double)f15 + (double)(f4 / 2.0f) * XG.cos((double)((double)(n * 2) * Math.PI / (double)n2)));
                                db.ja.A((double)f13, (double)f12, 0.0).p(u.getRed(), u.getGreen(), u.getBlue(), u.getAlpha()).endVertex();
                            }
                            db.ja.RH();
                        } else {
                            float f16 = 0.0f;
                            if (!bl && this.thickness % 2.0f != 0.0f) {
                                f16 = -0.5f / f;
                            }
                            float[] fArray = new float[]{f8 + (f10 - f8) / 2.0f + f16, f9 + (f11 - f9) / 2.0f};
                            if (this.dotOutline.booleanValue()) {
                                ap.b((float[])fArray, (float)(f4 + this.outlineThickness.floatValue() * 3.14f), (U)this.outlineColor.Ay(), (boolean)false, (boolean)this.vanillaBlendering.isTrue());
                            }
                            ap.b((float[])fArray, (float)f4, (U)u, (boolean)false, (boolean)this.vanillaBlendering.isTrue());
                        }
                    }
                }
                switch (ar.cbm[this.selected.ordinal()]) {
                    case 1: {
                        this.b(f2, f3, f, f6, (U)object, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case 2: {
                        this.c(f2, f3, f, f6, (U)object, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case 3: {
                        this.d(f2, f3, f, f6, (U)object, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case 4: {
                        this.a(f2, f3, f, f6, (U)object, false, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case 5: {
                        this.a(f2, f3, f, f6, (U)object, true, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case 6: {
                        this.a(f2, f3, f, (U)object, this.vanillaBlendering.isTrue(), false);
                        break;
                    }
                    case 7: {
                        this.a(f2, f3, f, (U)object, this.vanillaBlendering.isTrue(), true);
                        break;
                    }
                    case 8: {
                        this.a(f2, f3, f, f6, (U)object, this.vanillaBlendering.isTrue());
                    }
                }
            }
            if (bl || !db.getInstance().fr().is1_17AndUp()) {
                aF.glPopMatrix();
            }
        }
        if (this.vanillaBlendering.isTrue()) {
            db.iW.aea();
        }
        db.iW.aet();
    }

    private void a(float f, float f2, float f3, float f4, U u, boolean bl) {
        U u2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        FloatBuffer floatBuffer = db.je.createDirectFloatBuffer(16);
        db.iW.g(2850, floatBuffer);
        int n = (int)floatBuffer.get(1);
        float f5 = this.width * f3;
        float f6 = this.height * f3;
        float f7 = Math.min((float)n, this.thickness * f3 * 2.0f);
        float f8 = Math.min((float)n, this.outlineThickness.floatValue() * f3 * 2.0f);
        float f9 = (f4 *= f3) / 2.0f + f5 / 2.0f;
        float f10 = f4 + f6;
        float f11 = (float)Math.atan(f10 / f9);
        float f12 = (float)Math.cos(f11 / 2.0f) * f7 / 2.0f;
        float f13 = (float)Math.cos(f11 / 2.0f) * f8 / 2.0f;
        float f14 = f12 + f13;
        float f15 = f7 / 2.0f + f8 / 2.0f;
        float f16 = f7 / 4.0f + f8 / 4.0f;
        float[] fArray = new float[]{f, f2 - f4 - f6 / 2.0f, f - f4 - f5 / 2.0f, f2 + f4 + f6 / 2.0f, f - f4 - f5 / 2.0f, f2 + f4 + f6 / 2.0f, f + f4 + f5 / 2.0f, f2 + f4 + f6 / 2.0f, f + f4 + f5 / 2.0f, f2 + f4 + f6 / 2.0f, f, f2 - f4 - f6 / 2.0f};
        if (this.bee()) {
            ap.b((float[])fArray, (float)f7, (aCN)this.caB);
        } else {
            ap.a((float[])fArray, (float)f7, (U)u, (boolean)true, (boolean)bl);
        }
        if (f7 - 1.0f > 0.0f && !this.bee()) {
            ap.b((float[])new float[]{f, f2 - f4 - f6 / 2.0f, f - f4 - f5 / 2.0f, f2 + f4 + f6 / 2.0f, f + f4 + f5 / 2.0f, f2 + f4 + f6 / 2.0f}, (float)(f7 - 1.0f), (U)u, (boolean)true, (boolean)bl);
        }
        if (this.outline.getValue().booleanValue()) {
            ap.a((float[])new float[]{f - f4 - f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f + f16, f + f4 + f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f + f16, f + f4 + f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f + f16, f, f2 - f4 - f6 / 2.0f - f15, f - f4 - f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f + f16, f, f2 - f4 - f6 / 2.0f - f15}, (float)f8, (U)u2, (boolean)true, (boolean)bl);
            ap.a((float[])new float[]{f - f4 - f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f - f16, f + f4 + f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f - f16, f + f4 + f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f - f16, f, f2 - f4 - f6 / 2.0f + f15, f - f4 - f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f - f16, f, f2 - f4 - f6 / 2.0f + f15}, (float)f8, (U)u2, (boolean)true, (boolean)bl);
            if (f8 - 1.0f > 0.0f) {
                ap.b((float[])new float[]{f - f4 - f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f + f16, f + f4 + f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f + f16, f, f2 - f4 - f6 / 2.0f - f15}, (float)(f8 - 1.0f), (U)u2, (boolean)true, (boolean)bl);
                ap.b((float[])new float[]{f - f4 - f5 / 2.0f + f14, f2 + f4 + f6 / 2.0f - f16, f + f4 + f5 / 2.0f - f14, f2 + f4 + f6 / 2.0f - f16, f, f2 - f4 - f6 / 2.0f + f15}, (float)(f8 - 1.0f), (U)u2, (boolean)true, (boolean)bl);
            }
        }
    }

    private void a(float f, float f2, float f3, U u, boolean bl, boolean bl2) {
        U u2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        if (bl2) {
            float f4 = 4.0f + 3.0f * this.multiplier.floatValue() + (this.width + this.height) / 2.0f;
            if (this.outline.booleanValue()) {
                ap.b((float[])new float[]{f, f2}, (float)(f4 + this.outlineThickness.floatValue()), (U)u2, (boolean)true, (boolean)bl);
            }
            if (this.bee()) {
                float f5 = 1.0f;
                if (db.getInstance().fr().is1_17AndUp()) {
                    f5 = cb.bCT();
                }
                float f6 = f4 / 2.0f / f5;
                ap.e((float)f, (float)f2, (float)f6, (float)(f6 - 0.01f), (aCN)this.caB);
            } else if (db.getInstance().fr().is1_17AndUp()) {
                float f7 = f4 / 2.0f / (float)cb.bCT();
                gI.b((float)(f - f7), (float)(f2 - f7), (float)(f7 * 2.0f), (float)(f7 * 2.0f), (float)f7, (aCN)this.caB);
            } else {
                ap.b((float[])new float[]{f, f2}, (float)f4, (U)u, (boolean)true, (boolean)bl);
            }
        } else {
            float f8 = this.width / 2.0f * f3;
            float f9 = this.height / 2.0f * f3;
            if (this.bee()) {
                ap.d((float)(f - f8), (float)(f2 - f9), (float)(f + f8 + 1.0f), (float)(f2 + f9 + 1.0f), (aCN)this.caB);
            } else {
                ap.e((float)(f - f8), (float)(f2 - f9), (float)(f + f8 + 1.0f), (float)(f2 + f9 + 1.0f), (U)u, (boolean)bl);
            }
            if (this.outline.booleanValue()) {
                ap.b((float)(f - f8 - 1.0f), (float)(f2 - f9 - 1.0f), (float)(f + f8 + 1.0f), (float)(f2 + f9 + 1.0f), (U)u2, (float)(this.outlineThickness.floatValue() * f3), (boolean)bl);
            }
        }
    }

    private void a(float f, float f2, float f3, float f4, U u, boolean bl, boolean bl2) {
        U u2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        if (bl) {
            db.iW.aes();
            db.iW.s(f - 0.5f, f2, 0.0f);
            db.iW.A(45.0f, 0.0f, 0.0f, 1.0f);
            f = 0.0f;
            f2 = 0.0f;
        }
        float f5 = this.thickness / 2.0f * f3;
        float f6 = (this.outline.booleanValue() ? this.outlineThickness.floatValue() : 0.0f) * f3;
        float f7 = f4 * f3 + f5 + f6;
        float f8 = this.width * f3;
        float f9 = this.height * f3;
        this.a(f7 + f, -f5 + f2, f7 + f8 + f, f5 + f2, u, bl2, f6, u2);
        this.a(-f7 - f8 + f, -f5 + f2, -f7 + f, f5 + f2, u, bl2, f6, u2);
        this.a(-f5 + f, f7 + f2, f5 + f, f7 + f9 + f2, u, bl2, f6, u2);
        this.a(-f5 + f, -f7 - f9 + f2, f5 + f, -f7 + f2, u, bl2, f6, u2);
        if (bl) {
            db.iW.aet();
        }
    }

    private void a(float f, float f2, float f3, float f4, U u, boolean bl, float f5, U u2) {
        if (this.bee()) {
            ap.d((float)f, (float)f2, (float)f3, (float)f4, (aCN)this.caB);
        } else {
            ap.e((float)f, (float)f2, (float)f3, (float)f4, (U)u, (boolean)bl);
        }
        if (f5 > 0.0f) {
            ap.e((float)(f - f5), (float)(f2 - f5), (float)f, (float)(f4 + f5), (U)u2, (boolean)bl);
            ap.e((float)(f3 + f5), (float)(f2 - f5), (float)f3, (float)(f4 + f5), (U)u2, (boolean)bl);
            ap.e((float)f, (float)(f4 + f5), (float)f3, (float)f4, (U)u2, (boolean)bl);
            ap.e((float)f, (float)(f2 - f5), (float)f3, (float)f2, (U)u2, (boolean)bl);
        }
    }

    private void b(float f, float f2, float f3, float f4, U u, boolean bl) {
        float f5 = this.thickness * f3;
        float f6 = this.outlineThickness.floatValue() * f3;
        f4 *= f3;
        U u2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        FloatBuffer floatBuffer = db.je.createDirectFloatBuffer(16);
        db.iW.g(2850, floatBuffer);
        int n = (int)floatBuffer.get(1);
        if (f5 > (float)n) {
            f5 = n;
        }
        if (f6 > (float)n) {
            f6 = n;
        }
        if (this.bee()) {
            f5 = this.thickness * f3;
            ap.e((float)f, (float)f2, (float)f4, (float)f5, (aCN)this.caB);
        } else {
            ap.b((float)f, (float)f2, (float)f4, (float)f5, (U)u, (boolean)true, (boolean)bl);
        }
        if (this.outline.getValue().booleanValue()) {
            float f7 = (f5 + f6) / 3.0f;
            ap.b((float)f, (float)f2, (float)(f4 + f7), (float)f6, (U)u2, (boolean)true, (boolean)bl);
            ap.b((float)f, (float)f2, (float)(f4 - f7), (float)f6, (U)u2, (boolean)true, (boolean)bl);
        }
    }

    private void c(float f, float f2, float f3, float f4, U u, boolean bl) {
        U u2 = this.outlineColor.Ay();
        f -= 0.5f;
        f2 -= 0.5f;
        float f5 = f3 * this.thickness;
        float f6 = f3 * this.outlineThickness.floatValue();
        f4 *= f3;
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        if (this.outline.getValue().booleanValue()) {
            ap.a((float)(f - f4 + 1.0f), (float)(f2 - f4 + 1.0f), (float)(f + f4 - 1.0f), (float)(f2 + f4 - 1.0f), (U)u2, (float)f6, (boolean)bl);
            ap.b((float)(f - f4 - f5), (float)(f2 - f4 - f5), (float)(f + f4 + f5), (float)(f2 + f4 + f5), (U)u2, (float)f6, (boolean)bl);
        }
        if (this.bee()) {
            ap.d((float)(f - f4 - f5 + 1.0f), (float)(f2 - f4 - f5 + 1.0f), (float)(f + f4 + f5), (float)(f2 - f4 + 1.0f), (aCN)this.caB);
            ap.d((float)(f - f4 - f5 + 1.0f), (float)(f2 + f4), (float)(f + f4 + f5), (float)(f2 + f4 + f5), (aCN)this.caB);
            ap.d((float)(f - f4 - f5 + 1.0f), (float)(f2 - f4 + 1.0f), (float)(f - f4 + 1.0f), (float)(f2 + f4), (aCN)this.caB);
            ap.d((float)(f + f4), (float)(f2 - f4 + 1.0f), (float)(f + f4 + f5), (float)(f2 + f4), (aCN)this.caB);
        } else {
            ap.e((float)(f - f4 - f5 + 1.0f), (float)(f2 - f4 - f5 + 1.0f), (float)(f + f4 + f5), (float)(f2 - f4 + 1.0f), (U)u, (boolean)bl);
            ap.e((float)(f - f4 - f5 + 1.0f), (float)(f2 + f4), (float)(f + f4 + f5), (float)(f2 + f4 + f5), (U)u, (boolean)bl);
            ap.e((float)(f - f4 - f5 + 1.0f), (float)(f2 - f4 + 1.0f), (float)(f - f4 + 1.0f), (float)(f2 + f4), (U)u, (boolean)bl);
            ap.e((float)(f + f4), (float)(f2 - f4 + 1.0f), (float)(f + f4 + f5), (float)(f2 + f4), (U)u, (boolean)bl);
        }
        db.iW.ci(2.0f);
    }

    private void d(float f, float f2, float f3, float f4, U u, boolean bl) {
        f4 = Math.max(1.0f, f4);
        int n = (int)(this.width * f3);
        int n2 = (int)(this.height * 2.0f * f3);
        U u2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            u = W.ij((int)-1);
            u2 = W.ij((int)-1);
        }
        float f5 = this.thickness * f3 * 2.0f;
        float f6 = this.outlineThickness.floatValue() * f3 * 2.0f;
        float f7 = f5 / 2.0f;
        float f8 = f6 / 2.0f;
        if (this.outline.getValue().booleanValue()) {
            ap.a((float)(f - (float)n - f4), (float)(f2 + (float)n2 + f8), (float)f, (float)(f2 + f8), (U)u2, (boolean)bl, (float)f6);
            ap.a((float)f, (float)(f2 + f8), (float)(f + (float)n + f4), (float)(f2 + (float)n2 + f8), (U)u2, (boolean)bl, (float)f6);
            ap.a((float)(f - (float)n - f4), (float)((f2 += f6 + f5) + (float)n2 + f8), (float)f, (float)(f2 + f8), (U)u2, (boolean)bl, (float)f6);
            ap.a((float)f, (float)(f2 + f8), (float)(f + (float)n + f4), (float)(f2 + (float)n2 + f8), (U)u2, (boolean)bl, (float)f6);
            float f9 = (float)Math.atan2((f2 -= f5) + f8 - (f2 + (float)n2 + f8), f - (f - (float)n - f4));
            float f10 = (float)((double)f8 * Math.tan(f9));
            ap.a((float)(f - (float)n - f4 - f8), (float)(f2 + (float)n2 + f7 - f10), (float)(f - (float)n - f4), (float)(f2 + (float)n2 + f7), (U)u2, (boolean)bl, (float)(f6 * 2.0f + f5));
            ap.a((float)(f + (float)n + f4), (float)(f2 + (float)n2 + f7), (float)(f + (float)n + f4 + f8), (float)(f2 + (float)n2 + f7 - f10), (U)u2, (boolean)bl, (float)(f6 * 2.0f + f5));
        }
        ap.a((float)(f - (float)n - f4), (float)(f2 + (float)n2 + f7), (float)f, (float)(f2 + f7), (U)u, (boolean)bl, (float)f5);
        ap.a((float)f, (float)(f2 + f7), (float)(f + (float)n + f4), (float)(f2 + (float)n2 + f7), (U)u, (boolean)bl, (float)f5);
    }

    @aBP
    public static void renderDefaultCrosshair(int n, int n2) {
        WC wC = db.minecraft.getGameSettings();
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && wC.ahf() > 0) {
            return;
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        aaW.b b2 = aaW.d((aaW.c)aaW.c.CROSSHAIR);
        boolean bl = aaW.b((aaW.b)b2);
        if (bl) {
            n = aaW.b((aaW.c)aaW.c.CROSSHAIR);
            n2 = aaW.c((aaW.c)aaW.c.CROSSHAIR);
            aF.glPushMatrix();
            aaW.a((aaW.c)aaW.c.CROSSHAIR);
        }
        db.minecraft.UT().k(n / 2 - 7, n2 / 2 - 7, 0, 0, 16, 16);
        if (bl) {
            aaW.eG((boolean)true);
            aF.glPopMatrix();
        }
    }

    @aBP
    public static void renderDefaultCrosshair(int n, int n2, BiConsumer<Integer, Integer> biConsumer) {
        WC wC = db.minecraft.getGameSettings();
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && wC.ahf() > 0) {
            return;
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        aaW.b b2 = aaW.d((aaW.c)aaW.c.CROSSHAIR);
        boolean bl = aaW.b((aaW.b)b2);
        if (bl) {
            n = aaW.b((aaW.c)aaW.c.CROSSHAIR);
            n2 = aaW.c((aaW.c)aaW.c.CROSSHAIR);
            aF.glPushMatrix();
            aaW.a((aaW.c)aaW.c.CROSSHAIR);
        }
        biConsumer.accept(n, n2);
        if (bl) {
            aaW.eG((boolean)true);
            aF.glPopMatrix();
        }
    }

    private void beb() {
        aF.glPushMatrix();
        int n = cb.bCU();
        int n2 = cb.bCW();
        int n3 = n / 2 - 7;
        int n4 = n2 / 2 - 7;
        boolean bl = this.presetVanillaBlending.booleanValue();
        db.iW.aem();
        db.jl.lZ(this.currentCanvasCrosshair);
        db.iW.adT();
        db.iW.adZ();
        if (bl) {
            db.iW.o(775, 769, 1, 0);
        }
        W.a((U)U.cEf);
        db.iY.c(n3, n4, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
        W.a((U)U.cEf);
        db.iW.o(770, 771, 1, 0);
        db.iW.aea();
        aF.glPopMatrix();
    }

    private void gm(boolean bl) {
        aF.glPushMatrix();
        double d = cb.bCV();
        double d2 = cb.bCX();
        double d3 = 1.0;
        double d4 = 0.0;
        double d5 = 0.0;
        if (!bl) {
            switch (ar.aba[this.scale.ordinal()]) {
                case 1: {
                    d3 = db.minecraft.getGameSettings().aho();
                    if (d3 != 0.0) break;
                    d3 = 4.0;
                    break;
                }
                case 2: {
                    d3 = 1.5;
                    break;
                }
                case 3: {
                    d3 = 2.0;
                    break;
                }
                case 4: {
                    d3 = 3.0;
                }
            }
            d3 += this.bonusScale.doubleValue() * d3;
            d4 = d / 2.0 - 8.0 * d3;
            d5 = d2 / 2.0 - 8.0 * d3;
        }
        boolean bl2 = this.presetVanillaBlending.booleanValue();
        U u = this.presetColor.Ay();
        db.iW.aem();
        db.minecraft.UM().q(this.preset.getTexture());
        db.iW.adT();
        db.iW.adZ();
        if (bl2) {
            u = U.cEf;
            db.iW.o(775, 769, 1, 0);
        }
        if (this.presetColor.brj() && !bl2) {
            db.iW.dg(7425);
            db.iW.z(d4, d5, 0.0);
            db.iW.y(d3, d3, 1.0);
            gI.a((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)16.0f, (float)16.0f, (float)16.0f, (float)16.0f, (aCN)this.presetColor);
            db.iW.dg(7424);
        } else {
            W.a((U)u);
            db.iW.z(d4, d5, 0.0);
            db.iW.y(d3, d3, 1.0);
            db.iY.c(0, 0, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            W.a((U)U.cEf);
        }
        db.iW.o(770, 771, 1, 0);
        db.iW.aea();
        aF.glPopMatrix();
    }

    public void b(Preset preset) {
        qk qk2 = new qk(LC.b((String)"Delete Preset", (Object[])new Object[0]), LC.b((String)"Are you sure you want to delete this preset?", (Object[])new Object[0]), LC.b((String)"Yes", (Object[])new Object[0]), LC.b((String)"No", (Object[])new Object[0]), bl -> {
            if (bl.booleanValue()) {
                this.savedPresets.remove(preset);
                this.favouritesSaved.remove(preset);
                this.preset = (Preset)(this.savedPresets.isEmpty() ? cbf : this.savedPresets).get(0);
                db.getInstance().fI().e(db.getInstance().fI().Ac());
            }
        });
        db.getInstance().fI().a((yM)qk2, true);
    }

    public void bec() {
        this.currentCanvasCrosshair = null;
        this.cbh = null;
    }

    public void d(Ct.a a2) {
        this.currentCanvasCrosshair = a2.getKey();
        this.cbh = a2;
    }

    public Preset bed() {
        return this.preset;
    }

    public boolean bee() {
        return this.caB.bqU() == aCN.a.CHROMA && this.vanillaBlendering.isFalse();
    }

    public net.badlion.clientcommon.mods.render.crosshair.a bef() {
        return this.mode;
    }

    public net.badlion.clientcommon.mods.render.crosshair.b beg() {
        return this.scale;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float beh() {
        return this.gap;
    }

    public MutableDouble bei() {
        return this.bonusScale;
    }

    public az bej() {
        return this.visibleThirdPerson;
    }

    public String bek() {
        return this.currentCanvasCrosshair;
    }

    public Cs.a bel() {
        return this.mirrorType;
    }

    private /* synthetic */ void a(Ct.a a2, Cs cs) {
        String string = a2.getKey();
        Ct.a a3 = (Ct.a)this.aaN.CZ().get(string);
        if (a3 != null) {
            this.d(a3);
            this.cbk = true;
            db.getInstance().fI().e(cs.CU());
        }
    }

    private /* synthetic */ void a(Cs cs) {
        try {
            if (this.cbh == null) {
                Ct.a a2 = this.aaN.c(cs.CR(), cs.CS(), cs.CT());
                this.d(a2);
            } else {
                this.aaN.a(cs.CR(), cs.CS(), cs.CT(), this.cbh);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private /* synthetic */ void b(Cs cs) {
        this.bec();
        this.cbk = true;
        db.getInstance().fI().e(cs.CU());
    }

    private /* synthetic */ void a(Cs cs, Integer n) {
        cs.V(n.intValue(), n.intValue());
        this.canvasSize = n;
    }

    private /* synthetic */ void c(Cs cs) {
        if (this.cbk) {
            this.cbk = false;
            return;
        }
        if (this.cbh != null && Arrays.equals(this.cbh.Db(), cs.CR())) {
            return;
        }
        if (Arrays.stream(cs.CR()).allMatch(n -> n == 0)) {
            return;
        }
        db.getInstance().fI().a((yM)new CI(() -> {
            try {
                if (this.cbh == null) {
                    Ct.a a2 = this.aaN.c(cs.CR(), cs.CS(), cs.CT());
                    this.d(a2);
                } else {
                    this.aaN.a(cs.CR(), cs.CS(), cs.CT(), this.cbh);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }, () -> {}), true);
    }
}
