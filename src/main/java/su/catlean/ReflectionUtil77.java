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
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil77 {
    private static ModuleBase[] n;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public static final Identifier O(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)ReflectionUtil77.a("d", (int)21313, (long)(0x14E0B3BDD814BBD2L ^ a10))));
        Identifier identifier = Identifier.Flight((String)string);
        Intrinsics.checkNotNullExpressionValue(identifier, (String)((Object)ReflectionUtil77.a("d", (int)9807, (long)(0x5F63095ACC6BCEDEL ^ a10))));
        return identifier;
    }

    @NotNull
    public static final Identifier o(long a10, @NotNull String id2, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ReflectionUtil77.a("d", (int)14253, (long)(0x26615D55959ACA24L ^ a10))));
        Intrinsics.checkNotNullParameter(string, (String)((Object)ReflectionUtil77.a("d", (int)25275, (long)(0x5AD240E184009F35L ^ a10))));
        Identifier identifier = Identifier.Flight((String)id2, (String)string);
        Intrinsics.checkNotNullExpressionValue(identifier, (String)((Object)ReflectionUtil77.a("d", (int)4832, (long)(0x1F256793DFFD6F6CL ^ a10))));
        return identifier;
    }

    public static void E(ModuleBase[] k9Array) {
        n = k9Array;
    }

    public static ModuleBase[] O() {
        return n;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil77.a = KeyCombiner.a(1449287908359526162L, 4271589584057524974L, MethodHandles.lookup().lookupClass()).a(160993401789669L);
                var9 = ReflectionUtil77.a ^ 53911295627230L;
                ReflectionUtil77.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-2406165322543233625L, (long)var9);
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
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "\u00beM\u00ad\f-\u00f4j\u00db\u00c86\u00f0\u00c6\u00d6\u00d8\u00edK8\u00ef r\u0089a\u00b3D,B\u000btKbZp\u0010M/\u00a2\u00f15\f\u00e5)\"\u0019\u00fd\u00a1\u00e7&\u00cb\u00eaA\u0093\u00ff\u0014\u00b4\u00e4\u00a7*)\u00b6\u00b2W\u00b8\u00fcG\u0013P\u0098\u0097B\u001b\u0097\u00ddA S]\u001eCh\u00b1\u00b4\u00d5\u00c9\u0084\u00b5\u00b4\u00ea\u00b5\u00b8sc\u001a\u00b5\u00c3\u001c\u0096f\u007f\u00bd\u00abH\u00f3ey\u0091\u001a";
                var6_6 = "\u00beM\u00ad\f-\u00f4j\u00db\u00c86\u00f0\u00c6\u00d6\u00d8\u00edK8\u00ef r\u0089a\u00b3D,B\u000btKbZp\u0010M/\u00a2\u00f15\f\u00e5)\"\u0019\u00fd\u00a1\u00e7&\u00cb\u00eaA\u0093\u00ff\u0014\u00b4\u00e4\u00a7*)\u00b6\u00b2W\u00b8\u00fcG\u0013P\u0098\u0097B\u001b\u0097\u00ddA S]\u001eCh\u00b1\u00b4\u00d5\u00c9\u0084\u00b5\u00b4\u00ea\u00b5\u00b8sc\u001a\u00b5\u00c3\u001c\u0096f\u007f\u00bd\u00abH\u00f3ey\u0091\u001a".length();
                var3_7 = 16;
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
                    var7_3[var5_4++] = ReflectionUtil77.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u0099W\u00e5\u00cb\u00b0\u00c6\u00e3\u00d2\u0006`\u00d5\u00de\f\u00ce\u0088\u0093\u0010\u00b2L\u0080\u00f6\u0088v\u001fk\u00d9\u00d3\u00a9\u008b\u00df\u00d7\u00b4U";
                    var6_6 = "\u0099W\u00e5\u00cb\u00b0\u00c6\u00e3\u00d2\u0006`\u00d5\u00de\f\u00ce\u0088\u0093\u0010\u00b2L\u0080\u00f6\u0088v\u001fk\u00d9\u00d3\u00a9\u008b\u00df\u00d7\u00b4U".length();
                    var3_7 = 16;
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
                    var7_3[var5_4++] = ReflectionUtil77.a(var8_9).intern();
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
        ReflectionUtil77.b = var7_3;
        ReflectionUtil77.c = new String[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xDBB;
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
                throw new RuntimeException("su/catlean/ReflectionUtil77", exception);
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
            ReflectionUtil77.c[n11] = ReflectionUtil77.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil77.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil77" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil77.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

