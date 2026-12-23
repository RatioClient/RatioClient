package net.badlion.a;
import mc.*;


import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class akx {
   private static final List<aky> brL = Lists.newArrayList(new aky[]{aky.PROTECTOR, aky.SUPERIOR, aky.WISE});
   private transient boolean brM = false;
   private transient long brN = -1L;
   private transient int brO = 0;
   private transient Map<Long, List<amR>> brP = new HashMap<>();
   @aiG
   private final ajZ.a brQ = new ajZ.a().aHW().b(Pattern.compile(". You placed a Summoning Eye! \\(\\d/8\\)")).a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1, var2) -> this.brO++);
   @aiG
   private final ajZ.a brR = new ajZ.a().aHW().b(Pattern.compile("You recovered a Summoning Eye!")).a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1, var2) -> this.brO--);
   @aiG
   private final ajZ.a brS = new ajZ.a().aHW().b(Pattern.compile("☬ The (?<dragonType>[A-Za-z ]+) Dragon has spawned!")).a((var1, var2) -> {
      if (this.brO > 0) {
         String var3 = var2.group("dragonType");
         this.brM = true;
         net.badlion.a.akw var4 = ais.bhq.aFe().dragonTracker;
         aky var5 = aky.fromName(var3);
         if (var5 != null) {
            if (var4.aIA().size() == 3) {
               var4.aIA().remove(0);
            }

            var4.aIA().add(var5);
         }

         for (akz var9 : akz.values()) {
            int var10 = 0;
            Map var11 = ais.bhq.aFe().dragonTracker.aIB();
            if (var11.containsKey(var9)) {
               var10 = (Integer)var11.get(var9);
            }

            var4.aIB().put(var9, var10 + 1);
         }

         if (var5 == aky.SUPERIOR) {
            var4.aIB().put(akz.SUPERIOR, 0);
         }

         var4.fu(var4.aIC() + this.brO);
         this.brO = 0;
         ais.bhq.save();
      }
   });
   @aiG
   private final ajZ.a brT = new ajZ.a().aHW().b(Pattern.compile(" *[A-Z]* DRAGON DOWN!")).a((var1, var2) -> {
      if (this.brM) {
         this.brN = System.currentTimeMillis();
         this.brM = false;
      }
   });

   public int a(akz var1) {
      Map var2 = ais.bhq.aFe().dragonTracker.aIB();
      return var2.containsKey(var1) ? (Integer)var2.get(var1) : 0;
   }

   public List<aky> aIA() {
      return ais.bhq.aFe().dragonTracker.aIA();
   }

   public void ac(List<amR> var1) {
      this.brP.entrySet().removeIf(var0 -> System.currentTimeMillis() - var0.getKey() > 1000L);
      this.brP.put(System.currentTimeMillis(), var1);
      if (this.brN != -1L && System.currentTimeMillis() - this.brN <= 60000L) {
         for (List<amR> var3 : this.brP.values()) {
            for (amR var5 : var3) {
               if (var5.aOy() >= 1) {
                  net.badlion.a.akw var6 = ais.bhq.aFe().dragonTracker;
                  String var7 = var5.aOx() == null ? "" : asA.s(var5.aOx());
                  switch (var7) {
                     case "ASPECT_OF_THE_DRAGON":
                        var6.aIB().put(akz.ASPECT_OF_THE_DRAGONS, 0);
                        ais.bhq.save();
                        break;
                     case "PET":
                        anJ var10 = asA.t(var5.aOx());
                        if (var10 != null && "ENDER_DRAGON".equals(var10.getType())) {
                           var6.aIB().put(akz.ENDER_DRAGON_PET, 0);
                           ais.bhq.save();
                        }
                  }
               }
            }
         }

         this.brP.clear();
      }
   }

   public void reset() {
      this.brO = 0;
      this.brM = false;
      this.brN = -1L;
   }

   public static List<aky> aID() {
      return brL;
   }
}
