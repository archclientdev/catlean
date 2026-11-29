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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class LongJump
extends ModuleBase {
    @NotNull
    public static final LongJump M;
    static final /* synthetic */ KProperty[] i;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final LambdaFn33 B;
    @NotNull
    private static final LambdaFn33 L;
    private static float r;
    private static float g;
    private static int A;
    @Nullable
    private static Vec3d Q;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;

    private LongJump(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x501D8D28379FL;
        long cfr_ignored_0 = 0x6E5DEB3B9A1BFFD2L ^ l10;
        super(l11, "long-jump", CategoryRegistry.c(), null, 4, null);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7C4A8C2B2619L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, i[0], (short)n11, n12);
    }

    private final float s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6929F0C32B57L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, i[1], (short)n11, n12)).floatValue();
    }

    private final boolean b(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x10A171705158L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, i[WatermarkWidget], (short)n11, n12);
    }

    private final float A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x28CCE2E6292EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, i[3], (short)n11, n12)).floatValue();
    }

    private final float p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x133288730CA5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)L.k((short)n10, this, i[4], (short)n11, n12)).floatValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void U(@NotNull MoveEvent e) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[TRYBLOCK]], but top level block is 18[SWITCH]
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
    public final void s(@NotNull ReceivePacket e10) {
        long l10 = b ^ 0x55258D2CA164L;
        long l11 = l10 ^ 0x279412BAADA5L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 40);
        int n12 = (int)(l11 << 56 >>> 56);
        try {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (e10.getPacket() instanceof PlayerPositionLookS2CPacket) {
                this.l(n10, n11, (byte)n12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x4EDD013E4DBEL;
        this.h(l11);
    }

    private final void h(long l10) {
        block4: {
            short s10;
            block5: {
                long l11;
                long l12;
                block6: {
                    long l13 = l10 = b ^ l10;
                    l12 = l13 ^ 0x3A3BE5EE37A3L;
                    long l14 = l13 ^ 0x18A96F134770L;
                    int n10 = (int)(l14 >>> 48);
                    int n11 = (int)(l14 << 16 >>> 48);
                    int n12 = (int)(l14 << 32 >>> 32);
                    l11 = l13 ^ 0x3B514E1B8B1L;
                    CallSite callSite = ReflectionInterop.a("A", (long)3769390400195476866L, (long)l10);
                    try {
                        try {
                            if (callSite != null) break block4;
                            s10 = (short)n10;
                            if (l10 <= 0L) break block5;
                            if (Mc.H((short)s10, (short)((short)n11), (int)n12).player != null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Q = this.W(l11, (Entity)Mc.f(l12));
                r = 0.0f;
                g = 0.0f;
                s10 = 0;
            }
            A = s10;
        }
    }

    private final float P(long l10) {
        float f10;
        long l11 = (l10 = b ^ l10) ^ 0x2839F0C186BL;
        try {
            f10 = Mc.f(l11).hasStatusEffect(StatusEffects.JUMP_BOOST) ? 0.2f : 0.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void F(@NotNull PreSyncEvent eventSync) {
        block12: {
            block11: {
                EnumHolder135 = var2_2 = LongJump.b ^ 128303919786514L;
                var4_3 = EnumHolder135 ^ 48397973271445L;
                Proxy = EnumHolder135 ^ 86721947304607L;
                var6_4 = (int)(Proxy >>> 32);
                var7_5 = (int)(Proxy << 32 >>> 48);
                var8_6 = (int)(Proxy << 48 >>> 48);
                var9_7 = EnumHolder135 ^ 69621602836411L;
                ShaderManager = ReflectionInterop.a("A", (long)3492971035178056116L, (long)var2_2);
                8920430351103650198L ^ var2_2;
                Intrinsics.checkNotNullParameter(eventSync, "eventSync");
                var11_8 = ShaderManager;
                try {
                    try {
                        if (var11_8 != null) break block11;
                        if (MovementEngine.v.Y(var6_4, (short)var7_5, (short)var8_6)) {
                        }
                        ** GOTO lbl35
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                    LongJump.g = (float)Math.hypot(Mc.f(var4_3).getX() - Mc.f((long)var4_3).lastX, Mc.f(var4_3).getZ() - Mc.f((long)var4_3).lastZ);
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (var11_8 == null) break block12;
lbl35:
                // WatermarkWidget sources

                this.h(var9_7);
            }
            catch (NumberFormatException EnumHolder136) {
                throw new NumberFormatException();
            }
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "dSpqs", (long)3499854840701268827L, (long)var2_2);
            }
        }
        catch (NumberFormatException EnumHolder137) {
            throw new NumberFormatException();
        }
    }

    private static final boolean W() {
        long l10 = b ^ 0x390D38255CEFL;
        long l11 = l10 ^ 0x77B79938882BL;
        return M.k(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LongJump.b = KeyCombiner.a(-3587787999796855025L, 1042009680916315351L, MethodHandles.lookup().lookupClass()).a(22257783361077L);
                        EnumHolder135 = var20 = LongJump.b ^ 76071595155896L;
                        var22Fixall = EnumHolder135 ^ 131537613842050L;
                        var24_2 = EnumHolder135 ^ 39179060206229L;
                        var26_3 = EnumHolder135 ^ 74689100582235L;
                        LongJump.f = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[17];
                        var16_7 = 0;
                        var15_8 = "\u00ec\u00c0\u00e6\u00cf\u00a6\u00dd@\u00fb\u00b3\u00c6\u0016\u008e\u0096\u00cc\u00f5\u00f57qe\u001f\u009d\u00c7\u0014\u0083%Riv\u00ac\u009b]\u008d(\u00a8\u00d91\u009b\u0014a\u00a9\u00fa \u0005|\u00b6\u00d9\u00cb\u00f5\u0081\u00a9\u0016%\u00d2;^\u00ef\u00e9\u009e\u00ae9\u009d\u00ab\u001f\u00c7\u00e0@tOL\u00f10\u00f6\u007f(\u0080\f\u008b\u001dl\u00b3\u0001\u0098\u00c2\u00ddC^\u00cc\u00c7\u0085\u009d\u0091u\u0011\u00dft\u00ef\u0099\u0082k\u00c8\u00fa\u00d1\"U\u00c2A\u00a7\bF\u009f\u001b\u0083\u00d5\u008c \u00f9\u0096\u009a\u00bc\u00ae/\u0084\u00a0h\u0082{\u00d4?\u00a6\u00dc\u00aa\u00d5\u0088\u00c9\u0005}\u00d8\u00eb\u00e5\u00aa\u0007\t}\u00f1\u00da\b\u009b\u0010\u00b8\u0003\u00fd\u00a5\u00e7\u00a3c\u0086\u00b9\u00e6\u0090z\u00b5\u0089\u0019p 7\u001f\u00fe\u00aa\u00e8\u009e\u00a3&J3#\u0019\u000b\u00d2/\u00aa\u0007\u008b\u001c\u00ea\u0002W\n\u00a0Lj\u00b7g\u00fd\u00b5\u0088\u00d6 \u00e8F\u00e7\u001f\u00db\u0095vj\u00f4\u0098\u00fe\u0098\u000e\u00c2\t\u00e8\u00da\u0085v\u00d4\u0005\u00ba\u00d7\u00c8.\u00c2\u00f0Je6\u00d8\u0093 uU\u008aS\u00bd&\u009fx\u00c9H\u00c1\u00f9\u00e3\u00fcf\u0003\u00a4\u00ae;$\u00fe\u0091\u0086\u0013}r#\u00ce\u00e7\u00c8\u00ee\u00a4 w8\u00e7\u00fe\u0086\u00af\u0014\u00e2+\u00b9\u0019\u0081\r2-\u00b1k\u00f5{\u00bb\u0082\u00f3t\u0081\u00f0\u00f9\u00f3r;\u00d2\u009a\u00e0\u00189\u0015;L\u00ee\u00a5\u00c0\u0097\u0010O\u0082l\u00d3\u001d\u00cf\u0098\u0019\u0083S\u00a2n\u00a1\u009c\u009a\u0018\u00c4\u00e3\u00a1\u00ab.OQ\u00da\u00c8\u00fe\u000ev\u00f6Gi9\u00bfk'\r\u00cc\u00ea|F\u0018\u00f9\u0016\u00e7\u00e4\u00e7]c(\u00ba\u00e2\u0002\u00e3\u0012\u008f\u001e\u00a3\u0085\u0002\u00fc\u0092\u00d9E\u00a7?\u001052\u00fe}\u00df\u0015\u00b4\u00df\u00a1,\u00ed\u0097nS\u0089\u00d5(\u00ad\u00e0\u009a'.\u00af!WatermarkWidget\u00aa4|\u00a5\u00bc\u00abh\u00f1\u00c2\u0004\u0086R\u008bV.x\u00c7\u00f1\u00a7A\u009f8\u0011\u00fe\u00f5\u00c7\u009bL$\u00fb}\u0017\u0010:\u00ceO<J\u008b!U\u00ab&*\u0000\u00e3\u00d1\u0015=";
                        var17_9 = "\u00ec\u00c0\u00e6\u00cf\u00a6\u00dd@\u00fb\u00b3\u00c6\u0016\u008e\u0096\u00cc\u00f5\u00f57qe\u001f\u009d\u00c7\u0014\u0083%Riv\u00ac\u009b]\u008d(\u00a8\u00d91\u009b\u0014a\u00a9\u00fa \u0005|\u00b6\u00d9\u00cb\u00f5\u0081\u00a9\u0016%\u00d2;^\u00ef\u00e9\u009e\u00ae9\u009d\u00ab\u001f\u00c7\u00e0@tOL\u00f10\u00f6\u007f(\u0080\f\u008b\u001dl\u00b3\u0001\u0098\u00c2\u00ddC^\u00cc\u00c7\u0085\u009d\u0091u\u0011\u00dft\u00ef\u0099\u0082k\u00c8\u00fa\u00d1\"U\u00c2A\u00a7\bF\u009f\u001b\u0083\u00d5\u008c \u00f9\u0096\u009a\u00bc\u00ae/\u0084\u00a0h\u0082{\u00d4?\u00a6\u00dc\u00aa\u00d5\u0088\u00c9\u0005}\u00d8\u00eb\u00e5\u00aa\u0007\t}\u00f1\u00da\b\u009b\u0010\u00b8\u0003\u00fd\u00a5\u00e7\u00a3c\u0086\u00b9\u00e6\u0090z\u00b5\u0089\u0019p 7\u001f\u00fe\u00aa\u00e8\u009e\u00a3&J3#\u0019\u000b\u00d2/\u00aa\u0007\u008b\u001c\u00ea\u0002W\n\u00a0Lj\u00b7g\u00fd\u00b5\u0088\u00d6 \u00e8F\u00e7\u001f\u00db\u0095vj\u00f4\u0098\u00fe\u0098\u000e\u00c2\t\u00e8\u00da\u0085v\u00d4\u0005\u00ba\u00d7\u00c8.\u00c2\u00f0Je6\u00d8\u0093 uU\u008aS\u00bd&\u009fx\u00c9H\u00c1\u00f9\u00e3\u00fcf\u0003\u00a4\u00ae;$\u00fe\u0091\u0086\u0013}r#\u00ce\u00e7\u00c8\u00ee\u00a4 w8\u00e7\u00fe\u0086\u00af\u0014\u00e2+\u00b9\u0019\u0081\r2-\u00b1k\u00f5{\u00bb\u0082\u00f3t\u0081\u00f0\u00f9\u00f3r;\u00d2\u009a\u00e0\u00189\u0015;L\u00ee\u00a5\u00c0\u0097\u0010O\u0082l\u00d3\u001d\u00cf\u0098\u0019\u0083S\u00a2n\u00a1\u009c\u009a\u0018\u00c4\u00e3\u00a1\u00ab.OQ\u00da\u00c8\u00fe\u000ev\u00f6Gi9\u00bfk'\r\u00cc\u00ea|F\u0018\u00f9\u0016\u00e7\u00e4\u00e7]c(\u00ba\u00e2\u0002\u00e3\u0012\u008f\u001e\u00a3\u0085\u0002\u00fc\u0092\u00d9E\u00a7?\u001052\u00fe}\u00df\u0015\u00b4\u00df\u00a1,\u00ed\u0097nS\u0089\u00d5(\u00ad\u00e0\u009a'.\u00af!WatermarkWidget\u00aa4|\u00a5\u00bc\u00abh\u00f1\u00c2\u0004\u0086R\u008bV.x\u00c7\u00f1\u00a7A\u009f8\u0011\u00fe\u00f5\u00c7\u009bL$\u00fb}\u0017\u0010:\u00ceO<J\u008b!U\u00ab&*\u0000\u00e3\u00d1\u0015=".length();
                        var14_10 = 32;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = LongJump.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00bd\u00b3c\u00f5\n\u00bf\t!\u00d7\u00ba,\u00eboYE\u00c3\u00b9\u00b4\u00e0v\u008de\u00cbs \u00ec\u00f3ikS\u00fc\u0090\u0080\u00dc\u00ec8\u001c\u00ab\u00cc\u00b0\u0006l\u0004}}\u0097v\u0081Tn\u00b4{I\u0006\u00c5\u0014|";
                            var17_9 = "\u00bd\u00b3c\u00f5\n\u00bf\t!\u00d7\u00ba,\u00eboYE\u00c3\u00b9\u00b4\u00e0v\u008de\u00cbs \u00ec\u00f3ikS\u00fc\u0090\u0080\u00dc\u00ec8\u001c\u00ab\u00cc\u00b0\u0006l\u0004}}\u0097v\u0081Tn\u00b4{I\u0006\u00c5\u0014|".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = LongJump.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                LongJump.d = var18_6;
                LongJump.e = new String[17];
                var1_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_14 = 1; var2_14 < 8; ++var2_14) {
                    v10 = v10;
                    v10[var2_14] = (byte)(var20 << var2_14 * 8 >>> 56);
                }
                var1_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_15 = new long[5];
                var4_16 = 0;
                var5_17 = "\u007f(\u009f\u00c6\u0096\u00b8B\u00e5e^#\u00d1\u00fb\u00ec\u00cf\u00e44\u008dx\u0083?\u0091\u00ce\u00cd";
                var6_18 = "\u007f(\u009f\u00c6\u0096\u00b8B\u00e5e^#\u00d1\u00fb\u00ec\u00cf\u00e44\u008dx\u0083?\u0091\u00ce\u00cd".length();
                var3_19 = 0;
                while (true) {
                    var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                    v11 = var0_15;
                    v12 = var4_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var3_19 < var6_18) ** continue;
                    var5_17 = "\u00c6\u00ab\u00db\u00b9\"\u00e4\u00d3\u0011\u0094\u00b7U\u00be\u00939\u00f7\u0015";
                    var6_18 = "\u00c6\u00ab\u00db\u00b9\"\u00e4\u00d3\u0011\u0094\u00b7U\u00be\u00939\u00f7\u0015".length();
                    var3_19 = 0;
                    while (true) {
                        var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                        v11 = var0_15;
                        v12 = var4_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var3_19 < var6_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        var28_23 = new KProperty[5];
        6928035364744726864L ^ var20;
        7689647041633678014L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(LongJump.class, "useTimer", "getUseTimer()Z", 0));
        2769741723387697150L ^ var20;
        8003650756122021766L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(LongJump.class, "timerValue", "getTimerValue()F", 0));
        6500834775421677143L ^ var20;
        6874712880407647277L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(LongJump.class, "jumpDisable", "getJumpDisable()Z", 0));
        355405664357012962L ^ var20;
        2435751507764049103L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(LongJump.class, "speed", "getSpeed()F", 0));
        3198702004914610052L ^ var20;
        3056447608686019212L ^ var20;
        var28_23[4] = Reflection.property1(new PropertyReference1Impl(LongJump.class, "maxDistance", "getMaxDistance()F", 0));
        LongJump.i = var28_23;
        LongJump.M = new LongJump(var26_3);
        3189177265872323378L ^ var20;
        LongJump.c = SettingFactory.R(LongJump.M, "timer", false, null, null, (int)var0_15[4], var24_2, null);
        539460484857293088L ^ var20;
        LongJump.o = SettingFactory.g(LongJump.M, "timer-speed", 1.0f, RangesKt.rangeTo(0.5f, 3.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), (int)var0_15[WatermarkWidget], var22Fixall, null);
        5198074976591677169L ^ var20;
        LongJump.q = SettingFactory.R(LongJump.M, "jump-disable", true, null, null, (int)var0_15[3], var24_2, null);
        6437019069091536051L ^ var20;
        LongJump.B = SettingFactory.g(LongJump.M, "speed", 1.35f, RangesKt.rangeTo(0.1f, 10.0f), null, null, (int)var0_15[0], var22Fixall, null);
        4027339205821686038L ^ var20;
        LongJump.L = SettingFactory.g(LongJump.M, "max-distance", 10.0f, RangesKt.rangeTo(5.0f, 40.0f), null, null, (int)var0_15[1], var22Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x279E;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LongJump", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            LongJump.e[n11] = LongJump.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LongJump.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LongJump" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LongJump.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

