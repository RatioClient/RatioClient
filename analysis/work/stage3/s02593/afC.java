package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afC {
   private static final Logger LOGGER = LogManager.getLogger(afC.class);
   @aBP
   private final MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   private final MutableFloat soundVolume = new MutableFloat(-10.0F);
   @aBP
   private String selectedKillSoundName = "";
   @aBP
   private afB hitType;
   private transient File bbQ;

   public afC() {
      this(null);
   }

   public afC(afB var1) {
      if (var1 != null) {
         this.hitType = var1;
      }

      this.fV(this.selectedKillSoundName);
   }

   public String axE() {
      return this.selectedKillSoundName;
   }

   public void fU(String var1) {
      this.selectedKillSoundName = var1;
      this.fV(var1);
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public MutableFloat axF() {
      return this.soundVolume;
   }

   public InputStream axG() {
      File var1 = this.bbQ;
      if (var1 != null) {
         try {
            return new FileInputStream(var1);
         } catch (IOException var3) {
            this.selectedKillSoundName = "oof.wav";
            this.bbQ = null;
            throw var3;
         }
      } else {
         try {
            return net.badlion.clientcommon.util.x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
         } catch (Exception var4) {
            LOGGER.error(var4.getMessage(), var4);
            return null;
         }
      }
   }

   public afB axA() {
      return this.hitType;
   }

   public void reset() {
      this.enabled.setValue(true);
      this.soundVolume.setValue(-10.0F);
      this.fV("");
   }

   public void axH() {
      this.fV(this.selectedKillSoundName);
   }

   private void fV(String var1) {
      if (var1.isEmpty()) {
         var1 = "oof.wav";
         this.selectedKillSoundName = "oof.wav";
      }

      String var2 = "config/oofmod/sounds/" + var1;
      File var3 = new File(db.minecraft.UE(), var2);
      if (var3.exists() && !var1.equals("oof.wav")) {
         this.bbQ = new File(db.minecraft.UE(), var2);
      } else {
         this.selectedKillSoundName = "oof.wav";
         this.bbQ = null;
      }
   }
}
