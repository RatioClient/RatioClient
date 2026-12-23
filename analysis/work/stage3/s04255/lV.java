package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class lV extends yM {
   @aBV
   public static final String En = LC.b("Chat Name Color");
   @aBV
   public static final String Eo = LC.b("Nametag Icon Color");
   @aBV
   public static final String Ep = LC.b("Show Nametag Icon");
   @aBV
   public static final String Eq = LC.b("Show Nametag Message");
   @aBV
   public static final String Er = LC.b("Nametag Message");
   @aBV
   public static final String Es = LC.b("Open HD Skins GUI");
   @aBV
   public static final String Et = LC.b("Show Nametag Border");
   @aBV
   public static final String Eu = LC.b("Open Nametag Border Menu");
   @aBV
   public static final String Ev = LC.b("Remaining Subscription Time");
   protected EN<?> BI;
   protected zV Ew;
   protected List<zV.a> Ex;
   private final boolean insider;
   private long Ey = 0L;
   private EI<?> Ez;
   private Ah<?> EA;
   private Ah<?> EB;
   private String EC;
   private final String ED;
   private final net.badlion.clientcommon.util.co<Boolean> EE;
   private final qH EF;

   protected lV(String var1) {
      this.aM(true);
      this.EF = new qK();
      this.Ex = new ArrayList<>();
      this.ED = var1;
      this.EE = () -> {
         if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
            return false;
         } else {
            return true;
         }
      };
      db.getInstance().fi().refresh();
      List var2 = db.getInstance().getWrapper().getPermissions();
      this.insider = var2.contains("premiumplus") || var2.contains("insider");
      this.qX();
      String var3 = db.getInstance().fi().bxT();
      this.aL(var3);
      this.Ez.ck(var3);
   }

   protected List<zV.a> qW() {
      return this.Ex;
   }

   private void qX() {
      aHd var1 = db.getInstance().fi();
      String var2 = this.ra();
      gN var3 = db.getInstance().getWrapper().getPermissions().contains("premiumplus") ? gP.zL : gP.zJ;
      this.Ex
         .add(
            new zV.a(
               Ev,
               ((Ab)new Ab().bT(this.ED + "-remaining-time-container"))
                  .d(
                     new zu[]{
                        new Ae(var3).bT(this.ED + "-insider-icon"),
                        ((Ah)((Ah)new Ah(var2).bT(this.ED + "-remaining-time-text")).y(new II(var2).a(this.qZ()).cF(true))).BX()
                     }
                  )
            )
         );
      Pair var4 = this.a(Eq, var1.bxX(), var2x -> {
         if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
            var2x.setValue(!var2x.getValue());
         } else {
            var1.bxU();
         }
      });
      this.Ex.add((zV.a)var4.getA());
      Pair var5 = this.a(Et, var1.bxW(), var2x -> {
         if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
            var2x.setValue(!var2x.getValue());
         } else {
            var1.bxV();
         }
      });
      this.Ex.add((zV.a)var5.getA());
      this.Ex.add(this.a(Eu, LC.b("Open"), () -> {
         if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
         } else {
            aCU var2x = var1.bxY();
            if (var2x != null) {
               db.getInstance().fI().zW();
               db.getInstance().fI().e(new mb(var2x)).b(this);
            }
         }
      }));
      this.Ex.add(this.a(Es, LC.b("Open"), () -> {
         if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
         } else {
            db.getInstance().fI().zW();
            db.getInstance().fI().k(wQ.class);
         }
      }));
      this.Ex.add(this.a(Er, "", var1.bxT(), 32, true, true, this::aL, var1x -> {
         this.Ez = var1x;
         this.Ez.Eg().bT(this.ED + "-insider-setting-input-field-input");
      }));
      this.Ex.add(this.a("", var1x -> this.EB = var1x));
      this.Ex.add(this.a("", LC.b("Save Nametag"), this::qY));
      if (db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         this.Ex.add(this.a(LC.b("AFK Emote"), db.getInstance().fu().ic(), null).getA());
         this.Ex
            .add(this.a(LC.b("AFK Timeout Minutes"), new Ir(db.getInstance().fu().ie()).D(5.0F, 20.0F).aR(0.5F).aQ(db.getInstance().fu().ie().floatValue())));
      }

      this.Ex.add(this.a("", var1x -> this.EA = var1x));
      if (this.Ew != null) {
         this.Ew.n(this.Ex);
         this.Ew.Bl();
      }
   }

   private void qY() {
      if (!this.insider) {
         db.getInstance().fI().c(this.EF, true);
      } else {
         String var1 = this.Ez.Eg().DU();
         if (var1.length() > 255) {
            this.aM("UNFORMATTED_LENGTH_ERROR");
         } else if (var1.contains(String.valueOf('§'))) {
            this.aM("AMPERSAND_ERROR");
         } else if (WY.getTextWithoutFormattingCodes(WY.getTextWithFormattingCodesFromAmpersand(var1)).length() > 32) {
            this.aM("LENGTH_ERROR");
         } else {
            this.aM("CLEAR_NON_PERSISTABLE");
            aHd var2 = db.getInstance().fi();
            long var3 = System.currentTimeMillis();
            if (var3 - 1000L > this.Ey) {
               this.Ey = var3;
               var2.a(var1, var2x -> {
                  if (!var2x.isSuccess()) {
                     this.aM(var2x.getError());
                     this.Ez.Eg().cf(var2.bxT());
                  } else {
                     this.aM("");
                     db.getInstance().fJ().a(new aHI().lM(LC.b("Premium")).lN(LC.b("Premium Nametag Message Updated")).a(aHH.a.SUCCESS).byS());
                  }
               });
            }
         }
      }
   }

   protected Pair<zV.a, Aw> a(String var1, MutableBoolean var2, net.badlion.clientcommon.util.cx<MutableBoolean> var3) {
      Aw var4 = new Aw(var2, var3);
      zu var5 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(new zu[]{var4.bT("lite-blcs-menu-mod-option-toggle"), new Ah(var1).bT(this.ED + "-insider-setting-label")});
      return Pair.of(new zV.a(var1, var5), var4);
   }

   protected zV.a a(String var1, String var2, At.a var3) {
      zu var4 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(new zu[]{new Ah(var1).bT(this.ED + "-insider-setting-label"), new AO(this.ED + "-insider-setting-button", var2).f(var3)});
      return new zV.a(var1, var4);
   }

   protected zV.a a(String var1, aCN var2) {
      zu var3 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(new zu[]{new Ah(var1).bT(this.ED + "-insider-setting-label"), new AY(var2).bT(this.ED + "-insider-setting-color-picker").k(this.EE)});
      return new zV.a(var1, var3);
   }

   protected zV.a a(String var1, Ir var2) {
      zu var3 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(new zu[]{new Ah(var1).bT(this.ED + "-insider-setting-label"), var2.bT("mod-option-lite-slider")});
      return new zV.a(var1, var3);
   }

   protected zV.a a(
      String var1,
      String var2,
      String var3,
      int var4,
      boolean var5,
      boolean var6,
      net.badlion.clientcommon.util.cx<String> var7,
      net.badlion.clientcommon.util.cx<EI<?>> var8
   ) {
      EI var9;
      zu var10 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(
            new zu[]{
               new Ah(var1).bT(this.ED + "-insider-setting-label"),
               var9 = ((EI)((EI)new EI(var2, var7).bT("mod-option-input-container")).bT("input-container")).n(this.EE)
            }
         );
      var8.update(var9);
      var9.Eg().cd(var6);
      var9.Eg().cf(var3);
      var9.Eg().bf(var4);
      var9.Eg().cf(var5);
      return new zV.a(var1, var10);
   }

   protected zV.a a(String var1, net.badlion.clientcommon.util.cx<Ah<?>> var2) {
      Ah var3;
      zu var4 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-insider-setting"})
         .d(new zu[]{new Ah(var1).bT(this.ED + "-insider-setting-label"), var3 = (Ah)new Ah("").bT(this.ED + "-insider-setting-text-info")});
      var2.update(var3);
      return new zV.a(var1, var4);
   }

   protected IJ.a qZ() {
      return IJ.a.DOWN;
   }

   private String ra() {
      net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
      if (var1 == null) {
         return LC.b("No data available");
      } else {
         List var2 = var1.i(aNH.INSIDER_NAMETAG_ICON);
         boolean var3 = false;

         for (aCU var5 : var2) {
            if (var5.brv() == aNH.INSIDER_NAMETAG_ICON && var5.bru() == 1
               || var5.brv() == aNH.INSIDER_NAMETAG_ICON && var5.bru() == 38
               || var5.brv() == aNH.INSIDER_NAMETAG_ICON && var5.bru() == 39) {
               var3 = true;
               JsonObject var6 = var5.brw();
               if (var6 != null) {
                  if (var6.has("insiderRemaining")) {
                     long var7 = var6.get("insiderRemaining").getAsLong() / 86400000L;
                     return var7 < 1L
                        ? LC.b("Less than a day left")
                        : (var7 == 1L ? LC.b("{0} day left", WY.BOLD + "1" + WY.RESET) : LC.b("{0} days left", WY.BOLD.toString() + var7 + WY.RESET));
                  }

                  if (var6.has("staff") && var6.get("staff").getAsBoolean()) {
                     return LC.b("You have Premium while you are a staff member at Badlion, thank you for your service.");
                  }

                  if (var6.has("retired") && var6.get("retired").getAsBoolean()) {
                     return LC.b("You have Premium as a retired staff member at Badlion, thank you for your service.");
                  }
               }
               break;
            }
         }

         return var3 ? LC.b("Unknown Time Remaining") : LC.b("You are not currently Premium!");
      }
   }

   private void aL(String var1) {
      if (this.EB != null) {
         String var2 = WY.getTextWithFormattingCodesFromAmpersand(var1);
         this.EB.ca(var2);
      }
   }

   private void aM(String var1) {
      if (this.EA != null) {
         switch (var1) {
            case "":
            default:
               this.EA.ca("");
               break;
            case "CLEAR_NON_PERSISTABLE":
               if (this.EC == null || !this.EC.equals("UNKNOWN_ERROR") && !this.EC.equals("VULGAR_ERROR")) {
                  this.EA.ca("");
               }
               break;
            case "INSIDER_ERROR":
               this.EA.ca(LC.b("You must be Premium rank to do this!"));
               break;
            case "AMPERSAND_ERROR":
               this.EA.ca(LC.b("Please prefix formatting codes with ampersands. (&)"));
               break;
            case "LENGTH_ERROR":
               this.EA.ca(LC.b("Message must be 32 characters or less!"));
               break;
            case "UNFORMATTED_LENGTH_ERROR":
               this.EA.ca(LC.b("Message must be less than 256 characters including formatting characters!"));
               break;
            case "VULGAR_ERROR":
               this.EA.ca(LC.b("Message must not contain foul language."));
               break;
            case "UNKNOWN_ERROR":
               this.EA.ca(LC.b("Unknown error occurred."));
               break;
            case "BLACKLISTED_WORD":
               this.EA.ca(LC.b("Some of the text has been detected as forbidden."));
         }

         this.EC = var1;
      }
   }

   public static Class<? extends yM> rb() {
      nd var0 = db.getInstance().fu().hl();
      if (!db.getInstance().getWrapper().getPermissions().contains("insider")) {
         return ais.aDz() ? oT.class : net.badlion.a.no.class;
      } else if (ais.aDz()) {
         return oS.class;
      } else if (var0 != null) {
         return var0 == nd.CENTER ? nn.class : mg.class;
      } else {
         return nn.class;
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Premium").Qr());
   }
}
