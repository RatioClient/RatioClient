package net.badlion.a;
import mc.*;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.joml.Vector2i;

public class alH implements akU {
   private static final BiMap<String, String> bwj = HashBiMap.create();
   private final alw btG;
   private final List<net.badlion.a.ama> components;
   private final List<alG> bwk;
   private List<alQ> bwl;
   private alL type;
   private String roomId;
   private String roomName;
   private int bwm;
   private int bwn;
   private int bvS;
   private alE bwo;
   private alA bwp = null;
   private long bwq = -1L;
   private alB bwr = null;
   private String bws = null;
   private double bwt = 0.0;
   private int bwi = -1;
   private alJ bwu;
   private Vector2i bwv;

   public alH(alw var1, alL var2) {
      this.bwk = new ArrayList<>();
      this.bwl = new ArrayList<>();
      this.btG = var1;
      this.type = null;
      this.a(var2);
      this.roomId = null;
      this.roomName = null;
      this.components = new ArrayList<>();
      this.bwo = alE.OPENED;
      this.bwm = -1;
      this.bwn = -1;
      this.bvS = 0;
      this.bwu = null;
      this.bwv = null;
   }

   public void c(net.badlion.a.ama var1) {
      this.bwl.add(new alO(var1));
      this.components.add(var1);
      this.btG.a(this, var1);
      this.aLR();
   }

   public void d(net.badlion.a.ama var1) {
      this.bwl.add(new alP(var1));
      this.getComponents().remove(var1);
      this.btG.b(var1);
      this.aLR();
   }

   public void c(alG var1) {
      this.bwk.add(var1);
   }

   public List<alG> aLE() {
      return this.bwk;
   }

