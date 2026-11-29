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
import su.catlean.ActivitySerializer;
import su.catlean.JsonUtil08;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil30;
import su.catlean.ReflectionInterop;
import su.catlean.DiscordActivity;

@Serializable
public final class ReflectionUtil49 {
    @NotNull
    public static final JsonUtil30 t;
    private final int I;
    @NotNull
    private final DiscordActivity v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil49(long a10, int pid, @NotNull DiscordActivity activity) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(activity, (String)((Object)ReflectionUtil49.a("c", (int)18091, (long)(0x2F48F1255A01EC2FL ^ a10))));
        this.I = pid;
        this.v = activity;
    }

    public final int w() {
        return this.I;
    }

    @NotNull
    public final DiscordActivity e() {
        return this.v;
    }

    public final int H() {
        return this.I;
    }

    @NotNull
    public final DiscordActivity x() {
        return this.v;
    }

    @NotNull
    public final ReflectionUtil49 x(long a10, int pid, @NotNull DiscordActivity activity) {
        long l10 = (a10 = a ^ a10) ^ 0x3E7DE7D7B85FL;
        Intrinsics.checkNotNullParameter(activity, (String)((Object)ReflectionUtil49.a("c", (int)17034, (long)(0x506193FFDA9156F3L ^ a10))));
        return new ReflectionUtil49(l10, pid, activity);
    }

    public static ReflectionUtil49 J(ReflectionUtil49 f42, long l10, int n10, DiscordActivity sm2, int n11, Object object) {
        int n12;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x4DD297371926L;
                CallSite callSite = ReflectionInterop.a("A", (long)-8175172743810144880L, (long)l10);
                try {
                    n12 = n11 & 1;
                    if (callSite != null) break block3;
                    if (n12 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = f42.I;
            }
            n12 = n11 & WatermarkWidget;
        }
        if (n12 != 0) {
            sm2 = f42.v;
        }
        return f42.x(l11, n10, sm2);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x544CFF2A1DDCL;
        long cfr_ignored_0 = 0x7CDF799525D64A6AL ^ l10;
        long cfr_ignoredFixall = 0x409D55843BB89A42L ^ l10;
        return "FrameArgs(pid=" + this.I + ", activity=" + this.v + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x62C414E97947L;
        int n10 = Integer.hashCode(this.I);
        n10 = n10 * (int)e + this.v.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    ReflectionUtil49 f42;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x1BBC8710B8FAL;
                                        callSite = ReflectionInterop.a("A", (long)-4653762602960907151L, (long)l10);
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
                                        if (object instanceof ReflectionUtil49) break block19;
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
                        f42 = (ReflectionUtil49)object;
                        try {
                            try {
                                bl2 = this.I;
                                if (callSite != null) break block20;
                                if (bl2 == f42.I) break block21;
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
                    bl2 = Intrinsics.areEqual(this.v, f42.v);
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

    @JvmStatic
    public static final void M(ReflectionUtil49 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.I);
        output.encodeSerializableElement(serialDesc, 1, ActivitySerializer.L, self.v);
    }

    public ReflectionUtil49(int seen0, int pid, DiscordActivity activity, SerializationConstructorMarker serializationConstructorMarker, long a10) {
        a10 = a ^ a10;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil08.i.getDescriptor());
        }
        this.I = pid;
        this.v = activity;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil49.a = KeyCombiner.a(4952539322278030992L, 8920490087167769036L, MethodHandles.lookup().lookupClass()).a(87773800314524L);
                    ReflectionUtil49.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil49.a ^ 26335909639062L;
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
                    var11_5 = "{\u000e\u00cd\u00ee\u0094\u0006.f\u00bby\u00e1\u00e1s\u00eaUp%\u0082\u0095\u00d7\u0011\u0000\u001b\u0082\u0089\u008d\u0002\u0003\u00d6\u000fW? \u00fc\u00d2\\\u00e9\u0019(\u00c6\u00ba7:\u000f\u00e35\u009c\u000eB\u008eV|\u0007\u00c8\u00fcV\u0012\u00d8,\u0092\u00f7KT`\u000e";
                    var13_6 = "{\u000e\u00cd\u00ee\u0094\u0006.f\u00bby\u00e1\u00e1s\u00eaUp%\u0082\u0095\u00d7\u0011\u0000\u001b\u0082\u0089\u008d\u0002\u0003\u00d6\u000fW? \u00fc\u00d2\\\u00e9\u0019(\u00c6\u00ba7:\u000f\u00e35\u009c\u000eB\u008eV|\u0007\u00c8\u00fcV\u0012\u00d8,\u0092\u00f7KT`\u000e".length();
                    var10_7 = 32;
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
                        var14_3[var12_4++] = ReflectionUtil49.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "2N\u0081B&H!\u007fY\u009d\u00fc'\u00e3(bJ\u00a9\u00ad\u00ef\u00a3\u0081\u00cf8\u00c0\u00a9\u008a4#]\u00c3\u00a8\u00cc\u0018KX\"q\u00f2^|m@\u00af\u00d0s\u008f\u00f8\u00a0\u00eaK#S\u009f{y,\u00b9";
                        var13_6 = "2N\u0081B&H!\u007fY\u009d\u00fc'\u00e3(bJ\u00a9\u00ad\u00ef\u00a3\u0081\u00cf8\u00c0\u00a9\u008a4#]\u00c3\u00a8\u00cc\u0018KX\"q\u00f2^|m@\u00af\u00d0s\u008f\u00f8\u00a0\u00eaK#S\u009f{y,\u00b9".length();
                        var10_7 = 32;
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
                        var14_3[var12_4++] = ReflectionUtil49.a(var15_9).intern();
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
            ReflectionUtil49.b = var14_3;
            ReflectionUtil49.c = new String[4];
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
        var2_12 = 4223174858605890186L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil49.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ReflectionUtil49.t = new JsonUtil30(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x447;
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
                throw new RuntimeException("su/catlean/ReflectionUtil49", exception);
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
            ReflectionUtil49.c[n11] = ReflectionUtil49.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil49.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil49" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil49.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

