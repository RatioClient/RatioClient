package net.badlion.a;
import mc.*;


import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class vP extends yM {
   static java.io.File xs() {
      return Qf;
   }


   private static final Logger LOGGER = LogManager.getLogger(vP.class);
   @aBV
   public static final String Qu = LC.b("Load Schematic");
   @aBV
   public static final String Qv = LC.b("Select the schematic to load");
   private static final FileFilter Qw = new vQ();
   private static final FileFilter Qx = new vR();
   private static final File Qf = new File(db.minecraft.UE() + "/schematics");
   private final File MO = Qf;
   private final AtomicReference<List<vP.a>> Qy = new AtomicReference<>(new LinkedList<>());
   private final Executor Qz = aBu.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Schematica Thread %d").build());
   public vP.a QA;

   public vP() {
      this.aM(true);
      HQ var1 = (HQ)new HQ(Qu, Qv)
         .d(
            new zu[]{
               new zt().bT("schematica-menu-load-anchor").l(this.xq()),
               ((Ab)new Ab().bT("schematica-menu-load-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Open Scheme Folder")).bT("schematica-menu-load-footer-button")).f(new vS(this)),
                        ((AO)((AO)new AO(LC.b("Load Schematic")).bT("schematica-menu-load-footer-button")).bT("schematica-menu-load-footer-load-button"))
                           .f(new vT(this))
                     }
                  )
            }
         );
      this.p(var1);
      this.zy().v(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zu<?>> xq() {
      this.xr();
      ArrayList var1 = new ArrayList();

      for (vP.a var3 : this.Qy.get()) {
         if (this.QA == null) {
            this.QA = var3;
         }

         var1.add(new HP(this, var3).s(new vU(this, var3)));
      }

      if (var1.isEmpty()) {
         var1.add(new HP(this));
      }

      return var1;
   }

   private void xr() {
      LinkedList var3 = new LinkedList();
      if (!this.MO.getAbsolutePath().equals(Qf.getAbsolutePath())) {
         vP.a var4 = new vP.a(this.MO.getParentFile(), "..", true, null);
         var4.Nd = false;
         var4.itemStack = db.minecraft.UW().b(Vl.LAVA_BUCKET);
         var3.add(var4);
      }

      File[] var12 = this.MO.listFiles(Qw);
      if (var12 != null) {
         Arrays.sort(var12, new vV(this));

         for (File var8 : var12) {
            if (var8 != null) {
               String var1 = var8.getName();
               File[] var9 = var8.listFiles();
               Vl var2 = var9 != null && var9.length != 0 ? Vl.WATER_BUCKET : Vl.BUCKET;
               vP.a var10 = new vP.a(var8, var1, var8.isDirectory(), null);
               var10.Nd = false;
               var10.itemStack = db.minecraft.UW().b(var2);
               var3.add(var10);
            }
         }
      }

      File[] var13 = this.MO.listFiles(Qx);
      if (var13 != null && var13.length != 0) {
         Arrays.sort(var13, new vW(this));

         for (File var21 : var13) {
            String var11 = var21.getName();
            var3.add(new vP.a(var21, var11, var21.isDirectory(), null));
         }

         this.Qz.execute(new vX(this, var3));
      } else {
         vP.a var14 = new vP.a(null, "-- " + LC.b("No schematic") + " --", false, null);
         var14.Nd = false;
         var14.itemStack = db.minecraft.UW().b(UX.DIRT);
         var3.add(var14);
      }

      this.Qy.set(new ArrayList<>(var3));
      if (this.QA == null && !var3.isEmpty()) {
         vP.a var16 = null;

         for (vP.a var20 : (Iterable<vP.a>)(var3)) {
            if (!var20.QE && var20.file != null) {
               var16 = var20;
               break;
            }
         }

         this.QA = var16;
      }
   }

   static {
      if (!Qf.exists() && !Qf.mkdirs()) {
         LOGGER.warn("Failed to create schematic directory " + Qf.getAbsolutePath());
      }
   }

   public static class a {
      private final File file;
      private final String name;
      private final String displayName;
      private final boolean QE;
      private Vg itemStack;
      private boolean Nd;

      static File a(a var0) {
         return var0.file;
      }

      static boolean a(a var0, boolean var1) {
         var0.Nd = var1;
         return var1;
      }

      static Vg a(a var0, Vg var1) {
         var0.itemStack = var1;
         return var1;
      }

      static boolean b(a var0) {
         return var0.QE;
      }

      static boolean c(a var0) {
         return var0.Nd;
      }

      private a(File var2, String var3, boolean var4) {
         this.file = var2;
         this.name = var3;
         this.QE = var4;
         if (var4) {
            this.displayName = var3 + "/";
         } else {
            this.displayName = FilenameUtils.getBaseName(var3);
         }

         this.itemStack = null;
         this.Nd = true;
      }

      a( java.io.File v0,  java.lang.String v1,  boolean v2,  net.badlion.a.vQ v3) {
         this(v0, v1, v2);
      }

      public String getDisplayName() {
         return this.displayName;
      }
   }
}
