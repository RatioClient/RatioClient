package net.badlion.a;
import mc.*;

import java.util.Objects;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

@aBN
public class azC {
   private final String roomId;
   private final UUID leader;
   private final boolean passwordProtected;
   private final int userCount;
   private final int userLimit;
   @Nullable
   private final String leaderStatus;

   public azC(String var1, UUID var2, boolean var3, int var4, int var5, @Nullable String var6) {
      this.roomId = var1;
      this.leader = var2;
      this.passwordProtected = var3;
      this.userCount = var4;
      this.userLimit = var5;
      this.leaderStatus = var6;
   }

   public String aLL() {
      return this.roomId;
   }

   public UUID boB() {
      return this.leader;
   }

   public boolean boC() {
      return this.passwordProtected;
   }

   public int boD() {
      return this.userCount;
   }

   public int boE() {
      return this.userLimit;
   }

   public boolean boF() {
      return "insider".equals(this.leaderStatus);
   }

   public boolean boG() {
      return "premiumplus".equals(this.leaderStatus);
   }

   public boolean bnJ() {
      return Objects.equals(this.leader, db.minecraft.lT().getPlayerUUID());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         azC var2 = (azC)var1;
         return Objects.equals(this.roomId, var2.roomId) && Objects.equals(this.leader, var2.leader);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.roomId, this.leader);
   }
}
