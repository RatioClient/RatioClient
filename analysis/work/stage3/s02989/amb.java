package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.clientcommon.util.Pair;

public class amb {
   private List<amh> aaB = new ArrayList<>();
   private amg requirements = amg.bxj;
   private amp meta = new amp();
   private List<amq> sectionMetas = new ArrayList<>();
   private String name = "An unnamed route";
   private String bwK = "An Unknown Player";
   private String bwL = "An unnamed route";

   public amb() {
   }

   public amb(amb var1) {
      this.aaB = var1.aaB.stream().map(var1x -> new amh(var1x, this)).collect(Collectors.toList());
      this.requirements = var1.requirements;
      this.meta = new amp(var1.meta);
      this.sectionMetas = var1.sectionMetas.stream().map(amq::new).collect(Collectors.toList());
      this.name = var1.name;
      this.bwK = var1.bwK;
      this.bwL = var1.bwL;
   }

   public boolean a(amg var1) {
      return this.requirements.c(var1);
   }

   public amh aMe() {
      if (this.aaB.isEmpty()) {
         this.aMg();
      }

      return this.aaB.get(this.aaB.size() - 1);
   }

   public amh aMf() {
      if (this.aaB.isEmpty()) {
         this.aMg();
      }

      return this.aaB.get(0);
   }

   public void aMg() {
      this.aaB.add(new amh(this));
   }

   public List<amh> aMh() {
      return this.aaB;
   }

   public void a(amu var1) {
      this.requirements = this.requirements.b(var1);
   }

   public void aMi() {
      this.requirements = this.requirements.fw(true);
   }

   public void aMj() {
      this.requirements = this.requirements.fx(true);
   }

   public void aMk() {
      this.requirements = this.requirements.fy(true);
   }

   public amg aMl() {
      return this.requirements;
   }

   public void setName(String var1) {
      this.bwL = var1;
      String[] var2 = var1.split("-");
      this.bwK = var2[0];
      if (var2.length > 1) {
         this.name = var2[1];
      }
   }

   public String aMm() {
      return this.bwL;
   }

   public String getName() {
      return this.name;
   }

   public String aMn() {
      return this.bwK;
   }

   public void a(DataOutputStream var1) {
      var1.writeInt(this.aaB.size());

      for (amh var3 : this.aaB) {
         var3.a(var1);
      }
   }

   public static amb e(DataInputStream var0) {
      amb var1 = new amb();
      int var2 = var0.readInt();

      for (int var3 = 0; var3 < var2; var3++) {
         amh var4 = amh.a(var0, var1);
         if (!a(var4)) {
            var1.aaB.add(var4);
         } else {
            List var5 = a(var4, var1);
            var1.aaB.addAll(var5);
         }
      }

      return var1;
   }

   private static List<amh> a(amh var0, amb var1) {
      ArrayList var2 = new ArrayList();
      amh var3 = new amh(var1);
      int var4 = 0;

      for (Pair var6 : var0.aMV()) {
         var3.a((aml)var6.getA(), (int[])var6.getB());
         if (var6.getA() == aml.ITEM_DROP && !var6.equals(var0.aMV().get(var0.aMV().size() - 1))) {
            double var7 = 10000.0;
            int var9 = 0;

            for (int var10 = var4; var10 < var0.aMU().size(); var10++) {
               int[] var11 = var0.aMU().get(var10);
               double var12 = Math.pow(var11[0] - ((int[])var6.getB())[0], 2.0)
                  + Math.pow(var11[1] - ((int[])var6.getB())[1], 2.0)
                  + Math.pow(var11[2] - ((int[])var6.getB())[2], 2.0);
               if (var12 < var7) {
                  var9 = var10;
                  var7 = var12;
               }
            }

            if (!(var7 > 100.0)) {
               for (int var15 = var4; var15 < var9; var15++) {
                  var3.n(var0.aMU().get(var15));
               }

               var4 = var9;
               var2.add(var3);
               var3 = new amh(var1);
            }
         }
      }

      for (int var14 = var4; var14 < var0.aMU().size(); var14++) {
         var3.n(var0.aMU().get(var14));
      }

      var2.add(var3);
      return var2;
   }

   private static boolean a(amh var0) {
      for (Pair var2 : var0.aMV()) {
         if (var2.equals(var0.aMV().get(var0.aMV().size() - 1))) {
            return false;
         }

         if (var2.getA() == aml.ITEM_DROP) {
            return true;
         }
      }

      return false;
   }

   public void b(amg var1) {
      this.requirements = var1;
   }

   public amp aMo() {
      return this.meta;
   }

   public List<amq> aMp() {
      return this.sectionMetas;
   }

   public void a(amp var1) {
      if (var1 == null) {
         var1 = new amp();
      }

      this.meta = var1;
   }

   public void ag(List<amq> var1) {
      if (var1 == null) {
         var1 = new ArrayList();
      }

      this.sectionMetas = (List<amq>)var1;
   }

   public amq b(amh var1) {
      int var2 = this.aaB.indexOf(var1);
      if (var2 == -1) {
         return amq.EMPTY;
      } else {
         while (var2 >= this.sectionMetas.size()) {
            this.sectionMetas.add(new amq());
         }

         return this.sectionMetas.get(var2);
      }
   }
}
