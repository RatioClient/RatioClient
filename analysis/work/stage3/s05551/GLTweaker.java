package net.badlion.clientcommon.redirect;
import mc.*;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.aBP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

@aBP
public class GLTweaker {
   public static long TWEAK_TIME = 0L;
   private static final Logger LOGGER = LogManager.getLogger(GLTweaker.class);
   private static final String renderThreadClassInternal = "net/badlion/client/redirect/RenderThread";
   private static final List<String> forceSync = Arrays.asList(
      "glTexSubImage2D(IIIIIIIIJ)V",
      "glTexImage2D(IIIIIIIIJ)V",
      "glGetTexImage(IIIIJ)V",
      "glTexImage2D(IIIIIIIILjava/nio/ByteBuffer;)V",
      "glTexImage2D(IIIIIIIILjava/nio/IntBuffer;)V",
      "glReadPixels(IIIIIIJ)V",
      "glReadPixels(IIIIIILjava/nio/ByteBuffer;)V",
      "glReadPixels(IIIIIILjava/nio/IntBuffer;)V",
      "glReadPixels(IIIIIILjava/nio/FloatBuffer;)V",
      "nglShaderSource(IIJJ)V",
      "glDrawPixels(IIIIJ)V",
      "glGetIntegerv(ILjava/nio/IntBuffer;)V",
      "glGetFloatv(ILjava/nio/FloatBuffer;)V",
      "glGetTexImage(IIIILjava/nio/IntBuffer;)V",
      "glGetTexImage(IIIILjava/nio/ByteBuffer;)V",
      "glGetFloat(ILjava/nio/FloatBuffer;)V",
      "glGetProgramiv(IILjava/nio/IntBuffer;)V",
      "glGetProgramInfoLog(ILjava/nio/IntBuffer;Ljava/nio/ByteBuffer;)V",
      "glGenTextures(Ljava/nio/IntBuffer;)V",
      "glfwGetWindowPos(J[I[I)V",
      "glfwGetFramebufferSize(J[I[I)V",
      "glGenTextures([I)V",
      "glfwSetWindowIcon(JLorg/lwjgl/glfw/GLFWImage$Buffer;)V",
      "glfwGetMonitorPos(J[I[I)V"
   );
   private static final List<String> whiteList = Arrays.asList(
      "glVertexAttribPointer(IIIZIJ)V",
      "glDeleteSync(J)V",
      "glDebugMessageCallback(Lorg/lwjgl/opengl/GLDebugMessageCallbackI;J)V",
      "glDebugMessageCallbackARB(Lorg/lwjgl/opengl/GLDebugMessageARBCallbackI;J)V",
      "glBufferData(IJI)V",
      "glVertexAttribIPointer(IIIIJ)V",
      "glDrawElements(IIIJ)V",
      "glVertexPointer(IIIJ)V",
      "glNormalPointer(IIJ)V",
      "glTexCoordPointer(IIIJ)V",
      "glColorPointer(IIIJ)V",
      "glBufferSubData(IJLjava/nio/ByteBuffer;)V",
      "glBufferSubData(IJLjava/nio/FloatBuffer;)V",
      "glCopyBufferSubData(IIJJJ)V",
      "glDrawElementsInstanced(IIIJI)V",
      "glDrawElementsInstancedBaseInstance(IIIJII)V",
      "glReadBuffer(I)V",
      "glBindImageTexture(IIIZIII)V",
      "glDeleteTextures([I)V",
      "glMultiDrawElements(I[IILorg/lwjgl/PointerBuffer;)V",
      "glDebugMessageControl(III[IZ)V",
      "glDebugMessageControlARB(III[IZ)V",
      "glfwSetWindowAttrib(JII)V",
      "glfwSetWindowMonitor(JJIIIII)V",
      "glfwMakeContextCurrent(J)V",
      "glfwDestroyWindow(J)V",
      "glfwSetWindowTitle(JLjava/lang/CharSequence;)V",
      "glfwSetInputMode(JII)V",
      "glfwSetCursorPos(JDD)V",
      "glfwSetClipboardString(JLjava/nio/ByteBuffer;)V"
   );
   private static final List<String> redirectMethods = Arrays.asList(
      "glUniformMatrix2fv(IZLjava/nio/FloatBuffer;)V",
      "glUniformMatrix3fv(IZLjava/nio/FloatBuffer;)V",
      "glUniformMatrix4fv(IZLjava/nio/FloatBuffer;)V",
      "glUniform4fv(ILjava/nio/FloatBuffer;)V",
      "glUniform3fv(ILjava/nio/FloatBuffer;)V",
      "glUniform2fv(ILjava/nio/FloatBuffer;)V",
      "glUniform1fv(ILjava/nio/FloatBuffer;)V",
      "glUniform4iv(ILjava/nio/IntBuffer;)V",
      "glUniform3iv(ILjava/nio/IntBuffer;)V",
      "glUniform2iv(ILjava/nio/IntBuffer;)V",
      "glUniform1iv(ILjava/nio/IntBuffer;)V",
      "getCapabilities()Lorg/lwjgl/opengl/GLCapabilities;",
      "nglBufferData(IJJI)V",
      "getMessage(IJ)Ljava/lang/String;"
   );
   private static final List<String> dontTweakClasses = Arrays.asList("net/badlion/clientcommon/manager/buffer/AsyncGLThread");

