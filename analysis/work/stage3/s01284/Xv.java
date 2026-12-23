package net.badlion.a;
import mc.*;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.HashMap;

public abstract class Xv {
   public static final BiMap<Xv.a, Integer> aOe = HashBiMap.create();
   public static final BiMap<Xv.a, Integer> aOf = HashBiMap.create();
   public static final BiMap<Xv.a, Xv.a> aOg = HashBiMap.create();
   @aBP
   public static final HashMap<String, String> KEYNAME_TO_KEYCHAR = new HashMap<>();

   public abstract int j(Xv.a var1);

   public abstract Xv.a dL(int var1);

   public abstract boolean k(Xv.a var1);

   public abstract String getClipboard();

   public abstract void eH(String var1);

   public abstract boolean l(Xv.a var1);

   public abstract boolean m(Xv.a var1);

   public abstract boolean n(Xv.a var1);

   public abstract boolean dM(int var1);

   public abstract int dN(int var1);

   static {
      KEYNAME_TO_KEYCHAR.put("UNKNOWN", "Unknown");
      KEYNAME_TO_KEYCHAR.put("ESCAPE", "Esc");
      KEYNAME_TO_KEYCHAR.put("1", "1");
      KEYNAME_TO_KEYCHAR.put("2", "2");
      KEYNAME_TO_KEYCHAR.put("3", "3");
      KEYNAME_TO_KEYCHAR.put("4", "4");
      KEYNAME_TO_KEYCHAR.put("5", "5");
      KEYNAME_TO_KEYCHAR.put("6", "6");
      KEYNAME_TO_KEYCHAR.put("7", "7");
      KEYNAME_TO_KEYCHAR.put("8", "8");
      KEYNAME_TO_KEYCHAR.put("9", "9");
      KEYNAME_TO_KEYCHAR.put("0", "0");
      KEYNAME_TO_KEYCHAR.put("MINUS", "-");
      KEYNAME_TO_KEYCHAR.put("EQUALS", "=");
      KEYNAME_TO_KEYCHAR.put("BACK", "Back");
      KEYNAME_TO_KEYCHAR.put("TAB", "Tab");
      KEYNAME_TO_KEYCHAR.put("Q", "Q");
      KEYNAME_TO_KEYCHAR.put("W", "W");
      KEYNAME_TO_KEYCHAR.put("E", "E");
      KEYNAME_TO_KEYCHAR.put("R", "R");
      KEYNAME_TO_KEYCHAR.put("T", "T");
      KEYNAME_TO_KEYCHAR.put("Y", "Y");
      KEYNAME_TO_KEYCHAR.put("U", "U");
      KEYNAME_TO_KEYCHAR.put("I", "I");
      KEYNAME_TO_KEYCHAR.put("O", "O");
      KEYNAME_TO_KEYCHAR.put("P", "P");
      KEYNAME_TO_KEYCHAR.put("LBRACKET", "[");
      KEYNAME_TO_KEYCHAR.put("RBRACKET", "]");
      KEYNAME_TO_KEYCHAR.put("RETURN", "Return");
      KEYNAME_TO_KEYCHAR.put("LCONTROL", "L Control");
      KEYNAME_TO_KEYCHAR.put("A", "A");
      KEYNAME_TO_KEYCHAR.put("S", "S");
      KEYNAME_TO_KEYCHAR.put("D", "D");
      KEYNAME_TO_KEYCHAR.put("F", "F");
      KEYNAME_TO_KEYCHAR.put("G", "G");
      KEYNAME_TO_KEYCHAR.put("H", "H");
      KEYNAME_TO_KEYCHAR.put("J", "J");
      KEYNAME_TO_KEYCHAR.put("K", "K");
      KEYNAME_TO_KEYCHAR.put("L", "L");
      KEYNAME_TO_KEYCHAR.put("SEMICOLON", ";");
      KEYNAME_TO_KEYCHAR.put("APOSTROPHE", "'");
      KEYNAME_TO_KEYCHAR.put("GRAVE", "`");
      KEYNAME_TO_KEYCHAR.put("LSHIFT", "L Shift");
      KEYNAME_TO_KEYCHAR.put("BACKSLASH", "\\");
      KEYNAME_TO_KEYCHAR.put("Z", "Z");
      KEYNAME_TO_KEYCHAR.put("X", "X");
      KEYNAME_TO_KEYCHAR.put("C", "C");
      KEYNAME_TO_KEYCHAR.put("V", "V");
      KEYNAME_TO_KEYCHAR.put("B", "B");
      KEYNAME_TO_KEYCHAR.put("N", "N");
      KEYNAME_TO_KEYCHAR.put("M", "M");
      KEYNAME_TO_KEYCHAR.put("COMMA", ",");
      KEYNAME_TO_KEYCHAR.put("PERIOD", ".");
      KEYNAME_TO_KEYCHAR.put("SLASH", "/");
      KEYNAME_TO_KEYCHAR.put("RSHIFT", "R Shift");
      KEYNAME_TO_KEYCHAR.put("MULTIPLY", "Num *");
      KEYNAME_TO_KEYCHAR.put("LMENU", "L Menu");
      KEYNAME_TO_KEYCHAR.put("SPACE", "Space");
      KEYNAME_TO_KEYCHAR.put("CAPS_LOCK", "Caps");
      KEYNAME_TO_KEYCHAR.put("CAPITAL", "Caps");
      KEYNAME_TO_KEYCHAR.put("F1", "F1");
      KEYNAME_TO_KEYCHAR.put("F2", "F2");
      KEYNAME_TO_KEYCHAR.put("F3", "F3");
      KEYNAME_TO_KEYCHAR.put("F4", "F4");
      KEYNAME_TO_KEYCHAR.put("F5", "F5");
      KEYNAME_TO_KEYCHAR.put("F6", "F6");
      KEYNAME_TO_KEYCHAR.put("F7", "F7");
      KEYNAME_TO_KEYCHAR.put("F8", "F8");
      KEYNAME_TO_KEYCHAR.put("F9", "F9");
      KEYNAME_TO_KEYCHAR.put("F10", "F10");
      KEYNAME_TO_KEYCHAR.put("NUMLOCK", "Num Lock");
      KEYNAME_TO_KEYCHAR.put("SCROLL", "Scroll Lock");
      KEYNAME_TO_KEYCHAR.put("NUMPAD7", "Num 7");
      KEYNAME_TO_KEYCHAR.put("NUMPAD8", "Num 8");
      KEYNAME_TO_KEYCHAR.put("NUMPAD9", "Num 9");
      KEYNAME_TO_KEYCHAR.put("SUBTRACT", "Num -");
      KEYNAME_TO_KEYCHAR.put("NUMPAD4", "Num 4");
      KEYNAME_TO_KEYCHAR.put("NUMPAD5", "Num 5");
      KEYNAME_TO_KEYCHAR.put("NUMPAD6", "Num 6");
      KEYNAME_TO_KEYCHAR.put("ADD", "Num +");
      KEYNAME_TO_KEYCHAR.put("NUMPAD1", "Num 1");
      KEYNAME_TO_KEYCHAR.put("NUMPAD2", "Num 2");
      KEYNAME_TO_KEYCHAR.put("NUMPAD3", "Num 3");
      KEYNAME_TO_KEYCHAR.put("NUMPAD0", "Num 0");
      KEYNAME_TO_KEYCHAR.put("DECIMAL", "Num .");
      KEYNAME_TO_KEYCHAR.put("F11", "F11");
      KEYNAME_TO_KEYCHAR.put("F12", "F12");
      KEYNAME_TO_KEYCHAR.put("F13", "F13");
      KEYNAME_TO_KEYCHAR.put("F14", "F14");
      KEYNAME_TO_KEYCHAR.put("F15", "F15");
      KEYNAME_TO_KEYCHAR.put("F16", "F16");
      KEYNAME_TO_KEYCHAR.put("F17", "F17");
      KEYNAME_TO_KEYCHAR.put("F18", "F18");
      KEYNAME_TO_KEYCHAR.put("KANA", "Kana");
      KEYNAME_TO_KEYCHAR.put("F19", "F19");
      KEYNAME_TO_KEYCHAR.put("CONVERT", "Convert");
      KEYNAME_TO_KEYCHAR.put("NOCONVERT", "No Convert");
      KEYNAME_TO_KEYCHAR.put("YEN", "Yen");
      KEYNAME_TO_KEYCHAR.put("NUMPADEQUALS", "Num =");
      KEYNAME_TO_KEYCHAR.put("CIRCUMFLEX", "Circumflex");
      KEYNAME_TO_KEYCHAR.put("AT", "@");
      KEYNAME_TO_KEYCHAR.put("COLON", ":");
      KEYNAME_TO_KEYCHAR.put("UNDERLINE", "_");
      KEYNAME_TO_KEYCHAR.put("KANJI", "Kanji");
      KEYNAME_TO_KEYCHAR.put("STOP", "Stop");
      KEYNAME_TO_KEYCHAR.put("AX", "AX");
      KEYNAME_TO_KEYCHAR.put("UNLABELED", "Unlabeled");
      KEYNAME_TO_KEYCHAR.put("NUMPADENTER", "Num Enter");
      KEYNAME_TO_KEYCHAR.put("RCONTROL", "R Control");
      KEYNAME_TO_KEYCHAR.put("SECTION", "Section");
      KEYNAME_TO_KEYCHAR.put("NUMPADCOMMA", "Num ,");
      KEYNAME_TO_KEYCHAR.put("DIVIDE", "Num /");
      KEYNAME_TO_KEYCHAR.put("PRINT_SCREEN", "Print Screen");
      KEYNAME_TO_KEYCHAR.put("RMENU", "R Menu");
      KEYNAME_TO_KEYCHAR.put("FUNCTION", "Function");
      KEYNAME_TO_KEYCHAR.put("PAUSE", "Pause");
      KEYNAME_TO_KEYCHAR.put("HOME", "Home");
      KEYNAME_TO_KEYCHAR.put("UP", "Up");
      KEYNAME_TO_KEYCHAR.put("LEFT", "Left");
      KEYNAME_TO_KEYCHAR.put("RIGHT", "Right");
      KEYNAME_TO_KEYCHAR.put("END", "End");
      KEYNAME_TO_KEYCHAR.put("DOWN", "Down");
      KEYNAME_TO_KEYCHAR.put("INSERT", "Insert");
      KEYNAME_TO_KEYCHAR.put("DELETE", "Del");
      KEYNAME_TO_KEYCHAR.put("CLEAR", "Clear");
      KEYNAME_TO_KEYCHAR.put("LWIN", "L Win");
      KEYNAME_TO_KEYCHAR.put("RWIN", "R Win");
      KEYNAME_TO_KEYCHAR.put("APPS", "Apps");
      KEYNAME_TO_KEYCHAR.put("POWER", "Power");
      KEYNAME_TO_KEYCHAR.put("SLEEP", "Sleep");
      KEYNAME_TO_KEYCHAR.put("PAGE_UP", "Page Up");
      KEYNAME_TO_KEYCHAR.put("PAGE_DOWN", "Page Down");
      KEYNAME_TO_KEYCHAR.put("MOUSE LEFT", "Mouse Left");
      KEYNAME_TO_KEYCHAR.put("MOUSE RIGHT", "Mouse Right");
      KEYNAME_TO_KEYCHAR.put("MOUSE MIDDLE", "Mouse Middle");
      KEYNAME_TO_KEYCHAR.put("MOUSE 4", "Mouse 4");
      KEYNAME_TO_KEYCHAR.put("MOUSE 5", "Mouse 5");
      KEYNAME_TO_KEYCHAR.put("MOUSE 6", "Mouse 6");
      KEYNAME_TO_KEYCHAR.put("MOUSE 7", "Mouse 7");
      KEYNAME_TO_KEYCHAR.put("MOUSE 8", "Mouse 8");
      KEYNAME_TO_KEYCHAR.put("unknown", "UNKNOWN");
      KEYNAME_TO_KEYCHAR.put("a", "a");
      KEYNAME_TO_KEYCHAR.put("b", "b");
      KEYNAME_TO_KEYCHAR.put("c", "c");
      KEYNAME_TO_KEYCHAR.put("d", "d");
      KEYNAME_TO_KEYCHAR.put("e", "e");
      KEYNAME_TO_KEYCHAR.put("f", "f");
      KEYNAME_TO_KEYCHAR.put("g", "g");
      KEYNAME_TO_KEYCHAR.put("h", "h");
      KEYNAME_TO_KEYCHAR.put("i", "i");
      KEYNAME_TO_KEYCHAR.put("j", "j");
      KEYNAME_TO_KEYCHAR.put("k", "k");
      KEYNAME_TO_KEYCHAR.put("l", "l");
      KEYNAME_TO_KEYCHAR.put("m", "m");
      KEYNAME_TO_KEYCHAR.put("n", "n");
      KEYNAME_TO_KEYCHAR.put("o", "o");
      KEYNAME_TO_KEYCHAR.put("p", "p");
      KEYNAME_TO_KEYCHAR.put("q", "q");
      KEYNAME_TO_KEYCHAR.put("r", "r");
      KEYNAME_TO_KEYCHAR.put("s", "s");
      KEYNAME_TO_KEYCHAR.put("t", "t");
      KEYNAME_TO_KEYCHAR.put("u", "u");
      KEYNAME_TO_KEYCHAR.put("v", "v");
      KEYNAME_TO_KEYCHAR.put("w", "w");
      KEYNAME_TO_KEYCHAR.put("x", "x");
      KEYNAME_TO_KEYCHAR.put("y", "y");
      KEYNAME_TO_KEYCHAR.put("z", "z");
      KEYNAME_TO_KEYCHAR.put("f1", "F1");
      KEYNAME_TO_KEYCHAR.put("f2", "F2");
      KEYNAME_TO_KEYCHAR.put("f3", "F3");
      KEYNAME_TO_KEYCHAR.put("f4", "F4");
      KEYNAME_TO_KEYCHAR.put("f5", "F5");
      KEYNAME_TO_KEYCHAR.put("f6", "F6");
      KEYNAME_TO_KEYCHAR.put("f7", "F7");
      KEYNAME_TO_KEYCHAR.put("f8", "F8");
      KEYNAME_TO_KEYCHAR.put("f9", "F9");
      KEYNAME_TO_KEYCHAR.put("f10", "F10");
      KEYNAME_TO_KEYCHAR.put("f11", "F11");
      KEYNAME_TO_KEYCHAR.put("f12", "F12");
      KEYNAME_TO_KEYCHAR.put("f13", "F13");
      KEYNAME_TO_KEYCHAR.put("f14", "F14");
      KEYNAME_TO_KEYCHAR.put("f15", "F15");
      KEYNAME_TO_KEYCHAR.put("f16", "F16");
      KEYNAME_TO_KEYCHAR.put("f17", "F17");
      KEYNAME_TO_KEYCHAR.put("f18", "F18");
      KEYNAME_TO_KEYCHAR.put("f19", "F19");
      KEYNAME_TO_KEYCHAR.put("f20", "F20");
      KEYNAME_TO_KEYCHAR.put("f21", "F21");
      KEYNAME_TO_KEYCHAR.put("f22", "F22");
      KEYNAME_TO_KEYCHAR.put("f23", "F23");
      KEYNAME_TO_KEYCHAR.put("f24", "F24");
      KEYNAME_TO_KEYCHAR.put("f25", "F25");
      KEYNAME_TO_KEYCHAR.put("keypad.0", "Num 0");
      KEYNAME_TO_KEYCHAR.put("keypad.1", "Num 1");
      KEYNAME_TO_KEYCHAR.put("keypad.2", "Num 2");
      KEYNAME_TO_KEYCHAR.put("keypad.3", "Num 3");
      KEYNAME_TO_KEYCHAR.put("keypad.4", "Num 4");
      KEYNAME_TO_KEYCHAR.put("keypad.5", "Num 5");
      KEYNAME_TO_KEYCHAR.put("keypad.6", "Num 6");
      KEYNAME_TO_KEYCHAR.put("keypad.7", "Num 7");
      KEYNAME_TO_KEYCHAR.put("keypad.8", "Num 8");
      KEYNAME_TO_KEYCHAR.put("keypad.9", "Num 9");
      KEYNAME_TO_KEYCHAR.put("keypad.add", "Num +");
      KEYNAME_TO_KEYCHAR.put("keypad.decimal", "Num .");
      KEYNAME_TO_KEYCHAR.put("keypad.enter", "Num Enter");
      KEYNAME_TO_KEYCHAR.put("keypad.equal", "Num =");
      KEYNAME_TO_KEYCHAR.put("keypad.multiply", "Num *");
      KEYNAME_TO_KEYCHAR.put("keypad.divide", "Num /");
      KEYNAME_TO_KEYCHAR.put("keypad.subtract", "Num -");
      KEYNAME_TO_KEYCHAR.put("down", "Down");
      KEYNAME_TO_KEYCHAR.put("left", "Left");
      KEYNAME_TO_KEYCHAR.put("right", "Right");
      KEYNAME_TO_KEYCHAR.put("up", "Up");
      KEYNAME_TO_KEYCHAR.put("apostrophe", "'");
      KEYNAME_TO_KEYCHAR.put("backslash", "\\");
      KEYNAME_TO_KEYCHAR.put("comma", ",");
      KEYNAME_TO_KEYCHAR.put("equal", "=");
      KEYNAME_TO_KEYCHAR.put("grave.accent", "`");
      KEYNAME_TO_KEYCHAR.put("left.bracket", "[");
      KEYNAME_TO_KEYCHAR.put("minus", "-");
      KEYNAME_TO_KEYCHAR.put("period", ".");
      KEYNAME_TO_KEYCHAR.put("right.bracket", "]");
      KEYNAME_TO_KEYCHAR.put("semicolon", ";");
      KEYNAME_TO_KEYCHAR.put("slash", "/");
      KEYNAME_TO_KEYCHAR.put("space", "Space");
      KEYNAME_TO_KEYCHAR.put("tab", "Tab");
      KEYNAME_TO_KEYCHAR.put("left.alt", "L Alt");
      KEYNAME_TO_KEYCHAR.put("left.control", "L Control");
      KEYNAME_TO_KEYCHAR.put("left.shift", "L Shift");
      KEYNAME_TO_KEYCHAR.put("left.win", "L Win");
      KEYNAME_TO_KEYCHAR.put("right.alt", "R Alt");
      KEYNAME_TO_KEYCHAR.put("right.control", "R Control");
      KEYNAME_TO_KEYCHAR.put("right.shift", "R Shift");
      KEYNAME_TO_KEYCHAR.put("right.win", "R Win");
      KEYNAME_TO_KEYCHAR.put("enter", "Enter");
      KEYNAME_TO_KEYCHAR.put("escape", "Esc");
      KEYNAME_TO_KEYCHAR.put("backspace", "Backspace");
      KEYNAME_TO_KEYCHAR.put("delete", "Del");
      KEYNAME_TO_KEYCHAR.put("end", "End");
      KEYNAME_TO_KEYCHAR.put("home", "Home");
      KEYNAME_TO_KEYCHAR.put("insert", "Insert");
      KEYNAME_TO_KEYCHAR.put("page.down", "Page Down");
      KEYNAME_TO_KEYCHAR.put("page.up", "Page Up");
      KEYNAME_TO_KEYCHAR.put("caps.lock", "Caps");
      KEYNAME_TO_KEYCHAR.put("pause", "Pause");
      KEYNAME_TO_KEYCHAR.put("scroll.lock", "Scroll Lock");
      KEYNAME_TO_KEYCHAR.put("menu", "Menu");
      KEYNAME_TO_KEYCHAR.put("print.screen", "Print Screen");
      KEYNAME_TO_KEYCHAR.put("world.1", "World 1");
      KEYNAME_TO_KEYCHAR.put("world.2", "World 2");
      KEYNAME_TO_KEYCHAR.put("mouse.left", "MOUSE LEFT");
      KEYNAME_TO_KEYCHAR.put("mouse.right", "MOUSE RIGHT");
      KEYNAME_TO_KEYCHAR.put("mouse.middle", "MOUSE MIDDLE");
      KEYNAME_TO_KEYCHAR.put("mouse.4", "MOUSE 4");
      KEYNAME_TO_KEYCHAR.put("mouse.5", "MOUSE 5");
      KEYNAME_TO_KEYCHAR.put("mouse.6", "MOUSE 6");
      KEYNAME_TO_KEYCHAR.put("mouse.7", "MOUSE 7");
      KEYNAME_TO_KEYCHAR.put("mouse.8", "MOUSE 8");
      aOe.put(Xv.a.KEY_UNKNOWN, 0);
      aOe.put(Xv.a.KEY_ESCAPE, 1);
      aOe.put(Xv.a.KEY_1, 2);
      aOe.put(Xv.a.KEY_2, 3);
      aOe.put(Xv.a.KEY_3, 4);
      aOe.put(Xv.a.KEY_4, 5);
      aOe.put(Xv.a.KEY_5, 6);
      aOe.put(Xv.a.KEY_6, 7);
      aOe.put(Xv.a.KEY_7, 8);
      aOe.put(Xv.a.KEY_8, 9);
      aOe.put(Xv.a.KEY_9, 10);
      aOe.put(Xv.a.KEY_0, 11);
      aOe.put(Xv.a.KEY_MINUS, 12);
      aOe.put(Xv.a.KEY_EQUALS, 13);
      aOe.put(Xv.a.KEY_BACK, 14);
      aOe.put(Xv.a.KEY_TAB, 15);
      aOe.put(Xv.a.KEY_Q, 16);
      aOe.put(Xv.a.KEY_W, 17);
      aOe.put(Xv.a.KEY_E, 18);
      aOe.put(Xv.a.KEY_R, 19);
      aOe.put(Xv.a.KEY_T, 20);
      aOe.put(Xv.a.KEY_Y, 21);
      aOe.put(Xv.a.KEY_U, 22);
      aOe.put(Xv.a.KEY_I, 23);
      aOe.put(Xv.a.KEY_O, 24);
      aOe.put(Xv.a.KEY_P, 25);
      aOe.put(Xv.a.KEY_LBRACKET, 26);
      aOe.put(Xv.a.KEY_RBRACKET, 27);
      aOe.put(Xv.a.KEY_RETURN, 28);
      aOe.put(Xv.a.KEY_LCONTROL, 29);
      aOe.put(Xv.a.KEY_A, 30);
      aOe.put(Xv.a.KEY_S, 31);
      aOe.put(Xv.a.KEY_D, 32);
      aOe.put(Xv.a.KEY_F, 33);
      aOe.put(Xv.a.KEY_G, 34);
      aOe.put(Xv.a.KEY_H, 35);
      aOe.put(Xv.a.KEY_J, 36);
      aOe.put(Xv.a.KEY_K, 37);
      aOe.put(Xv.a.KEY_L, 38);
      aOe.put(Xv.a.KEY_SEMICOLON, 39);
      aOe.put(Xv.a.KEY_APOSTROPHE, 40);
      aOe.put(Xv.a.KEY_GRAVE, 41);
      aOe.put(Xv.a.KEY_LSHIFT, 42);
      aOe.put(Xv.a.KEY_BACKSLASH, 43);
      aOe.put(Xv.a.KEY_Z, 44);
      aOe.put(Xv.a.KEY_X, 45);
      aOe.put(Xv.a.KEY_C, 46);
      aOe.put(Xv.a.KEY_V, 47);
      aOe.put(Xv.a.KEY_B, 48);
      aOe.put(Xv.a.KEY_N, 49);
      aOe.put(Xv.a.KEY_M, 50);
      aOe.put(Xv.a.KEY_COMMA, 51);
      aOe.put(Xv.a.KEY_PERIOD, 52);
      aOe.put(Xv.a.KEY_SLASH, 53);
      aOe.put(Xv.a.KEY_RSHIFT, 54);
      aOe.put(Xv.a.KEY_MULTIPLY, 55);
      aOe.put(Xv.a.KEY_LMENU, 56);
      aOe.put(Xv.a.KEY_SPACE, 57);
      aOe.put(Xv.a.KEY_CAPS_LOCK, 58);
      aOe.put(Xv.a.KEY_F1, 59);
      aOe.put(Xv.a.KEY_F2, 60);
      aOe.put(Xv.a.KEY_F3, 61);
      aOe.put(Xv.a.KEY_F4, 62);
      aOe.put(Xv.a.KEY_F5, 63);
      aOe.put(Xv.a.KEY_F6, 64);
      aOe.put(Xv.a.KEY_F7, 65);
      aOe.put(Xv.a.KEY_F8, 66);
      aOe.put(Xv.a.KEY_F9, 67);
      aOe.put(Xv.a.KEY_F10, 68);
      aOe.put(Xv.a.KEY_NUM_LOCK, 69);
      aOe.put(Xv.a.KEY_SCROLL_LOCK, 70);
      aOe.put(Xv.a.KEY_NUMPAD7, 71);
      aOe.put(Xv.a.KEY_NUMPAD8, 72);
      aOe.put(Xv.a.KEY_NUMPAD9, 73);
      aOe.put(Xv.a.KEY_SUBTRACT, 74);
      aOe.put(Xv.a.KEY_NUMPAD4, 75);
      aOe.put(Xv.a.KEY_NUMPAD5, 76);
      aOe.put(Xv.a.KEY_NUMPAD6, 77);
      aOe.put(Xv.a.KEY_ADD, 78);
      aOe.put(Xv.a.KEY_NUMPAD1, 79);
      aOe.put(Xv.a.KEY_NUMPAD2, 80);
      aOe.put(Xv.a.KEY_NUMPAD3, 81);
      aOe.put(Xv.a.KEY_NUMPAD0, 82);
      aOe.put(Xv.a.KEY_DECIMAL, 83);
      aOe.put(Xv.a.KEY_F11, 87);
      aOe.put(Xv.a.KEY_F12, 88);
      aOe.put(Xv.a.KEY_F13, 100);
      aOe.put(Xv.a.KEY_F14, 101);
      aOe.put(Xv.a.KEY_F15, 102);
      aOe.put(Xv.a.KEY_F16, 103);
      aOe.put(Xv.a.KEY_F17, 104);
      aOe.put(Xv.a.KEY_F18, 105);
      aOe.put(Xv.a.KEY_KANA, 112);
      aOe.put(Xv.a.KEY_F19, 113);
      aOe.put(Xv.a.KEY_CONVERT, 121);
      aOe.put(Xv.a.KEY_NOCONVERT, 123);
      aOe.put(Xv.a.KEY_YEN, 125);
      aOe.put(Xv.a.KEY_NUMPADEQUALS, 141);
      aOe.put(Xv.a.KEY_CIRCUMFLEX, 144);
      aOe.put(Xv.a.KEY_AT, 145);
      aOe.put(Xv.a.KEY_COLON, 146);
      aOe.put(Xv.a.KEY_UNDERLINE, 147);
      aOe.put(Xv.a.KEY_KANJI, 148);
      aOe.put(Xv.a.KEY_STOP, 149);
      aOe.put(Xv.a.KEY_AX, 150);
      aOe.put(Xv.a.KEY_UNLABELED, 151);
      aOe.put(Xv.a.KEY_NUMPADENTER, 156);
      aOe.put(Xv.a.KEY_RCONTROL, 157);
      aOe.put(Xv.a.KEY_SECTION, 167);
      aOe.put(Xv.a.KEY_NUMPADCOMMA, 179);
      aOe.put(Xv.a.KEY_DIVIDE, 181);
      aOe.put(Xv.a.KEY_PRINT_SCREEN, 183);
      aOe.put(Xv.a.KEY_RMENU, 184);
      aOe.put(Xv.a.KEY_FUNCTION, 196);
      aOe.put(Xv.a.KEY_PAUSE, 197);
      aOe.put(Xv.a.KEY_HOME, 199);
      aOe.put(Xv.a.KEY_UP, 200);
      aOe.put(Xv.a.KEY_LEFT, 203);
      aOe.put(Xv.a.KEY_RIGHT, 205);
      aOe.put(Xv.a.KEY_END, 207);
      aOe.put(Xv.a.KEY_DOWN, 208);
      aOe.put(Xv.a.KEY_INSERT, 210);
      aOe.put(Xv.a.KEY_DELETE, 211);
      aOe.put(Xv.a.KEY_CLEAR, 218);
      aOe.put(Xv.a.KEY_LWIN, 219);
      aOe.put(Xv.a.KEY_RWIN, 220);
      aOe.put(Xv.a.KEY_APPS, 221);
      aOe.put(Xv.a.KEY_POWER, 222);
      aOe.put(Xv.a.KEY_SLEEP, 223);
      aOe.put(Xv.a.KEY_PAGE_UP, 201);
      aOe.put(Xv.a.KEY_PAGE_DOWN, 209);
      aOe.put(Xv.a.KEY_MOUSE_LEFT, -100);
      aOe.put(Xv.a.KEY_MOUSE_RIGHT, -99);
      aOe.put(Xv.a.KEY_MOUSE_MIDDLE, -98);
      aOe.put(Xv.a.KEY_MOUSE_4, -97);
      aOe.put(Xv.a.KEY_MOUSE_5, -96);
      aOe.put(Xv.a.KEY_MOUSE_6, -95);
      aOe.put(Xv.a.KEY_MOUSE_7, -94);
      aOe.put(Xv.a.KEY_MOUSE_8, -93);
      aOf.put(Xv.a.KEY_UNKNOWN, 0);
      aOf.put(Xv.a.KEY_SPACE, 32);
      aOf.put(Xv.a.KEY_APOSTROPHE, 39);
      aOf.put(Xv.a.KEY_COMMA, 44);
      aOf.put(Xv.a.KEY_MINUS, 45);
      aOf.put(Xv.a.KEY_PERIOD, 46);
      aOf.put(Xv.a.KEY_SLASH, 47);
      aOf.put(Xv.a.KEY_0, 48);
      aOf.put(Xv.a.KEY_1, 49);
      aOf.put(Xv.a.KEY_2, 50);
      aOf.put(Xv.a.KEY_3, 51);
      aOf.put(Xv.a.KEY_4, 52);
      aOf.put(Xv.a.KEY_5, 53);
      aOf.put(Xv.a.KEY_6, 54);
      aOf.put(Xv.a.KEY_7, 55);
      aOf.put(Xv.a.KEY_8, 56);
      aOf.put(Xv.a.KEY_9, 57);
      aOf.put(Xv.a.KEY_SEMICOLON, 59);
      aOf.put(Xv.a.KEY_EQUALS, 61);
      aOf.put(Xv.a.KEY_A, 65);
      aOf.put(Xv.a.KEY_B, 66);
      aOf.put(Xv.a.KEY_C, 67);
      aOf.put(Xv.a.KEY_D, 68);
      aOf.put(Xv.a.KEY_E, 69);
      aOf.put(Xv.a.KEY_F, 70);
      aOf.put(Xv.a.KEY_G, 71);
      aOf.put(Xv.a.KEY_H, 72);
      aOf.put(Xv.a.KEY_I, 73);
      aOf.put(Xv.a.KEY_J, 74);
      aOf.put(Xv.a.KEY_K, 75);
      aOf.put(Xv.a.KEY_L, 76);
      aOf.put(Xv.a.KEY_M, 77);
      aOf.put(Xv.a.KEY_N, 78);
      aOf.put(Xv.a.KEY_O, 79);
      aOf.put(Xv.a.KEY_P, 80);
      aOf.put(Xv.a.KEY_Q, 81);
      aOf.put(Xv.a.KEY_R, 82);
      aOf.put(Xv.a.KEY_S, 83);
      aOf.put(Xv.a.KEY_T, 84);
      aOf.put(Xv.a.KEY_U, 85);
      aOf.put(Xv.a.KEY_V, 86);
      aOf.put(Xv.a.KEY_W, 87);
      aOf.put(Xv.a.KEY_X, 88);
      aOf.put(Xv.a.KEY_Y, 89);
      aOf.put(Xv.a.KEY_Z, 90);
      aOf.put(Xv.a.KEY_LBRACKET, 91);
      aOf.put(Xv.a.KEY_BACKSLASH, 92);
      aOf.put(Xv.a.KEY_RBRACKET, 93);
      aOf.put(Xv.a.KEY_GRAVE, 96);
      aOf.put(Xv.a.KEY_ESCAPE, 256);
      aOf.put(Xv.a.KEY_RETURN, 257);
      aOf.put(Xv.a.KEY_TAB, 258);
      aOf.put(Xv.a.KEY_BACK, 259);
      aOf.put(Xv.a.KEY_INSERT, 260);
      aOf.put(Xv.a.KEY_DELETE, 261);
      aOf.put(Xv.a.KEY_RIGHT, 262);
      aOf.put(Xv.a.KEY_LEFT, 263);
      aOf.put(Xv.a.KEY_DOWN, 264);
      aOf.put(Xv.a.KEY_UP, 265);
      aOf.put(Xv.a.KEY_PAGE_UP, 266);
      aOf.put(Xv.a.KEY_PAGE_DOWN, 267);
      aOf.put(Xv.a.KEY_HOME, 268);
      aOf.put(Xv.a.KEY_END, 269);
      aOf.put(Xv.a.KEY_CAPS_LOCK, 280);
      aOf.put(Xv.a.KEY_SCROLL_LOCK, 281);
      aOf.put(Xv.a.KEY_NUM_LOCK, 282);
      aOf.put(Xv.a.KEY_PRINT_SCREEN, 283);
      aOf.put(Xv.a.KEY_PAUSE, 284);
      aOf.put(Xv.a.KEY_F1, 290);
      aOf.put(Xv.a.KEY_F2, 291);
      aOf.put(Xv.a.KEY_F3, 292);
      aOf.put(Xv.a.KEY_F4, 293);
      aOf.put(Xv.a.KEY_F5, 294);
      aOf.put(Xv.a.KEY_F6, 295);
      aOf.put(Xv.a.KEY_F7, 296);
      aOf.put(Xv.a.KEY_F8, 297);
      aOf.put(Xv.a.KEY_F9, 298);
      aOf.put(Xv.a.KEY_F10, 299);
      aOf.put(Xv.a.KEY_F11, 300);
      aOf.put(Xv.a.KEY_F12, 301);
      aOf.put(Xv.a.KEY_F13, 302);
      aOf.put(Xv.a.KEY_F14, 303);
      aOf.put(Xv.a.KEY_F15, 304);
      aOf.put(Xv.a.KEY_F16, 305);
      aOf.put(Xv.a.KEY_F17, 306);
      aOf.put(Xv.a.KEY_F18, 307);
      aOf.put(Xv.a.KEY_F19, 308);
      aOf.put(Xv.a.KEY_NUMPAD0, 320);
      aOf.put(Xv.a.KEY_NUMPAD1, 321);
      aOf.put(Xv.a.KEY_NUMPAD2, 322);
      aOf.put(Xv.a.KEY_NUMPAD3, 323);
      aOf.put(Xv.a.KEY_NUMPAD4, 324);
      aOf.put(Xv.a.KEY_NUMPAD5, 325);
      aOf.put(Xv.a.KEY_NUMPAD6, 326);
      aOf.put(Xv.a.KEY_NUMPAD7, 327);
      aOf.put(Xv.a.KEY_NUMPAD8, 328);
      aOf.put(Xv.a.KEY_NUMPAD9, 329);
      aOf.put(Xv.a.KEY_DECIMAL, 330);
      aOf.put(Xv.a.KEY_DIVIDE, 331);
      aOf.put(Xv.a.KEY_MULTIPLY, 332);
      aOf.put(Xv.a.KEY_SUBTRACT, 333);
      aOf.put(Xv.a.KEY_ADD, 334);
      aOf.put(Xv.a.KEY_NUMPADENTER, 335);
      aOf.put(Xv.a.KEY_NUMPADEQUALS, 336);
      aOf.put(Xv.a.KEY_LSHIFT, 340);
      aOf.put(Xv.a.KEY_LCONTROL, 341);
      aOf.put(Xv.a.KEY_LALT, 342);
      aOf.put(Xv.a.KEY_LMENU, 343);
      aOf.put(Xv.a.KEY_RSHIFT, 344);
      aOf.put(Xv.a.KEY_RCONTROL, 345);
      aOf.put(Xv.a.KEY_RALT, 346);
      aOf.put(Xv.a.KEY_RMENU, 347);
      aOf.put(Xv.a.KEY_MOUSE_LEFT, -100);
      aOf.put(Xv.a.KEY_MOUSE_RIGHT, -99);
      aOf.put(Xv.a.KEY_MOUSE_MIDDLE, -98);
      aOf.put(Xv.a.KEY_MOUSE_4, -97);
      aOf.put(Xv.a.KEY_MOUSE_5, -96);
      aOf.put(Xv.a.KEY_MOUSE_6, -95);
      aOf.put(Xv.a.KEY_MOUSE_7, -94);
      aOf.put(Xv.a.KEY_MOUSE_8, -93);
      aOg.put(Xv.a.KEY_LWIN, Xv.a.KEY_LMENU);
      aOg.put(Xv.a.KEY_LMENU, Xv.a.KEY_LALT);
      aOg.put(Xv.a.KEY_RMENU, Xv.a.KEY_RALT);
   }

