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
import su.catlean.JsonUtil09;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.Mc;
import su.catlean.Internal41;

public final class ReflectionUtil159
implements Internal41 {
    @NotNull
    private final Json u;
    @NotNull
    private final File V;
    public JsonUtil09 k;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil159(@NotNull Json json, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil159.a("f", (int)29728, (long)(0x5331F5EC9E8E9C62L ^ a10))));
        this.u = json;
        this.V = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil159.a("f", (int)1088, (long)(0x5639E02035B4EC03L ^ a10))));
    }

    @NotNull
    public final JsonUtil09 O(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ a;
        try {
            JsonUtil09 bm2 = this.k;
            if (bm2 != null) {
                return bm2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil159.a("f", (int)19345, (long)(0x3878AFAF57B7CF3DL ^ l11))));
        return null;
    }

    public final void d(long a10, @NotNull JsonUtil09 bm2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(bm2, (String)((Object)ReflectionUtil159.a("f", (int)12776, (long)(0x582E9BC48FBF4A9BL ^ a10))));
        this.k = bm2;
    }

    @Override
    public void N(long l10) {
        Object object;
        ReflectionUtil159 vm2;
        long l11;
        block5: {
            Object object2;
            long l12;
            block4: {
                long l13 = l10;
                l11 = l13 ^ 0x50C525054C59L;
                l12 = l13 ^ 0x5085F1469990L;
                try {
                    vm2 = this;
                    if (!this.V.createNewFile()) break block4;
                    object = new JsonUtil09(l12, new ArrayList());
                    break block5;
                }
                catch (Exception exception) {
                    throw new Exception();
                }
            }
            ReflectionUtil159 vm3 = vm2;
            try {
                vm2 = vm3;
                object2 = this.u;
                String string = FilesKt.readText$default(this.V, null, 1, null);
                boolean bl2 = false;
                ((Json)object2).getSerializersModule();
                object2 = (JsonUtil09)((Json)object2).decodeFromString(JsonUtil09.p.X(), string);
            }
            catch (Exception exception) {
                vm2 = vm3;
                Mc.T().warn((String)((Object)ReflectionUtil159.a("f", (int)2302, (long)(0x18133330AA95B957L ^ l10))));
                object2 = new JsonUtil09(l12, new ArrayList());
            }
            object = object2;
        }
        vm2.d(l11, (JsonUtil09)object);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x30084624C36L;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        Json json = this.u;
        JsonUtil09 bm2 = this.O(n10, l12);
        boolean bl2 = false;
        json.getSerializersModule();
        FilesKt.writeText$default(this.V, json.encodeToString(JsonUtil09.p.X(), bm2), null, WatermarkWidget, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil159.a = KeyCombiner.a(291491153791074881L, 7186492124778512890L, MethodHandles.lookup().lookupClass()).a(26429179570796L);
                ReflectionUtil159.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil159.a ^ 64903148852140L;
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
                var6_5 = "\u001fV\u00bf\u00d5\u00ae\u000b\u00d4\u00e7rz\u0081\u0080\u00eb\\<\u00d3\u00f9\u000b\u0003\u0010\u00c3\u0017\u00f7\u00fd\u0011\u00a0z)Y\u00eegz%\u0087g\u0007\u007fqB\u00cah\u00bd\u00e0Tri\u0086e\u0092H\n\u00b9\u0099E#\u0093gx\u00fe\u00d6\u0099]D\u00d6\u00c2jvn\u0010\u008b\u00a4aR\u00fc\u0010\u000b\u0088\u00c0\u00deI5\u00af\u0011!b}\u00a1\u00ec\u0010x9Gq#9\u00d0\u00a3\u0081\u00e3\u0015w\u008e\u00b8e\u00fe\u0018\u00ca\u001c\u00f2\u00e1x\u00f6\u0016}\u00a1VT\u0005\u0087\u00b0aS` \u00cfk\u0013\u0010\u00f8\u00e5";
                var8_6 = "\u001fV\u00bf\u00d5\u00ae\u000b\u00d4\u00e7rz\u0081\u0080\u00eb\\<\u00d3\u00f9\u000b\u0003\u0010\u00c3\u0017\u00f7\u00fd\u0011\u00a0z)Y\u00eegz%\u0087g\u0007\u007fqB\u00cah\u00bd\u00e0Tri\u0086e\u0092H\n\u00b9\u0099E#\u0093gx\u00fe\u00d6\u0099]D\u00d6\u00c2jvn\u0010\u008b\u00a4aR\u00fc\u0010\u000b\u0088\u00c0\u00deI5\u00af\u0011!b}\u00a1\u00ec\u0010x9Gq#9\u00d0\u00a3\u0081\u00e3\u0015w\u008e\u00b8e\u00fe\u0018\u00ca\u001c\u00f2\u00e1x\u00f6\u0016}\u00a1VT\u0005\u0087\u00b0aS` \u00cfk\u0013\u0010\u00f8\u00e5".length();
                var5_7 = 88;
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
                    var9_3[var7_4++] = ReflectionUtil159.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a6\u0091c7\u00c2\n\u00d7p\u00b6\u0007\u009d\u001bU\u009c9Q\u00109\u0092X\u001d\u00c4\u0092aE\u0082\u0098r\u00b2\u008b\f\t\u0082";
                    var8_6 = "\u00a6\u0091c7\u00c2\n\u00d7p\u00b6\u0007\u009d\u001bU\u009c9Q\u00109\u0092X\u001d\u00c4\u0092aE\u0082\u0098r\u00b2\u008b\f\t\u0082".length();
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
                    var9_3[var7_4++] = ReflectionUtil159.a(var10_9).intern();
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
        ReflectionUtil159.b = var9_3;
        ReflectionUtil159.c = new String[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3096;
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
                throw new RuntimeException("su/catlean/ReflectionUtil159", exception);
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
            ReflectionUtil159.c[n11] = ReflectionUtil159.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil159.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil159" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil159.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

