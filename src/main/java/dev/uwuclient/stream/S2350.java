package dev.uwuclient.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class S2350 implements IMixinConfigPlugin {
   private static final Logger LOG = LoggerFactory.getLogger("uwu client");
   private static final String GATE = "dev/uwuclient/stream/S2349";
   private static final String OPERATION = "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;";
   private static final String MERGED = "Lorg/spongepowered/asm/mixin/transformer/meta/MixinMerged;";
   private static final String SUGAR = "Lcom/llamalad7/mixinextras/sugar/impl/SugarWrapper;";
   private static final String SPONGE = "Lorg/spongepowered/asm/mixin/injection/";
   private static final String EXTRAS = "Lcom/llamalad7/mixinextras/injector/";
   private static final Set<String> KEEP = Set.of("M1458", "M1460", "M1645", "M1647", "M1646", "M1648", "M1649", "M1498");
   private static final List<String> GUARDED = Collections.synchronizedList(new ArrayList<>());
   private static final List<String> REFUSED = Collections.synchronizedList(new ArrayList<>());
   private static final List<String> MISSED = Collections.synchronizedList(new ArrayList<>());

   public static List<String> guarded() {
      return List.copyOf(GUARDED);
   }

   public static List<String> refused() {
      return List.copyOf(REFUSED);
   }

   public static List<String> missed() {
      return List.copyOf(MISSED);
   }

   public void onLoad(String var1) {
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String var1, String var2) {
      return true;
   }

   public void acceptTargets(Set<String> var1, Set<String> var2) {
   }

   public List<String> getMixins() {
      return null;
   }

   public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }

   public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
      String var5 = var3.substring(var3.lastIndexOf(46) + 1);
      if (!var5.startsWith("Stream")
         && !var5.startsWith("Nick")
         && !var5.startsWith("FakeStats")
         && !var5.startsWith("BaseFinderPhoto")
         && !KEEP.contains(var5)) {
         try {
            List<S2350.S2351> var6 = handlers(var4.getClassNode(7));
            if (var6.isEmpty()) {
               return;
            }

            ArrayList var7 = new ArrayList();

            for (MethodNode var9 : var2.methods) {
               S2350.S2351 var10 = match(var6, var9, var3);
               if (var10 != null) {
                  var7.add(var10);
                  if (!alreadyGuarded(var9)) {
                     String var11 = var5 + "." + var10.name;
                     if (var10.kind != S2350.S2352.REDIRECT && guard(var9, var10)) {
                        GUARDED.add(var11);
                     } else {
                        REFUSED.add(var11);
                        LOG.warn("Stream Pro: the hook {} cannot step aside in the clean picture (make it a @WrapOperation)", var11);
                     }
                  }
               }
            }

            for (S2350.S2351 var14 : var6) {
               if (!var7.contains(var14)) {
                  MISSED.add(var5 + "." + var14.name);
               }
            }
         } catch (RuntimeException var12) {
            LOG.warn("Stream Pro: could not prepare the hooks of {}", var5, var12);
         }
      }
   }

   private static List<S2350.S2351> handlers(ClassNode var0) {
      ArrayList var1 = new ArrayList();

      for (MethodNode var3 : var0.methods) {
         AnnotationNode var4 = annotation(var3.visibleAnnotations);
         if (var4 == null) {
            var4 = annotation(var3.invisibleAnnotations);
         }

         if (var4 != null) {
            S2350.S2352 var5 = kind(var4);
            Object var6 = value(var4, "index");
            var1.add(new S2350.S2351(var3.name, var3.desc, var5, var6 instanceof Integer var7 ? var7 : -1));
         }
      }

      return var1;
   }

   private static AnnotationNode annotation(List<AnnotationNode> var0) {
      if (var0 == null) {
         return null;
      } else {
         for (AnnotationNode var2 : var0) {
            AnnotationNode var3 = unwrap(var2);
            if (var3 != null && kind(var3) != null) {
               return var3;
            }
         }

         return null;
      }
   }

   private static AnnotationNode unwrap(AnnotationNode var0) {
      if (!var0.desc.equals("Lcom/llamalad7/mixinextras/sugar/impl/SugarWrapper;")) {
         return var0;
      } else {
         return value(var0, "original") instanceof AnnotationNode var1 ? unwrap(var1) : null;
      }
   }

   private static Object value(AnnotationNode var0, String var1) {
      if (var0.values == null) {
         return null;
      } else {
         for (byte var2 = 0; var2 + 1 < var0.values.size(); var2 += 2) {
            if (var1.equals(var0.values.get(var2))) {
               return var0.values.get(var2 + 1);
            }
         }

         return null;
      }
   }

   private static S2350.S2352 kind(AnnotationNode var0) {
      String var1 = var0.desc;
      if (var1.equals("Lorg/spongepowered/asm/mixin/injection/Redirect;")) {
         return S2350.S2352.REDIRECT;
      } else if (var1.equals("Lorg/spongepowered/asm/mixin/injection/ModifyArg;")) {
         return S2350.S2352.ARG;
      } else if (var1.endsWith("/WrapWithCondition;") && var1.startsWith("Lcom/llamalad7/mixinextras/injector/")) {
         return S2350.S2352.CONDITION;
      } else if (var1.equals("Lorg/spongepowered/asm/mixin/injection/Inject;")
         || var1.equals("Lorg/spongepowered/asm/mixin/injection/ModifyArgs;")
         || var1.equals("Lorg/spongepowered/asm/mixin/injection/ModifyVariable;")
         || var1.equals("Lorg/spongepowered/asm/mixin/injection/ModifyConstant;")) {
         return S2350.S2352.PLAIN;
      } else {
         return var1.startsWith("Lcom/llamalad7/mixinextras/injector/") ? S2350.S2352.PLAIN : null;
      }
   }

   private static S2350.S2351 match(List<S2350.S2351> var0, MethodNode var1, String var2) {
      String var3 = mergedFrom(var1);
      if (var3 != null && var3.equals(var2)) {
         S2350.S2351 var4 = null;
         int var5 = 0;

         for (S2350.S2351 var7 : var0) {
            if (var1.name.equals(var7.name) || var1.name.endsWith("$" + var7.name)) {
               if (var1.desc.equals(var7.desc)) {
                  return var7;
               }

               var4 = var7;
               var5++;
            }
         }

         return var5 == 1 ? var4 : null;
      } else {
         return null;
      }
   }

   private static String mergedFrom(MethodNode var0) {
      if (var0.visibleAnnotations == null) {
         return null;
      } else {
         for (AnnotationNode var2 : var0.visibleAnnotations) {
            if (var2.desc.equals("Lorg/spongepowered/asm/mixin/transformer/meta/MixinMerged;")) {
               Object var3 = value(var2, "mixin");
               return var3 == null ? null : String.valueOf(var3);
            }
         }

         return null;
      }
   }

   private static boolean alreadyGuarded(MethodNode var0) {
      for (AbstractInsnNode var1 = var0.instructions.getFirst(); var1 != null; var1 = var1.getNext()) {
         if (var1.getOpcode() >= 0) {
            return var1 instanceof MethodInsnNode var2 && var2.owner.equals("dev/uwuclient/stream/S2349");
         }
      }

      return false;
   }

   private static boolean guard(MethodNode var0, S2350.S2351 var1) {
      Type[] var2 = Type.getArgumentTypes(var0.desc);
      Type var3 = Type.getReturnType(var0.desc);
      int[] var4 = new int[var2.length];
      int var5 = (var0.access & 8) != 0 ? 0 : 1;
      int var6 = -1;

      for (int var7 = 0; var7 < var2.length; var7++) {
         var4[var7] = var5;
         var5 += var2[var7].getSize();
         if (var6 < 0 && var2[var7].getDescriptor().equals("Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;")) {
            var6 = var7;
         }
      }

      InsnList var10 = new InsnList();
      LabelNode var8 = new LabelNode();
      var10.add(new MethodInsnNode(184, "dev/uwuclient/stream/S2349", "clean", "()Z", false));
      var10.add(new JumpInsnNode(153, var8));
      if (var1.kind == S2350.S2352.CONDITION) {
         if (var3.getSort() != 1) {
            return false;
         }

         var10.add(new InsnNode(4));
         var10.add(new InsnNode(172));
      } else if (var6 >= 0) {
         var10.add(new VarInsnNode(25, var4[var6]));
         var10.add(push(var6));
         var10.add(new TypeInsnNode(189, "java/lang/Object"));

         for (int var11 = 0; var11 < var6; var11++) {
            var10.add(new InsnNode(89));
            var10.add(push(var11));
            var10.add(new VarInsnNode(var2[var11].getOpcode(21), var4[var11]));
            box(var10, var2[var11]);
            var10.add(new InsnNode(83));
         }

         var10.add(
            new MethodInsnNode(
               185,
               "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;"
                  .substring(1, "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;".length() - 1),
               "call",
               "([Ljava/lang/Object;)Ljava/lang/Object;",
               true
            )
         );
         if (var3.getSort() == 0) {
            var10.add(new InsnNode(87));
            var10.add(new InsnNode(177));
         } else {
            unbox(var10, var3);
            var10.add(new InsnNode(var3.getOpcode(172)));
         }
      } else if (var3.getSort() == 0) {
         var10.add(new InsnNode(177));
      } else {
         int var9 = var1.kind == S2350.S2352.ARG && var2.length > 1 && var1.index >= 0 ? var1.index : 0;
         if (var9 >= var2.length || !var2[var9].equals(var3)) {
            return false;
         }

         var10.add(new VarInsnNode(var3.getOpcode(21), var4[var9]));
         var10.add(new InsnNode(var3.getOpcode(172)));
      }

      var10.add(var8);
      var0.instructions.insert(var10);
      return true;
   }

   private static AbstractInsnNode push(int var0) {
      return (AbstractInsnNode)(var0 <= 5 ? new InsnNode(3 + var0) : new IntInsnNode(16, var0));
   }

   private static String wrapper(Type var0) {
      return switch (var0.getSort()) {
         case 1 -> "java/lang/Boolean";
         case 2 -> "java/lang/Character";
         case 3 -> "java/lang/Byte";
         case 4 -> "java/lang/Short";
         case 5 -> "java/lang/Integer";
         case 6 -> "java/lang/Float";
         case 7 -> "java/lang/Long";
         case 8 -> "java/lang/Double";
         default -> null;
      };
   }

   private static void box(InsnList var0, Type var1) {
      String var2 = wrapper(var1);
      if (var2 != null) {
         var0.add(new MethodInsnNode(184, var2, "valueOf", "(" + var1.getDescriptor() + ")L" + var2 + ";", false));
      }
   }

   private static void unbox(InsnList var0, Type var1) {
      String var2 = wrapper(var1);
      if (var2 == null) {
         var0.add(new TypeInsnNode(192, var1.getInternalName()));
      } else {
         var0.add(new TypeInsnNode(192, var2));
         var0.add(new MethodInsnNode(182, var2, var1.getClassName() + "Value", "()" + var1.getDescriptor(), false));
      }
   }

   private record S2351(String name, String desc, S2350.S2352 kind, int index) {
   }

   private static enum S2352 {
      PLAIN,
      ARG,
      CONDITION,
      REDIRECT;
   }
}