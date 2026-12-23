package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;

public class aoC {
   @aBP
   private Map<String, Map<ajX, ash.a>> skillsExpMap = new HashMap<>();
   @aBP
   private Map<String, Map<asw, List<FairySoulWaypoints.FairySoul>>> fairySouls = new HashMap<>();
   @aBP
   private Map<String, aoE> skyblockStats = new HashMap<>();

   public Map<ajX, ash.a> aRC() {
      return (Map<ajX, ash.a>)(ais.bhA.getProfileName() == null
         ? new HashMap<>()
         : this.skillsExpMap.computeIfAbsent(ais.bhA.getProfileName(), var0 -> new HashMap<>()));
   }

   public Map<String, Map<asw, List<FairySoulWaypoints.FairySoul>>> aRD() {
      return this.fairySouls;
   }

   public Map<asw, List<FairySoulWaypoints.FairySoul>> iq(String var1) {
      return this.fairySouls.get(var1);
   }

   public aoE ir(String var1) {
      if (var1 == null) {
         return new aoE();
      } else {
         aoE var2 = this.skyblockStats.get(var1);
         if (var2 == null) {
            this.skyblockStats.put(var1, var2 = new aoE());
         }

         return var2;
      }
   }
}
