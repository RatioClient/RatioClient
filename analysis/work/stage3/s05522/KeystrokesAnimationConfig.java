package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.avI;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
@aBN
public class KeystrokesAnimationConfig {
   public MutableBoolean animate = new MutableBoolean(true);
   public net.badlion.clientcommon.mods.render.keystrokes.animations.b animationType = net.badlion.clientcommon.mods.render.keystrokes.animations.b.STACKED;
   public avI timerType = avI.HALF;
   public c animation = c.RIPPLE;
   public MutableBoolean animateColor = new MutableBoolean(true);
   public aCN color = new aCN(1090519039);
   public aCN startColor = new aCN(-1056964609);
   public aCN centerColor = new aCN(1090519039);
   public aCN endColor = new aCN(1090519039);
   public MutableDouble duration = new MutableDouble(0.5);
   public a timingFunction = a.LINEAR;
}
