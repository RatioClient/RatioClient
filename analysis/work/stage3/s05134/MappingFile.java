package net.badlion.clientcommon.mods.importer;
import mc.*;

import java.util.List;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.l;

@aBP
@aBN
public class MappingFile {
   private final String supportedVersion;
   private final List<MappingFile.ModMapping> modMappings;
   private final Map<String, l> quadrantMap;
   private final MappingFile.BoxMapping boxMapping;
   private final String modEnabled;

   public MappingFile(String var1, List<MappingFile.ModMapping> var2, Map<String, l> var3, MappingFile.BoxMapping var4, String var5) {
      this.supportedVersion = var1;
      this.modMappings = var2;
      this.quadrantMap = var3;
      this.boxMapping = var4;
      this.modEnabled = var5;
   }

   public String supportedVersion() {
      return this.supportedVersion;
   }

   public List<MappingFile.ModMapping> modMappings() {
      return this.modMappings;
   }

   public Map<String, l> quadrantMap() {
      return this.quadrantMap;
   }

   public MappingFile.BoxMapping boxMapping() {
      return this.boxMapping;
   }

   public String modEnabled() {
      return this.modEnabled;
   }

   @aBP
   @aBN
   public static class BoxMapping {
      private final String x;
      private final String y;
      private final String quadrant;

      public BoxMapping(String var1, String var2, String var3) {
         this.x = var1;
         this.y = var2;
         this.quadrant = var3;
      }

      public String x() {
         return this.x;
      }

      public String y() {
         return this.y;
      }

      public String quadrant() {
         return this.quadrant;
      }
   }

   @aBP
   @aBN
   public static class ModMapping {
      private final MappingFile.ModName modName;

      public ModMapping(MappingFile.ModName var1) {
         this.modName = var1;
      }

      public MappingFile.ModName modName() {
         return this.modName;
      }
   }

   @aBP
   @aBN
   public static class ModName {
      public final String theirs;
      public final String ours;
      public final String actualName;

      public ModName(String var1, String var2, String var3) {
         this.theirs = var1;
         this.ours = var2;
         this.actualName = var3;
      }
   }
}
