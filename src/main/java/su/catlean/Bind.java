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
import su.catlean.JsonUtil26;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil53;

@Serializable
public final class Bind {
    @NotNull
    public static final JsonUtil26 H;
    private int T;
    private boolean a;
    private boolean f;
    private static ModuleBase[] M;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public Bind(int key, boolean hold, boolean mouse) {
        this.T = key;
        this.a = hold;
        this.f = mouse;
    }

    public Bind(int n10, int n11, char c10, boolean bl2, char c11, boolean bl3, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)n11 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ b;
        if ((n12 & 1) != 0) {
            n10 = -1;
        }
        if ((n12 & WatermarkWidget) != 0) {
            bl2 = false;
        }
        if ((n12 & 4) != 0) {
            bl3 = false;
        }
        this(n10, bl2, bl3);
    }

    public final int y() {
        return this.T;
    }

    public final void Z(int n10) {
        this.T = n10;
    }

    public final boolean J() {
        return this.a;
    }

    public final void v(boolean bl2) {
        this.a = bl2;
    }

    public final boolean K() {
        return this.f;
    }

    public final void Q(boolean bl2) {
        this.f = bl2;
    }

    public final int j() {
        return this.T;
    }

    public final boolean v() {
        return this.a;
    }

    public final boolean V() {
        return this.f;
    }

    @NotNull
    public final Bind z(int key, boolean hold, boolean mouse) {
        return new Bind(key, hold, mouse);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static Bind b(int var0, Bind var1Fixall, int var2_2, boolean var3_3, char var4_4, boolean var5_5, int var6_6, Object var7_7, short var8_8) {
        block14: {
            block13: {
                block11: {
                    block12: {
                        block9: {
                            block10: {
                                var9_9 = ((long)var0 << 32 | (long)var4_4 << 48 >>> 32 | (long)var8_8 << 48 >>> 48) ^ Bind.b;
                                var11_10 = ReflectionInterop.a("A", (long)-4011218989055977341L, (long)var9_9);
                                try {
                                    EnumHolder135 = var6_6 & 1;
                                    if (var11_10 == null) break block9;
                                    if (EnumHolder135 == 0) break block10;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var1Fixall.T;
                            }
                            EnumHolder135 = var6_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_10;
                            if (var8_8 <= 0) {
                                if (ShaderManager == null) break block11;
                                if (EnumHolder135 == 0) break block12;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var3_3 = var1Fixall.a;
                    }
                    EnumHolder135 = var6_6 & 4;
                }
                try {
                    try {
                        ShaderManager = var11_10;
lbl34:
                        // WatermarkWidget sources

                        if (ShaderManager == null) break block13;
                        if (EnumHolder135 == 0) break block14;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var1Fixall.f;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            var5_5 = EnumHolder135;
        }
        return var1Fixall.z(var2_2, var3_3, var5_5);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x15177F5C31D4L;
        boolean bl2 = this.f;
        boolean bl3 = this.a;
        int n10 = this.T;
        long cfr_ignored_0 = 0x2A345A6C9B065200L ^ l10;
        long cfr_ignoredFixall = 0x4618A18348C026A8L ^ l10;
        long cfr_ignored_2 = 0x41745CC30F7C0AA6L ^ l10;
        return "Bind(key=" + n10 + ", hold=" + bl3 + ", mouse=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x27FFF41E64C5L;
        int n10 = Integer.hashCode(this.T);
        long cfr_ignored_0 = 0xB43FF8E8F41A40FL ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.a);
        long cfr_ignoredFixall = 0x5957E72181CE6327L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.f);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block29: {
            int n11;
            block27: {
                Bind n_2;
                String string;
                block28: {
                    block25: {
                        block26: {
                            Object object;
                            block23: {
                                block24: {
                                    block21: {
                                        block22: {
                                            long l10 = b ^ 0x64011CD7C5D2L;
                                            string = "[Lsu.catlean.ModuleBase;@2d23faef";
                                            try {
                                                try {
                                                    object = this;
                                                    if (string == null) break block21;
                                                    if (object != other) break block22;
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
                                            if (string == null) break block23;
                                            if (object instanceof Bind) break block24;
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
                            n_2 = (Bind)object;
                            try {
                                try {
                                    n10 = this.T;
                                    n11 = n_2.T;
                                    if (string == null) break block25;
                                    if (n10 == n11) break block26;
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
                        n10 = this.a ? 1 : 0;
                        n11 = n_2.a ? 1 : 0;
                    }
                    try {
                        try {
                            if (string == null) break block27;
                            if (n10 == n11) break block28;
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
                try {
                    n10 = this.f ? 1 : 0;
                    if (string == null) break block29;
                    n11 = n_2.f ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != n11) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            n10 = 1;
        }
        return n10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @JvmStatic
    public static final void b(Bind self, CompositeEncoder output, long a, SerialDescriptor serialDesc) {
        block43: {
            block44: {
                block41: {
                    block42: {
                        block39: {
                            block40: {
                                block37: {
                                    block38: {
                                        block35: {
                                            block36: {
                                                block33: {
                                                    block34: {
                                                        a = Bind.b ^ a;
                                                        var5_4 = ReflectionInterop.a("A", (long)4863667203067466665L, (long)a);
                                                        try {
                                                            try {
                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 0);
                                                                if (var5_4 == null) break block33;
                                                                if (EnumHolder135 == 0) break block34;
                                                            }
                                                            catch (NumberFormatException Proxy) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 = 1;
                                                            break block35;
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder135 = self.T;
                                                }
                                                try {
                                                    try {
                                                        if (var5_4 == null) break block35;
                                                        if (EnumHolder135 == -1) break block36;
                                                    }
                                                    catch (NumberFormatException Internal36) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder135 = 1;
                                                    break block35;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            EnumHolder135 = 0;
                                        }
                                        try {
                                            if (a >= 0L) {
                                                if (EnumHolder135 != 0) {
                                                    output.encodeIntElement(serialDesc, 0, self.T);
                                                }
                                            }
                                            ** GOTO lbl53
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                EnumHolder135 = (int)output.shouldEncodeElementDefault(serialDesc, 1);
lbl53:
                                                // WatermarkWidget sources

                                                EnumHolder137 = var5_4;
                                                if (a > 0L) {
                                                    if (EnumHolder137 == null) break block37;
                                                    if (EnumHolder135 == 0) break block38;
                                                }
                                                ** GOTO lbl75
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = 1;
                                            break block39;
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = (int)self.a;
                                }
                                try {
                                    EnumHolder137 = var5_4;
lbl75:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 == null) break block39;
                                    if (EnumHolder135 == 0) break block40;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = 1;
                                break block39;
                            }
                            EnumHolder135 = 0;
                        }
                        try {
                            if (a >= 0L) {
                                if (EnumHolder135 != 0) {
                                    output.encodeBooleanElement(serialDesc, 1, self.a);
                                }
                            }
                            ** GOTO lbl100
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                EnumHolder135 = (int)output.shouldEncodeElementDefault(serialDesc, WatermarkWidget);
lbl100:
                                // WatermarkWidget sources

                                v11 = var5_4;
                                if (a > 0L) {
                                    if (v11 == null) break block41;
                                    if (EnumHolder135 == 0) break block42;
                                }
                                ** GOTO lbl122
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 = 1;
                            break block43;
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = (int)self.f;
                }
                try {
                    v11 = var5_4;
lbl122:
                    // WatermarkWidget sources

                    if (v11 == null) break block43;
                    if (EnumHolder135 == 0) break block44;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = 1;
                break block43;
            }
            EnumHolder135 = 0;
        }
        try {
            if (EnumHolder135 != 0) {
                output.encodeBooleanElement(serialDesc, WatermarkWidget, self.f);
            }
        }
        catch (NumberFormatException v15) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public Bind(int seen0, int key, boolean hold, boolean mouse, SerializationConstructorMarker serializationConstructorMarker, long a) {
        block18: {
            block16: {
                block15: {
                    block20: {
                        a = Bind.b ^ a;
                        var8_7 = ReflectionInterop.a("A", (long)-5468759290881694515L, (long)a);
                        if ((0 & seen0) != 0) {
                            PluginExceptionsKt.throwMissingFieldException(seen0, 0, JsonUtil53.v.getDescriptor());
                        }
                        super();
                        EnumHolder135 = var8_7;
                        if (a <= 0L) ** GOTO lbl22
                        if (EnumHolder135 == null) break block20;
                        try {
                            if ((seen0 & 1) == 0) {
                                this.T = -1;
                            }
                            ** GOTO lbl23
                        }
                        catch (NumberFormatException Proxy) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (a <= 0L) break block15;
                        EnumHolder135 = var8_7;
lbl22:
                        // WatermarkWidget sources

                        if (EnumHolder135 != null) break block15;
lbl23:
                        // WatermarkWidget sources

                        this.T = key;
                    }
                    catch (NumberFormatException ShaderManager) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block17: {
                        try {
                            if (a <= 0L) break block16;
                            if ((seen0 & WatermarkWidget) != 0) break block17;
                            this.a = false;
                            if (a <= 0L || var8_7 != null) break block16;
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                    }
                    this.a = hold;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
            }
            try {
                block19: {
                    try {
                        if (a <= 0L) break block18;
                        if ((seen0 & 4) != 0) break block19;
                        this.f = false;
                        if (var8_7 != null) break block18;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                }
                this.f = mouse;
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
        }
    }

    public Bind(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5D8D0B031D9AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this(0, n10, (char)n11, false, (char)n12, false, (int)Bind.b("d", (int)14639, (long)(0x23C7DB63D7CA7B94L ^ l10)), null);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(3389201596392877778L, 5758705154414117466L, MethodHandles.lookup().lookupClass()).a(183629263913776L);
        long l10 = b ^ 0x7212ACE152A2L;
        e = new HashMap(13);
        ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)7933569079542172583L, (long)l10);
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
        String string = "z\u00a4\u008b\u0091lj2\u00c9|}\u00bc\u0089\t\u0005\u00c7\u0089\u00f5B\u00f3#\u009f\u00d4\u00a9\u00a1\u0007\u00a9%\u009c\u00d14\u001b\u009e\u00182S\u00b5\f\u00c4\u001b\u00bc\u0094OZ\u009c\u00d9\u0097\u000b\u0081b\u00ae7\u0012\u001f\u0083\u0001c\u00dc\u0010\u00c4\u00cf\u0004\u0018\u00aa |\u00d2i\u008b0fqZEu";
        int n11 = "z\u00a4\u008b\u0091lj2\u00c9|}\u00bc\u0089\t\u0005\u00c7\u0089\u00f5B\u00f3#\u009f\u00d4\u00a9\u00a1\u0007\u00a9%\u009c\u00d14\u001b\u009e\u00182S\u00b5\f\u00c4\u001b\u00bc\u0094OZ\u009c\u00d9\u0097\u000b\u0081b\u00ae7\u0012\u001f\u0083\u0001c\u00dc\u0010\u00c4\u00cf\u0004\u0018\u00aa |\u00d2i\u008b0fqZEu".length();
        int n12 = 32;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = Bind.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        c = stringArray;
        d = new String[3];
        i = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n15 = 0;
        String string2 = ",\u00fe\u00ad\u0090\r\u00e9rf\u00a6v\u0091\u0002\u00c3\u0018E\u00c7\u00aa.\u009f\u0084\u0082\u0019K\"";
        int n16 = ",\u00fe\u00ad\u0090\r\u00e9rf\u00a6v\u0091\u0002\u00c3\u0018E\u00c7\u00aa.\u009f\u0084\u0082\u0019K\"".length();
        int n17 = 0;
        do {
            byte[] byArray6 = string2.substring(n17, n17 += 8).getBytes("ISO-8859-1");
            int n18 = n15++;
            long l11 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
            lArray[n18] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n17 < n16);
        g = lArray;
        h = new Integer[3];
        H = new JsonUtil26(null);
    }

    public static void L(ModuleBase[] k9Array) {
        M = k9Array;
    }

    public static ModuleBase[] E() {
        return M;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1BA3;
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
                throw new RuntimeException("su/catlean/Bind", exception);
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
            Bind.d[n11] = Bind.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Bind.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Bind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x994;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Bind", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Bind.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Bind.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/Bind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Bind.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(Bind.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

