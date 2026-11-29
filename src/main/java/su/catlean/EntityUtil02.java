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
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.FileUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.IClientService;

public final class EntityUtil02
implements IClientService {
    @NotNull
    public static final EntityUtil02 n;
    private static String[] E;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private EntityUtil02() {
    }

    public final boolean p(long a10, @NotNull String name) {
        long l10 = (a10 = a ^ a10) ^ 0x17D99C9460C7L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)EntityUtil02.a("i", (int)17484, (long)(0x6E0362BE97601713L ^ a10))));
        return FileUtil.S.L().j(l10).contains(name);
    }

    public final boolean m(@NotNull PlayerEntity player, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x117DC90A619FL;
        Intrinsics.checkNotNullParameter(player, (String)((Object)EntityUtil02.a("i", (int)15015, (long)(0x256BDE14C3C19C54L ^ a10))));
        String string = player.getGameProfile().name();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)EntityUtil02.a("i", (int)23076, (long)(0x1D1C752E12D2FCD0L ^ a10))));
        return this.P(l10, string);
    }

    public final boolean P(long a10, @NotNull String name) {
        long l10 = (a10 = a ^ a10) ^ 0x624712CF33C1L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)EntityUtil02.a("i", (int)5234, (long)(0x3D15F7AB8406942FL ^ a10))));
        return FileUtil.S.L().j(l10).add(name);
    }

    public final boolean v(@NotNull PlayerEntity player, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x394799F6017DL;
        Intrinsics.checkNotNullParameter(player, (String)((Object)EntityUtil02.a("i", (int)1894, (long)(0x54FA5E25D49FC4BL ^ a10))));
        String string = player.getGameProfile().name();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)EntityUtil02.a("i", (int)18317, (long)(0x496FA89E6B983CA2L ^ a10))));
        return this.s(l10, string);
    }

    public final boolean s(long a10, @NotNull String name) {
        long l10 = (a10 = a ^ a10) ^ 0x1BF7EECF0EFCL;
        Intrinsics.checkNotNullParameter(name, (String)((Object)EntityUtil02.a("i", (int)17484, (long)(0x6E036E90E53B7928L ^ a10))));
        return FileUtil.S.L().j(l10).remove(name);
    }

    public final void o(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x10CFC9B46662L;
        FileUtil.S.L().j(l11).clear();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                EntityUtil02.a = KeyCombiner.a(4210572406963522582L, 1275319807563491394L, MethodHandles.lookup().lookupClass()).a(88860691956306L);
                var9 = EntityUtil02.a ^ 27521352916436L;
                EntityUtil02.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new String[3], (long)-7242384826052385624L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[6];
                var5_4 = 0;
                var4_5 = "\u00d1\u008b\u00fdR\u0084\u00e9\u00d3\u0097\u00e2\u0090Q\u00b0X\u0017g\u008e\u0096_\u0018\u00efUX\u00b38\u00b92\u0017:\u0085\u001a\u0086\u00cc\u0010X\u00e5\u00aa\u00b4\u00bcaP\u00f0\u00af\u001fiv\u0096\u00ec\u0011K\u0010X\u000b\u0018Gu\u0088\u00adUf\u0080\u00c5Q\u00fcWF\u009f\u0010\u00be\u00daw\u00cf\u00ea\u0016\u00fa\u00a7\u009a\u009d\u00b1\u00a4\u00ae~\u00f3\u0083";
                var6_6 = "\u00d1\u008b\u00fdR\u0084\u00e9\u00d3\u0097\u00e2\u0090Q\u00b0X\u0017g\u008e\u0096_\u0018\u00efUX\u00b38\u00b92\u0017:\u0085\u001a\u0086\u00cc\u0010X\u00e5\u00aa\u00b4\u00bcaP\u00f0\u00af\u001fiv\u0096\u00ec\u0011K\u0010X\u000b\u0018Gu\u0088\u00adUf\u0080\u00c5Q\u00fcWF\u009f\u0010\u00be\u00daw\u00cf\u00ea\u0016\u00fa\u00a7\u009a\u009d\u00b1\u00a4\u00ae~\u00f3\u0083".length();
                var3_7 = 32;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil02.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u0080\u00b5\u00d7\u00edd`\u001a\u00e3\u0011\u00b8\u00c52P8\u0016K\u00be\u00c6\u0081\u008a\u0086\u00df$]\u00cd\u000b\u00e6\u007f\u0096\u0016\u0080_\u0010P\u00c9&u\u00cd\u00c0\u0015`\u008e\u0005\u0093g\u0091G\u001f\u0083";
                    var6_6 = "\u0080\u00b5\u00d7\u00edd`\u001a\u00e3\u0011\u00b8\u00c52P8\u0016K\u00be\u00c6\u0081\u008a\u0086\u00df$]\u00cd\u000b\u00e6\u007f\u0096\u0016\u0080_\u0010P\u00c9&u\u00cd\u00c0\u0015`\u008e\u0005\u0093g\u0091G\u001f\u0083".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil02.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        EntityUtil02.b = var7_3;
        EntityUtil02.c = new String[6];
        EntityUtil02.n = new EntityUtil02();
    }

    public static void P(String[] stringArray) {
        E = stringArray;
    }

    public static String[] y() {
        return E;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x77DA;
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
                throw new RuntimeException("su/catlean/EntityUtil02", exception);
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
            EntityUtil02.c[n11] = EntityUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

