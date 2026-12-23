package net.badlion.a;
import mc.*;

import com.google.gson.annotations.SerializedName;
import java.util.List;

@aBN
public class apN {
   @SerializedName("product_id")
   public String productId;
   @SerializedName("sell_summary")
   public List<apN.b> sellSummary;
   @SerializedName("buy_summary")
   public List<apN.b> buySummary;
   @SerializedName("quick_status")
   public apN.a quickStatus;

   @aBN
   public static class a {
      public double sellMovingWeek;
      public double buyMovingWeek;
      public double sellPrice;
      public double buyPrice;
   }

   @aBN
   public static class b {
      public double amount;
      public double pricePerUnit;
      public double orders;
   }
}
