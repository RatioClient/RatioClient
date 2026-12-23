package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;

public class rQ extends yM {
   private final zu<?> ME;
   private final AtomicReference<List<rQ.a>> MF = new AtomicReference<>();
   private final AtomicReference<rQ.a> MG = new AtomicReference<>();

   public rQ() {
      this.aM(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("full-screen-menu-container"))
         .d(
            new zu[]{
               new Ac().BV(),
               new zt()
                  .bT("replay-keyframe-menu-main-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("replay-keyframe-menu-wrapper-container")
                           .d(
                              new zu[]{
                                 this.ME = ((Ab)new Ab().bT("replay-keyframe-menu-center-container")).l(this.wg()),
                                 ((Ab)new Ab().bT("replay-loading-menu-bottom-container"))
                                    .d(
                                       new zu[]{
                                          ((AO)new AO(LC.b("Overwrite layer")).bT("replay-loading-menu-button")).f(new rR(this)),
                                          ((AO)new AO(LC.b("Save timeline as")).bT("replay-loading-menu-button")).f(new rU(this)),
                                          ((AO)new AO(LC.b("Rename layer")).bT("replay-loading-menu-button")).f(new rV(this)),
                                          ((AO)new AO(LC.b("Delete layer")).bT("replay-loading-menu-button")).f(new rW(this)),
                                          ((AO)new AO(LC.b("Create new layer")).bT("replay-loading-menu-button")).f(new rX(this))
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.minecraft.k(null);
   }

   private void wd() {
      rQ.a var1 = this.MG.get();
      afR var2 = db.getInstance().fC();
      Map var3 = var2.ayj().azj();
      var1.ML = var2.ayj().azl();
      var3.put(var1.name, var1.ML);
      var2.bcp.aAD().l(var3);
   }

   private void we() {
      String var1 = this.MG.get().name;
      if (var1.isEmpty()) {
         this.b(LC.b("You can not rename the default timeline!"), null);
      } else {
         db.getInstance().fI().a(new qp(var1, LC.cW("Rename"), LC.cW("Name"), LC.cW("Cancel"), LC.cW("Rename"), null, new rY(this)), true);
      }
   }

   private void save() {
      String var1 = this.MG.get().name;
      db.getInstance()
         .fI()
         .a(new qp(var1.isEmpty() ? LC.b("Default") : var1, LC.cW("Save as..."), LC.cW("Name"), LC.cW("Cancel"), LC.cW("Save"), null, new rZ(this)), true);
   }

   private void wf() {
      db.getInstance().fI().a(new qp(LC.b("Empty layer"), LC.cW("Create new layer"), LC.cW("Name"), LC.cW("Cancel"), LC.cW("Save"), null, new sc(this)), true);
   }

   private void delete() {
      rQ.a var1 = this.MG.get();
      if (var1.name.isEmpty()) {
         this.b(LC.b("You can not delete the default timeline!"), null);
      } else {
         afR var2 = db.getInstance().fC();
         if (var2.ayj().azm().equalsIgnoreCase(var1.name)) {
            agC var3 = var2.ayj().gc("");
            var2.ayj().gb("");
            var2.ayj().a(var3);
         }

         var2.ayj().azj().remove(var1.name);
         this.wh();
         sA var4 = db.getInstance().fI().r(sA.class);
         if (var4 != null) {
            var4.f(rQ.class);
         }
      }
   }

   private Collection<zu<?>> wg() {
      ArrayList var1 = new ArrayList();
      afR var2 = db.getInstance().fC();
      agW var3 = var2.bcp;
      if (var3 != null) {
         Map var4 = var2.ayj().azj();
         if (var4 != null) {
            String var5 = var2.ayj().azm();
            rQ.a var6 = null;
            ArrayList var7 = new ArrayList(var4.size());

            for (Entry var9 : var4.entrySet()) {
               rQ.a var10 = new rQ.a((String)var9.getKey(), (ahH)var9.getValue(), null);
               if (var10.name.equals(var5)) {
                  var6 = var10;
               }

               var7.add(var10);
            }

            Collections.sort(var7, new sf(this));

            for (rQ.a var12 : var7) {
               Ay var13 = ((AM)new AM("replay-keyframe-menu-keyframe").bT("replay-keyframe-menu-keyframe")).j(new rT(this, var12)).f(new rS(this, var12));
               var13.d(new zu[]{new Ah(var12.name.isEmpty() ? LC.b("Default") : var12.name).bT("transparent-text-button-text")});
               var1.add(var13);
            }

            this.MF.set(var7);
            this.MG.set(var6);
         }
      }

      return var1;
   }

   private void wh() {
      for (zu var2 : this.ME.getChildren()) {
         var2.rE();
      }

      this.ME.getChildren().clear();
      this.ME.l(this.wg());
      this.ME.Bl();
   }

   private void b(String var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      db.getInstance().fI().a(new qk(LC.b("Warning"), var1, LC.b("Confirm"), null, var2), true);
   }

   private static class a {
      private String name;
      private ahH ML;
      private Ah<?> CG = null;

      private a(String var1, ahH var2) {
         this.name = var1;
         this.ML = var2;
      }

      private void setName(String var1) {
         this.name = var1;
         if (this.CG != null) {
            this.CG.ca(var1.isEmpty() ? LC.b("Default") : var1);
         }
      }
   }
}
