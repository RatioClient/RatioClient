package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class art extends aiP {
   private static final boolean DEBUG = false;
   private static final Vector3ic bTa = new Vector3i(-112, 72, -11);
   public static final int SIZE = 7;
   private static final aCN bDf = new aCN(-65536);
   private static final aCN bTb = new aCN(-1426128896);
   private static final aCN bTc = new aCN(-1442775296);
   private transient boolean bTd = false;
   private transient art.d bTe;
   private transient art.d[] bTf;
   private transient art.b[] bTg;
   private final transient asC<UI> bTh = new asC<>(1);
   private transient List<art.a> bTi;
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   @aiG
   private final transient ajZ.a bTj = new ajZ.a().aHW().hq("[NPC] Carnival Pirateman: Good luck, matey!").a((var1, var2) -> {
      this.bTd = true;
      this.bTf = new art.d[49];
      this.bTi = new ArrayList<>();
      this.aQZ();
   });
   @aiG
   private final transient ajZ.a bTk = new ajZ.a().aHW().hq("                               Fruit Digging").a((var1, var2) -> this.e(null));
   @aiG
   private final transient ajZ.a bTl = new ajZ.a().aHW().b(Pattern.compile("MINES! There are (?<bombCount>\\d+) bombs hidden nearby.")).a((var1, var2) -> {
      if (this.bTe != null) {
         try {
            int var3 = Integer.parseInt(var2.group("bombCount"));
            this.bTe.gI(var3);
            this.aQZ();
         } catch (NumberFormatException var4) {
         }
      }
   });
   @aiG
   private final transient ajZ.a bTm = new ajZ.a().aHW().b(Pattern.compile("TREASURE! There are no fruits nearby!")).a((var1, var2) -> {
      if (this.bTe != null) {
         for (int var3 = 0; var3 < 3; var3++) {
            for (int var4 = 0; var4 < 3; var4++) {
               art.d var5 = this.bA(var3 + this.bTe.x - 1, var4 + this.bTe.z - 1);
               if (var5 != null) {
                  var5.bTu = art.a.NOTHING;
               }
            }
         }
      }
   });
   @aiG
   private final transient ajZ.a bTn = new ajZ.a().aHW().b(Pattern.compile("TREASURE! There is an? (?<fruitName>\\w+) nearby.")).a((var1, var2) -> {
      if (this.bTe != null) {
         try {
            art.a var3 = art.a.valueOf(var2.group("fruitName").toUpperCase());
            this.bTe.a(var3);
            this.aQZ();
         } catch (IllegalArgumentException var4) {
         }
      }
   });

   public art() {
      super(aiO.EVENTS_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Carnival Fruit Digging (Minesweeper) Helpers"), this.enabled);
   }

   @aiG
   private void e(fX var1) {
      if (this.bTd) {
         this.bTd = false;
         this.bTe = null;
         this.bTf = null;
         this.bTg = null;
         this.bTh.clear();
         this.bTi = null;
      }
   }

   @aiG
   private void d(eV var1) {
      if (this.bTd) {
         if (var1.kw().WW()) {
            this.bTh.add(var1.kw());
         }
      }
   }

   @aiG
   private void e(fT var1) {
      if (this.bTd) {
         if (this.bTe != null) {
            XX var2 = db.minecraft.kA().k(db.minecraft.Vr().T(bTa.x() + this.bTe.x, bTa.y(), bTa.z() + this.bTe.z));
            UX var3 = var2.alW().alU().orElse(null);
            if (var3 == UX.SANDSTONE || var3 == UX.SANDSTONE_STAIRS) {
               this.bTe.aZm();
               this.aQZ();
            }
         }

         for (Pair var10 : db.minecraft.getRenderManager().acA()) {
            XX var4 = db.minecraft.kA().k((Xk)var10.getA());
            UX var5 = var4.alW().alU().orElse(null);
            if ((Integer)var10.getB() >= 3 && var5 == UX.SAND) {
               this.F((Xk)var10.getA()).ifPresent(var1x -> this.bTe = var1x);
            }
         }

         for (int var8 = 0; var8 < 7; var8++) {
            for (int var11 = 0; var11 < 7; var11++) {
               art.d var13 = this.bA(var8, var11);
               if (!var13.isBroken()) {
                  XX var14 = db.minecraft.kA().k(db.minecraft.Vr().T(bTa.x() + var13.x, bTa.y(), bTa.z() + var13.z));
                  UX var6 = var14.alW().alU().orElse(null);
                  if (var6 == UX.SANDSTONE || var6 == UX.SANDSTONE_STAIRS) {
                     var13.aZm();
                     this.aQZ();
                  }
               }
            }
         }

         for (UI var12 : this.bTh.bbf()) {
            if (!var12.WY().isEmpty()) {
               asA.ah(var12.WY()).ifPresent(var2x -> {
                  art.a var3x = art.a.fromSkinUrl(var2x);
                  if (var3x != null) {
                     this.a(var3x, var12);
                  }
               });
            }
         }
      }
   }

   private void a(art.a var1, UI var2) {
      if (var1 == art.a.BOMB) {
         for (int var6 = 0; var6 < 3; var6++) {
            for (int var7 = 0; var7 < 3; var7++) {
               this.F(db.minecraft.Vr().T((int)var2.lO() + var6 - 2, (int)var2.lP() - 1, (int)var2.lQ() + var7 - 2)).ifPresent(var0 -> {
                  if (var0.bTr == art.c.BOMBS) {
                     var0.bTs--;
                  }
               });
            }
         }

         this.aQZ();
      } else {
         Xk var3 = db.minecraft.Vr().T((int)var2.lO() - 1, (int)var2.lP() - 1, (int)var2.lQ() - 1);
         XX var4 = db.minecraft.kA().k(var3);
         UX var5 = var4.alW().alU().orElse(null);
         if (var5 == UX.SANDSTONE || var5 == UX.SANDSTONE_STAIRS) {
            this.bTi.add(var1);
            this.F(var3).ifPresent(var2x -> {
               for (int var3x = 0; var3x < 3; var3x++) {
                  for (int var4x = 0; var4x < 3; var4x++) {
                     art.d var5x = this.bA(var3x + var2x.x - 1, var4x + var2x.z - 1);
                     if (var5x != null && var5x.bTt == var1) {
                        var5x.bTt = null;
                        var5x.bTr = null;
                     }
                  }
               }
            });
         } else if (this.bTe != null) {
            this.F(var3).ifPresent(var2x -> var2x.c(var1, this.bTe));
         }

         this.aQZ();
      }
   }

   private void aQZ() {
      this.bTg = a(this.bTf);
   }

   @aiG
   private void d(fY var1) {
      if (this.bTd) {
         for (int var2 = 0; var2 < 7; var2++) {
            for (int var3 = 0; var3 < 7; var3++) {
               art.d var4 = this.bA(var2, var3);
               if (!var4.isBroken()) {
                  int var5 = ap(var2, var3);
                  aCN var6 = null;
                  switch (this.bTg[var5]) {
                     case BOMB:
                        var6 = bTb;
                        break;
                     case SAFE:
                        var6 = bTc;
                  }

                  if (var4.bTu == art.a.NOTHING) {
                     var6 = bTb;
                  }

                  if (var6 != null) {
                     net.badlion.clientcommon.util.ci.a(var2 + bTa.x() + 0.01, bTa.y() + 1, var3 + bTa.z() + 0.01, 0.98, 0.0, 0.98, var6, true, true, var1.lY());
                  }

                  if (var4.bTu != null && var4.bTu != art.a.NOTHING) {
                     for (art.d var8 : var4.bTp) {
                        Vector3d var9 = new Vector3d(var8.x + bTa.x() + 0.5, bTa.y() + 1.05, var8.z + bTa.z() + 0.5);
                        Vector3d var10 = new Vector3d(var2 + bTa.x() + 0.5, bTa.y() + 1.05, var3 + bTa.z() + 0.5);
                        Vector3d var11 = var10.sub(var9, new Vector3d()).normalize(0.3);
                        var10.sub(var11);
                        net.badlion.clientcommon.util.ci.a(var9, var10, bDf, 2.0F, false, true, var1.lY());
                     }

                     net.badlion.clientcommon.util.ci.a(
                        var2 + bTa.x() + 0.5,
                        bTa.y() + 1.25,
                        var3 + bTa.z() + 0.5,
                        WY.GREEN + var4.bTu.getName() + WY.GRAY + " (" + WY.AQUA + var4.bTu.getPoints(this.bTi) + WY.GRAY + ")",
                        false,
                        true,
                        false,
                        false,
                        0.75F,
                        var1.lY()
                     );
                  }
               }
            }
         }

         for (int var12 = 0; var12 < 7; var12++) {
            for (int var13 = 0; var13 < 7; var13++) {
               art.d var14 = this.bA(var12, var13);
               if (var14.isBroken() && var14.bTr == art.c.BEST && var14.bTt != null) {
                  net.badlion.clientcommon.util.ci.a(
                     var12 + bTa.x() + 0.5, bTa.y() + 1.35, var13 + bTa.z() + 0.5, WY.GRAY + "Near:", false, true, false, false, 0.6F, var1.lY()
                  );
                  net.badlion.clientcommon.util.ci.a(
                     var12 + bTa.x() + 0.5,
                     bTa.y() + 1.15,
                     var13 + bTa.z() + 0.5,
                     WY.GREEN + var14.bTt.getName() + WY.GRAY + " (" + WY.AQUA + var14.bTt.getPoints(this.bTi) + WY.GRAY + ")",
                     false,
                     true,
                     false,
                     false,
                     0.75F,
                     var1.lY()
                  );
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return this.enabled.isTrue() && super.isEnabled();
   }

   private Optional<art.d> F(Xk var1) {
      return var1.getY() != bTa.y() ? Optional.empty() : Optional.ofNullable(this.bA(var1.getX() - bTa.x(), var1.getZ() - bTa.z()));
   }

   private static art.d a(int var0, int var1, art.d[] var2) {
      int var3 = ap(var0, var1);
      if (var3 == -1) {
         return null;
      } else {
         art.d var4 = var2[var3];
         if (var4 == null) {
            var4 = new art.d(var0, var1);
            var2[var3] = var4;
         }

         return var4;
      }
   }

   private art.d bA(int var1, int var2) {
      return a(var1, var2, this.bTf);
   }

   public static art.b[] a(art.d[] var0) {
      art.b[] var1 = b(var0);
      art.b[] var2 = Arrays.copyOf(var1, var1.length);
      a(var1, var0, "START");
      a(var1, var0);

      boolean var3;
      do {
         var3 = false;
         c(var1, var0);
         a(var1, var0, "After smart solve");

         for (int var4 = 0; var4 < var1.length; var4++) {
            if (var2[var4] != var1[var4]) {
               var3 = true;
            }

            var2[var4] = var1[var4];
         }
      } while (var3);

      return var1;
   }

   private static art.b[] b(art.d[] var0) {
      art.b[] var1 = new art.b[49];

      for (int var2 = 0; var2 < 7; var2++) {
         label55:
         for (int var3 = 0; var3 < 7; var3++) {
            art.d var4 = a(var2, var3, var0);
            int var5 = ap(var2, var3);
            if (var4.isBroken()) {
               var1[var5] = art.b.SAFE;
            } else {
               boolean var6 = false;

               for (int var7 = 0; var7 < 3; var7++) {
                  for (int var8 = 0; var8 < 3; var8++) {
                     art.d var9 = a(var2 + var7 - 1, var3 + var8 - 1, var0);
                     if (var9 != null && var9.isBroken() && var9.bTr == art.c.BOMBS) {
                        var6 = true;
                        if (var9.bTs == 0) {
                           var1[var5] = art.b.SAFE;
                           continue label55;
                        }
                     }
                  }
               }

               var1[var5] = var6 ? art.b.RANDOM : art.b.NO_INFO;
            }
         }
      }

      return var1;
   }

   private static void a(art.b[] var0, art.d[] var1) {
      art.b[] var2 = Arrays.copyOf(var0, var0.length);

      boolean var3;
      do {
         b(var0, var1);
         a(var0, var1, "AFTER BASIC SOLVE");
         var3 = false;

         for (int var4 = 0; var4 < var0.length; var4++) {
            if (var2[var4] != var0[var4]) {
               var3 = true;
            }

            var2[var4] = var0[var4];
         }
      } while (var3);
   }

   private static void a(art.b[] var0, art.d[] var1, String var2) {
   }

   private static void b(art.b[] var0, art.d[] var1) {
      for (int var2 = 0; var2 < 7; var2++) {
         for (int var3 = 0; var3 < 7; var3++) {
            art.d var4 = a(var2, var3, var1);
            int var5 = ap(var2, var3);
            if (var4.isBroken() && var4.bTr == art.c.BOMBS) {
               int var6 = 0;
               int var7 = 0;
               int var8 = 0;

               for (int var9 = 0; var9 < 3; var9++) {
                  for (int var10 = 0; var10 < 3; var10++) {
                     int var11 = ap(var2 + var9 - 1, var3 + var10 - 1);
                     if (var11 != -1 && var11 != var5) {
                        var6++;
                        if (var0[var11] == art.b.BOMB) {
                           var7++;
                        } else if (var0[var11] == art.b.SAFE) {
                           var8++;
                        }
                     }
                  }
               }

               art.b var13 = null;
               if (var4.bTs == var7) {
                  var13 = art.b.SAFE;
               } else if (var4.bTs == var6 - var8) {
                  var13 = art.b.BOMB;
               }

               if (var13 != null) {
                  for (int var14 = 0; var14 < 3; var14++) {
                     for (int var15 = 0; var15 < 3; var15++) {
                        int var12 = ap(var2 + var14 - 1, var3 + var15 - 1);
                        if (var12 != -1 && var0[var12] == art.b.RANDOM) {
                           var0[var12] = var13;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void c(art.b[] var0, art.d[] var1) {
      for (int var2 = 0; var2 < 7; var2++) {
         for (int var3 = 0; var3 < 7; var3++) {
            art.d var4 = a(var2, var3, var1);
            if (!var4.isBroken()) {
               int var5 = ap(var2, var3);
               art.b var6 = var0[var5];
               if (var6 == art.b.RANDOM) {
                  art.b[] var7 = Arrays.copyOf(var0, var0.length);
                  var7[var5] = art.b.BOMB;
                  a(var7, var1, "Trying smart solve on following board");
                  a(var7, var1);
                  if (d(var7, var1)) {
                     var0[var5] = art.b.SAFE;
                     a(var0, var1);
                     return;
                  }
               }
            }
         }
      }
   }

   private static boolean d(art.b[] var0, art.d[] var1) {
      for (int var2 = 0; var2 < 7; var2++) {
         for (int var3 = 0; var3 < 7; var3++) {
            art.d var4 = a(var2, var3, var1);
            if (var4.isBroken() && var4.bTr == art.c.BOMBS) {
               int var5 = 0;
               int var6 = 0;

               for (int var7 = 0; var7 < 3; var7++) {
                  for (int var8 = 0; var8 < 3; var8++) {
                     int var9 = ap(var2 + var7 - 1, var3 + var8 - 1);
                     if (var9 != -1) {
                        if (var0[var9] == art.b.BOMB) {
                           var5++;
                           var6++;
                        } else if (var0[var9] == art.b.RANDOM) {
                           var6++;
                        }
                     }
                  }
               }

               if (var4.bTs > var6 || var4.bTs < var5) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static int ap(int var0, int var1) {
      return var0 < 7 && var1 < 7 && var0 >= 0 && var1 >= 0 ? var0 + var1 * 7 : -1;
   }

   public static enum a {
      MANGO("Mango", 300, "f363a62126a35537f8189343a22660de75e810c6ac004a7d3da65f1c040a839"),
      APPLE("Apple", 100, "17ea278d6225c447c5943d652798d0bbbd1418434ce8c54c54fdac79994ddd6c"),
      WATERMELON("Watermelon", 100, "efe4ef83baf105e8dee6cf03dfe7407f1911b3b9952c891ae34139560f2931d6"),
      POMEGRANATE("Pomegranate", 200, "40824d18079042d5769f264f44394b95b9b99ce689688cc10c9eec3f882ccc08"),
      COCONUT("Coconut", 200, "10ceb1455b471d016a9f06d25f6e468df9fcf223e2c1e4795b16e84fcca264ee"),
      CHERRY("Cherry", 200, "c92b099a62cd2fbf8ada09dec145c75d7fda4dc57b968bea3a8fa11e37aa48b2"),
      DURIAN("Durian", 800, "ac268d36c2c6047ffeec00124096376b56dbb4d756a55329363a1b27fcd659cd"),
      DRAGONFRUIT("Dragonfruit", 1200, "3cc761bcb0579763d9b8ab6b7b96fa77eb6d9605a804d838fec39e7b25f95591"),
      BOMB("Bomb", 0, "a76a2811d1e176a07b6d0a657b910f134896ce30850f6e80c7c83732d85381ea"),
      RUM("Rum", 0, "407b275d28b927b1bf7f6dd9f45fbdad2af8571c54c8f027d1bff6956fbf3c16"),
      NOTHING("", 0, null);

      private final String name;
      private final int basePoints;
      private final String skinId;

      private a(String var3, int var4, String var5) {
         this.name = var3;
         this.basePoints = var4;
         this.skinId = var5;
      }

      public static art.a fromSkinUrl(String var0) {
         for (art.a var4 : values()) {
            if (var4.skinId != null && var0.endsWith("/" + var4.skinId)) {
               return var4;
            }
         }

         return null;
      }

      public String getName() {
         return this.name;
      }

      public int getPoints(List<art.a> var1) {
         if (this == APPLE) {
            return (int)(this.basePoints + var1.stream().filter(var0 -> var0 == APPLE).count() * 100L);
         } else if (this == CHERRY) {
            return var1.contains(CHERRY) ? 500 : this.basePoints;
         } else {
            return this.basePoints;
         }
      }
   }

   public static enum b {
      NO_INFO,
      BOMB,
      SAFE,
      RANDOM;
   }

   public static enum c {
      BOMBS,
      BEST;
   }

   public static class d {
      private final List<art.d> bTp = new ArrayList<>();
      private final int x;
      private final int z;
      private boolean bTq;
      private art.c bTr;
      private int bTs;
      private art.a bTt;
      private art.a bTu;

      public d(int var1, int var2) {
         this.x = var1;
         this.z = var2;
      }

      public void aZm() {
         this.bTq = true;
      }

      public boolean isBroken() {
         return this.bTq;
      }

      public void gI(int var1) {
         this.bTr = art.c.BOMBS;
         this.bTs = var1;
      }

      public void c(art.a var1, art.d var2) {
         this.bTu = var1;
         this.bTp.add(var2);
      }

      public void a(art.a var1) {
         this.bTr = art.c.BEST;
         this.bTt = var1;
      }
   }
}
