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
import java.lang.management.ManagementFactory;
import java.security.Key;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder15;
import su.catlean.ZseI1b;
import su.catlean.IPCUser;
import su.catlean.ReflectionUtil49;
import su.catlean.DISPATCH;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil36;
import su.catlean.ReflectionUtil109;
import su.catlean.LambdaFn21;
import su.catlean.ReflectionUtil118;
import su.catlean.ReflectionInterop;
import su.catlean.DiscordActivity;
import su.catlean.CatleanPacket;

public class ReflectionUtil28 {
    @NotNull
    private final String[] p;
    @Nullable
    private JsonUtil36 d;
    private boolean k;
    @Nullable
    private DiscordActivity m;
    private final long q;
    @NotNull
    private final IPCUser g;
    @NotNull
    private IPCUser R;
    private static boolean o;
    private static final long b;
    private static final String[] e;
    private static final String[] f;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] l;
    private static final Map n;
    private static final long w;

    public ReflectionUtil28(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x9E8FDE7FF92L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        String[] stringArray = new String[]{ReflectionUtil28.a("z", (int)8243, (long)(0x18528010FC076D99L ^ l10)), ReflectionUtil28.a("z", (int)31286, (long)(0x46853800F5263795L ^ l10)), ReflectionUtil28.a("z", (int)17266, (long)(0x2C05A81583408EC6L ^ l10)), ReflectionUtil28.a("z", (int)20637, (long)(0x428FA6EC3CCA9D3AL ^ l10))};
        this.p = stringArray;
        this.q = Instant.now().getEpochSecond();
        this.R = this.g = new IPCUser(n10, null, null, null, (int)ReflectionUtil28.b("b", (int)18454, (long)(0x4CE5B95F0AE7E55DL ^ l10)), (char)n11, (short)n12, null);
    }

    public final long m() {
        return this.q;
    }

    @NotNull
    public final IPCUser C() {
        return this.g;
    }

    @NotNull
    public final IPCUser A() {
        return this.R;
    }

    public final boolean t(short s10, int n10, short s11) {
        boolean bl2;
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        try {
            bl2 = this.d != null;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4574954967471953647L, (long)l10);
        }
        return bl2;
    }

    private final int Y(long l10) {
        l10 = b ^ l10;
        String string = ManagementFactory.getRuntimeMXBean().getName();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)ReflectionUtil28.a("z", (int)17343, (long)(0x1FC4A6293416BFFL ^ l10))));
        return Integer.parseInt(StringsKt.substringBefore$default(string, (char)ReflectionUtil28.b("b", (int)20790, (long)(0x699D8333A4F79997L ^ l10)), null, WatermarkWidget, null));
    }

    protected final void b(short s10, int n10, int n11) {
        block5: {
            ReflectionUtil28 cq2;
            long l10;
            long l11;
            block4: {
                long l12;
                long l13 = l12 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
                l11 = l13 ^ 0x5A2746C2A1DCL;
                l10 = l13 ^ 0x2FC39C7E37BAL;
                boolean bl2 = false;
                try {
                    try {
                        cq2 = this;
                        if (bl2) break block4;
                        if (!cq2.k) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6123258436365417833L, (long)l12);
                    }
                    cq2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6123258436365417833L, (long)l12);
                }
            }
            cq2.R(l10);
            ZseI1b.e.s(l11);
        }
    }

    protected final void V(long appId, long a10) {
        block6: {
            JsonUtil36 p02;
            boolean bl2;
            JsonUtil36 p03;
            CallSite callSite;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            long l12;
            block5: {
                JsonUtil36 p04;
                long l13 = a10 = b ^ a10;
                long l14 = l13 ^ 0x3D6505CB621FL;
                l12 = l13 ^ 0x5AFDA58AA456L;
                l11 = l13 ^ 0x1A52DBC5FA5L;
                l10 = l13 ^ 0x4BFE0A64E124L;
                long l15 = l13 ^ 0x356906C165EFL;
                n12 = (int)(l15 >>> 32);
                n11 = (int)(l15 << 32 >>> 48);
                n10 = (int)(l15 << 48 >>> 48);
                callSite = ReflectionInterop.a("A", (long)6791915424707552413L, (long)a10);
                try {
                    if (callSite == false) break block5;
                    p04 = this.d;
                    if (p04 == null) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6828310919677966160L, (long)a10);
                }
                p03 = p04;
                bl2 = false;
                this.k(l14);
            }
            try {
                ReflectionUtil28 cq2 = this;
                if (a10 > 0L) {
                    cq2.d = this.e(l12);
                    if (callSite == false) break block6;
                    cq2 = this;
                }
                if ((p02 = cq2.d) == null) break block6;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6828310919677966160L, (long)a10);
            }
            p03 = p02;
            bl2 = false;
            char c10 = (char)n11;
            Json json = su.catlean.ReflectionUtil109.K();
            ReflectionUtil118 qs2 = new ReflectionUtil118(l11, 1, String.valueOf(appId));
            boolean bl3 = false;
            json.getSerializersModule();
            p03.a(n12, c10, EnumHolder15.HANDSHAKE, (char)n10, json.encodeToJsonElement(ReflectionUtil118.l.G(), qs2));
            this.L(l10);
        }
    }

    protected final void G(@NotNull DiscordActivity presence, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(presence, (String)((Object)ReflectionUtil28.a("z", (int)29055, (long)(0x1B1012CB5887093EL ^ a10))));
        this.m = presence;
    }

    @Nullable
    public final Unit k(long l10) {
        Unit unit;
        block3: {
            block2: {
                JsonUtil36 p02;
                l10 = b ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-7140758584509635014L, (long)l10);
                try {
                    if (callSite == false || (p02 = this.d) == null) break block2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7177508092163607049L, (long)l10);
                }
                JsonUtil36 p03 = p02;
                boolean bl2 = false;
                p03.E();
                this.d = null;
                this.k = false;
                this.m = null;
                this.R = this.g;
                unit = Unit.INSTANCE;
                break block3;
            }
            unit = null;
        }
        return unit;
    }

    private final void R(long l10) {
        block4: {
            DiscordActivity sm2;
            JsonUtil36 p02;
            long l11 = l10 = b ^ l10;
            long l12 = l11 ^ 0x7B9E4D42EA2DL;
            long l13 = l11 ^ 0x568EB5190895L;
            long l14 = l11 ^ 0x56BE7215F8D4L;
            int n10 = (int)(l14 >>> 32);
            int n11 = (int)(l14 << 32 >>> 48);
            int n12 = (int)(l14 << 48 >>> 48);
            long l15 = l11 ^ 0x14398FB9BBA8L;
            boolean bl2 = false;
            try {
                if (bl2) break block4;
                p02 = this.d;
                if (p02 == null) break block4;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4325589463439250837L, (long)l10);
            }
            JsonUtil36 p03 = p02;
            boolean bl3 = false;
            try {
                if (bl2) break block4;
                sm2 = this.m;
                if (sm2 == null) break block4;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4325589463439250837L, (long)l10);
            }
            DiscordActivity sm3 = sm2;
            boolean bl4 = false;
            char c10 = (char)n11;
            Json json = su.catlean.ReflectionUtil109.K();
            LambdaFn21 qp2 = new LambdaFn21(DISPATCH.SET_ACTIVITY, l13, new ReflectionUtil49(l12, this.Y(l15), sm3));
            boolean bl5 = false;
            json.getSerializersModule();
            p03.a(n10, c10, EnumHolder15.FRAME, (char)n12, json.encodeToJsonElement(LambdaFn21.IndyBootstrap.a(), qp2));
        }
        this.m = null;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Unit I(@NotNull t packet, int a, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 6[SWITCH]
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

    /*
     * Exception decompiling
     */
    private final JsonUtil36 e(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [22[DOLOOP]], but top level block is 5[TRYBLOCK]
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

    private final void L(long l10) {
        l10 = b ^ l10;
        ThreadsKt.thread$default(true, true, null, (String)((Object)ReflectionUtil28.a("z", (int)17552, (long)(0x3B95110674712B66L ^ l10))), 0, () -> ReflectionUtil28.D(this), (int)ReflectionUtil28.b("b", (int)15401, (long)(0x4416CDE702A8B339L ^ l10)), null);
    }

    private static final Unit D(ReflectionUtil28 cq2) {
        Unit unit;
        block3: {
            long l10;
            long l11 = l10 = b ^ 0x70CABC896906L;
            long l12 = l11 ^ 0x57355CFC3C4BL;
            int n10 = (int)(l12 >>> 48);
            int n11 = (int)(l12 << 16 >>> 32);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x69D9FE9A833L;
            int n13 = (int)(l13 >>> 48);
            int n14 = (int)(l13 << 16 >>> 32);
            int n15 = (int)(l13 << 48 >>> 48);
            boolean bl2 = false;
            while (cq2.t((short)n13, n14, (short)n15)) {
                Object object;
                ReflectionUtil28 cq3 = cq2;
                try {
                    object = cq3;
                    boolean bl3 = false;
                    ((ReflectionUtil28)object).b((short)n10, n11, n12);
                    unit = Unit.INSTANCE;
                    if (bl2) break block3;
                    object = Result.constructor-impl(unit);
                }
                catch (Throwable throwable) {
                    object = Result.constructor-impl(ResultKt.createFailure(throwable));
                }
                Thread.sleep(w);
                if (!bl2) continue;
            }
            unit = Unit.INSTANCE;
        }
        return unit;
    }

    public static void U(boolean bl2) {
        o = bl2;
    }

    public static boolean D() {
        return o;
    }

    public static boolean B() {
        boolean bl2 = ReflectionUtil28.D();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil28.a(numberFormatException);
        }
        return false;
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
                            ReflectionUtil28.b = KeyCombiner.a(3512073860265983891L, 8812845297277923280L, MethodHandles.lookup().lookupClass()).a(133920808286779L);
                            var25 = ReflectionUtil28.b ^ 23012428345657L;
                            ReflectionUtil28.i = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (boolean)false, (long)5795089620354077172L, (long)var25);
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
                            var23_3 = new String[20];
                            var21_4 = 0;
                            var20_5 = "\u0088*\u00a5\\s\u0007\u00fe8\u00058\u0080\u00bcc\u0002n1\u00b1P\u009a\u0091\u00e2\u00c40\u00a8wG[\u00dd\u00c9\u0006/WatermarkWidget\u00b4\u0097\u00f5\u00d8\u0006\u00c2\u009c\u00e5\u0010\u0014\u0013\u00c8\u00ce6\u0019\u0094\u00a9\u0083\u00e96\u00ff\u00d1\u00d6=}\u0010\u0001\u008fPk&\u0016!_\u001d\u00b6\u008eH\u0087\\\u001b\u0098(/\u00db\u00b0\r\u00a6p\u009bs\u00ee\u0093TNo\u001dW|\u0089\u00d4hS\u0098\u008bzNsO\u00f6h`\u00a2#8<\u0081\\\u00e7\u00ef\r^\u008a\u0018\u0090\u00db4Q\u0004\u0098r\u00cbC\u00f6\u00a2\u0011\u0018\u00a8\u009cF\u0011T\u00b7,&\u00a6\u0099B\u0010>BS\u00fcM\u00e5\u0080\u0085\u00e3\u00b7t?$pf\u009b \u001ei\u00cf\u00a3,\u00c4;4\u00e4\u00baa\u009c\u009f\u0085S\u001b\u00c7\u0005\"\u00a5\u0099\u0004(W\u008d']U\u00a0cy\u008a \u00cdcM\u00f8D\u000eF<\u009ed\u00e5\u009e\u00ad\u0005\u00f0$@\u0087\u00e0\u0002\u0096\u001d\u008de*\r\u00ban\t\u00ca~\u00fc\u0018kn/o\u0019\u0014iM\u00bc\u00fd=\be\u0001\u00ea|\u00b9\u00ce\u00b1\u00a3\u00935\u00dd\u00eb8T\u00a1\u00b3\u00a4?t\u0080'\u0097I7\u0091\u00b8\u00db5\u00df_V2\u00cc6\u00cd\u00b8\u00d5%V\u007f\u00aa\u0096\u008d#\u00ea]\u00c5\u0015\u0097\u00e3C\u00c0\u00118\u00f8\u0004\u0088\u008do\u00b4\u001a\u0018\u00deor\u0093:\u0005\u00b8\u0010\u00fe\u0014\u00c3Iw\u001a`\u00fc\u0010;\n^\u0016oj6 \u00d7H\u00a4\u00902x\u00f1\u0098-\u00f0\b\u00c6t\u008dQI\u00eb\u00f7\u00b2\u00f5\u00b8\u000f\u001e\u00a3\u008e,\u00bc\u00ff9w?A \u00a2XD}\u00a9Td\u00e7H\u00947\\\u00a1\u00d1+\u00a0\u00ab\u0089c\u0015\u00e8\u0002\u0004v\u0011`\u00d5b^\u000fa\u00cd(\u00c8\u00e7\u00a2|\\\u0097/\u00b6\u00b7\u00e0\u0001S#\u00b8\u00df\u001a\u0087\u00f4\u00aa\u007f\u00a1\u00fa\u0081f\u0092sC)\u00f81\u00ec}\u0013\u000bG\u00bf\u0004\u0092\u00bb0 \u000eS\u00b0\u00b8\u0095\u007fM\u001bR\u0000\u00b7\u00e1Z\u0004\u00045\u008ee \u00c5VJ\u00c4_\u0004t^\u00e7\t7PA0\u008f\u008aH[\u0086]\u00c1\u00a1l\u0098E[\u009bo\u00da \u0095\u00d2\u00c3-\u00dc\u0092:\u00a3\u0007\u00b9\u00ab]1\u0095f\u000f\u0001Z\u008fm\u00a7\u00d6b\u00f0\u0090F\u00afx\u00ee\u008d\u00a8\u00e3\u0010)T\u00b6\u00b9\u00f9\u00baku\u00ef\u00ae\u00dd\u00ebkH?\u00d8(Y\u0090\u00bf\u00ef\u00b4\u00ebK\u0096S%M\u00a1\u008d\u0086\u008e\u0003B\u008a?/\u00a3\u0089c,\u00b9\u00b6<\u0084]@\u00a5\u000bS\t\u00fa#P\u0082\u0007j";
                            var22_6 = "\u0088*\u00a5\\s\u0007\u00fe8\u00058\u0080\u00bcc\u0002n1\u00b1P\u009a\u0091\u00e2\u00c40\u00a8wG[\u00dd\u00c9\u0006/WatermarkWidget\u00b4\u0097\u00f5\u00d8\u0006\u00c2\u009c\u00e5\u0010\u0014\u0013\u00c8\u00ce6\u0019\u0094\u00a9\u0083\u00e96\u00ff\u00d1\u00d6=}\u0010\u0001\u008fPk&\u0016!_\u001d\u00b6\u008eH\u0087\\\u001b\u0098(/\u00db\u00b0\r\u00a6p\u009bs\u00ee\u0093TNo\u001dW|\u0089\u00d4hS\u0098\u008bzNsO\u00f6h`\u00a2#8<\u0081\\\u00e7\u00ef\r^\u008a\u0018\u0090\u00db4Q\u0004\u0098r\u00cbC\u00f6\u00a2\u0011\u0018\u00a8\u009cF\u0011T\u00b7,&\u00a6\u0099B\u0010>BS\u00fcM\u00e5\u0080\u0085\u00e3\u00b7t?$pf\u009b \u001ei\u00cf\u00a3,\u00c4;4\u00e4\u00baa\u009c\u009f\u0085S\u001b\u00c7\u0005\"\u00a5\u0099\u0004(W\u008d']U\u00a0cy\u008a \u00cdcM\u00f8D\u000eF<\u009ed\u00e5\u009e\u00ad\u0005\u00f0$@\u0087\u00e0\u0002\u0096\u001d\u008de*\r\u00ban\t\u00ca~\u00fc\u0018kn/o\u0019\u0014iM\u00bc\u00fd=\be\u0001\u00ea|\u00b9\u00ce\u00b1\u00a3\u00935\u00dd\u00eb8T\u00a1\u00b3\u00a4?t\u0080'\u0097I7\u0091\u00b8\u00db5\u00df_V2\u00cc6\u00cd\u00b8\u00d5%V\u007f\u00aa\u0096\u008d#\u00ea]\u00c5\u0015\u0097\u00e3C\u00c0\u00118\u00f8\u0004\u0088\u008do\u00b4\u001a\u0018\u00deor\u0093:\u0005\u00b8\u0010\u00fe\u0014\u00c3Iw\u001a`\u00fc\u0010;\n^\u0016oj6 \u00d7H\u00a4\u00902x\u00f1\u0098-\u00f0\b\u00c6t\u008dQI\u00eb\u00f7\u00b2\u00f5\u00b8\u000f\u001e\u00a3\u008e,\u00bc\u00ff9w?A \u00a2XD}\u00a9Td\u00e7H\u00947\\\u00a1\u00d1+\u00a0\u00ab\u0089c\u0015\u00e8\u0002\u0004v\u0011`\u00d5b^\u000fa\u00cd(\u00c8\u00e7\u00a2|\\\u0097/\u00b6\u00b7\u00e0\u0001S#\u00b8\u00df\u001a\u0087\u00f4\u00aa\u007f\u00a1\u00fa\u0081f\u0092sC)\u00f81\u00ec}\u0013\u000bG\u00bf\u0004\u0092\u00bb0 \u000eS\u00b0\u00b8\u0095\u007fM\u001bR\u0000\u00b7\u00e1Z\u0004\u00045\u008ee \u00c5VJ\u00c4_\u0004t^\u00e7\t7PA0\u008f\u008aH[\u0086]\u00c1\u00a1l\u0098E[\u009bo\u00da \u0095\u00d2\u00c3-\u00dc\u0092:\u00a3\u0007\u00b9\u00ab]1\u0095f\u000f\u0001Z\u008fm\u00a7\u00d6b\u00f0\u0090F\u00afx\u00ee\u008d\u00a8\u00e3\u0010)T\u00b6\u00b9\u00f9\u00baku\u00ef\u00ae\u00dd\u00ebkH?\u00d8(Y\u0090\u00bf\u00ef\u00b4\u00ebK\u0096S%M\u00a1\u008d\u0086\u008e\u0003B\u008a?/\u00a3\u0089c,\u00b9\u00b6<\u0084]@\u00a5\u000bS\t\u00fa#P\u0082\u0007j".length();
                            var19_7 = 40;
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
                                var23_3[var21_4++] = ReflectionUtil28.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "X\u0088\u009duu0\"c\u009c\u00041\u0080\u001d\u00edx\u0083\u0010\u00ea\u00c9)b\u00b7$\u00dci\u00b2\u00fe\u001as\u00ae\u00db\u00fa\u00f7";
                                var22_6 = "X\u0088\u009duu0\"c\u009c\u00041\u0080\u001d\u00edx\u0083\u0010\u00ea\u00c9)b\u00b7$\u00dci\u00b2\u00fe\u001as\u00ae\u00db\u00fa\u00f7".length();
                                var19_7 = 16;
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
                                var23_3[var21_4++] = ReflectionUtil28.a(var24_9).intern();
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
                    ReflectionUtil28.e = var23_3;
                    ReflectionUtil28.f = new String[20];
                    ReflectionUtil28.n = new HashMap<K, V>(13);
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
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "\u00f5\u00b9'\u00d91\u009a\u00ed31\u000b\u00a1\u00d3#\u00f4D\u009a\u00f4\u00ff\u00b5l\u00b9-l%";
                    var10_15 = "\u00f5\u00b9'\u00d91\u009a\u00ed31\u000b\u00a1\u00d3#\u00f4D\u009a\u00f4\u00ff\u00b5l\u00b9-l%".length();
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
                        var9_14 = "\u001aN\u00a6\u00df\u00afJf&\u00fbAJ#\b?X\u00a0";
                        var10_15 = "\u001aN\u00a6\u00df\u00afJf&\u00fbAJ#\b?X\u00a0".length();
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
            ReflectionUtil28.j = var11_12;
            ReflectionUtil28.l = new Integer[5];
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
        var2_22 = -395375249862059586L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ReflectionUtil28.w = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7117;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil28", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            ReflectionUtil28.f[n11] = ReflectionUtil28.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil28.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x11FA;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil28", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil28.l[n11] = n12;
        }
        return l[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil28.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil28.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil28.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