   public static byte[] hookClass(ByteBuffer var0, InputStream var1) {
      if (var0 == null && var1 == null) {
         return null;
      } else {
         long var2 = System.nanoTime();
         byte[] var4 = null;
         if (var1 == null) {
            var4 = new byte[var0.remaining()];
            var0.get(var4);
         }

         try {
            boolean var5 = false;
            boolean var6 = false;
            ClassReader var7 = var1 != null ? new ClassReader(var1) : new ClassReader(var4);
            ClassNode var8 = new ClassNode();
            var7.accept(var8, 0);
            if (dontTweakClasses.contains(var8.name)) {
               return null;
            }

            int var9 = var8.methods.size();
            ArrayList var10 = new ArrayList();

            for (int var11 = 0; var11 < var9; var11++) {
               MethodNode var12 = (MethodNode)var8.methods.get(var11);
               LinkedList var13 = new LinkedList();
               LinkedList var14 = new LinkedList();
               AbstractInsnNode[] var15 = var12.instructions.toArray();
               boolean var16 = false;
               int var17 = -1;

               for (AbstractInsnNode var21 : var15) {
                  if (var21 instanceof LineNumberNode) {
                     var17 = ((LineNumberNode)var21).line;
                  } else if (var21 instanceof MethodInsnNode) {
                     MethodInsnNode var22 = (MethodInsnNode)var21;
                     if (var22.owner.contains("org/lwjgl/opengl")) {
                        String var30 = var22.name + var22.desc;
                        if (!var22.name.equals("glBufferData")) {
                           if (redirectMethods.contains(var30)) {
                              var22.owner = "net/badlion/client/redirect/RenderThread";
                              var6 = true;
                           } else {
                              var14.add(var17);
                              var13.add(var22);
                           }
                        } else {
                           Type[] var24 = Type.getArgumentTypes(var22.desc);
                           boolean var25 = var24.length == 3 && isBufferClass(var24[1].getClassName());
                           if (var25) {
                              var22.owner = "net/badlion/client/redirect/RenderThread";
                              var22.desc = "(ILjava/nio/Buffer;I)V";
                              var6 = true;
                           } else {
                              var14.add(var17);
                              var13.add(var22);
                           }
                        }
                     } else if (var22.owner.equals("org/lwjgl/glfw/GLFW")) {
                        String var23 = var22.name;
                        if (var23.equals("glfwSwapBuffers")
                           || var23.equals("glfwPollEvents")
                           || var23.equals("glfwGetKey")
                           || var23.equals("glfwWaitEventsTimeout")
                           || var23.equals("glfwGetTime")) {
                           var22.owner = "net/badlion/client/redirect/RenderThread";
                           var6 = true;
                        } else if (!var23.equals("glfwWindowShouldClose")) {
                           var14.add(var17);
                           var13.add(var22);
                        }
                     }

                     if (!var16 && var6 && var12.name.equals("<clinit>")) {
                        LOGGER.info("GLTWEAKER WARNING: Tweaking static constructor " + var8.name);
                        var16 = true;
                     }
                  }
               }

               if (!var13.isEmpty()) {
                  var5 = true;
                  tweakMethod2(var12, var13, var14, var8, var10);
                  if (var12.name.equals("<clinit>")) {
                     LOGGER.info("WARNING: Tweaking static constructor ");
                  }
               }
            }

            var8.methods.addAll(var10);
            if (!var5 && !var6) {
               return null;
            }

            try {
               ClassWriter var28 = new ClassWriter(1);
               var8.accept(var28);
               byte[] var29 = var28.toByteArray();
               TWEAK_TIME = System.nanoTime() - var2;
               return var29;
            } catch (Throwable var26) {
               LOGGER.info("failed to write: " + var8.name);
               var26.printStackTrace();
            }
         } catch (Throwable var27) {
            var27.printStackTrace();
         }

         TWEAK_TIME = System.nanoTime() - var2;
         return null;
      }
   }

