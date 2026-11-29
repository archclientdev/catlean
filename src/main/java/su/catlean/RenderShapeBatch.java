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

import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.CrosshairRenderEvent;
import su.catlean.api.event.events.render.FrameBufferEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.ScreenMouseCoordsEvent;
import su.catlean.ReflectionUtil38;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.ReflectionUtil86;
import su.catlean.KeyCombiner;
import su.catlean.obfMemberC;
import su.catlean.obfMemberC;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.WidgetBase;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ReflectionUtil166;
import su.catlean.ColorPalette;
import su.catlean.IClientService;

public final class RenderShapeBatch
implements IClientService {
    @NotNull
    public static final RenderShapeBatch M;
    @NotNull
    private static List F;
    @NotNull
    private static final ReflectionUtil86 J;
    @NotNull
    private static List z;
    @NotNull
    private static List H;
    @Nullable
    private static WidgetBase B;
    @Nullable
    private static WidgetBase U;
    private static float k;
    private static float e;
    public static final float g = 5.0f;
    private static String[] R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    private RenderShapeBatch() {
    }

    @NotNull
    public final List R() {
        return F;
    }

    public final void E(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderShapeBatch.a("f", (int)22009, (long)(0x5D0A15FDB608719DL ^ a10))));
        F = list;
    }

    @NotNull
    public final ReflectionUtil86 L() {
        return J;
    }

    @NotNull
    public final List c() {
        return z;
    }

    public final void x(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderShapeBatch.a("f", (int)29777, (long)(0x2CDE33FFC82BEC78L ^ a10))));
        z = list;
    }

    @NotNull
    public final List h() {
        return H;
    }

    public final void J(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderShapeBatch.a("f", (int)22009, (long)(0x5D0A7B7F5E2D911CL ^ a10))));
        H = list;
    }

    @Nullable
    public final WidgetBase q() {
        return B;
    }

    public final void M(@Nullable WidgetBase nm2) {
        B = nm2;
    }

    @Nullable
    public final WidgetBase r() {
        return U;
    }

    public final void r(@Nullable WidgetBase nm2) {
        U = nm2;
    }

    public final float b() {
        return k;
    }

    public final void J(float f10) {
        k = f10;
    }

    public final float X() {
        return e;
    }

    public final void a(float f10) {
        e = f10;
    }

    @Flow
    private final void f(ScreenMouseCoordsEvent screenMouseCoordsEvent) {
        k = screenMouseCoordsEvent.getX();
        e = screenMouseCoordsEvent.getY();
    }

    @Flow
    private final void h(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11 = l10 = a ^ 0x766567B744D1L;
        long l12 = l11 ^ 0x1E070E778EB5L;
        long l13 = l11 ^ 0x254F8A22B4BBL;
        long l14 = l13 >>> 16;
        int n10 = (int)(l13 << 48 >>> 48);
        Iterable iterable = F;
        boolean bl2 = false;
        int n11 = 0;
        for (Object t10 : iterable) {
            block7: {
                WidgetBase nm2 = (WidgetBase)t10;
                boolean bl3 = false;
                try {
                    try {
                        try {
                            if (n11 != 0) break;
                            if (n11 != 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        if (!nm2.O(l12)) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    nm2.Y(l14, (char)n10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            if (n11 == 0) continue;
            break;
        }
    }

    @Flow(priority=-20)
    private final void Y(Render2DEvent render2DEvent) {
        block29: {
            boolean bl2;
            boolean bl3;
            WidgetBase nm2;
            Object t10;
            Iterator iterator2;
            Object object;
            int n10;
            long l10;
            long l11;
            long l12;
            long l13;
            block27: {
                block28: {
                    boolean bl4;
                    long l14;
                    long l15;
                    long l16;
                    block25: {
                        block26: {
                            block24: {
                                long l17 = l16 = a ^ 0x377EABC1E82BL;
                                long l18 = l17 ^ 0x52262013E966L;
                                l15 = l17 ^ 0x70772DCFBBB0L;
                                long l19 = l17 ^ 0x37B5BC86FA2CL;
                                long l20 = l17 ^ 0x6F0D13693DBCL;
                                l13 = l17 ^ 0x7F7252274192L;
                                long l21 = l17 ^ 0x1AF96CB16F80L;
                                l14 = l17 ^ 0xC32418A6896L;
                                l12 = l17 ^ 0x974C73EC6FL;
                                l11 = l17 ^ 0x5F1CC201224FL;
                                l10 = l17 ^ 0x3FA4F9318E6DL;
                                U = null;
                                n10 = 0;
                                object = F;
                                boolean bl5 = false;
                                iterator2 = object.iterator();
                                while (iterator2.hasNext()) {
                                    block23: {
                                        t10 = iterator2.next();
                                        nm2 = (WidgetBase)t10;
                                        bl3 = false;
                                        try {
                                            try {
                                                try {
                                                    if (n10 != 0) break block23;
                                                    bl4 = nm2.O(l11);
                                                    if (n10 != 0) break block24;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                                if (bl4) {
                                                }
                                                break block23;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            nm2.T(l20, render2DEvent.getContext());
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                    }
                                    if (n10 == 0) continue;
                                    break;
                                }
                                Matrix3x2fStack matrix3x2fStack = render2DEvent.getContext().getMatrices();
                                long cfr_ignored_0 = 0x5E039C270286BA63L ^ l16;
                                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                                boolean bl6 = false;
                                Color color = RenderUtil.E.e(l19, ColorPalette.I.E(), RenderUtil.E.D(l21, ColorPalette.I.E()) * RenderUtil.E.p());
                                Color color2 = RenderUtil.E.e(l19, ColorPalette.I.r(), RenderUtil.E.D(l21, ColorPalette.I.r()) * RenderUtil.E.p());
                                Matrix3x2fStack matrix3x2fStack2 = matrix3x2fStack;
                                J.b(l18, matrix3x2fStack2, color2, color, bl6);
                                bl4 = ((Collection)z).isEmpty();
                            }
                            try {
                                if (n10 != 0) break block25;
                                if (bl4) break block26;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            bl4 = true;
                            break block25;
                        }
                        bl4 = false;
                    }
                    if (bl4) {
                        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                        long cfr_ignoredFixall = 0x47758C7B01E4B07BL ^ l16;
                        Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_COLOR");
                        object = new PolygonRenderPass(vertexFormat, z.size(), false, 4, l15, null);
                        long cfr_ignored_2 = 0x7E07819F467B16CDL ^ l16;
                        Color color = new Color(0x44FFFFFF, true);
                        z.removeIf(arg_0 -> RenderShapeBatch.l(arg_0 -> RenderShapeBatch.d((PolygonRenderPass)object, color, arg_0), arg_0));
                        long cfr_ignored_3 = 0xE7CD6D19041EE8CL ^ l16;
                        PolygonRenderPass.j((PolygonRenderPass)object, ShaderManager.S.b(), null, l14, null, null, new Matrix3x2f((Matrix3x2fc)render2DEvent.getContext().getMatrices()), null, 46, null);
                    }
                    try {
                        bl2 = ((Collection)H).isEmpty();
                        if (n10 != 0) break block27;
                        if (bl2) break block28;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = true;
                    break block27;
                }
                bl2 = false;
            }
            try {
                if (bl2) {
                    H.removeIf(arg_0 -> RenderShapeBatch.G(RenderShapeBatch::G, arg_0));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
            object = F;
            boolean bl7 = false;
            iterator2 = object.iterator();
            while (iterator2.hasNext()) {
                block30: {
                    t10 = iterator2.next();
                    nm2 = (WidgetBase)t10;
                    bl3 = false;
                    try {
                        try {
                            try {
                                if (n10 != 0) break block29;
                                if (n10 != 0) break block30;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            if (!nm2.O(l11)) break block30;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        nm2.O(render2DEvent.getContext(), l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                if (n10 == 0) continue;
                break;
            }
            ReflectionUtil61.D(l12).d(l10);
        }
    }

    @Flow
    private final void x(InputEvent inputEvent) {
        block15: {
            MinecraftClient minecraftClient;
            int n10;
            long l10;
            long l11;
            block16: {
                long l12;
                long l13 = l12 = a ^ 0x3CD8972099D6L;
                long l14 = l13 ^ 0x6239F6E36A9DL;
                int n11 = (int)(l14 >>> 48);
                int n12 = (int)(l14 << 16 >>> 48);
                int n13 = (int)(l14 << 32 >>> 32);
                l11 = l13 ^ 0x54BAFEE053B2L;
                l10 = l13 ^ 0x536C79DB5FB0L;
                n10 = 0;
                try {
                    try {
                        try {
                            if (inputEvent.getDevice() != InputEvent.Device.Mouse) break block15;
                            minecraftClient = Mc.H((short)n11, (short)n12, n13);
                            if (n10 != 0) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        if (minecraftClient.world == null) break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    minecraftClient = Mc.H((short)n11, (short)n12, n13);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            if (minecraftClient.player != null) {
                Iterable iterable = F;
                boolean bl2 = false;
                for (Object t10 : iterable) {
                    block17: {
                        WidgetBase nm2 = (WidgetBase)t10;
                        boolean bl3 = false;
                        try {
                            try {
                                try {
                                    if (n10 != 0) break;
                                    if (n10 != 0) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                if (nm2.O(l11)) {
                                }
                                break block17;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            nm2.i(l10, inputEvent.getKey(), inputEvent.getAction());
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    if (n10 == 0) continue;
                    break;
                }
            }
        }
    }

    @Flow
    private final void d(FrameBufferEvent frameBufferEvent) {
        block8: {
            boolean bl2;
            block7: {
                long l10 = a ^ 0x6B02992EC7A0L;
                long l11 = l10 ^ 0x360F0EE0DC4L;
                int n10 = 11;
                try {
                    try {
                        bl2 = obfMemberA.E.O(l11);
                        if (n10 == 0) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = obfMemberA.E.k();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            try {
                if (bl2) {
                    frameBufferEvent.setFrameBuffer((Framebuffer)obfMemberA.E.G());
                    frameBufferEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    @Flow
    private final void O(CrosshairRenderEvent crosshairRenderEvent) {
        long l10 = a ^ 0x1C4C95F6FD47L;
        long l11 = l10 ^ 0x742EFC363723L;
        try {
            if (obfMemberA.U.O(l11)) {
                crosshairRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
    }

    private final void B(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        long cfr_ignored_0 = 0x55B3E92887FBEE42L ^ l10;
        WidgetBase[] nmArray = new WidgetBase[23];
        nmArray[0] = obfMemberA.D;
        nmArray[1] = obfMemberA.m;
        nmArray[WatermarkWidget] = obfMemberA.R;
        nmArray[3] = obfMemberA.t;
        nmArray[4] = obfMemberA.m;
        nmArray[5] = obfMemberA.i;
        long cfr_ignoredFixall = 0x1B24AEDB9D8F31ABL ^ l10;
        nmArray[6] = obfMemberA.t;
        long cfr_ignored_2 = 0x67DD09973218A1ACL ^ l10;
        nmArray[7] = obfMemberA.D;
        long cfr_ignored_3 = 0x6810C46C3BE19D21L ^ l10;
        nmArray[8] = obfMemberA.B;
        long cfr_ignored_4 = 0x40A6DFBB323E9825L ^ l10;
        nmArray[9] = obfMemberA.I;
        long cfr_ignored_5 = 0x44959B604751A53CL ^ l10;
        nmArray[10] = obfMemberA.V;
        long cfr_ignored_6 = 0xBD3438D7BD89431L ^ l10;
        nmArray[11] = obfMemberA.E;
        long cfr_ignored_7 = 0x23F47768410C943BL ^ l10;
        nmArray[12] = obfMemberA.S;
        long cfr_ignored_8 = 0x1FE0E6EB80D2D8FAL ^ l10;
        nmArray[13] = obfMemberA.R;
        long cfr_ignored_9 = 0x3D29E401E5F917B0L ^ l10;
        nmArray[14] = obfMemberA.U;
        long cfr_ignored_10 = 0x525129619BE2B025L ^ l10;
        nmArray[15] = obfMemberA.I;
        long cfr_ignored_11 = 0x56269231BB05B144L ^ l10;
        nmArray[16] = obfMemberA.G;
        long cfr_ignored_12 = 0x49CFC05615C75847L ^ l10;
        nmArray[17] = obfMemberA.X;
        long cfr_ignored_13 = 0x6B1A1EFCB1E4FADDL ^ l10;
        nmArray[18] = obfMemberA.U;
        long cfr_ignored_14 = 0xDF6199E6950D19FL ^ l10;
        nmArray[19] = obfMemberA.D;
        long cfr_ignored_15 = 0x23AB5DA648AEE15AL ^ l10;
        nmArray[20] = obfMemberB.K;
        long cfr_ignored_16 = 0x613260C0C8F3020EL ^ l10;
        nmArray[21] = obfMemberA.G;
        long cfr_ignored_17 = 0xE29C9DDD734C6B8L ^ l10;
        nmArray[22] = obfMemberA.K;
        F.addAll((Collection)CollectionsKt.listOf(nmArray));
    }

    /*
     * Exception decompiling
     */
    public final void N(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [6[DOLOOP]], but top level block is 7[WHILELOOP]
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

    private static final boolean d(PolygonRenderPass ib2, Color color, ReflectionUtil166 x52) {
        long l10;
        long l11 = l10 = a ^ 0x2A20D0FA4ABL;
        long l12 = l11 ^ 0x523944E5C3C8L;
        long l13 = l11 ^ 0x1219AF4C1BCBL;
        long cfr_ignored_0 = 0x15AB2868F686B837L ^ l10;
        Intrinsics.checkNotNullParameter(x52, "it");
        ib2.c(x52.K(), l13, x52.v(), x52.B() + x52.J(), 0.0f).N(color, l12).c(x52.K(), l13, x52.v() + x52.r(), x52.B() + x52.J(), 0.0f).N(color, l12).c(x52.K(), l13, x52.v() + x52.r(), x52.B(), 0.0f).N(color, l12).c(x52.K(), l13, x52.v(), x52.B(), 0.0f).N(color, l12);
        return true;
    }

    private static final boolean l(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean G(ReflectionUtil38 dm2) {
        long l10 = a ^ 0x789A765588F3L;
        long l11 = l10 ^ 0x634D987D2897L;
        long cfr_ignored_0 = 0x62223E2C92E13AB3L ^ l10;
        Intrinsics.checkNotNullParameter(dm2, "it");
        long cfr_ignoredFixall = 0x4B7EB9169CC2041EL ^ l10;
        Icon.J(dm2.V(), dm2.a(), dm2.N(), dm2.d(), dm2.H(), dm2.c(), null, null, dm2.s(), l11, 96, null);
        return true;
    }

    private static final boolean G(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RenderShapeBatch.a = KeyCombiner.a(8350768479329466560L, 8719842200612987874L, MethodHandles.lookup().lookupClass()).a(6419431831813L);
                        EnumHolder135 = var20 = RenderShapeBatch.a ^ 84062767443164L;
                        Proxy = EnumHolder135 ^ 117655276474626L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 21871186546976L;
                        RenderShapeBatch.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[3], (long)-1426393846824974564L, (long)var20);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[9];
                        var16_8 = 0;
                        var15_9 = "\u00e6\u00c6\tZ$\u00b2l\u00aa\u00d1HY1\u00fdZ/fK\u00a6\u0014~\u00c64\u0011\u00a7\u00c1\u00a3\u00ee\u008b\u00aa\u0003\u0099T0}\u0087\u000f\u0018D\u00d7\u00a3x'\u00e0\u00ad\u00c8\u00f6\u00e9N0p%~\u00fc\u0015\u00f9\u00a2\u00f2\u00d7\u00a6\u00f8 \u00ab\u00ae^\u001d\u00e3\u00b3\u00c7\u0094\u00ad\u00b5\u00f2\u001f\u00a6\u00e4]\u0010?\u008b\u00ce7\u0010\t\u00e1f\"\u00951a\u00db\u00bf\u008d\u009e8t\u00b4\u0012\u0016 \u00f6\u00e9\u00bf\n?\u0090\u00a3 \u00a0\u00aa\u00a8T\u009e\u00de\u0096\u00b0\u00be7\u0016I\u00a8\u00c2%g\u00e5\u008b\u00af\u00e3_.\bd\u0010~\u00ac\u0087O\u00d5\u009e\u00eaJ\u00d3\u00f9>\u0004\u00d2R2\u0097\u0010\u00bd\u00d2\u00efM\u0081\u0011\u00b0\u00abA\u00e82\u000b\u00d9\u00d6\u00c7\u0014\u0010\u0006{\u00f7\u0095o\u00f6)G\u00f4\u0080\u0004zr\u00b2@K";
                        var17_10 = "\u00e6\u00c6\tZ$\u00b2l\u00aa\u00d1HY1\u00fdZ/fK\u00a6\u0014~\u00c64\u0011\u00a7\u00c1\u00a3\u00ee\u008b\u00aa\u0003\u0099T0}\u0087\u000f\u0018D\u00d7\u00a3x'\u00e0\u00ad\u00c8\u00f6\u00e9N0p%~\u00fc\u0015\u00f9\u00a2\u00f2\u00d7\u00a6\u00f8 \u00ab\u00ae^\u001d\u00e3\u00b3\u00c7\u0094\u00ad\u00b5\u00f2\u001f\u00a6\u00e4]\u0010?\u008b\u00ce7\u0010\t\u00e1f\"\u00951a\u00db\u00bf\u008d\u009e8t\u00b4\u0012\u0016 \u00f6\u00e9\u00bf\n?\u0090\u00a3 \u00a0\u00aa\u00a8T\u009e\u00de\u0096\u00b0\u00be7\u0016I\u00a8\u00c2%g\u00e5\u008b\u00af\u00e3_.\bd\u0010~\u00ac\u0087O\u00d5\u009e\u00eaJ\u00d3\u00f9>\u0004\u00d2R2\u0097\u0010\u00bd\u00d2\u00efM\u0081\u0011\u00b0\u00abA\u00e82\u000b\u00d9\u00d6\u00c7\u0014\u0010\u0006{\u00f7\u0095o\u00f6)G\u00f4\u0080\u0004zr\u00b2@K".length();
                        var14_11 = 32;
                        var13_12 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_12;
                            EnumHolder137 = var15_9.substring(EnumHolder136, EnumHolder136 + var14_11);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = RenderShapeBatch.a(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "f\u00046\u00e8\u000e\u00abG\u008dW\u00d3\u00e2W\u00f6e\u00fe&\u0010\u00e1\u009a3\u00fd\t\u00b0x\u00e9\u00e4\u0088\u00a2\u0015\u00ae\u000f\u000e\u00b7";
                            var17_10 = "f\u00046\u00e8\u000e\u00abG\u008dW\u00d3\u00e2W\u00f6e\u00fe&\u0010\u00e1\u009a3\u00fd\t\u00b0x\u00e9\u00e4\u0088\u00a2\u0015\u00ae\u000f\u000e\u00b7".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_12;
                                EnumHolder137 = var15_9.substring(RenderUtil08, RenderUtil08 + var14_11);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = RenderShapeBatch.a(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                RenderShapeBatch.b = var18_7;
                RenderShapeBatch.c = new String[9];
                RenderShapeBatch.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v11 = v11;
                    v11[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[21];
                var3_17 = 0;
                var4_18 = "\u0087\u00dd\u0012Elw\u00c3\u00d0\u00ef@\u0088\f\u001b\u00e2:l\u00bcX\u00aan'\u0091<RS#\u00c0.`\u0017\u00bf\u00d3[\u00ee\u00e7\u0092\u00d4\u0087\u00f9\u0096g\u00a3\u00ee\u00ed\u001b0\u00ed\u00b3\u0086\u00f2\u009b\u00b9\u00e9\u0016\u0007\u00e4\u0006\u00a9@\u0017\u008a_\u00edO\u00c8N\u00fev\u00ed\u00aeG$\u0018g\u00ad\u00d0$\u0088\u00f5\"\u00abHv!X\u00bb\u00b7x\u0011Lt\u0007\u00a3z\u0089mP\u00bb\u009e\u00a2\u0091\u00fb\u00f8\u00del\u0010]\u00bb.\u00ad\u009c\u0098\u0015\u00c3\u00bdQBC\u0012\u008em a\u00d4_\u00c4\u00b6-G?\u00f5\"QB\u000f\u00c0\u001b\u00b8\u00b3!QQ\u00a3\u00caJ\u00bb\u00b86\u00e7\u0011n\u000f";
                var5_19 = "\u0087\u00dd\u0012Elw\u00c3\u00d0\u00ef@\u0088\f\u001b\u00e2:l\u00bcX\u00aan'\u0091<RS#\u00c0.`\u0017\u00bf\u00d3[\u00ee\u00e7\u0092\u00d4\u0087\u00f9\u0096g\u00a3\u00ee\u00ed\u001b0\u00ed\u00b3\u0086\u00f2\u009b\u00b9\u00e9\u0016\u0007\u00e4\u0006\u00a9@\u0017\u008a_\u00edO\u00c8N\u00fev\u00ed\u00aeG$\u0018g\u00ad\u00d0$\u0088\u00f5\"\u00abHv!X\u00bb\u00b7x\u0011Lt\u0007\u00a3z\u0089mP\u00bb\u009e\u00a2\u0091\u00fb\u00f8\u00del\u0010]\u00bb.\u00ad\u009c\u0098\u0015\u00c3\u00bdQBC\u0012\u008em a\u00d4_\u00c4\u00b6-G?\u00f5\"QB\u000f\u00c0\u001b\u00b8\u00b3!QQ\u00a3\u00caJ\u00bb\u00b86\u00e7\u0011n\u000f".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v12 = var6_16;
                    v13 = var3_17++;
                    v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u00ec\u00c0\u00d9\u0096\f\u00a4\u009b\u00c2\u00a1\u0087=\u00cb\u008c\u000eT\u00d2";
                    var5_19 = "\u00ec\u00c0\u00d9\u0096\f\u00a4\u009b\u00c2\u00a1\u0087=\u00cb\u008c\u000eT\u00d2".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v12 = var6_16;
                        v13 = var3_17++;
                        v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v14;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v16 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        RenderShapeBatch.f = var6_16;
        RenderShapeBatch.h = new Integer[21];
        RenderShapeBatch.M = new RenderShapeBatch();
        RenderShapeBatch.F = new ArrayList<E>();
        RenderShapeBatch.J = new ReflectionUtil86();
        RenderShapeBatch.z = new ArrayList<E>();
        RenderShapeBatch.H = new ArrayList<E>();
        RenderShapeBatch.M.B(var22Fixall, (short)var23_2, (char)var24_3);
        RenderShapeBatch.M.N(var25_4);
    }

    public static void q(String[] stringArray) {
        R = stringArray;
    }

    public static String[] O() {
        return R;
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7363;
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
                throw new RuntimeException("su/catlean/RenderShapeBatch", exception);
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
            RenderShapeBatch.c[n11] = RenderShapeBatch.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderShapeBatch.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderShapeBatch" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EA7;
        if (h[n11] == null) {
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
                throw new RuntimeException("su/catlean/RenderShapeBatch", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderShapeBatch.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderShapeBatch.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderShapeBatch" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderShapeBatch.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderShapeBatch.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

