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

public final class GuiSelector {
    private final float j;
    private final float s;
    private final float h;
    @NotNull
    private final Enum c;
    @NotNull
    private final ClickGuiState G;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long k;

    public GuiSelector(float x10, float y10, float w2, @NotNull Enum value, @NotNull ClickGuiState animation, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(value, (String)((Object)GuiSelector.a("n", (int)2283, (long)(0x4E3119454AF154B5L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)GuiSelector.a("n", (int)8808, (long)(0x5754F06921B67E37L ^ a10))));
        this.j = x10;
        this.s = y10;
        this.h = w2;
        this.c = value;
        this.G = animation;
    }

    public /* synthetic */ pc(int n10, float f10, float f11, float f12, Enum enum_, char c10, ClickGuiState aa2, int n11, DefaultConstructorMarker defaultConstructorMarker, char c11) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x458DDC6BAF7AL;
        int n12 = (int)(l12 >>> 48);
        int n13 = (int)(l12 << 16 >>> 48);
        int n14 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x4574779FCB0DL;
        if ((n11 & GuiSelector.b("r", (int)20527, (long)(0x561474FFE2BCCC91L ^ l10))) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_EXPO, k, (short)n12, (short)n13, n14);
        }
        this(f10, f11, f12, enum_, aa2, l13);
    }

    public final float a() {
        return this.j;
    }

    public final float G() {
        return this.s;
    }

    public final float Y() {
        return this.h;
    }

    @NotNull
    public final Enum I() {
        return this.c;
    }

    @NotNull
    public final ClickGuiState l() {
        return this.G;
    }

    public final float d() {
        return this.j;
    }

    public final float B() {
        return this.s;
    }

    public final float f() {
        return this.h;
    }

    @NotNull
    public final Enum j() {
        return this.c;
    }

    @NotNull
    public final ClickGuiState L() {
        return this.G;
    }

    @NotNull
    public final GuiSelector U(float x10, int a10, float y10, short a11, float w2, @NotNull Enum value, char a12, @NotNull ClickGuiState animation) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3B9A8BD14AB6L;
        Intrinsics.checkNotNullParameter(value, (String)((Object)GuiSelector.a("n", (int)15304, (long)(0x457FC1C0C904F390L ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)GuiSelector.a("n", (int)24036, (long)(0x6186DA288FBE95BEL ^ l10))));
        return new GuiSelector(x10, y10, w2, value, animation, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ GuiSelector C(GuiSelector var0, long var1Fixall, float var3_2, float var4_3, float var5_4, Enum var6_5, ClickGuiState var7_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = (var1Fixall = GuiSelector.a ^ var1Fixall) ^ 110126860077803L;
                                        var10_9 = (int)(EnumHolder135 >>> 32);
                                        var11_10 = (int)(EnumHolder135 << 32 >>> 48);
                                        var12_11 = (int)(EnumHolder135 << 48 >>> 48);
                                        var13_12 = ReflectionInterop.a("A", (long)6298709363439063652L, (long)var1Fixall);
                                        try {
                                            Proxy = var8_7 & 1;
                                            if (var13_12 != null) break block11;
                                            if (Proxy == 0) break block12;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var3_2 = var0.j;
                                    }
                                    Proxy = var8_7 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_12;
                                    if (var1Fixall >= 0L) {
                                        if (Internal36 != null) break block13;
                                        if (Proxy == 0) break block14;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var4_3 = var0.s;
                            }
                            Proxy = var8_7 & 4;
                        }
                        try {
                            Internal36 = var13_12;
lbl38:
                            // WatermarkWidget sources

                            if (var1Fixall >= 0L) {
                                if (Internal36 != null) break block15;
                                if (Proxy == 0) break block16;
                            }
                            ** GOTO lbl53
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var5_4 = var0.h;
                    }
                    Proxy = var8_7 & GuiSelector.b("r", (int)26724, (long)(3060442547477750073L ^ var1Fixall));
                }
                try {
                    Internal36 = var13_12;
lbl53:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block17;
                    if (Proxy == 0) break block18;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var6_5 = var0.c;
            }
            Proxy = var8_7 & GuiSelector.b("r", (int)748, (long)(404375688307035062L ^ var1Fixall));
        }
        if (Proxy != 0) {
            var7_6 = var0.G;
        }
        return var0.U(var3_2, var10_9, var4_3, (short)var11_10, var5_4, var6_5, (char)var12_11, var7_6);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1C8E9680AC4L;
        ClickGuiState aa2 = this.G;
        Enum enum_ = this.c;
        float f10 = this.h;
        float f11 = this.s;
        float f12 = this.j;
        long cfr_ignored_0 = 0x3EFED886350DF337L ^ l10;
        long cfr_ignoredFixall = 0x6CB27C04F34A21CAL ^ l10;
        long cfr_ignored_2 = 0x751FEF3BCD1BD4ACL ^ l10;
        long cfr_ignored_3 = 0x36EEBD95CAFEBDAL ^ l10;
        long cfr_ignored_4 = 0x36079C18F8E02AL ^ l10;
        return "Selector(x=" + f12 + ", y=" + f11 + ", w=" + f10 + ", value=" + enum_ + ", animation=" + aa2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x2B93D28DB593L;
        int n10 = Float.hashCode(this.j);
        long cfr_ignored_0 = 0x50E36426C268EB34L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.s);
        long cfr_ignoredFixall = 0x1CA33F4BE1742B05L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.h);
        long cfr_ignored_2 = 0x1CA33F4BE1742B05L ^ l10;
        n10 = n10 * 31 + this.c.hashCode();
        long cfr_ignored_3 = 0x1CA33F4BE1742B05L ^ l10;
        n10 = n10 * 31 + this.G.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                CallSite callSite;
                block38: {
                    GuiSelector pc2;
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
                                                                long l10 = a ^ 0x3FDF76EB15E2L;
                                                                callSite = ReflectionInterop.a("A", (long)5334429622857256714L, (long)l10);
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
                                                                if (object instanceof GuiSelector) break block31;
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
                                                pc2 = (GuiSelector)object;
                                                try {
                                                    try {
                                                        bl2 = Float.compare(this.j, pc2.j);
                                                        if (callSite != null) break block32;
                                                        if (!bl2) break block33;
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
                                            bl2 = Float.compare(this.s, pc2.s);
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block34;
                                                if (!bl2) break block35;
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
                                    bl2 = Float.compare(this.h, pc2.h);
                                }
                                try {
                                    try {
                                        if (callSite != null) break block36;
                                        if (!bl2) break block37;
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
                            bl2 = Intrinsics.areEqual(this.c, pc2.c);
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
                    bl2 = Intrinsics.areEqual(this.G, pc2.G);
                }
                try {
                    try {
                        if (callSite != null) break block40;
                        if (bl2) break block41;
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

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            GuiSelector.a = KeyCombiner.a(2611388410877616311L, 7243635019090937377L, MethodHandles.lookup().lookupClass()).a(252277933751627L);
                            GuiSelector.e = new HashMap<K, V>(13);
                            var16 = GuiSelector.a ^ 59004716258221L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[9];
                            var23_4 = 0;
                            var22_5 = "iw\u00e3\u00c0-\u001e\u00f6)0\u0001'6>Z\u001f\n9\u00d1H\u0015\u0014\u0090\u0089,t:F\"\u001e\u00f0=\u0098\u0010\u00c4\u00c6\u00d5\u00d2w\u00f4\u00bc)\u008c\u00d7*?\u00c1f~\u001f\u0010\u00e7\t=\u00c3g\u00aa\u008f\u00a1\u00821,\u00fc\u00cd\u00e6\u00e4_\u0018O+\u00df\u00cd\u00e8\u00e635\u008b@;N=\u00b1\u0003O\u00aa\u00abY\u00fa\u00b7^\u008dN\u0010P\u00da\u00f3\u001cC]\u00a4\u00b8\u00fa\u0007B\u00c28X\b\u00dd \u0081s\u00be\u0012\u00c9\u00c4\u00act\u009d\u00a4\u008f\u00eb\u0015\u00a5\u00ceZUa\u0007\u008d\u00fa\\\u00e0\u008d\u0001\u0087\u00d6A$\u00eb-\u0015 \u00c0\u0098FR?\u00fc.\u001bX\u00f6l(\u00de\u00b4\u001c\u00df\u00f7\u00d0[\u001c\u009f\u0010\u00d7dk\u00d7;E\u00fa\u0090\u0004\u00c5";
                            var24_6 = "iw\u00e3\u00c0-\u001e\u00f6)0\u0001'6>Z\u001f\n9\u00d1H\u0015\u0014\u0090\u0089,t:F\"\u001e\u00f0=\u0098\u0010\u00c4\u00c6\u00d5\u00d2w\u00f4\u00bc)\u008c\u00d7*?\u00c1f~\u001f\u0010\u00e7\t=\u00c3g\u00aa\u008f\u00a1\u00821,\u00fc\u00cd\u00e6\u00e4_\u0018O+\u00df\u00cd\u00e8\u00e635\u008b@;N=\u00b1\u0003O\u00aa\u00abY\u00fa\u00b7^\u008dN\u0010P\u00da\u00f3\u001cC]\u00a4\u00b8\u00fa\u0007B\u00c28X\b\u00dd \u0081s\u00be\u0012\u00c9\u00c4\u00act\u009d\u00a4\u008f\u00eb\u0015\u00a5\u00ceZUa\u0007\u008d\u00fa\\\u00e0\u008d\u0001\u0087\u00d6A$\u00eb-\u0015 \u00c0\u0098FR?\u00fc.\u001bX\u00f6l(\u00de\u00b4\u001c\u00df\u00f7\u00d0[\u001c\u009f\u0010\u00d7dk\u00d7;E\u00fa\u0090\u0004\u00c5".length();
                            var21_7 = 32;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = GuiSelector.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u000e\u00f4\u00e91\u00d0\u00d5\u0085\u00f9\u00c5\u00d3\u0001\u00db\u001a `\b`\u00e5\u0095$\u00b3\u00ee\u0093<\u00bevj\u00e2c\u00f5\u00b8\u00a3\u0010\u0092\u0089\u00f3\u00a8{\u00f3\u0098\u001c?\u00b5I\u00dfK,`\u0092";
                                var24_6 = "\u000e\u00f4\u00e91\u00d0\u00d5\u0085\u00f9\u00c5\u00d3\u0001\u00db\u001a `\b`\u00e5\u0095$\u00b3\u00ee\u0093<\u00bevj\u00e2c\u00f5\u00b8\u00a3\u0010\u0092\u0089\u00f3\u00a8{\u00f3\u0098\u001c?\u00b5I\u00dfK,`\u0092".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = GuiSelector.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    GuiSelector.b = var25_3;
                    GuiSelector.d = new String[9];
                    GuiSelector.i = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "\u00a1\u00ce\u001f\u00cf\u0099\u0096\u0007\u0080z\u00c3`\u00eb\u0007\u00f5~\u0006\u00b9\u0000\u00ad\u00ec\u00f2y\u00e4\u00ff";
                    var10_15 = "\u00a1\u00ce\u001f\u00cf\u0099\u0096\u0007\u0080z\u00c3`\u00eb\u0007\u00f5~\u0006\u00b9\u0000\u00ad\u00ec\u00f2y\u00e4\u00ff".length();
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
lbl78:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "Wm\u00c7L\u00d7\u00ce\u00f6\u000fH4\u00cc:\u009b\\\u00df{";
                        var10_15 = "Wm\u00c7L\u00d7\u00ce\u00f6\u000fH4\u00cc:\u009b\\\u00df{".length();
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
lbl91:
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
lbl104:
                    // 1 sources

                    ** continue;
                }
            }
            GuiSelector.f = var11_12;
            GuiSelector.g = new Integer[5];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl118:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 2854409528788779321L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiSelector.k = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4A3D;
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
                throw new RuntimeException("su/catlean/GuiSelector", exception);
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
            GuiSelector.d[n11] = GuiSelector.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiSelector.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiSelector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1F63;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/GuiSelector", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiSelector.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiSelector.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiSelector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiSelector.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiSelector.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

