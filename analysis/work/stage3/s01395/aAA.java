package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class aAA {
   private static final Logger LOGGER = LogManager.getLogger(aAA.class);
   private static final int cqP = 20;
   private final Queue<aAy> cqQ = new ConcurrentLinkedQueue<>();
   private final ExecutorService cjR = aBu.newFixedThreadPool(8, new ThreadFactoryBuilder().setNameFormat("skin-overlay-compile-thread-%d").build());
   private final aAv cqR;

   public aAA(aAv var1) {
      this.cqR = var1;
   }

   public void update() {
      abL var1 = db.getInstance().getWrapper().getActiveModProfile().getSkinsMod();
      aAz var2 = var1.asb();
      int var3 = 0;

      while (var3 < 20 && !this.cqQ.isEmpty()) {
         aAy var4 = this.cqQ.poll();
         var3++;
         this.cjR.execute(() -> {
            try {
               aAu var3x = var4.bpw();
               aBo var4x = var4.bpy();
               boolean var5 = var4.bpx();

               for (Wa.a var9 : Wa.a.BODY_PARTS) {
                  aAw var10 = this.cqR.a(var9, var5);
                  if (var10 != null && var10.a(var4x)) {
                     var10.a(var2, var3x, var4x);
                  }
               }

               var3x.finish();
            } catch (Exception var14) {
               LOGGER.error("Could not compile skin overlay!", var14);
            } finally {
               var4.cleanUp();
            }
         });
      }
   }

   public void a(@NotNull aAy var1) {
      this.cqQ.add(var1);
   }

   public void clear() {
      aAy var1;
      while ((var1 = this.cqQ.poll()) != null) {
         var1.cleanUp();
      }
   }
}
