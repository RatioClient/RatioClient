package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

@aBN
public class amp {
   public boolean hidden = false;
   public String swapOnComplete;
   private transient String swapOnCompleteCache;
   private transient List<amr> swapOnCompleteCacheList;

   public amp() {
   }

   public amp(amp var1) {
      this.hidden = var1.hidden;
      this.swapOnComplete = var1.swapOnComplete;
   }

   @Nullable
   public List<amr> aNb() {
      if (!Objects.equals(this.swapOnCompleteCache, this.swapOnComplete)) {
         this.swapOnCompleteCacheList = amr.hN(this.swapOnComplete);
         this.swapOnCompleteCache = this.swapOnComplete;
      }

      return this.swapOnCompleteCacheList;
   }
}
