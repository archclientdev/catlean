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

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.Mc;
import su.catlean.Internal41;

public final class ReflectionUtil136
implements Internal41 {
    @NotNull
    private final Json b;
    @NotNull
    private final File s;
    public List D;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    public ReflectionUtil136(char a10, short a11, int a12, @NotNull Json json) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil136.a("y", (int)21205, (long)(0x72150DCA106CE418L ^ l10))));
        this.b = json;
        this.s = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil136.a("y", (int)18284, (long)(0x153FA7F6CDB271A0L ^ l10))));
    }

    @NotNull
    public final List j(long l10) {
        l10 = a ^ l10;
        try {
            List list = this.D;
            if (list != null) {
                return list;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil136.a("y", (int)3111, (long)(0x16C9A0523E2C1633L ^ l10))));
        return null;
    }

    public final void E(char a10, short a11, @NotNull List list, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil136.a("y", (int)28826, (long)(0x6AD0FD77895E9BBL ^ l10))));
        this.D = list;
    }

    @Override
    public void N(long l10) {
        Object object;
        ReflectionUtil136 sc2;
        int n10;
        int n11;
        int n12;
        block5: {
            Object object2;
            block4: {
                long l11 = l10 ^ 0x4764F354C648L;
                n12 = (int)(l11 >>> 48);
                n11 = (int)(l11 << 16 >>> 48);
                n10 = (int)(l11 << 32 >>> 32);
                try {
                    sc2 = this;
                    if (!this.s.createNewFile()) break block4;
                    object = new ArrayList();
                    break block5;
                }
                catch (Exception exception) {
                    throw new Exception();
                }
            }
            ReflectionUtil136 sc3 = sc2;
            try {
                sc2 = sc3;
                object2 = this.b;
                String string = FilesKt.readText$default(this.s, null, 1, null);
                boolean bl2 = false;
                ((Json)object2).getSerializersModule();
                object2 = (List)((Json)object2).decodeFromString((DeserializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), string);
            }
            catch (Exception exception) {
                sc2 = sc3;
                Mc.T().warn((String)((Object)ReflectionUtil136.a("y", (int)18973, (long)(0x1FC41CAA69779849L ^ l10))));
                object2 = new ArrayList();
            }
            object = object2;
        }
        List list = object;
        sc2.E((char)n12, (short)n11, list, n10);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x36556F66BACDL;
        Json json = this.b;
        List list = this.j(l11);
        boolean bl2 = false;
        json.getSerializersModule();
        FilesKt.writeText$default(this.s, json.encodeToString((SerializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), list), null, WatermarkWidget, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil136.a = KeyCombiner.a(1322388095519678159L, 1497528905727024155L, MethodHandles.lookup().lookupClass()).a(157561594959002L);
                ReflectionUtil136.e = new HashMap<K, V>(13);
                var0 = ReflectionUtil136.a ^ 104067954439636L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00d8\f\u00f7\u009a\u00b6\"\u009c\u00c6\u00f8\u0019\u00d24o>\u00c1%\u00f6$T\u0005\u00b7\u00eb\u00a3\u008eX\u0088^\u00d6\u0002\u00be\u00c4\u00db\u00c2\u00c1\u00ab\u00cb\u0083ru<\u001dg\u0083 \u0086\u00fa\u0091\t{59.O\u0013/\u0089\u00b9_I\u00fd\u00a6\u0010\u00dfW\u0086\u00cb\u00e3\u0097\u00e3\u0094\u0004.\u0087\u00a6+\u00aa\u00a2k\u00a7B\u0010\u00bf\u00ac0\u0098f\u00f6!m\u00aa\u0086\u00d69\u0010\u0087\u000eU \u001b\u00b6\u001c[\u0096,\u00e6E\u0005'\u0096\u00c3\u00bd\u00fd\u008f8\u00c0\u0006\u000b=\u00e7\u00a0\u00da\u0081\u00b0\u0092\u00a2\u0013\u00d4\u0084\u0000\u00c5";
                var8_6 = "\u00d8\f\u00f7\u009a\u00b6\"\u009c\u00c6\u00f8\u0019\u00d24o>\u00c1%\u00f6$T\u0005\u00b7\u00eb\u00a3\u008eX\u0088^\u00d6\u0002\u00be\u00c4\u00db\u00c2\u00c1\u00ab\u00cb\u0083ru<\u001dg\u0083 \u0086\u00fa\u0091\t{59.O\u0013/\u0089\u00b9_I\u00fd\u00a6\u0010\u00dfW\u0086\u00cb\u00e3\u0097\u00e3\u0094\u0004.\u0087\u00a6+\u00aa\u00a2k\u00a7B\u0010\u00bf\u00ac0\u0098f\u00f6!m\u00aa\u0086\u00d69\u0010\u0087\u000eU \u001b\u00b6\u001c[\u0096,\u00e6E\u0005'\u0096\u00c3\u00bd\u00fd\u008f8\u00c0\u0006\u000b=\u00e7\u00a0\u00da\u0081\u00b0\u0092\u00a2\u0013\u00d4\u0084\u0000\u00c5".length();
                var5_7 = 80;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil136.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c2g\u009c\u00e4\u00c3\u00c3j\u0011\u0099\u00f1\u00a5\u00ab\u0098\u00e5\u00bdh\u0010\u00dc,\u00a0\u00abP\u00c9\u00b1\u00feg4\u00fft7\u00b7\u00f4\u0098";
                    var8_6 = "\u00c2g\u009c\u00e4\u00c3\u00c3j\u0011\u0099\u00f1\u00a5\u00ab\u0098\u00e5\u00bdh\u0010\u00dc,\u00a0\u00abP\u00c9\u00b1\u00feg4\u00fft7\u00b7\u00f4\u0098".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil136.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil136.c = var9_3;
        ReflectionUtil136.d = new String[5];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x536B;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil136", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            ReflectionUtil136.d[n11] = ReflectionUtil136.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil136.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil136" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil136.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

