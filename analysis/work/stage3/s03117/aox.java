package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class aox {
   private final transient Map<asw.a, aow[]> bEl = new HashMap<>();
   private final transient Map<String, aow> bEm = new HashMap<>();
   protected transient aCN color = null;
   protected transient boolean bEn = false;
   protected transient List<String> bEo = new ArrayList<>();
   @aBP
   private final Map<String, aox.b> collectionStatusSave = new HashMap<>();

   public abstract void aRs();

   public abstract boolean shouldRender();

   public void aRu() {
      this.aRs();

      for (aow[] var2 : this.bEl.values()) {
         for (aow var6 : var2) {
            this.bEm.put(var6.getIngameName(), var6);
         }
      }
   }

   public void aRv() {
      this.aRw();
   }

   private void aRw() {
      aox.b var1 = this.collectionStatusSave.get(asw.getProfileName());
      if (var1 != null) {
         for (aow[] var3 : this.bEl.values()) {
            for (aow var7 : var3) {
               aow.a var8 = var1.io(var7.getApiName());
               if (var8 != null) {
                  var7.a(var8);
               }
            }
         }
      }
   }

   private void aRx() {
      aox.b var1 = this.collectionStatusSave.get(asw.getProfileName());
      if (var1 == null) {
         var1 = new aox.b(null);
         this.collectionStatusSave.put(asw.getProfileName(), var1);
      }

      var1.clear();

      for (aow[] var3 : this.bEl.values()) {
         for (aow var7 : var3) {
            var1.a(var7.getApiName(), var7.aRt());
         }
      }
   }

   public void cZ(float var1) {
      if (asw.isInTheRift() && this.shouldRender()) {
         asw.a var2 = asw.getCurrentRiftArea();
         if (var2 != null) {
            aow[] var3 = this.bEl.get(var2);
            if (var3 != null) {
               for (aow var7 : var3) {
                  var7.a(var1, this.color);
               }
            }
         }
      }
   }

   public void in(String var1) {
      if (this.bEo.contains(var1)) {
         aow var2 = this.t(this.bEl.values());
         if (var2 == null) {
            return;
         }

         var2.a(aow.a.COLLECTED);
         this.aRx();
      }
   }

   public void KO() {
      if (asw.isInTheRift() && db.minecraft.UP() != null && db.minecraft.UP().Zb() != null && db.minecraft.UP().Zb() instanceof UZ) {
         List var1 = this.aRy();
         List var2 = this.fI(this.bEn);
         boolean var3 = false;
         List var4 = this.aRz();

         for (asw.a var6 : var4) {
            if (this.bEl.containsKey(var6)) {
               for (aow var10 : this.bEl.get(var6)) {
                  var10.a(aow.a.UNKNOWN);
                  var3 = true;
               }
            }
         }

         for (aox.a var15 : var1) {
            aow var18 = this.bEm.get(var15.getName());
            if (var18 != null) {
               var18.a(var15.isCompleted() ? aow.a.COLLECTED : aow.a.NOT_COLLECTED);
               var3 = true;
            }
         }

         for (asw.a var16 : var2) {
            if (this.bEl.containsKey(var16)) {
               for (aow var25 : this.bEl.get(var16)) {
                  var25.a(aow.a.COLLECTED);
                  var3 = true;
               }
            }
         }

         for (asw.a var17 : var4) {
            aow[] var20 = this.bEl.get(var17);
            if (var20 != null) {
               for (aow var11 : var20) {
                  if (var11.aRt() == aow.a.UNKNOWN) {
                     var11.a(aow.a.COLLECTED);
                     var3 = true;
                  }
               }
            }
         }

         if (var3) {
            this.aRx();
         }
      }
   }

   private aow t(Collection<aow[]> var1) {
      UP var2 = db.minecraft.UP();
      if (var2 == null) {
         return null;
      } else {
         double var3 = var2.lO();
         double var5 = var2.lP();
         double var7 = var2.lQ();
         double var9 = Double.POSITIVE_INFINITY;
         aow var11 = null;

         for (aow[] var13 : var1) {
            for (aow var17 : var13) {
               double var18 = var17.R(var3, var5, var7);
               if (var18 < var9) {
                  var9 = var18;
                  var11 = var17;
               }
            }
         }

         return var11;
      }
   }

   private List<aox.a> aRy() {
      ArrayList var1 = new ArrayList();
      UZ var2 = (UZ)db.minecraft.UP().Zb();
      if (var2.ZQ() != null) {
         String var3 = WY.getTextWithoutFormattingCodes(var2.ZQ());
         if (var3.equals("Rift Guide")) {
            for (Vg var5 : var2.getContents()) {
               if (!var5.isEmpty()) {
                  List var6 = var5.dB(false);
                  if (var6.size() >= 10) {
                     for (String var8 : var6) {
                        this.a(var1, var8);
                     }
                  }
               }
            }
         } else {
            for (Vg var10 : var2.getContents()) {
               if (!var10.isEmpty()) {
                  String var11 = var10.getDisplayName();
                  this.a(var1, var11);
               }
            }
         }
      }

      return var1;
   }

   private void a(List<aox.a> var1, String var2) {
      var2 = WY.getTextWithoutFormattingCodes(var2).trim();
      if (var2.startsWith("✔")) {
         var2 = var2.replace("✔", "").trim();
         if (var2.startsWith("Enigma: ") || var2.startsWith("Montezuma")) {
            var1.add(new aox.a(true, var2));
         }
      } else {
         if (var2.startsWith("⇨")) {
            var2 = var2.replace("⇨", "").trim();
         }

         if (var2.startsWith("Enigma: ") || var2.startsWith("Montezuma")) {
            var1.add(new aox.a(false, var2));
         }
      }
   }

   private List<asw.a> fI(boolean var1) {
      ArrayList var2 = new ArrayList();
      UZ var3 = (UZ)db.minecraft.UP().Zb();
      if (var3.ZQ() != null) {
         String var4 = WY.getTextWithoutFormattingCodes(var3.ZQ());
         if (var4.equals("Rift Guide")) {
            for (Vg var6 : var3.getContents()) {
               if (!var6.isEmpty()) {
                  List var7 = var6.dB(false);
                  if (var7.size() >= 10) {
                     for (String var9 : var7) {
                        String var10 = WY.getTextWithoutFormattingCodes(var9);
                        if (var10.equals("IT'S ALL DONE!") || var1 && var10.equals("Enigma Souls: 8/8")) {
                           String var11 = WY.getTextWithoutFormattingCodes(var6.getDisplayName());

                           for (asw.a var15 : asw.a.values()) {
                              if (var11.startsWith(var15.getIngameName())) {
                                 var2.add(var15);
                                 break;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private List<asw.a> aRz() {
      ArrayList var1 = new ArrayList();
      UZ var2 = (UZ)db.minecraft.UP().Zb();
      if (var2.ZQ() != null) {
         String var3 = WY.getTextWithoutFormattingCodes(var2.ZQ());
         if (var3.equals("Rift Guide")) {
            label52:
            for (Vg var5 : var2.getContents()) {
               if (!var5.isEmpty()) {
                  List var6 = var5.dB(false);
                  if (var6.size() >= 10) {
                     for (String var8 : var6) {
                        String var9 = WY.getTextWithoutFormattingCodes(var8);
                        if (var9.startsWith("✔")) {
                           String var10 = WY.getTextWithoutFormattingCodes(var5.getDisplayName());
                           asw.a[] var11 = asw.a.values();
                           int var12 = var11.length;

                           for (int var13 = 0; var13 < var12; var13++) {
                              asw.a var14 = var11[var13];
                              if (var10.startsWith(var14.getIngameName())) {
                                 var1.add(var14);
                                 continue label52;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   protected void a(asw.a var1, aow... var2) {
      this.bEl.put(var1, var2);
   }

   private static class a {
      private final boolean btx;
      private final String name;

      public a(boolean var1, String var2) {
         this.btx = var1;
         this.name = var2;
      }

      public boolean isCompleted() {
         return this.btx;
      }

      public String getName() {
         return this.name;
      }
   }

   private static class b {
      @aBP
      private final Map<String, aow.a> waypointStatus = new HashMap<>();

      private b() {
      }

      public aow.a io(String var1) {
         return this.waypointStatus.get(var1);
      }

      public void a(String var1, aow.a var2) {
         this.waypointStatus.put(var1, var2);
      }

      public void clear() {
         this.waypointStatus.clear();
      }
   }
}
