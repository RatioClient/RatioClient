/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.NB
 *  net.badlion.a.NB$b
 *  net.badlion.a.NB$c
 *  net.badlion.a.NF
 *  net.badlion.a.Nv
 *  net.badlion.a.Nw
 *  net.badlion.a.Nx
 *  net.badlion.a.Nz
 *  net.badlion.a.OP
 *  net.badlion.a.UP
 *  net.badlion.a.VQ
 *  net.badlion.a.VV
 *  net.badlion.a.Vw
 *  net.badlion.a.WF
 *  net.badlion.a.WY
 *  net.badlion.a.Xl
 *  net.badlion.a.Yl
 *  net.badlion.a.aCL
 *  net.badlion.a.aCN
 *  net.badlion.a.aCN$a
 *  net.badlion.a.aCU
 *  net.badlion.a.aEH
 *  net.badlion.a.aNH
 *  net.badlion.a.afa
 *  net.badlion.a.db
 *  net.badlion.clientcommon.hooks.f
 *  net.badlion.clientcommon.mods.render.aL
 *  net.badlion.clientcommon.mods.render.dg
 *  net.badlion.clientcommon.util.W
 *  net.badlion.clientcommon.util.aF
 *  net.badlion.clientcommon.util.aK
 *  net.badlion.clientcommon.util.bg
 *  net.badlion.clientcommon.util.h
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Vector2i
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.NB;
import net.badlion.a.NF;
import net.badlion.a.Nv;
import net.badlion.a.Nw;
import net.badlion.a.Nx;
import net.badlion.a.Nz;
import net.badlion.a.OP;
import net.badlion.a.UP;
import net.badlion.a.VQ;
import net.badlion.a.VV;
import net.badlion.a.Vw;
import net.badlion.a.WF;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yl;
import net.badlion.a.aCL;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aEH;
import net.badlion.a.aNH;
import net.badlion.a.afa;
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.f;
import net.badlion.clientcommon.mods.render.aL;
import net.badlion.clientcommon.mods.render.dg;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aK;
import net.badlion.clientcommon.util.bg;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public class Ny {
    private static final Logger LOGGER = LogManager.getLogger(Ny.class);
    public static float aAY = 0.0f;
    private final List<Nv> aqj = new ArrayList<Nv>();
    private boolean aAZ;
    private boolean aql = false;
    public final Nx aBa = new Nx();
    private int amM;
    private final bg aBb = new bg(34962, 35048);
    private final bg aBc = new bg(34962, 35048);
    private aK aqg;
    private aK aBd;
    private int aqh;
    private int aBe;
    private int aBf;
    private int aBg;
    private int aBh;
    private int aBi;
    private int aBj;
    private int aBk;
    private int atT;
    private int auf;
    private int aBl;
    private int aBm;
    private static final Matrix4f aBn = new Matrix4f();
    private final FloatBuffer aBo = Ny.createDirectFloatBuffer(16);
    private final OP dS;
    private boolean Za = false;
    Vector2i aBp;
    List<NB.c> aBq = new ArrayList<NB.c>();
    List<NB.b> aBr = new ArrayList<NB.b>();
    List<Nw> aBs = new ArrayList<Nw>();
    private int aBt = -1;

    public Ny() {
        if (!db.iW.aeC()) {
            this.dS = null;
            return;
        }
        this.dS = new OP(Nz.getVertexShader(), Nz.getFragmentShader(), false, false, false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.aqh = 0;
        this.aqg = new aK();
        this.aqg.flip();
        this.aBd = new aK();
        this.aBd.flip();
        this.amM = GL30.glGenVertexArrays();
        GL30.glBindVertexArray((int)this.amM);
        this.aBb.aWD();
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)28, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL30.glVertexAttribIPointer((int)1, (int)1, (int)5125, (int)28, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)28, (long)16L);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5121, (boolean)true, (int)28, (long)24L);
        this.aBt = GL11.glGenTextures();
        GL11.glBindTexture((int)35882, (int)this.aBt);
        GL15.glBindBuffer((int)34962, (int)this.aBc.byK());
        GL31.glTexBuffer((int)35882, (int)34836, (int)this.aBc.byK());
        GL11.glBindTexture((int)35882, (int)0);
        int n = this.dS.getProgram();
        GL20.glBindAttribLocation((int)n, (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)n, (int)1, (CharSequence)"flags");
        GL20.glBindAttribLocation((int)n, (int)2, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)n, (int)3, (CharSequence)"vertexColor");
        this.dS.RE();
        this.dS.enable();
        this.aBe = GL20.glGetUniformLocation((int)n, (CharSequence)"projectionMatrix");
        this.aBf = GL20.glGetUniformLocation((int)n, (CharSequence)"modelViewMatrix");
        this.aBg = GL20.glGetUniformLocation((int)n, (CharSequence)"playerRotation");
        this.aBh = GL20.glGetUniformLocation((int)n, (CharSequence)"alphaMod");
        this.aBi = GL20.glGetUniformLocation((int)n, (CharSequence)"time");
        this.aBj = GL20.glGetUniformLocation((int)n, (CharSequence)"fogStart");
        this.aBk = GL20.glGetUniformLocation((int)n, (CharSequence)"fogEnd");
        this.atT = GL20.glGetUniformLocation((int)n, (CharSequence)"fogColor");
        if (!db.getInstance().fr().is1_17AndUp()) {
            this.auf = GL20.glGetUniformLocation((int)n, (CharSequence)"fogType");
            this.aBl = GL20.glGetUniformLocation((int)n, (CharSequence)"fogDensity");
        } else {
            this.aBm = GL20.glGetUniformLocation((int)n, (CharSequence)"doFog");
        }
        int n2 = GL20.glGetUniformLocation((int)n, (CharSequence)"ourTexture");
        int n3 = GL20.glGetUniformLocation((int)n, (CharSequence)"icons");
        int n4 = GL20.glGetUniformLocation((int)n, (CharSequence)"lightMapTexture");
        int n5 = GL20.glGetUniformLocation((int)n, (CharSequence)"offsetsTexture");
        GL20.glUniform1i((int)n2, (int)0);
        GL20.glUniform1i((int)n4, (int)1);
        GL20.glUniform1i((int)n3, (int)2);
        GL20.glUniform1i((int)n5, (int)3);
        GL30.glBindVertexArray((int)db.iW.aeI());
        this.aBb.restore();
        this.dS.disable();
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl) {
        boolean bl2 = h.cCx;
        h.cCx = true;
        this.a(uUID, nv, xl, d, d2, d3, bl, db.minecraft.UO().g(xl));
        h.cCx = bl2;
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, int n, boolean bl) {
        boolean bl2 = h.cCx;
        h.cCx = true;
        this.a(uUID, nv, xl, d, d2, d3, bl, db.minecraft.UO().g(xl), n);
        h.cCx = bl2;
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, int n, boolean bl, boolean bl2) {
        boolean bl3 = h.cCx;
        h.cCx = true;
        this.a(uUID, nv, xl, d, d2, d3, bl, db.minecraft.UO().g(xl), n, bl2, bl);
        h.cCx = bl3;
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n) {
        this.a(uUID, nv, xl, d, d2, d3, bl, n, 0x20FFFFFF);
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n, boolean bl2) {
        this.a(uUID, nv, xl, d, d2, d3, bl, n, 0x20FFFFFF, bl2);
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n, int n2) {
        this.a(uUID, nv, xl, d, d2, d3, bl, n, n2, false, false);
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n, int n2, boolean bl2) {
        this.a(uUID, nv, xl, d, d2, d3, bl, n, n2, false, bl2);
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n, int n2, boolean bl2, boolean bl3) {
        int n3 = aF.cGd.y << 16 | aF.cGd.x;
        this.a(uUID, nv, xl, d, d2, d3, bl, n, n2, bl2, bl3, n3);
    }

    public void a(UUID uUID, Nv nv, Xl xl, double d, double d2, double d3, boolean bl, int n, int n2, boolean bl2, boolean bl3, int n3) {
        int n4;
        boolean bl4;
        boolean bl5;
        int n5;
        if (db.jA != null && db.jA.ei()) {
            return;
        }
        aL aL2 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
        if (aL2.useFullbright()) {
            n3 = 0xF000F0;
        }
        this.aqj.add(nv);
        Vw vw = db.minecraft.getRenderManager();
        d += vw.acs();
        d2 += vw.act();
        d3 += vw.acu();
        d2 += (double)aAY;
        NB nB = (NB)nv.cIE;
        int n6 = db.minecraft.UR().akd();
        afa afa2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        aCN aCN2 = afa2.Ic();
        boolean bl6 = afa2.awH();
        if (dg.ceP && dg.bgu().bgt().isFalse()) {
            n5 = 0;
            bl5 = false;
        } else if (afa2.isEnabled()) {
            if (aCN2.isEnabled()) {
                n5 = aCN2.brc();
                bl5 = aCN2.bqU() == aCN.a.CHROMA;
            } else {
                n5 = 0;
                bl5 = false;
            }
        } else {
            n5 = 0x3F000000;
            bl5 = false;
        }
        afa afa3 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        boolean bl7 = bl4 = afa3.isEnabled() && afa3.awJ().isEnabled() && bl && uUID.equals(afa.awU());
        if (bl4 && !xl.ajp().contains(WY.stripColorCodesIncludingInvalid((String)afa.getSelfName()))) {
            bl4 = false;
        }
        if (nB == null) {
            nB = new NB(xl, 0, 0, n, n2, bl6, bl2, d, d2, d3, n6, bl ? this.k(uUID) : null, n5, bl5, aEH.b((UUID)uUID, (boolean)bl3), n3, bl4);
            nv.cIE = nB;
        } else {
            n4 = nB.a(xl, 0, 0, n, n2, false, bl6, bl2, d, d2, d3, n6, bl ? this.k(uUID) : null, n5, bl5, aEH.b((UUID)uUID, (boolean)bl3), n3, bl4);
            if (n4 != 0) {
                this.aql = true;
            }
        }
        if (nB.QF() != null && !nB.QF().isEmpty()) {
            this.aBq.addAll(nB.QF());
        }
        if (nB.QG() != null && !nB.QG().isEmpty()) {
            this.aBr.addAll(nB.QG());
        }
        if (nB.aBC != null) {
            this.aBs.add(nB.aBC);
        }
        if ((n4 = f.yi()) - 1 != nB.aBN) {
            this.aql = true;
        }
        nB.aBN = n4;
    }

    public aCL k(UUID uUID) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
            return null;
        }
        List list = db.getInstance().eY().a(uUID, aNH.INSIDER_NAMETAG_BORDER);
        if (list != null && !list.isEmpty()) {
            return ((aCU)list.get(0)).brz();
        }
        return null;
    }

    public void render() {
        Object object;
        if (this.dS == null || this.dS.getProgram() == -1 || this.aqj.isEmpty() && !this.aAZ) {
            return;
        }
        if (this.aql || this.aAZ || this.Qw()) {
            this.Qv();
            this.gt();
            this.aql = false;
        }
        this.aAZ = false;
        this.dS.enable();
        this.updateUniforms();
        db.minecraft.UO().abY();
        db.iW.dh(33987);
        db.iW.aem();
        GL11.glBindTexture((int)35882, (int)this.aBt);
        db.iW.dh(33986);
        db.iW.aem();
        GL11.glBindTexture((int)35866, (int)this.aBa.Qs());
        db.iW.dh(33985);
        db.iW.aem();
        aF.bindLightmap();
        db.iW.dh(33984);
        GL30.glBindVertexArray((int)this.amM);
        db.iW.aem();
        db.iW.dM(false);
        db.iW.adX();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        db.iW.i(516, 0.0f);
        GL20.glUniform1f((int)this.aBh, (float)0.125f);
        if (db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1i((int)this.aBm, (int)0);
            int n = this.aqh / 4 * 6;
            object = db.jh.dc(n);
            GL15.glBindBuffer((int)34963, (int)((Integer)object.getA()));
            GL11.glDrawElements((int)4, (int)n, (int)((Integer)object.getB()), (long)0L);
            GL20.glUniform1i((int)this.aBm, (int)1);
            db.iW.adY();
            db.iW.dM(true);
            GL20.glUniform1f((int)this.aBh, (float)1.0f);
            GL11.glDrawElements((int)4, (int)n, (int)((Integer)object.getB()), (long)0L);
        } else {
            GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
            db.iW.adY();
            db.iW.dM(true);
            GL20.glUniform1f((int)this.aBh, (float)1.0f);
            GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
        }
        GL30.glBindVertexArray((int)db.iW.aeI());
        this.dS.disable();
        GL20.glUseProgram((int)db.iW.aeL());
        this.aAZ = !this.aqj.isEmpty();
        this.aqj.clear();
        db.iW.i(516, 0.1f);
        db.iW.dh(33987);
        db.iW.aen();
        GL11.glBindTexture((int)35882, (int)0);
        db.iW.dh(33986);
        db.iW.aen();
        db.iW.dh(33984);
        if (db.getInstance().fr().is1_16()) {
            aF.matrixToBuffer((int)5888);
            db.iW.c(aF.getMatrixBuffer((int)5888));
        }
        List<NB.c> list = this.aBq;
        list.forEach(NB.c::render);
        list.clear();
        object = this.aBr;
        object.forEach(NB.b::render);
        object.clear();
        List<Nw> list2 = this.aBs;
        list2.forEach(Nw::render);
        list2.clear();
        if (db.getInstance().fr().is1_16()) {
            db.iW.aer();
        }
        db.iW.dh(33985);
        db.iW.aen();
        db.iW.dh(33984);
    }

    private void Qt() {
        if (!db.minecraft.getGameSettings().agu() || db.iX == null) {
            return;
        }
        VV vV = db.iX.afc();
        if (vV != null) {
            VV vV2 = db.minecraft.Vv();
            db.iX.a(vV, vV2);
        }
    }

    private void gt() {
        if (this.aBp == null) {
            this.Qv();
        }
        this.aqg.clear();
        this.aqh = 0;
        this.aBd.clear();
        int n = 0;
        float[] fArray = new float[32];
        int n2 = 0;
        for (Nv nv : this.aqj) {
            NB nB = (NB)nv.cIE;
            NF nF = nB.QD();
            fArray[n2] = (float)(nF.getX() - (double)(this.aBp.x * 16));
            fArray[n2 + 1] = (float)nF.getY();
            fArray[n2 + 2] = (float)(nF.lg() - (double)(this.aBp.y * 16));
            fArray[n2 + 3] = W.ip((int)nB.QB());
            if ((n2 += 4) == 32) {
                this.aBd.d(fArray);
                n2 = 0;
            }
            this.aqg.d(nB.getData(n));
            this.aqh += nB.NC() * 4;
            ++n;
        }
        if (n2 != 0) {
            this.aBd.a(fArray, 0, n2);
        }
        this.aBd.flip();
        this.aqg.flip();
        this.aBb.d(this.aqg.bBz());
        this.aBc.d(this.aBd.bBz());
        this.aBb.restore();
    }

    public static ByteBuffer cl(int n) {
        return ByteBuffer.allocateDirect(n).order(ByteOrder.nativeOrder());
    }

    public static FloatBuffer createDirectFloatBuffer(int n) {
        return Ny.cl(n << 2).asFloatBuffer();
    }

    private void updateUniforms() {
        aF.matrixToBuffer((int)5889);
        db.jh.glUniformMatrix4(this.aBe, false, aF.getMatrixBuffer((int)5889));
        aF.matrixToBuffer((int)5888);
        db.jh.glUniformMatrix4(this.aBf, false, aF.getMatrixBuffer((int)5888));
        float f2 = (float)Math.toRadians(-db.minecraft.getRenderManager().acy());
        float f3 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
        Vw vw = db.minecraft.getRenderManager();
        double d = (double)(this.aBp.x * 16) - vw.acs();
        double d2 = -vw.act();
        double d3 = (double)(this.aBp.y * 16) - vw.acu();
        aBn.identity();
        aBn.translate((float)d, (float)d2, (float)d3);
        aBn.rotate(f2, 0.0f, 1.0f, 0.0f);
        aBn.rotate(f3, 1.0f, 0.0f, 0.0f);
        this.aBo.position(0);
        db.jh.glUniformMatrix4(this.aBg, false, aBn.get(this.aBo));
        GL20.glUniform1f((int)this.aBi, (float)((float)(System.currentTimeMillis() % 1000L) / 1000.0f));
        GL20.glUniform4f((int)this.atT, (float)VQ.adD(), (float)VQ.adE(), (float)VQ.adF(), (float)VQ.adG());
        GL20.glUniform1f((int)this.aBj, (float)db.iW.aee());
        GL20.glUniform1f((int)this.aBk, (float)db.iW.aef());
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1i((int)this.auf, (int)(!VQ.adC() ? 0 : db.iW.aed().ordinal()));
            GL20.glUniform1f((int)this.aBl, (float)db.iW.aeg());
        } else {
            GL20.glUniform1i((int)this.aBm, (int)1);
        }
    }

    public boolean a(Nv nv) {
        if (this.dS == null) {
            return false;
        }
        Yl yl = db.getInstance().getActiveModProfile();
        return !this.Za && this.dS.getProgram() != -1 && yl.getBetterframesConfig().getFpsBoost().booleanValue() && !yl.getNameTags().isBadlionFont() && !yl.getNameTags().awQ() && db.minecraft.UP() != null && !db.minecraft.UP().a(db.minecraft.Ve().acp()) && db.iW.aeu() && db.iW.aeA() && !WF.aif() && db.minecraft.UO().acd();
    }

    public boolean Qu() {
        return this.Za;
    }

    public void cfr_renamed_0(boolean bl) {
        this.Za = bl;
    }

    public void Qv() {
        UP uP = db.minecraft.UP();
        if (uP != null) {
            int n = Math.max(16, db.minecraft.getGameSettings().agq()) * 16 * 2;
            int n2 = uP.Ze() - n;
            int n3 = uP.Zf() - n;
            this.aBp = new Vector2i(n2, n3);
        }
    }

    public boolean Qw() {
        if (this.aBp == null) {
            return true;
        }
        UP uP = db.minecraft.UP();
        int n = Math.max(16, db.minecraft.getGameSettings().agq()) * 16;
        int n2 = Math.abs(uP.Ze() - this.aBp.x);
        int n3 = Math.abs(uP.Zf() - this.aBp.y);
        return n2 < n || n3 < n;
    }

    public Nx Qx() {
        return this.aBa;
    }
}
