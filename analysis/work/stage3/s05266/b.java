package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.util.HashMap;
import net.badlion.a.ast;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

final class b extends HashMap<ast, DwarvenMinesData.State> {
   b() {
      this.put(ast.CONTROL_SWITCH, DwarvenMinesData.State.COLLECTED);
      this.put(ast.FTX_3070, DwarvenMinesData.State.MISSING);
      this.put(ast.ELECTRON_TRANSMITTER, DwarvenMinesData.State.MISSING);
      this.put(ast.ROBOTRON_REFLECTOR, DwarvenMinesData.State.GIVEN);
      this.put(ast.SYNTHETIC_HEART, DwarvenMinesData.State.GIVEN);
      this.put(ast.SUPERLITE_MOTOR, DwarvenMinesData.State.MISSING);
   }
}
