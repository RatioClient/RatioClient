/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.badlion.a.AC
 *  net.badlion.a.AO
 *  net.badlion.a.Ab
 *  net.badlion.a.Ae
 *  net.badlion.a.Ae$a
 *  net.badlion.a.Ah
 *  net.badlion.a.Ak
 *  net.badlion.a.Ay
 *  net.badlion.a.Fi
 *  net.badlion.a.Gv
 *  net.badlion.a.II
 *  net.badlion.a.IJ$a
 *  net.badlion.a.Jc
 *  net.badlion.a.Kb
 *  net.badlion.a.Kj
 *  net.badlion.a.Kp
 *  net.badlion.a.Ku
 *  net.badlion.a.Kw
 *  net.badlion.a.LC
 *  net.badlion.a.MG
 *  net.badlion.a.No
 *  net.badlion.a.Np
 *  net.badlion.a.Ns
 *  net.badlion.a.WY
 *  net.badlion.a.Wr
 *  net.badlion.a.Ws
 *  net.badlion.a.aCN
 *  net.badlion.a.ayV
 *  net.badlion.a.dE
 *  net.badlion.a.db
 *  net.badlion.a.gP
 *  net.badlion.a.jn$a
 *  net.badlion.a.mk
 *  net.badlion.a.pJ
 *  net.badlion.a.qM
 *  net.badlion.a.qk
 *  net.badlion.a.wx
 *  net.badlion.a.yM
 *  net.badlion.a.yQ
 *  net.badlion.a.yV
 *  net.badlion.a.yZ
 *  net.badlion.a.yd
 *  net.badlion.a.ye
 *  net.badlion.a.yk
 *  net.badlion.a.yo
 *  net.badlion.a.yr
 *  net.badlion.a.ys
 *  net.badlion.a.zC
 *  net.badlion.a.za
 *  net.badlion.a.zd
 *  net.badlion.a.zt
 *  net.badlion.a.zu
 *  net.badlion.clientcommon.cef.b
 *  net.badlion.clientcommon.util.cx
 *  net.badlion.clientcommon.util.m
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ak;
import net.badlion.a.Ay;
import net.badlion.a.Fi;
import net.badlion.a.Gv;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jc;
import net.badlion.a.Kb;
import net.badlion.a.Kj;
import net.badlion.a.Kp;
import net.badlion.a.Ku;
import net.badlion.a.Kw;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.Np;
import net.badlion.a.Ns;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.Ws;
import net.badlion.a.aCN;
import net.badlion.a.ayV;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.jn;
import net.badlion.a.mk;
import net.badlion.a.pJ;
import net.badlion.a.qM;
import net.badlion.a.qk;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yV;
import net.badlion.a.yZ;
import net.badlion.a.yd;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.yo;
import net.badlion.a.yr;
import net.badlion.a.ys;
import net.badlion.a.zC;
import net.badlion.a.za;
import net.badlion.a.zd;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.m;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yc
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(yc.class);
    public static boolean Sv = false;
    private static boolean Sw = false;
    private static boolean Sx = true;
    private static boolean Sy = false;
    private static boolean Sz = false;
    private static boolean SA = false;
    private final zC SB;
    private final Gv<?> SD;
    private final zt SF;
    private final zt SG;
    private final zt SI;
    private final zt SJ;
    protected AC<?> SK;
    protected II SL;
    protected zu<?> SM;
    private boolean init = false;
    private int Lk;
    private int step;

    public yc() {
        this.aI(false);
        this.aN(true);
        this.aM(true);
        if (!db.getInstance().fu().hK().booleanValue()) {
            Sx = false;
        }
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[4];
        this.SG = this.ys();
        zuArray2[0] = this.SG;
        this.SI = this.yr();
        zuArray2[1] = this.SI;
        this.SJ = this.yo();
        zuArray2[2] = this.SJ;
        zu[] zuArray3 = new zu[1];
        zu[] zuArray4 = new zu[1];
        this.SD = this.yu();
        zuArray4[0] = this.SD;
        this.SB = (zC)((zC)new zC().bT("amm-slider-container")).d((cx)new yd(this)).d(zuArray4);
        zuArray3[0] = this.SB;
        zuArray2[3] = ((zt)new zt().bT("full-screen-right-anchor")).d(zuArray3);
        zuArray[0] = this.yn().d(zuArray2);
        this.SF = this.yt();
        zuArray[1] = this.SF;
        this.c(zuArray);
        this.bQ("title-menu");
        this.yx();
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public static void ym() {
        Sw = true;
    }

    protected zu<?> yn() {
        return new zt().bT("full-screen-anchor-corners");
    }

    protected zt yo() {
        return (zt)((zt)new zt().bT("full-screen-bottomleft-anchor")).y(m.bAi() ? this.yp() : this.yq());
    }

    protected zu<?> yp() {
        return ((AC)((AC)new AC("amm-advent", gP.we).f(() -> {
            dE dE2 = db.getInstance().fu();
            dE2.b(Long.valueOf(System.currentTimeMillis()));
            db.minecraft.dI("https://client.badlion.net/advent-calendar");
        })).c(() -> {
            dE dE2 = db.getInstance().fu();
            Long l = dE2.hV();
            if (l == null) {
                return true;
            }
            Date date = new Date(l);
            return !m.l((Date)date);
        })).c((yV)new yZ(300L, 100L));
    }

    protected zu<?> yq() {
        this.SM = ((Ah)new Ah(LC.b((String)"Badlion Client {0}", (Object[])new Object[]{db.minecraft.getVersionName()})).bT("amm-client-version")).c((yV)new yZ(300L, 100L));
        return this.SM;
    }

    protected zt yr() {
        String string = db.minecraft.lT().getUsername();
        boolean bl = string.startsWith("BadlionEvent");
        return (zt)((zt)new zt().bT("full-screen-right-anchor")).d(new zu[]{bl ? null : ((Ak)((Ak)new Ak(db.minecraft.lT()).bT("amm-alt")).c((yV)new yZ(300L, 100L))).c((yV)new za(100.0f, 0.0f, 500L))});
    }

    protected zt ys() {
        zu[] zuArray = new zu[1];
        this.SL = (II)new II(LC.b((String)"Advanced Settings", (Object[])new Object[0]), new String[0]).a(IJ.a.LEFT);
        this.SK = (AC)((AC)((AC)((AC)new AC("lite-top-left-icon", gP.vA).c((yV)new yZ(300L, 100L))).c((yV)new za(-100.0f, 0.0f, 500L))).f(() -> {
            yQ yQ2 = db.getInstance().fI();
            yQ2.k(ys.class);
            this.X(true);
        })).b(Ae.a.BOTH).y((zu)this.SL);
        zuArray[0] = this.SK;
        return (zt)((zt)new zt().bT("full-screen-topleft-anchor")).d(zuArray);
    }

    public void X(boolean bl) {
        this.SM.bj(bl);
        this.SK.f(bl, true);
        if (!bl) {
            this.SL.cD(true);
        }
    }

    protected zt yt() {
        return this.bB("");
    }

    protected final zt bB(String string) {
        Ws ws = db.jd.abP().u(yQ.Aj());
        int n = 0;
        long l = 20L;
        return (zt)((zt)new zt().bT("full-screen-anchor-center-top")).d(new zu[]{((Fi)((Fi)((Fi)new Fi(true).bT("amm-logo")).c((yV)new yZ(300L, 200L))).c((yV)new za(0.0f, -100.0f, 500L, 100L))).aE(100.0f).aH(1), this.yv(), ((AO)((AO)new AO(string + "amm-big", LC.b((String)"Singleplayer", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> this.b((Wr)ws)), ((AO)((AO)((AO)new AO(string + "amm-big", LC.b((String)"Multiplayer", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> {
            this.close();
            db.getInstance().fI().k(pJ.class);
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Multiplayer Menu").Qr());
        })).y(((zt)new zt().a((Kj)new Kp(1.0f), (Kj)new Kp(1.0f))).y((zu)((Ay)((Ay)((Ay)((Ay)new Ay().bU("default-outline default-rounding")).a((Kw)new Ku(130.0f * Kb.DISPLAY_MULTIPLIER))).a((Kj)new Kp(56.0f), (Kj)new Kp(50.0f))).d(new zu[]{(zu)((Ab)((Ab)new Ab().a(new aCN(-13026502))).M(1.0f)).L(1.0f), (zu)((Ae)((Ae)new Ae(gP.vt).a(WY.WHITE.getModColor())).a((Kj)new Kp(26.0f), (Kj)new Kp(26.0f))).m(15.0f * Kb.DISPLAY_MULTIPLIER, 12.0f * Kb.DISPLAY_MULTIPLIER)})).f(() -> {
            if (MG.dh((String)"ShowPixelhostButton") || !b.gE()) {
                db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                db.minecraft.dI("https://badlion.pockethost.app/");
            } else {
                db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                db.getInstance().fI().c((yM)new ayV(null, "https://badlion.pockethost.app/"), true);
            }
        }))), db.getInstance().fR() ? ((AO)((AO)new AO(string + "amm-big", LC.b((String)"Realms", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n++ * l))).f(() -> {
            this.close();
            db.getInstance().getWrapper().openRealmsMenu();
        }) : null, ((zt)new zt().bT("amm-small-btn-anchor")).d(new zu[]{((AO)((AO)new AO(string + "amm-small", LC.b((String)"BLC Options", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> {
            yM yM2 = db.getInstance().fI().a(wx.rb(), true);
            yM2.g(yQ.Aj());
            this.close();
        }), ((AO)((AO)((AO)new AO(string + "amm-small", LC.b((String)"Cosmetics", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n++ * l))).a(db.getInstance().eY().bsP() ? new Jc() : null)).f(() -> {
            this.close();
            jn.a a2 = jn.a.YOUR_COSMETICS;
            if (MG.dh((String)"cosmetics_landing_page_store")) {
                a2 = jn.a.STORE;
            }
            yM yM2 = yQ.a((Class)yQ.Aj(), (jn.a)a2);
            db.getInstance().fI().a(yM2, true);
            db.getInstance().eY().hh(false);
            yc.a(a2);
        }), ((AO)((AO)new AO(string + "amm-small", LC.b((String)"Options", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> this.a((Wr)ws)), ((AO)((AO)new AO(string + "amm-small", LC.b((String)"Quit Game", (Object[])new Object[0])).c((yV)new yZ(300L, 100L + (long)n * l))).c((yV)new za(0.0f, 100.0f, 500L, (long)n * l))).f(() -> db.minecraft.shutdown())})});
    }

    public static void a(jn.a a2) {
        db.getInstance().fn().a(No.CLIENT_COSMETIC_WEB_STORE_OPEN, new Np().d("glowing_button", (Object)MG.dh((String)"new_cosmetics_glowing_button")).d("landing_page", (Object)a2.getNiceName()).Qr());
    }

    protected Gv<?> yu() {
        return (Gv)((Gv)new Gv(40.0f).bT("amm-image-ad")).aH(2);
    }

    protected zu<?> yv() {
        return ((Ah)((Ah)new Ah("BADLION CLIENT").bT("amm-logo-text")).c((yV)new yZ(300L, 100L))).c((yV)new za(0.0f, -100.0f, 500L));
    }

    protected void yw() {
        this.close();
        db.getInstance().fI().k(yQ.Al());
    }

    protected void yx() {
    }

    public void open() {
        super.open();
        if (Sx) {
            this.yz();
        }
        if (Sv) {
            db.getInstance().fI().l(yo.class);
            return;
        }
        dE dE2 = db.getInstance().fu();
        if (!Sw) {
            Set set = db.getInstance().fu().hs();
            HashSet<String> hashSet = new HashSet<String>();
            if (yk.imagePanels != null) {
                for (ye ye2 : yk.imagePanels.mainImagePanels) {
                    if (ye2.yR() || ye2.getTextureKey() == null) continue;
                    hashSet.add(ye2.yQ());
                }
            }
            boolean bl = false;
            int n = dE2.gZ();
            if (n > 1 && !set.equals(hashSet) || bl) {
                this.yw();
            }
            Sw = true;
            return;
        }
        this.yB();
        db.getInstance().fm().SO();
        if (db.getInstance().fh().o((yM)this)) {
            return;
        }
        if (db.getInstance().fh().n((yM)this)) {
            return;
        }
        this.yD().ifPresent(yr2 -> db.getInstance().fI().c((yM)yr2, true));
        if (dE2.gZ() == 1 && !qM.LF) {
            db.getInstance().fI().c((yM)new qM(), true);
            qM.LF = true;
        }
        if (db.getInstance().fr().isVersionDeprecated()) {
            db.getInstance().fI().a((yM)new qk(LC.b((String)"Supported Versions", (Object[])new Object[0]), LC.b((String)"This Minecraft version of the Badlion Client will be removed on March 12th 2024, please upgrade to the latest version. Thank you!", (Object[])new Object[0]), LC.b((String)"Ok", (Object[])new Object[0]), null, null), true);
        }
    }

    public void tick() {
        super.tick();
        if (!this.init && yk.imagePanels != null) {
            for (ye n2 : yk.imagePanels.bottomRightPanels) {
                this.SD.a(n2.getTextureKey().nz(), () -> {
                    try {
                        String string = ye2.bC("bottomright");
                        if (string != null && !string.isEmpty()) {
                            db.minecraft.dI(string);
                        }
                    }
                    catch (Exception exception) {
                        LOGGER.catching((Throwable)exception);
                    }
                });
            }
            boolean n = yk.imagePanels.bottomRightPanels.size() == 0;
            this.SD.bj(n);
            this.init = true;
        }
        if (this.init) {
            int n = 140;
            if (!this.SD.Fe().isEmpty()) {
                int n2 = this.step % this.SD.Fe().size();
                String string = (String)this.SD.Fe().get(n2);
                if (db.jl.md(string)) {
                    ++this.Lk;
                }
            }
            if (this.Lk >= n) {
                this.vH();
                this.Lk = 0;
            }
        }
    }

    public void render() {
        mk mk2;
        if (Sx && ((mk2 = (mk)db.getInstance().fI().r(mk.class)) == null || mk2.rA())) {
            this.yy();
            Sx = false;
        }
        super.render();
    }

    private void vH() {
        ++this.step;
        this.SD.aI((float)this.step);
    }

    private void yy() {
        this.m((zu<?>)this.SF);
        this.m((zu<?>)this.SG);
        this.m((zu<?>)this.SI);
        this.m((zu<?>)this.SJ);
    }

    private void m(zu<?> zu2) {
        for (zu zu3 : zu2.getChildren()) {
            zu3.AY();
            this.m(zu3);
        }
    }

    private void yz() {
        this.n((zu<?>)this.SF);
        this.n((zu<?>)this.SG);
        this.n((zu<?>)this.SI);
        this.n((zu<?>)this.SJ);
    }

    private void n(zu<?> zu2) {
        for (zu zu3 : zu2.getChildren()) {
            if (zu3 instanceof zd) {
                ((zd)zu3).setOpacity(0.0f);
            }
            this.n(zu3);
        }
    }

    private boolean yA() {
        return true;
    }

    private void yB() {
        dE dE2 = db.getInstance().fu();
        if (dE2.hY().isFalse()) {
            if (dE2.gZ() > 1) {
                db.getInstance().fI().f((yM)new qk(LC.b((String)"Raw Mouse Input", (Object[])new Object[0]), LC.b((String)"We recently added a new setting; 'Raw Mouse Input'!\nThis setting improves the accuracy of your mouse input and removes any previously added mouse acceleration.\n\nThe annoying bug from Vanilla Minecraft that would sometimes make your mouse spin randomly is also resolved by having this setting enabled.\n\nYou can disable this, although not recommended, in the 'General' category in the settings menu.", (Object[])new Object[0]), LC.b((String)"Continue", (Object[])new Object[0]), null, null));
            }
            dE2.hY().setValue(true);
        }
    }

    private void yC() {
        dE dE2 = db.getInstance().fu();
        if (!dE2.cfr_renamed_0().booleanValue() && dE2.gZ() >= 3) {
            db.getInstance().fI().a((yM)new qk(LC.b((String)"Store & Premium Survey", (Object[])new Object[0]), LC.b((String)"Your feedback is valuable to us as we continue to grow and improve. That's why we've created this Store and Premium survey to hear directly from you.", (Object[])new Object[0]), LC.b((String)"Enter", (Object[])new Object[0]), LC.b((String)"No Thanks", (Object[])new Object[0]), bl -> {
                if (bl.booleanValue()) {
                    db.minecraft.dI("https://www.surveymonkey.com/r/5TTKD85");
                }
            }).ar(false), true);
            dE2.cfr_renamed_0().setValue(true);
        }
    }

    private Optional<yr> yD() {
        JsonObject jsonObject = db.getInstance().fv().bpS();
        if (!jsonObject.has("name")) {
            return Optional.empty();
        }
        String string = jsonObject.get("name").getAsString();
        if (db.getInstance().fu().gR().equals(string)) {
            return Optional.empty();
        }
        return Optional.of(new yr((yM)this, jsonObject));
    }

    private /* synthetic */ void a(Wr wr) {
        this.close();
        db.minecraft.k(db.jd.abP().m(wr));
    }

    private /* synthetic */ void b(Wr wr) {
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Singleplayer").Qr());
        this.close();
        db.minecraft.k(db.jd.abP().o(wr));
    }

    static /* synthetic */ zC a(yc yc2) {
        return yc2.SB;
    }
}
