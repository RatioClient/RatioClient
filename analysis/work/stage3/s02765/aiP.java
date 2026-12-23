package net.badlion.a;
import mc.*;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.Nullable;

public abstract class aiP implements aiN {
   private final transient String biN = UUID.randomUUID().toString();
   private final transient aiH biO = new aiH(this::w);
   private final transient aiH biP = new aiH(this::w);
   private final transient Set<Class<? extends Event>> registeredEvents = new HashSet<>();
   private final transient List<Field> biQ = new ArrayList<>();
   private final transient List<aiN> biR = new ArrayList<>();
   private final transient List<aiP> biA = new ArrayList<>();
   private transient aiP biS = null;
   private transient aiO biT = null;

   public aiP() {
   }

   public aiP(aiO var1) {
      this.biT = var1;
   }

   private void e(aiP var1) {
      this.biS = var1;
      if (this.biT != null) {
         throw new IllegalStateException("Sub features cant have a category!");
      }
   }

   @Nullable
   public aiO aDU() {
      return this.biT;
   }

   public List<YN<?, ?>> D(Runnable var1) {
      ArrayList var2 = new ArrayList<>(this.E(var1));
      this.biA.forEach(var2x -> var2.addAll(var2x.D(var1)));
      return var2;
   }

   public List<YN<?, ?>> E(Runnable var1) {
      YN var2 = this.B(var1);
      return var2 != null ? Collections.singletonList(var2) : Collections.emptyList();
   }

   public YN<?, ?> B(Runnable var1) {
      return null;
   }

   protected String aDV() {
      return "sbf-" + this.biN;
   }

   protected String gv(String var1) {
      return "sbf-" + this.biN + "-" + var1;
   }

   public void init() {
      this.biO.clear();
      this.biP.clear();
      this.biQ.clear();
      this.biR.clear();
      this.biA.clear();
      aiF.b(this.getClass(), aiG.class);
      aiF.b(this.getClass(), aiK.class);
      aiF.b(this.getClass(), aiM.class);
      aiF.c(this.getClass(), aiM.class);
      aiF.d(this.getClass(), aiG.class);
      aiF.d(this.getClass(), aiK.class);
      aiF.d(this.getClass(), aiR.class);
      aiF.d(this.getClass(), aiM.class);
      aiF.e(this.getClass(), aiG.class).forEach(this::a);
      aiF.e(this.getClass(), aiK.class).forEach(this::b);
      aiF.e(this.getClass(), aiM.class).forEach(this::c);
      aiF.f(this.getClass(), aiG.class).forEach(var1 -> {
         try {
            var1.setAccessible(true);
            ajZ.a var2 = (ajZ.a)var1.get(this);
            aiG var3 = var1.getAnnotation(aiG.class);
            aiH var4 = this.biO;
            if (var3.aDR()) {
               var4 = this.biP;
            }

            var4.a(var3.aDQ(), var2.aIa());
         } catch (IllegalAccessException var5) {
            throw new RuntimeException(var5);
         }
      });
      aiF.f(this.getClass(), aiM.class).forEach(this.biQ::add);
      aiF.f(this.getClass(), aiR.class).forEach(var1 -> {
         try {
            var1.setAccessible(true);
            aiP var2 = (aiP)var1.get(this);
            var2.e(this);
            this.biR.add(var2);
            this.biA.add(var2);
         } catch (IllegalAccessException var3) {
            throw new RuntimeException(var3);
         }
      });
      this.biA.forEach(aiP::init);
   }

   public boolean isEnabled() {
      return this.biS != null ? this.biS.isEnabled() : db.getInstance().getActiveModProfile().getSkyblockAddons().isEnabled() && asw.isOnSkyblock();
   }

   @Override
   public void reset() {
      try {
         Object var1 = this.getClass().newInstance();

         for (Field var3 : this.biQ) {
            var3.setAccessible(true);
            var3.set(this, var3.get(var1));
         }
      } catch (IllegalAccessException | InstantiationException var4) {
         throw new RuntimeException(var4);
      }

      this.biR.forEach(aiN::reset);
   }

   public void registerKeybinds(Yr var1) {
      for (aiP var3 : this.biA) {
         var3.registerKeybinds(var1);
      }
   }

   public Stream<aiP> aDW() {
      return this.biA.stream().flatMap(var0 -> Stream.concat(Stream.of((aiP)var0), var0.aDW()));
   }

   public <T extends Event> void b(aiG.a var1, T var2, Class<T> var3) {
      if (this.registeredEvents.contains(var3)) {
         this.biP.a(var1, var2, var3);
         if (this.isEnabled()) {
            this.biO.a(var1, var2, var3);
         }

         this.biA.forEach(var3x -> var3x.b(var1, var2, var3));
      }
   }

   private void w(Class<? extends Event> var1) {
      this.registeredEvents.add(var1);
      if (this.biS != null) {
         this.biS.w(var1);
      } else {
         db.getInstance().getActiveModProfile().getSkyblockAddons().w(var1);
      }
   }

   private void a(Method var1) {
      try {
         Consumer var2 = aiL.a(var1, this);
         aiG var3 = var1.getAnnotation(aiG.class);
         aiH var4 = this.biO;
         if (var3.aDR()) {
            var4 = this.biP;
         }

         Class var5 = aiF.a(var1, this.getClass());
         var4.a(var3.aDQ(), var5, var2);
      } catch (Throwable var6) {
         throw new RuntimeException(var6);
      }
   }

   private void b(Method var1) {
      try {
         Runnable var2 = aiL.b(var1, this);
         aiK var3 = var1.getAnnotation(aiK.class);
         aiH var4 = this.biO;
         if (var3.aDR()) {
            var4 = this.biP;
         }

         int var5 = var3.aDT();
         int[] var6 = new int[]{(int)(Math.random() * var5)};
         var4.a(aiG.a.MEDIUM, fT.class, var3x -> {
            var6[0]++;
            if (var6[0] >= var5) {
               var6[0] = 0;
               var2.run();
            }
         });
      } catch (Throwable var7) {
         throw new RuntimeException(var7);
      }
   }

   private void c(Method var1) {
      Runnable var2 = aiL.b(var1, this);
      this.biR.add(var2::run);
   }

   public static ais getSkyblockAddons() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }
}
