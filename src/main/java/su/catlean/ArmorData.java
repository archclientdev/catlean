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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.AutoArmor;

final class ArmorData {
    @NotNull
    private final EquipmentSlot i;
    private final int A;
    private int X;
    private int F;
    private int s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ArmorData(@NotNull EquipmentSlot equipmentSlot, int armorSlot, int prevProt, int newSlot, int newProtection, int a10, int a11) {
        long l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(equipmentSlot, (String)((Object)ArmorData.a("t", (int)15855, (long)(0x2181C29692EA6C6AL ^ l10))));
        this.i = equipmentSlot;
        this.A = armorSlot;
        this.X = prevProt;
        this.F = newSlot;
        this.s = newProtection;
    }

    @NotNull
    public final EquipmentSlot f() {
        return this.i;
    }

    public final int F() {
        return this.A;
    }

    public final int r() {
        return this.X;
    }

    public final void x(int n10) {
        this.X = n10;
    }

    public final int t() {
        return this.F;
    }

    public final void j(int n10) {
        this.F = n10;
    }

    public final int R() {
        return this.s;
    }

    public final void l(int n10) {
        this.s = n10;
    }

    public final void O(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x14C275A9FB82L;
        long l13 = l11 ^ 0x74F12CE04376L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        ItemStack itemStack = Mc.f(l12).getInventory().getStack(this.A);
        Intrinsics.checkNotNullExpressionValue(itemStack, (String)((Object)ArmorData.a("t", (int)19402, (long)(0x19277F34E5EC643AL ^ l10))));
        ItemStack itemStack2 = itemStack;
        AutoArmor to2 = AutoArmor.J;
        this.X = AutoArmor.N(n10, (char)n11, to2, (short)n12, itemStack2);
        this.F = -1;
        this.s = -1;
    }

    @NotNull
    public final EquipmentSlot Z() {
        return this.i;
    }

    public final int g() {
        return this.A;
    }

    public final int m() {
        return this.X;
    }

    public final int W() {
        return this.F;
    }

    public final int G() {
        return this.s;
    }

