package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.NotNull;

@aBN
public class aif {
   private final List<aii> playerUpdates = new LinkedList<>();
   private final Map<String, ail> jumpFrames = new HashMap<>();
   private final Map<String, aik> effectFrames = new HashMap<>();
   private final Set<Long> pauses = new HashSet<>();

   public void a(net.badlion.clientcommon.type.cosmetics.response.g var1) {
      this.playerUpdates.add(new aii(System.currentTimeMillis() - db.getInstance().fC().ayz(), var1));
   }

   public void p(Map<String, ahH> var1) {
      for (Entry var3 : var1.entrySet()) {
         ahH var4 = (ahH)var3.getValue();
         String var5 = (String)var3.getKey();

         for (ahC var7 : var4.aBm()) {
            this.jumpFrames.put(var5, new ail(var7.getTime(), var7.getTarget()));
         }

         for (Pair var10 : var4.aBl()) {
            agS var8 = ((agT)var10.getA()).aAB();
            this.effectFrames.put(var5, new aik(var8.getClassName(), var8.start.longValue(), var8.end.longValue(), var8.getEffectSettings()));
         }
      }
   }

   public void d(@NotNull age var1) {
      for (Entry var3 : this.effectFrames.entrySet()) {
         agC var4 = var1.gc((String)var3.getKey());
         if (var4 != null) {
            agS var5 = ((aik)var3.getValue()).aAB();
            if (var5 != null) {
               agV.a(((aik)var3.getValue()).aAB(), var4);
            }
         }
      }

      for (Entry var7 : this.jumpFrames.entrySet()) {
         agC var8 = var1.gc((String)var7.getKey());
         if (var8 != null) {
            var8.a(((ail)var7.getValue()).aCl());
         }
      }
   }

   public List<aii> aCh() {
      return this.playerUpdates;
   }

   public Collection<Long> aCi() {
      return this.pauses;
   }
}
