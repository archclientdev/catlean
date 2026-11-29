/*
 * CatLean — open-source Minecraft 1.21.11 client (deobfuscated reconstruction)
 * https://github.com/archclientdev/catlean
 * Copyright (C) 2026 archclientdev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Decompiled with CFR 0.152 from catlean_1.21.11-v0.1.2; obfuscated class
 * names have been restored to readable names (see docs/CLASS-MAPPING.md).
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package su.catlean;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class ElytraFreeze
extends ModuleBase {
    @NotNull
    public static final ElytraFreeze R;
    static final /* synthetic */ KProperty[] N;
    @NotNull
    private static final BooleanSetting o;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private ElytraFreeze(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4CA18DBC044AL;
        long cfr_ignored_0 = 0x6C8E159E5DDBD13BL ^ l10;
        super(l11, "elytra-freeze", CategoryRegistry.c(), null, 4, null);
    }

    private final boolean K(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x6014BCF69176L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, N[0], (short)n11, n12);
    }

    @Flow
    private final void w(MoveEvent moveEvent) {
        boolean bl2;
        block7: {
            long l10;
            block8: {
                long l11;
                long l12 = l11 = b ^ 0x706D164385ABL;
                long l13 = l12 ^ 0x4EAB5A7AB5A6L;
                int n10 = (int)(l13 >>> 32);
                int n11 = (int)(l13 << 32 >>> 40);
                int n12 = (int)(l13 << 56 >>> 56);
                long l14 = l12 ^ 0x14C769A3E9C7L;
                l10 = l12 ^ 0xD6F4D786593L;
                String string = "[I@528f5b7f";
                try {
                    try {
                        bl2 = this.O(l14);
                        if (string == null) break block7;
                        if (bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.l(n10, n11, (byte)n12);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = this.i(l10);
        }
        try {
            if (bl2) {
                moveEvent.setX(0.0);
                moveEvent.setY(0.0);
                moveEvent.setZ(0.0);
                moveEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void H(SendPacket sendPacket) {
        block21: {
            SendPacket sendPacket2;
            block24: {
                boolean bl2;
                String string;
                block23: {
                    block22: {
                        long l10;
                        block20: {
                            long l11;
                            long l12 = l11 = b ^ 0xC0EA08BA64CL;
                            long l13 = l12 ^ 0x5EEA314BC5E7L;
                            long l14 = l13 >>> 16;
                            int n10 = (int)(l13 << 48 >>> 48);
                            long l15 = l12 ^ 0x68A4DF6BCA20L;
                            l10 = l12 ^ 0x710CFBB04674L;
                            string = "[I@528f5b7f";
                            try {
                                try {
                                    bl2 = this.K(l14, (short)n10);
                                    if (string == null) break block20;
                                    if (!bl2) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = this.O(l15);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (string == null) break block22;
                                if (!bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.i(l10);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (string == null) break block23;
                                if (!bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            sendPacket2 = sendPacket;
                            if (string == null) break block24;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = sendPacket2.getPacket() instanceof PlayerMoveC2SPacket;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block25: {
                        try {
                            try {
                                if (bl2) break block25;
                                sendPacket2 = sendPacket;
                                if (string == null) break block24;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!(sendPacket2.getPacket() instanceof PlayerInputC2SPacket)) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    sendPacket2 = sendPacket;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            sendPacket2.cancel();
        }
    }

    private final boolean i(long l10) {
        int n10;
        block8: {
            block12: {
                Entity entity;
                CallSite callSite;
                long l11;
                long l12;
                block10: {
                    block11: {
                        block9: {
                            long l13 = l10 = b ^ l10;
                            l12 = l13 ^ 0xCDAA1BDE232L;
                            l11 = l13 ^ 0x56BDA1C64CF5L;
                            callSite = ReflectionInterop.a("A", (long)-2208218926283429342L, (long)l10);
                            try {
                                try {
                                    try {
                                        n10 = Mc.f(l12).isGliding();
                                        if (callSite == null) break block8;
                                        if (n10 == 0) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    entity = Aura.B.hL();
                                    if (l10 <= 0L || callSite == null) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (entity != null) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n10 = 0;
                        break block8;
                    }
                    Entity entity2 = Aura.B.hL();
                    entity = entity2;
                    Intrinsics.checkNotNull(entity2);
                }
                try {
                    float f10 = entity.distanceTo((Entity)Mc.f(l12)) - Aura.B.ho(l11);
                    n10 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                    if (callSite == null) break block8;
                    if (n10 >= 0) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block8;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ElytraFreeze.b = KeyCombiner.a(-867261860035085421L, 3750679098877508390L, MethodHandles.lookup().lookupClass()).a(103635642174901L);
                    EnumHolder135 = var16 = ElytraFreeze.b ^ 63175316368416L;
                    var18Fixall = EnumHolder135 ^ 38530218291990L;
                    var20_2 = EnumHolder135 ^ 21505647455169L;
                    ElytraFreeze.e = new HashMap<K, V>(13);
                    var7_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var16 >>> 56);
                    for (var8_4 = 1; var8_4 < 8; ++var8_4) {
                        Internal36 = Internal36;
                        Internal36[var8_4] = (byte)(var16 << var8_4 * 8 >>> 56);
                    }
                    var7_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var14_5 = new String[4];
                    var12_6 = 0;
                    var11_7 = ".\t&\u00c6\u0091V\u00bb\u0095Lz\u0093\u00e29\u00b5\u00a9]\u00b9\u0090u\u00d6B\u00b3\u00f3\u00c0\u0018'\u00ea\u000b\u009e\u00a8\u00c8vJa\t\u00a2k\u0093\u00c9\u00fc\u00e0\u00d4\u00e0<p\u00e0r/3";
                    var13_8 = ".\t&\u00c6\u0091V\u00bb\u0095Lz\u0093\u00e29\u00b5\u00a9]\u00b9\u0090u\u00d6B\u00b3\u00f3\u00c0\u0018'\u00ea\u000b\u009e\u00a8\u00c8vJa\t\u00a2k\u0093\u00c9\u00fc\u00e0\u00d4\u00e0<p\u00e0r/3".length();
                    var10_9 = 24;
                    var9_10 = -1;
lbl23:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var9_10;
                        EnumHolder136 = var11_7.substring(ReflectionUtil156, ReflectionUtil156 + var10_9);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = ElytraFreeze.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        var11_7 = "\u00db\u00b0+\u0087\u00de\u00fa\u0096#;\u009a1=@\u009d\u001cq\u001f\u0093\u000f\u00cd\u00fc\u0016\u0003\u0094\u0010\u00830\u001b\u00b8\u001b\b\u0014go\u0014\u0086E\u0084t\u00ac\u0011";
                        var13_8 = "\u00db\u00b0+\u0087\u00de\u00fa\u0096#;\u009a1=@\u009d\u001cq\u001f\u0093\u000f\u00cd\u00fc\u0016\u0003\u0094\u0010\u00830\u001b\u00b8\u001b\b\u0014go\u0014\u0086E\u0084t\u00ac\u0011".length();
                        var10_9 = 24;
                        var9_10 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var9_10;
                            EnumHolder136 = var11_7.substring(ReflectionUtil157, ReflectionUtil157 + var10_9);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = ElytraFreeze.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_11 = var7_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl54:
                    // 1 sources

                    ** continue;
                }
            }
            ElytraFreeze.c = var14_5;
            ElytraFreeze.d = new String[4];
            var2_12 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var16 >>> 56);
            for (var3_13 = 1; var3_13 < 8; ++var3_13) {
                v10 = v10;
                v10[var3_13] = (byte)(var16 << var3_13 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var4_15 = -438981446820337311L;
        var6_16 = var2_12.doFinal(new byte[]{(byte)(var4_15 >>> 56), (byte)(var4_15 >>> 48), (byte)(var4_15 >>> 40), (byte)(var4_15 >>> 32), (byte)(var4_15 >>> 24), (byte)(var4_15 >>> 16), (byte)(var4_15 >>> 8), (byte)var4_15});
        ** while (true)
        var0_14 = ((long)var6_16[0] & 255L) << 56 | ((long)var6_16[1] & 255L) << 48 | ((long)var6_16[WatermarkWidget] & 255L) << 40 | ((long)var6_16[3] & 255L) << 32 | ((long)var6_16[4] & 255L) << 24 | ((long)var6_16[5] & 255L) << 16 | ((long)var6_16[6] & 255L) << 8 | (long)var6_16[7] & 255L;
        var22_17 = new KProperty[1];
        4555439076265666411L ^ var16;
        6855340246791147811L ^ var16;
        var22_17[0] = Reflection.property1(new PropertyReference1Impl(ElytraFreeze.class, "packet", "getPacket()Z", 0));
        ElytraFreeze.N = var22_17;
        ElytraFreeze.R = new ElytraFreeze(var18Fixall);
        1137792767258728878L ^ var16;
        ElytraFreeze.o = SettingFactory.R(ElytraFreeze.R, "cancel-packet", false, null, null, (int)var0_14, var20_2, null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
        int n10 = 0;
        int n11 = byArray.length;
        char[] cArray = new char[n11];
        for (int i10 = 0; i10 < n11; ++i10) {
            char c10;
            int n12 = 0xFF & byArray[i10];
            if (n12 < 192) {
                cArray[n10++] = (char)n12;
                continue;
            }
            if (n12 < 224) {
                c10 = (char)((char)(n12 & 0x1F) << 6);
                n12 = byArray[++i10];
                c10 = (char)(c10 | (char)(n12 & 0x3F));
                cArray[n10++] = c10;
                continue;
            }
            if (i10 >= n11 - WatermarkWidget) continue;
            c10 = (char)((char)(n12 & 0xF) << 12);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F) << 6);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F));
            cArray[n10++] = c10;
        }
        return new String(cArray, 0, n10);
    }

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D68;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraFreeze", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            ElytraFreeze.d[n11] = ElytraFreeze.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraFreeze.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ElytraFreeze" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraFreeze.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

