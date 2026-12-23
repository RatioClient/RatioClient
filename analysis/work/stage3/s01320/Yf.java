package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Yf {
   public static final List<Yf> aPR = new ArrayList<>();
   public static final Yf aPS = new Yf(0, 0, "air");
   public static final Yf aPT = new Yf(1, 8368696, "grass");
   public static final Yf aPU = new Yf(2, 16247203, "sand");
   public static final Yf aPV = new Yf(3, 13092807, "cloth");
   public static final Yf aPW = new Yf(4, 16711680, "tnt");
   public static final Yf aPX = new Yf(5, 10526975, "ice");
   public static final Yf aPY = new Yf(6, 10987431, "iron");
   public static final Yf aPZ = new Yf(7, 31744, "foliage");
   public static final Yf aQa = new Yf(8, 16777215, "snow");
   public static final Yf aQb = new Yf(9, 10791096, "clay");
   public static final Yf aQc = new Yf(10, 9923917, "dirt");
   public static final Yf aQd = new Yf(11, 7368816, "stone");
   public static final Yf aQe = new Yf(12, 4210943, "water");
   public static final Yf aQf = new Yf(13, 9402184, "wood");
   public static final Yf aQg = new Yf(14, 16776437, "quartz");
   public static final Yf aQh = new Yf(15, 14188339, "orange");
   public static final Yf aQi = new Yf(16, 11685080, "magenta");
   public static final Yf aQj = new Yf(17, 6724056, "light_blue");
   public static final Yf aQk = new Yf(18, 15066419, "yellow");
   public static final Yf aQl = new Yf(19, 8375321, "lime");
   public static final Yf aQm = new Yf(20, 15892389, "pink");
   public static final Yf aQn = new Yf(21, 5000268, "gray");
   public static final Yf aQo = new Yf(22, 10066329, "light_gray");
   public static final Yf aQp = new Yf(23, 5013401, "cyan");
   public static final Yf aQq = new Yf(24, 8339378, "purple");
   public static final Yf aQr = new Yf(25, 3361970, "blue");
   public static final Yf aQs = new Yf(26, 6704179, "brown");
   public static final Yf aQt = new Yf(27, 6717235, "green");
   public static final Yf aQu = new Yf(28, 10040115, "red");
   public static final Yf aQv = new Yf(29, 1644825, "black");
   public static final Yf aQw = new Yf(30, 16445005, "gold");
   public static final Yf aQx = new Yf(31, 6085589, "diamond");
   public static final Yf aQy = new Yf(32, 4882687, "lapis");
   public static final Yf aQz = new Yf(33, 55610, "emerald");
   public static final Yf aQA = new Yf(34, 8476209, "podzol");
   public static final Yf aQB = new Yf(35, 7340544, "netherrack");
   public static final Yf aQC = new Yf(36, 13742497, "white_terracotta");
   public static final Yf aQD = new Yf(37, 10441252, "orange_terracotta");
   public static final Yf aQE = new Yf(38, 9787244, "magenta_terracotta");
   public static final Yf aQF = new Yf(39, 7367818, "light_blue_terracotta");
   public static final Yf aQG = new Yf(40, 12223780, "yellow_terracotta");
   public static final Yf aQH = new Yf(41, 6780213, "lime_terracotta");
   public static final Yf aQI = new Yf(42, 10505550, "pink_terracotta");
   public static final Yf aQJ = new Yf(43, 3746083, "gray_terracotta");
   public static final Yf aQK = new Yf(44, 8874850, "light_gray_terracotta");
   public static final Yf aQL = new Yf(45, 5725276, "cyan_terracotta");
   public static final Yf aQM = new Yf(46, 8014168, "purple_terracotta");
   public static final Yf aQN = new Yf(47, 4996700, "blue_terracotta");
   public static final Yf aQO = new Yf(48, 4993571, "brown_terracotta");
   public static final Yf aQP = new Yf(49, 5001770, "green_terracotta");
   public static final Yf aQQ = new Yf(50, 9321518, "red_terracotta");
   public static final Yf aQR = new Yf(51, 2430480, "black_terracotta");
   public static final Yf aQS = new Yf(52, 12398641, "crimson_nylium");
   public static final Yf aQT = new Yf(53, 9715553, "crimson_stem");
   public static final Yf aQU = new Yf(54, 6035741, "crimson_hyphae");
   public static final Yf aQV = new Yf(55, 1474182, "warped_nylium");
   public static final Yf aQW = new Yf(56, 3837580, "warped_stem");
   public static final Yf aQX = new Yf(57, 5647422, "warped_hyphae");
   public static final Yf aQY = new Yf(58, 1356933, "warped_wart_block");
   public static final Yf aQZ = new Yf(59, 6579300, "deepslate");
   public static final Yf aRa = new Yf(60, 14200723, "raw_iron");
   public static final Yf aRb = new Yf(61, 8365974, "glow_lichen");
   public final int aRc;
   public final int id;
   public final String name;

   private Yf(int var1, int var2, String var3) {
      this.id = var1;
      this.aRc = var2;
      this.name = var3;
      aPR.add(var1, this);
   }

   @Override
   public String toString() {
      return this.name;
   }
}