   public List<alB> aLF() {
      ArrayList var1 = new ArrayList();

      for (alB var3 : this.btG.aKO()) {
         alH var4 = var3.aLk();
         if (this.equals(var4)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   @Override
   public List<String> aKl() {
      ArrayList var1 = new ArrayList();
      WY var2 = WY.WHITE;
      if (this.aLI() == this.aLJ()) {
         var2 = WY.GREEN;
      }

      var1.add(WY.WHITE + this.fu(false));
      var1.add(WY.GRAY + "Type: " + this.aLA() + " " + this.aLH().name);
      if (this.aLJ() != 0) {
         if (this.aLJ() == -1) {
            var1.add(WY.WHITE + "Secrets: " + WY.GRAY + "? / ?");
         } else {
            var1.add(WY.WHITE + "Secrets: " + var2 + this.aLI() + WY.GRAY + " / " + var2 + this.aLJ());
         }
      }

      if (this.bws != null) {
         var1.add(String.format(WY.WHITE + "Cleared by: %s in%s %.2fs", WY.YELLOW + this.bws + WY.GRAY, WY.YELLOW, this.bwt));
      }

      if (this.bwr != null) {
         var1.add(String.format(WY.WHITE + "Last in room: %s", WY.YELLOW + this.bwr.fs(true)));
      }

      return var1;
   }

   public alE aLG() {
      return this.bwo;
   }

   public void b(alE var1) {
      if (var1 != this.bwo) {
         if ((this.type == alL.PUZZLE || this.type == alL.TRAP || this.type == alL.MINIBOSS || this.type == alL.BLOOD) && var1 == alE.OPENED) {
            this.bwq = System.currentTimeMillis();
         }

         if (var1 == alE.COMPLETED && this.bwm != -1) {
            this.bwl.add(new alT(Math.max(this.bwn, this.bwm), Math.max(this.bwn, this.bwm), this.bvS, this.bwm));
            this.bvS = this.bwm;
         }

         if ((var1 == alE.COMPLETED || var1 == alE.CLEARED && this.aLA() != alL.BLOOD) && this.bwq > 0L) {
            double var2 = (System.currentTimeMillis() - this.bwq) / 1000.0;
            if (this.bwr != null) {
               String var4 = this.bwr.fs(true);
               List var5 = this.aLF();
               if (var5.size() > 0) {
                  StringBuilder var6 = new StringBuilder();
                  boolean var7 = true;

                  for (alB var9 : var5) {
                     if (!var7) {
                        var6.append(", ");
                     }

                     var6.append(var9.fs(true));
                     var7 = false;
                  }

                  var4 = var6.toString();
               }

               this.bws = var4;
               this.bwt = var2;
               ais var13 = db.getInstance().getActiveModProfile().getSkyblockAddons();
               if (var13.aCJ().roomClearTime.isTrue()) {
                  Xl var14 = net.badlion.clientcommon.util.ab.a(
                     String.format(
                        WY.AQUA + "[BLC] " + WY.GOLD + "%s" + WY.GRAY + " took " + WY.WHITE + "%.1fs" + WY.GRAY + " to clear " + WY.WHITE + "%s",
                        var4,
                        var2,
                        this.fu(false)
                     ),
                     WY.GRAY
                  );
                  UP var15 = db.minecraft.UP();
                  if (var15 != null) {
                     var15.f(var14);
                  }
               }
            }

            this.bwq = -1L;
         }

         if ((this.bwo == alE.OPENED || this.bwo == alE.ADJACENT)
            && (var1 == alE.CLEARED || var1 == alE.COMPLETED)
            && this.aLA() != alL.FAIRY
            && this.aLA() != alL.SPAWN) {
            List var10 = this.aLF();
            alD var3 = new alD(var10, this);

            for (alB var12 : var10) {
               var12.a(var3);
            }
         }

         this.bwl.add(new alM(this.bwo, var1));
         this.bwo = var1;
      }
   }

   public String fu(boolean var1) {
      if (this.type == alL.MINIBOSS) {
         return "Miniboss";
      } else if (this.type == alL.BLOOD) {
         return "Blood";
      } else if (this.type == alL.FAIRY) {
         return "Fairy";
      } else if (this.type == alL.SPAWN) {
         return "Spawn";
      } else if (this.roomName == null && !var1) {
         return this.aLA() != alL.NORMAL ? "Unknown (" + this.aLA().toString() + ")" : "Unknown (" + this.aLH().name + ")";
      } else {
         return this.roomName;
      }
   }

   public alK aLH() {
      if (this.getComponents().size() == 1) {
         return alK.ONE_BY_ONE;
      } else if (this.getComponents().size() == 2) {
         return alK.ONE_BY_TWO;
      } else {
         HashSet var1 = new HashSet();

         for (net.badlion.a.ama var3 : this.getComponents()) {
            var1.add(var3.aMc());
         }

         if (this.getComponents().size() == 3) {
            return var1.size() != 3 && var1.size() != 1 ? alK.L_SHAPE : alK.ONE_BY_THREE;
         } else if (this.getComponents().size() == 4) {
            return var1.size() != 4 && var1.size() != 1 ? alK.TWO_BY_TWO : alK.ONE_BY_FOUR;
         } else {
            return alK.NONE;
         }
      }
   }

   public int aLI() {
      return this.bvS;
   }

   public void fz(int var1) {
      if (var1 != this.bvS) {
         this.bwl.add(new alT(Math.max(this.bwn, this.bwm), Math.max(this.bwn, this.bwm), this.bvS, var1));
         this.bvS = var1;
      }
   }

   public int aLJ() {
      return this.bwn == -1 ? this.bwm : this.bwn;
   }

   public int aLK() {
      return this.bwm;
   }

   public void fA(int var1) {
      if (var1 != this.bwm) {
         this.bwl.add(new alT(Math.max(this.bwn, this.bwm), Math.max(this.bwn, var1), this.bvS, this.bvS));
         this.bwm = var1;
         if (this.aLG() == alE.COMPLETED) {
            this.bwl.add(new alT(Math.max(this.bwn, this.bwm), Math.max(this.bwn, this.bwm), this.bvS, this.bwm));
            this.bvS = this.bwm;
         }
      }
   }

   public String aLL() {
      return this.roomId;
   }

   public String aLM() {
      if ("Redstone-Key-3".equals(this.roomId) && this.aLE().size() > 0 && this.getComponents().size() > 0) {
         alG var1 = this.aLE().get(0);
         net.badlion.a.ama var2 = var1.aLB();
         net.badlion.a.ama var3 = this.getComponents().get(0);
         if (var2.aMc() == var3.aMc() && var2.aMd() == var3.aMd()) {
            var2 = var1.aLC();
         }

         return var2.aMc() == var3.aMc() ? "Redstone-Key-Vertical-3" : "Redstone-Key-Horizontal-3";
      } else {
         return this.roomId;
      }
   }

   public void hF(String var1) {
      if (!var1.equals(this.roomId)) {
         this.bwl.add(new alR(this.roomId, var1));
         this.hG(var1);
         if (!"Blaze-Room-1-Low".equals(var1) && !"Blaze-Room-1-High".equals(var1)) {
            String[] var7 = var1.split("-");
            if (var7.length >= 1) {
               String var8 = var7[var7.length - 1];

               try {
                  int var4 = this.aLJ();
                  int var5 = this.aLI();
                  this.bwn = Integer.parseInt(var8);
                  if (this.aLG() == alE.COMPLETED) {
                     this.bvS = this.bwn;
                  }

                  this.bwl.add(new alT(var4, this.aLJ(), var5, this.bvS));
               } catch (NumberFormatException var6) {
               }
            }
         } else {
            int var2 = this.aLJ();
            int var3 = this.aLI();
            this.bwn = 1;
            if (this.aLG() == alE.COMPLETED) {
               this.bvS = this.bwn;
            }

            this.bwl.add(new alT(var2, this.aLJ(), var3, this.bvS));
         }
      }
   }

   public void a(alL var1) {
      if (this.type != var1) {
         if ((var1 == alL.PUZZLE || var1 == alL.TRAP || var1 == alL.MINIBOSS || var1 == alL.BLOOD) && this.bwo != alE.ADJACENT) {
            this.bwq = System.currentTimeMillis();
         }

         if (var1 == alL.BLOOD) {
            this.hF("Blood");
         }

         this.bwl.add(new alS(this.type, var1));
         this.type = var1;
         if (var1.is0Secrets()) {
            this.bvS = 0;
            this.bwm = 0;
            this.bwn = 0;
         }
      }
   }

   public List<net.badlion.a.ama> getComponents() {
      return this.components;
   }

   public void aLN() {
      for (net.badlion.a.ama var2 : this.getComponents()) {
         this.btG.b(var2);
         this.bwl.add(new alP(var2));
      }

      this.components.clear();
   }

   public alL aLA() {
      return this.type;
   }

   public boolean aLO() {
      return this.bwp != null;
   }

   public void b(alA var1) {
      this.bwp = var1;
      String var2 = (String)bwj.inverse().get(var1.getName());
      this.hF(var2);
   }

   public void d(alB var1) {
      this.bwr = var1;
   }

   public void c(alE var1) {
      this.bwo = var1;
   }

   public void hG(String var1) {
      this.roomId = var1;
      if (var1 == null) {
         this.roomName = null;
      } else {
         if (bwj.containsKey(var1)) {
            this.roomName = ((String)bwj.get(var1)).trim();
         } else {
            this.roomName = var1.replace('-', ' ').replaceFirst(" \\d+$", "");
         }
      }
   }

   public void b(alL var1) {
      this.type = var1;
   }

   public void fB(int var1) {
      this.bwn = var1;
   }

   public void fC(int var1) {
      this.bvS = var1;
   }

   public List<alQ> aLD() {
      return this.bwl;
   }

   public void af(List<alQ> var1) {
      this.bwl = var1;
   }

   public alJ aLP() {
      return this.bwu;
   }

   public Vector2i aLQ() {
      return this.bwv;
   }

   public void a(alJ var1) {
      this.bwu = var1;
      this.aLR();
   }

   private void aLR() {
      this.bwv = akS.a(this.aLP(), this.getComponents());
   }

   public void v(long var1) {
      while (this.N(var1)) {
      }
   }

   private boolean N(long var1) {
      if (this.bwi >= 0) {
         alQ var3 = this.bwl.get(this.bwi);
         if (var3.getTimestamp() > var1) {
            this.bwi--;
            var3.h(this);
            return true;
         }
      }

      if (this.bwl.size() <= this.bwi + 1) {
         return false;
      } else {
         alQ var4 = this.bwl.get(this.bwi + 1);
         if (var4.getTimestamp() < var1) {
            this.bwi++;
            var4.g(this);
            return true;
         } else {
            return false;
         }
      }
   }

   public int[] h(int[] var1) {
      return this.af(var1[0], var1[1], var1[2]);
   }

   public int[] i(int[] var1) {
      return this.ae(var1[0], var1[1], var1[2]);
   }

   public int[] ae(int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;
      switch (this.bwu) {
         case NORTH_WEST:
            var4 = var1 - this.bwv.x();
            var5 = var3 - this.bwv.y();
            break;
         case NORTH_EAST:
            var4 = var3 - this.bwv.y();
            var5 = -(var1 - this.bwv.x());
            break;
         case SOUTH_EAST:
            var4 = -(var1 - this.bwv.x());
            var5 = -(var3 - this.bwv.y());
            break;
         case SOUTH_WEST:
            var4 = -(var3 - this.bwv.y());
            var5 = var1 - this.bwv.x();
      }

      return new int[]{var4, var2, var5};
   }

   public double[] J(double var1, double var3, double var5) {
      double var7 = 0.0;
      double var9 = 0.0;
      switch (this.bwu) {
         case NORTH_WEST:
            var7 = var1 + this.bwv.x();
            var9 = var5 + this.bwv.y();
            break;
         case NORTH_EAST:
            var7 = -(var5 - this.bwv.x());
            var9 = var1 + this.bwv.y();
            break;
         case SOUTH_EAST:
            var7 = -(var1 - this.bwv.x());
            var9 = -(var5 - this.bwv.y());
            break;
         case SOUTH_WEST:
            var7 = var5 + this.bwv.x();
            var9 = -(var1 - this.bwv.y());
      }

      return new double[]{var7, var3, var9};
   }

   public int[] af(int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;
      switch (this.bwu) {
         case NORTH_WEST:
            var4 = var1 + this.bwv.x();
            var5 = var3 + this.bwv.y();
            break;
         case NORTH_EAST:
            var4 = -(var3 - this.bwv.x());
            var5 = var1 + this.bwv.y();
            break;
         case SOUTH_EAST:
            var4 = -(var1 - this.bwv.x());
            var5 = -(var3 - this.bwv.y());
            break;
         case SOUTH_WEST:
            var4 = var3 + this.bwv.x();
            var5 = -(var1 - this.bwv.y());
      }

      return new int[]{var4, var2, var5};
   }

   public double[] K(double var1, double var3, double var5) {
      double var7 = var1;
      double var9 = var5;
      switch (this.bwu) {
         case NORTH_EAST:
            var7 = -var5;
            var9 = var1;
            break;
         case SOUTH_EAST:
            var7 = -var1;
            var9 = -var5;
            break;
         case SOUTH_WEST:
            var9 = -var1;
            var7 = var5;
      }

      return new double[]{var7, var3, var9};
   }

   public boolean aLS() {
      return this.roomId != null && this.bwu != null && this.bwv != null;
   }

   static {
      bwj.put("Creeper-Room", "Creeper Beams");
      bwj.put("Blaze-Room-1-Low", "Higher Or Lower");
      bwj.put("Blaze-Room-1-High", "Higher Or Lower ");
      bwj.put("Water-Puzzle", "Water Board");
      bwj.put("Ice-Path", "Ice Fill");
      bwj.put("Ice-Silverfish-Room", "Ice Path");
      bwj.put("Three-Chests", "Three Weirdos");
      bwj.put("Teleport-Pad-Room", "Teleport Maze");
      bwj.put("Trivia-Room", "Quiz");
      bwj.put("Tic-Tac-Toe-1", "Tic Tac Toe");
      bwj.put("Bomb-Defuse", "Bomb Defuse");
      bwj.put("Boxes-Room", "Boulder");
      bwj.put("Cross-Cross-1", "Criss Cross");
      bwj.put("Mithril-Cave-10", "Mines");
      bwj.put("Cavern-8", "Waterfall");
      bwj.put("Waterfall-2", "Watersmall");
      bwj.put("Trap-Very-Hard-3", "New Trap");
      bwj.put("Trap-Hard-4", "Old Trap");
   }
}
