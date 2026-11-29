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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.SXffI;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.MoveFix;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class HoleAnchor
extends ModuleBase {
    @NotNull
    public static final HoleAnchor q;
    static final KProperty[] B;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final LambdaFn29 d;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final LambdaFn33 T;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final LambdaFn33 S;
    @NotNull
    private static final LambdaFn29 e;
    @NotNull
    private static final LambdaFn29 c;
    @NotNull
    private static final LambdaFn29 u;
    private static final long b;
    private static final String[] f;
    private static final String[] i;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map o;

    private HoleAnchor(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1CBB05E87F8AL;
        long cfr_ignored_0 = 0x4E2130F461DB5BFAL ^ l10;
        super(l11, "hole-anchor", CategoryRegistry.E(), null, 4, null);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76CCF3191B69L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, B[0], (short)n11, n12);
    }

    private final int i(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x99982FF6405L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n11, this, B[1], (short)n12, n13)).intValue();
    }

    private final float t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5F5D73350F68L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, B[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final float m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2A4F4E49E993L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n10, this, B[3], (short)n11, n12)).floatValue();
    }

    private final int u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x453EE4864751L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, B[4], (short)n11, n12)).intValue();
    }

    private final boolean J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1EADB32D8E54L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, B[5], (short)n11, n12);
    }

    private final float d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3393D4B78078L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4439FA2DC5455DF3L ^ l10;
        return ((Number)S.k((short)n10, this, B[6], (short)n11, n12)).floatValue();
    }

    public final int V(long l10) {
        int n10;
        block4: {
            boolean bl2;
            block6: {
                block5: {
                    long l11 = (l10 = b ^ l10) ^ 0x7638A73F6EBEL;
                    int n11 = (int)(l11 >>> 48);
                    int n12 = (int)(l11 << 16 >>> 48);
                    int n13 = (int)(l11 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-7033531902763835235L, (long)l10);
                    try {
                        try {
                            n10 = ((Number)e.k((short)n11, this, B[HoleAnchor.c("b", (int)26341, (long)(0x2456765CF0AF66E2L ^ l10))], (short)n12, n13)).intValue();
                            if (ReflectionInterop.a("A", (long)-7082828755387115298L, (long)l10) != null) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-7115883864468170626L, (long)l10);
        }
        return n10;
    }

    public final int G(char c10, long l10) {
        int n10;
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x3D081951B2FDL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)4686570842351157655L, (long)l11);
        try {
            n10 = ((Number)c.k((short)n11, this, B[HoleAnchor.c("b", (int)5657, (long)(0x3DCAD33F39804A54L ^ l11))], (short)n12, n13)).intValue();
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[1], (long)4687267042514993847L, (long)l11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    private final int f(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x415D4B6AC4C9L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n11, this, B[HoleAnchor.c("b", (int)7298, (long)(0x52AD5B03D62B6F9L ^ l10))], (short)n12, n13)).intValue();
    }

    @Flow
    private final void x(PlayerUpdateEvent playerUpdateEvent) {
        block5: {
            BlockPos blockPos;
            long l10;
            long l11 = l10 = b ^ 0x180CC8350EBBL;
            long l12 = l11 ^ 0x3B55A9BA8686L;
            long l13 = l11 ^ 0x1906E8C44844L;
            long l14 = l11 ^ 0x785720238283L;
            long l15 = l11 ^ 0x65E627C0ED5FL;
            int n10 = (int)(l15 >>> 56);
            long l16 = l15 << 8 >>> 8;
            boolean bl2 = true;
            try {
                if (!MoveFix.J.Z(l14)) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            BlockPos blockPos2 = this.P(l13);
            try {
                if (!bl2) break block5;
                blockPos = blockPos2;
                if (blockPos == null) break block5;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            BlockPos blockPos3 = blockPos;
            boolean bl3 = false;
            Vec3d vec3d = blockPos3.down().toCenterPos();
            long cfr_ignored_0 = 0x743BFE2B8CF9020EL ^ l10;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
            Vec3d vec3d2 = vec3d;
            InputManager.Z.j(l12, Rotation.g.Q((byte)n10, l16, vec3d2).e(SXffI.FORCE), 0);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow(priority=-10)
    private final void X(MoveEvent moveEvent) {
        BlockPos blockPos;
        long l10;
        long l11 = l10 = b ^ 0x6B444FDED587L;
        long l12 = l11 ^ 0x4719D1C5A90EL;
        long l13 = l11 ^ 0x63D395AB2762L;
        long l14 = l11 ^ 0x6A4E6F2F9378L;
        long l15 = l11 ^ 0xB1FA7C859BFL;
        long l16 = l11 ^ 0x6A27B65FA722L;
        long l17 = l11 ^ 0x5A5D64A4A870L;
        long l18 = l11 ^ 0x8030766D55EL;
        int n10 = (int)(l18 >>> 48);
        int n11 = (int)(l18 << 16 >>> 32);
        int n12 = (int)(l18 << 48 >>> 48);
        boolean bl2 = true;
        try {
            if (MoveFix.J.Z(l15)) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        BlockPos blockPos2 = this.P(l14);
        try {
            if (!bl2) return;
            blockPos = blockPos2;
            if (blockPos == null) return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        BlockPos blockPos3 = blockPos;
        boolean bl3 = false;
        Vec3d vec3d = blockPos3.down().toCenterPos();
        long cfr_ignored_0 = 0x71D4FC971BABC850L ^ l10;
        Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
        Vec3d vec3d2 = vec3d;
        Vec3d vec3d3 = vec3d2.subtract(q.W(l17, (Entity)Mc.f(l13))).normalize().multiply(Math.min(q.c((char)n10, n11, (char)n12), vec3d2.distanceTo(q.W(l17, (Entity)Mc.f(l13)))));
        long cfr_ignoredFixall = 0x771386037603B7ECL ^ l10;
        Intrinsics.checkNotNullExpressionValue(vec3d3, "scale(...)");
        Vec3d vec3d4 = vec3d3;
        try {
            try {
                moveEvent.setX(vec3d4.x);
                moveEvent.setZ(vec3d4.z);
                moveEvent.cancel();
                if (!bl2 || !q.J(l12)) return;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            ReflectionUtil165.E.a(ReflectionUtil109.d(l16));
            return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    private final BlockPos P(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [56[DOLOOP], 55[DOLOOP]], but top level block is 10[TRYBLOCK]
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

    private final double c(char c10, int n10, char c11) {
        double d10;
        long l10;
        long l11 = l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x6DC6A1FB45BAL;
        long l13 = l11 ^ 0x77A536480D83L;
        long l14 = l11 ^ 0x2B70B34EB78L;
        try {
            long cfr_ignored_0 = 0x146A1FCF90DD71B0L ^ l10;
            d10 = MovementEngine.v.l() < (long)(this.u(l12) * 1000) ? 0.2873 * (double)this.m(l14) : 0.2873 * (double)this.t(l13);
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return d10;
    }

    private static final boolean U() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x6EEB7067D6EDL;
                long l11 = l10 ^ 0xEB098715AD5L;
                boolean bl3 = true;
                try {
                    bl2 = MoveFix.J.Z(l11);
                    if (!bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean A() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x36AD269313F4L;
                long l11 = l10 ^ 0x56F6CE859FCCL;
                boolean bl3 = true;
                try {
                    bl2 = MoveFix.J.Z(l11);
                    if (!bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x148584E3E772L;
                long l11 = l10 ^ 0x74DE6CF56B4AL;
                boolean bl3 = true;
                try {
                    bl2 = MoveFix.J.Z(l11);
                    if (!bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean H() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x4EA4A9BA2873L;
                long l11 = l10 ^ 0x2EFF41ACA44BL;
                boolean bl3 = true;
                try {
                    bl2 = MoveFix.J.Z(l11);
                    if (!bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean y() {
        boolean bl2;
        block8: {
            block7: {
                boolean bl3;
                block6: {
                    long l10;
                    long l11 = l10 = b ^ 0x5C76C50F5372L;
                    long l12 = l11 ^ 0x702B5B142FFBL;
                    long l13 = l11 ^ 0x3C2D2D19DF4AL;
                    bl3 = true;
                    try {
                        try {
                            bl2 = q.J(l12);
                            if (!bl3) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = MoveFix.J.Z(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl3) break block8;
                    if (bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        HoleAnchor.b = KeyCombiner.a(8642425267856149728L, 7812225993654461212L, MethodHandles.lookup().lookupClass()).a(206215824349065L);
                        EnumHolder135 = var20 = HoleAnchor.b ^ 19986867082282L;
                        var22Fixall = EnumHolder135 ^ 4376392043171L;
                        var24_2 = EnumHolder135 ^ 123703533811826L;
                        var26_3 = EnumHolder135 ^ 97071159554268L;
                        var28_4 = EnumHolder135 ^ 40141040682085L;
                        HoleAnchor.k = new HashMap<K, V>(13);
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
                        var18_7 = new String[36];
                        var16_8 = 0;
                        var15_9 = "\u00fb\u00e8\u00e0\u00fe\u0089Y\u00b1\fBj6G\u00ad\u00afag\u00bePO\u00a2\u00c1\u009a)\u0001\u00c0\u00b2\u00db\u00fe2\u0014\rK(!\u00df\u00b0f@4\u00cc\f\u00bc\u00b2\u00ef\u0005\u0093(\u00dd\u0003JrN\u0087\u00f2H\bH\u0006N\u00feI=\u008a\u00e8\u00a3\u00ee<\u0004q\u0000#\u00cc=\u0018}4\u009f\u00c5\u0084\u0084d\u0001\u00a9K,I\u00ebN{\u00e6|Z\u0013\u00de\t,\u00b3\u001a\u0018\u00a7\u00b3\u008f\u009a\u00fbB\u00e0\fU\u00dd\u00a4\u00d4y\u0098\u0094y\u00d0\u008cp\u0099\u0098\u0095\u00ef\u0000 $,\u00ee\u0000\u00beH\u00c5\u00cea\u0003=\u0081\u0016\u00aa\u00d8\u0007\u0090m4\n\u001aL\u0098\u00cc9\u00acm]&\u00a1B\u00f1 \u00dc8\u00d6\u009c2\u0001/\u00a4wyC\u00b6p\u00ffj\u0089*\u00c2vl\u0092\u00a0\u00b6_a\u0086S*\n\u00d5\u00c9\u00ac(\u008c\u008fSq\u00d5\u0017\u00b2j|\u0086\u00a8FlH\u009f^\u00b2-\u00b0;\u00f3IR\u000e.\u00a0\u0085\u00dd\u00c6\u0080i\u008a53\"\u00a9\u0082\u0085p\u00b0\u0010\u00a4!\u008f\u0088\u00e0hz\u007fW\u00cd\u008d|\u001b\u00d5k@($V\u00a0*\u00f6\u00a2)0\u0083\u008dh\t\u00a3\u00e2\u00e4\u00b0\u001b\u00f8R\u009d\u00f5oX\u00a8\u009f`\u0091\u0090\u00d5\u00f6\u0084\u00df\u00bd/\u00ec^\u00de.\u00d7\u0002\u0018\u00f5 \u00e3\u00e4Z\u0010\u0007\u00bd`;U\u009f\u00bc\u008f\u00ef\u00cc\u00eb\u00c3\u00ca\u00f6*\u00d7\u008a\t\u0018e\u00d4\u00e9\\\u0011\u00faUj\u00e2\u0004)\u00ebd\u0016\u00e7D\n\u00f7\u00a3\u0012\u0019\u00bf%\u00a3\u0010%\u00c2\n\u00fa\u00b6&t\u00e4\u00aa|\u00b1\u00dc\u0019\u00e9\u00af\u00ef\u0018\u0094H\u00c6\u00fd\u00da(\u00bb^EJ\u00ea\u00cf\u00c2\u00a4\u008c9\u001b\u00ca\u00b4\u00f8\u0006\\\u00db\u00f7\u0010S\u00ec\u00c9oY}8\u0092_(l51\u00a0\u00b1}\u0018\u00ac\u00dc\u00afG\u008b\u00feb\u0089}\u00f6)N\u001b\u00a6\u0092\u009a%\u00c34T@d\u00e7` \u00c7b\u00bf\fs(\u0012\u001a\u00cb\u00e5\u00d6A\u00fbg\u0015S4S\u00b5x\u00d31\u00b4\u00c0\t\u00ddo%\f\u00ad8@(\u00fbU\u00a3=\u00d0\u0006\u00aaL\u00bc\u00ec$\u008f\u00cf\u0016b\u001dh(\u0014\u00d5\u00f7]\u00bb\u00c1\u00e9.\u00f8=\u00b50\u008fH\u00e8n\u00b7\u00dd\u00b2\u00a0\u00db3 ee\u0083\u00adH\u0003#\u0004\u0013\u00ad\u0019\r*\u00a7\u001e\u00e6\u00ff\u001f\u00b1\u00da\u00a7>\u000f\u0004\u0092]'\t\u00f4\u00f5\"\u00c5(-\u00b5\u00d8E\u00b1\u00bd\u0006\u00b3\u0088X\u00ed$&\u00160\u0004g\u00faw\u00d9\u0000\u00c6\u00a5O7'\u0006\u00cf\u00ae_:\u00d7\u00ea\u00d0\u00f9,$\\_\f(\u00e9\u00d7\u00b97\u0018[\u00e1\u00a8H\u0093\u0085.\u00db\u0004\u0098Y\u0081j\u008b\u00e0B\u00da\u00a9\u00980\u00cdI\u00f7\u0088krX\u0099\u0096Z\u00f8\u0013v** \u0019\u00f1}\u008b\u00d6\u0003\u0098\u00ea\u00d6_\u0014dV\u00aa\t\u0016\u000f/9\u00c2n\u00ff8E0\u00bfm\\C\u00cced \u0005\u001c\u00db\u0085w\u00b0\u00bc\u00f5\u0002\u00d2*\u001e\u00dfe\u0094NI\u00ac\u00a0\u00b0\u008c\u00cb\u00b7\u0097\u00170\u0080\u00b4\u0085\u0089E\u00be C\u00fc\u0013\f\u00adV\u001e\u00ba\\\u001a\u00c9\u0001\u00f4\u00c9\u0015\u0001\u00b3x\u0090-\u00d5\u00b2\u00a5\u00c760S\u0017\u00e7\u00b2\u0010\u000f\u0018Hu\u00e3C\u0083\u00d4\u0001\u00dd\u00cd\u00af?\u008c\u0091\u00a9\u0007Y\u008f\u00b8y\u007f}S\u0003\u0004 \u00e2\u00cdDGl\u00f8\u00a7\u009a\u00ec\u00ebN?\u00e6\u009f\u0015'{\u00e5}m\u00bd/N$\u0005\bi\u00e4\u00bf\u0093uW(K\u0085\u00b4\u00a9\u00c0\u00ca\u00f3\u00dc\u00a4\u009ce5\u00e9\u00ff_\u00be\u009a\u00fc\u00a6\u00f1\u00aet\u00d6\u00da\u00a8\u009aG_X\u0006\u00a2\u00cb<\u00922&\u00c6\u0087M\u00fb\u0018\u00cc\u00fc-\u00a0h\u00e4\u00dax\u00e3\"\u00f9\u00f1\u00b8W\u00a0P-\u00bc\u007fS\u00be\u00f7Q\u00e9\u0018\f_\u00d6\u00d1YYV\u00b1<\u00d8.\b\u0002Fyp\u008b\u00a6\u00cf\u0087\u00acd\u00cb\u00e8 %\"\u00a2>\u007fa\u009aH\u00e8\u0011m \u00d4\"\u00c1dZK,\u00dc\u00c1Y\u007f\u00ac\u00e9\u0081\u0093wX\u0003\u00c7Y(@\u0085\u008fv\u00d0\u00a0*^\u00e9\u00c8\u0005[\u00ea%\u00a2\u00bes@'\u0089mz\u00ba.\u0098B\u00fa\u001b\u0097\u0011\b#-h\u00ef\u009c\u00f2\\r\u0015\u0010\u0089X\u00c5\u00c6y\u00db\u00a1M\u0082\u00ab&'P\u0019\u0088k \"Xao\u00a8\u00a4]\u00d4\u009b\u00f3K\u00c1\u00c6\u007f?:P\u00f1\u009fg\u001b\u00a9\u0089\u00f5\u00152G\u00dbP\u0005n\u0084 \u0015_+\u0080abDU\u0085opO\u0007\u007f\u00ad\u00cd+\u0014\u00ab\u0084[\u00a8re\u00ebQ\u00cb\u00e4\u00c0c%\u00d5 :t\u0014\u00e2QW\f+GE\u00f6\u00ef\u00840\u0098B@\u009e\u0097\u00d6\u00fd\u00d1\u00db\u00c4\u00f9\u0085\u0095\u00f8\u00c2\u0090\u00eb=";
                        var17_10 = "\u00fb\u00e8\u00e0\u00fe\u0089Y\u00b1\fBj6G\u00ad\u00afag\u00bePO\u00a2\u00c1\u009a)\u0001\u00c0\u00b2\u00db\u00fe2\u0014\rK(!\u00df\u00b0f@4\u00cc\f\u00bc\u00b2\u00ef\u0005\u0093(\u00dd\u0003JrN\u0087\u00f2H\bH\u0006N\u00feI=\u008a\u00e8\u00a3\u00ee<\u0004q\u0000#\u00cc=\u0018}4\u009f\u00c5\u0084\u0084d\u0001\u00a9K,I\u00ebN{\u00e6|Z\u0013\u00de\t,\u00b3\u001a\u0018\u00a7\u00b3\u008f\u009a\u00fbB\u00e0\fU\u00dd\u00a4\u00d4y\u0098\u0094y\u00d0\u008cp\u0099\u0098\u0095\u00ef\u0000 $,\u00ee\u0000\u00beH\u00c5\u00cea\u0003=\u0081\u0016\u00aa\u00d8\u0007\u0090m4\n\u001aL\u0098\u00cc9\u00acm]&\u00a1B\u00f1 \u00dc8\u00d6\u009c2\u0001/\u00a4wyC\u00b6p\u00ffj\u0089*\u00c2vl\u0092\u00a0\u00b6_a\u0086S*\n\u00d5\u00c9\u00ac(\u008c\u008fSq\u00d5\u0017\u00b2j|\u0086\u00a8FlH\u009f^\u00b2-\u00b0;\u00f3IR\u000e.\u00a0\u0085\u00dd\u00c6\u0080i\u008a53\"\u00a9\u0082\u0085p\u00b0\u0010\u00a4!\u008f\u0088\u00e0hz\u007fW\u00cd\u008d|\u001b\u00d5k@($V\u00a0*\u00f6\u00a2)0\u0083\u008dh\t\u00a3\u00e2\u00e4\u00b0\u001b\u00f8R\u009d\u00f5oX\u00a8\u009f`\u0091\u0090\u00d5\u00f6\u0084\u00df\u00bd/\u00ec^\u00de.\u00d7\u0002\u0018\u00f5 \u00e3\u00e4Z\u0010\u0007\u00bd`;U\u009f\u00bc\u008f\u00ef\u00cc\u00eb\u00c3\u00ca\u00f6*\u00d7\u008a\t\u0018e\u00d4\u00e9\\\u0011\u00faUj\u00e2\u0004)\u00ebd\u0016\u00e7D\n\u00f7\u00a3\u0012\u0019\u00bf%\u00a3\u0010%\u00c2\n\u00fa\u00b6&t\u00e4\u00aa|\u00b1\u00dc\u0019\u00e9\u00af\u00ef\u0018\u0094H\u00c6\u00fd\u00da(\u00bb^EJ\u00ea\u00cf\u00c2\u00a4\u008c9\u001b\u00ca\u00b4\u00f8\u0006\\\u00db\u00f7\u0010S\u00ec\u00c9oY}8\u0092_(l51\u00a0\u00b1}\u0018\u00ac\u00dc\u00afG\u008b\u00feb\u0089}\u00f6)N\u001b\u00a6\u0092\u009a%\u00c34T@d\u00e7` \u00c7b\u00bf\fs(\u0012\u001a\u00cb\u00e5\u00d6A\u00fbg\u0015S4S\u00b5x\u00d31\u00b4\u00c0\t\u00ddo%\f\u00ad8@(\u00fbU\u00a3=\u00d0\u0006\u00aaL\u00bc\u00ec$\u008f\u00cf\u0016b\u001dh(\u0014\u00d5\u00f7]\u00bb\u00c1\u00e9.\u00f8=\u00b50\u008fH\u00e8n\u00b7\u00dd\u00b2\u00a0\u00db3 ee\u0083\u00adH\u0003#\u0004\u0013\u00ad\u0019\r*\u00a7\u001e\u00e6\u00ff\u001f\u00b1\u00da\u00a7>\u000f\u0004\u0092]'\t\u00f4\u00f5\"\u00c5(-\u00b5\u00d8E\u00b1\u00bd\u0006\u00b3\u0088X\u00ed$&\u00160\u0004g\u00faw\u00d9\u0000\u00c6\u00a5O7'\u0006\u00cf\u00ae_:\u00d7\u00ea\u00d0\u00f9,$\\_\f(\u00e9\u00d7\u00b97\u0018[\u00e1\u00a8H\u0093\u0085.\u00db\u0004\u0098Y\u0081j\u008b\u00e0B\u00da\u00a9\u00980\u00cdI\u00f7\u0088krX\u0099\u0096Z\u00f8\u0013v** \u0019\u00f1}\u008b\u00d6\u0003\u0098\u00ea\u00d6_\u0014dV\u00aa\t\u0016\u000f/9\u00c2n\u00ff8E0\u00bfm\\C\u00cced \u0005\u001c\u00db\u0085w\u00b0\u00bc\u00f5\u0002\u00d2*\u001e\u00dfe\u0094NI\u00ac\u00a0\u00b0\u008c\u00cb\u00b7\u0097\u00170\u0080\u00b4\u0085\u0089E\u00be C\u00fc\u0013\f\u00adV\u001e\u00ba\\\u001a\u00c9\u0001\u00f4\u00c9\u0015\u0001\u00b3x\u0090-\u00d5\u00b2\u00a5\u00c760S\u0017\u00e7\u00b2\u0010\u000f\u0018Hu\u00e3C\u0083\u00d4\u0001\u00dd\u00cd\u00af?\u008c\u0091\u00a9\u0007Y\u008f\u00b8y\u007f}S\u0003\u0004 \u00e2\u00cdDGl\u00f8\u00a7\u009a\u00ec\u00ebN?\u00e6\u009f\u0015'{\u00e5}m\u00bd/N$\u0005\bi\u00e4\u00bf\u0093uW(K\u0085\u00b4\u00a9\u00c0\u00ca\u00f3\u00dc\u00a4\u009ce5\u00e9\u00ff_\u00be\u009a\u00fc\u00a6\u00f1\u00aet\u00d6\u00da\u00a8\u009aG_X\u0006\u00a2\u00cb<\u00922&\u00c6\u0087M\u00fb\u0018\u00cc\u00fc-\u00a0h\u00e4\u00dax\u00e3\"\u00f9\u00f1\u00b8W\u00a0P-\u00bc\u007fS\u00be\u00f7Q\u00e9\u0018\f_\u00d6\u00d1YYV\u00b1<\u00d8.\b\u0002Fyp\u008b\u00a6\u00cf\u0087\u00acd\u00cb\u00e8 %\"\u00a2>\u007fa\u009aH\u00e8\u0011m \u00d4\"\u00c1dZK,\u00dc\u00c1Y\u007f\u00ac\u00e9\u0081\u0093wX\u0003\u00c7Y(@\u0085\u008fv\u00d0\u00a0*^\u00e9\u00c8\u0005[\u00ea%\u00a2\u00bes@'\u0089mz\u00ba.\u0098B\u00fa\u001b\u0097\u0011\b#-h\u00ef\u009c\u00f2\\r\u0015\u0010\u0089X\u00c5\u00c6y\u00db\u00a1M\u0082\u00ab&'P\u0019\u0088k \"Xao\u00a8\u00a4]\u00d4\u009b\u00f3K\u00c1\u00c6\u007f?:P\u00f1\u009fg\u001b\u00a9\u0089\u00f5\u00152G\u00dbP\u0005n\u0084 \u0015_+\u0080abDU\u0085opO\u0007\u007f\u00ad\u00cd+\u0014\u00ab\u0084[\u00a8re\u00ebQ\u00cb\u00e4\u00c0c%\u00d5 :t\u0014\u00e2QW\f+GE\u00f6\u00ef\u00840\u0098B@\u009e\u0097\u00d6\u00fd\u00d1\u00db\u00c4\u00f9\u0085\u0095\u00f8\u00c2\u0090\u00eb=".length();
                        var14_11 = 32;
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
                            var18_7[var16_8++] = HoleAnchor.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00d2w\n\u00c8\u00daH3\u0011\u0081\u00f3\u0082\"*\u00da\u0099A:\u00aeT:\u00af'\u00fd\u0001(\u00c2yAN!\u00a0R\u0085\r\u0086\u00d8\u0085\u00994+\u00aa\u00eap\u0016 \u009d\u00bbI&\u001a\u00b2\u000b#\u00fb\u00b6W`%G\u0099\bVZ\u0017\u00a4";
                            var17_10 = "\u00d2w\n\u00c8\u00daH3\u0011\u0081\u00f3\u0082\"*\u00da\u0099A:\u00aeT:\u00af'\u00fd\u0001(\u00c2yAN!\u00a0R\u0085\r\u0086\u00d8\u0085\u00994+\u00aa\u00eap\u0016 \u009d\u00bbI&\u001a\u00b2\u000b#\u00fb\u00b6W`%G\u0099\bVZ\u0017\u00a4".length();
                            var14_11 = 24;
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
                            var18_7[var16_8++] = HoleAnchor.b(var19_13).intern();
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
                HoleAnchor.f = var18_7;
                HoleAnchor.i = new String[36];
                HoleAnchor.o = new HashMap<K, V>(13);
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
                var6_16 = new long[19];
                var3_17 = 0;
                var4_18 = "\u00d4)Lp\u00a5\u00e8\u008d\u001d\u00c1\u00c9\u00bb\u00b8\u0091\u00e4+\u0098g\u001f\u0095\u007f\u0092a%\u000bl\u001a\u00b4\u00f7y[%\u0098f\u00b2c\u00e4\u00eas\u00b2_\\eY\u00f2p\u0081H\u0003\u00c1y\u00ca\u00fe\u0095c b\u00c5W\u00c9K\u0096`O\u00cd\u00f74\u00ed\u001b\u00d0\u0093\u00a8\u0006c\u0002bV\u00ae{ce\u000e\u0010\u00eb\u00e5g\u00d9\u00f4\u00bc\u001e\u0013\u001as\u00a5\u00a9\u00f0_\u00a3\u00baU\u00d0k\u00dcQ\u00bc\u00d6\u00d9\u00fa\u0090\u00f0j\u0002\u0081\u0090d\u0098-\u00b7\r\u001d\t\u0010qG\u00ff\u0097\u00b3U\u00bc\u00ca\u0085\u00d1T\u00b8q\u0092\u00e8";
                var5_19 = "\u00d4)Lp\u00a5\u00e8\u008d\u001d\u00c1\u00c9\u00bb\u00b8\u0091\u00e4+\u0098g\u001f\u0095\u007f\u0092a%\u000bl\u001a\u00b4\u00f7y[%\u0098f\u00b2c\u00e4\u00eas\u00b2_\\eY\u00f2p\u0081H\u0003\u00c1y\u00ca\u00fe\u0095c b\u00c5W\u00c9K\u0096`O\u00cd\u00f74\u00ed\u001b\u00d0\u0093\u00a8\u0006c\u0002bV\u00ae{ce\u000e\u0010\u00eb\u00e5g\u00d9\u00f4\u00bc\u001e\u0013\u001as\u00a5\u00a9\u00f0_\u00a3\u00baU\u00d0k\u00dcQ\u00bc\u00d6\u00d9\u00fa\u0090\u00f0j\u0002\u0081\u0090d\u0098-\u00b7\r\u001d\t\u0010qG\u00ff\u0097\u00b3U\u00bc\u00ca\u0085\u00d1T\u00b8q\u0092\u00e8".length();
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
                    var4_18 = "\n\u0099\u00cd\u00d1\u00f4b+\u00ecx.\u009f\u0081+\u0002\u00b8\u00cc";
                    var5_19 = "\n\u0099\u00cd\u00d1\u00f4b+\u00ecx.\u009f\u0081+\u0002\u00b8\u00cc".length();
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
        HoleAnchor.l = var6_16;
        HoleAnchor.m = new Integer[19];
        6946908217508249342L ^ var20;
        var30_24 = new KProperty[10];
        2660412742687393151L ^ var20;
        3315708915689694846L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "disableOverHole", "getDisableOverHole()Z", 0));
        4564364410618084083L ^ var20;
        8705870670352564151L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "pitch", "getPitch()I", 0));
        3327605761207051599L ^ var20;
        4326957089578830345L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "maxSpeed", "getMaxSpeed()F", 0));
        8362077072269451431L ^ var20;
        4854695037438813982L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "rubberBandSpeed", "getRubberBandSpeed()F", 0));
        6875788940242320456L ^ var20;
        994261290910644346L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "rubberBandTimeOut", "getRubberBandTimeOut()I", 0));
        4579662295044505186L ^ var20;
        497609591989569472L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "useTimer", "getUseTimer()Z", 0));
        8407682810553278547L ^ var20;
        8260681326852482304L ^ var20;
        1674658548551098944L ^ var20;
        var30_24[6] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "timerValue", "getTimerValue()F", 0));
        4566333140026297479L ^ var20;
        2738186223719557569L ^ var20;
        4569043997601317647L ^ var20;
        var30_24[7] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "hRange", "getHRange()I", 0));
        707880548936226295L ^ var20;
        1716553093679813058L ^ var20;
        4443124343037579182L ^ var20;
        var30_24[8] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "vRange", "getVRange()I", 0));
        4934435841957608938L ^ var20;
        1185924501525544837L ^ var20;
        4117638567281028276L ^ var20;
        var30_24[9] = Reflection.property1(new PropertyReference1Impl(HoleAnchor.class, "prioritizedFov", "getPrioritizedFov()I", 0));
        HoleAnchor.B = var30_24;
        HoleAnchor.q = new HoleAnchor(var26_3);
        5293957365092005786L ^ var20;
        7136019963488714890L ^ var20;
        HoleAnchor.X = SettingFactory.R(HoleAnchor.q, "disable-over-hole", false, null, null, 12, var28_4, null);
        2204120359508055904L ^ var20;
        2897995803005739668L ^ var20;
        2012325839630120101L ^ var20;
        1303525793696253546L ^ var20;
        HoleAnchor.d = SettingFactory.o(HoleAnchor.q, "pitch", 60, new IntRange(0, 90), var22Fixall, null, null, 24, null);
        5165758050459273541L ^ var20;
        707880548936226295L ^ var20;
        HoleAnchor.J = SettingFactory.g(HoleAnchor.q, "max-speed", WatermarkWidget.0f, RangesKt.rangeTo(0.1f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 8, var24_2, null);
        1499862296000910282L ^ var20;
        707880548936226295L ^ var20;
        HoleAnchor.T = SettingFactory.g(HoleAnchor.q, "rubberband-speed", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Ljava/lang/Boolean;)(), 8, var24_2, null);
        7806409039131616067L ^ var20;
        1448688386699857936L ^ var20;
        5286654244782466919L ^ var20;
        707880548936226295L ^ var20;
        HoleAnchor.n = SettingFactory.o(HoleAnchor.q, "rubberband-timeout", 10, new IntRange(1, 30), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 8, null);
        2069991055552750166L ^ var20;
        HoleAnchor.g = SettingFactory.R(HoleAnchor.q, "use-timer", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        8072636484108595351L ^ var20;
        707880548936226295L ^ var20;
        HoleAnchor.S = SettingFactory.g(HoleAnchor.q, "timer-value", 1.0f, RangesKt.rangeTo(1.0f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), 8, var24_2, null);
        2829854263720778069L ^ var20;
        8782649199780159264L ^ var20;
        HoleAnchor.e = SettingFactory.o(HoleAnchor.q, "horizontal-range", 3, new IntRange(1, 3), var22Fixall, null, null, 24, null);
        5699753292169432982L ^ var20;
        8782649199780159264L ^ var20;
        HoleAnchor.c = SettingFactory.o(HoleAnchor.q, "vertical-range", 3, new IntRange(1, 3), var22Fixall, null, null, 24, null);
        9039307133992394329L ^ var20;
        4820338873854210018L ^ var20;
        1448688386699857936L ^ var20;
        1135961354324884875L ^ var20;
        8782649199780159264L ^ var20;
        HoleAnchor.u = SettingFactory.o(HoleAnchor.q, "prioritized-fov", 30, new IntRange(10, 180), var22Fixall, null, null, 24, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x50C9;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HoleAnchor", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = f[n11].getBytes("ISO-8859-1");
            HoleAnchor.i[n11] = HoleAnchor.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HoleAnchor.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HoleAnchor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C62;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HoleAnchor", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HoleAnchor.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HoleAnchor.b(n10, l10);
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
            throw new RuntimeException("su/catlean/HoleAnchor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleAnchor.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HoleAnchor.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

