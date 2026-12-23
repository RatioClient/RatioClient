package net.badlion.clientcommon.cef;
import mc.*;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.WString;
import com.sun.jna.Structure.ByReference;
import com.sun.jna.platform.win32.Kernel32Util;
import com.sun.jna.platform.win32.Guid.GUID;
import com.sun.jna.platform.win32.WinBase.FILETIME;
import com.sun.jna.platform.win32.WinCrypt.DATA_BLOB;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import com.sun.jna.win32.W32APITypeMapper;
import java.io.File;

public class WinTrustChecker {
   public static String c(File var0) {
      String var1 = var0.toPath().toAbsolutePath().toString();
      if (!var0.exists()) {
         System.out.println("File not found: " + var1);
         return null;
      } else {
         Memory var2 = new Memory((var1.length() + 1L) * Native.WCHAR_SIZE);
         var2.clear();
         var2.setString(0L, var1, true);
         IntByReference var3 = new IntByReference();
         IntByReference var4 = new IntByReference();
         IntByReference var5 = new IntByReference();
         PointerByReference var6 = new PointerByReference();
         boolean var7 = WinTrustChecker.f.nE.a(1, var2, 32766, 15, 0, var3, var4, var5, var6, null, null);
         if (!var7) {
            System.out.println("Error when querying certs: " + gM());
            return null;
         } else {
            System.out.println("Cert encoding: " + var3.getValue());
            System.out.println("Cert content: " + var4.getValue());
            System.out.println("Format type: " + var5.getValue());
            System.out.println("Cert context: " + var6.getValue());

            try {
               WinTrustChecker.a.aR var8 = null;

               while (true) {
                  var8 = WinTrustChecker.f.nE.a(var6.getValue(), var8 == null ? null : var8.getPointer());
                  if (var8 == null) {
                     return null;
                  }

                  System.out.println("Cert CRL: " + var8.getPointer());
                  if (var8.nl.nt != null) {
                     String var9 = a(var8.nl.nt).trim();
                     if (!var9.isEmpty()) {
                        System.out.println("Cert Subject: " + var9);

                        for (String var13 : var9.split(", ")) {
                           if (var13.startsWith("CN=")) {
                              String var14 = var13.substring("CN=".length());
                              System.out.println("Cert Name: " + var14);
                              return var14;
                           }
                        }
                     }
                  }
               }
            } finally {
               WinTrustChecker.f.nE.a(var6.getValue(), 0);
            }
         }
      }
   }

   private static String a(DATA_BLOB var0) {
      short var1 = 512;
      boolean var2 = W32APIOptions.DEFAULT_OPTIONS == W32APIOptions.UNICODE_OPTIONS;
      Memory var3 = new Memory(var1 * (var2 ? Native.WCHAR_SIZE : 1L));
      WinTrustChecker.f.nE.a(1, var0, 3, var3, var1);
      return var3.getString(0L, var2);
   }

   private static GUID B(String var0) {
      if (var0.length() > 38) {
         throw new IllegalArgumentException("Invalid guid length: " + var0.length());
      } else {
         int var1 = 0;
         char[] var2 = new char[32];
         char[] var3 = var0.toCharArray();
         byte[] var4 = new byte[16];

         for (char var8 : var3) {
            if (var8 != '{' && var8 != '-' && var8 != '}') {
               var2[var1++] = var8;
            }
         }

         for (byte var9 = 0; var9 < 32; var9 += 2) {
            var4[var9 / 2] = (byte)((Character.digit(var2[var9], 16) << 4) + Character.digit(var2[var9 + 1], 16) & 0xFF);
         }

         return new GUID(var4);
      }
   }

   private static String gM() {
      int var0 = Native.getLastError();
      return Q(var0);
   }

   private static String Q(int var0) {
      return Kernel32Util.formatMessageFromLastErrorCode(var0);
   }

