package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.List;

@aBN
public class aoF {
   private String itemid;
   private String displayname;
   private String nbttag;
   private int damage;
   private List<String> lore;
   private JsonObject recipe;
   private String slayer_req;
   private String internalname;
   private String clickcommand;
   private String modver;
   private String infoType;
   private String crafttext;
   private List<String> info;

   public JsonObject aRU() {
      return this.recipe;
   }

   public String aRV() {
      return this.itemid;
   }

   public int aRW() {
      return this.damage;
   }

   public String aRX() {
      return this.internalname;
   }

   public String aRY() {
      return this.nbttag;
   }

   public String aRZ() {
      return this.infoType;
   }

   public List<String> aSa() {
      return this.info;
   }

   public List<String> aKl() {
      return this.lore;
   }

   public String aSb() {
      return this.displayname;
   }

   public void iu(String var1) {
      this.displayname = var1;
   }

   public String aSc() {
      return this.crafttext;
   }
}
