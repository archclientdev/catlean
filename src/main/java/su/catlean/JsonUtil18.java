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
import su.catlean.WayPointSerializer;
import su.catlean.JsonUtil25;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil48;

@Serializable
public final class JsonUtil18 {
    @NotNull
    public static final JsonUtil48 o;
    @NotNull
    private final List C;
    @JvmField
    @NotNull
    private static final Lazy[] e;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public JsonUtil18(long a10, @NotNull List wayPoints) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(wayPoints, (String)((Object)JsonUtil18.a("d", (int)9222, (long)(0x2E9596C59DB4D8B5L ^ a10))));
        this.C = wayPoints;
    }

    @NotNull
    public final List r() {
        return this.C;
    }

    @NotNull
    public final List G() {
        return this.C;
    }

    @NotNull
    public final JsonUtil18 C(@NotNull List wayPoints, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x738D0C32FF77L;
        Intrinsics.checkNotNullParameter(wayPoints, (String)((Object)JsonUtil18.a("d", (int)22350, (long)(0x1423596D0C277671L ^ a10))));
        return new JsonUtil18(l10, wayPoints);
    }

    public static JsonUtil18 k(JsonUtil18 eb2, List list, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x3D4362A204CAL;
        if ((n10 & 1) != 0) {
            list = eb2.C;
        }
        return eb2.C(list, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x50E223306FF9L;
        long cfr_ignored_0 = 0x6098AFEB1C7B4357L ^ l10;
        return "WayPointConfig(wayPoints=" + this.C + ")";
    }

    public int hashCode() {
        return ((Object)this.C).hashCode();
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
                                long l10 = a ^ 0x38EF7E0674B6L;
                                n10 = 0;
                                try {
                                    try {
                                        object = this;
                                        if (n10 == 0) break block12;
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
                                if (n10 == 0) break block14;
                                if (object instanceof JsonUtil18) break block15;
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
                JsonUtil18 eb2 = (JsonUtil18)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.C, eb2.C);
                        if (n10 == 0) break block16;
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
    public static final void E(JsonUtil18 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = e;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.C);
    }

    public JsonUtil18(short a10, int seen0, List wayPoints, int a11, char a12, SerializationConstructorMarker serializationConstructorMarker) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil25.W.getDescriptor());
        }
        this.C = wayPoints;
    }

    private static final KSerializer A() {
        return new ArrayListSerializer(WayPointSerializer.t);
    }

    public static final Lazy[] S() {
        return e;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(8626775755157420886L, 4547938481313596572L, MethodHandles.lookup().lookupClass()).a(226960411917089L);
        d = new HashMap(13);
        long l10 = a ^ 0x58140D5AD2BDL;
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
        String string = "\u0007Yql:\b\u00b2F\u000e\u0004l\r!FL7\u0094\u00ce\u00b0\u00c9g\u00e3^\u00e0\u00b4\u00f5D\u00bc\u000b\u00f3>;Y?`\u00dc\u00a0\u0017\u0002\u00ca\u00e9u\u00a8-\u00ac9\u009cU< \u00e8\u00c6^\u0080{= L\u00cb\u0095Wak\u00d8\u00de\u00d6\u00fd\rw\u00d6\u0091!8\u00feY8\u0095c\u00bb\u00bel\u00bd\u000bz\u001e\u0016\u0085\u0019\u00be \u00c0m\u000e\u00f6\u00ae\u00e8\u00ba\u00ecA\u000f\u00c9\u00f5\u001b\u0083\u00c8_E~\u00a64o\u00ea\u00e1G\u00b9\u00ffj<\u00cc\u009f\u0017\u00f3";
        int n11 = "\u0007Yql:\b\u00b2F\u000e\u0004l\r!FL7\u0094\u00ce\u00b0\u00c9g\u00e3^\u00e0\u00b4\u00f5D\u00bc\u000b\u00f3>;Y?`\u00dc\u00a0\u0017\u0002\u00ca\u00e9u\u00a8-\u00ac9\u009cU< \u00e8\u00c6^\u0080{= L\u00cb\u0095Wak\u00d8\u00de\u00d6\u00fd\rw\u00d6\u0091!8\u00feY8\u0095c\u00bb\u00bel\u00bd\u000bz\u001e\u0016\u0085\u0019\u00be \u00c0m\u000e\u00f6\u00ae\u00e8\u00ba\u00ecA\u000f\u00c9\u00f5\u001b\u0083\u00c8_E~\u00a64o\u00ea\u00e1G\u00b9\u00ffj<\u00cc\u009f\u0017\u00f3".length();
        int n12 = 56;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = JsonUtil18.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                o = new JsonUtil48(null);
                Lazy[] lazyArray = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, JsonUtil18::A)};
                e = lazyArray;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x73DC;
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
                throw new RuntimeException("su/catlean/JsonUtil18", exception);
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
            JsonUtil18.c[n11] = JsonUtil18.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil18.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

