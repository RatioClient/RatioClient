package net.badlion.a;
import mc.*;

import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.Deflater;

public class ayr {
   private static final String[] cnF = new String[]{
      "Waypoint",
      "Unnamed group",
      "mc.hypixel.net",
      "SKYBLOCK",
      "Singleplayer",
      "Multiplayer",
      "Supplies",
      "Build Ballista",
      "Fuel Ballista",
      "Killed",
      "P5",
      "BLOOD_OPEN",
      "BLOOD_CLEAR",
      "F1_BONZO_1_KILLED",
      "F1_BONZO_2_KILLED",
      "F2_SCARF_FREED",
      "F2_SCARF_KILLED",
      "F3_BOSS_ENTERED",
      "F3_PROFESSOR_FREED",
      "F3_PROFESSOR_1_KILLED",
      "F3_PROFESSOR_2_KILLED",
      "F4_THORN_ENTERED",
      "F4_THORN_KILLED",
      "F5_LIVID_ENTERED",
      "F5_LIVID_KILLED",
      "F6_ENTRY",
      "F6_TERRACOTTA",
      "F6_GIANTS",
      "F6_SADAN",
      "F7_ENTRY",
      "F7_PHASE1",
      "F7_PHASE2",
      "F7_PHASE3",
      "F7_PHASE4",
      "F7_PHASE5"
   };
   public static String cnG = String.join("", cnF);
   private String string = "";

   public void a(DataOutputStream var1, ayq var2) {
      net.badlion.a.ays.push("RawStringData");
      net.badlion.a.ays.log("//Writing strings rawlen: " + this.string.length());
      net.badlion.a.ays.log("//Raw: " + this.string);
      Deflater var3 = new Deflater(8);
      var3.setInput(this.string.getBytes(StandardCharsets.UTF_8));
      var3.finish();
      byte[] var4 = new byte[1024];
      byte[] var5 = new byte[0];

      int var6;
      do {
         var6 = var3.deflate(var4, 0, var4.length, 0);
         var5 = Arrays.copyOf(var5, var5.length + var6);
         System.arraycopy(var4, 0, var5, var5.length - var6, var6);
      } while (var6 >= var4.length);

      var3.end();
      net.badlion.a.ays.log("//Strings compressed length: " + var5.length);
      boolean var7 = var5.length < this.string.length();
      net.badlion.a.ays.comment("whether strings stored are compressed");
      var2.gN(var7);
      if (var7) {
         net.badlion.a.ays.comment("data length");
         net.badlion.a.ays.hx(32);
         net.badlion.a.ays.log("Int(" + var5.length + ")");
         var1.writeInt(var5.length);
         net.badlion.a.ays.comment("raw data");
         net.badlion.a.ays.hx(var5.length * 8);
         net.badlion.a.ays.log("Bytes");
         var1.write(var5);
      } else {
         net.badlion.a.ays.comment("data length");
         net.badlion.a.ays.hx(32);
         net.badlion.a.ays.log("Int(" + this.string.length() + ")");
         var1.writeInt(this.string.length());
         net.badlion.a.ays.comment("raw data");
         net.badlion.a.ays.hx(this.string.length() * 8);
         net.badlion.a.ays.log("Bytes");
         var1.write(this.string.getBytes(StandardCharsets.UTF_8));
      }

      net.badlion.a.ays.pop();
   }

   public void a(String var1, net.badlion.a.ayo var2) {
      int var3 = cnG.indexOf(var1);
      net.badlion.a.ays.comment("whether string is in specialStrings");
      var2.gL(var3 != -1);
      if (var3 == -1) {
         var3 = this.string.indexOf(var1);
         if (var3 == -1) {
            var3 = this.string.length();
            String var4 = var1;

            for (int var5 = 1; var5 < var1.length(); var5++) {
               String var6 = var1.substring(0, var1.length() - var5);
               if (this.string.endsWith(var6)) {
                  var4 = var1.substring(var1.length() - var5);
                  var3 = this.string.length() - var6.length();
                  System.out.println(this.string);
                  System.out.println(var6 + " | " + var5 + " | " + var1 + " " + var4);
                  break;
               }
            }

            this.string = this.string + var4;
         }
      }

      int var7 = var1.length();
      net.badlion.a.ays.comment("String start index");
      var2.ar(var3);
      net.badlion.a.ays.comment("String length");
      var2.ar(var7);
   }
}
