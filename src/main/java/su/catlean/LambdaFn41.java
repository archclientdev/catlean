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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class LambdaFn41
extends SettingBase {
    private static ModuleBase[] D;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long j;

    public LambdaFn41(@NotNull String id2, long a10, @NotNull Enum defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = b ^ a10) ^ 0x57308D13BD63L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn41.b("k", (int)26501, (long)(0x1332F529DD08E94AL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn41.b("k", (int)1947, (long)(0x1538B4F0DD688955L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn41.b("k", (int)13850, (long)(0x6FBC4112CC2B38D6L ^ a10))));
        super(id2, defaultValue, null, l10, group, visible, 4, null);
    }

    public /* synthetic */ zr(String string, Enum enum_, SettingGroup pj2, Function0 function0, long l10, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = b ^ l10) ^ 0x6C035D1F0C77L;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & (int)j) != 0) {
            function0 = LambdaFn41::i;
        }
        this(string, l11, enum_, pj2, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        block18: {
            Enum enum_;
            LambdaFn41 zr2;
            block17: {
                Object object;
                block16: {
                    String string;
                    CallSite callSite;
                    LambdaFn41 zr3;
                    block14: {
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-4766163499249553399L, (long)a10);
                        Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn41.b("k", (int)500, (long)(0x1B5E3ADB30B2DD77L ^ a10))));
                        ?[] objArray = this.x().getClass().getEnumConstants();
                        Intrinsics.checkNotNullExpressionValue(objArray, (String)((Object)LambdaFn41.b("k", (int)11051, (long)(0x69A2584C5D3FF7ACL ^ a10))));
                        ?[] objArray2 = objArray;
                        zr3 = this;
                        boolean bl2 = false;
                        int n10 = 0;
                        int n11 = objArray2.length;
                        callSite = callSite2;
                        while (n10 < n11) {
                            CallSite callSite3;
                            block12: {
                                block13: {
                                    block15: {
                                        Object obj = objArray2[n10];
                                        Enum enum_2 = (Enum)obj;
                                        boolean bl3 = false;
                                        try {
                                            try {
                                                try {
                                                    callSite3 = callSite;
                                                    if (a10 < 0L) break block12;
                                                    if (callSite3 == null) break block13;
                                                    string = enum_2.name();
                                                    if (a10 < 0L || callSite == null) break block14;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!Intrinsics.areEqual(string, setting)) break block15;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            string = obj;
                                            break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ++n10;
                                }
                                callSite3 = callSite;
                            }
                            if (callSite3 != null) continue;
                        }
                        if (a10 < 0L) break block18;
                        string = null;
                    }
                    try {
                        try {
                            zr2 = zr3;
                            object = (Enum)((Object)string);
                            if (callSite == null) break block16;
                            enum_ = object;
                            if (object != null) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = this.x();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                enum_ = object;
            }
            zr2.v(enum_);
        }
    }

    @NotNull
    public String toString() {
        return ((Enum)this.B()).name();
    }

    private static final boolean i() {
        return true;
    }

    public static void p(ModuleBase[] k9Array) {
        D = k9Array;
    }

    public static ModuleBase[] o() {
        return D;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn41.b = KeyCombiner.a(-5334982883325094327L, 5165704642067510880L, MethodHandles.lookup().lookupClass()).a(118097865946120L);
                    var14 = LambdaFn41.b ^ 86865528334800L;
                    LambdaFn41.i = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)-886444337593850358L, (long)var14);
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
                    var9_5 = "\u00f8\u00d9\u0093\u008b\u00974H\u000ecM\u00ed\u00ec/CL\u00a9\u0010A\u00f0Q\u000e\u0095\u0000\u00f7\u0091`\u008a\u00f0\u0006^A\u00b8E\u0010H.C\u00e4\u00fd\u00d9\u00aa\u00a4\u00e1J\r\u0080\u00fcZ\u0015\u00cc";
                    var11_6 = "\u00f8\u00d9\u0093\u008b\u00974H\u000ecM\u00ed\u00ec/CL\u00a9\u0010A\u00f0Q\u000e\u0095\u0000\u00f7\u0091`\u008a\u00f0\u0006^A\u00b8E\u0010H.C\u00e4\u00fd\u00d9\u00aa\u00a4\u00e1J\r\u0080\u00fcZ\u0015\u00cc".length();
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
                        var12_3[var10_4++] = LambdaFn41.b(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "Q%\u00ae*\u0017~\u0019ny\u00d3\u0004\u00af\u0014B\u00ef~\u00b1\u00f6\u0014i\u00bd^\u00ac\u0007\u00b2\u00aaN\u009a\u0085J\r\u00c1(8\u0003\u00dc\u00a6\u000e\u00af\n\u0098\u00c2\u00c8\u00ef\u00f9\u00b3u\u008c\u00e3GX\u00a2\u00cd\u0010\u00a0W\u00b5\u00f1\u0091\u00fd,\u0096Y@\u00fa\u00dcuy\u00b1b\u00c5U\u001d";
                        var11_6 = "Q%\u00ae*\u0017~\u0019ny\u00d3\u0004\u00af\u0014B\u00ef~\u00b1\u00f6\u0014i\u00bd^\u00ac\u0007\u00b2\u00aaN\u009a\u0085J\r\u00c1(8\u0003\u00dc\u00a6\u000e\u00af\n\u0098\u00c2\u00c8\u00ef\u00f9\u00b3u\u008c\u00e3GX\u00a2\u00cd\u0010\u00a0W\u00b5\u00f1\u0091\u00fd,\u0096Y@\u00fa\u00dcuy\u00b1b\u00c5U\u001d".length();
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
                        var12_3[var10_4++] = LambdaFn41.b(var13_9).intern();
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
            LambdaFn41.d = var12_3;
            LambdaFn41.h = new String[5];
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
        var2_12 = -5181095328799762456L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn41.j = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x60EC;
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
                throw new RuntimeException("su/catlean/LambdaFn41", exception);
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
            LambdaFn41.h[n11] = LambdaFn41.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn41.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn41.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

