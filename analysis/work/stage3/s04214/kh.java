package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class kh extends qH {
   private static final Pattern Ct = Pattern.compile("^[\\w| ]{1,16}");
   private static final Pattern Cu = Pattern.compile("^\\w{3,16}$");
   private static final String Cv = "\\W";
   private final aCU Cf;
   private final aDm petData;
   private final EI<?> Cw;
   private final EI<?> Cx;
   private final MutableDouble Cg;
   private Ah<?> Ch;
   private boolean Ci = false;
   private boolean Cj = false;

   public kh(aCU var1) {
      boolean var2 = var1.brv() == aNH.PLAYER_PET;
      this.Cf = var1;
      this.petData = var1.brG();
      this.Cw = new EI(LC.b("No name"), EO.aff);
      this.Cx = !var2 ? null : new EI(LC.b("Type Username"), EO.aff);
      this.Cg = new MutableDouble(var1.Cv() * 100.0);
      boolean var3 = false;
      if (var2) {
         List var4 = db.getInstance().eY().bsc().i(aNH.PET);
         var3 = var4.stream().anyMatch(aCU::isActive);
      }

      DecimalFormat var19 = new DecimalFormat("0.00");
      Ah var5 = (Ah)new Ah(var19.format((float)this.petData.buv() / 1000.0F) + "  ").bT("popup-menu-label");
      Ah var6 = (Ah)new Ah(var19.format(this.petData.buA()) + "  ").bT("popup-menu-label");
      Ah var7 = (Ah)new Ah(var19.format(this.petData.bpo()) + "  ").bT("popup-menu-label");
      Ah var8 = (Ah)new Ah(var19.format(this.petData.bpp()) + "  ").bT("popup-menu-label");
      Ah var9 = (Ah)new Ah(var19.format(this.petData.bpq()) + "  ").bT("popup-menu-label");
      String var10 = LC.b(
         "If the player whose skin your companion is using changes their username or their skin,{0}the changes will not automatically be reflected on your companion (the old skin is used),{0}a reload is required to stay up to date. You can also enable the 'Reload Skin Automatically'{0}option in order to do this automatically, every time you launch the game.{0}This option will ensure that the skin of your companion always matches the skin of the target player.",
         "\n"
      );
      String var11 = db.eX() ? "lite" : "";
      zt var12 = new zt();
      zu var13 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(var11 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var11 + "-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah(LC.b("Companion Settings")).bT("popup-menu-header-title")).bT(var11 + "-popup-menu-header-title"),
                        new AB("popup-menu").f(() -> this.close(true))
                     }
                  ),
               var12.bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Companion Name")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{this.Cw.z(var1x -> {
                                    if (var1x != null && !var1x.isEmpty()) {
                                       Matcher var2x = Ct.matcher(var1x);
                                       if (!var2x.matches()) {
                                          var1x = var1x.replaceAll("[^\\w ]", "");
                                          if (var1x.length() > 16) {
                                             var1x = var1x.substring(0, 16);
                                          }

                                          this.Cw.Eg().a(var1x, true, false);
                                          return;
                                       }
                                    }

                                    this.petData.lA(var1x);
                                    this.qw();
                                    this.Cj = true;
                                 }).ck(this.petData.buy()).c(EO.aff).bk(16).bT("popup-menu-input-field")})
                              }
                           ),
                        !var1.brr()
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Saturation")).bT("popup-menu-label")).bT("lite-popup-menu-label"),
                                    this.Ch = new Ah<Ah<?>>(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text")
                                 }
                              ),
                        !var1.brr() ? null : new zt().bT("popup-menu-anchor-spaced-start").d(new zu[]{new Ir((Iq.a)((var1x, var2x) -> {
                           this.Cg.setValue(var2x);
                           this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
                           this.Ci = true;
                        })).D(0.0F, 120.0F).aR(1.0F).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")}),
                        !var2
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced-start")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Companion Skin")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                    new zt()
                                       .bT("pet-popup-menu-reload-anchor")
                                       .d(
                                          new zu[]{
                                             ((AC)((AC)((AC)new AC(gP.yw).y(new II(var10))).f(this::qv)).bT("popup-menu-label"))
                                                .bT(var11 + "-popup-menu-label")
                                          }
                                       ),
                                    new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{this.Cx.z(var1x -> {
                                       if (var1x != null && !var1x.isEmpty()) {
                                          var1x = var1x.trim().replaceAll("\\W", "");
                                          this.Cx.Eg().a(var1x, true, false);
                                          this.Cx.Eg().nv().om().p(new aCN(1.0F, 1.0F, 1.0F, 1.0F));
                                       }
                                    }).A(var1x -> {
                                       if (var1x != null) {
                                          if (!var1x.isEmpty() && !var1x.equalsIgnoreCase(db.minecraft.lT().getUsername())) {
                                             if (Cu.matcher(var1x).matches()) {
                                                this.b(null, var1x);
                                             }
                                          } else {
                                             this.petData.a(null);
                                             this.qw();
                                          }
                                       }
                                    }).ck(this.petData.buz() == null ? "" : this.petData.buz().getName()).c(EO.aff).bk(16).bT("popup-menu-input-field")})
                                 }
                              ),
                        !var2
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced")
                              .d(
                                 new zu[]{
                                    ((Ah)((Ah)new Ah(LC.b("Reload Skin Automatically")).y(new II(var10))).bT("popup-menu-label"))
                                       .bT(var11 + "-popup-menu-label"),
                                    new zt()
                                       .bT("popup-menu-anchor-spaced-sub")
                                       .d(new zu[]{new Aw(db.getInstance().fu().iu(), var0 -> db.getInstance().fB()).bT("popup-menu-toggle")})
                                 }
                              ),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Tag Scale")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Iw((Iq.a)((var3x, var4x) -> {
                                    this.petData.dM(var4x);
                                    this.qw();
                                    var6.ca(var19.format(this.petData.buA()));
                                 })).bT("popup-menu-slider").D(0.5F, 1.5F).aM(0.01F).aN(this.petData.buA())}),
                                 var6
                              }
                           ),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Animation Enabled")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Aw(new MutableBoolean(this.petData.buu()), var1x -> {
                                    this.petData.hk(var1x.getValue());
                                    this.qw();
                                 }).bT("popup-menu-toggle")})
                              }
                           ),
                        var2
                           ? null
                           : new zt()
                              .bT("popup-menu-anchor-spaced")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Animation Delay")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                    new zt().bT("popup-menu-anchor-spaced-sub-small").d(new zu[]{new Iw((Iq.a)((var3x, var4x) -> {
                                       this.petData.aw((long)(var4x * 1000.0F));
                                       this.qw();
                                       var5.ca(var19.format(var4x));
                                    })).bT("popup-menu-slider").D(0.0F, 5.0F).aM(0.01F).aN((float)this.petData.buv() / 1000.0F)}),
                                    var5
                                 }
                              ),
                        var3
                           ? new zt()
                              .bT("popup-menu-anchor-spaced")
                              .d(
                                 new zu[]{
                                    ((Ah)new Ah(LC.b("Mini Me will be opposite to your other companion!")).bT("popup-menu-label-long"))
                                       .bT(var11 + "-popup-menu-label-long")
                                 }
                              )
                           : new zt().bT("popup-menu-anchor-spaced"),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Pose")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Dz<>(this.ad(var3), this.ae(var3), var1x -> {
                                    String[] var2x = var1x.split(" ");
                                    aDm.a var3x = aDm.a.fromDisplayName(var2x[0], this.petData.bux());
                                    this.petData.a(var3x);
                                    if (var2x.length > 1) {
                                       aDm.b var4x = aDm.b.fromDisplayName(var2x[1], this.petData.buw());
                                       this.petData.a(var4x);
                                    }

                                    this.qw();
                                 }).bT("popup-menu-dropdown")})
                              }
                           ),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("X Offset")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Iw((Iq.a)((var3x, var4x) -> {
                                    this.petData.dN(var4x);
                                    this.qw();
                                    var7.ca(var19.format(this.petData.bpo()));
                                 })).bT("popup-menu-slider").D(-0.3F, 0.3F).aM(0.01F).aN(this.petData.bpo())}),
                                 var7
                              }
                           ),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Y Offset")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Iw((Iq.a)((var3x, var4x) -> {
                                    this.petData.dO(var4x);
                                    this.qw();
                                    var8.ca(var19.format(this.petData.bpp()));
                                 })).bT("popup-menu-slider").D(-0.3F, 0.3F).aM(0.01F).aN(this.petData.bpp())}),
                                 var8
                              }
                           ),
                        new zt()
                           .bT("popup-menu-anchor-spaced")
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(LC.b("Z Offset")).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                                 new zt().bT("popup-menu-anchor-spaced-sub").d(new zu[]{new Iw((Iq.a)((var3x, var4x) -> {
                                    this.petData.dP(var4x);
                                    this.qw();
                                    var9.ca(var19.format(this.petData.bpq()));
                                 })).bT("popup-menu-slider").D(-0.3F, 0.3F).aM(0.01F).aN(this.petData.bpq())}),
                                 var9
                              }
                           )
                     }
                  )
            }
         );
      Yl var14 = db.getInstance().getModProfileManager().getActiveModProfile();
      dU var15 = var14.getPetEmoteSettings();
      aNM var16 = db.getInstance().eY().a(var1.bru(), aNH.PET);
      Object var17 = new ArrayList();
      if (var16 != null) {
         aNP var18 = var16.bHB();
         if (var18 != null) {
            var17 = var18.bId();
         }
      }

      if (var17 != null && !var17.isEmpty()) {
         var12.l(
            var17.stream()
               .map(
                  var3x -> new zt()
                     .bT("popup-menu-anchor-spaced")
                     .d(
                        new zu[]{
                           ((Ah)new Ah(LC.b(var3x.getDisplayName())).bT("popup-menu-label")).bT(var11 + "-popup-menu-label"),
                           new zt()
                              .bT("popup-menu-anchor-spaced-sub")
                              .d(new zu[]{new Fe(var15.jy().get(new dT(this.Cf.bru(), var3x.getDisplayName())), LC.b("Pet Emote")).bT("popup-menu-slider")})
                        }
                     )
               )
               .collect(Collectors.toList())
         );
      }

      this.p(var13);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private String ad(boolean var1) {
      String var2 = this.petData.bux().displayName();
      if (this.petData.bux().isSideChangeable() && !var1) {
         var2 = var2 + " " + this.petData.buw().displayName();
      }

      return var2;
   }

   private String[] ae(boolean var1) {
      ArrayList var2 = new ArrayList();

      for (aDm.a var6 : aDm.a.values()) {
         if (var6.isSideChangeable() && !var1) {
            for (aDm.b var10 : aDm.b.values()) {
               var2.add(var6.displayName() + " " + var10.displayName());
            }
         } else {
            var2.add(var6.displayName());
         }
      }

      return var2.toArray(new String[0]);
   }

   private void qv() {
      aDn var1 = this.petData.buz();
      if (var1 != null) {
         this.b(var1.aLx(), var1.getName());
      }
   }

   private void b(UUID var1, String var2) {
      if (this.petData.but()) {
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("Player Companion")).lN(LC.b("Your Player Companion's skin is already being loaded, please wait.")).a(aHH.a.INFO).byS());
      } else {
         this.petData
            .a(
               var1,
               var2,
               () -> {
                  this.qw();
                  db.getInstance().eY().P(this.Cf);
                  kh var1x = db.getInstance().fI().r(kh.class);
                  if (var1x != null && var1x.Cx != null) {
                     var1x.Cx.Eg().a(this.petData.buz().getName(), true, false);
                  }
               },
               var2x -> {
                  db.getInstance()
                     .fJ()
                     .a(
                        new aHI()
                           .lM(LC.b("Warning"))
                           .lN(
                              LC.b(
                                 "An unknown error occurred while loading your Player Companion's skin (does the player '{0}' exist?), changes have not been saved.{1}Error: {2}",
                                 var2,
                                 "\n",
                                 var2x
                              )
                           )
                           .a(aHH.a.WARNING)
                           .byS()
                     );
                  this.Cx.Eg().nv().om().p(new aCN(1.0F, 0.0F, 0.0F, 1.0F));
               }
            );
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.Cf.brr()) {
         this.Cf.av(this.Cg.floatValue() / 100.0F);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Cj) {
         db.getInstance().eY().P(this.Cf);
      }

      if (this.Ci) {
         this.Cf.av(this.Cg.floatValue() / 100.0F);
         db.getInstance().eY().P(this.Cf);
      }
   }

   private void qw() {
      this.Cf.a(this.petData);
      this.Cj = true;
   }
}
