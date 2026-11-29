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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil12;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil43;

@Serializable
public final class ReflectionUtil118 {
    @NotNull
    public static final JsonUtil12 l;
    private final int P;
    @NotNull
    private final String A;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil118(long a10, int v10, @NotNull String clientId) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(clientId, (String)((Object)ReflectionUtil118.a("h", (int)348, (long)(0x6ACDDBAABBD4676FL ^ a10))));
        this.P = v10;
        this.A = clientId;
    }

    public final int l() {
        return this.P;
    }

    @NotNull
    public final String Z() {
        return this.A;
    }

    public final int J() {
        return this.P;
    }

    @NotNull
    public final String b() {
        return this.A;
    }

    @NotNull
    public final ReflectionUtil118 M(int v10, long a10, @NotNull String clientId) {
        long l10 = (a10 = a ^ a10) ^ 0x1533CC9055D3L;
        Intrinsics.checkNotNullParameter(clientId, (String)((Object)ReflectionUtil118.a("h", (int)7021, (long)(0x16AAC76EE301DB76L ^ a10))));
        return new ReflectionUtil118(l10, v10, clientId);
    }

    public static ReflectionUtil118 z(int n10, ReflectionUtil118 qs2, char c10, int n11, String string, int n12, short s10, Object object) {
        int n13;
        long l10;
        block3: {
            block4: {
                long l11 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
                l10 = l11 ^ 0x5347F4FA9B43L;
                CallSite callSite = ReflectionInterop.a("A", (long)-4861409554568145005L, (long)l11);
                try {
                    n13 = n12 & 1;
                    if (callSite != null) break block3;
                    if (n13 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n11 = qs2.P;
            }
            n13 = n12 & WatermarkWidget;
        }
        if (n13 != 0) {
            string = qs2.A;
        }
        return qs2.M(n11, l10, string);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5AE197A48F5DL;
        long cfr_ignored_0 = 0x5638EDE2218F6A8FL ^ l10;
        long cfr_ignoredFixall = 0x4A976C156BC3902BL ^ l10;
        return "HandshakePayload(v=" + this.P + ", clientId=" + this.A + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x66172037436CL;
        int n10 = Integer.hashCode(this.P);
        n10 = n10 * (int)e + this.A.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    ReflectionUtil118 qs2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x382D6917D95BL;
                                        callSite = ReflectionInterop.a("A", (long)-6083604127456657271L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite != null) break block18;
                                        if (object instanceof ReflectionUtil118) break block19;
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
                        qs2 = (ReflectionUtil118)object;
                        try {
                            try {
                                bl2 = this.P;
                                if (callSite != null) break block20;
                                if (bl2 == qs2.P) break block21;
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
                    bl2 = Intrinsics.areEqual(this.A, qs2.A);
                }
                try {
                    try {
                        if (callSite != null) break block22;
                        if (bl2) break block23;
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
    public static final void Q(ReflectionUtil118 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.P);
        output.encodeStringElement(serialDesc, 1, self.A);
    }

    public ReflectionUtil118(int seen0, int v10, String clientId, long a10, SerializationConstructorMarker serializationConstructorMarker) {
        a10 = a ^ a10;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil43.a.getDescriptor());
        }
        this.P = v10;
        this.A = clientId;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil118.a = KeyCombiner.a(5051875313862149089L, 1872083180639398290L, MethodHandles.lookup().lookupClass()).a(184167804496258L);
                    ReflectionUtil118.d = new HashMap<K, V>(13);
                    var5 = ReflectionUtil118.a ^ 51686419592420L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u00f1J-\u00b7\u0004\u00db\u0018\u00c6\u00baE\u00e4dioC\u00ae\u00e1-\u0084g\u0011\u00a5\u00fbK x\f\u00a2\u001d\u00c6\u008d}\u008a\u0093\u00a3T\u0013\u00b4-\u009dKH\u00cc\u00f8\u00e3\u001e\u0082o\u0003\u00c9@\u00b9\u0081V\u00cay\u00e0";
                    var13_6 = "\u00f1J-\u00b7\u0004\u00db\u0018\u00c6\u00baE\u00e4dioC\u00ae\u00e1-\u0084g\u0011\u00a5\u00fbK x\f\u00a2\u001d\u00c6\u008d}\u008a\u0093\u00a3T\u0013\u00b4-\u009dKH\u00cc\u00f8\u00e3\u001e\u0082o\u0003\u00c9@\u00b9\u0081V\u00cay\u00e0".length();
                    var10_7 = 24;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil118.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00ee\u0096\u00a8\u00a4k\u00ee\u0081\u0003=\u000e\u00ea-\u00ce\u001a\u00cdH\u00d1\u00d7\u00d8\u00f5o\u00e5o\u009fbn$\u00f7\u00deo\u008c\u009d\u00a64K\u00d1\u0087\u00abz)\u0018c\u00a3e\u007f=C5\u0093T\u00ae\u0011\u00c84M\u00f5\u00ee2!:\u00cdN.\u009e\u00d9";
                        var13_6 = "\u00ee\u0096\u00a8\u00a4k\u00ee\u0081\u0003=\u000e\u00ea-\u00ce\u001a\u00cdH\u00d1\u00d7\u00d8\u00f5o\u00e5o\u009fbn$\u00f7\u00deo\u008c\u009d\u00a64K\u00d1\u0087\u00abz)\u0018c\u00a3e\u007f=C5\u0093T\u00ae\u0011\u00c84M\u00f5\u00ee2!:\u00cdN.\u009e\u00d9".length();
                        var10_7 = 40;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil118.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            ReflectionUtil118.b = var14_3;
            ReflectionUtil118.c = new String[4];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -4341553212535562017L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil118.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ReflectionUtil118.l = new JsonUtil12(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x151A;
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
                throw new RuntimeException("su/catlean/ReflectionUtil118", exception);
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
            ReflectionUtil118.c[n11] = ReflectionUtil118.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil118.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil118" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil118.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

