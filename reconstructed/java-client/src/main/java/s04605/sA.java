package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class sA extends yM {
   static He a(sA var0) {
      return var0.NB;
   }

   static He a(sA var0, He var1) {
      var0.NB = var1;
      return var1;
   }

   static String a(sA var0, agC.a var1) {
      return var0.a(var1);
   }

   static boolean b(sA var0) {
      return var0.ND;
   }

   static agw c(sA var0) {
      return var0.wt();
   }

   static Hq d(sA var0) {
      return var0.Nx;
   }

   static List e(sA var0) {
      return var0.Ny;
   }

   static void f(sA var0) {
      var0.wu();
   }

   private final Hq Nx;
   private final List<He> Ny = new ArrayList<>();
   private final zt Nz;
   private final Hs NA;
   private He NB;
   private He NC;
   private boolean ND;
   private float NF = 0.0F;
   private zt NG;
   private boolean NH = false;
   private boolean NI = false;

   public sA() {
      agf var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
      this.aK(false);
      this.aG(false);
      this.aH(false);
      this.aP(true);
      this.Nz = new zt()
         .bT("replay-timeline-menu-container")
         .d(
            new zu[]{
               new zt()
                  .bT("replay-timeline-menu-bar-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("replay-timeline-menu-bar-left-container")
                           .d(
                              new zu[]{
                                 ((AC)new AC(gP.xg).f(new sN(this))).i(new sB(this, var1)).bT("replay-timeline-menu-button"),
                                 new Hr(LC.b("Speed"), new sS(this))
                                    .bT("replay-timeline-menu-speed")
                                    .D(0.1F, 10.0F)
                                    .aM(0.1F)
                                    .aN(db.getInstance().fC().ayt().ayH())
                              }
                           ),
                        new zt().bT("replay-timeline-menu-bar-main-container").d(new zu[]{this.Nx = new Hq().I(new sT(this)).bT("replay-timeline-menu-bar")}),
                        new zt()
                           .bT("replay-timeline-menu-bar-right-container")
                           .d(
                              new zu[]{
                                 ((AC)((AC)new AC(gP.vx).f(new sU(this))).y(new II(LC.b("Replay Effects")).a(IJ.a.LEFT))).bT("replay-timeline-menu-button")
                              }
                           )
                     }
                  )
            }
         );
      this.Nz.l(this.ws());
      zt var2 = new zt().bT("replay-timeline-menu-slide-container").y(this.NA = new Hs().bT("replay-timeline-menu-slide"));
      this.NA
         .Et()
         .y(
            new zt()
               .bT("replay-timeline-menu-slide-content-wrapper")
               .d(
                  new zu[]{
                     this.d(var1.azH(), LC.b("Add Event Marker")),
                     this.d(var1.azI(), LC.b("Capture Thumbnail")),
                     this.d(var1.azJ(), LC.b("Clear Keyframes")),
                     this.d(var1.azK(), LC.b("Open Keyframe Presets")),
                     this.d(var1.azL(), LC.b("Play/Pause Replay")),
                     this.d(var1.azM(), LC.b("Player Overview")),
                     this.d(var1.azV(), LC.b("Toggle Path Preview")),
                     this.d(var1.azW(), LC.b("Toggle Path Directions")),
                     this.d(var1.azQ(), LC.b("Reset Camera Tilt")),
                     this.d(var1.azR(), LC.b("Roll Clockwise")),
                     this.d(var1.azS(), LC.b("Roll Counterclockwise")),
                     this.d(var1.azT(), LC.b("Synchronize Timeline")),
                     this.d(var1.azU(), LC.b("Toggle Lighting")),
                     this.d(var1.azO(), LC.b("ReplayMod Settings")),
                     this.d(var1.azP(), LC.b("Replay Effects Menu")),
                     this.d(var1.azX(), LC.b("Delete Selected Keyframes"))
                  }
               )
         );
      this.c(new zu[]{this.Nz, var2});
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public static boolean e(long var0) {
      return var0 < 0L || var0 > 259200000L;
   }

   private Collection<zu<?>> ws() {
      ArrayList var1 = new ArrayList();
      agf var2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
      age var3 = db.getInstance().fC().ayj();
      String var4 = "";
      float var5 = 7200.0F;
      this.NC = new He("", var5, new sW(this, var3)).a(new sV(this)).bT("replay-timeline-menu-bar");
      this.NB = this.NC;
      this.Ny.add(this.NC);
      var1.add(
         new zt()
            .bT("replay-timeline-menu-keyframe-bar-container")
            .d(
               new zu[]{
                  this.NG = new zt()
                     .bT("replay-timeline-menu-bar-left-container")
                     .d(
                        new zu[]{
                           ((AC)new AC(gP.xg).f(new sY(this, var2))).i(new sX(this)).bT("replay-timeline-menu-button"),
                           ((AC)new AC("replay-timeline-save-button", gP.vJ).f(new sC(this))).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.xf).f(new sE(this))).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.xd).f(new sG(this))).h(new sF(this)).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.xe).f(new sI(this))).h(new sH(this)).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.xc).f(new sK(this))).h(new sJ(this)).bT("replay-timeline-menu-button")
                        }
                     ),
                  new zt().bT("replay-timeline-menu-bar-main-container").d(new zu[]{this.NC}),
                  new zt()
                     .bT("replay-timeline-menu-bar-right-container")
                     .d(
                        new zu[]{
                           ((AC)new AC(gP.vt).f(new sL(this))).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.vu).f(new sM(this))).bT("replay-timeline-menu-button"),
                           ((AC)new AC(gP.xl).f(new sO(this))).bT("replay-timeline-menu-button")
                        }
                     )
               }
            )
      );

      for (String var7 : var3.azj().keySet()) {
         if (!var7.isEmpty()) {
            He var8 = new He(var7, var5, new sQ(this, var3)).cs(false).a(new sP(this)).bT("replay-timeline-menu-bar");
            this.Ny.add(var8);
            var1.add(
               new zt()
                  .bT("replay-timeline-menu-keyframe-bar-container")
                  .d(
                     new zu[]{
                        new zt().bT("replay-timeline-menu-bar-left-container"),
                        new zt().bT("replay-timeline-menu-bar-main-container").d(new zu[]{var8}),
                        new zt().bT("replay-timeline-menu-bar-right-container")
                     }
                  )
            );
            if (var7.equals(var3.azm())) {
               this.NB = var8;
            }
         }
      }

      return var1;
   }

   @Override
   public void open() {
      super.open();
      this.a(db.getInstance().fC().ayj());
   }

   @Override
   public void close(boolean var1) {
      if (this.NH || !db.getInstance().fC().ayv()) {
         super.close(var1);
      }
   }

   @Override
   public void render() {
      if (!this.NI) {
         Wr var1 = db.minecraft.US();
         if ((var1 == null || var1.afJ() == Wk.REPLAY_EMPTY_MENU) && !db.getInstance().fI().p(rQ.class)) {
            super.render();
            agf var2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
            aga var3 = db.getInstance().fC().ayt();
            ahV var4 = db.getInstance().fC().wr();
            if (var3.isPaused() && var3.ayG() != this.Nx.getLongValue()) {
               this.Nx.aN((float)var3.ayG() / 1000.0F);
            }

            if (var3.ayV() == aig.PLAY || var2.azn().running) {
               this.Nx.aN((float)var3.ayG() / 1000.0F);
            }

            if (var2.azn().running) {
               this.NB.aN((float)var2.azn().getTime() / 1000.0F);
            } else if (var3.ayV() == aig.PLAY) {
               this.NB.aN((float)var3.ayG() / 1000.0F);
            }

            if (var4 != null && var4.aBL() != null) {
               boolean var5 = var4.aBL().dK();
               if (var5 != this.ND) {
                  this.ND = var5;
                  if (this.ND) {
                     this.NA.bj(db.minecraft.getGameSettings().isHideGUI());
                     this.Nz.bj(db.minecraft.getGameSettings().isHideGUI());
                  }
               }
            }

            LinkedHashMap var26 = new LinkedHashMap();
            HashMap var6 = new HashMap();
            int var7 = 0;

            for (Entry var9 : db.getInstance().fC().ayj().azj().entrySet()) {
               var6.put(var9.getKey(), var7);
               agC var10 = (agC)var9.getValue();
               var26.put(var9.getKey(), var10.aBj());
               var7++;
            }

            for (Entry var28 : (Iterable<Entry>) var26.entrySet()) {
                              for (ahC var11:  (Iterable<ahC>)((List)var28.getValue())) {
                  long var12 = (long)(this.NC.Gq() * 1000.0F);
                  long var14 = (long)(this.NC.Gp() * 1000.0F);
                  Integer var16 = (Integer)var6.get(var28.getKey());
                  Integer var17 = (Integer)var6.get(var11.getTarget());
                  if (var11.getTime() >= var12 && var11.getTime() <= var14 && var16 != null && var17 != null) {
                     He var18 = this.Ny.get(var16);
                     He var19 = this.Ny.get(var17);
                     float var20 = (float)var11.getTime() / (float)(var14 - var12);
                     float var21 = 5.0F;
                     float var22 = 2.0F;
                     float var23 = var19.getY() - var18.getY() + var21;
                     float var24 = var18.getX() + var18.getWidth() * var20 - var22 / 2.0F;
                     float var25 = var18.getY() + var21;
                     if (var23 < 0.0F) {
                        var25 += var23;
                        var23 = -var23;
                     }

                     gI.a(var24, var25, var22, var23, new aCN(-65536));
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (var3) {
         agf var5 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
         if (var5.azM().aa(var2)) {
            db.getInstance().fI().l(sr.class);
            return true;
         }

         if (var5.azK().aa(var2)) {
            db.getInstance().fI().l(rQ.class);
            return true;
         }

         if (var5.azJ().aa(var2)) {
            yM var6 = db.getInstance()
               .fI()
               .e(new qk(LC.b("Clear Keyframes"), LC.b("Are you sure you want to clear all keyframes?"), LC.b("Clear"), LC.b("Cancel"), new sR(this)));
            if (var6 != null) {
               var6.focus();
            }
         } else if (var5.azT().aa(var2)) {
            this.wv();
         } else if (var5.azH().aa(var2)) {
            this.ww();
         }

         if (var2 == db.jG.j(Xv.a.KEY_F1)) {
            this.NI = !this.NI;
         }
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public boolean aj(int var1) {
      int var2 = yQ.aD(db.minecraft.kY());
      int var3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
      if (this.NB.H(var2, var3)) {
         this.NF = this.NF - var1 * (this.NC.Gp() - this.NC.Gq()) * 5.0E-4F;
         this.wu();
      }

      return super.aj(var1);
   }

   public void bs(String var1) {
      for (He var3 : this.Ny) {
         if (var3.FK().equals(var1)) {
            this.NB = var3;
            break;
         }
      }
   }

   public void f(Class<? extends yM> var1) {
      this.NH = true;
      this.close();
      db.getInstance().fI().a(sA.class, var1);
   }

   private void a(age var1) {
      float var2 = var1.azi().ke() / 1000.0F;
      this.Nx.D(0.0F, var2);
      this.Nx.q(var1.azk());
      this.NB.aJ(var2);
   }

   private ahD az(int var1) {
      agC var2 = db.getInstance().fC().ayj().azl();
      ahE var3 = var2.getPaths().get(var1);
      ahD var4 = null;

      for (ahD var6 : var3.aAX()) {
         float var7 = (float)this.NB.getLongValue();
         float var8 = (float)var6.getTime();
         if (Math.abs(var7 - var8) < (this.NB.Gp() - this.NB.Gq()) * 1000.0F / 250.0F) {
            var4 = var6;
            break;
         }
      }

      return var4;
   }

   private agw wt() {
      UP var1 = db.minecraft.UP();
      Vector3dc var2;
      float var3;
      float var4;
      if (var1 != null) {
         var2 = var1.bU(1.0F);
         var3 = var1.WG();
         var4 = var1.WH();
      } else {
         var2 = new Vector3d(0.0, 0.0, 0.0);
         var3 = 0.0F;
         var4 = 0.0F;
      }

      return new agw(var2.x(), var2.y(), var2.z(), var3, var4, ahU.aBC());
   }

   private String a(agC.a var1) {
      if (var1 == agC.a.NO_TIMEFRAMES) {
         return LC.b("There must be at least two time keyframes!");
      } else if (var1 == agC.a.ILLEGAL_BACKWARD) {
         return LC.b("Time keyframes can't go backward!");
      } else {
         return var1 == agC.a.NO_CAMERA ? LC.b("There must be at least two camera keyframes!") : LC.b("Everything is OK.");
      }
   }

   private void wu() {
      this.NF = Math.max(0.0F, this.NF);
      float var1 = this.NC.Gp() - this.NC.Gq();
      this.NF = Math.min(this.NF, this.NC.FC() - var1);

      for (He var3 : this.Ny) {
         var3.D(this.NF, this.NF + var1);
      }
   }

   private void wv() {
      agC var1 = db.getInstance().fC().ayj().azl();
      ahD var2 = var1.b(var1.aAn(), this.NB.getLongValue());
      if (var2 != null) {
         float var3 = db.getInstance().fC().ayt().ayH();
         long var4 = var2.d(agD.bdX).get().intValue();
         long var6 = this.Nx.getLongValue() - var4;
         if (var6 > 0L) {
            this.NB.aN((float)(var2.getTime() + (long)((float)var6 * var3)) / 1000.0F);
         }
      } else {
         this.NB.aN(this.Nx.getValue());
      }
   }

   private void ww() {
      ahU var1 = db.getInstance().fC().wr().aBO();
      agw var2 = this.wt();
      agO var3 = new agO();
      var3.eW((int)this.Nx.getLongValue());
      var3.B(var2.bdI.x);
      var3.C(var2.bdI.y);
      var3.D(var2.bdI.z);
      var3.cQ(var2.bdJ.aAc());
      var3.setPitch(var2.bdJ.aAd());
      if (var1 != null) {
         var3.cR(ahU.aBC());
      }

      List var4 = db.getInstance().fC().ayj().azk();
      if (!var4.contains(var3)) {
         var4.add(var3);
      }
   }

   private zt d(gm var1, String var2) {
      return new zt()
         .bT("replay-timeline-menu-slide-entry")
         .d(new zu[]{new Fe(var1, LC.translate(agf.bdv)).bT("replay-timeline-menu-slide-keybind"), new Ah(var2).bT("replay-timeline-menu-slide-text")});
   }

   public void wx() {
      He var1 = this.wy();
      agC var2 = db.getInstance().fC().ayj().gc(var1.FK());
      Iterator var3 = var1.FF().iterator();

      while (var3.hasNext()) {
         ahF var4 = (ahF)var3.next();
         if (var4 instanceof ahD) {
            ahD var5 = (ahD)var4;
            if (var5.aAV().contains(agD.bdX)) {
               var2.b(var2.aAn(), var5);
            } else {
               var2.b(var2.aAo(), var5);
            }

            var3.remove();
         }
      }
   }

   public He wy() {
      return this.NB;
   }

   public zt wz() {
      return this.NG;
   }

   public Hq wA() {
      return this.Nx;
   }

   public List<He> wB() {
      return this.Ny;
   }
}
