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
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.GuiInputDispatcher;
import su.catlean.LambdaFn05;
import su.catlean.GuiUtil14;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.ProxyScreen;
import su.catlean.Mc;
import su.catlean.IconRegistry;
import su.catlean.obfMemberC;
import su.catlean.GuiSearch;
import su.catlean.obfMemberB;

public final class PanelScreen
extends Screen {
    @NotNull
    public static final PanelScreen w;
    @NotNull
    private static Set V;
    @Nullable
    private static GuiUtil14 r;
    @Nullable
    private static GuiPanel a;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    private PanelScreen(long l10) {
        l10 = b ^ l10;
        long cfr_ignored_0 = 0x7A22E873DC5ED9EEL ^ l10;
        super(Text.Flight((String)"catlean-panel-screen"));
    }

    @NotNull
    public final Set Y() {
        return V;
    }

    public final void R(@NotNull Set set, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(set, (String)((Object)PanelScreen.a("l", (int)9909, (long)(0x798D4D1488DB1CE9L ^ a10))));
        V = set;
    }

    @Nullable
    public final GuiUtil14 c() {
        return r;
    }

    public final void p(@Nullable GuiUtil14 dx2) {
        r = dx2;
    }

    @Nullable
    public final GuiPanel D() {
        return a;
    }

    public final void C(@Nullable GuiPanel s42) {
        a = s42;
    }

    protected void init() {
        long l10 = b ^ 0xE8237E0E068L;
        Iterable iterable = V;
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)6659591568915846500L, (long)l10);
        while (iterator2.hasNext()) {
            Object t10 = iterator2.next();
            GuiPanel s42 = (GuiPanel)t10;
            boolean bl3 = false;
            try {
                s42.J();
                if (callSite == null && callSite == null) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6687326205394130495L, (long)l10);
            }
        }
    }

    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        CallSite callSite;
        long l10;
        long l11;
        block7: {
            long l12;
            block8: {
                long l13 = l11 = b ^ 0x61EDF2E2322AL;
                long l14 = l13 ^ 0x1607C835FD4EL;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                l12 = l13 ^ 0x1DD88FD132AAL;
                l10 = l13 ^ 0x389CCFF62734L;
                CallSite callSite2 = ReflectionInterop.a("A", (long)-8202761016880625882L, (long)l11);
                long cfr_ignored_0 = 0x1CAE1E8D515E2667L ^ l11;
                Intrinsics.checkNotNullParameter(context, "context");
                callSite = callSite2;
                try {
                    try {
                        if (callSite != null) break block7;
                        if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).world != null) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8175079305035955075L, (long)l11);
                    }
                    this.renderBackground(context, mouseX, mouseY, delta);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8175079305035955075L, (long)l11);
                }
            }
            GuiInputDispatcher.e.d(l12, context, mouseX, mouseY);
            r = null;
        }
        Iterable iterable = V;
        boolean bl2 = false;
        for (Object t10 : iterable) {
            GuiPanel s42 = (GuiPanel)t10;
            boolean bl3 = false;
            try {
                s42.X(context, mouseX, l10, mouseY);
                if (callSite == null && callSite == null) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8175079305035955075L, (long)l11);
            }
        }
    }

    public boolean shouldPause() {
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        block33: {
            block31: {
                block29: {
                    block30: {
                        block28: {
                            block27: {
                                block26: {
                                    block25: {
                                        EnumHolder135 = var3_3 = PanelScreen.b ^ 41863991092018L;
                                        var5_4 = EnumHolder135 ^ 42229282249582L;
                                        var7_5 = EnumHolder135 ^ 31045288879103L;
                                        802577462713585099L ^ var3_3;
                                        Intrinsics.checkNotNullParameter(click, "click");
                                        var10_6 = click.x();
                                        var12_7 = click.y();
                                        var14_8 = click.button();
                                        var9_9 = ReflectionInterop.a("A", (long)-2363906369396156866L, (long)var3_3);
                                        try {
                                            Proxy = GuiInputDispatcher.e.u(var10_6, var12_7, var14_8, var7_5);
                                            if (var9_9 != null) break block25;
                                            if (!Proxy) break block26;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-2336225463076383387L, (long)var3_3);
                                        }
                                        Proxy = true;
                                    }
                                    return Proxy;
                                }
                                var15_10 = PanelScreen.V;
                                var16_11 = false;
                                for (T var18_13 : var15_10) {
                                    var19_14 = (GuiPanel)var18_13;
                                    var20_15 = false;
                                    try {
                                        var19_14.T((float)var10_6, (float)var12_7, var14_8, var5_4);
                                        if (var9_9 == null && var9_9 == null) continue;
                                        break;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-2336225463076383387L, (long)var3_3);
                                    }
                                }
                                try {
                                    ReflectionUtil156 = PanelScreen.r;
                                    if (var9_9 != null) break block27;
                                    if (ReflectionUtil156 != null) {
                                    }
                                    ** GOTO lbl104
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-2336225463076383387L, (long)var3_3);
                                }
                                ReflectionUtil156 = PanelScreen.r;
                            }
                            try {
                                EnumHolder137 = ReflectionUtil156 instanceof LambdaFn05;
                                if (var9_9 != null) break block28;
                                if (EnumHolder137) {
                                }
                                ** GOTO lbl104
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-2336225463076383387L, (long)var3_3);
                            }
                            var15_10 = PanelScreen.V;
                            var16_11 = false;
                            try {
                                RenderUtil08 = var15_10;
                                if (var9_9 != null) break block29;
                                EnumHolder137 = RenderUtil08 instanceof Collection;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2336225463076383387L, (long)var3_3);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (!EnumHolder137) break block30;
                                    RenderUtil08 = (Collection)var15_10;
                                    if (var9_9 != null) break block29;
                                }
                                catch (NumberFormatException v10) {
                                    throw ReflectionInterop.a("A", (Object)v10, (long)-2336225463076383387L, (long)var3_3);
                                }
                                if (!RenderUtil08.isEmpty()) break block30;
                            }
                            catch (NumberFormatException v11) {
                                throw ReflectionInterop.a("A", (Object)v11, (long)-2336225463076383387L, (long)var3_3);
                            }
                            v12 = true;
                            break block31;
                        }
                        catch (NumberFormatException v13) {
                            throw ReflectionInterop.a("A", (Object)v13, (long)-2336225463076383387L, (long)var3_3);
                        }
                    }
                    RenderUtil08 = var15_10;
                }
                for (T var18_13 : RenderUtil08) {
                    var19_14 = (GuiPanel)var18_13;
                    v14 = var20_15 = false;
                    while (!(var19_14.D() == null)) {
                        v14 = false;
                        if (var9_9 != null) continue;
                        break block31;
                    }
                }
                v12 = true;
            }
            try {
                block32: {
                    try {
                        if (!v12) break block32;
                        v15 = PanelScreen.r;
                        Intrinsics.checkNotNull(v15, (String)PanelScreen.a("l", (int)16980, (long)(1021942790454398304L ^ var3_3)));
                        LambdaFn05.L.K((LambdaFn05)v15);
                        if (var9_9 == null) break block33;
                    }
                    catch (NumberFormatException v16) {
                        throw ReflectionInterop.a("A", (Object)v16, (long)-2336225463076383387L, (long)var3_3);
                    }
                }
                PanelScreen.r = null;
            }
            catch (NumberFormatException v17) {
                throw ReflectionInterop.a("A", (Object)v17, (long)-2336225463076383387L, (long)var3_3);
            }
        }
        return super.mouseClicked(click, doubled);
    }

    public boolean mouseReleased(@NotNull Click click) {
        block4: {
            long l10 = b ^ 0x4FDDB03C2DDBL;
            long l11 = l10 ^ 0x63578E734034L;
            int n10 = (int)(l11 >>> 32);
            int n11 = (int)(l11 << 32 >>> 48);
            int n12 = (int)(l11 << 48 >>> 48);
            Intrinsics.checkNotNullParameter(click, (String)((Object)PanelScreen.a("l", (int)19756, (long)(0x78E0CA673B848CF0L ^ l10))));
            double d10 = click.x();
            double d11 = click.y();
            int n13 = click.button();
            Iterable iterable = V;
            boolean bl2 = false;
            Iterator iterator2 = iterable.iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)-7937349835286996777L, (long)l10);
            while (iterator2.hasNext()) {
                Object t10 = iterator2.next();
                GuiPanel s42 = (GuiPanel)t10;
                boolean bl3 = false;
                try {
                    s42.v();
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7963095731987719284L, (long)l10);
                }
            }
            GuiInputDispatcher.e.S(n10, n11, d10, n12, d11, n13);
        }
        return super.mouseReleased(click);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        long l10 = b ^ 0x269697F9F7A2L;
        long l11 = l10 ^ 0x14382210043CL;
        Iterable iterable = V;
        CallSite callSite = ReflectionInterop.a("A", (long)5449838423004365486L, (long)l10);
        boolean bl2 = false;
        for (Object t10 : iterable) {
            GuiPanel s42 = (GuiPanel)t10;
            boolean bl3 = false;
            try {
                s42.D(mouseX, l11, mouseY, verticalAmount);
                if (callSite == null && callSite == null) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5405462856390181365L, (long)l10);
            }
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    /*
     * Exception decompiling
     */
    public boolean keyPressed(@NotNull KeyInput input) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [1[TRYBLOCK]], but top level block is 11[SWITCH]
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

    public boolean charTyped(@NotNull CharInput input) {
        char c10;
        long l10;
        block12: {
            Object object;
            Object object2;
            int n10;
            int n11;
            int n12;
            block11: {
                char c11;
                CallSite callSite;
                long l11;
                long l12;
                block10: {
                    block9: {
                        long l13 = l12 = b ^ 0x1ECA5992C0E9L;
                        l10 = l13 ^ 0x3216E55D9B6FL;
                        long l14 = l13 ^ 0x4D4EDFDCDD24L;
                        n12 = (int)(l14 >>> 48);
                        n11 = (int)(l14 << 16 >>> 48);
                        n10 = (int)(l14 << 32 >>> 32);
                        l11 = l13 ^ 0x79ED4CD26953L;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)9001164546921493989L, (long)l12);
                        long cfr_ignored_0 = 0x6F64B858EDEA0026L ^ l12;
                        Intrinsics.checkNotNullParameter(input, "input");
                        callSite = callSite2;
                        try {
                            Character c12;
                            try {
                                if (callSite != null) break block9;
                                String string = input.asString();
                                long cfr_ignoredFixall = 0x160E6A5C7C82FA15L ^ l12;
                                Intrinsics.checkNotNullExpressionValue(string, "codepointAsString(...)");
                                char[] cArray = string.toCharArray();
                                long cfr_ignored_2 = 0x4CD546E80225BF2FL ^ l12;
                                Intrinsics.checkNotNullExpressionValue(cArray, "toCharArray(...)");
                                c12 = ArraysKt.firstOrNull(cArray);
                                if (c12 == null) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8957439244740048574L, (long)l12);
                            }
                            c11 = c12.charValue();
                            break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8957439244740048574L, (long)l12);
                        }
                    }
                    return super.charTyped(input);
                }
                c10 = c11;
                Object object3 = V;
                boolean bl2 = false;
                Iterator iterator2 = object3.iterator();
                while (iterator2.hasNext()) {
                    Object t10 = iterator2.next();
                    GuiPanel s42 = (GuiPanel)t10;
                    boolean bl3 = false;
                    try {
                        s42.u(l11, c10);
                        if (callSite == null && callSite == null) continue;
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8957439244740048574L, (long)l12);
                    }
                }
                object3 = LambdaFn05.L.I();
                try {
                    Object object4 = object3;
                    object2 = object4;
                    object = object4;
                    if (callSite != null) break block11;
                    if (object2 == null) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8957439244740048574L, (long)l12);
                }
                object2 = object3;
            }
            ((LambdaFn05)object).H((short)n12, ((LambdaFn05)object2).f() + c10, (short)n11, n10);
        }
        GuiInputDispatcher.e.o(l10, c10);
        return super.charTyped(input);
    }

    protected void applyBlur(@NotNull DrawContext guiGraphics) {
        long l10 = b ^ 0xA68E8D3AF0L;
        long cfr_ignored_0 = 0x5FDC836AA9B35A24L ^ l10;
        Intrinsics.checkNotNullParameter(guiGraphics, "guiGraphics");
    }

    public void renderBackground(@NotNull DrawContext guiGraphics, int mouseY, int j2, float deltaTicks) {
        long l10 = b ^ 0x18F3BFC212D9L;
        long cfr_ignored_0 = 0x5CDDC33CA276C56DL ^ l10;
        Intrinsics.checkNotNullParameter(guiGraphics, "guiGraphics");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    PanelScreen.b = KeyCombiner.a(3219119606562401194L, 3852555335178076663L, MethodHandles.lookup().lookupClass()).a(261055091213448L);
                    var14 = PanelScreen.b ^ 94567992245548L;
                    var16Fixall = var14 ^ 83595968221359L;
                    PanelScreen.e = new HashMap<K, V>(13);
                    var5_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_3 = 1; var6_3 < 8; ++var6_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_3] = (byte)(var14 << var6_3 * 8 >>> 56);
                    }
                    var5_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_4 = new String[12];
                    var10_5 = 0;
                    var9_6 = "\u00c0n\u0099\u00b1\u00de\u008e\u0092W7\u00159\u00f4\u00ado\u0091\u00ea-\u00b6?\u00b8\u001e\u00a1@\"\u00de5\u00ca\u0085\u00b2\u0082\u00958%\u00ec\u0013\u000b\u0098.l\u00e6(\u0011U\n\u0094\u009b\u0089\u0091\u0015Y=7t\u00de\u00a4_At\u00fb\u00c0\u00dc\u001d\u00effO,\u0003xRB\u0084\u0086O\u0014}\u00fb@\u0095\u00bd\u00b3\u008b\u0010B\u009e\u0001V\u0083\u00eajJ\u00a2!m\u00c2,\u000f\"\u0097\u0018I\u008c`\u009c\u001f(\u000e\u00b9\u00bc\u0086\u00fdD\u00ef\u00ce\u00c7\u0086\u000f\u00bc\u008a\u0017I\u00c0Q\u00d9\u0010\u0093\u00fcK\u00c5,\u00870(\u0091\u00d1bV'Ds\u00b10A\u00f8\u0011\u00f8\u0082\u00e1\u0002\u00dd\u00cb<\u00bf\u00b2\"\u00fc\u00e0\u00ab\u00bb\u00b7u;\u00efW>\u000e\u0082\u008c\u00de\u0089;hb\u00ed\u00df\u00a2\u00b1\u00bf\u00e4\u00ce\u00d3w\u0000\u00d7\u0090X}[\u00907\u0010\u00b1\u00cee\u00aa8P(\u00f1\u00f0 \n\u0014X\u00ae%\u00ad\u0010\\\u00fa\u0010\u00b9\"\u0018\u0092\u0001\u00ac\u00d0\u0019O\u0012\u00b5EL\u0010\u0081\u00eb\u00b9\u00dd\\\u0093A\u00902\u0088\u00db\u001d\u00da\u00aa\u00b8S \u00d4s\u00a3\u00bd\u0003\u00b9\u0081\u009a(\u00fbp\u008b\u00e4\u009d\u00bf\u00dd`AC\u00dcf\u008b\u00eaD\u0018\u001a\u00ffed\u0086\u00e9\u00aa";
                    var11_7 = "\u00c0n\u0099\u00b1\u00de\u008e\u0092W7\u00159\u00f4\u00ado\u0091\u00ea-\u00b6?\u00b8\u001e\u00a1@\"\u00de5\u00ca\u0085\u00b2\u0082\u00958%\u00ec\u0013\u000b\u0098.l\u00e6(\u0011U\n\u0094\u009b\u0089\u0091\u0015Y=7t\u00de\u00a4_At\u00fb\u00c0\u00dc\u001d\u00effO,\u0003xRB\u0084\u0086O\u0014}\u00fb@\u0095\u00bd\u00b3\u008b\u0010B\u009e\u0001V\u0083\u00eajJ\u00a2!m\u00c2,\u000f\"\u0097\u0018I\u008c`\u009c\u001f(\u000e\u00b9\u00bc\u0086\u00fdD\u00ef\u00ce\u00c7\u0086\u000f\u00bc\u008a\u0017I\u00c0Q\u00d9\u0010\u0093\u00fcK\u00c5,\u00870(\u0091\u00d1bV'Ds\u00b10A\u00f8\u0011\u00f8\u0082\u00e1\u0002\u00dd\u00cb<\u00bf\u00b2\"\u00fc\u00e0\u00ab\u00bb\u00b7u;\u00efW>\u000e\u0082\u008c\u00de\u0089;hb\u00ed\u00df\u00a2\u00b1\u00bf\u00e4\u00ce\u00d3w\u0000\u00d7\u0090X}[\u00907\u0010\u00b1\u00cee\u00aa8P(\u00f1\u00f0 \n\u0014X\u00ae%\u00ad\u0010\\\u00fa\u0010\u00b9\"\u0018\u0092\u0001\u00ac\u00d0\u0019O\u0012\u00b5EL\u0010\u0081\u00eb\u00b9\u00dd\\\u0093A\u00902\u0088\u00db\u001d\u00da\u00aa\u00b8S \u00d4s\u00a3\u00bd\u0003\u00b9\u0081\u009a(\u00fbp\u008b\u00e4\u009d\u00bf\u00dd`AC\u00dcf\u008b\u00eaD\u0018\u001a\u00ffed\u0086\u00e9\u00aa".length();
                    var8_8 = 40;
                    var7_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_9;
                        ReflectionUtil156 = var9_6.substring(Internal36, Internal36 + var8_8);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var12_4[var10_5++] = PanelScreen.a(var13_10).intern();
                        if ((var7_9 += var8_8) < var11_7) {
                            var8_8 = var9_6.charAt(var7_9);
                            ** continue;
                        }
                        var9_6 = "eHg\u00a0\u00f9\u00ba\u0085\MessageAppend]#B\u0094\u00b8/P\u00a8\u0087\u009b\u000e\u00d38\u00ae\u00e7wRf\u00c8\u009e\u009e]_\u00b3\u001e\u0083\u00ff\u009a\u00f7c\u001b\u00ad`1\u00bc\u00be\u00b5\u0016@XA\u00e3\u00b9U\u00cb\u00ab\"\u00fd\u000e^\u00a7k\u00d0#!\u00c4\u00b0\u0006\u00ae\u00f7\u008e\u0019\u00c9:\u00ed\u00eci\u00b47?\u0016\u0085\u00d5`\u008f9v\u00e6\u00fc8)\u00d5\u000b\u00ea\u00a7\u00c6\u009fPq[*\u0089\u00f2 \u008d\u009eN\u00e3\u0002P-&\u00ba\u000f\u00a1\u00e0*\u00f6\u0001\u00d1\u009a\u008e\u0004\"\n\u00d2O\u00ad\u0095\u0089\u007f\u00eb\u0001?\u00aa&\u00ff\u00e8\u00ed\u00dd\u00b4\u009d\u00d4\u00ff;\u00d4\u001dF`9Ua\u008cL\u0082\u001a5\u00de9\u0085'\u00f5L4 \u00bd\u00ac\u00e2[t\u00d2\u00d5uC\u00fb4 \u00a3\u00a0)\u00d1\u000f\u0012\u0096\u00d6\u00c3";
                        var11_7 = "eHg\u00a0\u00f9\u00ba\u0085\MessageAppend]#B\u0094\u00b8/P\u00a8\u0087\u009b\u000e\u00d38\u00ae\u00e7wRf\u00c8\u009e\u009e]_\u00b3\u001e\u0083\u00ff\u009a\u00f7c\u001b\u00ad`1\u00bc\u00be\u00b5\u0016@XA\u00e3\u00b9U\u00cb\u00ab\"\u00fd\u000e^\u00a7k\u00d0#!\u00c4\u00b0\u0006\u00ae\u00f7\u008e\u0019\u00c9:\u00ed\u00eci\u00b47?\u0016\u0085\u00d5`\u008f9v\u00e6\u00fc8)\u00d5\u000b\u00ea\u00a7\u00c6\u009fPq[*\u0089\u00f2 \u008d\u009eN\u00e3\u0002P-&\u00ba\u000f\u00a1\u00e0*\u00f6\u0001\u00d1\u009a\u008e\u0004\"\n\u00d2O\u00ad\u0095\u0089\u007f\u00eb\u0001?\u00aa&\u00ff\u00e8\u00ed\u00dd\u00b4\u009d\u00d4\u00ff;\u00d4\u001dF`9Ua\u008cL\u0082\u001a5\u00de9\u0085'\u00f5L4 \u00bd\u00ac\u00e2[t\u00d2\u00d5uC\u00fb4 \u00a3\u00a0)\u00d1\u000f\u0012\u0096\u00d6\u00c3".length();
                        var8_8 = 16;
                        var7_9 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_9;
                            ReflectionUtil156 = var9_6.substring(EnumHolder137, EnumHolder137 + var8_8);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl41:
                    // 1 sources

                    while (true) {
                        var12_4[var10_5++] = PanelScreen.a(var13_10).intern();
                        if ((var7_9 += var8_8) < var11_7) {
                            var8_8 = var9_6.charAt(var7_9);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_10 = var5_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl53:
                    // 1 sources

                    ** continue;
                }
            }
            PanelScreen.c = var12_4;
            PanelScreen.d = new String[12];
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_12] = (byte)(var14 << var1_12 * 8 >>> 56);
            }
            break block14;
lbl67:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = 8010443967561310625L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        PanelScreen.f = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        PanelScreen.w = new PanelScreen(var16Fixall);
        var18_15 = new GuiPanel[]{obfMemberB.P, GuiSearch.G, obfMemberB.a, ProxyScreen.m, IconRegistry.H};
        PanelScreen.V = SetsKt.setOf(var18_15);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x51B0;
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
                throw new RuntimeException("su/catlean/PanelScreen", exception);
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
            PanelScreen.d[n11] = PanelScreen.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PanelScreen.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PanelScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PanelScreen.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

