package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.util.Map.Entry;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum ayv {
   TYPE(
      LC.cW("Type"),
      new net.badlion.a.ayv.f(true, LC.cW("Singleplayer"), LC.cW("Multiplayer")),
      var0 -> db.minecraft.Vt() ? "Singleplayer" : "Multiplayer",
      null,
      null,
      (var0, var1) -> var0.writeString((String)var1),
      (var0, var1) -> var0.readString()
   ),
   WORLD(
      LC.cW("World"),
      new net.badlion.a.ayv.g(null),
      var0 -> db.minecraft.VK(),
      "",
      TYPE,
      var0 -> var0.equals("Singleplayer"),
      (var0, var1) -> var0.writeString((String)var1),
      (var0, var1) -> var0.readString()
   ),
   SERVER(
      LC.cW("Server"),
      new net.badlion.a.ayv.g(null),
      var0 -> db.minecraft.Vy(),
      "",
      TYPE,
      var0 -> var0.equals("Multiplayer"),
      var0 -> var0.equals(db.minecraft.Vy()) || db.iS.bEi().matcher((String)var0).matches() && db.iS.atA(),
      (var0, var1) -> var0.writeString((String)var1),
      (var0, var1) -> var0.readString()
   ),
   WORLD_DIMENSION(
      LC.cW("Dimension"),
      new net.badlion.a.ayv.d<>(XT.class, XT::getDisplay),
      var0 -> db.minecraft.kA().ani(),
      WORLD,
      var0 -> true,
      (var0, var1) -> var0.writeByte(((XT)var1).getId()),
      (var0, var1) -> XT.fromMinecraftId(var0.readByte())
   ),
   SERVER_DIMENSION(
      LC.cW("Dimension"),
      new net.badlion.a.ayv.d<>(XT.class, XT::getDisplay),
      var0 -> db.minecraft.kA().ani(),
      SERVER,
      var0 -> !db.iS.bEi().matcher((String)var0).matches(),
      (var0, var1) -> var0.writeByte(((XT)var1).getId()),
      (var0, var1) -> XT.fromMinecraftId(var0.readByte())
   ),
   HYPIXEL_MINIGAME(LC.cW("Hypixel Minigame"), new net.badlion.a.ayv.g(null), var0 -> {
      aKv.b var1 = db.iS.bEb();
      return var1 == null ? null : var1.bEk();
   }, "", SERVER, var0 -> db.iS.bEi().matcher((String)var0).matches(), (var0, var1) -> var0.writeString((String)var1), (var0, var1) -> var0.readString()),
   SKYBLOCK_ISLAND(
      LC.cW("Skyblock Island"),
      new net.badlion.a.ayv.d<>(asw.b.class, asw.b::getTablistName),
      var0 -> asw.getCurrentIsland(),
      asw.b.HUB,
      HYPIXEL_MINIGAME,
      var0 -> var0.equals("SKYBLOCK"),
      (var0, var1) -> var0.ar(((asw.b)var1).ordinal()),
      (var0, var1) -> asw.b.values()[(int)var0.bmE()]
   ),
   DUNGEON_FLOOR(
      LC.cW("Dungeon Floor"),
      new net.badlion.a.ayv.d<>(akB.class, akB::getNameTranslated),
      var0 -> ais.bhD.aJe(),
      akB.FLOOR_VII,
      SKYBLOCK_ISLAND,
      var0 -> var0 == asw.b.DUNGEON,
      (var0, var1) -> var0.ar(((akB)var1).ordinal()),
      (var0, var1) -> akB.values()[(int)var0.bmE()]
   ),
   KUUDRA_PHASE(
      LC.cW("Kuudra Phase"),
      new net.badlion.a.ayv.f(true, LC.cW("Supplies"), LC.cW("Build Ballista"), LC.cW("Fuel Ballista"), LC.cW("Killed"), LC.cW("P5")),
      var0 -> db.getInstance().getActiveModProfile().getSkyblockAddons().aCS().aVH(),
      "Supplies",
      SKYBLOCK_ISLAND,
      var0 -> var0 == asw.b.KUUDRA,
      (var0, var1) -> var0.writeString((String)var1),
      (var0, var1) -> var0.readString()
   ),
   FLOOR_TIMER(
      LC.cW("Floor Running Timer"),
      new net.badlion.a.ayv.d<>(akI.class, var0 -> akI.getTimers((akB)var0.a(DUNGEON_FLOOR)).toArray(new akI[0]), akI::getName),
      var0 -> {
         if (ais.bhD.aJe() != var0.a(DUNGEON_FLOOR)) {
            return null;
         } else {
            for (Entry var2 : aqL.bQm.entrySet()) {
               if (((akH)var2.getValue()).isActive()) {
                  return var2.getKey();
               }
            }

            return null;
         }
      },
      akI.BLOOD_OPEN,
      DUNGEON_FLOOR,
      var0 -> true,
      var0 -> {
         akH var1 = aqL.bQm.get(var0);
         return var1 != null && var1.isActive();
      },
      (var0, var1) -> var0.writeString(((akI)var1).name()),
      (var0, var1) -> akI.valueOf(var0.readString())
   );

   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.ayv.class);
   private final String optionName;
   private final net.badlion.a.ayv.e conditionType;
   private final Function<axP, Object> defaul;
   private final Object forcedDefault;
   private final net.badlion.a.ayv dependancy;
   private final Function<Object, Boolean> shouldShowSetting;
   private final Function<Object, Boolean> shouldShowWaypoint;
   private final net.badlion.a.ayv.c encoder;
   private final net.badlion.a.ayv.a decoder;

   private ayv(
      String var3,
      net.badlion.a.ayv.e var4,
      Function<axP, Object> var5,
      net.badlion.a.ayv var6,
      Function<Object, Boolean> var7,
      net.badlion.a.ayv.c var8,
      net.badlion.a.ayv.a var9
   ) {
      this(var3, var4, var5, null, var6, var7, var1x -> var1x.equals(var5.apply(null)), var8, var9);
   }

   private ayv(
      String var3,
      net.badlion.a.ayv.e var4,
      Function<axP, Object> var5,
      net.badlion.a.ayv var6,
      Function<Object, Boolean> var7,
      Function<Object, Boolean> var8,
      net.badlion.a.ayv.c var9,
      net.badlion.a.ayv.a var10
   ) {
      this(var3, var4, var5, null, var6, var7, var8, var9, var10);
   }

   private ayv(
      String var3,
      net.badlion.a.ayv.e var4,
      Function<axP, Object> var5,
      Object var6,
      net.badlion.a.ayv var7,
      Function<Object, Boolean> var8,
      net.badlion.a.ayv.c var9,
      net.badlion.a.ayv.a var10
   ) {
      this(var3, var4, var5, var6, var7, var8, var1x -> var1x.equals(var5.apply(null)), var9, var10);
   }

   private ayv(
      String var3,
      net.badlion.a.ayv.e var4,
      Function<axP, Object> var5,
      Object var6,
      net.badlion.a.ayv var7,
      Function<Object, Boolean> var8,
      Function<Object, Boolean> var9,
      net.badlion.a.ayv.c var10,
      net.badlion.a.ayv.a var11
   ) {
      this.optionName = var3;
      this.conditionType = var4;
      this.defaul = var5;
      this.forcedDefault = var6;
      this.dependancy = var7;
      this.shouldShowSetting = var8;
      this.shouldShowWaypoint = var9;
      this.encoder = var10;
      this.decoder = var11;
   }

   public Object getDefault(axP var1) {
      try {
         return this.defaul.apply(var1);
      } catch (Throwable var3) {
         return null;
      }
   }

   public boolean shouldShowSetting(axP var1) {
      return this.dependancy == null
         ? true
         : this.dependancy.shouldShowSetting(var1) && var1.b(this.dependancy).isTrue() && this.shouldShowSetting.apply(var1.a(this.dependancy));
   }

   public boolean shouldShowWaypoint(axP var1) {
      Boolean var2 = var1.d(this);
      return var2 != null ? var2 : this.shouldShowWaypoint.apply(var1.a(this));
   }

   public Object ensureCorrectType(Object var1) {
      return this.conditionType.ensureCorrectType(var1);
   }

   public void writeVal(net.badlion.a.ayo var1, Object var2) throws IOException {
      this.encoder.encode(var1, var2);
   }

   public Object readVal(axU var1, int var2) throws IOException {
      return this.decoder.decode(var1, var2);
   }

   public YN<?, ?> buildOption(axP var1, Runnable var2) {
      return new ayH(LC.translate(this.optionName), var1.b(this), var1.b(this).isFalse() ? null : this.conditionType.a(var1, var1.a(this), var3 -> {
         var1.a(this, var3);
         db.jp.b(var2, 50L);
      }), () -> {
         if (var1.a(this) == null) {
            Object var3 = this.getDefault(var1);
            if (var3 == null) {
               var3 = this.forcedDefault;
            }

            if (var3 == null) {
               LOGGER.warn("No forced default value for " + this);
            }

            var1.a(this, var3);
            var1.b(this).setValue(true);
         }

         var2.run();
      }, () -> {
         var1.a(this, this.getDefault(var1));
         var2.run();
      });
   }

   private interface a {
      Object decode(axU var1, int var2) throws IOException;
   }

   private abstract static class b<T> implements net.badlion.a.ayv.e {
      private b() {
      }

      @Override
      public zu<?> a(axP var1, Object var2, net.badlion.clientcommon.util.cx<Object> var3) {
         Dg<Object> var4 = new Dg<>(var2, this.b(var1), var3, this::format);
         JC.b(var4, 0.0F);
         var4.bT("waypoint-group-list-rendermode");
         return var4;
      }

      protected abstract Object[] b(axP var1);

      protected abstract String format(Object var1);
   }

   private interface c {
      void encode(net.badlion.a.ayo var1, Object var2) throws IOException;
   }

   private static class d<T extends Enum<T>> extends net.badlion.a.ayv.b<T> {
      private final Class<T> type;
      private final Function<axP, T[]> cnI;
      private final Function<T, String> cnJ;

      public d(Class<T> var1) {
         this(var1, (Function<axP, T[]>)(var1x -> (T[])var1.getEnumConstants()), null);
      }

      public d(Class<T> var1, Function<T, String> var2) {
         this(var1, (Function<axP, T[]>)(var1x -> (T[])var1.getEnumConstants()), var2);
      }

      public d(Class<T> var1, Function<axP, T[]> var2, Function<T, String> var3) {
         this.type = var1;
         this.cnI = var2;
         if (var3 == null) {
            var3 = Enum::name;
         }

         this.cnJ = var3;
      }

      @Override
      public Object ensureCorrectType(Object var1) {
         if (var1 instanceof String) {
            try {
               return Enum.valueOf(this.type, (String)var1);
            } catch (IllegalArgumentException var3) {
               return null;
            }
         } else {
            return super.ensureCorrectType(var1);
         }
      }

      protected T[] c(axP var1) {
         return (T[])((Enum[])this.cnI.apply(var1));
      }

      protected String f(T var1) {
         return this.cnJ.apply((T)var1);
      }

      @Override
      protected Object[] b(axP var1) {
         return this.c(var1);
      }

      @Override
      protected String format(Object var1) {
         return this.f((T)var1);
      }
   }

   private interface e {
      zu<?> a(axP var1, Object var2, net.badlion.clientcommon.util.cx<Object> var3);

      default Object ensureCorrectType(Object var1) {
         return var1;
      }
   }

   private static class f extends net.badlion.a.ayv.b<String> {
      private final boolean cnK;
      private final String[] cnL;

      public f(boolean var1, String... var2) {
         this.cnK = var1;
         this.cnL = var2;
      }

      protected String[] d(axP var1) {
         return this.cnL;
      }

      protected String format(String var1) {
         return this.cnK ? LC.translate(var1) : var1;
      }

      @Override
      protected Object[] b(axP var1) {
         return this.d(var1);
      }

      @Override
      protected String format(Object var1) {
         return this.format((String)var1);
      }
   }

   private static class g implements net.badlion.a.ayv.e {
      private g() {
      }

      private g(ayw var1) {
         this();
      }

      @Override
      public zu<?> a(axP var1, Object var2, net.badlion.clientcommon.util.cx<Object> var3) {
         EI var4 = new EI("", (String)var2);
         JC.b(var4, 0.0F);
         var4.Eg().t(var3::update);
         var4.Eg().r(var3::update);
         return var4;
      }
   }
}
