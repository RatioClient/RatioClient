package net.badlion.clientcommon.redirect;
import mc.*;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class b {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.redirect.b.class);
   private static net.badlion.clientcommon.redirect.b cpO;
   private static Method cpP;
   private final ClassLoader cpQ;
   public static boolean lF = false;
   private Method cpR;
   private Method cpS;
   private ClassLoader loader;

   public static void a(net.badlion.clientcommon.redirect.b.a var0) {
      if ("true".equals(System.getenv("BLC_4_JAR_MULTICORE"))) {
         lF = true;
      } else {
         boolean var1 = false;
         if (var1) {
            try {
               Class var2 = Class.forName("jdk.internal.loader.BuiltinClassLoader");
               cpP = Class.class.getDeclaredMethod("getDeclaredFields0", boolean.class);
               cpP.setAccessible(true);
            } catch (ClassNotFoundException var12) {
               LOGGER.info("Can't not find super class for shim class loader");
               return;
            } catch (Throwable var13) {
               throw new RuntimeException(var13);
            }

            lF = true;
            cpO = new net.badlion.clientcommon.redirect.b(ClassLoader.getSystemClassLoader().getParent(), ClassLoader.getSystemClassLoader(), var0);

            try {
               Field[] var15 = (Field[])cpP.invoke(Field.class, false);
               Field var3 = null;

               for (Field var7 : var15) {
                  if ("modifiers".equals(var7.getName())) {
                     var3 = var7;
                     break;
                  }
               }

               var3.setAccessible(true);
               var15 = (Field[])cpP.invoke(Class.class, false);
               Field var19 = null;

               for (Field var8 : var15) {
                  if ("classLoader".equals(var8.getName())) {
                     var19 = var8;
                     break;
                  }
               }

               var19.setAccessible(true);
               var3.set(var19, var19.getModifiers() & -17);
               var19.set(cpO.loader.getClass(), cpO.cpQ);
               var15 = (Field[])cpP.invoke(ClassLoader.class, false);
               Field var21 = null;

               for (Field var9 : var15) {
                  if ("parent".equals(var9.getName())) {
                     var21 = var9;
                     break;
                  }
               }

               Class var24 = Class.forName("jdk.internal.loader.BuiltinClassLoader");
               var15 = (Field[])cpP.invoke(var24, false);
               Field var27 = null;

               for (Field var11 : var15) {
                  if ("parent".equals(var11.getName())) {
                     var27 = var11;
                  }
               }

               var27.setAccessible(true);
               var3.set(var27, var27.getModifiers() & -17);
               var27.set(ClassLoader.getSystemClassLoader(), cpO.loader);
               var21.setAccessible(true);
               var3.set(var21, var21.getModifiers() & -17);
               var21.set(ClassLoader.getSystemClassLoader(), cpO.loader);
            } catch (Throwable var14) {
               var14.printStackTrace();
            }
         }
      }
   }

   public b(ClassLoader var1, ClassLoader var2, net.badlion.clientcommon.redirect.b.a var3) {
      this.cpQ = var2;

      try {
         this.cpR = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, int.class, int.class);
         this.cpR.setAccessible(true);
         this.cpS = ClassLoader.class
            .getDeclaredMethod(
               "defineClass0",
               ClassLoader.class,
               Class.class,
               String.class,
               byte[].class,
               int.class,
               int.class,
               ProtectionDomain.class,
               boolean.class,
               int.class,
               Object.class
            );
         this.cpS.setAccessible(true);
         Class.forName(GLTweaker.class.getName());
         Class var4 = this.boS();
         Constructor var5 = var4.getConstructors()[0];
         this.loader = (ClassLoader)var5.newInstance(var1);
         Field var6 = this.loader.getClass().getDeclaredField("callback");
         var6.set(this.loader, var3.a(this));
      } catch (Throwable var7) {
         var7.printStackTrace();
      }
   }

   public Class<?> findClass(String var1) {
      if (var1.startsWith("net.badlion") || var1.startsWith("com.mojang") || var1.startsWith("net.minecraft") || var1.startsWith("net.optifine")) {
         if (var1.equals("net.badlion.client.redirect.RenderThread")) {
            return null;
         }

         String var2 = "/" + var1.replace(".", "/") + ".class";
         InputStream var3 = GLTweaker.class.getResourceAsStream(var2);
         byte[] var4 = GLTweaker.hookClass(null, var3);
         if (var4 != null) {
            try {
               return (Class<?>)this.cpR.invoke(this.cpQ, var1, var4, 0, var4.length);
            } catch (Throwable var6) {
               var6.printStackTrace();
            }
         }
      }

      return null;
   }

   private Class<?> boS() {
      ClassNode var1 = new ClassNode();
      var1.version = 52;
      var1.name = "jdk/internal/loader/ClassBridge";
      var1.access = 1;
      var1.superName = "jdk/internal/loader/BuiltinClassLoader";
      var1.fields
         .add(new FieldNode(1, "callback", "Ljava/util/function/Function;", "Ljava/util/function/Function<Ljava/lang/String;Ljava/lang/Class<*>;>;", null));
      MethodNode var2 = new MethodNode(1, "<init>", "(Ljdk/internal/loader/BuiltinClassLoader;)V", null, null);
      var2.instructions.add(new VarInsnNode(25, 0));
      var2.instructions.add(new InsnNode(1));
      var2.instructions.add(new VarInsnNode(25, 1));
      var2.instructions.add(new InsnNode(1));
      var2.instructions
         .add(
            new MethodInsnNode(
               183,
               "jdk/internal/loader/BuiltinClassLoader",
               "<init>",
               "(Ljava/lang/String;Ljdk/internal/loader/BuiltinClassLoader;Ljdk/internal/loader/URLClassPath;)V",
               false
            )
         );
      var2.instructions.add(new InsnNode(177));
      var2.maxLocals = 2;
      var2.maxStack = 4;
      MethodNode var3 = new MethodNode(4, "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", "(Ljava/lang/String;Z)Ljava/lang/Class<*>;", null);
      var3.instructions.add(new VarInsnNode(25, 0));
      var3.instructions.add(new FieldInsnNode(180, var1.name, "callback", "Ljava/util/function/Function;"));
      var3.instructions.add(new VarInsnNode(25, 1));
      var3.instructions.add(new MethodInsnNode(185, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true));
      var3.instructions.add(new TypeInsnNode(192, "java/lang/Class"));
      LabelNode var4 = new LabelNode();
      var3.instructions.add(new InsnNode(89));
      var3.instructions.add(new JumpInsnNode(198, var4));
      var3.instructions.add(new InsnNode(176));
      var3.instructions.add(var4);
      var3.instructions.add(new VarInsnNode(25, 0));
      var3.instructions.add(new VarInsnNode(25, 1));
      var3.instructions.add(new VarInsnNode(21, 2));
      var3.instructions
         .add(new MethodInsnNode(183, "jdk/internal/loader/BuiltinClassLoader", "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", false));
      var3.instructions.add(new InsnNode(176));
      var3.maxLocals = 3;
      var3.maxStack = 3;
      var1.methods.add(var2);
      var1.methods.add(var3);
      ClassWriter var5 = new ClassWriter(0);
      var1.accept(var5);
      byte[] var6 = var5.toByteArray();

      try {
         return (Class<?>)this.cpS
            .invoke(null, null, ClassLoader.getSystemClassLoader().getClass(), var1.name.replace("/", "."), var6, 0, var6.length, null, true, 4, null);
      } catch (Throwable var8) {
         throw new RuntimeException(var8);
      }
   }

   public interface a {
      Object a(net.badlion.clientcommon.redirect.b var1);
   }
}