    @NotNull
    public final ArmorData d(@NotNull EquipmentSlot equipmentSlot, long a10, int armorSlot, int prevProt, int newSlot, int newProtection) {
        long l10 = (a10 = a ^ a10) ^ 0x4FFBD0577304L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(equipmentSlot, (String)((Object)ArmorData.a("t", (int)29373, (long)(0x7AFFF0AE5AC2C909L ^ a10))));
        return new ArmorData(equipmentSlot, armorSlot, prevProt, newSlot, newProtection, n10, n11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ArmorData a(ArmorData var0, long var1Fixall, EquipmentSlot var3_2, int var4_3, int var5_4, int var6_5, int var7_6, int var8_7, Object var9_8) {
        block27: {
            block26: {
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        block18: {
                                            block19: {
                                                var10_9 = (var1Fixall = ArmorData.a ^ var1Fixall) ^ 48102431669091L;
                                                var12_10 = ReflectionInterop.a("A", (long)-3533744695866334352L, (long)var1Fixall);
                                                try {
                                                    EnumHolder135 = var8_7 & 1;
                                                    if (var12_10 != null) break block18;
                                                    if (EnumHolder135 == 0) break block19;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw new NumberFormatException();
                                                }
                                                var3_2 = var0.i;
                                            }
                                            EnumHolder135 = var8_7 & WatermarkWidget;
                                        }
                                        try {
                                            ShaderManager = var12_10;
                                            if (var1Fixall > 0L) {
                                                if (ShaderManager != null) break block20;
                                                if (EnumHolder135 == 0) break block21;
                                            }
                                            ** GOTO lbl34
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var4_3 = var0.A;
                                    }
                                    EnumHolder135 = var8_7 & 4;
                                }
                                try {
                                    ShaderManager = var12_10;
lbl34:
                                    // WatermarkWidget sources

                                    if (var1Fixall > 0L) {
                                        if (ShaderManager != null) break block22;
                                        if (EnumHolder135 == 0) break block23;
                                    }
                                    ** GOTO lbl49
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var5_4 = var0.X;
                            }
                            EnumHolder135 = var8_7 & ArmorData.b("y", (int)32602, (long)(1242585087201491176L ^ var1Fixall));
                        }
                        try {
                            ShaderManager = var12_10;
lbl49:
                            // WatermarkWidget sources

                            if (var1Fixall > 0L) {
                                if (ShaderManager != null) break block24;
                                if (EnumHolder135 == 0) break block25;
                            }
                            ** GOTO lbl65
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var6_5 = var0.F;
                    }
                    EnumHolder135 = var8_7 & ArmorData.b("y", (int)28799, (long)(7788436826925610958L ^ var1Fixall));
                }
                try {
                    try {
                        ShaderManager = var12_10;
lbl65:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block26;
                        if (EnumHolder135 == 0) break block27;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = var0.s;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
            }
            var7_6 = EnumHolder135;
        }
        try {
            RenderUtil08 = var0.d(var3_2, var10_9, var4_3, var5_4, var6_5, var7_6);
            if (var1Fixall >= 0L && ReflectionInterop.a("A", (long)-3580743153557255388L, (long)var1Fixall) == null) {
                ReflectionInterop.a("A", (Object)new String[3], (long)-3541840207657112207L, (long)var1Fixall);
            }
        }
        catch (NumberFormatException ItemUtil10) {
            throw new NumberFormatException();
        }
        return RenderUtil08;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x56FBE9139E85L;
        int n10 = this.s;
        int n11 = this.F;
        int n12 = this.X;
        int n13 = this.A;
        EquipmentSlot equipmentSlot = this.i;
        long cfr_ignored_0 = 0x3B383CF1D612BB9BL ^ l10;
        long cfr_ignoredFixall = 0x7C67564DAED37AC3L ^ l10;
        long cfr_ignored_2 = 0x54E753B1BA123414L ^ l10;
        long cfr_ignored_3 = 0x4897652DCDDC68FFL ^ l10;
        long cfr_ignored_4 = 0x4B65D8F0870ACF1AL ^ l10;
        return "ArmorData(equipmentSlot=" + equipmentSlot + ", armorSlot=" + n13 + ", prevProt=" + n12 + ", newSlot=" + n11 + ", newProtection=" + n10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x4172F673F88DL;
        int n11 = this.i.hashCode();
        long cfr_ignored_0 = 0x214FBDECB27B4013L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.A);
        long cfr_ignoredFixall = 0x4E4199EFFA3BD285L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.X);
        long cfr_ignored_2 = 0x4E4199EFFA3BD285L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.F);
        long cfr_ignored_3 = 0x4E4199EFFA3BD285L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.s);
        CallSite callSite = ReflectionInterop.a("A", (long)-2245618179583947440L, (long)l10);
        try {
            n10 = n11;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-2263694674679028946L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block41: {
            int n11;
            block39: {
                ArmorData bs2;
                CallSite callSite;
                block40: {
                    block37: {
                        block38: {
                            block35: {
                                block36: {
                                    ArmorData bs3;
                                    block33: {
                                        block34: {
                                            Object object;
                                            block31: {
                                                block32: {
                                                    block29: {
                                                        block30: {
                                                            long l10 = a ^ 0x1078AFE00659L;
                                                            callSite = ReflectionInterop.a("A", (long)2162193067047564164L, (long)l10);
                                                            try {
                                                                try {
                                                                    object = this;
                                                                    if (callSite != null) break block29;
                                                                    if (object != other) break block30;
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
                                                            if (callSite != null) break block31;
                                                            if (object instanceof ArmorData) break block32;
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
                                            bs2 = (ArmorData)object;
                                            try {
                                                try {
                                                    bs3 = this;
                                                    if (callSite != null) break block33;
                                                    if (bs3.i == bs2.i) break block34;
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
                                        bs3 = this;
                                    }
                                    try {
                                        try {
                                            n10 = bs3.A;
                                            n11 = bs2.A;
                                            if (callSite != null) break block35;
                                            if (n10 == n11) break block36;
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
                                n10 = this.X;
                                n11 = bs2.X;
                            }
                            try {
                                try {
                                    if (callSite != null) break block37;
                                    if (n10 == n11) break block38;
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
                        n10 = this.F;
                        n11 = bs2.F;
                    }
                    try {
                        try {
                            if (callSite != null) break block39;
                            if (n10 == n11) break block40;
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
                    n10 = this.s;
                    if (callSite != null) break block41;
                    n11 = bs2.s;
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
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ArmorData.a = KeyCombiner.a(6864541045398594749L, 7338763029862836199L, MethodHandles.lookup().lookupClass()).a(85272714605095L);
                        ArmorData.d = new HashMap<K, V>(13);
                        var11 = ArmorData.a ^ 22728409369157L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "\u001e\u00ca\u000f\u00fbZa>\u00eet\u0019<\u008a\u00b5\u0003\u0098\r\u00b2\u00fc\n\u00f2cM\u00cbs\u0018\u00a4\u00af8\\\u00d0\u00a9\u00a7pK\u00f3\u00a4\u00d5\fzf\u00f1\u001d`V\u00e6\r\u0095\u00ec\u00e7(Mc\u00f0\u00c0\u0018\u00b9*\"f,\u0017fN\u009c*Q\u00d7\u00aa\u008c\u00aa\u0004\u00ee\u00abLe_\u007ffz\u00af\u0005\u00ab\u0017\u009e\u009b\u00fbBOQM\u0018%\u00e3\u00aa\u00a7\u00bb\u008dA\u00e3!o\b\u00e0\u0003\u00170(\u0088\u00af\u00e0_\u00d0\u0081\u009c\u0000 \u001f!\u0093Iro\u00e5@k \u00e2\u00de\u0000 \u00ee\u0093j\\\"\u00a0O\u001e+\u00bb\u00e6\u009du3\u00c2c~\u00b8 @\u00f9\u00ebS\u0000E:\u00a7\u00e9D\u000b\u0080\u0081\u0084\"(\u00b0NR\u00cb^\t\u00c4\u0010\u008d\u00d3\t\u00190\u001e\u0080e";
                        var19_6 = "\u001e\u00ca\u000f\u00fbZa>\u00eet\u0019<\u008a\u00b5\u0003\u0098\r\u00b2\u00fc\n\u00f2cM\u00cbs\u0018\u00a4\u00af8\\\u00d0\u00a9\u00a7pK\u00f3\u00a4\u00d5\fzf\u00f1\u001d`V\u00e6\r\u0095\u00ec\u00e7(Mc\u00f0\u00c0\u0018\u00b9*\"f,\u0017fN\u009c*Q\u00d7\u00aa\u008c\u00aa\u0004\u00ee\u00abLe_\u007ffz\u00af\u0005\u00ab\u0017\u009e\u009b\u00fbBOQM\u0018%\u00e3\u00aa\u00a7\u00bb\u008dA\u00e3!o\b\u00e0\u0003\u00170(\u0088\u00af\u00e0_\u00d0\u0081\u009c\u0000 \u001f!\u0093Iro\u00e5@k \u00e2\u00de\u0000 \u00ee\u0093j\\\"\u00a0O\u001e+\u00bb\u00e6\u009du3\u00c2c~\u00b8 @\u00f9\u00ebS\u0000E:\u00a7\u00e9D\u000b\u0080\u0081\u0084\"(\u00b0NR\u00cb^\t\u00c4\u0010\u008d\u00d3\t\u00190\u001e\u0080e".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ArmorData.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "1\u0097;)M\u007f\u00c1I\u00cd\u008aK`5\u008cv\u0007\u00b5\u008a\u00bad7iQjM3\u00bd\u00cdw\u009f\u008bA^\u001ehc~T\b\u0080\u00f6U:\u00c5\u00c9\u0015\u00db!\u0018T1\u0096\u0091\u008c\u00bb\u001e\u00df\u0007,\\`\u0010\u0083\u00bc\u00fdqo\u00b3G\u0089\u00caC\u008d";
                            var19_6 = "1\u0097;)M\u007f\u00c1I\u00cd\u008aK`5\u008cv\u0007\u00b5\u008a\u00bad7iQjM3\u00bd\u00cdw\u009f\u008bA^\u001ehc~T\b\u0080\u00f6U:\u00c5\u00c9\u0015\u00db!\u0018T1\u0096\u0091\u008c\u00bb\u001e\u00df\u0007,\\`\u0010\u0083\u00bc\u00fdqo\u00b3G\u0089\u00caC\u008d".length();
                            var16_7 = 48;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ArmorData.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ArmorData.b = var20_3;
                ArmorData.c = new String[8];
                ArmorData.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00b1$B1\u0019x\u008b\u00e6\u009a\u001c+J\u00b3$H\u00ff";
                var5_15 = "\u00b1$B1\u0019x\u008b\u00e6\u009a\u001c+J\u00b3$H\u00ff".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "c/8\u00e1\u00d8\u00e6\u0018\u00e8\r\u00e1\u0082\u008a\u0013\u00a5\u00e5\b";
                    var5_15 = "c/8\u00e1\u00d8\u00e6\u0018\u00e8\r\u00e1\u0082\u008a\u0013\u00a5\u00e5\b".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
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
        ArmorData.e = var6_12;
        ArmorData.f = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x567B;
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
                throw new RuntimeException("su/catlean/ArmorData", exception);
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
            ArmorData.c[n11] = ArmorData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ArmorData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ArmorData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x829;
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
                throw new RuntimeException("su/catlean/ArmorData", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ArmorData.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ArmorData.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ArmorData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ArmorData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArmorData.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

