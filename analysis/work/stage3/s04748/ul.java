package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ul extends tX {
   private final sA OT;
   private ahT OU = ahT.QUADRATIC;
   private MutableBoolean OV = new MutableBoolean(true);
   private MutableBoolean OW = new MutableBoolean(false);
   private MutableBoolean OX = new MutableBoolean(false);

   public ul(sA var1) {
      super(LC.b("Replay Path Smoothing"), LC.b("Confirm"), LC.b("Cancel"));
      this.OT = var1;
      this.setup();
   }

   @Override
   public Collection<zu<?>> wI() {
      return Lists.newArrayList(
         new zu[]{
            new zt()
               .bT("replay-edit-popup-entry")
               .d(new zu[]{new Ah(LC.b("Smooth Position")).bT("replay-edit-popup-entry-text"), new Ar(this.OV).bT("replay-edit-popup-icon")}),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(new zu[]{new Ah(LC.b("Smooth Angle")).bT("replay-edit-popup-entry-text"), new Ar(this.OW).bT("replay-edit-popup-icon")}),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(new zu[]{new Ah(LC.b("Smooth Time")).bT("replay-edit-popup-entry-text"), new Ar(this.OX).bT("replay-edit-popup-icon")})
         }
      );
   }

   @Override
   public void wK() {
      super.wK();

      List var1;
      try {
         var1 = this.wN();
      } catch (ul.a var5) {
         db.getInstance().fI().f(new qC(LC.b("Could not smooth path!"), var5.getMessage(), LC.b("Close")));
         return;
      }

      String var2 = this.OT.wy().FK();
      agC var3 = db.getInstance().fC().ayj().gc(var2);
      ahQ var4 = new ahQ().b(var3).P(var1).a(this.OU).eV(this.OV.getValue()).eW(this.OW.getValue()).eX(this.OX.getValue());
      var4.aBz();
      var3.a(var3.aAo());
      var3.aAo().aAZ();
   }

   private List<ahD> wN() {
      He var1 = this.OT.wy();
      List var2 = var1.FF();
      if (var2 != null && var2.size() > 2) {
         ArrayList var3 = new ArrayList();
         Iterator var4 = var2.iterator();

         while (true) {
            if (!var4.hasNext()) {
               Collections.sort(var3, new um(this));
               ahD var15 = (ahD)var3.get(0);
               ahD var16 = (ahD)var3.get(var3.size() - 1);
               String var17 = var1.FK();
               agC var7 = db.getInstance().fC().ayj().gc(var17);
               if (var7 == null) {
                  throw new ul.a(LC.b("Could not find timeline!"));
               }

               long var8 = var15.getTime();
               long var10 = var16.getTime();
               ahE var12 = var7.aAo();

               for (ahD var14 : var12.aAX()) {
                  if (var14.getTime() > var8 && var14.getTime() < var10 && !var3.contains(var14)) {
                     throw new ul.a(LC.b("Found unselected keyframe between selection!"));
                  }
               }

               return var3;
            }

            ahF var5 = (ahF)var4.next();
            if (!(var5 instanceof ahD)) {
               break;
            }

            ahD var6 = (ahD)var5;
            if (!var6.d(agD.bdV).isPresent()) {
               break;
            }

            var3.add(var6);
         }

         throw new ul.a(LC.b("Only position keyframes can be used!"));
      } else {
         throw new ul.a(LC.b("Not enough keyframes selected!"));
      }
   }

   private static class a extends Exception {
      public a(String var1) {
         super(var1);
      }
   }
}
