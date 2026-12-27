package mc;
import java.awt.Color;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.aOE;
import net.badlion.a.aU;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.akl;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayr extends ayl {
   private static final jy u = new jy("textures/gui/container/generic_54.png");
   private og v;
   private og w;
   private int x;
   private avw textFieldMatch = null;
   private avw textFieldExclusions = null;
   private akl craftingPatternSelection = null;

   public ayr(og var1, og var2) {
      super(new xo(var1, var2, ave.A().h));
      this.v = var1;
      this.w = var2;
      this.p = false;
      short var3 = 222;
      int var4 = var3 - 108;
      this.x = var2.o_() / 9;
      this.g = var4 + this.x * 18;
      if (this.w.f_().c().equals("Party Finder")
         && (
            db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyFinderInfo.isTrue()
               || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyShowPlayers.isTrue()
         )) {
         ((oq)this.w).a(new aU());
      }
   }

   @Override
   protected void b(int var1, int var2) {
      int var3 = ais.bhc.ff(4210752);
      this.q.a(this.w.f_().c(), 8, 6, var3);
      this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, var3);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      if (amB.getCurrentInventoryType() == amB.CRAFTING_TABLE && this.craftingPatternSelection != null) {
         this.craftingPatternSelection.RH();
      }

      ais.bhc.gE(this.w.f_().c());
      this.j.P().a(u);
      int var4 = (this.l - this.f) / 2;
      int var5 = (this.m - this.g) / 2;
      this.b(var4, var5, 0, 0, this.f, this.x * 18 + 17);
      this.b(var4, var5 + this.x * 18 + 17, 0, 126, this.f, 96);
      cz.m(var4, var5, this.f, this.g, this.l, this.m);
   }

   @Override
   public void b() {
      super.b();
      if (asw.isOnSkyblock()) {
         amB var1 = amB.getCurrentInventoryType(this.h.getBadlionContainer());
         if (var1 != null) {
            ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var1 == amB.CRAFTING_TABLE && var2.craftingPatterns.isTrue()) {
               this.craftingPatternSelection = new akl(Math.max(this.i - 32 - 2, 10), this.r + 1);
            } else if ((var1 == amB.ENCHANTMENT_TABLE || var1 == amB.BASIC_REFORGING || var1 == amB.BASIC_ACCESSORY_BAG_REFORGING)
               && var2.showEnchantmentsReforges.isTrue()) {
               int var3 = this.i - 160;
               if (var3 < 0) {
                  var3 = 20;
               }

               int var4 = this.r + 80;
               this.textFieldMatch = new avw(2, this.q, var3, var4, 120, 20);
               this.textFieldMatch.f(500);
               List var5 = ais.bhj.aEI();
               StringBuilder var6 = new StringBuilder();
               int var7 = 1;

               for (String var9 : (Iterable<String>)(var5)) {
                  var6.append(var9);
                  if (var7 < var5.size()) {
                     var6.append(",");
                  }

                  var7++;
               }

               String var15 = var6.toString();
               if (var15.length() > 0) {
                  this.textFieldMatch.a(var15);
               }

               var4 += 40;
               this.textFieldExclusions = new avw(2, this.q, var3, var4, 120, 20);
               this.textFieldExclusions.f(500);
               var5 = ais.bhj.aEJ();
               var6 = new StringBuilder();
               var7 = 1;

               for (String var10 : (Iterable<String>)(var5)) {
                  var6.append(var10);
                  if (var7 < var5.size()) {
                     var6.append(",");
                  }

                  var7++;
               }

               var15 = var6.toString();
               if (var15.length() > 0) {
                  this.textFieldExclusions.a(var15);
               }

               Keyboard.enableRepeatEvents(true);
            }
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (!ais.bhv.aSW()) {
         if (!db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            boolean var4 = aaW.a(aaW.c.CHEST);
            if (var4) {
               var1 = Mouse.getX() * this.l / this.j.d;
               var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
            }

            super.a(var1, var2, var3);
            amB var5 = amB.getCurrentInventoryType(this.h.getBadlionContainer());
            if (var5 == amB.SALVAGING) {
               short var6 = 222;
               int var7 = this.i - 69 - 5;
               int var8 = this.r + var6 / 2 - 36;
               db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCN().a(var7, var8, false, false);
            }

            if (this.textFieldMatch != null && (var5 == amB.ENCHANTMENT_TABLE || var5 == amB.BASIC_REFORGING || var5 == amB.BASIC_ACCESSORY_BAG_REFORGING)) {
               bfl.c(1.0F, 1.0F, 1.0F);
               String var11 = var5 == amB.ENCHANTMENT_TABLE ? "Enchants" : "Reforges";
               int var12 = new Color(160, 225, 229, 255).getRGB();
               int var13 = this.i - 160;
               if (var13 < 0) {
                  var13 = 20;
               }

               String var9;
               String var10;
               if (var5 == amB.ENCHANTMENT_TABLE) {
                  var9 = "e.g. \"prot, feather\"";
                  var10 = "e.g. \"proj, blast\"";
               } else {
                  var9 = "e.g. \"godly, strong\"";
                  var10 = "e.g. \"odd, clean\"";
               }

               this.j.q.c(this.q, "Type " + var11 + " Here!", var13, this.r + 40, var12);
               this.j.q.c(this.q, "Separate Multiple With Commas.", var13, this.r + 50, var12);
               this.j.q.c(this.q, var11 + " To Match:", var13, this.r + 70, var12);
               this.j.q.c(this.q, var11 + " To Exclude:", var13, this.r + 110, var12);
               this.textFieldMatch.g();
               if (this.textFieldMatch.b().equals("")) {
                  this.j.q.c(this.q, var9, var13 + 4, this.r + 86, new Color(85, 85, 85, 255).getRGB());
               }

               this.textFieldExclusions.g();
               if (this.textFieldExclusions.b().equals("")) {
                  this.j.q.c(this.q, var10, var13 + 4, this.r + 126, new Color(85, 85, 85, 255).getRGB());
               }
            }

            aaW.eG(var4);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (asw.isOnSkyblock()) {
         amB var3 = amB.getCurrentInventoryType();
         ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if ((var3 == amB.ENCHANTMENT_TABLE || var3 == amB.BASIC_REFORGING || var3 == amB.BASIC_ACCESSORY_BAG_REFORGING)
            && var4.showEnchantmentsReforges.isTrue()
            && this.textFieldMatch != null
            && (this.textFieldMatch.m() || this.textFieldExclusions.m())) {
            this.textFieldMatch.a(var1, var2);
            this.textFieldExclusions.a(var1, var2);
            LinkedList var5 = new LinkedList<>(Arrays.asList(this.textFieldMatch.b().split(",")));
            ais.bhj.R(var5);
            var5 = new LinkedList<>(Arrays.asList(this.textFieldExclusions.b().split(",")));
            ais.bhj.S(var5);
            if (var2 == this.j.t.af.i()) {
               return;
            }
         }
      }

      super.a(var1, var2);
   }

   @Override
   public void a(yg var1, int var2, int var3, int var4) {
      if (var1 != null && var1.d instanceof wm) {
         zx var5 = var1.d();
         if (ais.bhi.a(this.h.getBadlionContainer(), var5 == null ? aOE.cUp : var5.getBadlionItemStack())) {
            return;
         }
      }

      if (ais.bhj.aEI().size() > 0 && var1 != null && !var1.d.equals(this.j.h.bi) && var1.e()) {
         xi var14 = this.h;
         amB var6 = amB.getCurrentInventoryType();
         if (var1.a == 13 && var6 == amB.ENCHANTMENT_TABLE) {
            zx[] var15 = new zx[]{var14.a(29).d(), var14.a(31).d(), var14.a(33).d()};

            for (zx var11 : var15) {
               if (var11 != null && var11.s()) {
                  if (var11.q().startsWith(ANames.kEnum() + "Enchant Item")) {
                     List var12 = var11.a(this.j.h, false);
                     if (var12.size() > 2) {
                        String var13 = ((String)var12.get(2)).split(Pattern.quote("* "))[1];
                        if (ais.bhj.gH(var13)) {
                           db.minecraft.UP().b("random.orb", 1.0F, 0.1F);
                           return;
                        }
                     }
                  } else if (var11.q().startsWith(ANames.mEnum() + "Enchant Item")) {
                     return;
                  }
               }
            }
         } else if (var1.a == 22 && (var6 == amB.BASIC_REFORGING || var6 == amB.BASIC_ACCESSORY_BAG_REFORGING)) {
            yg var7 = var14.a(13);
            if (var7 != null && var7.e()) {
               if (var6 == amB.BASIC_REFORGING) {
                  zx var8 = var7.d();
                  if (var8.s()) {
                     String var9 = ais.bhj.G(var8.getBadlionItemStack());
                     if (var9 != null && ais.bhj.gH(var9)) {
                        db.minecraft.UP().b("random.orb", 1.0F, 0.1F);
                        return;
                     }
                  }
               } else {
                  String var16 = ais.bhj.aEK();
                  if (var16 != null && ais.bhj.gH(var16)) {
                     db.minecraft.UP().b("random.orb", 1.0F, 0.1F);
                     return;
                  }
               }
            }
         }
      }

      super.a(var1, var2, var3, var4);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (!ais.bhv.aSX()) {
         if (this.textFieldMatch != null) {
            this.textFieldMatch.a(var1, var2, var3);
            this.textFieldExclusions.a(var1, var2, var3);
         }

         if (this.craftingPatternSelection != null) {
            this.craftingPatternSelection.mouseClicked(var1, var2, var3);
         }

         super.a(var1, var2, var3);
      }
   }

   @Override
   public void e() {
      super.e();
      if (this.textFieldMatch != null && this.textFieldExclusions != null) {
         this.textFieldMatch.a();
         this.textFieldExclusions.a();
      }
   }

   @Override
   public void m() {
      super.m();
      amB.resetCurrentInventoryType();
      if (this.craftingPatternSelection != null) {
         this.craftingPatternSelection.aIn();
      }

      if (this.textFieldMatch != null && this.textFieldExclusions != null) {
         Keyboard.enableRepeatEvents(false);
      }

      ais.bhv.aIn();
      if (this.w.f_().c().equals("Party Finder")) {
         ais.bhP.aqV();
      }
   }
}
