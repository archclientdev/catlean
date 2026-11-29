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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.FileUtil;
import su.catlean.ClickGuiScreen;
import su.catlean.InventorySnapshot;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.InventoryManager;
import su.catlean.LambdaFn35;
import su.catlean.PanelTab;

public final class LambdaFn45
extends PanelTab {
    @NotNull
    private final List o;
    @NotNull
    private final Function1 K;
    @NotNull
    private final Function1 N;
    @Nullable
    private String h;
    private boolean V;
    @NotNull
    private String U;
    private boolean q;
    private boolean n;
    private static final long a;
    private static final String[] c;
    private static final String[] f;
    private static final Map i;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map p;
    private static final long r;

    public LambdaFn45(short a10, @NotNull List list, int a11, @NotNull Function1 clickAction, char a12, @NotNull Function1 clickRemoveAction) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x1B47CD927540L;
        Intrinsics.checkNotNullParameter(list, (String)((Object)LambdaFn45.b("e", (int)11777, (long)(0x34FB454C0110834CL ^ l10))));
        Intrinsics.checkNotNullParameter(clickAction, (String)((Object)LambdaFn45.b("e", (int)32430, (long)(0x129426FF753153E9L ^ l10))));
        Intrinsics.checkNotNullParameter(clickRemoveAction, (String)((Object)LambdaFn45.b("e", (int)16700, (long)(0x40801BFCD568EC7AL ^ l10))));
        super(l11);
        this.o = list;
        this.K = clickAction;
        this.N = clickRemoveAction;
        this.U = "";
    }

    @NotNull
    public final List L() {
        return this.o;
    }

    @NotNull
    public final Function1 B() {
        return this.K;
    }

    @NotNull
    public final Function1 X() {
        return this.N;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void X(@NotNull DrawContext context, int mouseX, int mouseY, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [96[UNCONDITIONALDOLOOP]], but top level block is 97[WHILELOOP]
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
     * Unable AutoArmor fully structure code
     */
    @Override
    public void p(int a, char a, int mouseX, short a, int mouseY, int mouseButton) {
        block51: {
            block52: {
                block53: {
                    block49: {
                        block48: {
                            block50: {
                                block47: {
                                    block45: {
                                        block44: {
                                            block46: {
                                                block43: {
                                                    block54: {
                                                        block42: {
                                                            block39: {
                                                                block41: {
                                                                    block40: {
                                                                        EnumHolder135 = var7_7 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                                                        var9_8 = EnumHolder135 ^ 87421305301244L;
                                                                        Proxy = EnumHolder135 ^ 100409122398813L;
                                                                        var11_9 = (int)(Proxy >>> 48);
                                                                        var12_10 = (int)(Proxy << 16 >>> 48);
                                                                        var13_11 = (int)(Proxy << 32 >>> 32);
                                                                        ShaderManager = EnumHolder135 ^ 0L;
                                                                        var14_12 = (int)(ShaderManager >>> 32);
                                                                        var15_13 = (int)(ShaderManager << 32 >>> 48);
                                                                        var16_14 = (int)(ShaderManager << 48 >>> 48);
                                                                        var18_15 = (float)Mc.H((short)var11_9, (short)var12_10, var13_11).getWindow().getScaledWidth() / WatermarkWidget.0f - this.M() / WatermarkWidget.0f;
                                                                        var17_16 = ReflectionInterop.a("A", (long)-3324915033232387106L, (long)var7_7);
                                                                        var19_17 = (float)Mc.H((short)var11_9, (short)var12_10, var13_11).getWindow().getScaledHeight() / WatermarkWidget.0f - this.G() / WatermarkWidget.0f - 50.0f;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        Internal36 = this.n;
                                                                                        if (var17_16 != null) break block39;
                                                                                        if (!Internal36) break block40;
                                                                                    }
                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    EnumHolder136 = this;
                                                                                    EnumHolder137 = var17_16;
                                                                                    if (a <= 0) {
                                                                                        if (EnumHolder137 != null) break block41;
                                                                                    }
                                                                                    ** GOTO lbl59
                                                                                }
                                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (EnumHolder136.h == null) break block40;
                                                                            }
                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ItemUtil10 = this.h;
                                                                            Intrinsics.checkNotNull(ItemUtil10);
                                                                            this.N.invoke(ItemUtil10);
                                                                            return;
                                                                        }
                                                                        catch (NumberFormatException v10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    EnumHolder136 = this;
                                                                }
                                                                try {
                                                                    EnumHolder137 = var17_16;
lbl59:
                                                                    // WatermarkWidget sources

                                                                    if (EnumHolder137 != null) break block42;
                                                                    Internal36 = EnumHolder136.q;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            if (!Internal36) break block54;
                                                            EnumHolder136 = this;
                                                        }
                                                        EnumHolder136.q(var9_8);
                                                    }
                                                    var20_18 = var19_17 + 28.0f;
                                                    var21_19 = var19_17 + 48.0f;
                                                    var22_20 = mouseY;
                                                    try {
                                                        try {
                                                            v12 = var20_18 == var22_20 ? 0 : (var20_18 < var22_20 ? -1 : 1);
                                                            v13 = var17_16;
                                                            if (a <= 0) {
                                                                if (v13 != null) break block43;
                                                                if (v12 > 0) break block44;
                                                            }
                                                            ** GOTO lbl98
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v12 = var22_20 == var21_19 ? 0 : (var22_20 < var21_19 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v13 = var17_16;
lbl98:
                                                        // WatermarkWidget sources

                                                        if (v13 != null) break block45;
                                                        if (v12 > 0) break block46;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v12 = (float)true;
                                                    break block45;
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v12 = (float)false;
                                            break block45;
                                        }
                                        v12 = (float)false;
                                    }
                                    if (v12 == false) break block51;
                                    var20_18 = var18_15 + 4.0f;
                                    var21_19 = var18_15 + this.M() - 33.0f;
                                    var22_20 = mouseX;
                                    try {
                                        try {
                                            v18 = var20_18 == var22_20 ? 0 : (var20_18 < var22_20 ? -1 : 1);
                                            v19 = var17_16;
                                            if (a >= 0) {
                                                if (v19 != null) break block47;
                                                if (v18 > 0) break block48;
                                            }
                                            ** GOTO lbl144
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                        v18 = var22_20 == var21_19 ? 0 : (var22_20 < var21_19 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v19 = var17_16;
lbl144:
                                        // WatermarkWidget sources

                                        if (v19 != null) break block49;
                                        if (v18 > 0) break block50;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    v18 = (float)true;
                                    break block49;
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                            }
                            v18 = (float)false;
                            break block49;
                        }
                        v18 = (float)false;
                    }
                    try {
                        try {
                            if (v18 == false) break block51;
                            v24 = this;
                            v25 = this.V;
                            if (var17_16 != null) break block52;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                        if (v25) break block53;
                    }
                    catch (NumberFormatException v27) {
                        throw new NumberFormatException();
                    }
                    v25 = true;
                    break block52;
                }
                v25 = false;
            }
            v24.V = v25;
        }
        v28 = this.h;
        if (v28 != null) {
            var22_21 = v28;
            var23_22 = false;
            v29 = this.h;
            Intrinsics.checkNotNull(v29);
            this.K.invoke(v29);
        }
        super.p(var14_12, (char)var15_13, mouseX, (short)var16_14, mouseY, mouseButton);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void P(int key, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[TRYBLOCK]], but top level block is 6[SWITCH]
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

    private final void q(long l10) {
        block12: {
            boolean bl2;
            CallSite callSite;
            long l11;
            long l12;
            long l13;
            long l14;
            block10: {
                block11: {
                    long l15 = l10 = a ^ l10;
                    l14 = l15 ^ 0x70301D8505AL;
                    l13 = l15 ^ 0x59A1711FFD4FL;
                    l12 = l15 ^ 0x203468920E49L;
                    l11 = l15 ^ 0xC9DFE1E42CBL;
                    callSite = ReflectionInterop.a("A", (long)-5615445851413041132L, (long)l10);
                    try {
                        bl2 = StringsKt.isBlank(this.U);
                        if (callSite != null) break block10;
                        if (bl2) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block10;
                }
                bl2 = false;
            }
            if (bl2) {
                Object object = FileUtil.S.T().L(l14);
                boolean bl3 = false;
                Iterable iterable = object;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object, (int)LambdaFn45.c("p", (int)31753, (long)(0x71AD60D32522AB05L ^ l10))));
                boolean bl4 = false;
                block4: for (Object t10 : iterable) {
                    InventorySnapshot f62 = (InventorySnapshot)t10;
                    Collection collectioPhaseWidget = collection;
                    boolean bl5 = false;
                    try {
                        collectioPhaseWidget.add(f62.h());
                        do {
                            CallSite callSite2 = callSite;
                            if (l10 >= 0L) {
                                if (callSite2 != null) break block12;
                                callSite2 = callSite;
                            }
                            if (callSite2 == null) continue block4;
                        } while (l10 <= 0L);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (!((List)collection).contains(this.U)) {
                    object = InventoryManager.M.J(this.U, l12);
                    FileUtil.S.T().L(l14).add(object);
                    FileUtil.S.T().d(l11, (InventorySnapshot)object);
                    this.U = "";
                    this.V = false;
                    this.g(true);
                    ClickGuiScreen.D.I(new LambdaFn35(l13));
                }
            }
        }
    }

    @Override
    public void B(char c10, int a10, int a11) {
        block9: {
            LambdaFn45 zz2;
            block10: {
                int n10;
                long l10;
                block8: {
                    l10 = (long)a10 << 32 | (long)a11 << 32 >>> 32;
                    CallSite callSite = ReflectionInterop.a("A", (long)-7791279043051875878L, (long)l10);
                    try {
                        try {
                            try {
                                n10 = this.V;
                                if (callSite != null) break block8;
                                if (n10 == 0) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            zz2 = this;
                            if (callSite != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = zz2.U.length();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n10 >= LambdaFn45.c("p", (int)18065, (long)(0x41EA50124DA8305CL ^ l10))) break block9;
                    this.U = this.U + c10;
                    zz2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            zz2.P(0.0f);
        }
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
                            LambdaFn45.a = KeyCombiner.a(-94139550180000901L, 5793848324949480512L, MethodHandles.lookup().lookupClass()).a(48312089079503L);
                            LambdaFn45.i = new HashMap<K, V>(13);
                            var16 = LambdaFn45.a ^ 92976890075988L;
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
                            var25_3 = new String[14];
                            var23_4 = 0;
                            var22_5 = "\u00a5\u0003\u0092\u00db\u00ceP|\u00a0Mp\u00f8\u00c0\u00a1\u0096\u00c1\u00ceW\u00b4U{\u00fc\u0099\u00e7\u00b7\u0007'\u00ab\u00a3\u0007\u00cf\u00adS Lj\u00e0\u000e}e\u0090\u00d2\"\u0016!.\\\u00caCW\u0014<\u00c6\u00941\u00a2\u00a5\u00c9@UZ\u00ecj\u00bcw: G\u00cf\u00c4(\u00bf\u0010\u00b8\u00b1\u00e3g\u001e\u008d\u00e6/Q\u00cb,\u00c2\nnj\u00eb\u0010\u00a8\u00c1{^\u00876\u00ebXy \b\\\u001f\u0000\u000b\u008e\u0094*\u00ac}\u00da\u00e2\u0095\u009e]\u00975\u00feA.\u00d1\u00a5\u00a5\u00e3\u00ca\u00f1w^k\u0091i\u00ce\u0010z\u00b5\u008e7\u00e6\u0087\u001d\u00e3[\u00ac\u0019?\u00f9\u00f1O\u000e\u0018oD\u00ff2\u00d1\u0081\u0006\u0098h\u00f6\u00ef\u00cb{\u0080lK\u00d0\u0097\u0015\u0013b\u0004\u00c7\u00f9 \u0098\u008fX\u0000W\f\u00a1j:\u0092\u009f0r\u0099Js\u00bc\u00c5\u008a\u0092N\u008aZ\u0098lU\u0001A4\u00bb\u008b\u00f0(\u00eeK\u00eeX\u0085\u00b6l\u00f2\u00e9\u00ae\u00a6\u0016\u0097\"v\u00e2,\u00a8\u00cd\u00f4\\<\u00b0\u00ff\u00c0\u00ee\u0001=]cT3\u00a4\u00fc\"\u001d\rdf\u0092\u0018Yv\u009bb/\u00f2p\u00dd,\u00eb\u00d9Ry\u00a6\u00ca\u00d0\u00de/|\u00e9\u0002\u00f2\u00c0\n\u0010\b\u0086}\u00c6\u00af\u00b0\u00e0\u00c2=m\u00b9\u0014\u00b2\u00f6\u00ca\u00a6\u0010^B\u00db\u008b\u0005\u00c8(\u00c2\u00b6\u008d\u00ae\u00ffd:\u00d1T\u0010\u0005\u0099\u0003\u00a3K\u00f12\u0010\u00f2>\Offhand\u007f8\u00fbI";
                            var24_6 = "\u00a5\u0003\u0092\u00db\u00ceP|\u00a0Mp\u00f8\u00c0\u00a1\u0096\u00c1\u00ceW\u00b4U{\u00fc\u0099\u00e7\u00b7\u0007'\u00ab\u00a3\u0007\u00cf\u00adS Lj\u00e0\u000e}e\u0090\u00d2\"\u0016!.\\\u00caCW\u0014<\u00c6\u00941\u00a2\u00a5\u00c9@UZ\u00ecj\u00bcw: G\u00cf\u00c4(\u00bf\u0010\u00b8\u00b1\u00e3g\u001e\u008d\u00e6/Q\u00cb,\u00c2\nnj\u00eb\u0010\u00a8\u00c1{^\u00876\u00ebXy \b\\\u001f\u0000\u000b\u008e\u0094*\u00ac}\u00da\u00e2\u0095\u009e]\u00975\u00feA.\u00d1\u00a5\u00a5\u00e3\u00ca\u00f1w^k\u0091i\u00ce\u0010z\u00b5\u008e7\u00e6\u0087\u001d\u00e3[\u00ac\u0019?\u00f9\u00f1O\u000e\u0018oD\u00ff2\u00d1\u0081\u0006\u0098h\u00f6\u00ef\u00cb{\u0080lK\u00d0\u0097\u0015\u0013b\u0004\u00c7\u00f9 \u0098\u008fX\u0000W\f\u00a1j:\u0092\u009f0r\u0099Js\u00bc\u00c5\u008a\u0092N\u008aZ\u0098lU\u0001A4\u00bb\u008b\u00f0(\u00eeK\u00eeX\u0085\u00b6l\u00f2\u00e9\u00ae\u00a6\u0016\u0097\"v\u00e2,\u00a8\u00cd\u00f4\\<\u00b0\u00ff\u00c0\u00ee\u0001=]cT3\u00a4\u00fc\"\u001d\rdf\u0092\u0018Yv\u009bb/\u00f2p\u00dd,\u00eb\u00d9Ry\u00a6\u00ca\u00d0\u00de/|\u00e9\u0002\u00f2\u00c0\n\u0010\b\u0086}\u00c6\u00af\u00b0\u00e0\u00c2=m\u00b9\u0014\u00b2\u00f6\u00ca\u00a6\u0010^B\u00db\u008b\u0005\u00c8(\u00c2\u00b6\u008d\u00ae\u00ffd:\u00d1T\u0010\u0005\u0099\u0003\u00a3K\u00f12\u0010\u00f2>\Offhand\u007f8\u00fbI".length();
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
                                var25_3[var23_4++] = LambdaFn45.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00ad\u00a4 \u00ad\u00d6\u00c9\u00db\u00c5\u00d0cg\u00eaJ\u00cd\u0097\u00ff\u0010\u0085\u0098D\u00cflV\u00b1\u00e88!3\u001d\u0098x>\u00d7";
                                var24_6 = "\u00ad\u00a4 \u00ad\u00d6\u00c9\u00db\u00c5\u00d0cg\u00eaJ\u00cd\u0097\u00ff\u0010\u0085\u0098D\u00cflV\u00b1\u00e88!3\u001d\u0098x>\u00d7".length();
                                var21_7 = 16;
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
                                var25_3[var23_4++] = LambdaFn45.b(var26_9).intern();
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
                    LambdaFn45.c = var25_3;
                    LambdaFn45.f = new String[14];
                    LambdaFn45.p = new HashMap<K, V>(13);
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
                    var11_12 = new long[10];
                    var8_13 = 0;
                    var9_14 = "\u00dd\u0096-\u0084\u00e0\u0090\u00d2\u00b9c\u0087\u00e4\u00f0\u0012\u00c0\nM\u0006\u009b\u0098N\u0085\"xg\u0012\u007f\u008f\u0012\u008e/\u00dc\u00a2Bn\u00c8\u0006\u00fe\u00d3\u009e\u00d8;\u00dc\u00b8R~UJjL\u008eZ~\u00a3\u0081\u00bb\u00bd\u009f\u0015\u00f1\u0016E\u00bf\u00ce\u00fa";
                    var10_15 = "\u00dd\u0096-\u0084\u00e0\u0090\u00d2\u00b9c\u0087\u00e4\u00f0\u0012\u00c0\nM\u0006\u009b\u0098N\u0085\"xg\u0012\u007f\u008f\u0012\u008e/\u00dc\u00a2Bn\u00c8\u0006\u00fe\u00d3\u009e\u00d8;\u00dc\u00b8R~UJjL\u008eZ~\u00a3\u0081\u00bb\u00bd\u009f\u0015\u00f1\u0016E\u00bf\u00ce\u00fa".length();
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
                        var9_14 = "@\u00f71\u008f\u00c5>\u00b2\u00bd\u00dfp\u00b890\n\u00e6\u00f2";
                        var10_15 = "@\u00f71\u008f\u00c5>\u00b2\u00bd\u00dfp\u00b890\n\u00e6\u00f2".length();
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
            LambdaFn45.l = var11_12;
            LambdaFn45.m = new Integer[10];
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
        var2_22 = 3793850254805873967L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn45.r = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x21BB;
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
                throw new RuntimeException("su/catlean/LambdaFn45", exception);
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
            LambdaFn45.f[n11] = LambdaFn45.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn45.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn45" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6444;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn45", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn45.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn45.c(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn45" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn45.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn45.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

