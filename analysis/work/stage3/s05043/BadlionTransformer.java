package net.badlion.client.tweaker;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.clientcommon.type.transformer.AbstractBadlionTransformer;
import net.minecraft.launchwrapper.IClassTransformer;

@aBP
public class BadlionTransformer extends AbstractBadlionTransformer implements IClassTransformer {
   public byte[] transform(String var1, String var2, byte[] var3) {
      return var3;
   }
}
