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

import java.awt.Color;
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
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class WorldUtil05 {
    @NotNull
    private final BlockPos n;
    @NotNull
    private final Color C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public WorldUtil05(@NotNull BlockPos pos, @NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil05.a("z", (int)29950, (long)(0x4E59B04BADCD88E9L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)WorldUtil05.a("z", (int)10236, (long)(0x54AB8E803E78DBE8L ^ a10))));
        this.n = pos;
        this.C = color;
    }

    @NotNull
    public final BlockPos W() {
        return this.n;
    }

    @NotNull
    public final Color x() {
        return this.C;
    }

    @NotNull
    public final BlockPos V() {
        return this.n;
    }

    @NotNull
    public final Color y() {
        return this.C;
    }

    @NotNull
    public final WorldUtil05 Z(short a10, @NotNull BlockPos pos, int a11, char a12, @NotNull Color color) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x4C3EAC5816A4L;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil05.a("z", (int)14945, (long)(0x31DDEB77DDD6C7EAL ^ l10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)WorldUtil05.a("z", (int)19388, (long)(0x2C6D22F064063631L ^ l10))));
        return new WorldUtil05(pos, color, l11);
    }

    public static /* synthetic */ WorldUtil05 T(WorldUtil05 mo2, BlockPos blockPos, Color color, int n10, Object object, long l10) {
        int n11;
        int n12;
        int n13;
        int n14;
        block3: {
            block4: {
                long l11 = (l10 = a ^ l10) ^ 0x68E87E275BC2L;
                n14 = (int)(l11 >>> 48);
                n13 = (int)(l11 << 16 >>> 32);
                n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)4550239533093124475L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                blockPos = mo2.n;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            color = mo2.C;
        }
        return mo2.Z((short)n14, blockPos, n13, (char)n12, color);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2482C7FAC163L;
        long cfr_ignored_0 = 0x79E2870B1769F728L ^ l10;
        long cfr_ignoredFixall = 0x3DB49F0F37FF1972L ^ l10;
        return "SearchBlock(pos=" + this.n + ", color=" + this.C + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x43DF43AE6D0BL;
        int n10 = this.n.hashCode();
        n10 = n10 * (int)e + this.C.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    WorldUtil05 mo2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x415FCA04AEDL;
                                        callSite = ReflectionInterop.a("A", (long)-2580299478033065362L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
                                                if (object != other) break block17;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return true;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    object = other;
                                }
                                try {
                                    try {
                                        if (callSite != null) break block18;
                                        if (object instanceof WorldUtil05) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            object = other;
                        }
                        mo2 = (WorldUtil05)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.n, mo2.n);
                                if (callSite != null) break block20;
                                if (bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Intrinsics.areEqual(this.C, mo2.C);
                }
                try {
                    try {
                        if (callSite != null) break block22;
                        if (bl2) break block23;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    WorldUtil05.a = KeyCombiner.a(6506162490136500652L, 4705672478153672420L, MethodHandles.lookup().lookupClass()).a(77538032129600L);
                    WorldUtil05.d = new HashMap<K, V>(13);
                    var5 = WorldUtil05.a ^ 114525466674269L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "ST\u0018\u00ef\u00c9\u0098t\u00e0z\u00ee+\u00e4=!_\u001a\u00c9\u0019?\b\u00f30\u00e7\u0010\u001a\u00f8\n\u00b20~\u00a0\u0012\u0096l\u00fa\u00e0\u00fb)\u00a2`\u0010\u009a\u001b\u0082\u0086\u00ec\u00ef\u0004\u00c1\u00bd\bG`\u0015\u00ad#\u0004\u0010\u00e6X\u009ej\u0084\u00af\u0007c\u0010q XS\u00fe\u0017\u001e\u0010$\u0018\u0089\u00a7\\8\u008b\u00f1\u00b5^y&Kx>\u00f8";
                    var13_6 = "ST\u0018\u00ef\u00c9\u0098t\u00e0z\u00ee+\u00e4=!_\u001a\u00c9\u0019?\b\u00f30\u00e7\u0010\u001a\u00f8\n\u00b20~\u00a0\u0012\u0096l\u00fa\u00e0\u00fb)\u00a2`\u0010\u009a\u001b\u0082\u0086\u00ec\u00ef\u0004\u00c1\u00bd\bG`\u0015\u00ad#\u0004\u0010\u00e6X\u009ej\u0084\u00af\u0007c\u0010q XS\u00fe\u0017\u001e\u0010$\u0018\u0089\u00a7\\8\u008b\u00f1\u00b5^y&Kx>\u00f8".length();
                    var10_7 = 40;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = WorldUtil05.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00cd\u00fdY\u00c9a\u00ba\u00a8\u00969A&\n\u00e6\u00b4$a_\u00fc\f\u0006\u00dcT\u00d1\u00f2\u0010\u00fbD\u00e8O\u00ea\u00e3\u00a9\u00f6\fm\u00187\u00a5\u0012\u00ae\u00a1";
                        var13_6 = "\u00cd\u00fdY\u00c9a\u00ba\u00a8\u00969A&\n\u00e6\u00b4$a_\u00fc\f\u0006\u00dcT\u00d1\u00f2\u0010\u00fbD\u00e8O\u00ea\u00e3\u00a9\u00f6\fm\u00187\u00a5\u0012\u00ae\u00a1".length();
                        var10_7 = 24;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = WorldUtil05.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl51:
                    // 1 sources

                    ** continue;
                }
            }
            WorldUtil05.b = var14_3;
            WorldUtil05.c = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -1840113681643589196L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        WorldUtil05.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xFB4;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WorldUtil05", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            WorldUtil05.c[n11] = WorldUtil05.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil05.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/WorldUtil05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil05.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

