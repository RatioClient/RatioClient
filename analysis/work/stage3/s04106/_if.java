/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.db
 *  net.badlion.a.hX
 *  net.badlion.clientcommon.util.co
 */
package net.badlion.a;
import mc.*;

import net.badlion.a.db;
import net.badlion.a.hX;
import net.badlion.clientcommon.util.co;

/*
 * Exception performing whole class analysis ignored.
 */
class _if
implements co<Boolean> {
    final /* synthetic */ hX AL;

    _if(hX hX2) {
        this.AL = hX2;
    }

    public Boolean oX() {
        return this.AL.pk() == db.getInstance().fI().zX().cD("Transparent");
    }

    public /* synthetic */ Object get() {
        return this.oX();
    }
}
