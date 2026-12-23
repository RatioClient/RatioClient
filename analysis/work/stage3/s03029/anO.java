package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class anO {
   private static final Logger LOGGER = LogManager.getLogger(anO.class);
   private String displayName = "";
   private anN bCo;
   private float bCp = 0.0F;
   private Pair<Float, anK.a> bCq;
   private String bCr = "";
   private float bCs = 0.0F;
   private boolean bCt;
   private final asF bCu;
   private asF bCv;
   private UUID uuid;
   private String uniqueId;
   private String skin;
   private Vg stack;

   public anO(asF var1, @NotNull anN var2, boolean var3, float var4, String var5, String var6, UUID var7, String var8, Vg var9) {
      this.bCu = var1;
      this.bCv = var1;
      this.displayName = var2.getName();
      this.bCt = var3;
      this.bCp = var4;
      this.bCo = var2;
      this.uuid = var7;
      this.uniqueId = var8;
      this.skin = var6;
      this.stack = var9;
   }

   private void ik(String var1) {
      if (var1 != null) {
         String[] var2 = var1.split("_");
         if (var2.length >= 3) {
            this.bCr = var2[2];
            String var3 = var2[var2.length - 1];
            if (var1.contains("TIER_BOOST") && asF.values().length > this.bCu.ordinal() + 1) {
               this.bCv = asF.values()[this.bCu.ordinal() + 1];
            }

            if ((!var1.contains("VAMPIRE") || !this.displayName.equalsIgnoreCase("bat"))
               && (!var1.contains("JERRY") || !this.displayName.equalsIgnoreCase("jerry"))) {
               switch (var3) {
                  case "COMMON":
                     this.bCs = 0.2F;
                     break;
                  case "UNCOMMON":
                     this.bCs = 0.3F;
                     break;
                  case "RARE":
                     this.bCs = 0.4F;
                     break;
                  case "EPIC":
                     this.bCs = 0.5F;
               }
            } else {
               this.bCv = asF.MYTHIC;
            }
         }
      }
   }

   public static anO a(anK.b var0, Vg var1) {
      asF var2 = asF.COMMON;

      try {
         var2 = asF.valueOf(var0.tier.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var4) {
      }

      anN var3 = anN.ofId(var0.type.toUpperCase(Locale.ROOT)).orElseThrow(() -> new anH("Unknown pet type! " + var0.type));
      return new anO(var2, var3, var0.active, var0.exp, var0.heldItem, var0.skin, var0.uuid, var0.uniqueId, var1);
   }

   public anK.a aQx() {
      if (this.bCq != null && this.bCp == this.bCq.getA()) {
         return this.bCq.getB();
      } else {
         anK.a var1 = anK.a(this.bCp, this.aQH(), this.aQv());
         this.bCq = Pair.of(this.bCp, var1);
         return var1;
      }
   }

   public int aQv() {
      return this.bCo.aQv();
   }

   public void b(asF var1) {
      this.bCv = var1;
   }

   public asF aQy() {
      return this.bCv;
   }

   public int aQz() {
      return this.aQx().getLevel();
   }

   public void di(float var1) {
      this.bCp = var1;
   }

   public float aQA() {
      return this.bCp;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public void setDisplayName(String var1) {
      this.displayName = var1;
   }

   public String fH(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      if (var1) {
         var2.append(WY.GRAY).append("[Lvl ").append(this.aQz()).append("] ");
      }

      var2.append(this.aQy().getColorCode()).append(this.getDisplayName());
      if (this.aQF()) {
         var2.append(" ✦");
      }

      return var2.toString();
   }

   public anN aQB() {
      return this.bCo;
   }

   public String aQC() {
      return this.bCr;
   }

   public float aQD() {
      return this.bCs;
   }

   public boolean isActive() {
      return this.bCt;
   }

   public String aQE() {
      return this.uniqueId;
   }

   public boolean aQF() {
      return this.skin != null;
   }

   public void b(anK.b var1, Vg var2) {
      asF var3 = asF.COMMON;

      try {
         var3 = asF.valueOf(var1.tier.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var5) {
      }

      this.bCv = var3;
      anN var4 = anN.ofId(var1.type.toUpperCase(Locale.ROOT)).orElse(null);
      if (var4 != null) {
         this.bCo = var4;
      } else {
         LOGGER.debug("Pet type not found, petType: {}", var1.type);
      }

      this.skin = var1.skin;
      this.stack = var2;
      this.ik(var1.heldItem);
   }

   public Optional<Vg> aQG() {
      Optional var1 = Optional.ofNullable(this.stack);
      if (!var1.isPresent() && this.aQF()) {
         var1 = Optional.ofNullable(ais.bhx.aFK().get("PET_SKIN_" + this.skin)).map(aoH::BB);
      }

      if (!var1.isPresent()) {
         var1 = Optional.ofNullable(ais.bhx.aFK().get(this.aQB().getId() + ";" + this.aQy().ordinal())).map(aoH::BB);
      }

      if (!var1.isPresent()) {
         var1 = Optional.ofNullable(ais.bhx.aFK().get(this.aQB().getId() + ";" + (this.aQy().ordinal() - 1))).map(aoH::BB);
      }

      return var1;
   }

   public asF aQH() {
      return this.aQB().gS("BINGO") ? asF.COMMON : this.bCv;
   }
}
