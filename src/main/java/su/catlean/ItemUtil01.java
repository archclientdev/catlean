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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.Icon;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder137;

final class ItemUtil01 {
    @NotNull
    private final String y;
    @NotNull
    private final String Q;
    @NotNull
    private final EnumHolder137 Z;
    private final int s;
    @Nullable
    private final ItemStack m;
    private float G;
    @NotNull
    private final ClickGuiState S;
    private final float J;
    @NotNull
    private final ReflectionUtil84 n;
    @NotNull
    private final Icon f;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    /*
     * Exception decompiling
     */
    public ItemUtil01(@NotNull String title, @NotNull String message, @NotNull EnumHolder137 type, int time, @Nullable ItemStack item, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ItemUtil01(String string, String string2, EnumHolder137 v62, int n10, long l10, ItemStack itemStack, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x69F78E49B53EL;
        if ((n11 & ItemUtil01.b("a", (int)30037, (long)(0x259E65931DA426C3L ^ l10))) != 0) {
            itemStack = null;
        }
        this(string, string2, v62, n10, itemStack, l11);
    }

    @NotNull
    public final String j() {
        return this.y;
    }

    @NotNull
    public final String T() {
        return this.Q;
    }

    @NotNull
    public final EnumHolder137 W() {
        return this.Z;
    }

    public final int l() {
        return this.s;
    }

    @Nullable
    public final ItemStack L() {
        return this.m;
    }

    public final float y() {
        return this.G;
    }

    public final void b(float f10) {
        this.G = f10;
    }

    @NotNull
    public final ClickGuiState R() {
        return this.S;
    }

    public final float n() {
        return this.J;
    }

    @NotNull
    public final ReflectionUtil84 C() {
        return this.n;
    }

    @NotNull
    public final Icon F() {
        return this.f;
    }

    public final boolean s(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x17077211D1C3L;
        return this.ReflectionUtil98.C(this.s, l11);
    }

    @NotNull
    public final String p() {
        return this.y;
    }

    @NotNull
    public final String i() {
        return this.Q;
    }

    @NotNull
    public final EnumHolder137 Y() {
        return this.Z;
    }

    public final int x() {
        return this.s;
    }

    @Nullable
    public final ItemStack e() {
        return this.m;
    }

    @NotNull
    public final ItemUtil01 P(long a10, @NotNull String title, @NotNull String message, @NotNull EnumHolder137 type, int time, @Nullable ItemStack item) {
        long l10 = (a10 = a ^ a10) ^ 0x2C7C1B01D762L;
        Intrinsics.checkNotNullParameter(title, (String)((Object)ItemUtil01.a("e", (int)11064, (long)(0x4542E484CB8BB518L ^ a10))));
        Intrinsics.checkNotNullParameter(message, (String)((Object)ItemUtil01.a("e", (int)9247, (long)(0x5AFF3762CAD4BA3CL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)type, (String)((Object)ItemUtil01.a("e", (int)25632, (long)(0x75D6C08694ABFA02L ^ a10))));
        return new ItemUtil01(title, message, type, time, item, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ItemUtil01 I(ItemUtil01 var0, String var1Fixall, String var2_2, EnumHolder137 var3_3, int var4_4, long var5_5, ItemStack var7_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        var10_9 = (var5_5 = ItemUtil01.a ^ var5_5) ^ 62355900530317L;
                                        var12_10 = ReflectionInterop.a("A", (long)-5763353809797747692L, (long)var5_5);
                                        try {
                                            EnumHolder135 = var8_7 & 1;
                                            if (var12_10 != false) break block11;
                                            if (EnumHolder135 == 0) break block12;
                                        }
                                        catch (NoWhenBranchMatchedException Proxy) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        var1Fixall = var0.y;
                                    }
                                    EnumHolder135 = var8_7 & WatermarkWidget;
                                }
                                try {
                                    ShaderManager = var12_10;
                                    if (var5_5 >= 0L) {
                                        if (ShaderManager != false) break block13;
                                        if (EnumHolder135 == 0) break block14;
                                    }
                                    ** GOTO lbl34
                                }
                                catch (NoWhenBranchMatchedException Internal36) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                var2_2 = var0.Q;
                            }
                            EnumHolder135 = var8_7 & 4;
                        }
                        try {
                            ShaderManager = var12_10;
lbl34:
                            // WatermarkWidget sources

                            if (var5_5 >= 0L) {
                                if (ShaderManager != false) break block15;
                                if (EnumHolder135 == 0) break block16;
                            }
                            ** GOTO lbl49
                        }
                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                            throw new NoWhenBranchMatchedException();
                        }
                        var3_3 = var0.Z;
                    }
                    EnumHolder135 = var8_7 & ItemUtil01.b("a", (int)1176, (long)(7102214747195730384L ^ var5_5));
                }
                try {
                    ShaderManager = var12_10;
lbl49:
                    // WatermarkWidget sources

                    if (ShaderManager != false) break block17;
                    if (EnumHolder135 == 0) break block18;
                }
                catch (NoWhenBranchMatchedException EnumHolder136) {
                    throw new NoWhenBranchMatchedException();
                }
                var4_4 = var0.s;
            }
            EnumHolder135 = var8_7 & ItemUtil01.b("a", (int)27169, (long)(5887359969465567083L ^ var5_5));
        }
        if (EnumHolder135 != 0) {
            var7_6 = var0.m;
        }
        return var0.P(var10_9, var1Fixall, var2_2, var3_3, var4_4, var7_6);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x3D0EAB1CFC80L;
        ItemStack itemStack = this.m;
        int n10 = this.s;
        EnumHolder137 v62 = this.Z;
        String string = this.Q;
        String string2 = this.y;
        long cfr_ignored_0 = 0x2ACF06839E09537BL ^ l10;
        long cfr_ignoredFixall = 0x7C7C23C32C376FF7L ^ l10;
        long cfr_ignored_2 = 0x1D5E870D634FBED8L ^ l10;
        long cfr_ignored_3 = 0x206734DB25E70636L ^ l10;
        long cfr_ignored_4 = 0x7D76DDD620FA8ECAL ^ l10;
        return "Notification(title=" + string2 + ", message=" + string + ", type=" + v62 + ", time=" + n10 + ", item=" + itemStack + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        block6: {
            ItemStack itemStack;
            block4: {
                block5: {
                    long l10 = a ^ 0x1BDE4D56ACF2L;
                    n12 = this.y.hashCode();
                    long cfr_ignored_0 = 0x3FECFA4F13D00EA5L ^ l10;
                    n12 = n12 * 31 + this.Q.hashCode();
                    int n13 = 11;
                    long cfr_ignoredFixall = 0x193C32F20014837AL ^ l10;
                    n12 = n12 * 31 + this.Z.hashCode();
                    long cfr_ignored_2 = 0x193C32F20014837AL ^ l10;
                    n12 = n12 * 31 + Integer.hashCode(this.s);
                    try {
                        try {
                            long cfr_ignored_3 = 0x193C32F20014837AL ^ l10;
                            n11 = n12 * 31;
                            itemStack = this.m;
                            if (n13 == 0) break block4;
                            if (itemStack != null) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                itemStack = this.m;
            }
            n10 = itemStack.hashCode();
        }
        n12 = n11 + n10;
        return n12;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                int n10;
                block38: {
                    ItemUtil01 a52;
                    block39: {
                        ItemUtil01 a53;
                        block36: {
                            block37: {
                                block35: {
                                    boolean bl3;
                                    block33: {
                                        block34: {
                                            Object object;
                                            block31: {
                                                block32: {
                                                    block29: {
                                                        block30: {
                                                            long l10 = a ^ 0x3EB963629E47L;
                                                            n10 = 0;
                                                            try {
                                                                try {
                                                                    object = this;
                                                                    if (n10 != 0) break block29;
                                                                    if (object != other) break block30;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                return true;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        object = other;
                                                    }
                                                    try {
                                                        try {
                                                            if (n10 != 0) break block31;
                                                            if (object instanceof ItemUtil01) break block32;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        return false;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                object = other;
                                            }
                                            a52 = (ItemUtil01)object;
                                            try {
                                                try {
                                                    bl3 = Intrinsics.areEqual(this.y, a52.y);
                                                    if (n10 != 0) break block33;
                                                    if (bl3) break block34;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                return false;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            a53 = this;
                                            if (n10 != 0) break block35;
                                            bl3 = Intrinsics.areEqual(a53.Q, a52.Q);
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    try {
                                        if (!bl3) {
                                            return false;
                                        }
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    a53 = this;
                                }
                                try {
                                    try {
                                        if (n10 != 0) break block36;
                                        if (a53.Z == a52.Z) break block37;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return false;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            a53 = this;
                        }
                        try {
                            try {
                                bl2 = a53.s;
                                if (n10 != 0) break block38;
                                if (bl2 == a52.s) break block39;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            return false;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    bl2 = Intrinsics.areEqual(this.m, a52.m);
                }
                try {
                    try {
                        if (n10 != 0) break block40;
                        if (bl2) break block41;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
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
                            ItemUtil01.a = KeyCombiner.a(575509860422722255L, 3841040366200456269L, MethodHandles.lookup().lookupClass()).a(162807485816208L);
                            ItemUtil01.d = new HashMap<K, V>(13);
                            var16 = ItemUtil01.a ^ 81319648703432L;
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
                            var25_3 = new String[11];
                            var23_4 = 0;
                            var22_5 = "{\u00a3d!\u00f0\u009f\u0080\u00ab\u00ea\u00e8\u00c7z\u00ab\u00fcN\u00a2\u0010\u0001\u00de\u00e2{%\u00e6\u00b2)\u00d8\u00ab\u00fa\u00f7P\u00c02\u00a6\u0010\u00dd\u00dagx\u00fd@\u00d4\u001ff\u00ac\u00c6\u00ad\u0000cr1(\u00b9\u00a9\u00fc\u00f7\u00c2\u00daT`\u0001\u00a9t\u00dfNPRq\u001f\t\u00b9\u0019\u0095\f\u0095^\u00b7\u008dn\u0017\u00eaB\u0089\u00c0\u00a0\u00f5\u0087\u0007\u00bd\u00e5F\u0003\u0010\u00d4P2\u00b4!\u00c1\u0003.6\u00bd\u00e2k\u00ab\u009d\u008e\u00d3\u0010\u00f3\u0099/a\u00f8|\u0000\u0016\u00ca\u00d2\u00a4\u009bm*\u00de,\u0010\u0015\u00d4\u0091\u00af\u00d7\u009e\u000b\u00c9`PiH\u001a\u00ad\u00f7\u00fa\u0010X\u008f\u00eb\u000f\u00f7\u00b4\u0082\u00c4\u00b4\u00e0\u00bb\u00cd\u008f\u00b0\u009d_\u0010\u00d2M\u009e[\u00cb\u00ac\u00a2\u00b1\u00f5c\u00c6~\u00e6\u00a6\u001cL";
                            var24_6 = "{\u00a3d!\u00f0\u009f\u0080\u00ab\u00ea\u00e8\u00c7z\u00ab\u00fcN\u00a2\u0010\u0001\u00de\u00e2{%\u00e6\u00b2)\u00d8\u00ab\u00fa\u00f7P\u00c02\u00a6\u0010\u00dd\u00dagx\u00fd@\u00d4\u001ff\u00ac\u00c6\u00ad\u0000cr1(\u00b9\u00a9\u00fc\u00f7\u00c2\u00daT`\u0001\u00a9t\u00dfNPRq\u001f\t\u00b9\u0019\u0095\f\u0095^\u00b7\u008dn\u0017\u00eaB\u0089\u00c0\u00a0\u00f5\u0087\u0007\u00bd\u00e5F\u0003\u0010\u00d4P2\u00b4!\u00c1\u0003.6\u00bd\u00e2k\u00ab\u009d\u008e\u00d3\u0010\u00f3\u0099/a\u00f8|\u0000\u0016\u00ca\u00d2\u00a4\u009bm*\u00de,\u0010\u0015\u00d4\u0091\u00af\u00d7\u009e\u000b\u00c9`PiH\u001a\u00ad\u00f7\u00fa\u0010X\u008f\u00eb\u000f\u00f7\u00b4\u0082\u00c4\u00b4\u00e0\u00bb\u00cd\u008f\u00b0\u009d_\u0010\u00d2M\u009e[\u00cb\u00ac\u00a2\u00b1\u00f5c\u00c6~\u00e6\u00a6\u001cL".length();
                            var21_7 = 16;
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
                                var25_3[var23_4++] = ItemUtil01.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00bb\u00e3\"Z\u00bd\u008f\u00afh\u0014\u00af5\u00d8\u0092\u00dd*\u00ca\u0012\u009d\u00a1\u00e1\u00e0k\b\u00bf\u0010\u00cbL\u00bdw\u00bf\u0005\u00c9\u0010ja\u0085\u001ed\u0001\u00bb+=7\u001bn\u00c1\u00ebA\u0003";
                                var24_6 = "\u00bb\u00e3\"Z\u00bd\u008f\u00afh\u0014\u00af5\u00d8\u0092\u00dd*\u00ca\u0012\u009d\u00a1\u00e1\u00e0k\b\u00bf\u0010\u00cbL\u00bdw\u00bf\u0005\u00c9\u0010ja\u0085\u001ed\u0001\u00bb+=7\u001bn\u00c1\u00ebA\u0003".length();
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
                                var25_3[var23_4++] = ItemUtil01.a(var26_9).intern();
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
                    ItemUtil01.b = var25_3;
                    ItemUtil01.c = new String[11];
                    ItemUtil01.h = new HashMap<K, V>(13);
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
                    var9_14 = "\u00f7\u00d5\u008f\u0084\u00d3\u00d7\u009f$h\u0014\u00e00\u00b8\u000b\u00c0\u0010\u00c4\u009f\u009a3\u009f\u0081\u00e8E";
                    var10_15 = "\u00f7\u00d5\u008f\u0084\u00d3\u00d7\u009f$h\u0014\u00e00\u00b8\u000b\u00c0\u0010\u00c4\u009f\u009a3\u009f\u0081\u00e8E".length();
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
                        var9_14 = "W\u0013\u0010$\u0000\u009ak\u00e5u\u00cc$\u00f0\u00bf\u00b7\u009d\u00cf";
                        var10_15 = "W\u0013\u0010$\u0000\u009ak\u00e5u\u00cc$\u00f0\u00bf\u00b7\u009d\u00cf".length();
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
            ItemUtil01.e = var11_12;
            ItemUtil01.g = new Integer[5];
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
        var2_22 = -6327849133398016809L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ItemUtil01.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x733C;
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
                throw new RuntimeException("su/catlean/ItemUtil01", exception);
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
            ItemUtil01.c[n11] = ItemUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5CD2;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemUtil01", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemUtil01.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemUtil01.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtil01.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

