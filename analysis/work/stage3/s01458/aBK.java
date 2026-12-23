package net.badlion.a;
import mc.*;

@aBN
public class aBK implements aBM {
   private String name;
   private String[] ips;
   private int bac_player_count;
   private String[] tags;
   private String server_name;

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public int vg() {
      return this.bac_player_count;
   }

   public String[] bpU() {
      return this.ips;
   }

   public String[] getTags() {
      return this.tags;
   }

   public String getServerName() {
      return this.server_name;
   }
}