   public static void main(String[] var0) {
      String var1 = "C:\\Users\\scoob\\AppData\\Roaming\\.minecraft\\BLClient-JCEF-Bundle\\jcef_helper.exe";
      String var2 = c(new File(var1));
      if (var2 != null) {
         System.out.println("Signed by: " + var2);
      } else {
         System.out.println("File is not signed or signature could not be retrieved.");
      }
   }

   public static class a extends Structure {
      public int ni;
      public Pointer nj;
      public int nk;
      public WinTrustChecker.b.a nl;
      public Pointer nm;

      public static class aR extends WinTrustChecker.a implements ByReference {
      }
   }

   public static class b extends Structure {
      public int nn;
      public DATA_BLOB no;
      public WinTrustChecker.d np;
      public DATA_BLOB nq;
      public FILETIME nr;
      public FILETIME ns;
      public DATA_BLOB nt;
      public WinTrustChecker.c nu;
      public WinTrustChecker.e nv;
      public WinTrustChecker.e nw;
      public int nx;
      public Pointer ny;

      public static class a extends WinTrustChecker.b implements ByReference {
      }
   }

   public static class c extends Structure {
      public WinTrustChecker.d nz;
      public WinTrustChecker.e nA;
   }

   public static class d extends Structure {
      public String nB;
      public DATA_BLOB nC;

      public d() {
         super(W32APITypeMapper.ASCII);
      }
   }

   public static class e extends Structure {
      public int cbData;
      public Pointer pbData;
      public int nD;
   }

   public interface f extends StdCallLibrary {
      WinTrustChecker.f nE = (WinTrustChecker.f)Native.loadLibrary("Crypt32", WinTrustChecker.f.class, W32APIOptions.UNICODE_OPTIONS);

      boolean a(
         int var1,
         Pointer var2,
         int var3,
         int var4,
         int var5,
         IntByReference var6,
         IntByReference var7,
         IntByReference var8,
         PointerByReference var9,
         PointerByReference var10,
         PointerByReference var11
      );

      boolean a(Pointer var1, int var2);

      WinTrustChecker.a.aR a(Pointer var1, Pointer var2);

      int a(int var1, DATA_BLOB var2, int var3, Pointer var4, int var5);
   }

   public interface g extends StdCallLibrary {
      int nF = 1;
      int nG = 1;
      int nH = 2;
      int nI = 3;
      int nJ = 4;
      int nK = 5;
      int nL = 6;
      int nM = 7;
      int nN = 8;
      int nO = 9;
      int nP = 10;
      int nQ = 11;
      int nR = 12;
      int nS = 13;
      int nT = 14;
      int nU = 2;
      int nV = 4;
      int nW = 8;
      int nX = 16;
      int nY = 32;
      int nZ = 64;
      int oa = 128;
      int ob = 256;
      int oc = 512;
      int od = 1024;
      int oe = 2048;
      int og = 4096;
      int oh = 8192;
      int oi = 16384;
      int oj = 16382;
      int ok = 15;
   }

   public interface h extends StdCallLibrary {
      WinTrustChecker.h ol = (WinTrustChecker.h)Native.loadLibrary("wintrust", WinTrustChecker.h.class);
      GUID om = WinTrustChecker.B("{00AAC56B-CD44-11D0-8CC2-00C04FC295EE}");

      int a(HWND var1, GUID var2, Structure var3);

      public static class a extends Structure {
         public int on = this.size();
         public Pointer oo = null;
         public Pointer op = null;
         public int oq = 2;
         public int or = 0;
         public int os = 1;
         public Pointer ot;
         public int ou = 0;
         public Pointer ov = null;
         public String ow = null;
         public int ox = 64;
         public int oy = 0;

         public a(WinTrustChecker.h.b var1) {
            this.ot = var1.getPointer();
            this.allocateMemory();
         }
      }

      public static class b extends Structure {
         public int on = this.size();
         public WString oz;
         public Pointer oA = null;
         public Pointer oB = null;

         public b(String var1) {
            this.oz = new WString(var1);
            this.allocateMemory();
         }
      }
   }
}
