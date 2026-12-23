package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.Map.Entry;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.time.DateUtils;

public class iE extends yM {
   private final zt Bm;
   private final zt Bn;
   private final Ab<?> Bo;
   private final EI<?> Bp;
   private final AC<?> Bq;
   private final AC<?> Br;
   private HJ Bs;
   private HJ Bt;
   private HJ Bu;
   private HJ Bv;
   private SimpleDateFormat timestampFormat;
   private aCl Bw;

   public iE() {
      if (db.minecraft.kA() == null) {
         this.aN(true);
      }

      Ab var1 = (Ab)((Ab)new Ab().bT("chat-dm-menu-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("chat-dm-menu-header"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("chat-dm-menu-buttons")
                           .d(
                              new zu[]{
                                 ((AM)((AM)((AM)new AM().bT("chat-dm-menu-header-button")).j(new iW(this)).f(new iQ(this)))
                                       .y(new Ah(LC.b("Public Channels")).bT("chat-dm-menu-header-button-txt")))
                                    .c(new iF(this)),
                                 ((AM)((AM)((AM)new AM().bT("chat-dm-menu-header-button")).j(new iZ(this)).f(new iY(this)))
                                       .y(new Ah(LC.b("Private Messages")).bT("chat-dm-menu-header-button-txt")))
                                    .c(new iX(this))
                              }
                           ),
                        new AB("chat-dm-menu").f(new ja(this))
                     }
                  ),
               ((Ab)new Ab().bT("chat-dm-menu-sub-header"))
                  .d(
                     new zu[]{
                        this.Bm = new zt().bT("chat-dm-menu-chats").l(this.pC()),
                        this.Bq = new AC<AC<AC<?>>>(gP.vt).bT("chat-dm-menu-chat-add").f(new jb(this)),
                        this.Br = new AC<AC<AC<?>>>(gP.vv).bT("chat-dm-menu-chat-add").f(new jc(this))
                     }
                  ),
               new zt()
                  .bT("chat-dm-menu-center-non-flex")
                  .d(
                     new zu[]{
                        this.Bn = new zt().bT("chat-dm-menu-center").l(this.pD()),
                        this.Bo = new Ab<Ab<Ab<Ab<?>>>>()
                           .bT("chat-dm-menu-history")
                           .aH(2)
                           .y(new Ah(LC.b("Loading messages...")).bT("chat-dm-menu-history-text"))
                     }
                  ),
               ((Ab)new Ab().bT("chat-dm-menu-footer"))
                  .d(
                     new zu[]{
                        this.Bp = new EI<EI<EI<EI<EI<?>>>>>().bT("chat-dm-menu-input").bk(200).ch(true).A(new iG(this)),
                        ((AC)new AC(gP.vw).bT("chat-dm-menu-send")).f(new iH(this))
                     }
                  )
            }
         );
      this.Bp.Eg().cb(true);
      gL var2 = this.Bn.Bj().Bz();
      var2.y(var2.nI() - var2.nH());
      this.Bn.Bj().Bz().a(gL.a.END);
      this.Bn.Bj().Bz().a(new iI(this));
      this.Bo.f(true, true);
      this.p(var1);
      this.a(new yX(zc.CENTER, 100L));
      this.aM(true);
      this.zy().v(var1);
      this.bQ("chat-menu");
      if (db.jF.MI() == aBZ.BLC) {
         this.a(1, new JW(LC.b("Badlion Chat"), LC.b("Click this button to subscribe to channels and start receiving messages"), this.Bq));
      }

      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void pB() {
      this.Bp.Eg().cb(true);
   }

   private List<zu<?>> pC() {
      ArrayList var1 = new ArrayList();
      if (db.jF.MI() == aBZ.BLC) {
         for (aCd var3 : db.jF.MM().get(aBZ.BLC)) {
            if (var3 instanceof aCi && !var3.isHidden()) {
               aCi var4 = (aCi)var3;
               var1.add(new AW(this, var4));
            }
         }
      } else {
         KV var7 = db.getInstance().eZ();

         for (aCd var9 : db.jF.MM().get(aBZ.BLC_DM)) {
            if (var9 instanceof aCj && !var9.isHidden()) {
               aCj var5 = (aCj)var9;
               aGa var6 = var7.e(var5.getUuid());
               var1.add(new AU(this, var5, var6));
            }
         }
      }

      return var1;
   }

   private List<zu<?>> pD() {
      aCd var1 = db.jF.MI().getSelectedChat();
      if (var1 == null) {
         return new ArrayList<>();
      } else {
         var1.bqa();
         db.jF.a(var1);
         ArrayList var2 = new ArrayList();
         List var3 = var1.atq();

         for (int var4 = Math.max(0, var3.size() - 2000); var4 < var3.size(); var4++) {
            aCl var5 = (aCl)var3.get(var4);
            if (!db.jF.j(var5.bqk())) {
               zu var6 = this.a(var5);
               if (var6 != null) {
                  var2.add(var6);
               }

               var2.add(new AT(var5).bT("chat-dm-menu-chat-line"));
            }
         }

         return var2;
      }
   }

   private zu<?> a(aCl var1) {
      boolean var2 = false;
      if (this.Bw != null && var1.getUuid().equals(this.Bw.getUuid())) {
         if (!DateUtils.isSameDay(new Date(this.Bw.getDate()), new Date(var1.getDate()))) {
            var2 = true;
         }
      } else {
         var2 = true;
      }

      this.Bw = var1;
      if (var2) {
         if (var1.bqj().bpZ() == aBZ.BLC) {
            return new AX(var1);
         }

         if (var1.bqj().bpZ() == aBZ.BLC_DM) {
            return new AV(var1);
         }
      }

      return null;
   }

   private void a(aBZ var1) {
      if (db.jF.MI() != var1) {
         db.jF.b(var1);
         this.aa(true);
         this.pF();
         this.pB();
      }
   }

   public void pE() {
      this.aa(false);
   }

   public void aa(boolean var1) {
      for (zu var3 : this.Bm.getChildren()) {
         var3.rE();
      }

      this.Bm.Bi();
      this.Bm.l(this.pC());

      for (zu var5 : this.Bm.getChildren()) {
         var5.k(this);
      }

      if (var1) {
         if (this.Bs != null) {
            this.pI();
         }

         if (this.Bt != null) {
            this.pK();
         }
      }

      this.Bm.Bl();
   }

   public void b(aCl var1) {
      if (this.Bw != null && !this.Bw.bqj().equals(var1.bqj())) {
         this.Bw = null;
      }

      zu var2 = this.a(var1);
      if (var2 != null) {
         this.Bn.y(var2);
         this.o(var2);
      }

      AT var3 = new AT(var1).bT("chat-dm-menu-chat-line");
      this.Bn.y(var3);
      this.o(var3);
      this.Bn.Bl();
   }

   public void pF() {
      this.b(null);
   }

   public void b(gL.a var1) {
      gL var2 = this.Bn.Bj().Bz();
      int var3 = var2.nI();
      float var4 = var2.nC();

      for (zu var6 : this.Bn.getChildren()) {
         var6.rE();
      }

      this.Bw = null;
      this.Bn.Bi();
      this.Bn.l(this.pD());

      for (zu var9 : this.Bn.getChildren()) {
         var9.k(this);
      }

      this.Bn.Bl();
      if (var1 != null && var3 != 0) {
         this.Bn.Bj().Bu();
         if (var1 == gL.a.START) {
            int var8 = var2.nI() - var3;
            var2.y(var8 + var4);
            var2.z(-20.0F);
         } else if (var1 == gL.a.END) {
            var2.y(var4);
         }
      } else {
         var2.a(gL.a.END);
      }

      this.pH();
   }

   private void sendMessage() {
      String var1 = this.Bp.Eg().getText();
      aCd var2 = db.jF.MI().getSelectedChat();
      if (var1 != null && !var1.isEmpty() && var2 != null) {
         String var3 = WY.getTextWithoutFormattingCodes(var1);
         if (!var1.equals(var3)) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(LC.b("You are not allowed to use color codes in chat!")).byS());
         } else {
            db.jF.a(var2, var1, null);
            this.Bp.ck("");
            this.Bp.Eg().cb(true);
            gL var4 = this.Bn.Bj().Bz();
            var4.a(gL.a.END);
         }
      }
   }

   private void c(gL.a var1) {
      if (var1 == gL.a.START) {
         aCd var2 = db.jF.MI().getSelectedChat();
         if (var2.bqd() || var2.atq().size() >= 2000) {
            return;
         }

         this.pG();
         var2.bqe();
      }
   }

   public void pG() {
      this.Bo.f(false, true);
   }

   public void pH() {
      this.Bo.f(true, true);
   }

   private void pI() {
      if (this.Bs == null) {
         if (db.jF.MJ().size() == 0) {
            return;
         }

         this.pJ();
         this.p(this.Bs);
         this.Bs.k(this);
         this.Bs.Bl();
      } else {
         this.Bs.rE();
         this.getElements().remove(this.Bs);
         this.Bs = null;
      }
   }

   private void pJ() {
      this.Bs = new HJ(500, 400, new iJ(this)).J(this.Bq).a(new Ku(this.Bq.getX()), new Ku(this.Bq.getY() + 30.0F)).bT("right-click-right-margin");

      for (aCd var2 : db.jF.MJ()) {
         String var3 = "chat-dm-menu-chat-add-icon";
         if (var2 instanceof aCi) {
            aCi var4 = (aCi)var2;
            var4.init();
            if (var4.getChannel().equals("LC:INSIDER")) {
               var3 = var3 + " chat-dm-menu-chat-add-icon-insider";
            }

            this.Bs.a(10, new iK(this, var2), ((Ae)new Ae(((aCi)var2).bqi()).bT(var3)).bx(true), new Ah(var2.getName()).bT("chat-dm-menu-chat-add-text"));
         }
      }
   }

   private void pK() {
      if (this.Bt == null) {
         this.g(db.getInstance().eZ().LE());
         if (this.Bt.Ga().isEmpty()) {
            this.Bt = null;
            return;
         }

         this.p(this.Bt);
         this.Bt.k(this);
         this.Bt.Bl();
         this.Bp.Eg().cb(false);
      } else {
         this.Bt.rE();
         this.getElements().remove(this.Bt);
         this.Bt = null;
      }
   }

   private void g(List<aGa> var1) {
      this.Bt = new HJ(300, 50, 500, 400, new EC.a().cj(LC.b("Search Friends")).b(EO.aff).v(this::ax).DX(), this::pK)
         .J(this.Bq)
         .a(new Ku(this.Bq.getX()), new Ku(this.Bq.getY() + 30.0F))
         .bT("right-click-right-margin");
      this.h(var1);
   }

   private void h(List<aGa> var1) {
      this.Bt.Gd();

      for (aGa var3 : var1) {
         aCd var4 = db.jF.i(var3.getUuid());
         if (var4 == null || var4.isHidden()) {
            this.Bt.a(10, () -> {
               if (db.jF.a(var3.getUsername(), var3.getUuid())) {
                  this.aa(true);
                  this.pF();
               }
            }, new zB(var3.getUuid()).bT("chat-dm-menu-chat-add-head"), new Ah(var3.getUsername()).bT("chat-dm-menu-chat-add-text"));
         }
      }
   }

   private void ax(String var1) {
      ArrayList var2 = new ArrayList();

      for (aGa var4 : db.getInstance().eZ().LE()) {
         if (var4.getUsername().toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
            var2.add(var4);
         }
      }

      this.h(var2);
      this.Bt.Bl();
   }

   private void pL() {
      if (this.Bu == null) {
         this.pM();
         this.p(this.Bu);
         this.Bu.k(this);
         this.Bu.Bl();
         this.Bp.Eg().cb(false);
      } else {
         this.Bu.rE();
         this.getElements().remove(this.Bu);
         this.Bu = null;
      }
   }

   private void pM() {
      this.Bu = new HJ(300, 50, 500, 400, new iL(this)).J(this.Br).a(new Ku(this.Br.getX()), new Ku(this.Br.getY() + 30.0F)).bT("right-click-right-margin");
      this.Bu.a(10, new iM(this), new Ah(LC.b("Chat Settings")).bT("chat-dm-menu-chat-add-text"));
      HJ var1 = this.Bu.g(new Ah(LC.b("Blocked Users")).bT("chat-dm-menu-chat-add-text"));
      boolean var2 = false;

      for (Entry var4 : db.jF.MN().entrySet()) {
         UUID var5 = (UUID)var4.getKey();
         var1.a(10, new iN(this, var5), new Ah(LC.b("Unblock {0}", var4.getValue())).bT("chat-dm-menu-chat-add-text"));
         var2 = true;
      }

      if (!var2) {
         var1.a(10, null, new Ah(LC.b("No blocked users")).bT("chat-dm-menu-chat-add-text"));
      }
   }

   public void a(aCl var1, boolean var2, int var3, int var4) {
      if (this.Bv != null) {
         this.Bv.rE();
         this.getElements().remove(this.Bv);
         this.Bv = null;
      }

      if (var1 != null) {
         if (var1.getUuid().equals(Launch.BADLION_UUID.toString())
            || var1.getUuid().equals("__system__")
            || var1.getUuid().equals("eef55197-d8f8-46d9-bab6-57818e38484d")) {
            return;
         }

         this.Bv = new HJ(500, 400, new iO(this)).a(new Ku(var3), new Ku(var4 + 10)).bT("right-click-right-margin");
         this.Bv.a(10, new iP(this, var1), new Ah(LC.b("View Profile")).bT("chat-dm-menu-chat-option"));
         this.Bv
            .a(
               10,
               new iR(this, var1),
               new Ah(db.jF.j(var1.bqk()) ? LC.b("Unblock {0}", var1.getUsername()) : LC.b("Block {0}", var1.getUsername())).bT("chat-dm-menu-chat-option")
            );
         if (db.getInstance().getWrapper().hasPerm("clientmod")) {
            this.Bv.a(10, new iS(this, var1), new Ah(LC.b("Mute {0}", var1.getUsername())).bT("chat-dm-menu-chat-option"));
            this.Bv.a(10, new iT(this, var1), new Ah(LC.b("Unmute {0}", var1.getUsername())).bT("chat-dm-menu-chat-option"));
            if (var2) {
               this.Bv.a(10, new iU(this, var1), new Ah(LC.b("Delete message")).bT("chat-dm-menu-chat-option"));
            }
         }

         aGa var5 = db.getInstance().eZ().e(UUID.fromString(var1.getUuid()));
         if (var5 == null) {
            this.Bv.a(10, new iV(this, var1), new Ah(LC.b("Add {0}", var1.getUsername())).bT("chat-dm-menu-chat-option"));
         }

         this.p(this.Bv);
         this.Bv.k(this);
         this.Bv.Bl();
      }
   }

   public String a(Date var1) {
      dG var2 = db.getInstance().getWrapper().getActiveModProfile().getChatSettings();
      if (this.timestampFormat == null) {
         this.pN();
      }

      return var2.iE() != dG.a.NONE ? var2.iF().getColor() + this.timestampFormat.format(var1) : "";
   }

   private void pN() {
      this.ab(db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iD().isTrue());
   }

   private void ab(boolean var1) {
      this.timestampFormat = new SimpleDateFormat(
         var1
            ? db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat24()
            : db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat12()
      );
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("BLC Chat").Qr());
   }
}
