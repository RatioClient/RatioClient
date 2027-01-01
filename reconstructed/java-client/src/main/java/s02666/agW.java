package net.badlion.a;
import mc.*;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class agW {
   static void f(agW var0) throws IOException {
      var0.aAG();
   }


   static aio a(agW var0) {
      return var0.bdr;
   }

   static aha b(agW var0) {
      return var0.beG;
   }

   static Map c(agW var0) {
      return var0.bds;
   }

   static List d(agW var0) {
      return var0.ajg;
   }

   static aif e(agW var0) {
      return var0.bcy;
   }

   private static final Logger LOGGER = LogManager.getLogger(agW.class);
   private static final File ben = new File(db.minecraft.UE(), "replay_recordings/");
   public static final String beo = "metaData.json";
   public static final String bep = "recording.tmcpr";
   public static final String beq = "resourcepack/%s.zip";
   public static final String ber = "resourcepack/index.json";
   public static final String bes = "thumb";
   public static final String bet = "thumb.jpg";
   public static final String beu = "visibility";
   public static final String bev = "visibility.json";
   public static final String bew = "markers.json";
   public static final String bex = "asset/%s_%s.%s";
   public static final Pattern bey = Pattern.compile("asset/.*");
   public static final String bez = "mods.json";
   public static final String beA = "timelines.json";
   public static final String beB = "layers.json";
   public static final String beC = "badlion.json";
   private boolean beD = false;
   private File beE;
   private File beF;
   private aha beG;
   private agZ beH;
   private aio bdr;
   public UUID beI;
   public String selfName;
   private Map<String, ahH> bds;
   private List<agO> ajg;
   private aif bcy;

   public agW() throws IOException {
      this.beD = true;
      if (!ben.exists()) {
         ben.mkdir();
      }

      this.beE = new File(ben, new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".mcpr");
      this.aAG();
   }

   public agW(@NotNull File var1) throws IOException {
      if (!ben.exists()) {
         ben.mkdir();
      }

      this.beE = var1;
      this.beF = new File(ben, var1.getName() + ".mcpr_temp");
      this.aAG();
   }

   public aha aAD() {
      return this.beG;
   }

   public agZ aAE() {
      if (this.beH != null && !this.beD) {
         return this.beH;
      } else {
         throw new IllegalStateException("CALLED READ() ON RECORDING REPLAY FILE");
      }
   }

   public void a(long var1, Set<String> var3) {
      this.beG.eU(false);
      air var4 = air.currentVersion();
      aio var5 = new aio();
      var5.D(System.currentTimeMillis());
      var5.eY((int)var1);
      var5.gn(db.minecraft.getVersionName());
      var5.m(var3.toArray(new String[0]));
      var5.go("MCPR");
      var5.eZ(var4.getFileFormatVersion());
      var5.fa(db.minecraft.getProtocolVersion());
      var5.gp("BadlionClient " + db.getInstance().getWrapper().getBlcVersion());
      String var6 = db.minecraft.Vy();
      var5.ec(var6);
      var5.x(this.beI);
      var5.gq(this.selfName);
      afR.bcf.submit(() -> {
         this.beG.c(var5);
         this.beG.l(new HashMap<>());
         this.beG.O(new ArrayList<>());
         this.beG.b(db.getInstance().fC().ayk());
         this.close();
         LOGGER.info("Closing replay file handle");
      });
   }

   public void startRecording() {
      this.beG.eU(true);
   }

   public void close() {
      try {
         aha.a var1 = this.beG.aAS();
         this.beG.close();
         this.beH.close();
         switch (var1) {
            case NOTHING:
            default:
               break;
            case MOVE:
               if (this.beE.exists()) {
                  this.delete(this.beE);
               }

               Files.move(this.beF.toPath(), this.beE.toPath());
               break;
            case DELETE:
               this.delete(this.beF);
         }
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   public void aAF() {
      this.eT(true);
   }

   public void save() {
      this.eT(false);
   }

   private void eT(boolean var1) {
      if (this.beH != null && !this.beD) {
         afR.bch = true;
         afR.bcg = this.beE.getName();
         afR.bcf.submit(new agX(this, var1));
      } else {
         throw new RuntimeException("CALLED SAVE() ON RECORDING REPLAY FILE");
      }
   }

   private void delete(File var1) throws IOException {
      File[] var2 = var1.listFiles();
      if (var2 != null) {
         for (File var6 : var2) {
            this.delete(var6);
         }
      }

      Files.deleteIfExists(var1.toPath());
   }

   public boolean isRecording() {
      return this.beG != null && this.beG.isRecording();
   }

   public void a(aio var1) {
      if (var1 != null) {
         this.bdr = var1;
      }
   }

   public void j(Map<String, ahH> var1) {
      if (var1 != null) {
         this.bds = var1;
      }
   }

   public void q(List<agO> var1) {
      if (var1 != null) {
         this.ajg = var1;
      }
   }

   public void a(aif var1) {
      if (var1 != null) {
         this.bcy = var1;
      }
   }

   private void aAG() throws IOException {
      if (!this.beD) {
         Files.copy(this.beE.toPath(), this.beF.toPath());
      }

      this.beG = new aha(this, this.beD ? this.beE : this.beF, !this.beD);
      if (!this.beD) {
         File var1 = this.beE;
         File var2;
         LOGGER.info("Opening {} / {}", var1.getPath(), var2 = var1.getAbsoluteFile());
         this.beH = new agZ(var2);
      }
   }

   public Map<String, ahH> azj() {
      return this.bds;
   }

   public age aAH() {
      return new age(this.beH.aAJ(), this.beH.aAN(), this.beH.aAM());
   }

   public aif b(age var1) {
      aif var2 = this.beH.aAP();
      var2.d(var1);
      return var2;
   }

   public File getFile() {
      return this.beE;
   }
}
