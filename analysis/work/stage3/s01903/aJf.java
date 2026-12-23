package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aJf {
   private static final Logger LOGGER = LogManager.getLogger(aJf.class);
   private final Map<String, aJf.a> cBH = new ConcurrentHashMap<>();

   public boolean e(aJa var1) {
      aJf.a var2 = this.cBH.get(var1.bzD());
      if (var2 == null) {
         return false;
      } else {
         aJd var3 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
         var2.a(var1.bzE(), var3);
         var2.b(var3);
         return true;
      }
   }

   public <O, I> String a(aJh var1, String var2, O var3, Class<I> var4, net.badlion.clientcommon.util.ac<I> var5) {
      aJb var6 = new aJb(
         db.minecraft.lT().getPlayerUUID(), var1.bzG(), db.iR.toJsonTree(new aJd(var2, db.iR.toJsonTree(var3).getAsJsonObject())).getAsJsonObject()
      );
      if (var5 != null) {
         aJf.a var7 = this.cBH.computeIfAbsent(var1.bzF(), var0 -> new aJf.a(null));
         var7.a(var6.bzE(), var4, var5);
      }

      return this.a(var6);
   }

   public <O> String a(aJh var1, String var2, O var3, Runnable var4) {
      return this.a(var1, var2, var3, null, var4 == null ? null : var1x -> var4.run());
   }

   public <O> String a(aJh var1, String var2, O var3) {
      return this.a(var1, var2, var3, null, null);
   }

   public <I> void a(aJh var1, String var2, Class<I> var3, net.badlion.clientcommon.util.ac<I> var4) {
      aJf.a var5 = this.cBH.computeIfAbsent(var1.bzF(), var0 -> new aJf.a(null));
      var5.a(var2, var3, var4);
   }

   public String a(aJb var1) {
      return db.getInstance().getWrapper().sendStreamsMessage(db.iR.toJson(var1));
   }

   private static class a {
      private final Map<UUID, aJf.a.aR<?>> mS = new ConcurrentHashMap<>();
      private final Map<String, List<aJf.a.aR<?>>> handlers = new ConcurrentHashMap<>();

      private a() {
      }

      public void a(UUID var1, aJd var2) {
         if (var1 != null) {
            aJf.a.aR var3 = this.mS.remove(var1);
            if (var3 != null) {
               try {
                  var3.c(var2);
               } catch (Exception var5) {
                  aJf.LOGGER.error("Error while processing streams response callback for {}", db.iR.toJson(var2), var5);
               }
            }
         }
      }

      public void b(aJd var1) {
         List var2 = this.handlers.get(var1.getType());
         if (var2 != null) {
            var2.forEach(var1x -> {
               try {
                  var1x.c(var1);
               } catch (Exception var3) {
                  aJf.LOGGER.error("Error while processing streams response handler for {}", db.iR.toJson(var1), var3);
               }
            });
         }
      }

      public <I> void a(UUID var1, Class<I> var2, net.badlion.clientcommon.util.ac<I> var3) {
         this.mS.put(var1, new aJf.a.aR(var3, var2, null));
      }

      public <I> void a(String var1, Class<I> var2, net.badlion.clientcommon.util.ac<I> var3) {
         this.handlers.computeIfAbsent(var1, var0 -> new CopyOnWriteArrayList<>()).add(new aJf.a.aR(var3, var2, null));
      }

      private static class aR<I> {
         private final net.badlion.clientcommon.util.ac<I> cBI;
         private final Class<I> cBJ;

         private aR(net.badlion.clientcommon.util.ac<I> var1, Class<I> var2) {
            this.cBI = var1;
            this.cBJ = var2;
         }

         private void c(aJd var1) {
            if (this.cBI != null) {
               if (this.cBJ == null) {
                  this.cBI.accept(null);
               } else {
                  Object var2 = db.iR.fromJson(var1.bqI(), this.cBJ);
                  this.cBI.accept((I)var2);
               }
            }
         }
      }
   }
}
