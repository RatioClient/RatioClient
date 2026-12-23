package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.joml.Vector3d;

@aBN
public class amq {
   public static final amq EMPTY = new amq();
   public String swapOnLocked;
   public List<amq.a> textHolograms;
   private transient String swapOnLockedCache;
   private transient List<amr> swapOnLockedCacheList;

   public amq() {
   }

   public amq(amq var1) {
      this.swapOnLocked = var1.swapOnLocked;
      this.textHolograms = var1.textHolograms.stream().map(amq.a::new).collect(Collectors.toList());
   }

   public List<amr> aNc() {
      if (!Objects.equals(this.swapOnLockedCache, this.swapOnLocked)) {
         this.swapOnLockedCacheList = amr.hN(this.swapOnLocked);
         this.swapOnLockedCache = this.swapOnLocked;
      }

      return this.swapOnLockedCacheList;
   }

   public List<amq.a> aNd() {
      if (this.textHolograms == null) {
         this.textHolograms = new ArrayList<>();
      }

      return this.textHolograms;
   }

   @aBN
   public static class a {
      public String text;
      public Vector3d pos;

      public a() {
      }

      public a(String var1, Vector3d var2) {
         this.text = var1;
         this.pos = var2;
      }

      public a(amq.a var1) {
         this.text = var1.text;
         this.pos = new Vector3d(var1.pos);
      }
   }
}
