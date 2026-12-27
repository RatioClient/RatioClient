package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class auX extends net.badlion.clientcommon.mods.render.bF {
   private static final Comparator<auW> cij = new auZ();
   private static final List<auW> cik = new ArrayList<>();
   private static final List<auW> cil = new ArrayList<>();
   private static List<auW> cim;
   private static boolean cin;
   private final transient Vg cio;
   private final transient Vg cip;
   private final transient MutableInt[] bEJ;
   private transient int bEN;
   @aBP
   private final MutableDouble logPersist = new MutableDouble(3.35);
   @aBP
   private final aCN pickupColor = new aCN(-11141291);
   @aBP
   private final aCN dropColor = new aCN(-43691);

   public auX() {
      super(LC.cW("Item Tracker"), LC.cW("Display items you've recently dropped or picked up"), false);
      this.a(new gb[]{gb.GRAPHICS});
      this.names.add("Item History");
      this.bEJ = new MutableInt[10];

      for (int var1 = 0; var1 < this.bEJ.length; var1++) {
         this.bEJ[var1] = new MutableInt(-1);
      }

      this.cio = db.minecraft.UW().b(Vl.BEEF);
      this.cip = db.minecraft.UW().b(Vl.STONE_SWORD);
      this.h(new net.badlion.a.b(l.BOTTOM_RIGHT, 0.284375F, 1.0F, 175.0F, 175.0F, 1920, 1080));
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.CHUNK_LOAD);
      super.init();
   }

   @Override
   public void reset() {
      this.logPersist.setValue(3.35);
      this.pickupColor.setColor(-11141291);
      this.dropColor.setColor(-43691);
      super.reset();
   }

   @Override
   public void bdq() {
      super.bdq();
      this.box.setSize(152.0F, 152.0F);
   }

   @Override
   public void onEvent(Event var1) {
      if (cin && var1 instanceof fq) {
         List<auW> var2 = biP();
         if (cim != null) {
            for (auW var5 : a(cim, var2)) {
               auW var6 = a(cik, var5);
               var6.ao(System.currentTimeMillis());
            }
         }

         cim = var2;
         this.pickupColor.awq();
         this.dropColor.awq();
      } else if (var1 instanceof fo && ((fo)var1).kw().lb()) {
         cim = null;
         cin = false;
      } else if (var1 instanceof eQ) {
         cin = true;
      }

      super.onEvent(var1);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      cin = true;
   }

   @Override
   protected void eF(boolean var1) {
      if (db.getInstance().fD().isOpen()) {
         this.aDY();
         this.bEN = 0;
         net.badlion.clientcommon.util.aF.glPushMatrix();
         this.a("+2 ", this.cio.aaQ(), 0.0F, 0.0F, true, this.pickupColor);
         this.a("-1 ", this.cip.aaQ(), 0.0F, 10.0F, true, this.dropColor);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.aDZ();
      } else {
         cil.clear();
         long var2 = System.currentTimeMillis();
         Iterator var4 = cik.iterator();

         while (var4.hasNext()) {
            auW var5 = (auW)var4.next();
            if (var5.getCount() != 0 && !(var2 - var5.getTimestamp() > this.logPersist.getValue() * 1000.0)) {
               int var6 = Collections.binarySearch(cil, var5, cij);
               if (var6 < 0) {
                  var6 = -var6 - 1;
               }

               cil.add(var6, var5);
            } else {
               var4.remove();
            }
         }

         this.fd(true);
         this.bEN = 0;
         int var9 = 0;
         net.badlion.clientcommon.util.aF.glPushMatrix();

         for (auW var7 : cil) {
            int var8 = var7.getCount();
            this.a((var8 < 0 ? "" : "+") + var7.getCount() + " ", var7.biO().aaQ(), 0.0F, var9 * 10, false, var8 < 0 ? this.dropColor : this.pickupColor);
            if (++var9 >= 10) {
               break;
            }
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.fe(true);
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zl(LC.b("Time on Screen"), this.logPersist, 1.0F, 8.0F, 0.05F),
            new Zh(LC.b("Text Shadow"), this.getTextModeSettings().jp()),
            new Zh(LC.b("Badlion Font"), this.getTextModeSettings().iG()),
            new Zh(LC.b("Vanilla Font"), this.getTextModeSettings().jn(), new auY(this))
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Pick-up"), this.pickupColor), new Zj(LC.b("Drop"), this.dropColor));
      return var3.r(this);
   }

   private void a(String var1, Xl var2, float var3, float var4, boolean var5, aCN var6) {
      if (var6 == null) {
         var6 = this.getTextModeSettings().jK();
      }

      Xl var7 = net.badlion.clientcommon.util.ab.mp(var1);
      var7.s(var2);
      this.a(this.bEJ[this.bEN++], var3, var4, var7, this.getTextModeSettings().iG().isTrue(), this.getTextModeSettings().jp().isTrue(), (aCN)var6);
   }

   private static List<auW> biP() {
      Vi var0 = db.minecraft.UP().YF();
      ArrayList var1 = new ArrayList();
      Vg var2 = var0.abj();
      if (!var2.isEmpty()) {
         a(var1, new auW(var2));
      }

      Vg var3 = var0.abl();
      if (!var3.isEmpty()) {
         a(var1, new auW(var3));
      }

      for (Vg var5 : var0.abk()) {
         if (!var5.isEmpty()) {
            a(var1, new auW(var5));
         }
      }

      boolean var8 = asw.isOnSkyblock();
      List var9 = var0.getContents();

      for (int var6 = 0; var6 < var9.size(); var6++) {
         if (!var8 || var6 != 8) {
            Vg var7 = (Vg)var9.get(var6);
            if (!var7.isEmpty()) {
               a(var1, new auW(var7));
            }
         }
      }

      return var1;
   }

   private static List<auW> a(List<auW> var0, List<auW> var1) {
      ArrayList var2 = new ArrayList();
      int var3 = var0.size() - 1;
      int var4 = var1.size() - 1;

      while (var3 != -1 && var4 != -1) {
         auW var5 = (auW)var0.get(var3);
         auW var6 = (auW)var1.get(var4);
         int var7 = var5.compareTo(var6);
         if (var7 > 0) {
            a(var2, new auW(var5.biO(), -var5.getCount()));
            var3--;
         } else if (var7 < 0) {
            a(var2, new auW(var6));
            var4--;
         } else {
            int var8 = var6.getCount() - var5.getCount();
            if (var8 != 0) {
               a(var2, new auW(var5.biO(), var8));
            }

            var3--;
            var4--;
         }
      }

      while (var3 != -1) {
         auW var9 = (auW)var0.get(var3);
         a(var2, new auW(var9.biO(), -var9.getCount()));
         var3--;
      }

      while (var4 != -1) {
         auW var10 = (auW)var1.get(var4);
         a(var2, new auW(var10));
         var4--;
      }

      return var2;
   }

   private static auW a(List<auW> var0, auW var1) {
      int var2 = Collections.binarySearch(var0, var1);
      if (var2 >= 0) {
         auW var3 = (auW)var0.get(var2);
         var3.hm(var3.getCount() + var1.getCount());
         return var3;
      } else {
         var2 = -var2 - 1;
         var0.add(var2, var1);
         return var1;
      }
   }
}
