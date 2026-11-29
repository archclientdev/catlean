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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.IPCUser;
import su.catlean.JsonUtil20;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil28;
import su.catlean.JsonUtil32;
import su.catlean.ReflectionInterop;

@Serializable
public final class PacketData {
    @NotNull
    public static final JsonUtil20 f;
    @Nullable
    private final IPCUser D;
    @Nullable
    private final Integer t;
    @Nullable
    private final String r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;

    public PacketData(@Nullable IPCUser user, @Nullable Integer code, @Nullable String message) {
        this.D = user;
        this.t = code;
        this.r = message;
    }

    @Nullable
    public final IPCUser o() {
        return this.D;
    }

    @Nullable
    public final Integer w() {
        return this.t;
    }

    @Nullable
    public final String j() {
        return this.r;
    }

    @Nullable
    public final IPCUser W() {
        return this.D;
    }

    @Nullable
    public final Integer P() {
        return this.t;
    }

    @Nullable
    public final String q() {
        return this.r;
    }

    @NotNull
    public final PacketData N(@Nullable IPCUser user, @Nullable Integer code, @Nullable String message) {
        return new PacketData(user, code, message);
    }

    public static PacketData H(PacketData g22, IPCUser ex2, Integer n10, String string, int n11, Object object, long l10) {
        int n12;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        l10 = a ^ l10;
                        callSite = ReflectionInterop.a("A", (long)-8639156000522657024L, (long)l10);
                        try {
                            n12 = n11 & 1;
                            if (callSite != null) break block5;
                            if (n12 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ex2 = g22.D;
                    }
                    n12 = n11 & WatermarkWidget;
                }
                try {
                    if (callSite != null) break block7;
                    if (n12 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = g22.t;
            }
            n12 = n11 & 4;
        }
        if (n12 != 0) {
            string = g22.r;
        }
        return g22.N(ex2, n10, string);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x318AF15D15C7L;
        String string = this.r;
        Integer n10 = this.t;
        IPCUser ex2 = this.D;
        long cfr_ignored_0 = 0x48E10E3D99569715L ^ l10;
        long cfr_ignoredFixall = 0x5A946374469BCF34L ^ l10;
        long cfr_ignored_2 = 0x60A20481BA69B117L ^ l10;
        return "PacketData(user=" + ex2 + ", code=" + n10 + ", message=" + string + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        block20: {
            String string;
            block18: {
                block19: {
                    int n13;
                    int n14;
                    CallSite callSite;
                    long l10;
                    block17: {
                        Integer n15;
                        block15: {
                            block16: {
                                int n16;
                                block14: {
                                    IPCUser ex2;
                                    block12: {
                                        block13: {
                                            l10 = a ^ 0x69ACCE5B8A3CL;
                                            callSite = ReflectionInterop.a("A", (long)-2255562619876947031L, (long)l10);
                                            try {
                                                try {
                                                    ex2 = this.D;
                                                    if (callSite != null) break block12;
                                                    if (ex2 != null) break block13;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                n16 = 0;
                                                break block14;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        ex2 = this.D;
                                    }
                                    n16 = ex2.hashCode();
                                }
                                n12 = n16;
                                try {
                                    try {
                                        long cfr_ignored_0 = 0xC9932E32776052EL ^ l10;
                                        n14 = n12 * 31;
                                        n15 = this.t;
                                        if (callSite != null) break block15;
                                        if (n15 != null) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n13 = 0;
                                    break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n15 = this.t;
                        }
                        n13 = ((Object)n15).hashCode();
                    }
                    n12 = n14 + n13;
                    try {
                        try {
                            long cfr_ignoredFixall = 0x1F53C426C0B188EDL ^ l10;
                            n11 = n12 * 31;
                            string = this.r;
                            if (callSite != null) break block18;
                            if (string != null) break block19;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                string = this.r;
            }
            n10 = string.hashCode();
        }
        n12 = n11 + n10;
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                CallSite callSite;
                block26: {
                    PacketData g22;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x5FF057AA8784L;
                                                callSite = ReflectionInterop.a("A", (long)-1366112531707017711L, (long)l10);
                                                try {
                                                    try {
                                                        object = this;
                                                        if (callSite != null) break block20;
                                                        if (object != other) break block21;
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
                                                if (callSite != null) break block22;
                                                if (object instanceof PacketData) break block23;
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
                                g22 = (PacketData)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.D, g22.D);
                                        if (callSite != null) break block24;
                                        if (bl2) break block25;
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
                            bl2 = Intrinsics.areEqual(this.t, g22.t);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (bl2) break block27;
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
                    bl2 = Intrinsics.areEqual(this.r, g22.r);
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (bl2) break block29;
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
    public static final void F(PacketData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, JsonUtil28.I, self.D);
        output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.t);
        output.encodeNullableSerializableElement(serialDesc, WatermarkWidget, StringSerializer.INSTANCE, self.r);
    }

    public PacketData(int seen0, IPCUser user, Integer code, long a10, String message, SerializationConstructorMarker serializationConstructorMarker) {
        if (PacketData.b("t", (int)3868, (long)(0x3657ED96C891CB89L ^ (a10 = a ^ a10))) != (PacketData.b("t", (int)629, (long)(0x3DAB0CBFEBE546E1L ^ a10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)PacketData.b("t", (int)629, (long)(0x3DAB0CBFEBE546E1L ^ a10)), JsonUtil32.T.getDescriptor());
        }
        this.D = user;
        this.t = code;
        this.r = message;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    PacketData.a = KeyCombiner.a(6012741875615946283L, 9126543913604448879L, MethodHandles.lookup().lookupClass()).a(270526841278812L);
                    PacketData.d = new HashMap<K, V>(13);
                    var11 = PacketData.a ^ 18075744355435L;
                    var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var20_3 = new String[3];
                    var18_4 = 0;
                    var17_5 = "\u00b1\u001f\u009d\u00f4\u00b0L;/\u00cd\u00bfh\u0002=\u0099\u00db\u00caE\u001e \u00f1\u0018\u009d%\u008f\u0016\u00d2\u00f1\u0099\u00a2\u00c5\u00d5>J\u008b\u0097P2\u0000\u00fe\u0097\u0018%\u00a2b\u009e\u0010\u00aa\u00eaI/\u00e2n\u00d8S\u00aek _qE\u00f5\u00c2cD\u008b\u0010\u00b7T\u00ac\u00f9!Uj\u00b0\u0000[\u009d#E\u0006\u0081\u00c3";
                    var19_6 = "\u00b1\u001f\u009d\u00f4\u00b0L;/\u00cd\u00bfh\u0002=\u0099\u00db\u00caE\u001e \u00f1\u0018\u009d%\u008f\u0016\u00d2\u00f1\u0099\u00a2\u00c5\u00d5>J\u008b\u0097P2\u0000\u00fe\u0097\u0018%\u00a2b\u009e\u0010\u00aa\u00eaI/\u00e2n\u00d8S\u00aek _qE\u00f5\u00c2cD\u008b\u0010\u00b7T\u00ac\u00f9!Uj\u00b0\u0000[\u009d#E\u0006\u0081\u00c3".length();
                    var16_7 = 40;
                    var15_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl22:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = PacketData.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var15_8;
                    var21_9 = var13Fixall.doFinal(var17_5.substring(Internal36, Internal36 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                PacketData.b = var20_3;
                PacketData.c = new String[3];
                PacketData.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u009dC\u0084@\u00af\u001ek\u00e64\u0083\u00b6,$G\u00b9C";
                var5_15 = "\u009dC\u0084@\u00af\u001ek\u00e64\u0083\u00b6,$G\u00b9C".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_12;
                    RenderUtil08 = var3_13++;
                    ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl58:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00f0|(\u00e7M\u00f5\u00ea\\\u0086\u001f\u008a\u00f9\u0092\u00cf\u00b8J";
                    var5_15 = "\u00f0|(\u00e7M\u00f5\u00ea\\\u0086\u001f\u008a\u00f9\u0092\u00cf\u00b8J".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_12;
                        RenderUtil08 = var3_13++;
                        ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl71:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = ItemUtil10;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl84:
                // 1 sources

                ** continue;
            }
        }
        PacketData.e = var6_12;
        PacketData.g = new Integer[4];
        PacketData.f = new JsonUtil20(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3FFD;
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
                throw new RuntimeException("su/catlean/PacketData", exception);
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
            PacketData.c[n11] = PacketData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PacketData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PacketData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4ECC;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PacketData", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PacketData.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PacketData.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PacketData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PacketData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(PacketData.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

