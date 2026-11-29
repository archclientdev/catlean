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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil10;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil27;
import su.catlean.ReflectionInterop;

@Serializable
public final class ReflectionUtil160 {
    @NotNull
    public static final JsonUtil10 V;
    private final long D;
    @Nullable
    private final Long z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ReflectionUtil160(long start, @Nullable Long end) {
        this.D = start;
        this.z = end;
    }

    public ReflectionUtil160(int n10, int n11, long l10, char c10, Long l11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l12 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        if ((n12 & WatermarkWidget) != 0) {
            l11 = null;
        }
        this(l10, l11);
    }

    public final long j() {
        return this.D;
    }

    @Nullable
    public final Long T() {
        return this.z;
    }

    public final long w() {
        return this.D;
    }

    @Nullable
    public final Long s() {
        return this.z;
    }

    @NotNull
    public final ReflectionUtil160 c(long start, @Nullable Long end) {
        return new ReflectionUtil160(start, end);
    }

    public static ReflectionUtil160 W(ReflectionUtil160 vPhaseWidget, long l10, Long l11, int n10, long l12, Object object) {
        int n11;
        block3: {
            block4: {
                l12 = a ^ l12;
                CallSite callSite = ReflectionInterop.a("A", (long)-8406661913734057591L, (long)l12);
                try {
                    n11 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                l10 = vPhaseWidget.D;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            l11 = vPhaseWidget.z;
        }
        return vPhaseWidget.c(l10, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x213BA6E55248L;
        Long l11 = this.z;
        long l12 = this.D;
        long cfr_ignored_0 = 0x27BEABE1B52D44AAL ^ l10;
        long cfr_ignoredFixall = 0x11D738300CC93E8BL ^ l10;
        return "ActivityTimestamp(start=" + l12 + ", end=" + l11 + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        block6: {
            Long l10;
            block4: {
                block5: {
                    long l11 = a ^ 0x5DD4AC02477L;
                    n12 = Long.hashCode(this.D);
                    boolean bl2 = false;
                    try {
                        try {
                            n11 = n12 * (int)e;
                            l10 = this.z;
                            if (bl2) break block4;
                            if (l10 != null) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                l10 = this.z;
            }
            n10 = ((Object)l10).hashCode();
        }
        n12 = n11 + n10;
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        long l10;
        block22: {
            block23: {
                boolean bl2;
                block20: {
                    ReflectionUtil160 vPhaseWidget;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l11 = a ^ 0xDE0DC316703L;
                                        bl2 = false;
                                        try {
                                            try {
                                                object = this;
                                                if (bl2) break block16;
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
                                        if (bl2) break block18;
                                        if (object instanceof ReflectionUtil160) break block19;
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
                        vPhaseWidget = (ReflectionUtil160)object;
                        try {
                            try {
                                long l12 = this.D - vPhaseWidget.D;
                                l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                                if (bl2) break block20;
                                if (l10 == false) break block21;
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
                    l10 = (long)Intrinsics.areEqual(this.z, vPhaseWidget.z);
                }
                try {
                    try {
                        if (bl2) break block22;
                        if (l10 != false) break block23;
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
            l10 = 1;
        }
        return (boolean)l10;
    }

    @JvmStatic
    public static final void x(ReflectionUtil160 self, CompositeEncoder output, long a10, SerialDescriptor serialDesc) {
        boolean bl2;
        block7: {
            block8: {
                a10 = a ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)9208731265749386519L, (long)a10);
                output.encodeLongElement(serialDesc, 0, self.D);
                CallSite callSite2 = callSite;
                try {
                    bl2 = output.shouldEncodeElementDefault(serialDesc, 1);
                    if (callSite2 == false) break block7;
                    if (!bl2) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block7;
            }
            try {
                bl2 = self.z != null;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (bl2) {
                output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.z);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public ReflectionUtil160(long a, int seen0, long start, Long end, SerializationConstructorMarker serializationConstructorMarker) {
        block9: {
            block10: {
                a = ReflectionUtil160.a ^ a;
                var8_6 = ReflectionInterop.a("A", (long)-6097243569493353476L, (long)a);
                if (1 != (1 & seen0)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil27.ConfigManager.getDescriptor());
                }
                super();
                if (a <= 0L) ** GOTO lbl12
                EnumHolder135 = this;
                if (var8_6 != false) break block10;
                try {
                    block8: {
                        try {
                            EnumHolder135.D = start;
lbl12:
                            // WatermarkWidget sources

                            Proxy /* !! */  = seen0 & WatermarkWidget;
                            if (a > 0L) {
                                if (Proxy /* !! */  != 0) break block8;
                                this.z = null;
                                Proxy /* !! */  = (int)var8_6;
                            }
                            if (Proxy /* !! */  == 0) break block9;
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = this;
                }
                catch (NumberFormatException Internal36) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder135.z = end;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(5714161875496290289L, 4907280833528573922L, MethodHandles.lookup().lookupClass()).a(197960747277027L);
        d = new HashMap(13);
        long l10 = a ^ 0x53AE8BBC6B1FL;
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
        String string = ")\u00c8\u0007~?\u0082\u001d\u0013\u00a9\u00026\"T;\u00b4{86\u00cf&\u00e4\u00ff,\u00dd\u0081\nM\u00c8\u0080BJ>J\u001e\u00b35\u00df9\u008dfo\u001d\u00829\u00f3B\u0095\u00a7o\f\tY\u0094|\u00f7\u00a9 K\u001e\u001fz\u00e4\u00b6$\u00fd\u0092\u00b1\u0081\u0003-\u009e\u0089C";
        int n11 = ")\u00c8\u0007~?\u0082\u001d\u0013\u00a9\u00026\"T;\u00b4{86\u00cf&\u00e4\u00ff,\u00dd\u0081\nM\u00c8\u0080BJ>J\u001e\u00b35\u00df9\u008dfo\u001d\u00829\u00f3B\u0095\u00a7o\f\tY\u0094|\u00f7\u00a9 K\u001e\u001fz\u00e4\u00b6$\u00fd\u0092\u00b1\u0081\u0003-\u009e\u0089C".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil160.a(byArray3).intern();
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
                long l11 = -5680782162207028770L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                V = new JsonUtil10(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5BB5;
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
                throw new RuntimeException("su/catlean/ReflectionUtil160", exception);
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
            ReflectionUtil160.c[n11] = ReflectionUtil160.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil160.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil160" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil160.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

