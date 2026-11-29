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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil01;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil49;
import su.catlean.ProxySerializer;

@Serializable
public final class JsonUtil09 {
    @NotNull
    public static final JsonUtil49 p;
    @NotNull
    private final List D;
    @JvmField
    @NotNull
    private static final Lazy[] S;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public JsonUtil09(long a10, @NotNull List proxies) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(proxies, (String)((Object)JsonUtil09.a("v", (int)25342, (long)(0xE517E8147CC7715L ^ a10))));
        this.D = proxies;
    }

    @NotNull
    public final List H() {
        return this.D;
    }

    @NotNull
    public final List W() {
        return this.D;
    }

    @NotNull
    public final JsonUtil09 o(long a10, @NotNull List proxies) {
        long l10 = (a10 = a ^ a10) ^ 0x2CE2C84772E9L;
        Intrinsics.checkNotNullParameter(proxies, (String)((Object)JsonUtil09.a("v", (int)30435, (long)(0x4B7517A082177C41L ^ a10))));
        return new JsonUtil09(l10, proxies);
    }

    public static JsonUtil09 W(JsonUtil09 bm2, int n10, List list, int n11, Object object, int n12, int n13) {
        long l10 = ((long)n10 << 32 | (long)n12 << 48 >>> 32 | (long)n13 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x221D91681EE1L;
        if ((n11 & 1) != 0) {
            list = bm2.D;
        }
        return bm2.o(l11, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x69C2A1125933L;
        long cfr_ignored_0 = 0x4567B2CF76BF8D3CL ^ l10;
        return "ProxyConfig(proxies=" + this.D + ")";
    }

    public int hashCode() {
        return ((Object)this.D).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block16: {
            block17: {
                Object object;
                int n10;
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                long l10 = a ^ 0x1351615784C7L;
                                n10 = 0;
                                try {
                                    try {
                                        object = this;
                                        if (n10 != 0) break block12;
                                        if (object != other) break block13;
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
                                if (n10 != 0) break block14;
                                if (object instanceof JsonUtil09) break block15;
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
                JsonUtil09 bm2 = (JsonUtil09)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.D, bm2.D);
                        if (n10 != 0) break block16;
                        if (bl2) break block17;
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
    public static final void C(JsonUtil09 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = S;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.D);
    }

    public JsonUtil09(long a10, int seen0, List proxies, SerializationConstructorMarker serializationConstructorMarker) {
        a10 = a ^ a10;
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil01.JsonUtil55.getDescriptor());
        }
        this.D = proxies;
    }

    private static final KSerializer i() {
        return new ArrayListSerializer(ProxySerializer.q);
    }

    public static final Lazy[] d() {
        return S;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(2468655613390583882L, 7112785728897017436L, MethodHandles.lookup().lookupClass()).a(33843372286688L);
        d = new HashMap(13);
        long l10 = a ^ 0x7363A77A1EDEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "~\u008b\u00ca$\u0007\\\u0084\u00dc2\u00e9\u00c6\u00a0\u00a0\u0098\u00f0\u0011(\u00f9\u0006\u008fs\u00d3\u0016\u00c3\u00eaV\u00e6\u00fc\u00a2\u00a4\u00e06`M\u00c3\u00f3\u00db\u00d0\u00fa\"eU\u00a5THB}'\u0096\u0088\u0018\u0094[h]\u0015D\u0010\u00b4o\u00e2\u000bI\fj\u0018$|VR !\u00f7R";
        int n11 = "~\u008b\u00ca$\u0007\\\u0084\u00dc2\u00e9\u00c6\u00a0\u00a0\u0098\u00f0\u0011(\u00f9\u0006\u008fs\u00d3\u0016\u00c3\u00eaV\u00e6\u00fc\u00a2\u00a4\u00e06`M\u00c3\u00f3\u00db\u00d0\u00fa\"eU\u00a5THB}'\u0096\u0088\u0018\u0094[h]\u0015D\u0010\u00b4o\u00e2\u000bI\fj\u0018$|VR !\u00f7R".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = JsonUtil09.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                p = new JsonUtil49(null);
                Lazy[] lazyArray = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, JsonUtil09::i)};
                S = lazyArray;
                return;
            }
            n12 = string.charAt(n13);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x60E4;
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
                throw new RuntimeException("su/catlean/JsonUtil09", exception);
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
            JsonUtil09.c[n11] = JsonUtil09.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil09.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