   private static void tweakMethod2(MethodNode var0, List<MethodInsnNode> var1, List<Integer> var2, ClassNode var3, List<MethodNode> var4) {
      int var5 = 0;

      for (int var6 = var1.size(); var5 < var6; var5++) {
         MethodInsnNode var7 = (MethodInsnNode)var1.get(var5);
         int var8 = (Integer)var2.get(var5);
         String var9 = "wrapperRedirect" + var7.name;
         boolean var10 = true;

         for (MethodNode var12 : var4) {
            if (var9.equals(var12.name) && var7.desc.equals(var12.desc)) {
               var10 = false;
               break;
            }
         }

         if (var10) {
            generateWrapperMethod(var9, var7, var3, var4, var8);
         }

         var0.instructions.insertBefore(var7, new MethodInsnNode(184, var3.name, var9, var7.desc, false));
         var0.instructions.remove(var7);
      }
   }

   private static void generateWrapperMethod(String var0, MethodInsnNode var1, ClassNode var2, List<MethodNode> var3, int var4) {
      String var5 = var1.desc;
      Type[] var6 = Type.getArgumentTypes(var5);
      Type var7 = Type.getReturnType(var5);
      int var8 = getSize(var6);
      boolean var9 = var7.getSort() == 0;
      int var10 = getLocals(var6);
      boolean var11 = !var9 || forceSync.contains(var1.name + var5);
      MethodNode var12 = new MethodNode(9, var0, var5, null, null);
      InsnList var13 = new InsnList();
      var13.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "active", "()Z"));
      LabelNode var14 = new LabelNode();
      var13.add(new JumpInsnNode(154, var14));
      int var15 = 0;

      for (Type var19 : var6) {
         var13.add(new VarInsnNode(var19.getOpcode(21), var15));
         var15 += var19.getSize();
      }

      var13.add(new MethodInsnNode(var1.getOpcode(), var1.owner, var1.name, var1.desc, var1.itf));
      var13.add(new InsnNode(var7.getOpcode(172)));
      var12.instructions.add(var13);
      InsnList var28 = new InsnList();
      var28.add(var14);
      var28.add(new FrameNode(3, 0, null, 0, null));
      if (var8 != 0) {
         var28.add(new FieldInsnNode(178, "net/badlion/clientcommon/util/Internals", "UNSAFE", "Lsun/misc/Unsafe;"));
         int var29 = var10;
         var28.add(new VarInsnNode(58, var10));
         var10++;
         var28.add(loadIntConstant(var8));
         var28.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "allocate", "(I)J", false));
         int var31 = var10;
         var28.add(new VarInsnNode(55, var10));
         var10 += 2;
         int var33 = 0;
         int var20 = 0;
         int var21 = 0;

         for (int var22 = var6.length; var21 < var22; var21++) {
            var28.add(new VarInsnNode(25, var29));
            var28.add(new VarInsnNode(22, var31));
            if (var20 != 0) {
               var28.add(loadIntConstant(var20));
               var28.add(new InsnNode(133));
               var28.add(new InsnNode(97));
            }

            Type var23 = var6[var21];
            var28.add(new VarInsnNode(var23.getOpcode(21), var33));
            boolean var24 = var23.getSort() == 10;
            boolean var25 = var23.getSort() == 9;
            if (var24 || var25) {
               if (!var11) {
                  if (var25) {
                     var28.add(
                        new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "handleArray", "(Ljava/lang/Object;)Ljava/lang/Object;", false)
                     );
                     var28.add(new TypeInsnNode(192, var23.getDescriptor()));
                  } else if (isBufferClass(var23.getClassName())) {
                     var28.add(
                        new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "handleBufferData", "(Ljava/nio/Buffer;)Ljava/nio/Buffer;", false)
                     );
                     var28.add(new TypeInsnNode(192, var23.getClassName().replace(".", "/")));
                  } else if (isLWJGLBuffer(var23.getClassName())) {
                     var28.add(
                        new MethodInsnNode(
                           184,
                           "net/badlion/client/redirect/RenderThread",
                           "handleBufferData",
                           "(Lorg/lwjgl/system/CustomBuffer;)Lorg/lwjgl/system/CustomBuffer;",
                           false
                        )
                     );
                     var28.add(new TypeInsnNode(192, var23.getClassName().replace(".", "/")));
                  }
               }

               var28.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "getIndex", "(Ljava/lang/Object;)I", false));
            }

            var33 += var23.getSize();
            var20 += var23.getSize() * 4;
            var28.add(saveArg(var23));
         }
      }

      var12.instructions.add(var28);
      String var30 = getLambdaName(var3, var1.name);
      Handle var32 = new Handle(
         6,
         "java/lang/invoke/LambdaMetafactory",
         "metafactory",
         "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;"
      );
      Handle var34 = new Handle(6, var2.name, var30, "()V");
      InvokeDynamicInsnNode var35 = new InvokeDynamicInsnNode(
         "run", "()Ljava/lang/Runnable;", var32, new Object[]{Type.getMethodType("()V"), var34, Type.getMethodType("()V")}
      );
      var12.instructions.add(var35);
      var12.instructions.add(new LdcInsnNode(var1.name));
      var12.instructions.add(new InsnNode(var11 ? 4 : 3));
      var12.instructions
         .add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "addTask", "(Ljava/lang/Runnable;Ljava/lang/String;Z)V", false));
      InsnList var36 = new InsnList();
      switch (var7.getSort()) {
         case 0:
            break;
         case 1:
         case 3:
         case 4:
         case 5:
            var36.add(new FieldInsnNode(178, "net/badlion/client/redirect/RenderThread", "INT_SWAP", "I"));
            break;
         case 2:
         default:
            throw new RuntimeException("Unsupported Type " + var7);
         case 6:
            var36.add(new FieldInsnNode(178, "net/badlion/client/redirect/RenderThread", "FLOAT_SWAP", "F"));
            break;
         case 7:
            var36.add(new FieldInsnNode(178, "net/badlion/client/redirect/RenderThread", "LONG_SWAP", "J"));
            break;
         case 8:
            var36.add(new FieldInsnNode(178, "net/badlion/client/redirect/RenderThread", "DOUBLE_SWAP", "D"));
            break;
         case 9:
         case 10:
            var36.add(new FieldInsnNode(178, "net/badlion/client/redirect/RenderThread", "OBJECT_SWAP", "Ljava/lang/Object;"));
            var36.add(new TypeInsnNode(192, var7.getClassName().replace(".", "/")));
      }

      if (var9) {
         var36.add(new InsnNode(177));
      } else {
         var36.add(new InsnNode(var7.getOpcode(172)));
      }

      var12.instructions.add(var36);
      var3.add(var12);
      var3.add(generateLambdaMethod(var30, var6, var7, var1, var4));
   }

   private static MethodNode generateLambdaMethod(String var0, Type[] var1, Type var2, MethodInsnNode var3, int var4) {
      MethodNode var5 = new MethodNode(9, var0, "()V", null, null);
      InsnList var6 = new InsnList();
      LabelNode var7 = new LabelNode();
      var6.add(var7);
      var6.add(new LineNumberNode(var4, var7));
      if (var1.length > 0) {
         var6.add(new FieldInsnNode(178, "net/badlion/clientcommon/util/Internals", "UNSAFE", "Lsun/misc/Unsafe;"));
         var6.add(new VarInsnNode(58, 0));
         var6.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "getArgs", "()J", false));
         var6.add(new VarInsnNode(55, 1));
      }

      int var8 = 0;

      for (Type var12 : var1) {
         var6.add(new VarInsnNode(25, 0));
         var6.add(new VarInsnNode(22, 1));
         if (var8 != 0) {
            var6.add(loadIntConstant(var8));
            var6.add(new InsnNode(133));
            var6.add(new InsnNode(97));
         }

         switch (var12.getSort()) {
            case 1:
            case 3:
            case 4:
            case 5:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
            case 2:
            default:
               break;
            case 6:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getFloat", "(J)F", false));
               break;
            case 7:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getLong", "(J)J", false));
               break;
            case 8:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getDouble", "(J)D", false));
               break;
            case 9:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
               var6.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "getObject", "(I)Ljava/lang/Object;", false));
               var6.add(new TypeInsnNode(192, var12.getDescriptor()));
               break;
            case 10:
               var6.add(new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
               var6.add(new MethodInsnNode(184, "net/badlion/client/redirect/RenderThread", "getObject", "(I)Ljava/lang/Object;", false));
               var6.add(new TypeInsnNode(192, var12.getClassName().replace(".", "/")));
         }

         var8 += var12.getSize() * 4;
      }

      var6.add(new MethodInsnNode(var3.getOpcode(), var3.owner, var3.name, var3.desc, var3.itf));
      switch (var2.getSort()) {
         case 1:
         case 3:
         case 4:
         case 5:
            var6.add(new FieldInsnNode(179, "net/badlion/client/redirect/RenderThread", "INT_SWAP", "I"));
         case 2:
         default:
            break;
         case 6:
            var6.add(new FieldInsnNode(179, "net/badlion/client/redirect/RenderThread", "FLOAT_SWAP", "F"));
            break;
         case 7:
            var6.add(new FieldInsnNode(179, "net/badlion/client/redirect/RenderThread", "LONG_SWAP", "J"));
            break;
         case 8:
            var6.add(new FieldInsnNode(179, "net/badlion/client/redirect/RenderThread", "DOUBLE_SWAP", "D"));
            break;
         case 9:
         case 10:
            var6.add(new FieldInsnNode(179, "net/badlion/client/redirect/RenderThread", "OBJECT_SWAP", "Ljava/lang/Object;"));
      }

      var6.add(new InsnNode(177));
      var5.instructions.add(var6);
      return var5;
   }

   private static IntInsnNode loadIntConstant(int var0) {
      return var0 > 127 ? new IntInsnNode(16, var0) : new IntInsnNode(17, var0);
   }

   private static MethodInsnNode saveArg(Type var0) {
      switch (var0.getSort()) {
         case 1:
         case 3:
         case 4:
         case 5:
         case 9:
         case 10:
            return new MethodInsnNode(182, "sun/misc/Unsafe", "putInt", "(JI)V", false);
         case 2:
         default:
            throw new RuntimeException("Unsupported Type " + var0);
         case 6:
            return new MethodInsnNode(182, "sun/misc/Unsafe", "putFloat", "(JF)V", false);
         case 7:
            return new MethodInsnNode(182, "sun/misc/Unsafe", "putLong", "(JJ)V", false);
         case 8:
            return new MethodInsnNode(182, "sun/misc/Unsafe", "putDouble", "(JD)V", false);
      }
   }

   private static int getLocals(Type[] var0) {
      int var1 = 0;

      for (Type var5 : var0) {
         var1 += var5.getSize();
      }

      return var1;
   }

   private static int getSize(Type[] var0) {
      int var1 = 0;

      for (Type var5 : var0) {
         var1 += var5.getSize() * 4;
      }

      return var1;
   }

   private static String getLambdaName(List<MethodNode> var0, String var1) {
      String var2 = "lambdaRedirect" + var1;
      int var3 = 0;

      while (true) {
         boolean var4 = false;

         for (MethodNode var6 : var0) {
            if (var6.name.equals(var2)) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            return var2;
         }

         var2 = "lambdaRedirect" + var1 + var3;
         var3++;
      }
   }

   private static boolean isBufferClass(String var0) {
      return !var0.startsWith("java.nio.")
         ? false
         : var0.endsWith(".ByteBuffer") || var0.endsWith(".ShortBuffer") | var0.endsWith(".IntBuffer") | var0.endsWith(".FloatBuffer");
   }

   private static boolean isLWJGLBuffer(String var0) {
      return var0.equals("org.lwjgl.PointerBuffer");
   }

   private static void log(String var0) {
      for (int var1 = 0; var1 < 10; var1++) {
         LOGGER.info("!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
         if (var1 == 5) {
            LOGGER.info(var0);
         }
      }
   }
}
