package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public class pJ extends yM implements pG {
   private static final pI Ky = new pI();
   private final Map<String, List<Go<?>>> Kz = new HashMap<>();
   private final Map<VJ, Gj> KA = new LinkedHashMap<>();
   private final dE badlionSettings;
   private final zt KB;
   private final CY KC;
   private final Ab<?> KD;
   private final zV KE;
   private final Ab<?> KF;
   private boolean KG = true;
   private VK jf;
   private String KH = "";
   private HJ Ko;

   public pJ() {
      this(db.minecraft.kA() == null ? yQ.Aj() : yQ.Am());
   }

   public pJ(Class<? extends yM> var1) {
      this.jf = db.jf;
      this.jf.init();
      this.badlionSettings = db.getInstance().fu();
      this.g(var1);
      this.aN(true);
      this.aM(true);
      String var2 = "";
      if (db.eX()) {
         var2 = "lite-";
      }

      zu var3 = ((Ab)new Ab().bT("multiplayer-menu-server-wrapper"))
         .d(
            new zu[]{
               this.KD = new Ab<Ab<Ab<?>>>()
                  .bT("multiplayer-menu-server-listing-container")
                  .y(
                     ((Ab)new Ab().bT("multiplayer-menu-server-listing-title-container"))
                        .d(new zu[]{new Ah(LC.b("Play Multiplayer")).bT("multiplayer-menu-server-listing-title")})
                  )
            }
         );
      if (MG.dh("pockethost_servers")) {
         this.KD
            .y(
               ((Ab)new Ab().bT("multiplayer-menu-server-listing-header-buttons-container"))
                  .d(
                     new zu[]{
                        ((IH)new IH(var2 + "multiplayer-menu-server-listing-header", (String)null, LC.b("My Servers")).f(() -> this.b(aBW.OWN)))
                           .s(() -> this.badlionSettings.hx() == aBW.OWN),
                        ((IH)new IH(var2 + "multiplayer-menu-server-listing-header", (String)null, LC.b("Pockethost")).f(() -> this.b(aBW.POCKETHOST)))
                           .s(() -> this.badlionSettings.hx() == aBW.POCKETHOST)
                     }
                  )
            );
      }

      this.KD
         .d(
            new zu[]{
               ((Ab)new Ab().bT("multiplayer-menu-server-listing-search-container"))
                  .d(new zu[]{new EN(LC.b("Search servers..."), new pK(this)).bT("multiplayer-menu-server-listing-search")}),
               this.KB = new zt().bT("multiplayer-menu-server-listing-servers-container"),
               this.KF = new Ab<Ab<?>>().bT("multiplayer-menu-server-listing-buttons-container" + (this.KG ? "-extra" : ""))
            }
         );
      this.KC = new CY().bT("multiplayer-menu-server-listing-servers-container-sub");
      this.KE = new zV().bT("multiplayer-menu-server-listing-servers-container-sub");
      if (this.badlionSettings.hx() != aBW.OWN && this.badlionSettings.hx() != aBW.ALL) {
         this.KB.y(this.KE);
      } else {
         this.KB.y(this.KC);
      }

      this.p(var3);
      this.a(this.jf);
      if (!MG.dh("pockethost_servers")) {
         if (this.badlionSettings.hx() != aBW.OWN) {
            this.b(aBW.OWN);
         }
      } else {
         this.vl();
      }

      this.vj();
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
   }

   @Override
   public void close(boolean var1) {
      this.jf.cleanUp();
      super.close(var1);
   }

   @Override
   public void tick() {
      HashSet var1 = new HashSet();

      for (VJ var3 : this.jf.adq()) {
         if (var1.add(var3.Vy())) {
            if (!this.Kz.containsKey(var3.Vy())) {
               this.a(var3);
               this.vo();
               break;
            }

            for (Go var5 : this.Kz.get(var3.Vy())) {
               if (var5 != null) {
                  BufferedImage var6 = var3.adf();
                  if (var6 != null) {
                     var5.e(var6);
                     var5.co(true);
                  }

                  var5.ct(var3.getServerName());
                  var5.cu(var3.getVersion() == db.minecraft.getProtocolVersion() ? var3.adg() : "§4" + var3.ade());
                  var5.cv(var3.adh());
                  var5.b(var3.adi() ? -2L : var3.adj(), var3.getVersion());
                  var5.a(var3.adc(), var3.add());
                  var5.d(var3.adk(), var3.adl());
               }
            }
         }
      }

      if (!this.isClosed()) {
         this.jf.update();
      }

      boolean var7 = false;

      for (Entry var9 : this.KA.entrySet()) {
         if (((VJ)var9.getKey()).adj() == -3L || ((VJ)var9.getKey()).adi()) {
            db.jf.c((VJ)var9.getKey());
            break;
         }

         if (((Gj)var9.getValue()).EV()) {
            var7 = true;
            ((Gj)var9.getValue()).cm(false);
         }
      }

      if (var7 && this.KE.isRegistered()) {
         this.KE.Bl();
      }

      super.tick();
   }

   @Override
   public void a(Go<?> var1, boolean var2, int var3, int var4) {
      if (this.Ko != null) {
         this.Ko.rE();
         this.getElements().remove(this.Ko);
         this.Ko = null;
      }

      if (var1 != null) {
         this.Ko = new HJ(250, 400, () -> this.a(null, false, 0, 0)).a(new Ku(var3), new Ku(var4 + 10)).bT("right-click-right-margin");
         this.Ko.a(() -> {
            if (!db.minecraft.VC()) {
               this.close();
               var1.EX().connect();
            }
         }, new Ah(LC.b("Connect")).bT("right-click-option-text"));
         if (var2) {
            boolean var5 = db.getInstance().fu().K(var1.EX().getServerName());
            this.Ko.a(() -> {
               db.getInstance().fu().L(var1.EX().getServerName());
               this.vs();
            }, new Ah(var5 ? LC.b("Unfavorite") : LC.b("Favorite")).bT("right-click-option-text"));
         } else {
            this.Ko.a(() -> {
               this.close();
               yM var2x = db.getInstance().fI().d(new net.badlion.a.pr(var1.EX(), true));
               var2x.g(pJ.class);
            }, new Ah(LC.b("Edit")).bT("right-click-option-text"));
            this.Ko.a(() -> {
               int var2x = this.b(var1);
               if (var2x != -1) {
                  this.jf.cX(var2x);
                  this.vo();
               }
            }, new Ah(LC.b("Delete")).bT("right-click-option-text"));
         }

         this.p(this.Ko);
         this.Ko.k(this);
         this.Ko.Bl();
      }
   }

   private void vj() {
      String var3 = "";
      if (db.eX()) {
         var3 = "lite-";
      }

      if (this.KG) {
         this.KF
            .y(
               new zt()
                  .bT("multiplayer-menu-server-listing-buttons-row-container")
                  .y(
                     ((AO)new AO(var3 + "multiplayer-menu-server-listing-manage-button-extra", LC.b("+ Create Badlion Server")).f(() -> {
                           if (!MG.dh("ShowPixelhostButton") && net.badlion.clientcommon.cef.b.gE()) {
                              db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                              db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
                           } else {
                              db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                              db.minecraft.dI("https://badlion.pockethost.app/");
                           }
                        }))
                        .y(
                           new II(
                                 LC.b(
                                    "{0}PLAY WITH YOUR FRIENDS{1}Create your own Badlion Minecraft-Server.{2}Starting at $6,99 per Month",
                                    WY.BOLD,
                                    "\n",
                                    "\n\n"
                                 )
                              )
                              .a(IJ.a.MOUSE_TOP)
                        )
                  )
            );
      }

      zt var1;
      zt var2;
      this.KF
         .d(
            new zu[]{
               var1 = new zt()
                  .bT("multiplayer-menu-server-listing-buttons-row-container")
                  .d(new zu[]{new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Join Server")).f(() -> {
                     Go var1x = this.vk();
                     if (var1x != null) {
                        this.close();
                        var1x.EX().connect();
                     }
                  }), new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Direct Connect")).f(() -> {
                     this.close();
                     yM var1x = db.getInstance().fI().k(py.class);
                     var1x.g(pJ.class);
                  })}),
               var2 = new zt().bT("multiplayer-menu-server-listing-buttons-row-container")
            }
         );
      if (this.badlionSettings.hx() != aBW.POCKETHOST) {
         var1.y(new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Add Server")).f(() -> {
            this.close();
            yM var1x = db.getInstance().fI().k(net.badlion.a.pr.class);
            var1x.g(pJ.class);
         }));
         var2.d(new zu[]{new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Edit")).f(() -> {
            Go var1x = this.vk();
            if (var1x != null) {
               this.close();
               yM var2x = db.getInstance().fI().d(new net.badlion.a.pr(var1x.EX(), true));
               var2x.g(pJ.class);
            }
         }), new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Delete")).f(() -> {
            Go var1x = this.vk();
            if (var1x != null) {
               int var2x = this.b(this.vk());
               if (var2x != -1) {
                  this.jf.cX(var2x);
                  this.vo();
               }
            }
         })});
      }

      var2.d(new zu[]{new AO(var3 + "multiplayer-menu-server-listing-manage-button", LC.b("Refresh")).f(() -> {
         if (this.badlionSettings.hx() != aBW.POCKETHOST) {
            this.vn();
         } else {
            this.vs();
         }
      }), new AO(var3 + "multiplayer-menu-server-listing-manage-button", yQ.Aj().equals(this.zI()) ? LC.b("Cancel") : LC.b("Back to Game")).f(() -> {
         this.close();
         db.getInstance().fI().k(this.zI());
      })});
   }

   public void b(aBW var1) {
      this.badlionSettings.a(var1);
      db.getInstance().fB();
      this.KB.getChildren().clear();
      if (var1 != aBW.POCKETHOST) {
         this.KE.rE();
         this.KB.d(new zu[]{this.KC});
         this.KC.k(this);
      } else {
         this.KC.rE();
         this.KB.d(new zu[]{this.KE});
         this.KE.k(this);
      }

      for (zu var3 : this.KF.getChildren()) {
         var3.rE();
      }

      this.KF.getChildren().clear();
      this.vj();

      for (zu var5 : this.KF.getChildren()) {
         var5.k(this);
      }

      this.KB.Bl();
      this.KF.Bl();
   }

   private Go<?> vk() {
      for (Entry var2 : this.Kz.entrySet()) {
         for (Go var4 : (List)var2.getValue()) {
            if (var4.isSelected()) {
               return var4;
            }
         }
      }

      return null;
   }

   private void a(VK var1) {
      this.KC.c((var1x, var2, var3) -> {
         if (var1x.Ds() == var3 && var1x.BP() instanceof Go && (var2 == null || var2.BP() instanceof Go)) {
            Collection var4 = this.jf.adq();
            VJ var5 = ((Go)var1x.BP()).EX();
            VJ var6 = null;
            if (var2 != null) {
               var6 = ((Go)var2.BP()).EX();
            }

            int var7 = -1;
            int var8 = -1;
            int var9 = -1;

            for (VJ var11 : var4) {
               var9++;
               if (var5.Vy().equals(var11.Vy()) && var5.getServerName().equals(var11.getServerName())) {
                  var7 = var9;
               } else if (var6 != null && var6.Vy().equals(var11.Vy()) && var6.getServerName().equals(var11.getServerName())) {
                  var8 = var9;
               }
            }

            if (var7 > var8) {
               var8++;

               for (int var13 = var7; var13 > var8; var13--) {
                  this.jf.aT(var13, var13 - 1);
               }
            } else if (var7 < var8) {
               for (int var14 = var7; var14 < var8; var14++) {
                  this.jf.aT(var14, var14 + 1);
               }
            }

            this.jf.update();
            return true;
         } else {
            return false;
         }
      });
      this.KC.o(this.b(var1));
   }

   private Collection<Da> b(VK var1) {
      ArrayList var2 = new ArrayList();

      for (VJ var4 : var1.adq()) {
         String var5 = var4.getServerName() + zV.Xn + var4.Vy();
         if (var5.toLowerCase(Locale.ROOT).contains(this.KH.toLowerCase(Locale.ROOT))) {
            Go var6 = this.a(var4);
            this.KC.d(new Da(var6));
         }
      }

      return var2;
   }

   private Go<?> a(VJ var1) {
      Go var2 = new Go(var1);
      var2.j(() -> var2.isSelected());
      var2.b(this);
      Object var3 = this.Kz.get(var1.Vy());
      if (var3 == null) {
         var3 = new ArrayList();
         this.Kz.put(var1.Vy(), (List<Go<?>>)var3);
      }

      var3.add(var2);
      return var2;
   }

   public void a(Go<?> var1) {
      for (List var3 : this.Kz.values()) {
         for (Go var5 : var3) {
            var5.cn(var5.equals(var1));
         }
      }

      for (Gj var7 : this.KA.values()) {
         var7.cl(false);
      }
   }

   public void a(Gj var1) {
      for (List var3 : this.Kz.values()) {
         for (Go var5 : var3) {
            var5.cn(false);
         }
      }

      for (Gj var7 : this.KA.values()) {
         var7.cl(var7.equals(var1));
      }
   }

   private void vl() {
      Ky.a(this);
   }

   private void vm() {
      List var1 = db.getInstance().getWrapper().getBacServers();
      Collections.sort(var1, (var1x, var2) -> {
         boolean var3x = this.badlionSettings.K(var1x.getServerName());
         boolean var4x = this.badlionSettings.K(var2.getServerName());
         return var3x != var4x ? Boolean.compare(var4x, var3x) : var2.vg() - var1x.vg();
      });

      for (aBK var3 : var1) {
         VJ var4 = db.jf.o(var3.getServerName(), var3.bpU()[0]);
         var4.o(-3L);
         Gi var5 = new Gi(this, var3, var4);
         var5.a(this);
         this.KA.put(var4, var5);
         this.KE.a(new zV.a(var3.getServerName(), var5));
      }
   }

   public void vn() {
      this.vp();
      this.vr();
      this.jf = db.jf;
      this.jf.init();
      this.vq();
   }

   public void vo() {
      this.vp();
      this.vq();
   }

   private void vp() {
      for (zu var2 : this.KC.getChildren()) {
         var2.rE();
      }

      this.KC.Df().clear();
      this.KC.refresh();
   }

   private void vq() {
      this.KC.o(this.b(this.jf));
      this.KC.refresh();
      if (this.badlionSettings.hx() != aBW.POCKETHOST) {
         for (zu var2 : this.KC.getChildren()) {
            var2.k(this);
         }

         this.KC.Bl();
      }
   }

   private void vr() {
      for (VJ var2 : this.jf.adr()) {
         this.Kz.remove(var2.Vy());
      }
   }

   public void vs() {
      this.KE.BN();
      this.KA.clear();
      this.vl();
      this.KE.aK(this.KH);
   }

   private int b(Go<?> var1) {
      int var2 = 0;

      for (Da var4 : this.KC.Df()) {
         if (var4.BP().equals(var1)) {
            return var2;
         }

         var2++;
      }

      return -1;
   }

   public dE fu() {
      return this.badlionSettings;
   }

   public void a(VJ var1, Gj var2, zV.a var3) {
      this.KA.put(var1, var2);
      this.KE.a(var3);
      if (this.KE.isRegistered()) {
         this.KE.Bl();
      }
   }
}
