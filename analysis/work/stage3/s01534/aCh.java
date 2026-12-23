package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.util.Pair;

public class aCh extends aCd {
   private Boolean csh;
   private static final List<Pair<String, String>> csi = new ArrayList<>();
   private static final List<Pattern> csj = new ArrayList<>();

   public aCh(aBZ var1, String var2, Boolean var3) {
      super(var1, var2, var2);
      this.csh = var3;
   }

   public static Boolean lv(String var0) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iH().booleanValue()) {
         return false;
      } else {
         for (Pair var2 : csi) {
            Pattern var3 = Pattern.compile(String.format(Locale.ROOT, "(?:%s|%s)", var2.getA(), var2.getB()));
            Matcher var4 = var3.matcher(WP.ey(var0));
            if (var4.find()) {
               boolean var5 = true;
               String var6 = var4.group(1);
               if (var6 == null) {
                  var6 = var4.group(2);
                  var5 = false;
               }

               for (Pattern var8 : csj) {
                  Matcher var9 = var8.matcher(var6);
                  if (var9.find()) {
                     var6 = var9.replaceAll("");
                  }
               }

               var6 = var6.replace(" ", "");
               String var11 = var4.replaceAll("");
               aCh var12 = (aCh)db.jF.a(aBZ.IN_GAME, var6);
               if (var12 == null) {
                  var12 = new aCh(aBZ.IN_GAME, var6, var5);
                  db.jF.a(aBZ.IN_GAME, var12);
               }

               return true;
            }
         }

         return false;
      }
   }

   static {
      csi.add(
         Pair.of(String.format(Locale.ROOT, "^\\[%s[ ]?-\\>[ ]?me\\]\\s", "(.{3,30})"), String.format(Locale.ROOT, "^\\[me[ ]?-\\>[ ]?%s\\]\\s", "(.{3,30})"))
      );
      csi.add(Pair.of(String.format(Locale.ROOT, "^From %s ?:\\s", "(.{3,30})"), String.format(Locale.ROOT, "^To %s ?:\\s", "(.{3,30})")));
      csi.add(Pair.of(String.format(Locale.ROOT, "^%s whispers to you:\\s", "(.{3,30})"), String.format(Locale.ROOT, "^You whisper to %s\\s", "(.{3,30})")));
      csj.add(Pattern.compile("\\[[\\S]*\\]"));
      csj.add(Pattern.compile("\\<[\\S]*\\>"));
      csj.add(Pattern.compile("\\([\\S]*\\)"));
   }
}
