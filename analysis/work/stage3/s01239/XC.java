package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class XC {
   public static final Map<String, Integer> aOh = new HashMap<>();
   public static final Map<Integer, Integer> aOi = new HashMap<>();
   public static final Map<Integer, Integer> aOj = new HashMap<>();

   private static void r(String var0, int var1) {
      d(var0, var1, -1);
   }

   private static void d(String var0, int var1, int var2) {
      aOh.put(var0, var2);
      aOi.put(var2, var1);
      aOj.put(var1, var2);
   }

   public static int eI(String var0) {
      Integer var1 = aOh.get(var0);
      return var1 == null ? -1 : var1;
   }

   public static int dR(int var0) {
      Integer var1 = aOi.get(var0);
      return var1 == null ? -1 : var1;
   }

   public static int dS(int var0) {
      Integer var1 = aOj.get(var0);
      return var1 == null ? -1 : var1;
   }

   static {
      d("key.keyboard.unknown", -1, 0);
      d("key.mouse.left", -100, -100);
      d("key.mouse.right", -99, -99);
      d("key.mouse.middle", -98, -98);
      d("key.mouse.4", -97, -97);
      d("key.mouse.5", -96, -96);
      d("key.mouse.6", -95, -95);
      d("key.mouse.7", -94, -94);
      d("key.mouse.8", -93, -93);
      d("key.keyboard.0", 48, 11);
      d("key.keyboard.1", 49, 2);
      d("key.keyboard.2", 50, 3);
      d("key.keyboard.3", 51, 4);
      d("key.keyboard.4", 52, 5);
      d("key.keyboard.5", 53, 6);
      d("key.keyboard.6", 54, 7);
      d("key.keyboard.7", 55, 8);
      d("key.keyboard.8", 56, 9);
      d("key.keyboard.9", 57, 10);
      d("key.keyboard.a", 65, 30);
      d("key.keyboard.b", 66, 48);
      d("key.keyboard.c", 67, 46);
      d("key.keyboard.d", 68, 32);
      d("key.keyboard.e", 69, 18);
      d("key.keyboard.f", 70, 33);
      d("key.keyboard.g", 71, 34);
      d("key.keyboard.h", 72, 35);
      d("key.keyboard.i", 73, 23);
      d("key.keyboard.j", 74, 36);
      d("key.keyboard.k", 75, 37);
      d("key.keyboard.l", 76, 38);
      d("key.keyboard.m", 77, 50);
      d("key.keyboard.n", 78, 49);
      d("key.keyboard.o", 79, 24);
      d("key.keyboard.p", 80, 25);
      d("key.keyboard.q", 81, 16);
      d("key.keyboard.r", 82, 19);
      d("key.keyboard.s", 83, 31);
      d("key.keyboard.t", 84, 20);
      d("key.keyboard.u", 85, 22);
      d("key.keyboard.v", 86, 47);
      d("key.keyboard.w", 87, 17);
      d("key.keyboard.x", 88, 45);
      d("key.keyboard.y", 89, 21);
      d("key.keyboard.z", 90, 44);
      d("key.keyboard.f1", 290, 59);
      d("key.keyboard.f2", 291, 60);
      d("key.keyboard.f3", 292, 61);
      d("key.keyboard.f4", 293, 62);
      d("key.keyboard.f5", 294, 63);
      d("key.keyboard.f6", 295, 64);
      d("key.keyboard.f7", 296, 65);
      d("key.keyboard.f8", 297, 66);
      d("key.keyboard.f9", 298, 67);
      d("key.keyboard.f10", 299, 68);
      d("key.keyboard.f11", 300, 87);
      d("key.keyboard.f12", 301, 88);
      d("key.keyboard.f13", 302, 100);
      d("key.keyboard.f14", 303, 101);
      d("key.keyboard.f15", 304, 102);
      d("key.keyboard.f16", 305, 103);
      d("key.keyboard.f17", 306, 104);
      d("key.keyboard.f18", 307, 105);
      d("key.keyboard.f19", 308, 113);
      r("key.keyboard.f20", 309);
      r("key.keyboard.f21", 310);
      r("key.keyboard.f22", 311);
      r("key.keyboard.f23", 312);
      r("key.keyboard.f24", 313);
      r("key.keyboard.f25", 314);
      d("key.keyboard.num.lock", 282, 69);
      d("key.keyboard.keypad.0", 320, 82);
      d("key.keyboard.keypad.1", 321, 79);
      d("key.keyboard.keypad.2", 322, 80);
      d("key.keyboard.keypad.3", 323, 81);
      d("key.keyboard.keypad.4", 324, 75);
      d("key.keyboard.keypad.5", 325, 76);
      d("key.keyboard.keypad.6", 326, 77);
      d("key.keyboard.keypad.7", 327, 71);
      d("key.keyboard.keypad.8", 328, 72);
      d("key.keyboard.keypad.9", 329, 73);
      d("key.keyboard.keypad.add", 334, 78);
      d("key.keyboard.keypad.decimal", 330, 83);
      d("key.keyboard.keypad.enter", 335, 156);
      d("key.keyboard.keypad.equal", 336, 141);
      d("key.keyboard.keypad.multiply", 332, 55);
      d("key.keyboard.keypad.divide", 331, 181);
      d("key.keyboard.keypad.subtract", 333, 74);
      d("key.keyboard.down", 264, 208);
      d("key.keyboard.left", 263, 203);
      d("key.keyboard.right", 262, 205);
      d("key.keyboard.up", 265, 200);
      d("key.keyboard.apostrophe", 39, 40);
      d("key.keyboard.backslash", 92, 43);
      d("key.keyboard.comma", 44, 51);
      d("key.keyboard.equal", 61, 13);
      d("key.keyboard.grave.accent", 96, 41);
      d("key.keyboard.left.bracket", 91, 26);
      d("key.keyboard.minus", 45, 12);
      d("key.keyboard.period", 46, 52);
      d("key.keyboard.right.bracket", 93, 27);
      d("key.keyboard.semicolon", 59, 39);
      d("key.keyboard.slash", 47, 53);
      d("key.keyboard.space", 32, 57);
      d("key.keyboard.tab", 258, 15);
      d("key.keyboard.left.alt", 342, 56);
      d("key.keyboard.left.control", 341, 29);
      d("key.keyboard.left.shift", 340, 42);
      d("key.keyboard.left.win", 343, 219);
      d("key.keyboard.right.alt", 346, 184);
      d("key.keyboard.right.control", 345, 157);
      d("key.keyboard.right.shift", 344, 54);
      d("key.keyboard.right.win", 347, 220);
      d("key.keyboard.enter", 257, 28);
      d("key.keyboard.escape", 256, 1);
      d("key.keyboard.backspace", 259, 14);
      d("key.keyboard.delete", 261, 211);
      d("key.keyboard.end", 269, 207);
      d("key.keyboard.home", 268, 199);
      d("key.keyboard.insert", 260, 210);
      d("key.keyboard.page.down", 267, 209);
      d("key.keyboard.page.up", 266, 201);
      d("key.keyboard.caps.lock", 280, 58);
      r("key.keyboard.pause", 284);
      d("key.keyboard.scroll.lock", 281, 70);
      r("key.keyboard.menu", 348);
      r("key.keyboard.print.screen", 283);
      r("key.keyboard.world.1", 161);
      r("key.keyboard.world.2", 162);
   }
}
