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
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder10;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class BowAimbot
extends ModuleBase {
    @NotNull
    public static final BowAimbot N;
    static final KProperty[] S;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final LambdaFn29 s;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final BooleanSetting g;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private BowAimbot(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x9D42A30E413L;
        long cfr_ignored_0 = 0x49A8E64F507B3643L ^ l10;
        super(l11, "bow-aimbot", CategoryRegistry.Q(), null, 4, null);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xF1711A3970CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, S[0], (short)n11, n12);
    }

    private final void F(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6F664A58F491L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        U.P(this, n10, S[0], (short)n11, bl2, (short)n12);
    }

    private final b d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x17FB4F14CBDFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (b)((Object)n.k((short)n10, this, S[1], (short)n11, n12));
    }

    private final void z(byte by2, b b10, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x15CEC612244AL;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        n.P(this, n12, S[1], (short)n13, (Object)b10, (short)n14);
    }

    private final int R(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x72A723FE9263L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, S[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final void F(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x65ED85B933E8L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        s.P(this, n11, S[WatermarkWidget], (short)n12, n10, (short)n13);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4FC864FDE122L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final void D(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4B690F9758F0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        d.P(this, n10, S[3], (short)n11, bl2, (short)n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x43617FBA43C7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, S[4], (short)n11, n12);
    }

    private final void z(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1FF855325A5DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        g.P(this, n10, S[4], (short)n11, bl2, (short)n12);
    }

    @Flow
    private final void u(SendPacket sendPacket) {
        System.out.println((Object)sendPacket.getPacket().getClass().getSimpleName());
    }

    @Flow
    private final void h(ReceivePacket receivePacket) {
        System.out.println((Object)receivePacket.getPacket().getClass().getSimpleName());
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void v(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 3[SWITCH]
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
    public final void j(@NotNull Item item, float yaw, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [57[DOLOOP]], but top level block is 59[WHILELOOP]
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

    private static final boolean V() {
        boolean bl2;
        long l10 = b ^ 0x709B4E168BC0L;
        long l11 = l10 ^ 0x55902C34B2C2L;
        try {
            bl2 = N.d(l11) == su.catlean.EnumHolder10.CUSTOM;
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
                        BowAimbot.b = KeyCombiner.a(3829942328441003905L, 3403134353403018515L, MethodHandles.lookup().lookupClass()).a(239986754921028L);
                        EnumHolder135 = var20 = BowAimbot.b ^ 90936434578466L;
                        var22Fixall = EnumHolder135 ^ 134217829631772L;
                        var24_2 = EnumHolder135 ^ 122424197287465L;
                        var26_3 = EnumHolder135 ^ 15115262798669L;
                        var28_4 = EnumHolder135 ^ 102713660361178L;
                        BowAimbot.f = new HashMap<K, V>(13);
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
                        var18_7 = new String[22];
                        var16_8 = 0;
                        var15_9 = ":.\u00d5\u001e\u00fa\u000fw`*\f\u008d\u00b7 \u0016\u00ef+\u00f4*\u00ef`D\u000eq\u0089zd\u00b3\u00c3\u00fb\u0089(\u00b5 -L\n\u00e6\"\u00a7X\u0080aTI\u0084\u00f8\u00b8\u00a1%\b#\u0017\u001f\u00b6\u008f\u0018\u001d\u00c5Bd\u0001eF\u00de[\u0018\u00d2\u0086\u0080%\u00a8T\u001c\u00caD\u00c5\u00e4\"\u00f4By\u00cc\u00b2\u009a>\u0004\u0083\u008f\u00fa\u00c0 ![\u00d1\u00da\u00dc\u00a6\u009c:\u0096\u00e7>E\u008fd\u00cb-\OBFSTR\u0089V\u009d`/A\u00c8\u00d1\u00cf\u00a5\u0081\u00f9\u00da\u00f4 \u0082\u0091\u00de\u00e5!i^bR\u00f3\u00fc\u00f6\u00e1\"\u00ea\u00e9\u00c8\u00e0\u00b4\u0019vb\u0013\u00a4r\u00feD\u0093\u00db\u0094up\u0010\u00c0J&\u00f2{\u00f6\u00ac\u00c8\u00aa\u008b\u00a2o\u00dc\u00ab\u00ef\u00df\u00184\u0087$\u00f7\u008a,\u00b0\u0016Q\\\u00eb\u0019\u00c0?*\u007f\u00d2j\u00eb?\u008b\u001a\u0012\u0093\u0010\u00b6\u009d\u00dfDv\u00ac\u00aaN\u001d\u0082#\rK\"\u00d4\u00ea(\u009b+A\u00b9\u00e7V\u000b\u0000\u0091\"\u0010y\u00a5\u00c5\u009b\u0098ja-py]s\u00ee<,\u00ee\u00d1q%\u00acQo\u00d4\u00a7\u00ee\u009c\u0082.\u00d1\u0010r\u00aa<\u0082z\u00e7;\u00a6\u008b't\u00e7\u0013\u00f2\u00a5E A\u00f7,\u0085\u0087\u00db\u00d7:\u00bb\u008d\u00e8\u00f5\u0015\u0082\u001e\u00b8\u00f4\u00b9bE\u0005\u00f9'eQ\u00b5x\u00fd\u00dax\u00a4\u0088 ]\u00ce\u0097\u00c7K'1w^!\u0000\u00f7\u00bb\u0016m\u0088^\u0000$?\u00d1\u00aco\u0087!A\u008e\u0088\u001d\u00a7\u00c6\u00f4 8\u00f7\u0005\u0083\u00ca\u0091\u00cbr\u009b\u00a5\u008d\u00ccK\u009a\u00a2\bD\u008a\u00b7\u00a3qG!;\u00df\u0016\u00f7V\u00c6mn\u00b4\u0010\u00fd\u0087\u00bb\u001cY\u00a5\u000f}\u008d\u00cb\u0017\u0086-\u00d8\u00e3M09\u00bc|S\u009a\u00fdy\u00b0=\u00a8\tbM2\u00d2-\u00ce\u00a1\u00c5:\u001f\f~\u0000\u000b\u00af\u008f{\u001a\u00bd\u00b0\u00dd\u00b6-f\u00ba/\u00f5\u00b1\u000f\u009e\u00bf\u00fe\u000b36\u00ec\u00a9\u00181\u00f1\u00da\u00fb\u00b0X\u001b^\u0013\u00e4\u00f7.\u00f8\u00f5bEU\u008d\u00bf\u00ce\u00fa!\u00b9\u0005(\u0086\u008f\b\u00e0B\u00daI\u001fA\u0094\u0006\u00d0\u00ef\u0019\u00e2\u00a1\u00144\u0085\u0003\u00df\n\u00a1\u00f9\u0099\u00ab\u00bc\\\u00c3\u00e8\u0088jD;\u00dbdl\"B\u00c6(\u00e4\u00c3\u00d1)re\u00a9^\u00eam\u0010\u0004\u0084\u0088\u001f9\u00be\u00adV\u009a\u008f\u00fa\u00c46\u00d6\b~\\t\u00c7\u00b3\u008a\nkE\u0003EK\u00cdK\u00105P{L\u00a6\u00ed\u00d8\u0006\u00828\u00e2\u0084A\u0082\u00a2\u00a1 \u0019^\u0007\u00a7RL\u0098f\u00e6bkT3\u00c2o\u0082\u00d0e\u00d5\u0097\u00ddZ\u00d8\u00a9\u00fd\u00dd\u00faY\u0082\u0090w\u00cb";
                        var17_10 = ":.\u00d5\u001e\u00fa\u000fw`*\f\u008d\u00b7 \u0016\u00ef+\u00f4*\u00ef`D\u000eq\u0089zd\u00b3\u00c3\u00fb\u0089(\u00b5 -L\n\u00e6\"\u00a7X\u0080aTI\u0084\u00f8\u00b8\u00a1%\b#\u0017\u001f\u00b6\u008f\u0018\u001d\u00c5Bd\u0001eF\u00de[\u0018\u00d2\u0086\u0080%\u00a8T\u001c\u00caD\u00c5\u00e4\"\u00f4By\u00cc\u00b2\u009a>\u0004\u0083\u008f\u00fa\u00c0 ![\u00d1\u00da\u00dc\u00a6\u009c:\u0096\u00e7>E\u008fd\u00cb-\OBFSTR\u0089V\u009d`/A\u00c8\u00d1\u00cf\u00a5\u0081\u00f9\u00da\u00f4 \u0082\u0091\u00de\u00e5!i^bR\u00f3\u00fc\u00f6\u00e1\"\u00ea\u00e9\u00c8\u00e0\u00b4\u0019vb\u0013\u00a4r\u00feD\u0093\u00db\u0094up\u0010\u00c0J&\u00f2{\u00f6\u00ac\u00c8\u00aa\u008b\u00a2o\u00dc\u00ab\u00ef\u00df\u00184\u0087$\u00f7\u008a,\u00b0\u0016Q\\\u00eb\u0019\u00c0?*\u007f\u00d2j\u00eb?\u008b\u001a\u0012\u0093\u0010\u00b6\u009d\u00dfDv\u00ac\u00aaN\u001d\u0082#\rK\"\u00d4\u00ea(\u009b+A\u00b9\u00e7V\u000b\u0000\u0091\"\u0010y\u00a5\u00c5\u009b\u0098ja-py]s\u00ee<,\u00ee\u00d1q%\u00acQo\u00d4\u00a7\u00ee\u009c\u0082.\u00d1\u0010r\u00aa<\u0082z\u00e7;\u00a6\u008b't\u00e7\u0013\u00f2\u00a5E A\u00f7,\u0085\u0087\u00db\u00d7:\u00bb\u008d\u00e8\u00f5\u0015\u0082\u001e\u00b8\u00f4\u00b9bE\u0005\u00f9'eQ\u00b5x\u00fd\u00dax\u00a4\u0088 ]\u00ce\u0097\u00c7K'1w^!\u0000\u00f7\u00bb\u0016m\u0088^\u0000$?\u00d1\u00aco\u0087!A\u008e\u0088\u001d\u00a7\u00c6\u00f4 8\u00f7\u0005\u0083\u00ca\u0091\u00cbr\u009b\u00a5\u008d\u00ccK\u009a\u00a2\bD\u008a\u00b7\u00a3qG!;\u00df\u0016\u00f7V\u00c6mn\u00b4\u0010\u00fd\u0087\u00bb\u001cY\u00a5\u000f}\u008d\u00cb\u0017\u0086-\u00d8\u00e3M09\u00bc|S\u009a\u00fdy\u00b0=\u00a8\tbM2\u00d2-\u00ce\u00a1\u00c5:\u001f\f~\u0000\u000b\u00af\u008f{\u001a\u00bd\u00b0\u00dd\u00b6-f\u00ba/\u00f5\u00b1\u000f\u009e\u00bf\u00fe\u000b36\u00ec\u00a9\u00181\u00f1\u00da\u00fb\u00b0X\u001b^\u0013\u00e4\u00f7.\u00f8\u00f5bEU\u008d\u00bf\u00ce\u00fa!\u00b9\u0005(\u0086\u008f\b\u00e0B\u00daI\u001fA\u0094\u0006\u00d0\u00ef\u0019\u00e2\u00a1\u00144\u0085\u0003\u00df\n\u00a1\u00f9\u0099\u00ab\u00bc\\\u00c3\u00e8\u0088jD;\u00dbdl\"B\u00c6(\u00e4\u00c3\u00d1)re\u00a9^\u00eam\u0010\u0004\u0084\u0088\u001f9\u00be\u00adV\u009a\u008f\u00fa\u00c46\u00d6\b~\\t\u00c7\u00b3\u008a\nkE\u0003EK\u00cdK\u00105P{L\u00a6\u00ed\u00d8\u0006\u00828\u00e2\u0084A\u0082\u00a2\u00a1 \u0019^\u0007\u00a7RL\u0098f\u00e6bkT3\u00c2o\u0082\u00d0e\u00d5\u0097\u00ddZ\u00d8\u00a9\u00fd\u00dd\u00faY\u0082\u0090w\u00cb".length();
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
                            var18_7[var16_8++] = BowAimbot.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "`u\u00a2\u008dC\u00fa\u00cd\u000e\u00d7j\u00ef\u0001>\u0010\u00cf%\u0097\u00a4!\u00bc\u00f6\u0084\u0004\f,\u008f\u0015\u00ec&\u00cf\u0003\u00a2\u00b2\u00ba\u00f9\u009a\u0010^:\u00ef0z\u0004\u0091\u00e5\u00d4`\u00a9\u009a1\u00e4U\u0091\u008f)6\u00b1\n\u0091x.)\u0090\u00e89TJ\u00fd\u00aa\r\u00d2\u00a4\u00cf\u00fa\u009d\\\u00ed\u00f1\u00bfP\u00f5-\u007fq\u00e71\u0017\u001c\u00f2";
                            var17_10 = "`u\u00a2\u008dC\u00fa\u00cd\u000e\u00d7j\u00ef\u0001>\u0010\u00cf%\u0097\u00a4!\u00bc\u00f6\u0084\u0004\f,\u008f\u0015\u00ec&\u00cf\u0003\u00a2\u00b2\u00ba\u00f9\u009a\u0010^:\u00ef0z\u0004\u0091\u00e5\u00d4`\u00a9\u009a1\u00e4U\u0091\u008f)6\u00b1\n\u0091x.)\u0090\u00e89TJ\u00fd\u00aa\r\u00d2\u00a4\u00cf\u00fa\u009d\\\u00ed\u00f1\u00bfP\u00f5-\u007fq\u00e71\u0017\u001c\u00f2".length();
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
                            var18_7[var16_8++] = BowAimbot.b(var19_13).intern();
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
                BowAimbot.c = var18_7;
                BowAimbot.e = new String[22];
                BowAimbot.l = new HashMap<K, V>(13);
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
                var6_16 = new long[6];
                var3_17 = 0;
                var4_18 = "\u0084\u00cfZU\u00af\u00fa\u00d79ZN}\u00c6+|\u0084b\u000beC\u0088\u00cb\u008ca\"\u00e9\u000fJ!\u00f2~f\u00ea";
                var5_19 = "\u0084\u00cfZU\u00af\u00fa\u00d79ZN}\u00c6+|\u0084b\u000beC\u0088\u00cb\u008ca\"\u00e9\u000fJ!\u00f2~f\u00ea".length();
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
                    var4_18 = "\u000b\u0096\u0089\u0001\u001bd\u00b3RyU\u00dd\u0016\u00f7\u0094\u00ef\u00d4";
                    var5_19 = "\u000b\u0096\u0089\u0001\u001bd\u00b3RyU\u00dd\u0016\u00f7\u0094\u00ef\u00d4".length();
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
        BowAimbot.i = var6_16;
        BowAimbot.k = new Integer[6];
        var30_24 = new KProperty[5];
        8081301546447134286L ^ var20;
        6856834150557747740L ^ var20;
        var30_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowAimbot.class, "silent", "getSilent()Z", 0));
        8098079387951148077L ^ var20;
        2381223941603864486L ^ var20;
        var30_24[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowAimbot.class, "predict", "getPredict()Lsu/catlean/EnumHolder10;", 0));
        3344362380481476572L ^ var20;
        739317198319748337L ^ var20;
        var30_24[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowAimbot.class, "predictTicks", "getPredictTicks()I", 0));
        281343679791985721L ^ var20;
        1488580197643234633L ^ var20;
        var30_24[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowAimbot.class, "ignoreNaked", "getIgnoreNaked()Z", 0));
        7300400877730218127L ^ var20;
        7403714848630817062L ^ var20;
        var30_24[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowAimbot.class, "ignoreCreative", "getIgnoreCreative()Z", 0));
        BowAimbot.S = var30_24;
        BowAimbot.N = new BowAimbot(var26_3);
        3223391115139493536L ^ var20;
        1823187106552809237L ^ var20;
        BowAimbot.U = SettingFactory.R(BowAimbot.N, "silent", true, null, null, 12, var28_4, null);
        1199995939362881571L ^ var20;
        5089160652503522034L ^ var20;
        BowAimbot.n = SettingFactory.M((ModuleApi)BowAimbot.N, "predict", su.catlean.EnumHolder10.SMART, null, null, 12, null, var24_2);
        7049422867045056218L ^ var20;
        1413991184669260833L ^ var20;
        7393028368022281156L ^ var20;
        BowAimbot.s = SettingFactory.o(BowAimbot.N, "predict-ticks", 1, new IntRange(1, 20), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 8, null);
        6433160773115976238L ^ var20;
        5089160652503522034L ^ var20;
        BowAimbot.d = SettingFactory.R(BowAimbot.N, "ignore-naked", true, null, null, 12, var28_4, null);
        6104272777451784845L ^ var20;
        5089160652503522034L ^ var20;
        BowAimbot.g = SettingFactory.R(BowAimbot.N, "ignore-creative", true, null, null, 12, var28_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x27C9;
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
                throw new RuntimeException("su/catlean/BowAimbot", exception);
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
            BowAimbot.e[n11] = BowAimbot.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BowAimbot.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BowAimbot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x42F2;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BowAimbot", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BowAimbot.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BowAimbot.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BowAimbot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BowAimbot.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BowAimbot.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

