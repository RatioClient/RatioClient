package net.badlion.a;
import mc.*;

@aBN
public class aID {
   public aIC requestType;
   public long packId;
   public String category;
   public int page;
   public String keyword;

   @Override
   public String toString() {
      return "requestType=" + this.requestType + " packId=" + this.packId + " category=" + this.category + " page=" + this.page + " keyword=" + this.keyword;
   }
}
