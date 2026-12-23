package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class alz {
   public static final int bvo = 30;
   public static final int bvp = 66;
   public static final int bvq = 82;
   public static final int bvr = 18;
   public static final int bvs = 62;
   public static final int bvt = 74;
   public static final int bvu = 85;
   public static final int bvv = 63;
   public static final int bvw = 119;
   private static final Integer bvx = 34;
   public static final int bvy = 30;
   public static final int bvz = 66;
   public static final int bvA = 82;
   public static final int bvB = 18;
   public static final int bvC = 62;
   public static final int bvD = 74;
   public static final int bvE = 85;
   private static final int bvF = 63;
   private static final int bvG = 119;
   public static final Map<Integer, alL> bvH = new HashMap<>();
   public static final Map<Integer, alE> bvI = new HashMap<>();

   static {
      bvH.put(30, alL.SPAWN);
      bvH.put(66, alL.PUZZLE);
      bvH.put(82, alL.FAIRY);
      bvH.put(18, alL.BLOOD);
      bvH.put(62, alL.TRAP);
      bvH.put(74, alL.MINIBOSS);
      bvH.put(85, alL.UNKNOWN);
      bvH.put(63, alL.NORMAL);
      bvH.put(119, alL.WITHER);
      bvI.put(bvx, alE.CLEARED);
      bvI.put(30, alE.COMPLETED);
      bvI.put(18, alE.FAILED);
      bvI.put(119, alE.ADJACENT);
   }
}
