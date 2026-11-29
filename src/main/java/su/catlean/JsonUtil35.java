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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil05;
import su.catlean.JsonUtil17;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Serializable
public final class JsonUtil35 {
    @NotNull
    public static final e q;
    @NotNull
    private final List R;
    @JvmField
    @NotNull
    private static final Lazy[] u;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public JsonUtil35(int a10, byte a11, @NotNull List players, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        Intrinsics.checkNotNullParameter(players, (String)((Object)JsonUtil35.a("f", (int)20286, (long)(0x43C64DD435AECBA8L ^ l10))));
        this.R = players;
    }

    @NotNull
    public final List e() {
        return this.R;
    }

    @NotNull
    public final List p() {
        return this.R;
    }

    @NotNull
    public final JsonUtil35 w(@NotNull List players, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x200CCA28BF76L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 56);
        int n12 = (int)(l10 << 40 >>> 40);
        Intrinsics.checkNotNullParameter(players, (String)((Object)JsonUtil35.a("f", (int)9812, (long)(0x5550030A77D4BFCL ^ a10))));
        return new JsonUtil35(n10, (byte)n11, players, n12);
    }

    public static JsonUtil35 A(JsonUtil35 nPhaseWidget, List list, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x4F7F0B2C09F2L;
        if ((n10 & 1) != 0) {
            list = nPhaseWidget.R;
        }
        return nPhaseWidget.w(list, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4095D1D15159L;
        long cfr_ignored_0 = 0x32C8063E04108232L ^ l10;
        return "PlayersResponse(players=" + this.R + ")";
    }

    public int hashCode() {
        return ((Object)this.R).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block16: {
            block17: {
                Object object;
                CallSite callSite;
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                long l10 = a ^ 0x1EE1203148A9L;
                                callSite = ReflectionInterop.a("A", (long)-6985372641002768645L, (long)l10);
                                try {
                                    try {
                                        object = this;
                                        if (callSite != null) break block12;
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
                                if (callSite != null) break block14;
                                if (object instanceof JsonUtil35) break block15;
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
                JsonUtil35 nPhaseWidget = (JsonUtil35)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.R, nPhaseWidget.R);
                        if (callSite != null) break block16;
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
    public static final void U(JsonUtil35 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = u;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.R);
    }

    public JsonUtil35(int seen0, List players, long a10, SerializationConstructorMarker serializationConstructorMarker) {
        a10 = a ^ a10;
        if (1 != (1 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil05.p.getDescriptor());
        }
        this.R = players;
    }

    private static final KSerializer U() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    public static final Lazy[] I() {
        return u;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(718175793624223789L, 5826316038647264197L, MethodHandles.lookup().lookupClass()).a(187593222865765L);
        d = new HashMap(13);
        long l10 = a ^ 0x1408852B0D50L;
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
        String string = "\u0084g\u0004\u00a7\u00f1\u00f5\t\u00ce\u00be\u00e6\u001eB\u00db\u00c3)\u001e\u00a8\u009c\u00f9\u00ef\u001e\u00b6\u0010$\u00d2\u009f\u001aK\u00b9\u00a1\u00fc\u00ec\u0012k\u0013\u00c1\r\u00f4\u00a8\u00d3\u0092\u0018UG\u00dc\u00e9Z\u008d\u00ff\u00eb\u00f3\u00a1'\u0097\u00e3\u0089\u00e8\u00f0\u00c4\u00ab\u00f42*\u00f8\u0010\u00fa:u0\u0000P\u00e4\u00e2\u00a1\u00ff\u0005\u00be^\u008a\u0092\u00ea\u0010\u00e7\"\u00cer4\u00fe1\u00d7\u00e8\u00f3\u0088%\u00ba\u0014%]";
        int n11 = "\u0084g\u0004\u00a7\u00f1\u00f5\t\u00ce\u00be\u00e6\u001eB\u00db\u00c3)\u001e\u00a8\u009c\u00f9\u00ef\u001e\u00b6\u0010$\u00d2\u009f\u001aK\u00b9\u00a1\u00fc\u00ec\u0012k\u0013\u00c1\r\u00f4\u00a8\u00d3\u0092\u0018UG\u00dc\u00e9Z\u008d\u00ff\u00eb\u00f3\u00a1'\u0097\u00e3\u0089\u00e8\u00f0\u00c4\u00ab\u00f42*\u00f8\u0010\u00fa:u0\u0000P\u00e4\u00e2\u00a1\u00ff\u0005\u00be^\u008a\u0092\u00ea\u0010\u00e7\"\u00cer4\u00fe1\u00d7\u00e8\u00f3\u0088%\u00ba\u0014%]".length();
        int n12 = 64;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = JsonUtil35.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                q = new JsonUtil17(null);
                Lazy[] lazyArray = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, JsonUtil35::U)};
                u = lazyArray;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2557;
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
                throw new RuntimeException("su/catlean/JsonUtil35", exception);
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
            JsonUtil35.c[n11] = JsonUtil35.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil35.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil35" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil35.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

