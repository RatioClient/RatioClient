package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Lx {
   private boolean arJ = false;
   private Queue<net.badlion.clientcommon.type.cosmetics.request.f.a> arK = new ConcurrentLinkedQueue<>();
   private List<UUID> arL = new ArrayList<>();

   @aBP
   public void addPlayer(UUID var1) {
      if (!this.arL.contains(var1)) {
         this.arL.add(var1);
         this.arK.add(new net.badlion.clientcommon.type.cosmetics.request.f.a(var1, 1));
      }
   }

   @aBP
   public void removePlayer(UUID var1) {
      if (this.arL.remove(var1)) {
         this.arK.add(new net.badlion.clientcommon.type.cosmetics.request.f.a(var1, 0));
      }

      asy.baS().remove(var1);
   }

   public void LW() {
      this.arL.clear();
      this.arK.clear();
      this.arJ = true;
   }

   public void LX() {
      for (UUID var2 : this.arL) {
         this.arK.add(new net.badlion.clientcommon.type.cosmetics.request.f.a(var2, 1));
      }

      this.arJ = true;
   }

   public boolean LY() {
      return this.arJ || !this.arK.isEmpty();
   }

   public net.badlion.clientcommon.type.cosmetics.request.f LZ() {
      net.badlion.clientcommon.type.cosmetics.request.f var1 = new net.badlion.clientcommon.type.cosmetics.request.f();
      if (this.arJ) {
         var1.Y(true);
         this.arJ = false;
      }

      ArrayList var2 = new ArrayList();

      while (!this.arK.isEmpty()) {
         var2.add(this.arK.poll());
      }

      var1.aC(var2);
      return var1;
   }
}