   public static enum a {
      KEY_UNKNOWN,
      KEY_ESCAPE,
      KEY_1,
      KEY_2,
      KEY_3,
      KEY_4,
      KEY_5,
      KEY_6,
      KEY_7,
      KEY_8,
      KEY_9,
      KEY_0,
      KEY_MINUS,
      KEY_EQUALS,
      KEY_BACK,
      KEY_TAB,
      KEY_Q,
      KEY_W,
      KEY_E,
      KEY_R,
      KEY_T,
      KEY_Y,
      KEY_U,
      KEY_I,
      KEY_O,
      KEY_P,
      KEY_LBRACKET,
      KEY_RBRACKET,
      KEY_RETURN,
      KEY_LCONTROL,
      KEY_A,
      KEY_S,
      KEY_D,
      KEY_F,
      KEY_G,
      KEY_H,
      KEY_J,
      KEY_K,
      KEY_L,
      KEY_SEMICOLON,
      KEY_APOSTROPHE,
      KEY_GRAVE,
      KEY_LSHIFT,
      KEY_BACKSLASH,
      KEY_Z,
      KEY_X,
      KEY_C,
      KEY_V,
      KEY_B,
      KEY_N,
      KEY_M,
      KEY_COMMA,
      KEY_PERIOD,
      KEY_SLASH,
      KEY_RSHIFT,
      KEY_MULTIPLY,
      KEY_LALT,
      KEY_LMENU,
      KEY_SPACE,
      KEY_CAPS_LOCK,
      KEY_F1,
      KEY_F2,
      KEY_F3,
      KEY_F4,
      KEY_F5,
      KEY_F6,
      KEY_F7,
      KEY_F8,
      KEY_F9,
      KEY_F10,
      KEY_NUM_LOCK,
      KEY_SCROLL_LOCK,
      KEY_NUMPAD7,
      KEY_NUMPAD8,
      KEY_NUMPAD9,
      KEY_SUBTRACT,
      KEY_NUMPAD4,
      KEY_NUMPAD5,
      KEY_NUMPAD6,
      KEY_ADD,
      KEY_NUMPAD1,
      KEY_NUMPAD2,
      KEY_NUMPAD3,
      KEY_NUMPAD0,
      KEY_DECIMAL,
      KEY_F11,
      KEY_F12,
      KEY_F13,
      KEY_F14,
      KEY_F15,
      KEY_F16,
      KEY_F17,
      KEY_F18,
      KEY_KANA,
      KEY_F19,
      KEY_CONVERT,
      KEY_NOCONVERT,
      KEY_YEN,
      KEY_NUMPADEQUALS,
      KEY_CIRCUMFLEX,
      KEY_AT,
      KEY_COLON,
      KEY_UNDERLINE,
      KEY_KANJI,
      KEY_STOP,
      KEY_AX,
      KEY_UNLABELED,
      KEY_NUMPADENTER,
      KEY_RCONTROL,
      KEY_SECTION,
      KEY_NUMPADCOMMA,
      KEY_DIVIDE,
      KEY_PRINT_SCREEN,
      KEY_RALT,
      KEY_RMENU,
      KEY_FUNCTION,
      KEY_PAUSE,
      KEY_HOME,
      KEY_UP,
      KEY_LEFT,
      KEY_RIGHT,
      KEY_END,
      KEY_DOWN,
      KEY_INSERT,
      KEY_DELETE,
      KEY_CLEAR,
      KEY_LWIN,
      KEY_RWIN,
      KEY_APPS,
      KEY_POWER,
      KEY_SLEEP,
      KEY_PAGE_UP,
      KEY_PAGE_DOWN,
      KEY_MOUSE_LEFT,
      KEY_MOUSE_RIGHT,
      KEY_MOUSE_MIDDLE,
      KEY_MOUSE_4,
      KEY_MOUSE_5,
      KEY_MOUSE_6,
      KEY_MOUSE_7,
      KEY_MOUSE_8;
   }
}
