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
import net.minecraft.network.packet.Packet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class PacketUtil03 {
    @NotNull
    private final Packet f;
    private final long C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public PacketUtil03(long a10, @NotNull Packet packet, long timestamp) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(packet, (String)((Object)PacketUtil03.a("o", (int)15498, (long)(0x945AF9BD22C482EL ^ a10))));
        this.f = packet;
        this.C = timestamp;
    }

    @NotNull
    public final Packet o() {
        return this.f;
    }

    public final long N() {
        return this.C;
    }

    @NotNull
    public final Packet J() {
        return this.f;
    }

    public final long i() {
        return this.C;
    }

    @NotNull
    public final PacketUtil03 Z(long a10, @NotNull Packet packet, long timestamp) {
        long l10 = (a10 = a ^ a10) ^ 0x4C865EB26966L;
        Intrinsics.checkNotNullParameter(packet, (String)((Object)PacketUtil03.a("o", (int)16069, (long)(0x7E292958C791A3D0L ^ a10))));
        return new PacketUtil03(l10, packet, timestamp);
    }

    public static PacketUtil03 l(long l10, PacketUtil03 p22, Packet packet, long l11, int n10, Object object) {
        int n11;
        long l12;
        block3: {
            block4: {
                l12 = (l10 = a ^ l10) ^ 0x7363F895C707L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3925821946646264568L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                packet = p22.f;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            l11 = p22.C;
        }
        return p22.Z(l12, packet, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x277830B4ED91L;
        long l11 = this.C;
        Packet packet = this.f;
        long cfr_ignored_0 = 0x194304A11CDC40A7L ^ l10;
        long cfr_ignoredFixall = 0x4CAB08E7751CF8BCL ^ l10;
        return "BTPacket(packet=" + packet + ", timestamp=" + l11 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x31F9EFA36C5L;
        int n10 = this.f.hashCode();
        n10 = n10 * (int)e + Long.hashCode(this.C);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                String string;
                block20: {
                    PacketUtil03 p22;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x792A0EB5393AL;
                                        string = "r8rjlb";
                                        try {
                                            try {
                                                object = this;
                                                if (string == null) break block16;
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
                                        if (string == null) break block18;
                                        if (object instanceof PacketUtil03) break block19;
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
                        p22 = (PacketUtil03)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.f, p22.f);
                                if (string == null) break block20;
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
                    long l10 = this.C - p22.C;
                    bl2 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                }
                try {
                    try {
                        if (string == null) break block22;
                        if (!bl2) break block23;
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
                    PacketUtil03.a = KeyCombiner.a(8408952959208404977L, 7519633350705520079L, MethodHandles.lookup().lookupClass()).a(106104738830357L);
                    PacketUtil03.d = new HashMap<K, V>(13);
                    var5 = PacketUtil03.a ^ 39317132160523L;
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
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u00e3\u00f8\u00db\u00aa\u00dd\u00e2\u00fe\u00e1\u008b\u00aa\u0083\u000f\u000bsD\u0003\u00eaG\u00cb\t)\u00da\u00fa\u00bck\u001bf\u00e9s\u00bf\u0097\u009f\u00c0N\u00c1F\u00fb\u00bf\u001d\u00c0 \u00d1\u00d2<#\u000e\u00f1!:\u0091\u00eeO\u00d5\u0006\u000f|\u00d8Jn$\u0080\u00b7\u00c2\u0095 6\u0080\u0010\u00a2e\u009d\u00e0r";
                    var13_6 = "\u00e3\u00f8\u00db\u00aa\u00dd\u00e2\u00fe\u00e1\u008b\u00aa\u0083\u000f\u000bsD\u0003\u00eaG\u00cb\t)\u00da\u00fa\u00bck\u001bf\u00e9s\u00bf\u0097\u009f\u00c0N\u00c1F\u00fb\u00bf\u001d\u00c0 \u00d1\u00d2<#\u000e\u00f1!:\u0091\u00eeO\u00d5\u0006\u000f|\u00d8Jn$\u0080\u00b7\u00c2\u0095 6\u0080\u0010\u00a2e\u009d\u00e0r".length();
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
                        var14_3[var12_4++] = PacketUtil03.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "fM\u0082[\u000e\u0081\u009fa\u009erCr\u0097\u00052\u00d9\u0010\"\u00ff\u009c\u0006\u000f\u007f\u00c1\u00ce\u00b7SA\u0080\u00aa|\u00e6\u00d0";
                        var13_6 = "fM\u0082[\u000e\u0081\u009fa\u009erCr\u0097\u00052\u00d9\u0010\"\u00ff\u009c\u0006\u000f\u007f\u00c1\u00ce\u00b7SA\u0080\u00aa|\u00e6\u00d0".length();
                        var10_7 = 16;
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
                        var14_3[var12_4++] = PacketUtil03.a(var15_9).intern();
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
            PacketUtil03.b = var14_3;
            PacketUtil03.c = new String[4];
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
        var2_12 = -7780573561468605796L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        PacketUtil03.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x13B4;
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
                throw new RuntimeException("su/catlean/PacketUtil03", exception);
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
            PacketUtil03.c[n11] = PacketUtil03.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PacketUtil03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PacketUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PacketUtil03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

