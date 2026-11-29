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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class LambdaFn36
extends SettingBase {
    @NotNull
    private final Json M;
    private static String W;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long j;

    public LambdaFn36(short a10, @NotNull String id2, short a11, int a12, @NotNull SettingGroup defaultValue, @NotNull Function0 visible) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x6A4A5E81E064L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn36.b("q", (int)23095, (long)(0x28FCD56DD1DEA4BDL ^ l10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn36.b("q", (int)21291, (long)(0x12FBD276C0042DA7L ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn36.b("q", (int)3747, (long)(0x261BDEE958AA7028L ^ l10))));
        super(id2, defaultValue, null, l11, null, visible, (int)j, null);
        this.M = JsonKt.Json$default(null, LambdaFn36::B, 1, null);
    }

    public /* synthetic */ zk(byte by2, int n10, String string, SettingGroup pj2, Function0 function0, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x7955F354B686L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        if ((n11 & 4) != 0) {
            function0 = LambdaFn36::W;
        }
        this((short)n13, string, (short)n14, n15, pj2, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn36.b("q", (int)31116, (long)(0x7FE4FB7A3525084DL ^ a10))));
        this.v(this.x());
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x4ABA30D6706FL;
        long cfr_ignored_0 = 0x17F868E6E64D8E7CL ^ l10;
        return "group-" + this.M();
    }

    private static final boolean W() {
        return true;
    }

    private static final Unit B(JsonBuilder jsonBuilder) {
        long l10 = b ^ 0x6354E17F8BC6L;
        long cfr_ignored_0 = 0x71EFDE82563D6986L ^ l10;
        Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public static void S(String string) {
        W = string;
    }

    public static String E() {
        return W;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn36.b = KeyCombiner.a(4197267893598610688L, 1042253461009452463L, MethodHandles.lookup().lookupClass()).a(93611637311384L);
                    var14 = LambdaFn36.b ^ 103024888811335L;
                    LambdaFn36.i = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", "oIz3wc", (long)-1710576479988720423L, (long)var14);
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
                    var9_5 = "\u0014\u00fd\u00a4\u00a5\u00b7\u00b1\u00a5\u00e3B\u00d0y\u00ea\u00d7F\u00cd\u0002 /\u00c9?u\u0080K\u0084{E)\u0016\u009a\u0086\u00d6Z;d,W#\u0006\u00f2\u001f\u00dc\u00c0\u00f2g{\u009aGF\u00e1\u0010\u0006\u0016~\u00c8,%|`\u00bd\u00ff8G\u0098\u00b2\u0093\u00fa\u0010\u0007.a\u00c2\u00aa\u00fb\u0095Ga\u00dd\fn3\u00b6\u009bj";
                    var11_6 = "\u0014\u00fd\u00a4\u00a5\u00b7\u00b1\u00a5\u00e3B\u00d0y\u00ea\u00d7F\u00cd\u0002 /\u00c9?u\u0080K\u0084{E)\u0016\u009a\u0086\u00d6Z;d,W#\u0006\u00f2\u001f\u00dc\u00c0\u00f2g{\u009aGF\u00e1\u0010\u0006\u0016~\u00c8,%|`\u00bd\u00ff8G\u0098\u00b2\u0093\u00fa\u0010\u0007.a\u00c2\u00aa\u00fb\u0095Ga\u00dd\fn3\u00b6\u009bj".length();
                    var8_7 = 16;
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
                        var12_3[var10_4++] = LambdaFn36.b(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "j\u00ce\u0016$M\u00f0B\u00964G\f\u00a2\b\u0003\u00b19\u0080\u0086\u001exh\u0017\u00ad\u007f\u0001\u00b8m\u0080d\u00c1\u00ba\f\u0010q:b\u00a9\u00a6c\u0080g\u00b9\u00c3Y\u00c5\u00a2\u0001EU";
                        var11_6 = "j\u00ce\u0016$M\u00f0B\u00964G\f\u00a2\b\u0003\u00b19\u0080\u0086\u001exh\u0017\u00ad\u007f\u0001\u00b8m\u0080d\u00c1\u00ba\f\u0010q:b\u00a9\u00a6c\u0080g\u00b9\u00c3Y\u00c5\u00a2\u0001EU".length();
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
                        var12_3[var10_4++] = LambdaFn36.b(var13_9).intern();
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
            LambdaFn36.d = var12_3;
            LambdaFn36.h = new String[6];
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
        var2_12 = -6989825466485980441L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn36.j = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4DAE;
        if (h[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn36", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            LambdaFn36.h[n11] = LambdaFn36.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn36.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn36" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn36.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

