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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class Sprint
extends ModuleBase {
    @NotNull
    public static final Sprint R;
    static final /* synthetic */ KProperty[] d;
    @NotNull
    private static final BooleanSetting n;
    private static boolean g;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;

    private Sprint(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x309231B5E259L;
        long cfr_ignored_0 = 0x1D3DDE1D0D955B88L ^ l10;
        super(l11, "sprint", CategoryRegistry.E(), null, 4, null);
    }

    private final boolean c(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1DD7C7C28593L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n12, this, d[0], (short)n13, n14);
    }

    public final boolean J() {
        return g;
    }

    public final void M(boolean bl2) {
        g = bl2;
    }

    @Flow(priority=10)
    private final void u(TickEvent tickEvent) {
        block27: {
            ClientPlayerEntity clientPlayerEntity;
            block30: {
                boolean bl2;
                long l10;
                block28: {
                    CallSite callSite;
                    block26: {
                        int n10;
                        int n11;
                        int n12;
                        block24: {
                            int n13;
                            int n14;
                            int n15;
                            block25: {
                                block22: {
                                    block23: {
                                        long l11;
                                        long l12 = l11 = b ^ 0x69FF3D4E496DL;
                                        l10 = l12 ^ 0x66CEF7253434L;
                                        long l13 = l12 ^ 0x16A6C6E4BD13L;
                                        long l14 = l12 ^ 0x415F9F9053EL;
                                        n15 = (int)(l14 >>> 32);
                                        n14 = (int)(l14 << 32 >>> 48);
                                        n13 = (int)(l14 << 48 >>> 48);
                                        long l15 = l12 ^ 0x46D8D7BA3E23L;
                                        n12 = (int)(l15 >>> 48);
                                        n11 = (int)(l15 << 16 >>> 32);
                                        n10 = (int)(l15 << 48 >>> 48);
                                        callSite = ReflectionInterop.a("A", (long)3975959281884618467L, (long)l11);
                                        try {
                                            bl2 = this.O(l13);
                                            if (callSite != null) break block22;
                                            if (bl2) break block23;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        return;
                                    }
                                    bl2 = g;
                                }
                                try {
                                    try {
                                        if (callSite != null) break block24;
                                        if (!bl2) break block25;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    g = false;
                                    return;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = MovementEngine.v.Y(n15, (short)n14, (short)n13);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (!bl2) break block27;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.c((char)n12, n11, n10);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            block29: {
                                try {
                                    try {
                                        try {
                                            if (callSite != null) break block28;
                                            if (!bl2) break block29;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = Mc.f(l10).isSubmergedInWater();
                                        if (callSite != null) break block28;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            clientPlayerEntity = Mc.f(l10);
                            if (callSite != null) break block30;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = clientPlayerEntity.isGliding();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl2) break block27;
                    clientPlayerEntity = Mc.f(l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity.setSprinting(true);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Sprint.b = KeyCombiner.a(2954777954218781171L, 6112334440450455974L, MethodHandles.lookup().lookupClass()).a(48890931031958L);
                    EnumHolder135 = var16 = Sprint.b ^ 56649007339531L;
                    var18Fixall = EnumHolder135 ^ 2800613279736L;
                    var20_2 = EnumHolder135 ^ 94317587685678L;
                    Sprint.f = new HashMap<K, V>(13);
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
                    var11_7 = "\u000f7\u00c0\u0000\u00af\u0099CY\u008e\u00ed4;b\u0087\u00d4\u000f(\u00c1R\u00a3x\u0018\u009c\u001dc2IL\u0087GZ\u00fd](\u00c1J@\u00bc\u00c7\u0093\u0091.&\u0018Cx\u0015\u00e1\u00dd\u0092\u00cd\u0081\u0097-1\u0096\u00e8";
                    var13_8 = "\u000f7\u00c0\u0000\u00af\u0099CY\u008e\u00ed4;b\u0087\u00d4\u000f(\u00c1R\u00a3x\u0018\u009c\u001dc2IL\u0087GZ\u00fd](\u00c1J@\u00bc\u00c7\u0093\u0091.&\u0018Cx\u0015\u00e1\u00dd\u0092\u00cd\u0081\u0097-1\u0096\u00e8".length();
                    var10_9 = 16;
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
                        var14_5[var12_6++] = Sprint.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        var11_7 = "Cb{1*\u00c4<W\u00f9\u001ai\u0088%<\u00dd\u00f2W\u0012\u007f\u00a1+e\u0005\u00fe\u0018\u0015d\u000e\u00de\u00b8W+wk\u00c4\u00cb\u00f3\u00bc\u0007\u0089\u00a0\u00c9Cc\u007f\u00d0U\u00b2\u001c";
                        var13_8 = "Cb{1*\u00c4<W\u00f9\u001ai\u0088%<\u00dd\u00f2W\u0012\u007f\u00a1+e\u0005\u00fe\u0018\u0015d\u000e\u00de\u00b8W+wk\u00c4\u00cb\u00f3\u00bc\u0007\u0089\u00a0\u00c9Cc\u007f\u00d0U\u00b2\u001c".length();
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
                        var14_5[var12_6++] = Sprint.b(var15_11).intern();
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
            Sprint.c = var14_5;
            Sprint.e = new String[4];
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
        var4_15 = -5822517604269410036L;
        var6_16 = var2_12.doFinal(new byte[]{(byte)(var4_15 >>> 56), (byte)(var4_15 >>> 48), (byte)(var4_15 >>> 40), (byte)(var4_15 >>> 32), (byte)(var4_15 >>> 24), (byte)(var4_15 >>> 16), (byte)(var4_15 >>> 8), (byte)var4_15});
        ** while (true)
        var0_14 = ((long)var6_16[0] & 255L) << 56 | ((long)var6_16[1] & 255L) << 48 | ((long)var6_16[WatermarkWidget] & 255L) << 40 | ((long)var6_16[3] & 255L) << 32 | ((long)var6_16[4] & 255L) << 24 | ((long)var6_16[5] & 255L) << 16 | ((long)var6_16[6] & 255L) << 8 | (long)var6_16[7] & 255L;
        var22_17 = new KProperty[1];
        7102395100368260124L ^ var16;
        6468788354008425847L ^ var16;
        var22_17[0] = Reflection.property1(new PropertyReference1Impl(Sprint.class, "pauseInWater", "getPauseInWater()Z", 0));
        Sprint.d = var22_17;
        Sprint.R = new Sprint(var20_2);
        3312961714182260573L ^ var16;
        Sprint.n = SettingFactory.R(Sprint.R, "pause-in-water", false, null, null, (int)var0_14, var18Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x741D;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Sprint", exception);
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
            Sprint.e[n11] = Sprint.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Sprint.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Sprint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Sprint.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

