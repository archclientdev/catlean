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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil39;
import su.catlean.JsonUtil40;
import su.catlean.ReflectionInterop;

@Serializable
public final class ScreenPosition {
    @NotNull
    public static final JsonUtil39 F;
    private float M;
    private float d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;

    public ScreenPosition(float x10, float y10) {
        this.M = x10;
        this.d = y10;
    }

    public ScreenPosition(float f10, float f11, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        l10 = a ^ l10;
        if ((n10 & 1) != 0) {
            f10 = 0.5f;
        }
        if ((n10 & WatermarkWidget) != 0) {
            f11 = 0.5f;
        }
        this(f10, f11);
    }

    public final float q() {
        return this.M;
    }

    public final void g(float f10) {
        this.M = f10;
    }

    public final float s() {
        return this.d;
    }

    public final void j(float f10) {
        this.d = f10;
    }

    public final float c() {
        return this.M;
    }

    public final float C() {
        return this.d;
    }

    @NotNull
    public final ScreenPosition N(float x10, float y10) {
        return new ScreenPosition(x10, y10);
    }

    public static ScreenPosition M(ScreenPosition r12, float f10, int n10, float f11, int n11, int n12, Object object) {
        int n13;
        block3: {
            block4: {
                long l10 = ((long)n10 << 32 | (long)n12 << 32 >>> 32) ^ a;
                CallSite callSite = ReflectionInterop.a("A", (long)9131744553482972780L, (long)l10);
                try {
                    n13 = n11 & 1;
                    if (callSite == null) break block3;
                    if (n13 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = r12.M;
            }
            n13 = n11 & WatermarkWidget;
        }
        if (n13 != 0) {
            f11 = r12.d;
        }
        return r12.N(f10, f11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x63FAFBF70618L;
        long cfr_ignored_0 = 0x7E03E5224C189F74L ^ l10;
        long cfr_ignoredFixall = 0x534F9198DBFD99B3L ^ l10;
        return "ScreenPosition(x=" + this.M + ", y=" + this.d + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x2A58FCD8DEA5L;
        int n10 = Float.hashCode(this.M);
        n10 = n10 * (int)f + Float.hashCode(this.d);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block22: {
            block23: {
                String string;
                block20: {
                    ScreenPosition r12;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x8B5CC2A6BF7L;
                                        string = "[Lsu.catlean.ModuleBase;@2d23faef";
                                        try {
                                            try {
                                                object = this;
                                                if (string == null) break block16;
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
                                        if (string == null) break block18;
                                        if (object instanceof ScreenPosition) break block19;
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
                        r12 = (ScreenPosition)object;
                        try {
                            try {
                                n10 = Float.compare(this.M, r12.M);
                                if (string == null) break block20;
                                if (n10 == 0) break block21;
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
                    n10 = Float.compare(this.d, r12.d);
                }
                try {
                    try {
                        if (string == null) break block22;
                        if (n10 == 0) break block23;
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
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @JvmStatic
    public static final void d(long a, ScreenPosition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        block26: {
            block27: {
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        a = ScreenPosition.a ^ a;
                                        var5_4 = ReflectionInterop.a("A", (long)2469950788396036753L, (long)a);
                                        try {
                                            try {
                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 0);
                                                if (var5_4 == null) break block20;
                                                if (EnumHolder135 == 0) break block21;
                                            }
                                            catch (NumberFormatException Proxy) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = 1;
                                            break block22;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = Float.compare(self.M, 0.5f);
                                }
                                try {
                                    if (var5_4 == null) break block22;
                                    if (EnumHolder135 == 0) break block23;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = 1;
                                break block22;
                            }
                            EnumHolder135 = 0;
                        }
                        try {
                            if (a >= 0L) {
                                if (EnumHolder135 != 0) {
                                    output.encodeFloatElement(serialDesc, 0, self.M);
                                }
                            }
                            ** GOTO lbl48
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                EnumHolder135 = (int)output.shouldEncodeElementDefault(serialDesc, 1);
lbl48:
                                // WatermarkWidget sources

                                EnumHolder136 = var5_4;
                                if (a >= 0L) {
                                    if (EnumHolder136 == null) break block24;
                                    if (EnumHolder135 == 0) break block25;
                                }
                                ** GOTO lbl69
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 = 1;
                            break block26;
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = Float.compare(self.d, 0.5f);
                }
                try {
                    EnumHolder136 = var5_4;
lbl69:
                    // WatermarkWidget sources

                    if (EnumHolder136 == null) break block26;
                    if (EnumHolder135 == 0) break block27;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = 1;
                break block26;
            }
            EnumHolder135 = 0;
        }
        try {
            if (EnumHolder135 != 0) {
                output.encodeFloatElement(serialDesc, 1, self.d);
            }
        }
        catch (NumberFormatException ItemUtil10) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public ScreenPosition(int seen0, float x, float y, long a, SerializationConstructorMarker serializationConstructorMarker) {
        block12: {
            block11: {
                block14: {
                    a = ScreenPosition.a ^ a;
                    var7_6 = ReflectionInterop.a("A", (long)5628666813943897803L, (long)a);
                    if ((0 & seen0) != 0) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, 0, JsonUtil40.W.getDescriptor());
                    }
                    super();
                    EnumHolder135 = var7_6;
                    if (a < 0L) ** GOTO lbl22
                    if (EnumHolder135 == null) break block14;
                    try {
                        if ((seen0 & 1) == 0) {
                            this.M = 0.5f;
                        }
                        ** GOTO lbl23
                    }
                    catch (NumberFormatException Proxy) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (a <= 0L) break block11;
                    EnumHolder135 = var7_6;
lbl22:
                    // WatermarkWidget sources

                    if (EnumHolder135 != null) break block11;
lbl23:
                    // WatermarkWidget sources

                    this.M = x;
                }
                catch (NumberFormatException ShaderManager) {
                    throw new NumberFormatException();
                }
            }
            try {
                block13: {
                    try {
                        if (a < 0L) break block12;
                        if ((seen0 & WatermarkWidget) != 0) break block13;
                        this.d = 0.5f;
                        if (var7_6 != null) break block12;
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                }
                this.d = y;
            }
            catch (NumberFormatException ReflectionUtil156) {
                throw new NumberFormatException();
            }
        }
    }

    public ScreenPosition(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x16CCB4E2DB9EL;
        this(0.0f, 0.0f, 3, l11, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(3921316878174956564L, 5534785889120516017L, MethodHandles.lookup().lookupClass()).a(260416950455199L);
        e = new HashMap(13);
        long l10 = a ^ 0x2E2FF5AC1C1L;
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
        String[] stringArray = new String[WatermarkWidget];
        int n10 = 0;
        String string = "E\u00bf \u00cd/vk\u00a9{h$\u0093g1N\u00ea\u00e4\u00e9\u0002>B\u0010k\u008de\u0080#\u0095\u00f7J\u0097P\u0011\u00ee2\u0085G\u0096\u00ca\r\u0010\u00b2\u0014a\u007f\u000e\"s\u0015\u008a2\u0004\u008a\u0095\u0094\u00a9\u0089";
        int n11 = "E\u00bf \u00cd/vk\u00a9{h$\u0093g1N\u00ea\u00e4\u00e9\u0002>B\u0010k\u008de\u0080#\u0095\u00f7J\u0097P\u0011\u00ee2\u0085G\u0096\u00ca\r\u0010\u00b2\u0014a\u007f\u000e\"s\u0015\u008a2\u0004\u008a\u0095\u0094\u00a9\u0089".length();
        int n12 = 40;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ScreenPosition.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[WatermarkWidget];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -3204032996618022289L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                F = new JsonUtil39(null);
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E0D;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/ScreenPosition", exception);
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
            ScreenPosition.c[n11] = ScreenPosition.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ScreenPosition.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ScreenPosition" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenPosition.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

