package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;

public class akK extends Ys {
   private static final akK.b[] btn = new akK.b[]{
      new akK.b(2, 122, 55, akK.b.a.DEVICE, 1),
      new akK.b(111, 113, 73, akK.b.a.TERMINAL, 1),
      new akK.b(111, 119, 79, akK.b.a.TERMINAL, 1),
      new akK.b(89, 112, 92, akK.b.a.TERMINAL, 1),
      new akK.b(89, 122, 101, akK.b.a.TERMINAL, 1),
      new akK.b(106, 124, 113, akK.b.a.LEVER, 1),
      new akK.b(94, 124, 113, akK.b.a.LEVER, 1),
      new akK.b(68, 109, 121, akK.b.a.TERMINAL, 2),
      new akK.b(59, 120, 122, akK.b.a.TERMINAL, 2),
      new akK.b(60, 131, 142, akK.b.a.DEVICE, 2),
      new akK.b(47, 109, 121, akK.b.a.TERMINAL, 2),
      new akK.b(27, 124, 127, akK.b.a.LEVER, 2),
      new akK.b(40, 124, 122, akK.b.a.TERMINAL, 2),
      new akK.b(39, 108, 143, akK.b.a.TERMINAL, 2),
      new akK.b(23, 132, 138, akK.b.a.LEVER, 2),
      new akK.b(-3, 109, 112, akK.b.a.TERMINAL, 3),
      new akK.b(19, 123, 93, akK.b.a.TERMINAL, 3),
      new akK.b(-3, 119, 93, akK.b.a.TERMINAL, 3),
      new akK.b(-3, 109, 77, akK.b.a.TERMINAL, 3),
      new akK.b(-1, 119, 74, akK.b.a.DEVICE, 3),
      new akK.b(14, 122, 55, akK.b.a.LEVER, 3),
      new akK.b(110, 121, 91, akK.b.a.LEVER, 3),
      new akK.b(44, 121, 29, akK.b.a.TERMINAL, 4),
      new akK.b(63, 126, 35, akK.b.a.DEVICE, 4),
      new akK.b(72, 115, 48, akK.b.a.TERMINAL, 4),
      new akK.b(86, 128, 46, akK.b.a.LEVER, 4),
      new akK.b(84, 121, 34, akK.b.a.LEVER, 4),
      new akK.b(41, 109, 29, akK.b.a.TERMINAL, 4),
      new akK.b(67, 109, 29, akK.b.a.TERMINAL, 4)
   };
   private static final Pattern bto = Pattern.compile(
      "^(?<name>\\w+) (?:activated|completed) a (?<type>terminal|lever|device)! \\((?<completed>\\d+)/(?<total>\\d+)\\)$"
   );
   private transient int btp = 0;
   private final transient HashMap<String, akK.a> btq = new HashMap<>();

   public akK() {
      super("Terminal Waypoints", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         float var2 = db.minecraft.UR().ake();
         this.cZ(var2);
      }

      if (var1 instanceof eO) {
         eO var4 = (eO)var1;
         String var3 = WY.getTextWithoutFormattingCodes(var4.kE().ajo());
         this.hB(var3);
      }

      if (var1 instanceof fo) {
         fo var5 = (fo)var1;
         if (var5.kw().lb()) {
            this.aJX();
         }
      }
   }

