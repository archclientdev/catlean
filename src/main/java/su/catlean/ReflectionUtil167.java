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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil38;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil55;

@Serializable
public final class ReflectionUtil167 {
    @NotNull
    public static final JsonUtil38 B;
    @NotNull
    private final String p;
    @NotNull
    private final String j;
    private static String[] e;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long f;

    public ReflectionUtil167(@NotNull String id2, long a10, @NotNull String value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ReflectionUtil167.a("w", (int)25020, (long)(0x34169BD32EAB0F19L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil167.a("w", (int)11050, (long)(0x381BA7DA7259458BL ^ a10))));
        this.p = id2;
        this.j = value;
    }

    @NotNull
    public final String d() {
        return this.p;
    }

    @NotNull
    public final String n() {
        return this.j;
    }

    @NotNull
    public final String s() {
        return this.p;
    }

    @NotNull
    public final String L() {
        return this.j;
    }

    @NotNull
    public final ReflectionUtil167 A(@NotNull String id2, @NotNull String value, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2F22C12C2312L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ReflectionUtil167.a("w", (int)18006, (long)(0x7CF9C02BDA185690L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil167.a("w", (int)21524, (long)(0x2DA5B77D0B2444D3L ^ a10))));
        return new ReflectionUtil167(id2, l10, value);
    }

    public static ReflectionUtil167 d(long l10, ReflectionUtil167 x62, String string, String string2, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0xDAA75891E94L;
                CallSite callSite = ReflectionInterop.a("A", (long)8538753686869270443L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = x62.p;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            string2 = x62.j;
        }
        return x62.A(string, string2, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7EA98B14CB55L;
        long cfr_ignored_0 = 0x42AFFAD6CD8323B8L ^ l10;
        long cfr_ignoredFixall = 0x1D43CCBCC2E237D0L ^ l10;
        return "SettingValue(id=" + this.p + ", value=" + this.j + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x8785A1344F4L;
        int n10 = this.p.hashCode();
        n10 = n10 * (int)f + this.j.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                int n10;
                block20: {
                    ReflectionUtil167 x62;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0xF07D7B21FFDL;
                                        n10 = 109;
                                        try {
                                            try {
                                                object = this;
                                                if (n10 == 0) break block16;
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
                                        if (n10 == 0) break block18;
                                        if (object instanceof ReflectionUtil167) break block19;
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
                        x62 = (ReflectionUtil167)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.p, x62.p);
                                if (n10 == 0) break block20;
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
                    bl2 = Intrinsics.areEqual(this.j, x62.j);
                }
                try {
                    try {
                        if (n10 == 0) break block22;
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

    @JvmStatic
    public static final void u(ReflectionUtil167 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.p);
        output.encodeStringElement(serialDesc, 1, self.j);
    }

    public ReflectionUtil167(short a10, int seen0, String id2, String value, SerializationConstructorMarker serializationConstructorMarker, int a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, z.v.getDescriptor());
        }
        this.p = id2;
        this.j = value;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil167.a = KeyCombiner.a(4628347659628762498L, 241672315557103374L, MethodHandles.lookup().lookupClass()).a(24164262787271L);
                    var14 = ReflectionUtil167.a ^ 28556923556933L;
                    ReflectionUtil167.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new String[4], (long)577963924921436025L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[6];
                    var10_4 = 0;
                    var9_5 = "\u00c8b\b\u00c8t\u008f8\u00fc\u00d8|\u00948g\u0099\u00b4e=d\u0088G\u00e11\u0006\u00d7#\u00e2\u0019\fY\u00a9\u00a56\u000b\u0015CL\u00cf\u00dd\u00c1\u000f\u0010\u0006F\u00a2}\u00cc\u0093\u0018f3\u0080\u0006\u00f5\u0017\u00aa+\u009d\u0010\u00f8P\u0012\u00b3\u0012\u00c6Gy\u0004\u0013z\u00ff\u00e4\u00b2fw\u0010\u00f3\u00c0\u0016y\b\u00bc\u00f8\u00bfM\u00be\u00cbe\n\u0006\u0013\u00ae";
                    var11_6 = "\u00c8b\b\u00c8t\u008f8\u00fc\u00d8|\u00948g\u0099\u00b4e=d\u0088G\u00e11\u0006\u00d7#\u00e2\u0019\fY\u00a9\u00a56\u000b\u0015CL\u00cf\u00dd\u00c1\u000f\u0010\u0006F\u00a2}\u00cc\u0093\u0018f3\u0080\u0006\u00f5\u0017\u00aa+\u009d\u0010\u00f8P\u0012\u00b3\u0012\u00c6Gy\u0004\u0013z\u00ff\u00e4\u00b2fw\u0010\u00f3\u00c0\u0016y\b\u00bc\u00f8\u00bfM\u00be\u00cbe\n\u0006\u0013\u00ae".length();
                    var8_7 = 40;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = ReflectionUtil167.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00fe+\u00fc\u00ea\u000fP+\u00a2\u0016\u00a4~\u008eB}\u0017\u00cb\u00c5\u00d6\u009e\u0089\u00c3P=n\u0081!@y\u0010H\u0004\u008e\u0010\u0094\u0093\u00a5a\u0011?\u0002\u0087\"Y\u0088\u0016-\u00a2\u00ba\u0018";
                        var11_6 = "\u00fe+\u00fc\u00ea\u000fP+\u00a2\u0016\u00a4~\u008eB}\u0017\u00cb\u00c5\u00d6\u009e\u0089\u00c3P=n\u0081!@y\u0010H\u0004\u008e\u0010\u0094\u0093\u00a5a\u0011?\u0002\u0087\"Y\u0088\u0016-\u00a2\u00ba\u0018".length();
                        var8_7 = 32;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = ReflectionUtil167.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl52:
                    // 1 sources

                    ** continue;
                }
            }
            ReflectionUtil167.b = var12_3;
            ReflectionUtil167.c = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -1020329041758403957L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil167.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ReflectionUtil167.B = new JsonUtil38(null);
    }

    public static void I(String[] stringArray) {
        e = stringArray;
    }

    public static String[] O() {
        return e;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2438;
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
                throw new RuntimeException("su/catlean/ReflectionUtil167", exception);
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
            ReflectionUtil167.c[n11] = ReflectionUtil167.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil167.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil167" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil167.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

