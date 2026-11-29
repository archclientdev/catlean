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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder53;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoLeave
extends ModuleBase {
    @NotNull
    public static final AutoLeave K;
    static final KProperty[] S;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final LambdaFn29 A;
    @NotNull
    private static final LambdaFn33 z;
    @NotNull
    private static final LambdaFn41 i;
    @NotNull
    private static final LambdaFn37 T;
    @NotNull
    private static final LambdaFn29 k;
    @NotNull
    private static final ReflectionUtil84 s;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] l;
    private static final Map m;

    private AutoLeave(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7397A2F5284L;
        long cfr_ignored_0 = 0x78DF5CBB5B2DF657L ^ l10;
        super(l11, "auto-leave", CategoryRegistry.V(), null, 4, null);
    }

    private final boolean s(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x5CD6EECA9E45L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n12, this, S[0], (short)n13, n14);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6189E79CB10EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, S[1], (short)n11, n12);
    }

    private final boolean T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x612EAE60A736L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, S[WatermarkWidget], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x453D2829BAF1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final int R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2FC73A355A1DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, S[4], (short)n11, n12)).intValue();
    }

    private final float w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x65AEBF7ABA54L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)z.k((short)n10, this, S[5], (short)n11, n12)).floatValue();
    }

    private final EnumHolder53 I(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x2B6BCED087B9L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long cfr_ignored_0 = 0x6EE181292F19E3AFL ^ l11;
        return (EnumHolder53)((Object)i.k((short)n10, this, S[6], (short)n11, n12));
    }

    private final String S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xF05046584CFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)T.k((short)n10, this, S[AutoLeave.c("y", (int)9476, (long)(0x3070D54A13864561L ^ l10))], (short)n11, n12);
    }

    private final void i(long l10, String string) {
        long l11 = (l10 = b ^ l10) ^ 0x1768B907599AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, S[AutoLeave.c("y", (int)24235, (long)(0x4AF57F92D915D38FL ^ l10))], (short)n11, string, (short)n12);
    }

    private final int Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6CBF8134E6C6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, S[AutoLeave.c("y", (int)854, (long)(0x2697F89FCD5C0132L ^ l10))], (short)n11, n12)).intValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void R(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [4[TRYBLOCK]], but top level block is 17[SWITCH]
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

    private final void x(long l10, String string) {
        boolean bl2;
        long l11;
        long l12;
        block7: {
            long l13;
            block8: {
                long l14 = l10 = b ^ l10;
                long l15 = l14 ^ 0x36CD58DAE0F1L;
                int n10 = (int)(l15 >>> 32);
                int n11 = (int)(l15 << 32 >>> 48);
                int n12 = (int)(l15 << 48 >>> 48);
                l13 = l14 ^ 0x4C4F1786B7BAL;
                l12 = l14 ^ 0x3979C632CFB3L;
                l11 = l14 ^ 0x51B64EF463DAL;
                long l16 = l14 ^ 0x71101ED098F1L;
                int n13 = (int)(l16 >>> 32);
                int n14 = (int)(l16 << 32 >>> 56);
                int n15 = (int)(l16 << 40 >>> 40);
                CallSite callSite = ReflectionInterop.a("A", (long)-1309092383989885261L, (long)l10);
                try {
                    try {
                        bl2 = this.s(n13, (byte)n14, n15);
                        if (callSite != null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.K(n10, (char)n11, (short)n12, string);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = this.f(l13);
        }
        try {
            if (bl2) {
                VN0csc.G((Packet)new UpdateSelectedSlotC2SPacket((int)AutoLeave.c("y", (int)24854, (long)(0x583E378790519B47L ^ l10))), l12);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        Mc.Y(l11).getConnection().disconnect(Text.Flight((String)((String)((Object)AutoLeave.b("j", (int)26238, (long)(0x5567D95A5BA8C00CL ^ l10))) + string)));
    }

    private static final boolean v() {
        long l10 = b ^ 0x4C481872A55CL;
        long l11 = l10 ^ 0x3B851D6DED70L;
        return K.j(l11);
    }

    private static final boolean d() {
        long l10 = b ^ 0x3DE8AD381456L;
        long l11 = l10 ^ 0x6E362E6E41BDL;
        return K.T(l11);
    }

    private static final boolean W() {
        boolean bl2;
        long l10 = b ^ 0x475E38C5AC72L;
        long l11 = l10 ^ 0x5EC5DB23D916L;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        try {
            bl2 = K.I((byte)n10, l12) == EnumHolder53.Command;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        long l10 = b ^ 0x24F402A08D83L;
        long l11 = l10 ^ 0x3D6FE146F8E7L;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        try {
            bl2 = K.I((byte)n10, l12) != EnumHolder53.None;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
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
                        AutoLeave.b = KeyCombiner.a(7101831530341408244L, 3517382876815682036L, MethodHandles.lookup().lookupClass()).a(66196432732511L);
                        EnumHolder135 = var20 = AutoLeave.b ^ 46545035101299L;
                        var22Fixall = EnumHolder135 ^ 32506955805275L;
                        var24_2 = EnumHolder135 ^ 136012192337291L;
                        var26_3 = EnumHolder135 ^ 121958045188234L;
                        var28_4 = EnumHolder135 ^ 9734565002094L;
                        var30_5 = EnumHolder135 ^ 46466338818039L;
                        var32_6 = EnumHolder135 ^ 64770132556957L;
                        AutoLeave.e = new HashMap<K, V>(13);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            Internal36 = Internal36;
                            Internal36[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[34];
                        var16_10 = 0;
                        var15_11 = "\u00e2\u00ac]R\u00f4S\u00b3a\u00b8\u00df\\\u00b3@\u0018\u000bm\u0089Vw\u00d8;\u00b1\u00d9\u0002 \u00a6\u00cb\u00a8\u0085\u0099>`\u00ee{\u00f2\u00bb%\u0091\u00aa\u00abT`\u0085\u0093D\u0083\u008d\u00dd`\u0086\\=\u0002\u0096\u00e5\u00f3$ \u00a6\u00f8\u00e8\u00f7\u008d\u0087\u008a\u008b\u0084U'0)a\u00a5\u00e5\u00ec\u00d7\u00b7sEN\u00ec\u0003 _.*v\u00d9v\u008a\u00108G\u0093\u00c6xFV\u00ca\u00c1\u0090\u00eb\u00f4\u001di\u00e0\u00f1\u0010\u00a8\u00b3\u00a0\u00d8\n\u000ez\u001e\u00fb\u001e\u0003<\u00f9\u0096`\r t\u00de\u0098\u001c=\\GR\u009f\u0081d,\u00058Ob\u00e2u\u00ca\u00ee\u00d3\u00c8\u00c0\u00d5m\u00d58\u001aJ\u00d2\u009f?\u0018W\u00a0\u00bf\u0091\u00cd\u001eC6\u00f9s\u00f3\u00f6U\u00fd/v\u00dc\u0017\u0003C\u008d\u0081\u001b\u00a7 \bu\u0088\u00e3\u00f6\"\u00d1\u00a1\u00e3\u008d\u00cea\u00c2\u00e9rhk)\u00f3\u000fQ\u00ef$\u001dD($l\u0018{M\u009b\u0010\u0086<\u009a\u00d4q\u00b1\u00b5\u00af\u0082\u00df\u00df\b\u00c0\u0012\u00dcU\u0010\u00ed\u00b6\u0093!-umf\u0094<*\u00f9\u00c8W\u00ee\u00e6\u0010\u000b\u0095\u00fb\u00da;|FsI]\u00f7\u0087\u0012\u000e\u00f9X\u0010\u00bdU\u00cb!\u0088\u00e8%\u00f89\u00b8\u00bb\u00bd\u0013>\u00e6\u00a6\u0010\u0086\u00fa\u0085Y\u00db\u0095*nnm\u0015UT)\u00c0b\u0010$B\u00ebW=\u00fcs\u00d8&f\u009c\u009d\u00a9bG\u0096\u0018\u00e7,h\u00e8\u00b9jr\u0006G\u00baj\u00e5\u00de^\u0007\u0000z\u00bd.\u00d4\u00a6y\u0090-(o]\u00bc*c\u00dcx\u0005\u00c7i\u00d8\u00daQ\u00a9\r\u00daF\u00a4R\u00e8\u0001d\u009a\u000fj\u00d4!Z\u000f\u00d6\u009a\u00f3'\u00e9\u009b\u00ce\u00a9Z\u00cc/ ]\u0007F\u00fcAil\u0005\"B\u0099\u00cc\u00d0O\u00839\u0082<\u00eb\u0089\u0090\u00db\u00a0\u00e9\u0006\u009a[\u0015\u00e8\u00b5\u000b%\u0010\u001e\u00e2\u0082JE\u00838kn\u00a2\u00f9\u00ae\u001a8S\u0017 \u00f0\u00ce`g+\u00c7\u00e0\u0093\u00bc}\u00a9\u00f2\u00a5b\u0092\tkF}a\u0097\u00eaD\u008d\f\u0002\u00a0\u00bd\u00c1\u00d0\u001d\u00f78\u0081(\u00a5\u00d6\u000fGk\u00af\u00c1\u00d6\u00d4\u00c3\u001en/\u00adD\u000b\u00e6n\u00aexK\u00ca\u00b6\u00a3J\u00ce(\u0091>\u00d8\u00ab\u00d3\u00f8;\u0088\u008c\u0093:\u0097p\u0005Y\u0010mL\u009e\u0004\u00b4\u0085|\u00a2\u0002\u00f9\u00e9\u0010a\u00f6\u00003\u009f\u0081\u0084\u00d0\u00b8\u008a9\u00c7\u009d\u00bd\u0081\u00fd\u0010:_q\u00ea#\u00eb\u0004\u00b2\u00d4\u00ef\u0089\u00f9h\u00a8P\u0099\u0010\u00a2\u00ae\u00ab\u00da\u00c8\u009d\u00d6\u00d8\u0014\u0080_t8J\u0010\u00e3\u0018\u00db\u00aa\u00b3AR\u00d18O\u00f1\u009c\u00a9\u009f_S\u00d6+9$\u00edb\u00f3\u00a6\u00df\u00e6\u0010\u009f\u0007\u00d1w+\u00d0\u0090\u00d8\u0093\u000f\u00a1&\u00c6J{$ G\u0095\u00ac!O\u0095=k\u00f5$\b_\u00fb\u00ed\u00f5\u0011\u00b3;\u00a2\u0089\u001b\u0011\u00favs\u0013`\u0084\u0095\u0001\u00f2\u00c9\u0010j%G\u00b1q\u00a3\u008cl\u00ed.\u00d7@\u0085\u00fe\u0084r0\u0006\u0018\u001b\u00fb\u009d\u0018\u00bc\u00b5\u00b1\u0004\"\u00b5{\u00ac\u00b6\u00ca}\u00e5\u00b6/\u0006\u009e\u00aa2\u008cC\u00f3\u00bbp{G|\u008e\u00fd\u00eb\u00aeP\u0012\u009b\u00ae\u00eea)\u00dd\b\"\u00f7\u00b0 \u00c1&\u00d4\u00ef\u00f1\u00d7\f\r,a\u00fc\u00b1\u0091\u00ddL\\\u00cd\u0097\u00e2\u00b83\u00ec-\u00fbL1\b`\u00b9BV\u00a3 \u00a9;s\u0010\u00c9\u0082Z\u0095\u00a4/\u00b7H\u00f9\u0096\u0007\u00e4\u00e8;\u00edH%S5,\u00bc\u00a7\u000b\u0095R\u00f9\u00f8\" :H\u00d0\u0091&\u0000@?w\u00e0\u00d9\u00f0\u00cb\u00c6\u00df\u0092u\u00ea)\u00a0\u00b2\u008e6\u00d6\u00c4\u008b\u00dc\u00bc\u009cy\u00ecG \r\"\u0092s\u0093\u00bd\u00e1\u00c5\u0004V\OBFSTR\u00c9`[\u00a5{\u00f5K\u001e\u00d4\u00c1\u008a\u00a9\u008cv\u0018l\u00b3L\u009b)";
                        var17_12 = "\u00e2\u00ac]R\u00f4S\u00b3a\u00b8\u00df\\\u00b3@\u0018\u000bm\u0089Vw\u00d8;\u00b1\u00d9\u0002 \u00a6\u00cb\u00a8\u0085\u0099>`\u00ee{\u00f2\u00bb%\u0091\u00aa\u00abT`\u0085\u0093D\u0083\u008d\u00dd`\u0086\\=\u0002\u0096\u00e5\u00f3$ \u00a6\u00f8\u00e8\u00f7\u008d\u0087\u008a\u008b\u0084U'0)a\u00a5\u00e5\u00ec\u00d7\u00b7sEN\u00ec\u0003 _.*v\u00d9v\u008a\u00108G\u0093\u00c6xFV\u00ca\u00c1\u0090\u00eb\u00f4\u001di\u00e0\u00f1\u0010\u00a8\u00b3\u00a0\u00d8\n\u000ez\u001e\u00fb\u001e\u0003<\u00f9\u0096`\r t\u00de\u0098\u001c=\\GR\u009f\u0081d,\u00058Ob\u00e2u\u00ca\u00ee\u00d3\u00c8\u00c0\u00d5m\u00d58\u001aJ\u00d2\u009f?\u0018W\u00a0\u00bf\u0091\u00cd\u001eC6\u00f9s\u00f3\u00f6U\u00fd/v\u00dc\u0017\u0003C\u008d\u0081\u001b\u00a7 \bu\u0088\u00e3\u00f6\"\u00d1\u00a1\u00e3\u008d\u00cea\u00c2\u00e9rhk)\u00f3\u000fQ\u00ef$\u001dD($l\u0018{M\u009b\u0010\u0086<\u009a\u00d4q\u00b1\u00b5\u00af\u0082\u00df\u00df\b\u00c0\u0012\u00dcU\u0010\u00ed\u00b6\u0093!-umf\u0094<*\u00f9\u00c8W\u00ee\u00e6\u0010\u000b\u0095\u00fb\u00da;|FsI]\u00f7\u0087\u0012\u000e\u00f9X\u0010\u00bdU\u00cb!\u0088\u00e8%\u00f89\u00b8\u00bb\u00bd\u0013>\u00e6\u00a6\u0010\u0086\u00fa\u0085Y\u00db\u0095*nnm\u0015UT)\u00c0b\u0010$B\u00ebW=\u00fcs\u00d8&f\u009c\u009d\u00a9bG\u0096\u0018\u00e7,h\u00e8\u00b9jr\u0006G\u00baj\u00e5\u00de^\u0007\u0000z\u00bd.\u00d4\u00a6y\u0090-(o]\u00bc*c\u00dcx\u0005\u00c7i\u00d8\u00daQ\u00a9\r\u00daF\u00a4R\u00e8\u0001d\u009a\u000fj\u00d4!Z\u000f\u00d6\u009a\u00f3'\u00e9\u009b\u00ce\u00a9Z\u00cc/ ]\u0007F\u00fcAil\u0005\"B\u0099\u00cc\u00d0O\u00839\u0082<\u00eb\u0089\u0090\u00db\u00a0\u00e9\u0006\u009a[\u0015\u00e8\u00b5\u000b%\u0010\u001e\u00e2\u0082JE\u00838kn\u00a2\u00f9\u00ae\u001a8S\u0017 \u00f0\u00ce`g+\u00c7\u00e0\u0093\u00bc}\u00a9\u00f2\u00a5b\u0092\tkF}a\u0097\u00eaD\u008d\f\u0002\u00a0\u00bd\u00c1\u00d0\u001d\u00f78\u0081(\u00a5\u00d6\u000fGk\u00af\u00c1\u00d6\u00d4\u00c3\u001en/\u00adD\u000b\u00e6n\u00aexK\u00ca\u00b6\u00a3J\u00ce(\u0091>\u00d8\u00ab\u00d3\u00f8;\u0088\u008c\u0093:\u0097p\u0005Y\u0010mL\u009e\u0004\u00b4\u0085|\u00a2\u0002\u00f9\u00e9\u0010a\u00f6\u00003\u009f\u0081\u0084\u00d0\u00b8\u008a9\u00c7\u009d\u00bd\u0081\u00fd\u0010:_q\u00ea#\u00eb\u0004\u00b2\u00d4\u00ef\u0089\u00f9h\u00a8P\u0099\u0010\u00a2\u00ae\u00ab\u00da\u00c8\u009d\u00d6\u00d8\u0014\u0080_t8J\u0010\u00e3\u0018\u00db\u00aa\u00b3AR\u00d18O\u00f1\u009c\u00a9\u009f_S\u00d6+9$\u00edb\u00f3\u00a6\u00df\u00e6\u0010\u009f\u0007\u00d1w+\u00d0\u0090\u00d8\u0093\u000f\u00a1&\u00c6J{$ G\u0095\u00ac!O\u0095=k\u00f5$\b_\u00fb\u00ed\u00f5\u0011\u00b3;\u00a2\u0089\u001b\u0011\u00favs\u0013`\u0084\u0095\u0001\u00f2\u00c9\u0010j%G\u00b1q\u00a3\u008cl\u00ed.\u00d7@\u0085\u00fe\u0084r0\u0006\u0018\u001b\u00fb\u009d\u0018\u00bc\u00b5\u00b1\u0004\"\u00b5{\u00ac\u00b6\u00ca}\u00e5\u00b6/\u0006\u009e\u00aa2\u008cC\u00f3\u00bbp{G|\u008e\u00fd\u00eb\u00aeP\u0012\u009b\u00ae\u00eea)\u00dd\b\"\u00f7\u00b0 \u00c1&\u00d4\u00ef\u00f1\u00d7\f\r,a\u00fc\u00b1\u0091\u00ddL\\\u00cd\u0097\u00e2\u00b83\u00ec-\u00fbL1\b`\u00b9BV\u00a3 \u00a9;s\u0010\u00c9\u0082Z\u0095\u00a4/\u00b7H\u00f9\u0096\u0007\u00e4\u00e8;\u00edH%S5,\u00bc\u00a7\u000b\u0095R\u00f9\u00f8\" :H\u00d0\u0091&\u0000@?w\u00e0\u00d9\u00f0\u00cb\u00c6\u00df\u0092u\u00ea)\u00a0\u00b2\u008e6\u00d6\u00c4\u008b\u00dc\u00bc\u009cy\u00ecG \r\"\u0092s\u0093\u00bd\u00e1\u00c5\u0004V\OBFSTR\u00c9`[\u00a5{\u00f5K\u001e\u00d4\u00c1\u008a\u00a9\u008cv\u0018l\u00b3L\u009b)".length();
                        var14_13 = 24;
                        var13_14 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_14;
                            EnumHolder136 = var15_11.substring(ReflectionUtil156, ReflectionUtil156 + var14_13);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = AutoLeave.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u00f1\u00cc\u00b2F\u00e18Fk\u0084\u0082V\u00d9\b\u0097x]\u0016\u00a9\u00c7\u00f1\u0089$\u00e5j\u00c6\u008f[\u00b2\u00c5\u009cQV|H\u0013k?lSG\u0010\u0098\u00b6\u00fe\u00e2\u00f2wX\u0006\u0000f\u00ddQ\u009e\u00c9/WatermarkWidget";
                            var17_12 = "\u00f1\u00cc\u00b2F\u00e18Fk\u0084\u0082V\u00d9\b\u0097x]\u0016\u00a9\u00c7\u00f1\u0089$\u00e5j\u00c6\u008f[\u00b2\u00c5\u009cQV|H\u0013k?lSG\u0010\u0098\u00b6\u00fe\u00e2\u00f2wX\u0006\u0000f\u00ddQ\u009e\u00c9/WatermarkWidget".length();
                            var14_13 = 40;
                            var13_14 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_14;
                                EnumHolder136 = var15_11.substring(ReflectionUtil157, ReflectionUtil157 + var14_13);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = AutoLeave.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoLeave.c = var18_9;
                AutoLeave.d = new String[34];
                AutoLeave.m = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v10 = v10;
                    v10[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[14];
                var3_19 = 0;
                var4_20 = "\"\u00e4k\u0089?\u00e8\u00b9sz\u00b2\u009al\u0016S\u009f\u009c\u00bc,\u0005\u008dt\u00de\"K'\u00e5G\u00e8\u00f5-\u00e8\u009b\u00c0\u0002\u00fbl\u00ce\u00cd\u00db\u00bc:\u00d8\u00ccn6\u0004\u00da\u00a2\u00b9\u00df\u00a4\u00c4\u00ecv\u0089\u00cdp'\u00dc\u008f\u00ddu\u001f\u0099:6~\u00ea\u00e1\u00b6\u00fb\u0089P\u00a9\u0094\u00fd\u00fd7\u00e8\u00d3[\u00a7\u00ea\u001d9\u0007*\u00cf\"j\u009c\u00914\u00a6&\u00b2";
                var5_21 = "\"\u00e4k\u0089?\u00e8\u00b9sz\u00b2\u009al\u0016S\u009f\u009c\u00bc,\u0005\u008dt\u00de\"K'\u00e5G\u00e8\u00f5-\u00e8\u009b\u00c0\u0002\u00fbl\u00ce\u00cd\u00db\u00bc:\u00d8\u00ccn6\u0004\u00da\u00a2\u00b9\u00df\u00a4\u00c4\u00ecv\u0089\u00cdp'\u00dc\u008f\u00ddu\u001f\u0099:6~\u00ea\u00e1\u00b6\u00fb\u0089P\u00a9\u0094\u00fd\u00fd7\u00e8\u00d3[\u00a7\u00ea\u001d9\u0007*\u00cf\"j\u009c\u00914\u00a6&\u00b2".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v11 = var6_18;
                    v12 = var3_19++;
                    v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = ";7\u00913#F\u00fd\u00c9\u001b\u00c3\u0096\u00c0!W\u00e2S";
                    var5_21 = ";7\u00913#F\u00fd\u00c9\u001b\u00c3\u0096\u00c0!W\u00e2S".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v11 = var6_18;
                        v12 = var3_19++;
                        v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v13;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v15 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        AutoLeave.f = var6_18;
        AutoLeave.l = new Integer[14];
        818857717133139050L ^ var20;
        var34_26 = new KProperty[9];
        2766197937330674999L ^ var20;
        323441371133039257L ^ var20;
        var34_26[0] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "autoDisable", "getAutoDisable()Z", 0));
        7322722780908557334L ^ var20;
        2627266155251896472L ^ var20;
        var34_26[1] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "fastLeave", "getFastLeave()Z", 0));
        6638562261903581341L ^ var20;
        5597393926883445120L ^ var20;
        var34_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "lowHp", "getLowHp()Z", 0));
        3841757531361951276L ^ var20;
        2320061787955681066L ^ var20;
        var34_26[3] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "totems", "getTotems()Z", 0));
        647017312363910614L ^ var20;
        650461279869254777L ^ var20;
        var34_26[4] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "minTotems", "getMinTotems()I", 0));
        4710897711622106394L ^ var20;
        757855428117262593L ^ var20;
        var34_26[5] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "minHp", "getMinHp()F", 0));
        2999458070502983577L ^ var20;
        2562429417369270726L ^ var20;
        6379850851354096754L ^ var20;
        var34_26[6] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "players", "getPlayers()Lsu/catlean/EnumHolder53;", 0));
        3490463124761128782L ^ var20;
        1627560722912424737L ^ var20;
        4371324760426847567L ^ var20;
        var34_26[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLeave.class, "command", "getCommand()Ljava/lang/String;", 0));
        8811749395471198833L ^ var20;
        5860768383750436955L ^ var20;
        1030839640501820553L ^ var20;
        var34_26[8] = Reflection.property1(new PropertyReference1Impl(AutoLeave.class, "distance", "getDistance()I", 0));
        AutoLeave.S = var34_26;
        AutoLeave.K = new AutoLeave(var24_2);
        3785862733780976103L ^ var20;
        1606078103280770473L ^ var20;
        AutoLeave.n = SettingFactory.R(AutoLeave.K, "disable", true, null, null, 12, var32_6, null);
        735825210861413703L ^ var20;
        2708648091962258629L ^ var20;
        AutoLeave.r = SettingFactory.R(AutoLeave.K, "InstantLeave", true, null, null, 12, var32_6, null);
        2982980055107943652L ^ var20;
        2708648091962258629L ^ var20;
        AutoLeave.g = SettingFactory.R(AutoLeave.K, "hp", false, null, null, 12, var32_6, null);
        3841757531361951276L ^ var20;
        2708648091962258629L ^ var20;
        AutoLeave.O = SettingFactory.R(AutoLeave.K, "totems", false, null, null, 12, var32_6, null);
        908487585123572346L ^ var20;
        9207947431513142765L ^ var20;
        8811749395471198833L ^ var20;
        AutoLeave.A = SettingFactory.o(AutoLeave.K, "min-totems", WatermarkWidget, new IntRange(0, 10), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), 8, null);
        2782439236035597252L ^ var20;
        8811749395471198833L ^ var20;
        AutoLeave.z = SettingFactory.g(AutoLeave.K, "min-hp", 8.0f, RangesKt.rangeTo(1.0f, 20.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        1088760265701037121L ^ var20;
        2708648091962258629L ^ var20;
        AutoLeave.i = SettingFactory.M((ModuleApi)AutoLeave.K, "players", EnumHolder53.Leave, null, null, 12, null, var28_4);
        802841853968453206L ^ var20;
        7572356932406919022L ^ var20;
        AutoLeave.T = SettingFactory.P(AutoLeave.K, "command", var30_5, "hub", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, null);
        6986710933502626973L ^ var20;
        526290953543526449L ^ var20;
        2333796660311816895L ^ var20;
        8811749395471198833L ^ var20;
        AutoLeave.k = SettingFactory.o(AutoLeave.K, "distance", 256, new IntRange(4, 256), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 8, null);
        AutoLeave.s = new ReflectionUtil84();
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4A5B;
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
                throw new RuntimeException("su/catlean/AutoLeave", exception);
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
            AutoLeave.d[n11] = AutoLeave.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoLeave.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoLeave" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1675;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoLeave", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoLeave.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoLeave.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoLeave" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoLeave.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoLeave.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

