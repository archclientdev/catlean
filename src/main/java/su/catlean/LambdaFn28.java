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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.EntityUtil17;
import su.catlean.MovementEngine;
import su.catlean.Internal17;
import su.catlean.KeyCombiner;
import su.catlean.GuiMove;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Offhand;

public final class LambdaFn28
implements Internal17 {
    @NotNull
    public static final LambdaFn28 R;
    @NotNull
    private static Function0 j;
    @NotNull
    private static Function0 b;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private LambdaFn28() {
    }

    @NotNull
    public final Function0 y() {
        return j;
    }

    public final void p(long a10, @NotNull Function0 function0) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(function0, (String)((Object)LambdaFn28.a("q", (int)23473, (long)(0x4D19B1FB308798C8L ^ a10))));
        j = function0;
    }

    @NotNull
    public final Function0 d() {
        return b;
    }

    public final void d(long a10, @NotNull Function0 function0) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(function0, (String)((Object)LambdaFn28.a("q", (int)939, (long)(0xDFCDB20B1921D56L ^ a10))));
        b = function0;
    }

    @Override
    public void b(long l10) {
    }

    @Override
    public void r(long a10, @NotNull Rotation rotation) {
        long l10 = a10 ^ 0x3E14A44567CL;
        Intrinsics.checkNotNullParameter(rotation, (String)((Object)LambdaFn28.a("q", (int)11647, (long)(0x5E293EE5FD429AD1L ^ a10))));
        b.invoke();
        b = LambdaFn28::S;
        Offhand.t.S(1);
        MovementEngine.v.B(l10);
    }

    @Override
    public void v(int n10, int n11, int n12) {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void q(long var1Fixall) {
        block21: {
            block26: {
                block28: {
                    block27: {
                        block25: {
                            block24: {
                                block23: {
                                    block22: {
                                        block20: {
                                            EnumHolder135 = var1Fixall = LambdaFn28.a ^ var1Fixall;
                                            var3_2 = EnumHolder135 ^ 96777079567710L;
                                            Proxy = EnumHolder135 ^ 30091089867588L;
                                            var5_3 = (int)(Proxy >>> 48);
                                            var6_4 = (int)(Proxy << 16 >>> 48);
                                            var7_5 = (int)(Proxy << 32 >>> 32);
                                            ShaderManager = EnumHolder135 ^ 90816576033798L;
                                            var8_6 = (int)(ShaderManager >>> 48);
                                            var9_7 = (int)(ShaderManager << 16 >>> 48);
                                            var10_8 = (int)(ShaderManager << 32 >>> 32);
                                            var11_9 = EnumHolder135 ^ 76967741369903L;
                                            var13_10 = EnumHolder135 ^ 19298604387148L;
                                            var15_11 = ReflectionInterop.a("A", (long)-9121276066770661914L, (long)var1Fixall);
                                            try {
                                                try {
                                                    Internal36 = Aura.B.V(var11_9);
                                                    if (var15_11 == null) break block20;
                                                    if (Internal36 == false) break block21;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = this.u(var3_2);
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        var16_12 = Internal36;
                                        try {
                                            try {
                                                EnumHolder137 = var16_12;
                                                ReflectionUtil157 = var15_11;
                                                if (var1Fixall >= 0L) {
                                                    if (ReflectionUtil157 == null) break block22;
                                                    if (EnumHolder137 == -1 != 0) break block21;
                                                }
                                                ** GOTO lbl58
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = Mc.H((short)((short)var5_3), (short)((short)var6_4), (int)var7_5).currentScreen instanceof ShulkerBoxScreen;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            ReflectionUtil157 = var15_11;
lbl58:
                                            // WatermarkWidget sources

                                            if (var1Fixall >= 0L) {
                                                if (ReflectionUtil157 == null) break block23;
                                                if (EnumHolder137) break block24;
                                            }
                                            ** GOTO lbl76
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = Mc.H((short)((short)var5_3), (short)((short)var6_4), (int)var7_5).currentScreen instanceof GenericContainerScreen;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    ReflectionUtil157 = var15_11;
lbl76:
                                    // WatermarkWidget sources

                                    if (ReflectionUtil157 == null) break block25;
                                    if (EnumHolder137) break block24;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = true;
                                break block25;
                            }
                            EnumHolder137 = false;
                        }
                        var17_13 = EnumHolder137;
                        try {
                            try {
                                MovementEngine.v.q((char)var8_6, (short)var9_7, var10_8);
                                LambdaFn01.K(LambdaFn01.V, WatermarkWidget, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, C(), ()V)(), (int)LambdaFn28.b("v", (int)328, (long)(9106353116631320353L ^ var1Fixall)), var13_10, null);
                                v13 = var16_12;
                                if (var1Fixall < 0L) break block26;
                                v14 = LambdaFn28.b("v", (int)15329, (long)(8762731110148242828L ^ var1Fixall));
                                if (var15_11 == null) break block27;
                                if (v13 >= v14) break block28;
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                            v16 = var16_12;
                            v14 = LambdaFn28.b("v", (int)15061, (long)(5949324517740641471L ^ var1Fixall));
                        }
                        catch (NumberFormatException v17) {
                            throw new NumberFormatException();
                        }
                    }
                    v13 = v16 + v14;
                    break block26;
                }
                v13 = var16_12;
            }
            var18_14 = v13;
            LambdaFn28.j = var19_15 = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(int boolean ), ()Lkotlin/Unit;)((int)var18_14, (boolean)var17_13);
            LambdaFn28.b = var19_15;
        }
    }

    /*
     * Exception decompiling
     */
    public final int u(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [33[UNCONDITIONALDOLOOP]], but top level block is 34[WHILELOOP]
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

    public final void N() {
        j.invoke();
        j = LambdaFn28::B;
    }

    private static final Unit l() {
        return Unit.INSTANCE;
    }

    private static final Unit Z() {
        return Unit.INSTANCE;
    }

    private static final Unit S() {
        return Unit.INSTANCE;
    }

    private static final void C() {
        long l10 = a ^ 0x183BD620E69EL;
        long l11 = l10 ^ 0x4689026F0470L;
        MovementEngine.v.B(l11);
    }

    private static final Unit S(int n10, boolean bl2) {
        int n11;
        long l10;
        int n12;
        long l11;
        block4: {
            block5: {
                long l12 = l11 = a ^ 0x3A367E8C8AEEL;
                long l13 = l12 ^ 0x173E271B0F74L;
                long l14 = l12 ^ 0x305495C64546L;
                int n13 = (int)(l14 >>> 32);
                long l15 = l14 << 32 >>> 32;
                long l16 = l12 ^ 0x65078FC0E6F6L;
                n12 = (int)(l16 >>> 32);
                l10 = l16 << 32 >>> 32;
                GuiMove.t.A(true);
                String string = "r8rjlb";
                try {
                    try {
                        n11 = Mc.f((long)l13).currentScreenHandler.getCursorStack().isEmpty();
                        if (string == null) break block4;
                        if (n11 != 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignored_0 = 0x2BC18129F670E025L ^ l11;
                    long cfr_ignoredFixall = 0x2BF9C00A178933FBL ^ l11;
                    EntityUtil17.G(-999, 0, n13, null, false, 14, l15, null);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n11 = n10;
        }
        long cfr_ignored_2 = 0xACB98D729CFF6D4L ^ l11;
        EntityUtil17.K(n11, 40, SlotActionType.SWAP, bl2, n12, l10);
        GuiMove.t.A(false);
        long cfr_ignored_3 = 0x170D5814D056FFAAL ^ l11;
        Offhand.t.S(15);
        return Unit.INSTANCE;
    }

    private static final Unit B() {
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LambdaFn28.a = KeyCombiner.a(5939305745790731830L, 5687027767391502555L, MethodHandles.lookup().lookupClass()).a(130471491106495L);
                        LambdaFn28.e = new HashMap<K, V>(13);
                        var11 = LambdaFn28.a ^ 75840067724468L;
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
                        var20_3 = new String[18];
                        var18_4 = 0;
                        var17_5 = "9\u0015RZ}\u00db\u00107\u0005\u00e3\u0001\u0081b\u0019q\u001e3\\\u00f8W`_}\u00d4 O\u00d0\u009eL\u00cb\u00e9D\u00d9\u0013\u0095\"w\u00fbD_\u0004+w@\u00c5g\u0000\u000b>OBFSTR\u00a4)$\u009c\u00e7@\u0010x\u0016l44\u00ba\u009c\u008c\u00ca\u008bo\u00d9l\u0001I8\u0018\u00fc\u00f6n\u0091A$T\u0014\u0082\u00d8\u00e0Q7l\u00ebL\u00f0G-t\u00a3\u00c7\u00d7\u00b2\u0018\u00da\r\u0098\u00f1jJ\u00ab\u00be\u0086\u00dc$\u0091Q\u00b2\\\u0088J\f4\b\u00b2\u00a4B\u0015(\u00c6\u00d2\u00d9\u00cf\u0002\u009d]K\u00ea\u00e1\u00f29\u00ffm\u00b2\u00cc\u0095\u001ejy\u00b9t\u008bdi\u00e2\u0098\u00920\u0002*\u0096\u0088=\u0005\u000b]\u0019\u00b6_\u0018\u0093\u009de\u00b2\u0016\u00c0-\u0098\u00d6\u00ae\u00ff\u00d1\n\u00fb\u0006\u007feW\u00c89\u0092\u00f6\u00ac\u0018 {w\u0097/\u00ad\u00aa\u00b9\u000e\"#\u00a5.\u00d8,ueFp0 \u00ac2\u00cc\u00b9\u00fe\u009dD\n\u00f3\u00e0\u00c6e\u0010\u00ca\u00ee\u00e2\u001b\u0080\u00ee(%\u00aaDFFV\u00a7]\u00a6(d\u0098>\u0089R\u0011q\u0015\u0083]\u00a5\u0083\u0093\u0096U\u00a5\u0082\u00f3y\u00a0ZS\u00fa22\u0019Q6\t\u0004\u00eb\u009a\u0003\u00a0\u0084\u001fUD\u0004\u00a6\u0018\u00ee'\u0015 gt\u0013\u001d\u00d2$\u001a#--\u007fe\u00e7 M\u00a45\u00e4\u0011x\u0098MI\u00e1=\u0017\u00a5\u00a9l^\u009c\u00a6\u000b\u00a8\u00a6\u00f7\u0014f\u00c1\u00ab\u0013.\f\u00b4\u00c4c\u009f\n\u00bd(H%\u0003F\u00fe?\u00c5\u0096vW\u0093\u0089\u00f6')\u0003\u00ef\u00b7\u00d8\f\u00c3\u00fe\u00f8\u00da\u00ac\\\u00cd#5n\u00f1\u00c7wD\u0017J\u00aaz\u00faG\u00e2\u00e0\u00c0^\u00c8\u00ec\u00e9\u0014;\u00c3I\u00fd\u00b7_o\u00fb\u00d8H\u00b8\u00a8\u00ee\u00f9\u0087\u0099M\u00ce\u00db\u00a4c\u00d9y\r*\u00a7\u00e7Y\u00ad\u0095\u0003F8\u00c4FB\u00cd\u0093\u00e8M\u0098\u0098\u00e3\u0016\u00fc\u00f3\u00a8\u008e\u00fe\u008e\u00d8|\u0091\u00c9j}\u0089S\t\u001f\u0086\u00866p6\u001dD_\u00fa{6#\u00dc\u00c4\u00ff8\u0081\u00c1\AutoTrader>\t\u001a\u00b2\u00be9\u00d3\u0093;\u00bf\u00af\u009c)\u00f1\u008b\u00d0\u00b91\u00f3\u00b6\u000f\u0097\u00bbp\u008e\u00aa\u00ab\u00db\u00f5\u0004\u00c3P|\u0001D;\u00a1cs\u001fw\u00cb\r\u00ab\u00c8 \u00be/&\u00a92\u00fb\u0098\u0091\u00bc\u00f6]/\u0094\u0093\u0093\u00f9\u00c4m\u00f8\u00d4\u00bb\u00b5\u0018n\u00c9s\u00b6F\u00b3Xa\u00e6\u0081\u000f4\u0007\u00db\u001a\u00ab\u008d4T\u00e4\u00a7\u009f\u00e8\u0017\u008e\u009ew\u008f~\u00b1\u000b\u0012\u00f2\u00e3E\u0087\u0082fqx\u001ba\u008a\u00e0\u001b\u0018[\u001ee^ReFiller\u00c5\u00c0\u00a0\u00ad^\u00c2\u0081?\u0014\u00efy\u00d7u\u00f9\u00c7LX\u00f6\u00f9c\u009a\u00d0\u00be\u0087G\u00ed\u00d9\u00a1\u00deC\u00d4,\u0011\u00ec\u0007:\u00ee\u00e6\u00e4\u00ac]#vt(j\u00b4\u00c3\u00a0\u00fe$\u00e7Q+\u0088\u000fzo\u00b0g\u00ac\u00bf\u00a6q\u007f\u0014q\u00e6\u0095\u00d0\u0010JA\u00b0;\u00a5\u0088\u00e7\u008b\u00e2\u00c8\u008a\u0005\u0081 *S\u0082\u0089a\u00f59\u000b\u008a\u00d3\u0085\u0088U\u00e9e\u00c7*c\r\u00f5\u00be\u00ba\u0012\u0091\u00b5\u00e6\u00a8\u00d6\u00cf\u00b8f\u00c980C\u00b5\u00fa\u0083\u00fb\u0001\u000f\u00b0\fVh\u00b1c<1\f\u0084\u00f5\u0018\u000bM1\u00ff\u00ec\u00fa'\u00d3\u0002Ha\u0086/\u008a\u0093\u001e\u00b5\u00b3R\u0001\u00ef%\u00dcGT\u00c5\u001c\u00b2\u00d4\"?\u00f7\u00b2\u00129&";
                        var19_6 = "9\u0015RZ}\u00db\u00107\u0005\u00e3\u0001\u0081b\u0019q\u001e3\\\u00f8W`_}\u00d4 O\u00d0\u009eL\u00cb\u00e9D\u00d9\u0013\u0095\"w\u00fbD_\u0004+w@\u00c5g\u0000\u000b>OBFSTR\u00a4)$\u009c\u00e7@\u0010x\u0016l44\u00ba\u009c\u008c\u00ca\u008bo\u00d9l\u0001I8\u0018\u00fc\u00f6n\u0091A$T\u0014\u0082\u00d8\u00e0Q7l\u00ebL\u00f0G-t\u00a3\u00c7\u00d7\u00b2\u0018\u00da\r\u0098\u00f1jJ\u00ab\u00be\u0086\u00dc$\u0091Q\u00b2\\\u0088J\f4\b\u00b2\u00a4B\u0015(\u00c6\u00d2\u00d9\u00cf\u0002\u009d]K\u00ea\u00e1\u00f29\u00ffm\u00b2\u00cc\u0095\u001ejy\u00b9t\u008bdi\u00e2\u0098\u00920\u0002*\u0096\u0088=\u0005\u000b]\u0019\u00b6_\u0018\u0093\u009de\u00b2\u0016\u00c0-\u0098\u00d6\u00ae\u00ff\u00d1\n\u00fb\u0006\u007feW\u00c89\u0092\u00f6\u00ac\u0018 {w\u0097/\u00ad\u00aa\u00b9\u000e\"#\u00a5.\u00d8,ueFp0 \u00ac2\u00cc\u00b9\u00fe\u009dD\n\u00f3\u00e0\u00c6e\u0010\u00ca\u00ee\u00e2\u001b\u0080\u00ee(%\u00aaDFFV\u00a7]\u00a6(d\u0098>\u0089R\u0011q\u0015\u0083]\u00a5\u0083\u0093\u0096U\u00a5\u0082\u00f3y\u00a0ZS\u00fa22\u0019Q6\t\u0004\u00eb\u009a\u0003\u00a0\u0084\u001fUD\u0004\u00a6\u0018\u00ee'\u0015 gt\u0013\u001d\u00d2$\u001a#--\u007fe\u00e7 M\u00a45\u00e4\u0011x\u0098MI\u00e1=\u0017\u00a5\u00a9l^\u009c\u00a6\u000b\u00a8\u00a6\u00f7\u0014f\u00c1\u00ab\u0013.\f\u00b4\u00c4c\u009f\n\u00bd(H%\u0003F\u00fe?\u00c5\u0096vW\u0093\u0089\u00f6')\u0003\u00ef\u00b7\u00d8\f\u00c3\u00fe\u00f8\u00da\u00ac\\\u00cd#5n\u00f1\u00c7wD\u0017J\u00aaz\u00faG\u00e2\u00e0\u00c0^\u00c8\u00ec\u00e9\u0014;\u00c3I\u00fd\u00b7_o\u00fb\u00d8H\u00b8\u00a8\u00ee\u00f9\u0087\u0099M\u00ce\u00db\u00a4c\u00d9y\r*\u00a7\u00e7Y\u00ad\u0095\u0003F8\u00c4FB\u00cd\u0093\u00e8M\u0098\u0098\u00e3\u0016\u00fc\u00f3\u00a8\u008e\u00fe\u008e\u00d8|\u0091\u00c9j}\u0089S\t\u001f\u0086\u00866p6\u001dD_\u00fa{6#\u00dc\u00c4\u00ff8\u0081\u00c1\AutoTrader>\t\u001a\u00b2\u00be9\u00d3\u0093;\u00bf\u00af\u009c)\u00f1\u008b\u00d0\u00b91\u00f3\u00b6\u000f\u0097\u00bbp\u008e\u00aa\u00ab\u00db\u00f5\u0004\u00c3P|\u0001D;\u00a1cs\u001fw\u00cb\r\u00ab\u00c8 \u00be/&\u00a92\u00fb\u0098\u0091\u00bc\u00f6]/\u0094\u0093\u0093\u00f9\u00c4m\u00f8\u00d4\u00bb\u00b5\u0018n\u00c9s\u00b6F\u00b3Xa\u00e6\u0081\u000f4\u0007\u00db\u001a\u00ab\u008d4T\u00e4\u00a7\u009f\u00e8\u0017\u008e\u009ew\u008f~\u00b1\u000b\u0012\u00f2\u00e3E\u0087\u0082fqx\u001ba\u008a\u00e0\u001b\u0018[\u001ee^ReFiller\u00c5\u00c0\u00a0\u00ad^\u00c2\u0081?\u0014\u00efy\u00d7u\u00f9\u00c7LX\u00f6\u00f9c\u009a\u00d0\u00be\u0087G\u00ed\u00d9\u00a1\u00deC\u00d4,\u0011\u00ec\u0007:\u00ee\u00e6\u00e4\u00ac]#vt(j\u00b4\u00c3\u00a0\u00fe$\u00e7Q+\u0088\u000fzo\u00b0g\u00ac\u00bf\u00a6q\u007f\u0014q\u00e6\u0095\u00d0\u0010JA\u00b0;\u00a5\u0088\u00e7\u008b\u00e2\u00c8\u008a\u0005\u0081 *S\u0082\u0089a\u00f59\u000b\u008a\u00d3\u0085\u0088U\u00e9e\u00c7*c\r\u00f5\u00be\u00ba\u0012\u0091\u00b5\u00e6\u00a8\u00d6\u00cf\u00b8f\u00c980C\u00b5\u00fa\u0083\u00fb\u0001\u000f\u00b0\fVh\u00b1c<1\f\u0084\u00f5\u0018\u000bM1\u00ff\u00ec\u00fa'\u00d3\u0002Ha\u0086/\u008a\u0093\u001e\u00b5\u00b3R\u0001\u00ef%\u00dcGT\u00c5\u001c\u00b2\u00d4\"?\u00f7\u00b2\u00129&".length();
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
                            var20_3[var18_4++] = LambdaFn28.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0080e\u008a\u001d\u00e8$\u00f1c\u00fd\u00f1w\u00cf\u008f\u0017\u009c\u00b5\u00c2\u00e3n)%=!\u00ba(i\u0007\u00d2\u001dB\u00d9\u0099\u009e\u00de\u00cb\u00db\u00c4L\u00b0\u00dc\u00fd@\u00ae\u0018\u00cf\u00c5\u00c9RI\n\u009f\t\u00c0w\u00c8\u00fe\u0096P$\u00ef\u00ecHR\u00c7b";
                            var19_6 = "\u0080e\u008a\u001d\u00e8$\u00f1c\u00fd\u00f1w\u00cf\u008f\u0017\u009c\u00b5\u00c2\u00e3n)%=!\u00ba(i\u0007\u00d2\u001dB\u00d9\u0099\u009e\u00de\u00cb\u00db\u00c4L\u00b0\u00dc\u00fd@\u00ae\u0018\u00cf\u00c5\u00c9RI\n\u009f\t\u00c0w\u00c8\u00fe\u0096P$\u00ef\u00ecHR\u00c7b".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = LambdaFn28.a(var21_9).intern();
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
                LambdaFn28.c = var20_3;
                LambdaFn28.d = new String[18];
                LambdaFn28.h = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "Assistant\u00c9\u00ba\u0085\u0011\u00c8\u0099Y\fiV\u00f7\\\u00a3\u0005 p`y\u0085-]Q\u0096fr\u00c9\u00bb\u00c4\u00fa\u0083\u00aa\\\u00edL\u00fd\u00c5\u00f6\u00f1\u00be\u00ce=r\u00f5\u0010d\u00ef\u00f6\u00fc\u0084\u00b9\"]\u00b9\u0003:+d\u00cdx\u00a0\u0088\u00a8";
                var5_15 = "Assistant\u00c9\u00ba\u0085\u0011\u00c8\u0099Y\fiV\u00f7\\\u00a3\u0005 p`y\u0085-]Q\u0096fr\u00c9\u00bb\u00c4\u00fa\u0083\u00aa\\\u00edL\u00fd\u00c5\u00f6\u00f1\u00be\u00ce=r\u00f5\u0010d\u00ef\u00f6\u00fc\u0084\u00b9\"]\u00b9\u0003:+d\u00cdx\u00a0\u0088\u00a8".length();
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
                    var4_14 = "\u00a8\u00e3\u000e\u00bf\u00e1\u000e\u0018?\u00f3t\"\u00a1T\u00f4\u00cdf";
                    var5_15 = "\u00a8\u00e3\u000e\u00bf\u00e1\u000e\u0018?\u00f3t\"\u00a1T\u00f4\u00cdf".length();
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
        LambdaFn28.f = var6_12;
        LambdaFn28.g = new Integer[10];
        LambdaFn28.R = new LambdaFn28();
        LambdaFn28.j = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, l(), ()Lkotlin/Unit;)();
        LambdaFn28.b = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Z(), ()Lkotlin/Unit;)();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4A2;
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
                throw new RuntimeException("su/catlean/LambdaFn28", exception);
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
            LambdaFn28.d[n11] = LambdaFn28.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn28.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x47F6;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/LambdaFn28", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn28.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn28.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn28.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn28.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

