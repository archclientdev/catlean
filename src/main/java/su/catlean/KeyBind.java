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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class KeyBind {
    @NotNull
    private final String R;
    @NotNull
    private final String Z;
    @NotNull
    private final String T;
    @NotNull
    private final ClickGuiState x;
    private boolean F;
    private static String[] r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    public KeyBind(@NotNull String name, @NotNull String bind, @NotNull String extra, @NotNull ClickGuiState animation, boolean removing, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)KeyBind.a("r", (int)4825, (long)(0x7814DF12A429074AL ^ a10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)KeyBind.a("r", (int)5293, (long)(0x44ADBD91F7A40131L ^ a10))));
        Intrinsics.checkNotNullParameter(extra, (String)((Object)KeyBind.a("r", (int)4776, (long)(0x62209AC1D6CE8737L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)KeyBind.a("r", (int)17932, (long)(0x575EDEFFBCADD39EL ^ a10))));
        this.R = name;
        this.Z = bind;
        this.T = extra;
        this.x = animation;
        this.F = removing;
    }

    public /* synthetic */ _3(String string, short s10, int n10, String string2, String string3, ClickGuiState aa2, short s11, boolean bl2, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10;
        long l11 = l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x59A857F1B11L;
        long l13 = l11 ^ 0x4CDEE301FFB1L;
        int n12 = (int)(l13 >>> 48);
        int n13 = (int)(l13 << 16 >>> 48);
        int n14 = (int)(l13 << 32 >>> 32);
        if ((n11 & 4) != 0) {
            string3 = "";
        }
        if ((n11 & KeyBind.b("k", (int)6517, (long)(0x674B9F3FD0E843A7L ^ l10))) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, h, (short)n12, (short)n13, n14);
        }
        if ((n11 & KeyBind.b("k", (int)8881, (long)(0x6786B7F63EB5F861L ^ l10))) != 0) {
            bl2 = false;
        }
        this(string, string2, string3, aa2, bl2, l12);
    }

    @NotNull
    public final String E() {
        return this.R;
    }

    @NotNull
    public final String Z() {
        return this.Z;
    }

    @NotNull
    public final String Y() {
        return this.T;
    }

    @NotNull
    public final ClickGuiState t() {
        return this.x;
    }

    public final boolean i() {
        return this.F;
    }

    public final void t(boolean bl2) {
        this.F = bl2;
    }

    @NotNull
    public final String v() {
        return this.R;
    }

    @NotNull
    public final String F() {
        return this.Z;
    }

    @NotNull
    public final String R() {
        return this.T;
    }

    @NotNull
    public final ClickGuiState a() {
        return this.x;
    }

    public final boolean O() {
        return this.F;
    }

    @NotNull
    public final KeyBind z(char a10, char a11, @NotNull String name, @NotNull String bind, @NotNull String extra, @NotNull ClickGuiState animation, boolean removing, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x3EE0898E59EBL;
        Intrinsics.checkNotNullParameter(name, (String)((Object)KeyBind.a("r", (int)4197, (long)(0x383F6B189A69322AL ^ l10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)KeyBind.a("r", (int)5209, (long)(0x22E0AE93F190B614L ^ l10))));
        Intrinsics.checkNotNullParameter(extra, (String)((Object)KeyBind.a("r", (int)8234, (long)(0x49BD3ABDF9E4826CL ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)KeyBind.a("r", (int)10525, (long)(0x4380D3BE38DC8B53L ^ l10))));
        return new KeyBind(name, bind, extra, animation, removing, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ KeyBind k(long var0, KeyBind var2Fixall, String var3_2, String var4_3, String var5_4, ClickGuiState var6_5, boolean var7_6, int var8_7, Object var9_8) {
        block24: {
            block23: {
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                block17: {
                                    block18: {
                                        block15: {
                                            block16: {
                                                EnumHolder135 = (var0 = KeyBind.a ^ var0) ^ 105528687508804L;
                                                var10_9 = (int)(EnumHolder135 >>> 48);
                                                var11_10 = (int)(EnumHolder135 << 16 >>> 48);
                                                var12_11 = (int)(EnumHolder135 << 32 >>> 32);
                                                var13_12 = ReflectionInterop.a("A", (long)4790468670926549955L, (long)var0);
                                                try {
                                                    Proxy = var8_7 & 1;
                                                    if (var13_12 != null) break block15;
                                                    if (Proxy == 0) break block16;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                var3_2 = var2Fixall.R;
                                            }
                                            Proxy = var8_7 & WatermarkWidget;
                                        }
                                        try {
                                            Internal36 = var13_12;
                                            if (var0 >= 0L) {
                                                if (Internal36 != null) break block17;
                                                if (Proxy == 0) break block18;
                                            }
                                            ** GOTO lbl38
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        var4_3 = var2Fixall.Z;
                                    }
                                    Proxy = var8_7 & 4;
                                }
                                try {
                                    Internal36 = var13_12;
lbl38:
                                    // WatermarkWidget sources

                                    if (var0 > 0L) {
                                        if (Internal36 != null) break block19;
                                        if (Proxy == 0) break block20;
                                    }
                                    ** GOTO lbl53
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                var5_4 = var2Fixall.T;
                            }
                            Proxy = var8_7 & KeyBind.b("k", (int)27671, (long)(882503536068798276L ^ var0));
                        }
                        try {
                            Internal36 = var13_12;
lbl53:
                            // WatermarkWidget sources

                            if (var0 > 0L) {
                                if (Internal36 != null) break block21;
                                if (Proxy == 0) break block22;
                            }
                            ** GOTO lbl69
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                        var6_5 = var2Fixall.x;
                    }
                    Proxy = var8_7 & KeyBind.b("k", (int)20825, (long)(339744237580655112L ^ var0));
                }
                try {
                    try {
                        Internal36 = var13_12;
lbl69:
                        // WatermarkWidget sources

                        if (Internal36 != null) break block23;
                        if (Proxy == 0) break block24;
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    Proxy = (int)var2Fixall.F;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
            }
            var7_6 = Proxy;
        }
        return var2Fixall.z((char)var10_9, (char)var11_10, var3_2, var4_3, var5_4, var6_5, var7_6, var12_11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1AED75971666L;
        boolean bl2 = this.F;
        ClickGuiState aa2 = this.x;
        String string = this.T;
        String string2 = this.Z;
        String string3 = this.R;
        long cfr_ignored_0 = 0x4C18FC1F08F3C42DL ^ l10;
        long cfr_ignoredFixall = 0x5B60331F545BBEL ^ l10;
        long cfr_ignored_2 = 0x315FA09CFA54D600L ^ l10;
        long cfr_ignored_3 = 0xD07C0EE2FDA9452L ^ l10;
        long cfr_ignored_4 = 0x5AD24054893C8CFBL ^ l10;
        return "KeyBind(name=" + string3 + ", bind=" + string2 + ", extra=" + string + ", animation=" + aa2 + ", removing=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x454D5B8EBBFL;
        int n10 = this.R.hashCode();
        long cfr_ignored_0 = 0x35DEC8441B409ABBL ^ l10;
        n10 = n10 * 31 + this.Z.hashCode();
        long cfr_ignoredFixall = 0x84DF3DDE0786DE2L ^ l10;
        n10 = n10 * 31 + this.T.hashCode();
        long cfr_ignored_2 = 0x84DF3DDE0786DE2L ^ l10;
        n10 = n10 * 31 + this.x.hashCode();
        long cfr_ignored_3 = 0x84DF3DDE0786DE2L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.F);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                KeyBind _32;
                CallSite callSite;
                block38: {
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    block35: {
                                        block32: {
                                            block33: {
                                                Object object;
                                                block30: {
                                                    block31: {
                                                        block28: {
                                                            block29: {
                                                                long l10 = a ^ 0x38ED15D7CBA4L;
                                                                callSite = ReflectionInterop.a("A", (long)-6523912150428347186L, (long)l10);
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (callSite != null) break block28;
                                                                        if (object != other) break block29;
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
                                                                if (callSite != null) break block30;
                                                                if (object instanceof KeyBind) break block31;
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
                                                _32 = (KeyBind)object;
                                                try {
                                                    try {
                                                        bl2 = Intrinsics.areEqual(this.R, _32.R);
                                                        if (callSite != null) break block32;
                                                        if (bl2) break block33;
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
                                            bl2 = Intrinsics.areEqual(this.Z, _32.Z);
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block34;
                                                if (bl2) break block35;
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
                                    bl2 = Intrinsics.areEqual(this.T, _32.T);
                                }
                                try {
                                    try {
                                        if (callSite != null) break block36;
                                        if (bl2) break block37;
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
                            bl2 = Intrinsics.areEqual(this.x, _32.x);
                        }
                        try {
                            try {
                                if (callSite != null) break block38;
                                if (bl2) break block39;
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
                    bl2 = this.F;
                }
                try {
                    try {
                        if (callSite != null) break block40;
                        if (bl2 == _32.F) break block41;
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

    public static void F(String[] stringArray) {
        r = stringArray;
    }

    public static String[] N() {
        return r;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            KeyBind.a = KeyCombiner.a(61134621552503393L, 4385469781156184167L, MethodHandles.lookup().lookupClass()).a(84037052594131L);
                            var25 = KeyBind.a ^ 121216092469773L;
                            KeyBind.d = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)-7663285040260854247L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[13];
                            var21_4 = 0;
                            var20_5 = "Q/\u00e6\u00b0\u00e0\b\u00f3\u007f/\u000e\u000b+AF\u0015`\bC-\u0014\u0005\u00c0\u00e3X\u0010q\u0016y()`\u0007\u0080\u00da+\u00ef\u00ec_L3\u001b \u0005v\u0091@\u00f2\u00fd>\u0018W\u00bemd\u00fcjw<`?v\u00e4\u00f7Q\u00c0o\u00b8\u009f\u0092\u00bdz\u00e17\u00e3\u0010;\u00bcU\u00fb\u000b\u0085\u00f8\u00fb\u00fec\u007f?\u00a6\u00d33\u00ea f\u00b6`\u00e5\f\u009c\u00b0djc\u00f8\u00af\u0088\u00cb\u00c9\u000e\u00e7\u0083\u001fR\u00ca\u00f3p\u00a9\u0016\r\u00fasN\u00e1\u001ea\u0010\u001d\u00ccu!\u0015B\u00f67\u00e8k\u0004\u00d0\u00ae\u00c2\u00d5j\u0010\u00bf<\u008al\u00a4\";\u008b.\u00bcq\u00adk\u007f\u008a. \u00f1\u00aay\u00be]LV\u00ccW\u00c7^\u00d7\u00f7\u00c6\u00b6QF\u00f6Z\u001dL\u00da\u00dc\u0088a\u0092\u0012\u0092\u00a1\u0017B\u0004\u0010<F\u001d\u00d6E\u00fd\u009f@U;Y\u0099\u00fd\u009a\u00a7u\u0010I\u008du\u00f6\u008e\u00a5\u00b5\u00fe\u00e5\u00b3\u009f\u00dc\u0092\u001b\u0000\u009f\u0010\u00f6\u00f0`\u00e6\u0090H\u0014C7\u00c5\u00ba\u00ea\"\u00e9]\u001e";
                            var22_6 = "Q/\u00e6\u00b0\u00e0\b\u00f3\u007f/\u000e\u000b+AF\u0015`\bC-\u0014\u0005\u00c0\u00e3X\u0010q\u0016y()`\u0007\u0080\u00da+\u00ef\u00ec_L3\u001b \u0005v\u0091@\u00f2\u00fd>\u0018W\u00bemd\u00fcjw<`?v\u00e4\u00f7Q\u00c0o\u00b8\u009f\u0092\u00bdz\u00e17\u00e3\u0010;\u00bcU\u00fb\u000b\u0085\u00f8\u00fb\u00fec\u007f?\u00a6\u00d33\u00ea f\u00b6`\u00e5\f\u009c\u00b0djc\u00f8\u00af\u0088\u00cb\u00c9\u000e\u00e7\u0083\u001fR\u00ca\u00f3p\u00a9\u0016\r\u00fasN\u00e1\u001ea\u0010\u001d\u00ccu!\u0015B\u00f67\u00e8k\u0004\u00d0\u00ae\u00c2\u00d5j\u0010\u00bf<\u008al\u00a4\";\u008b.\u00bcq\u00adk\u007f\u008a. \u00f1\u00aay\u00be]LV\u00ccW\u00c7^\u00d7\u00f7\u00c6\u00b6QF\u00f6Z\u001dL\u00da\u00dc\u0088a\u0092\u0012\u0092\u00a1\u0017B\u0004\u0010<F\u001d\u00d6E\u00fd\u009f@U;Y\u0099\u00fd\u009a\u00a7u\u0010I\u008du\u00f6\u008e\u00a5\u00b5\u00fe\u00e5\u00b3\u009f\u00dc\u0092\u001b\u0000\u009f\u0010\u00f6\u00f0`\u00e6\u0090H\u0014C7\u00c5\u00ba\u00ea\"\u00e9]\u001e".length();
                            var19_7 = 24;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = KeyBind.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u00a7\u00b4\u008fH\u00cb\u0089ks3\u009f\u00ef\u00d8j\u00e5\u0007\u00c2\\\u009c\u00f2\u00d7\u00ec\u00a4\u00f0\u00b0\u0018L\u00db\u0014Gq\u00a4\u00e7&\u00da\u00f0\u00b5#\u00cem\u00c1wf\u00ee><\u00d4\u00bd\u00f5\u008e";
                                var22_6 = "\u00a7\u00b4\u008fH\u00cb\u0089ks3\u009f\u00ef\u00d8j\u00e5\u0007\u00c2\\\u009c\u00f2\u00d7\u00ec\u00a4\u00f0\u00b0\u0018L\u00db\u0014Gq\u00a4\u00e7&\u00da\u00f0\u00b5#\u00cem\u00c1wf\u00ee><\u00d4\u00bd\u00f5\u008e".length();
                                var19_7 = 24;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = KeyBind.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl52:
                            // 1 sources

                            ** continue;
                        }
                    }
                    KeyBind.b = var23_3;
                    KeyBind.c = new String[13];
                    KeyBind.g = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[6];
                    var8_13 = 0;
                    var9_14 = "&\u008a%-\u00a0\u00fd\u0092_\u0019f*t\u009f\u0083\u00c4\u00df]\u00b1jt\u0000\u0093\u00fa\u00a7\u00b9\u008c\u000b\u00dd\u00e2nY\u008c";
                    var10_15 = "&\u008a%-\u00a0\u00fd\u0092_\u0019f*t\u009f\u0083\u00c4\u00df]\u00b1jt\u0000\u0093\u00fa\u00a7\u00b9\u008c\u000b\u00dd\u00e2nY\u008c".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "%\u00da\u00a3\u00f3\u00fe]\u001c\u00d1\u00d6)/|\u00a5B\u00ab\u008e";
                        var10_15 = "%\u00da\u00a3\u00f3\u00fe]\u001c\u00d1\u00d6)/|\u00a5B\u00ab\u008e".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl92:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                switch (v13) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl105:
                    // 1 sources

                    ** continue;
                }
            }
            KeyBind.e = var11_12;
            KeyBind.f = new Integer[6];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 3169363208463322393L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        KeyBind.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x33A3;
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
                throw new RuntimeException("su/catlean/KeyBind", exception);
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
            KeyBind.c[n11] = KeyBind.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = KeyBind.a(n10, l10);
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
            throw new RuntimeException("su/catlean/KeyBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x9C7;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/KeyBind", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            KeyBind.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = KeyBind.b(n10, l10);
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
            throw new RuntimeException("su/catlean/KeyBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(KeyBind.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(KeyBind.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

