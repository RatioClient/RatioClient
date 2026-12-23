package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum akI {
   BLOOD_OPEN(LC.cW("Blood Open")),
   BLOOD_CLEAR(LC.cW("Blood Cleared")),
   F1_BONZO_1_KILLED(LC.cW("Bonzo Killed")),
   F1_BONZO_2_KILLED(LC.cW("Bonzo Respawn")),
   F2_SCARF_FREED(LC.cW("Scarf Freed")),
   F2_SCARF_KILLED(LC.cW("Scarf Killed")),
   F3_BOSS_ENTERED(LC.cW("Boss Entered")),
   F3_PROFESSOR_FREED(LC.cW("Professor Freed")),
   F3_PROFESSOR_1_KILLED(LC.cW("Professor 1 Killed")),
   F3_PROFESSOR_2_KILLED(LC.cW("Professor 2 Killed")),
   F4_THORN_ENTERED(LC.cW("Thorn Entered")),
   F4_THORN_KILLED(LC.cW("Thorn Killed")),
   F5_LIVID_ENTERED(LC.cW("Livid Entered")),
   F5_LIVID_KILLED(LC.cW("Livid Killed")),
   F6_ENTRY(LC.cW("Boss Entered")),
   F6_TERRACOTTA(LC.cW("Terracotta Phase")),
   F6_GIANTS(LC.cW("Giants Phase")),
   F6_SADAN(LC.cW("Sadan Phase")),
   F7_ENTRY(LC.cW("Boss Entered")),
   F7_PHASE1(LC.cW("Phase 1")),
   F7_PHASE2(LC.cW("Phase 2")),
   F7_PHASE3(LC.cW("Phase 3")),
   F7_PHASE4(LC.cW("Phase 4")),
   F7_PHASE5(LC.cW("Phase 5"));

   private final String name;
   private static final Map<akB, List<akI>> FLOOR_TIMERS = new HashMap<>();

   private akI(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public static List<akI> getTimers(akB var0) {
      return FLOOR_TIMERS.get(var0);
   }

   static {
      FLOOR_TIMERS.put(akB.FLOOR_0, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR));
      FLOOR_TIMERS.put(akB.FLOOR_I, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F1_BONZO_1_KILLED, F1_BONZO_2_KILLED));
      FLOOR_TIMERS.put(akB.FLOOR_II, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F2_SCARF_FREED, F2_SCARF_KILLED));
      FLOOR_TIMERS.put(akB.FLOOR_III, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F3_BOSS_ENTERED, F3_PROFESSOR_FREED, F3_PROFESSOR_1_KILLED, F3_PROFESSOR_2_KILLED));
      FLOOR_TIMERS.put(akB.FLOOR_IV, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F4_THORN_ENTERED, F4_THORN_KILLED));
      FLOOR_TIMERS.put(akB.FLOOR_V, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F5_LIVID_ENTERED, F5_LIVID_KILLED));
      FLOOR_TIMERS.put(akB.FLOOR_VI, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F6_ENTRY, F6_TERRACOTTA, F6_GIANTS, F6_SADAN));
      FLOOR_TIMERS.put(akB.FLOOR_VII, Arrays.asList(BLOOD_OPEN, BLOOD_CLEAR, F7_ENTRY, F7_PHASE1, F7_PHASE2, F7_PHASE3, F7_PHASE4, F7_PHASE5));
   }
}
