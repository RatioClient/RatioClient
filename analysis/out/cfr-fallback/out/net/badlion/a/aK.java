/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  net.badlion.a.aL
 *  net.badlion.a.aag
 *  net.badlion.a.aah
 *  net.badlion.a.aak
 *  net.badlion.a.aar
 *  net.badlion.a.atV
 *  net.badlion.client.mods.misc.AntiXray
 *  net.badlion.client.mods.misc.BlockOverlay
 *  net.badlion.client.mods.misc.EnchantGlint
 *  net.badlion.client.mods.misc.Perspective
 *  net.badlion.client.mods.render.ClearWater
 *  net.badlion.client.mods.render.Hitboxes
 *  net.badlion.client.mods.render.ItemPhysic
 *  net.badlion.client.mods.render.Particles
 *  net.badlion.clientcommon.mods.render.a
 *  net.badlion.clientcommon.mods.render.b
 *  net.badlion.clientcommon.mods.render.c
 *  net.badlion.clientcommon.mods.render.d
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.a.YI;
import net.badlion.a.aL;
import net.badlion.a.aag;
import net.badlion.a.aah;
import net.badlion.a.aak;
import net.badlion.a.aar;
import net.badlion.a.atV;
import net.badlion.client.mods.misc.AntiXray;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.client.mods.misc.EnchantGlint;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.client.mods.render.ClearWater;
import net.badlion.client.mods.render.Hitboxes;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.client.mods.render.Particles;
import net.badlion.clientcommon.mods.render.a;
import net.badlion.clientcommon.mods.render.b;
import net.badlion.clientcommon.mods.render.c;
import net.badlion.clientcommon.mods.render.d;

public final class aK
implements YI {
    @Override
    public b dh() {
        return new Hitboxes();
    }

    @Override
    public aak di() {
        return new EnchantGlint();
    }

    @Override
    public aah dj() {
        return new BlockOverlay();
    }

    @Override
    public a dk() {
        return new ClearWater();
    }

    @Override
    public aar dl() {
        return new Perspective();
    }

    @Override
    public d dm() {
        return new Particles();
    }

    @Override
    public c dn() {
        return new ItemPhysic();
    }

    @Override
    public aag cfr_renamed_0() {
        return new AntiXray();
    }

    @Override
    public Supplier<atV> dp() {
        return new aL(this);
    }
}
