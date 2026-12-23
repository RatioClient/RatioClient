/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.awP
 *  net.badlion.a.awQ
 */
package net.badlion.a;
import mc.*;

import net.badlion.a.awP;
import net.badlion.a.awQ;

/*
 * Exception performing whole class analysis ignored.
 */
final class awT
extends awQ {
    awT(String string2) {
        super(string, n, string2, null);
    }

    public boolean shouldUseLayer(awP awP2, int n) {
        return n <= awP2.el();
    }
}
