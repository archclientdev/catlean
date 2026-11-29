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
import su.catlean.Bind;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class LambdaFn30
extends SettingBase {
    @NotNull
    private final Json x;
    private static boolean s;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long j;

    public LambdaFn30(long a10, @NotNull String id2, @NotNull Bind defaultValue, @NotNull Function0 visible) {
        long l10 = (a10 = b ^ a10) ^ 0x432DBB5C3660L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn30.b("l", (int)28216, (long)(0x69031E9755A7F6CL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn30.b("l", (int)11974, (long)(0x4A5AC86D96E6BF90L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn30.b("l", (int)19353, (long)(0x354239A87E8DDACCL ^ a10))));
        super(id2, defaultValue, null, l10, null, visible, (int)j, null);
        this.x = JsonKt.Json$default(null, LambdaFn30::C, 1, null);
    }

    public /* synthetic */ z7(String string, Bind n_2, short s10, short s11, Function0 function0, int n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x68139AAF3926L;
        if ((n10 & 4) != 0) {
            function0 = LambdaFn30::w;
        }
        this(l11, string, n_2, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn30.b("l", (int)27400, (long)(0x1DFC34F7F9F52317L ^ a10))));
        Json json = this.x;
        String string = setting;
        boolean bl2 = false;
        json.getSerializersModule();
        this.v(json.decodeFromString(Bind.H.Q(), string));
    }

    @NotNull
    public String toString() {
        Json json = this.x;
        Object object = this.B();
        boolean bl2 = false;
        json.getSerializersModule();
        return json.encodeToString(Bind.H.Q(), object);
    }

    private static final boolean w() {
        return true;
    }

    private static final Unit C(JsonBuilder jsonBuilder) {
        long l10 = b ^ 0x7295611B0922L;
        long cfr_ignored_0 = 0x9A1507EC4DBDE32L ^ l10;
        Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public static void Z(boolean bl2) {
        s = bl2;
    }

    public static boolean I() {
        return s;
    }

    public static boolean q() {
        boolean bl2 = LambdaFn30.I();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw LambdaFn30.b(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn30.b = KeyCombiner.a(-776343161700709565L, 2434036357614093960L, MethodHandles.lookup().lookupClass()).a(109318549598554L);
                    var14 = LambdaFn30.b ^ 43305853165261L;
                    LambdaFn30.i = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (boolean)false, (long)-1997078023326278263L, (long)var14);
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
                    var12_3 = new String[5];
                    var10_4 = 0;
                    var9_5 = "k\u00a0\u0091i\u00fcxw\u00e0\u00bf\u00ed\u00b6\u00a6\u00b8\u000bU\u0002\u00ce\u0011\u0002\u00d2\u001aeI\u0019\u00183\u00af\u0096K\u00ec\u0010\u0093*WatermarkWidget~5\u00b5\u0085\u00f1I\u0099}\u0084\u00b5p\u00e8\u00ea\u0097\u0087\u0010X\u000b\u00af4m\u0090H\u00f08\u0098[\u00ce\u009cd:\u0085";
                    var11_6 = "k\u00a0\u0091i\u00fcxw\u00e0\u00bf\u00ed\u00b6\u00a6\u00b8\u000bU\u0002\u00ce\u0011\u0002\u00d2\u001aeI\u0019\u00183\u00af\u0096K\u00ec\u0010\u0093*WatermarkWidget~5\u00b5\u0085\u00f1I\u0099}\u0084\u00b5p\u00e8\u00ea\u0097\u0087\u0010X\u000b\u00af4m\u0090H\u00f08\u0098[\u00ce\u009cd:\u0085".length();
                    var8_7 = 24;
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
                        var12_3[var10_4++] = LambdaFn30.b(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u000bU\u00c8G\u00ee\u00d2\u00d4\u00fd\u007f\u00c5R7)_\u0017\u00cb\u0010\\k\u008c l\u00e6iT2\n\bu\u00dfS\n\u00b5";
                        var11_6 = "\u000bU\u00c8G\u00ee\u00d2\u00d4\u00fd\u007f\u00c5R7)_\u0017\u00cb\u0010\\k\u008c l\u00e6iT2\n\bu\u00dfS\n\u00b5".length();
                        var8_7 = 16;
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
                        var12_3[var10_4++] = LambdaFn30.b(var13_9).intern();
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
            LambdaFn30.d = var12_3;
            LambdaFn30.h = new String[5];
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
        var2_12 = 4502067194092293591L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn30.j = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7474;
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
                throw new RuntimeException("su/catlean/LambdaFn30", exception);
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
            LambdaFn30.h[n11] = LambdaFn30.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn30.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn30.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

