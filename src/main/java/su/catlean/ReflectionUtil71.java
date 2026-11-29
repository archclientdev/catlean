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
import su.catlean.JsonUtil21;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil44;

@Serializable
public final class ReflectionUtil71 {
    @NotNull
    public static final JsonUtil44 i;
    @NotNull
    private final String y;
    @NotNull
    private final String A;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil71(long a10, @NotNull String label, @NotNull String url) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(label, (String)((Object)ReflectionUtil71.a("p", (int)13075, (long)(0x205A629B6AC588A7L ^ a10))));
        Intrinsics.checkNotNullParameter(url, (String)((Object)ReflectionUtil71.a("p", (int)19669, (long)(0x1A217CC05A437764L ^ a10))));
        this.y = label;
        this.A = url;
    }

    @NotNull
    public final String Z() {
        return this.y;
    }

    @NotNull
    public final String y() {
        return this.A;
    }

    @NotNull
    public final String R() {
        return this.y;
    }

    @NotNull
    public final String W() {
        return this.A;
    }

    @NotNull
    public final ReflectionUtil71 o(char a10, int a11, @NotNull String label, @NotNull String url, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0xFC184AC6D79L;
        Intrinsics.checkNotNullParameter(label, (String)((Object)ReflectionUtil71.a("p", (int)20833, (long)(0x53EE0172D37BAFD1L ^ l10))));
        Intrinsics.checkNotNullParameter(url, (String)((Object)ReflectionUtil71.a("p", (int)8830, (long)(0x4F228D3959C7DCCCL ^ l10))));
        return new ReflectionUtil71(l11, label, url);
    }

    public static ReflectionUtil71 I(ReflectionUtil71 h92, String string, String string2, int n10, Object object, long l10) {
        int n11;
        int n12;
        int n13;
        int n14;
        block3: {
            block4: {
                long l11 = (l10 = a ^ l10) ^ 0x7DE6EC35771BL;
                n14 = (int)(l11 >>> 48);
                n13 = (int)(l11 << 16 >>> 32);
                n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-2785609425612430453L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = h92.y;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            string2 = h92.A;
        }
        return h92.o((char)n14, n13, string, string2, (char)n12);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x64F8B3FBDCD3L;
        long cfr_ignored_0 = 0x1E40BDD343F1C6D3L ^ l10;
        long cfr_ignoredFixall = 0x1685B1C6E03EC81FL ^ l10;
        return "ActivityButton(label=" + this.y + ", url=" + this.A + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x38B396A2F936L;
        int n10 = this.y.hashCode();
        n10 = n10 * (int)e + this.A.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                boolean bl3;
                block20: {
                    ReflectionUtil71 h92;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x117A2883F1FCL;
                                        bl3 = false;
                                        try {
                                            try {
                                                object = this;
                                                if (bl3) break block16;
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
                                        if (bl3) break block18;
                                        if (object instanceof ReflectionUtil71) break block19;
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
                        h92 = (ReflectionUtil71)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.y, h92.y);
                                if (bl3) break block20;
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
                    bl2 = Intrinsics.areEqual(this.A, h92.A);
                }
                try {
                    try {
                        if (bl3) break block22;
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
    public static final void R(ReflectionUtil71 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.y);
        output.encodeStringElement(serialDesc, 1, self.A);
    }

    public ReflectionUtil71(int seen0, String label, String url, SerializationConstructorMarker serializationConstructorMarker, long a10) {
        a10 = a ^ a10;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil21.M.getDescriptor());
        }
        this.y = label;
        this.A = url;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil71.a = KeyCombiner.a(1069857462619620233L, 4016398213154739606L, MethodHandles.lookup().lookupClass()).a(175591184724993L);
                    ReflectionUtil71.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil71.a ^ 53972387392556L;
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
                    var11_5 = "\u008c[\u00bc\n\u00f2\u0011\u0012Tqd\u0011\u00d84\u008e\u00b7\u00f4\u00106q\u009f2d\u00fa\u0098\u009e\u00e7\u00f8aVh?Y\u0011\u0010\u0010#'\u00ba\u00ee\bEn\u0095\u0012y-\u00fe\u00d0\u000b\n\u0010cv\u00b1N[\u00b6G\u00b4\u00d3:\u0093\u00c1\u00fa\u00c0\\\u008b";
                    var13_6 = "\u008c[\u00bc\n\u00f2\u0011\u0012Tqd\u0011\u00d84\u008e\u00b7\u00f4\u00106q\u009f2d\u00fa\u0098\u009e\u00e7\u00f8aVh?Y\u0011\u0010\u0010#'\u00ba\u00ee\bEn\u0095\u0012y-\u00fe\u00d0\u000b\n\u0010cv\u00b1N[\u00b6G\u00b4\u00d3:\u0093\u00c1\u00fa\u00c0\\\u008b".length();
                    var10_7 = 16;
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
                        var14_3[var12_4++] = ReflectionUtil71.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "]t\u00d2gE\f\u00a9\u00b3\u00cd\u00af\u001d\u00c0\u00d0u!\u0003(L\\\u001e\u00df\u00c9\u00be\u00d8\u0007\u00eekE\u00ae\u00f3f\u001f2m8'\u008a.\u00e9rW\u00a3\u00c5\u00b2o\u00149_53I(\u00a0\u0000\u0087[*";
                        var13_6 = "]t\u00d2gE\f\u00a9\u00b3\u00cd\u00af\u001d\u00c0\u00d0u!\u0003(L\\\u001e\u00df\u00c9\u00be\u00d8\u0007\u00eekE\u00ae\u00f3f\u001f2m8'\u008a.\u00e9rW\u00a3\u00c5\u00b2o\u00149_53I(\u00a0\u0000\u0087[*".length();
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
                        var14_3[var12_4++] = ReflectionUtil71.a(var15_9).intern();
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
            ReflectionUtil71.b = var14_3;
            ReflectionUtil71.c = new String[6];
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
        var2_12 = 7916361297479366120L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil71.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ReflectionUtil71.i = new JsonUtil44(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x79B0;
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
                throw new RuntimeException("su/catlean/ReflectionUtil71", exception);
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
            ReflectionUtil71.c[n11] = ReflectionUtil71.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil71.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil71" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil71.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

