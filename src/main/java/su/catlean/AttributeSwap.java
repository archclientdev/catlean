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
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder60;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Criticals;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AttributeSwap
extends ModuleBase {
    @NotNull
    public static final AttributeSwap V;
    static final KProperty[] L;
    @NotNull
    private static final LambdaFn29 q;
    @NotNull
    private static final LambdaFn41 J;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final LambdaFn29 x;
    private static int T;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AttributeSwap(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5FAA918A561CL;
        long cfr_ignored_0 = 0x5C8E6824BFD39F9AL ^ l10;
        super(l11, "attribute-swap", CategoryRegistry.Q(), null, 4, null);
    }

    private final int L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6AABB00E9FFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)q.k((short)n10, this, L[0], (short)n11, n12)).intValue();
    }

    private final EnumHolder60 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x31FEA9E24223L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder60)((Object)J.k((short)n10, this, L[1], (short)n11, n12));
    }

    private final boolean k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2BB50598988EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, L[WatermarkWidget], (short)n11, n12);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6E5F9AD22D9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, L[3], (short)n11, n12);
    }

    private final boolean d(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x6915EBCC3648L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, L[4], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x106C1717950L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, L[5], (short)n11, n12);
    }

    private final int v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x607C2FC27EA8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3A5FB3AF6BCF97F2L ^ l10;
        return ((Number)x.k((short)n10, this, L[6], (short)n11, n12)).intValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void m(SendPacket var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [33[TRYBLOCK]], but top level block is 41[SWITCH]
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

    @Flow
    private final void X(AfterSendPacket afterSendPacket) {
        block16: {
            int n10;
            block19: {
                int n11;
                int n12;
                int n13;
                int n14;
                block18: {
                    long l10;
                    block17: {
                        block15: {
                            long l11;
                            long l12 = l11 = b ^ 0x6B76E570A808L;
                            l10 = l12 ^ 0x332D7848C52AL;
                            long l13 = l12 ^ 0x2DF56EE4C3FEL;
                            long l14 = l12 ^ 0x648C41E3D87DL;
                            n14 = (int)(l14 >>> 56);
                            n13 = (int)(l14 << 8 >>> 32);
                            n12 = (int)(l14 << 40 >>> 40);
                            n11 = 0;
                            try {
                                try {
                                    n10 = afterSendPacket.getPacket() instanceof PlayerInteractEntityC2SPacket;
                                    if (n11 != 0) break block15;
                                    if (n10 != 0) {
                                    }
                                    break block16;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n10 = Criticals.B.o(l13, (PlayerInteractEntityC2SPacket)afterSendPacket.getPacket()) ? 1 : 0;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (n11 != 0) break block17;
                            if (n10 == 0) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = T;
                    }
                    try {
                        try {
                            if (n11 != 0) break block18;
                            if (n10 == -1) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = this.L(l10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (n11 != 0) break block19;
                        if (n10 != 0) break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ItemUtil.I.W((byte)n14, T, n13, n12);
                    n10 = -1;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            T = n10;
        }
    }

    private static final boolean m() {
        long l10 = b ^ 0x115CC5B90192L;
        long l11 = l10 ^ 0x819ED176BC1L;
        return V.k(l11);
    }

    private static final boolean S() {
        long l10 = b ^ 0xEF90AE0C50CL;
        long l11 = l10 ^ 0x3D0FE6A74E81L;
        return V.r(l11);
    }

    private static final boolean S(ItemStack itemStack) {
        long l10 = b ^ 0xDCB74A15909L;
        long cfr_ignored_0 = 0x64CBCE51DDC69B23L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.MACE);
    }

    private static final boolean v(ItemStack itemStack) {
        int n10;
        block10: {
            block9: {
                int n11;
                block8: {
                    long l10 = b ^ 0x68CC15F0A33EL;
                    long l11 = l10 ^ 0x1722B6D0EC51L;
                    long cfr_ignored_0 = 0x4FEC2250E5837144L ^ l10;
                    Intrinsics.checkNotNullParameter(itemStack, "it");
                    n11 = 94;
                    try {
                        try {
                            n10 = Intrinsics.areEqual(itemStack.getItem(), Items.MACE);
                            if (n11 == 0) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        RegistryKey registryKey = Enchantments.BREACH;
                        long cfr_ignoredFixall = 0x251185BA8E1819D8L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(registryKey, "BREACH");
                        n10 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (n11 == 0) break block10;
                        if (n10 < 1) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean p(ItemStack itemStack) {
        int n10;
        block10: {
            block9: {
                int n11;
                block8: {
                    long l10 = b ^ 0x790354C72253L;
                    long l11 = l10 ^ 0x6EDF7E76D3CL;
                    long cfr_ignored_0 = 0x64CBBA99FDA0E079L ^ l10;
                    Intrinsics.checkNotNullParameter(itemStack, "it");
                    n11 = 94;
                    try {
                        try {
                            n10 = Intrinsics.areEqual(itemStack.getItem(), Items.MACE);
                            if (n11 == 0) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        RegistryKey registryKey = Enchantments.DENSITY;
                        long cfr_ignoredFixall = 0x31A7FEBF0945F480L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(registryKey, "DENSITY");
                        n10 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (n11 == 0) break block10;
                        if (n10 < 1) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean o(ItemStack itemStack) {
        boolean bl2;
        block4: {
            block5: {
                long l10 = b ^ 0x66AA9AA61958L;
                long l11 = l10 ^ 0x194439865637L;
                long cfr_ignored_0 = 0x64CBA53033C1DB72L ^ l10;
                Intrinsics.checkNotNullParameter(itemStack, "it");
                int n10 = 94;
                try {
                    try {
                        RegistryKey registryKey = Enchantments.KNOCKBACK;
                        long cfr_ignoredFixall = 0x7FEA61F2F212C59BL ^ l10;
                        Intrinsics.checkNotNullExpressionValue(registryKey, "KNOCKBACK");
                        bl2 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey);
                        if (n10 == 0) break block4;
                        if (bl2 < true) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final void P(SearchInvResult s12, Entity entity) {
        long l10;
        long l11 = l10 = b ^ 0x764CDF332ECFL;
        long l12 = l11 ^ 0x4DFAD771B5BCL;
        long l13 = l11 ^ 0x234E33D9D81CL;
        long l14 = l11 ^ 0x79B67BA05EBAL;
        int n10 = (int)(l14 >>> 56);
        int n11 = (int)(l14 << 8 >>> 32);
        int n12 = (int)(l14 << 40 >>> 40);
        ItemUtil.I.W((byte)n10, s12.I(), n11, n12);
        Mc.r(l12).attackEntity((PlayerEntity)Mc.f(l13), entity);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
    }

    private static final void q(int n10) {
        long l10 = b ^ 0x1DD226A86B5L;
        long l11 = l10 ^ 0xE2786F9F6C0L;
        int n11 = (int)(l11 >>> 56);
        int n12 = (int)(l11 << 8 >>> 32);
        int n13 = (int)(l11 << 40 >>> 40);
        ItemUtil.I.W((byte)n11, n10, n12, n13);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AttributeSwap.b = KeyCombiner.a(-1409433291916452297L, 5649164407051074506L, MethodHandles.lookup().lookupClass()).a(94961937142448L);
                        EnumHolder135 = var20 = AttributeSwap.b ^ 58719237495969L;
                        var22Fixall = EnumHolder135 ^ 133203822249502L;
                        var24_2 = EnumHolder135 ^ 119228061863723L;
                        var26_3 = EnumHolder135 ^ 103753721153752L;
                        var28_4 = EnumHolder135 ^ 66050604372417L;
                        AttributeSwap.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[27];
                        var16_8 = 0;
                        var15_9 = "!J\u0090\u00b2\u008f\u00cew\u00c2\u0013\u00e8a\u00da\u00bf\u0002j_ \u00c7-\\\u0093\u0089\u00af\u00a6\u008f\u000e8r\u00d5\u00ef\u00d6\u00e2\u000e\u0088n\u00b7C\u00d8\u00f8FB\u00e2\u0016J\u001c\u00f1#\u0096%\u0010(\u0087>Iz(\u0007\u00fbO\u00dd\n\u00b7\u00ad;\u00f1V \u00b9\n\u00c7%\u0004\"\u008c\u00e1$#t\u00e5\u000b\f\u00a7\u00c9B\u0086\u00f8\u00ff\u0015\u00e1#,\u00c3U\u00d7\u00b7\u00dea\u00be\u00f68n\u008a\u009dn1\u00fc\u0088\u00e8,\u00bf&\u00a5A\u009c;\u0016\u00d2\u0010\u0098\u001f\u00db(\u00f8K\u00a2\u001a\u00c8D\u00ff\u0015\u0013C\u00f5'\u00fa\u000b(\u0013\u00dc\u00b1\u0093\f\u00d8\u00cbD#\u00a0f\u008c\u00ee\u00c6d\u00c5\u00cb\u00dc4\u0010\u0011>7{\u00a6\u001b\u00f7x\b\u0094W\u0096p\u0083\u00bcm\u0018\u00f7_3\u00ea\f\u0002F\u00cd\u00d9\u00b2^\u00a3\u00a5\u00e3U\u0011\n7@\u00030QO\u00ce\u0010CK\u0000\u00c9_\u00bc \u008b\u001f\u00e3\u001f\u00a2\u00f8\u0015\u00ab\u0096\u0010\u0091\u0080\u0012tlk;\u0091G=\u001bd\u00cc\b\u00f7\u00b30\u00a0\u001fh\u008c\u00f25'9\u0003^a\u00ea(\u00a2u\u00dd\u00eb\u0089\t\u00f2x\u00d9\u00fa\r[\u0090\u001c\u00c5\u00df\u0085< AO\u00a3\u00fb+\u00f2V!\u00a1\u0090\u00f4\u00c4\u0094\u000f\u00d6\u00a2\u0018\u001dk\u00f8\u00c2\u001f\u00bd\u00dc&Gp\u00db\u001e\u00c8\u00f7v/P\u008e\u00bf\u00b8>^r\u00cb \u008f\u00e6\u00fbf\u00cdf\u0095\u00caTEv?M\u00eceP\u00c3-\u0086\u00a5\u0098Fcp\u00c9\u00b0\u00fd\u00db#\u00be\u00b6$ &'\u00c8\u00d8\u008f\u00fa5\u008e \u00f7\u0088\u008dq\u008fc\u00bf-n\u0002*>\u0013\u00a3\u0010\u00fcaxi\u00c8\u00a5[6\u0010B\u0019,)\u008e\u0014\u0016c\u001c\u00ac7\u00a2\u009ce\u00c5P\u0010\u0013\u009c\u001e\u009f\u0018\u00cb\u0019\u008e\u00e2\u00a8z\u00b1o7\u00f9\u0001\u0018\u00a3[\u00a7a\u00e2e.\u00f6jTYk\tZ\u0005\u00df\u00f4a\u009c\u0005(Da\u008c\u0010\u00e7\u00d3\u00f5\u00ae\u0013\u009b\u0007l\u007f\u000f\u00cezKy\u008bs\u0010\u00a8\u00cf\u00f2\"]\u00e1\u001fd`-\u00cdt\u009f\u00e0}S(\u000b\u009f\u0082w>\u00a9\u00f4\u008fw\u00998\u00e4\u009biU\u00ee@\u0005\u009e\u00ba\u00e3\u00b5\"\u0084\u00a2BvP1\u00fc+\u0084\u0082\u00f3\u009a\"\u0086Y\u0012\u00ea\u0018\u0086\u008f\u00b0\u008f\u0086\u00c1\u00a4\n\u00ed\u001e\u0080m\u00a4T\u00dd\u00f9(\u00e0#\u0000\u001a\u00f9\u00a1$0HB\u0013\u00e2Pp&\u00d3\u00f2a\u0092\u0007\u00c0%\u00b9\u0097\u0004\u00eb\u0087\u00cc\u00b4w\u00cd6:\u0015\u00e3N`B\u00c2\u0088i\u00cb)\u00ce\u00d9\u0096\u001c\u00bd\u00c4\u00ac\u0016D{a\u00b0\u00de\u0018WG?+%/\u00ca9\u00bc\u00d4\u0015K'F\u009b'u\u0006\u00edH\u009fN\u00a4\u00dc\u00187P\u0089\u00a2\u00fdx/V\u008ae\u00e9d\u000f\u00c74\u00ff\u00fb\u0090#q\u009b\u0005\u0085\u0080\u0010\u00e5U\u00b7\u00c7[\u00c0\u00ee\u00967\u00b9\u00ec\u00b4\OBFSTR+\u00c9 \u00e9G\u0012\u009aKM\u00a9\u0019\u0012r<\u0098\u00a5\u00e3}0\u00e2R\u00e9(\f\u00e8#\u000eJK7\u00c0D\u007fF\u00a1";
                        var17_10 = "!J\u0090\u00b2\u008f\u00cew\u00c2\u0013\u00e8a\u00da\u00bf\u0002j_ \u00c7-\\\u0093\u0089\u00af\u00a6\u008f\u000e8r\u00d5\u00ef\u00d6\u00e2\u000e\u0088n\u00b7C\u00d8\u00f8FB\u00e2\u0016J\u001c\u00f1#\u0096%\u0010(\u0087>Iz(\u0007\u00fbO\u00dd\n\u00b7\u00ad;\u00f1V \u00b9\n\u00c7%\u0004\"\u008c\u00e1$#t\u00e5\u000b\f\u00a7\u00c9B\u0086\u00f8\u00ff\u0015\u00e1#,\u00c3U\u00d7\u00b7\u00dea\u00be\u00f68n\u008a\u009dn1\u00fc\u0088\u00e8,\u00bf&\u00a5A\u009c;\u0016\u00d2\u0010\u0098\u001f\u00db(\u00f8K\u00a2\u001a\u00c8D\u00ff\u0015\u0013C\u00f5'\u00fa\u000b(\u0013\u00dc\u00b1\u0093\f\u00d8\u00cbD#\u00a0f\u008c\u00ee\u00c6d\u00c5\u00cb\u00dc4\u0010\u0011>7{\u00a6\u001b\u00f7x\b\u0094W\u0096p\u0083\u00bcm\u0018\u00f7_3\u00ea\f\u0002F\u00cd\u00d9\u00b2^\u00a3\u00a5\u00e3U\u0011\n7@\u00030QO\u00ce\u0010CK\u0000\u00c9_\u00bc \u008b\u001f\u00e3\u001f\u00a2\u00f8\u0015\u00ab\u0096\u0010\u0091\u0080\u0012tlk;\u0091G=\u001bd\u00cc\b\u00f7\u00b30\u00a0\u001fh\u008c\u00f25'9\u0003^a\u00ea(\u00a2u\u00dd\u00eb\u0089\t\u00f2x\u00d9\u00fa\r[\u0090\u001c\u00c5\u00df\u0085< AO\u00a3\u00fb+\u00f2V!\u00a1\u0090\u00f4\u00c4\u0094\u000f\u00d6\u00a2\u0018\u001dk\u00f8\u00c2\u001f\u00bd\u00dc&Gp\u00db\u001e\u00c8\u00f7v/P\u008e\u00bf\u00b8>^r\u00cb \u008f\u00e6\u00fbf\u00cdf\u0095\u00caTEv?M\u00eceP\u00c3-\u0086\u00a5\u0098Fcp\u00c9\u00b0\u00fd\u00db#\u00be\u00b6$ &'\u00c8\u00d8\u008f\u00fa5\u008e \u00f7\u0088\u008dq\u008fc\u00bf-n\u0002*>\u0013\u00a3\u0010\u00fcaxi\u00c8\u00a5[6\u0010B\u0019,)\u008e\u0014\u0016c\u001c\u00ac7\u00a2\u009ce\u00c5P\u0010\u0013\u009c\u001e\u009f\u0018\u00cb\u0019\u008e\u00e2\u00a8z\u00b1o7\u00f9\u0001\u0018\u00a3[\u00a7a\u00e2e.\u00f6jTYk\tZ\u0005\u00df\u00f4a\u009c\u0005(Da\u008c\u0010\u00e7\u00d3\u00f5\u00ae\u0013\u009b\u0007l\u007f\u000f\u00cezKy\u008bs\u0010\u00a8\u00cf\u00f2\"]\u00e1\u001fd`-\u00cdt\u009f\u00e0}S(\u000b\u009f\u0082w>\u00a9\u00f4\u008fw\u00998\u00e4\u009biU\u00ee@\u0005\u009e\u00ba\u00e3\u00b5\"\u0084\u00a2BvP1\u00fc+\u0084\u0082\u00f3\u009a\"\u0086Y\u0012\u00ea\u0018\u0086\u008f\u00b0\u008f\u0086\u00c1\u00a4\n\u00ed\u001e\u0080m\u00a4T\u00dd\u00f9(\u00e0#\u0000\u001a\u00f9\u00a1$0HB\u0013\u00e2Pp&\u00d3\u00f2a\u0092\u0007\u00c0%\u00b9\u0097\u0004\u00eb\u0087\u00cc\u00b4w\u00cd6:\u0015\u00e3N`B\u00c2\u0088i\u00cb)\u00ce\u00d9\u0096\u001c\u00bd\u00c4\u00ac\u0016D{a\u00b0\u00de\u0018WG?+%/\u00ca9\u00bc\u00d4\u0015K'F\u009b'u\u0006\u00edH\u009fN\u00a4\u00dc\u00187P\u0089\u00a2\u00fdx/V\u008ae\u00e9d\u000f\u00c74\u00ff\u00fb\u0090#q\u009b\u0005\u0085\u0080\u0010\u00e5U\u00b7\u00c7[\u00c0\u00ee\u00967\u00b9\u00ec\u00b4\OBFSTR+\u00c9 \u00e9G\u0012\u009aKM\u00a9\u0019\u0012r<\u0098\u00a5\u00e3}0\u00e2R\u00e9(\f\u00e8#\u000eJK7\u00c0D\u007fF\u00a1".length();
                        var14_11 = 16;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = AttributeSwap.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00bd\u00c7\u00b1\u009b\u00cf\u00fbtr\u00edhtE\u00c3Vrw\u00d0\u00a4\u0016\u00ee\u0094\u0089\u00a8\u009a\"\u0096\\e\u00fe\u00edWAx\u0091>\u0082-Q\u00ebd(\u00b2.\u00ff\u00f3\u00b12>\u0081t\u0012\u0099Z\u00db\u00c4\u000b\u0080\u00fa\u009d\u00d7\u00d8\u00eavL,S\u00cb\u0004W\u00da\u0002\u001a\u0096'\u00cf\u00a4\u00eboZ4h";
                            var17_10 = "\u00bd\u00c7\u00b1\u009b\u00cf\u00fbtr\u00edhtE\u00c3Vrw\u00d0\u00a4\u0016\u00ee\u0094\u0089\u00a8\u009a\"\u0096\\e\u00fe\u00edWAx\u0091>\u0082-Q\u00ebd(\u00b2.\u00ff\u00f3\u00b12>\u0081t\u0012\u0099Z\u00db\u00c4\u000b\u0080\u00fa\u009d\u00d7\u00d8\u00eavL,S\u00cb\u0004W\u00da\u0002\u001a\u0096'\u00cf\u00a4\u00eboZ4h".length();
                            var14_11 = 40;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = AttributeSwap.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                AttributeSwap.c = var18_7;
                AttributeSwap.d = new String[27];
                AttributeSwap.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[8];
                var3_17 = 0;
                var4_18 = "q\u00ffI\u00b4F?R-\u0010a\u00c8\u00bd\u00e0\u00a6A\u00a3\u0018\u00d5\u00aa\u00e4!\u00bb\u00e78\u0095\u0019w\u00e1\u001e\u001e2\u00d6\u00e7\u00e7Y\u00bbu\u0095\t\u00fa\u00b7\u00c8@\u0001\u00e6\u00aa\u00af\u00e8";
                var5_19 = "q\u00ffI\u00b4F?R-\u0010a\u00c8\u00bd\u00e0\u00a6A\u00a3\u0018\u00d5\u00aa\u00e4!\u00bb\u00e78\u0095\u0019w\u00e1\u001e\u001e2\u00d6\u00e7\u00e7Y\u00bbu\u0095\t\u00fa\u00b7\u00c8@\u0001\u00e6\u00aa\u00af\u00e8".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u00bdFY\u000b\u00a9&MyT\f\u00c7\u00fd\u0012\u00de%J";
                    var5_19 = "\u00bdFY\u000b\u00a9&MyT\f\u00c7\u00fd\u0012\u00de%J".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        AttributeSwap.f = var6_16;
        AttributeSwap.g = new Integer[8];
        8078955600359476647L ^ var20;
        var30_24 = new KProperty[7];
        5928785250596014140L ^ var20;
        693013498996420910L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "delay", "getDelay()I", 0));
        5612114431555277187L ^ var20;
        3118900791565408706L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "mace", "getMace()Lsu/catlean/EnumHolder60;", 0));
        3848820802025677987L ^ var20;
        6098104280136540841L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "axe", "getAxe()Z", 0));
        8076574402530505254L ^ var20;
        1501878882778113923L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "axeOnlyBlocking", "getAxeOnlyBlocking()Z", 0));
        2939898110864711927L ^ var20;
        9004993742303970212L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "knockBack", "getKnockBack()Z", 0));
        8756569262889178199L ^ var20;
        6102036428304379487L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "axeMaceHit", "getAxeMaceHit()Z", 0));
        6081981816639366454L ^ var20;
        8132620963613773583L ^ var20;
        6996708584932950316L ^ var20;
        var30_24[6] = Reflection.property1(new PropertyReference1Impl(AttributeSwap.class, "axeMaceHitDelay", "getAxeMaceHitDelay()I", 0));
        AttributeSwap.L = var30_24;
        AttributeSwap.V = new AttributeSwap(var28_4);
        3742792866952853965L ^ var20;
        8116648703448507872L ^ var20;
        AttributeSwap.q = SettingFactory.o(AttributeSwap.V, "delay", 0, new IntRange(0, 5), var22Fixall, null, null, 24, null);
        3361321243962251372L ^ var20;
        6550606761914906880L ^ var20;
        AttributeSwap.J = SettingFactory.M((ModuleApi)AttributeSwap.V, "mace", EnumHolder60.ANY, null, null, 12, null, var24_2);
        1173381080157023532L ^ var20;
        3441535981074725656L ^ var20;
        AttributeSwap.r = SettingFactory.R(AttributeSwap.V, "axe", true, null, null, 12, var26_3, null);
        5230178904843340982L ^ var20;
        AttributeSwap.M = SettingFactory.R(AttributeSwap.V, "only-when-target-blocking", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        2657722241930276070L ^ var20;
        3441535981074725656L ^ var20;
        AttributeSwap.P = SettingFactory.R(AttributeSwap.V, "knock-back-item", true, null, null, 12, var26_3, null);
        4883334263426392449L ^ var20;
        3441535981074725656L ^ var20;
        AttributeSwap.X = SettingFactory.R(AttributeSwap.V, "axe-mace-hit", true, null, null, 12, var26_3, null);
        1298137555870609381L ^ var20;
        7206238824132934912L ^ var20;
        7629006688168981569L ^ var20;
        AttributeSwap.x = SettingFactory.o(AttributeSwap.V, "axe-mace-hit-delay", 4, new IntRange(1, 8), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), 8, null);
        AttributeSwap.T = -1;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xCCA;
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
                throw new RuntimeException("su/catlean/AttributeSwap", exception);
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
            AttributeSwap.d[n11] = AttributeSwap.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AttributeSwap.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AttributeSwap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3478;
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
                throw new RuntimeException("su/catlean/AttributeSwap", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AttributeSwap.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AttributeSwap.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AttributeSwap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AttributeSwap.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AttributeSwap.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

