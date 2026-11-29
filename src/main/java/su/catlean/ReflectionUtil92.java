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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.JsonUtil18;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.Mc;
import su.catlean.Internal41;

public final class ReflectionUtil92
implements Internal41 {
    @NotNull
    private final Json L;
    @NotNull
    private final File r;
    public JsonUtil18 D;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil92(byte a10, long a11, @NotNull Json json) {
        long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil92.a("n", (int)16372, (long)(0x7D69EB8F55A7EA99L ^ l10))));
        this.L = json;
        this.r = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil92.a("n", (int)9766, (long)(0x22B761771B9F34FL ^ l10))));
    }

    @NotNull
    public final JsonUtil18 A(long l10) {
        l10 = a ^ l10;
        try {
            JsonUtil18 eb2 = this.D;
            if (eb2 != null) {
                return eb2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil92.a("n", (int)28013, (long)(0xDB1C67478568686L ^ l10))));
        return null;
    }

    public final void T(@NotNull JsonUtil18 eb2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(eb2, (String)((Object)ReflectionUtil92.a("n", (int)5190, (long)(0x22537D32F97E5E2FL ^ a10))));
        this.D = eb2;
    }

    @Override
    public void N(long l10) {
        Object object;
        ReflectionUtil92 m82;
        long l11;
        block5: {
            Object object2;
            long l12;
            block4: {
                long l13 = l10;
                l11 = l13 ^ 0x3CE4030C3BEFL;
                l12 = l13 ^ 0x62E37E45ACA9L;
                try {
                    m82 = this;
                    if (!this.r.createNewFile()) break block4;
                    object = new JsonUtil18(l12, new ArrayList());
                    break block5;
                }
                catch (Exception exception) {
                    throw new Exception();
                }
            }
            ReflectionUtil92 m83 = m82;
            try {
                m82 = m83;
                object2 = this.L;
                String string = FilesKt.readText$default(this.r, null, 1, null);
                boolean bl2 = false;
                ((Json)object2).getSerializersModule();
                object2 = (JsonUtil18)((Json)object2).decodeFromString(JsonUtil18.o.N(), string);
            }
            catch (Exception exception) {
                m82 = m83;
                Mc.T().warn((String)((Object)ReflectionUtil92.a("n", (int)11272, (long)(0x23FC87F673296E38L ^ l10))));
                object2 = new JsonUtil18(l12, new ArrayList());
            }
            object = object2;
        }
        m82.T((JsonUtil18)object, l11);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0xABC5278E5D9L;
        Json json = this.L;
        JsonUtil18 eb2 = this.A(l11);
        boolean bl2 = false;
        json.getSerializersModule();
        FilesKt.writeText$default(this.r, json.encodeToString(JsonUtil18.o.N(), eb2), null, WatermarkWidget, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil92.a = KeyCombiner.a(2763274278969169120L, 3472017918199309799L, MethodHandles.lookup().lookupClass()).a(104123009002504L);
                ReflectionUtil92.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil92.a ^ 1903352977932L;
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
                var6_5 = "\u0095\u0007\u0085\u00da\u0019\u00b5\u0007\u00ab\"\u00b7\u00c7\u00a4(\u008aD\u00d7X\u00b6\u00bd\u0004x\u00bc\u009d\u00e4\u00d3\u00c4Hd^(\u008f2\u00ee\u00126,\u00ef\u00d5\u00834Fxn\u00d0Z\u00f2\u008d*\u00cd\u00a0\u00988\b'\u00c0<\u00f6\u0094\u00c8(\u00e7\u00d9\u000bP\u009aE\u0016\u009dh\u00cf\u00dd/\b<\u009d~\u009f\u00f2>G^\u00c5\u00ea\u001e\\\u0088\u00f2\u0003dp\u00ef\u0010\u00a5\f<\u00ad\u00b5\u00dd\u00073\u001d\u00fa}\u00a8\u0016\u0010\frH\u007f\u00cb\u00c1\u00f2\u00e2\u008b\u00b0\u00f4qZB\b\u00da";
                var8_6 = "\u0095\u0007\u0085\u00da\u0019\u00b5\u0007\u00ab\"\u00b7\u00c7\u00a4(\u008aD\u00d7X\u00b6\u00bd\u0004x\u00bc\u009d\u00e4\u00d3\u00c4Hd^(\u008f2\u00ee\u00126,\u00ef\u00d5\u00834Fxn\u00d0Z\u00f2\u008d*\u00cd\u00a0\u00988\b'\u00c0<\u00f6\u0094\u00c8(\u00e7\u00d9\u000bP\u009aE\u0016\u009dh\u00cf\u00dd/\b<\u009d~\u009f\u00f2>G^\u00c5\u00ea\u001e\\\u0088\u00f2\u0003dp\u00ef\u0010\u00a5\f<\u00ad\u00b5\u00dd\u00073\u001d\u00fa}\u00a8\u0016\u0010\frH\u007f\u00cb\u00c1\u00f2\u00e2\u008b\u00b0\u00f4qZB\b\u00da".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = ReflectionUtil92.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00bbwc\u0091-\u001bJ\u00d5\u00a7\u0088\u00bc\u00dch\u0016\u00f0\u0010\u0018L\u0084ZS\u00ea\u00a9.\u00ea\u0084\u00ba\u00d1\u00f1\u0001\u008eG\u00a0\u0014LGX\u008dXe\u008d";
                    var8_6 = "\u00bbwc\u0091-\u001bJ\u00d5\u00a7\u0088\u00bc\u00dch\u0016\u00f0\u0010\u0018L\u0084ZS\u00ea\u00a9.\u00ea\u0084\u00ba\u00d1\u00f1\u0001\u008eG\u00a0\u0014LGX\u008dXe\u008d".length();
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
                    var9_3[var7_4++] = ReflectionUtil92.a(var10_9).intern();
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
        ReflectionUtil92.b = var9_3;
        ReflectionUtil92.c = new String[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x430E;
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
                throw new RuntimeException("su/catlean/ReflectionUtil92", exception);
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
            ReflectionUtil92.c[n11] = ReflectionUtil92.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil92.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil92" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil92.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