   public void cZ(float var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var2.showTerminalWaypoints.isFalse() && asw.isInDungeon()) {
         for (akK.b var6 : btn) {
            if (var6.aKc() == this.btp) {
               var6.a(var2.terminalWaypointsColor, var1);
            }
         }
      }
   }

   private void hB(String var1) {
      if (var1.equals("[BOSS] Goldor: Who dares trespass into my domain?")) {
         this.btp = 1;
      } else if (var1.startsWith("[BOSS] Goldor: You have done it, you destroyed the factory")) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var2.showTerminalCompletionCounts.isTrue()) {
            for (akK.a var4 : this.btq.values()) {
               Xl var5 = net.badlion.clientcommon.util.ab.a(var4.aKb(), WY.GRAY);
               db.minecraft.UP().f(var5);
            }
         }

         this.aJX();
      } else {
         Matcher var9 = bto.matcher(var1);
         if (var9.matches()) {
            String var10 = var9.group("name");
            akK.b.a var11 = akK.b.a.valueOf(var9.group("type").toUpperCase());
            int var12 = Integer.parseInt(var9.group("completed"));
            int var6 = Integer.parseInt(var9.group("total"));
            akK.a var7 = this.btq.get(var10);
            if (var7 == null) {
               var7 = new akK.a(var10);
               this.btq.put(var10, var7);
            }

            switch (var11) {
               case TERMINAL:
                  var7.aJY();
                  break;
               case DEVICE:
                  var7.aKa();
                  break;
               case LEVER:
                  var7.aJZ();
            }

            UP var8 = db.minecraft.kA().eU(var10);
            if (var8 != null) {
               this.a(var11, var8);
            }

            if (var12 == 0 || var12 == var6) {
               this.btp++;
            }
         }
      }
   }

   private void a(akK.b.a var1, UP var2) {
      akK.b var3 = null;
      double var4 = Double.POSITIVE_INFINITY;

      for (akK.b var9 : btn) {
         if (var9.aKc() == this.btp && !var9.isCompleted() && var9.aKd() == var1) {
            double var10 = var9.A(var2);
            if (var10 < var4) {
               var3 = var9;
               var4 = var10;
            }
         }
      }

      if (var3 != null) {
         var3.fq(true);
      }
   }

   private void aJX() {
      this.btp = 0;

      for (akK.b var4 : btn) {
         var4.fq(false);
      }

      this.btq.clear();
   }

   private static class a {
      private int bts = 0;
      private int btt = 0;
      private int btu = 0;
      private String name;

      public a(String var1) {
         this.name = var1;
      }

      public void aJY() {
         this.bts++;
      }

      public void aJZ() {
         this.btt++;
      }

      public void aKa() {
         this.btu++;
      }

      public String aKb() {
         StringBuilder var1 = new StringBuilder();
         var1.append(WY.AQUA + "[BLC] ");
         var1.append(WY.WHITE + this.name);
         var1.append(WY.GRAY);
         var1.append(" completed ");
         var1.append(WY.WHITE);
         var1.append(this.bts);
         var1.append(WY.GRAY);
         if (this.bts == 1) {
            var1.append(" term, ");
         } else {
            var1.append(" terms, ");
         }

         var1.append(WY.WHITE);
         var1.append(this.btu);
         var1.append(WY.GRAY);
         if (this.btu == 1) {
            var1.append(" device, and ");
         } else {
            var1.append(" devices, and ");
         }

         var1.append(WY.WHITE);
         var1.append(this.btt);
         var1.append(WY.GRAY);
         if (this.btt == 1) {
            var1.append(" lever!");
         } else {
            var1.append(" levers!");
         }

         return var1.toString();
      }
   }

   private static class b {
      private final transient int x;
      private final transient int y;
      private final transient int z;
      private final transient akK.b.a btv;
      private final transient int btw;
      private boolean btx = false;

      public b(int var1, int var2, int var3, akK.b.a var4, int var5) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.btv = var4;
         this.btw = var5;
      }

      public double A(UI var1) {
         return XG.lengthSquared(var1.lO() - this.x, var1.lP() - this.y, var1.lQ() - this.z);
      }

      public void a(aCN var1, float var2) {
         if (!this.isCompleted()) {
            net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 1.0, 1.0, 1.0, var1, false, false, var2);
         }
      }

      public void fq(boolean var1) {
         this.btx = var1;
      }

      public int aKc() {
         return this.btw;
      }

      public akK.b.a aKd() {
         return this.btv;
      }

      public boolean isCompleted() {
         return this.btx;
      }

      public static enum a {
         TERMINAL,
         LEVER,
         DEVICE;
      }
   }
}
