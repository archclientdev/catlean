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

import com.github.weisj.jsvg.SVGDocument;
import com.github.weisj.jsvg.attributes.ViewBox;
import com.github.weisj.jsvg.parser.SVGLoader;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.lang.invoke.CallSite;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil77;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Icon {
    @NotNull
    private String B;
    private int w;
    private int j;
    private int k;
    @Nullable
    private Identifier o;
    private static boolean F;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public Icon(@NotNull String name, long a10, int width, int height) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)Icon.a("b", (int)14216, (long)(0x5C51AB164F23E309L ^ a10))));
        this.B = name;
        this.w = width;
        this.j = height;
        this.k = -1;
    }

    public Icon(String string, int n10, char c10, int n11, int n12, int n13, DefaultConstructorMarker defaultConstructorMarker, int n14) {
        long l10 = ((long)c10 << 48 | (long)n13 << 32 >>> 16 | (long)n14 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x66D63B4DEB6EL;
        if ((n12 & WatermarkWidget) != 0) {
            n10 = 0;
        }
        if ((n12 & 4) != 0) {
            n11 = 0;
        }
        this(string, l11, n10, n11);
    }

    public final int U() {
        return this.w;
    }

    public final void u(int n10) {
        this.w = n10;
    }

    public final int O() {
        return this.j;
    }

    public final void l(int n10) {
        this.j = n10;
    }

    /*
     * Loose catch block
     */
    private final void Q(float f10, int n10, float f11, int n11, short s10) {
        CallSite callSite;
        long l10;
        long l11;
        long l12;
        block12: {
            Icon fs2;
            block10: {
                long l13 = l12 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
                long l14 = l13 ^ 0x7F37380C65A0L;
                l11 = l13 ^ 0x7C7D071CFC6FL;
                l10 = l13 ^ 0x51CAC2978576L;
                callSite = ReflectionInterop.a("A", (long)-4011546254285042770L, (long)l12);
                fs2 = this;
                if (callSite != false) break block12;
                try {
                    block13: {
                        if (fs2.o == null) break block10;
                        break block13;
                        catch (Throwable throwable) {
                            throw ReflectionInterop.a("A", (Object)throwable, (long)-3989786102377629041L, (long)l12);
                        }
                    }
                    this.x(l14);
                }
                catch (Throwable throwable) {
                    throw ReflectionInterop.a("A", (Object)throwable, (long)-3989786102377629041L, (long)l12);
                }
            }
            fs2 = this;
        }
        long l15 = l11;
        fs2.o = ReflectionUtil77.O(l15, (String)((Object)Icon.a("b", (int)9894, (long)(0x21E2A469C10A495EL ^ l12))) + this.B);
        try {
            Graphics2D graphics2D;
            BufferedImage bufferedImage;
            block11: {
                SVGLoader sVGLoader = new SVGLoader();
                InputStream inputStream = this.getClass().getResourceAsStream((String)((Object)Icon.a("b", (int)3982, (long)(0x35BCE36EC64D6070L ^ l12))) + this.B + (String)((Object)Icon.a("b", (int)18526, (long)(0x3098778921ED27A3L ^ l12))));
                Intrinsics.checkNotNull(inputStream);
                SVGDocument sVGDocument = sVGLoader.load(inputStream);
                bufferedImage = new BufferedImage((int)Math.ceil(f10), (int)Math.ceil(f11), WatermarkWidget);
                graphics2D = bufferedImage.createGraphics();
                graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics2D.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                if (callSite != false) break block11;
                try {
                    SVGDocument sVGDocument2;
                    block14: {
                        sVGDocument2 = sVGDocument;
                        if (sVGDocument2 == null) break block11;
                        break block14;
                        catch (Throwable throwable) {
                            throw ReflectionInterop.a("A", (Object)throwable, (long)-3989786102377629041L, (long)l12);
                        }
                    }
                    sVGDocument2.render(null, graphics2D, new ViewBox(f10, f11));
                }
                catch (Throwable throwable) {
                    throw ReflectionInterop.a("A", (Object)throwable, (long)-3989786102377629041L, (long)l12);
                }
            }
            graphics2D.dispose();
            Identifier identifier = this.o;
            Intrinsics.checkNotNull(identifier);
            RenderUtil.E.c(identifier, bufferedImage, l10);
        }
        catch (Throwable throwable) {
            this.o = Identifier.ofVanilla((String)((Object)Icon.a("b", (int)12244, (long)(0x3D5A81F0DB6BC02EL ^ l12))));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void l(@NotNull Matrix3x2f stack, int a, double x, double y, float renderWidth, float renderHeight, @NotNull Color primaryColor, byte a, int a, @NotNull Color secondaryColor, float alpha) {
        block30: {
            block29: {
                block28: {
                    block26: {
                        block24: {
                            block25: {
                                block22: {
                                    EnumHolder135 = var14_12 = ((long)a << 32 | (long)a << 56 >>> 32 | (long)a << 40 >>> 40) ^ Icon.a;
                                    Proxy = EnumHolder135 ^ 121456242734190L;
                                    var16_13 = (int)(Proxy >>> 32);
                                    var17_14 = (int)(Proxy << 32 >>> 48);
                                    var18_15 = (int)(Proxy << 48 >>> 48);
                                    ShaderManager = EnumHolder135 ^ 37334126610443L;
                                    var19_16 = (int)(ShaderManager >>> 48);
                                    var20_17 = (int)(ShaderManager << 16 >>> 48);
                                    var21_18 = (int)(ShaderManager << 32 >>> 32);
                                    var22_19 = EnumHolder135 ^ 140595517335879L;
                                    var24_20 = EnumHolder135 ^ 56275311412519L;
                                    Internal36 = ReflectionInterop.a("A", (long)-4907514278552274913L, (long)var14_12);
                                    Intrinsics.checkNotNullParameter(stack, (String)Icon.a("b", (int)12100, (long)(2703771964039115530L ^ var14_12)));
                                    var26_21 = Internal36;
                                    Intrinsics.checkNotNullParameter(primaryColor, (String)Icon.a("b", (int)30997, (long)(7910900310429951316L ^ var14_12)));
                                    Intrinsics.checkNotNullParameter(secondaryColor, (String)Icon.a("b", (int)6610, (long)(4675622506441475487L ^ var14_12)));
                                    var27_22 = x + (double)0.5f;
                                    var29_23 = y + (double)WatermarkWidget.0f;
                                    var31_24 = Mc.H((short)var19_16, (short)var20_17, var21_18).getWindow().getScaleFactor();
                                    try {
                                        block23: {
                                            try {
                                                try {
                                                    try {
                                                        ReflectionUtil156 = this;
                                                        if (var26_21 != false) break block22;
                                                        if (ReflectionUtil156.k != var31_24) break block23;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-4967346685810521794L, (long)var14_12);
                                                    }
                                                    EnumHolder137 = this;
                                                    ReflectionUtil157 = var26_21;
                                                    if (a >= 0) {
                                                        if (ReflectionUtil157 != false) break block24;
                                                    }
                                                    ** GOTO lbl61
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4967346685810521794L, (long)var14_12);
                                                }
                                                if (EnumHolder137.o != null) break block25;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-4967346685810521794L, (long)var14_12);
                                            }
                                        }
                                        this.k = var31_24;
                                        ReflectionUtil156 = this;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw ReflectionInterop.a("A", (Object)v10, (long)-4967346685810521794L, (long)var14_12);
                                    }
                                }
                                ReflectionUtil156.Q(this.w * this.k, var16_13, this.j * this.k, var17_14, (short)var18_15);
                            }
                            EnumHolder137 = this;
                        }
                        try {
                            block27: {
                                try {
                                    try {
                                        try {
                                            ReflectionUtil157 = var26_21;
lbl61:
                                            // WatermarkWidget sources

                                            if (ReflectionUtil157 != false) break block26;
                                            if (EnumHolder137.w != (int)Math.ceil(renderWidth)) break block27;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw ReflectionInterop.a("A", (Object)v11, (long)-4967346685810521794L, (long)var14_12);
                                        }
                                        EnumHolder137 = this;
                                        v12 /* !! */  = (int)var26_21;
                                        if (a < 0) break block28;
                                        if (v12 /* !! */  != 0) break block26;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw ReflectionInterop.a("A", (Object)v13, (long)-4967346685810521794L, (long)var14_12);
                                    }
                                    v14 /* !! */  = EnumHolder137.j;
                                    if (a > 0) {
                                        if (v14 /* !! */  == (int)Math.ceil(renderHeight)) break block29;
                                    }
                                    ** GOTO lbl97
                                }
                                catch (NumberFormatException v15) {
                                    throw ReflectionInterop.a("A", (Object)v15, (long)-4967346685810521794L, (long)var14_12);
                                }
                            }
                            this.w = (int)Math.ceil(renderWidth);
                            this.j = (int)Math.ceil(renderHeight);
                            EnumHolder137 = this;
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)-4967346685810521794L, (long)var14_12);
                        }
                    }
                    v12 /* !! */  = this.w;
                }
                EnumHolder137.Q(v12 /* !! */ , var16_13, this.j, var17_14, (short)var18_15);
            }
            try {
                v17 = this.o;
                Intrinsics.checkNotNull(v17);
                RenderUtil.M(RenderUtil.E, stack, v17, (float)var27_22, (float)var29_23, (float)Math.ceil(renderWidth), (float)Math.ceil(renderHeight), RenderUtil.E.e(var22_19, primaryColor, alpha * ((float)primaryColor.getAlpha() / 255.0f)), RenderUtil.E.e(var22_19, secondaryColor, alpha * ((float)primaryColor.getAlpha() / 255.0f)), RenderUtil.E.e(var22_19, primaryColor, alpha * ((float)primaryColor.getAlpha() / 255.0f)), RenderUtil.E.e(var22_19, secondaryColor, alpha * ((float)primaryColor.getAlpha() / 255.0f)), 0.0f, 0.0f, 0.0f, var24_20, 0.0f, false, (int)Icon.b("x", (int)17840, (long)(2680889292568523645L ^ var14_12)), null);
                v14 /* !! */  = (int)var26_21;
lbl97:
                // WatermarkWidget sources

                if (a >= 0) {
                    if (v14 /* !! */  == 0) break block30;
                    v14 /* !! */  = 4;
                }
                ReflectionInterop.a("A", (Object)new int[v14 /* !! */ ], (long)-4900204686746421179L, (long)var14_12);
            }
            catch (NumberFormatException v18) {
                throw ReflectionInterop.a("A", (Object)v18, (long)-4967346685810521794L, (long)var14_12);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static void J(Icon var0, Matrix3x2f var1Fixall, double var2_2, double var4_3, float var6_4, float var7_5, Color var8_6, Color var9_7, float var10_8, long var11_9, int var13_10, Object var14_11) {
        block23: {
            block25: {
                block24: {
                    block21: {
                        block22: {
                            block19: {
                                block20: {
                                    block17: {
                                        block18: {
                                            block15: {
                                                block16: {
                                                    EnumHolder135 = (var11_9 = Icon.a ^ var11_9) ^ 110784532290340L;
                                                    var15_12 = (int)(EnumHolder135 >>> 32);
                                                    var16_13 = (int)(EnumHolder135 << 32 >>> 56);
                                                    var17_14 = (int)(EnumHolder135 << 40 >>> 40);
                                                    var18_15 = ReflectionInterop.a("A", (long)7476663543861733964L, (long)var11_9);
                                                    try {
                                                        Proxy = var13_10 & Icon.b("x", (int)2973, (long)(7281571832660320681L ^ var11_9));
                                                        if (var18_15 == false) break block15;
                                                        if (Proxy == 0) break block16;
                                                    }
                                                    catch (NumberFormatException ShaderManager) {
                                                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)7488188864129406405L, (long)var11_9);
                                                    }
                                                    var6_4 = var0.w;
                                                }
                                                Proxy = var13_10 & Icon.b("x", (int)26991, (long)(3234230580980581208L ^ var11_9));
                                            }
                                            try {
                                                Internal36 = var18_15;
                                                if (var11_9 >= 0L) {
                                                    if (Internal36 == false) break block17;
                                                    if (Proxy == 0) break block18;
                                                }
                                                ** GOTO lbl34
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)7488188864129406405L, (long)var11_9);
                                            }
                                            var7_5 = var0.j;
                                        }
                                        Proxy = var13_10 & Icon.b("x", (int)4806, (long)(1098304448350976245L ^ var11_9));
                                    }
                                    try {
                                        Internal36 = var18_15;
lbl34:
                                        // WatermarkWidget sources

                                        if (var11_9 >= 0L) {
                                            if (Internal36 == false) break block19;
                                            if (Proxy == 0) break block20;
                                        }
                                        ** GOTO lbl49
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)7488188864129406405L, (long)var11_9);
                                    }
                                    EnumHolder137 = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)Icon.a("b", (int)552, (long)(2592901204674822803L ^ var11_9)));
                                    var8_6 = EnumHolder137;
                                }
                                Proxy = var13_10 & Icon.b("x", (int)10155, (long)(8900840573074623902L ^ var11_9));
                            }
                            try {
                                Internal36 = var18_15;
lbl49:
                                // WatermarkWidget sources

                                if (Internal36 == false) break block21;
                                if (Proxy == 0) break block22;
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)7488188864129406405L, (long)var11_9);
                            }
                            var9_7 = var8_6;
                        }
                        Proxy = var13_10 & Icon.b("x", (int)1411, (long)(1414436608408711089L ^ var11_9));
                    }
                    if (Proxy != 0) {
                        var10_8 = 1.0f;
                    }
                    try {
                        try {
                            var0.l(var1Fixall, var15_12, var2_2, var4_3, var6_4, var7_5, var8_6, (byte)var16_13, var17_14, var9_7, var10_8);
                            if (ReflectionInterop.a("A", (long)7493600739364070036L, (long)var11_9) != null) break block23;
                            if (var18_15 == false) break block24;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)7488188864129406405L, (long)var11_9);
                        }
                        ItemUtil10 = false;
                        break block25;
                    }
                    catch (NumberFormatException v10) {
                        throw ReflectionInterop.a("A", (Object)v10, (long)7488188864129406405L, (long)var11_9);
                    }
                }
                ItemUtil10 = true;
            }
            ReflectionInterop.a("A", (boolean)ItemUtil10, (long)7463341910367014051L, (long)var11_9);
        }
    }

    private final void x(long l10) {
        block13: {
            Icon fs2;
            block12: {
                String string;
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                block11: {
                    block10: {
                        long l11 = (l10 = a ^ l10) ^ 0x30B5036299C5L;
                        n12 = (int)(l11 >>> 48);
                        n11 = (int)(l11 << 16 >>> 48);
                        n10 = (int)(l11 << 32 >>> 32);
                        callSite = ReflectionInterop.a("A", (long)-1573145493020366383L, (long)l10);
                        try {
                            Identifier identifier;
                            try {
                                if (callSite != false || (identifier = this.o) == null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1522672145128974096L, (long)l10);
                            }
                            string = identifier.getNamespace();
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1522672145128974096L, (long)l10);
                        }
                    }
                    string = null;
                }
                try {
                    try {
                        try {
                            if (!Intrinsics.areEqual(string, Icon.a("b", (int)17697, (long)(0x34A61B3E4CA208A5L ^ l10)))) break block12;
                            fs2 = this;
                            if (callSite != false) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1522672145128974096L, (long)l10);
                        }
                        if (fs2.o == null) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1522672145128974096L, (long)l10);
                    }
                    TextureManager textureManager = Mc.H((short)n12, (short)n11, n10).getTextureManager();
                    Identifier identifier = this.o;
                    Intrinsics.checkNotNull(identifier);
                    textureManager.destroyTexture(identifier);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1522672145128974096L, (long)l10);
                }
            }
            fs2 = this;
        }
        fs2.o = null;
    }

    public static void s(boolean bl2) {
        F = bl2;
    }

    public static boolean T() {
        return F;
    }

    public static boolean J() {
        boolean bl2 = Icon.T();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Icon.a(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Icon.a = KeyCombiner.a(7298654329889155360L, 8789402301894728567L, MethodHandles.lookup().lookupClass()).a(225246590586247L);
                        var20 = Icon.a ^ 43238719956874L;
                        Icon.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)7056908359285148383L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "B\u00ae\u00cd\u00ee#\u00d0\u0085\u000bH\u00fb&'g\u0081l\u00ed\u0012\u00fb\u0090\u00b7\u00df\u0093\u00c9\n\u00bd\u008c9e\u0003\u00ed%\u007f\u0010\u00ba\u0097\u00d23!\u00e9\u00dbR\u00ab[OBFSTR\u00b7nR\u0086\u0018bD\u008a\t@\u0099\u00c7\u00e6\u00f9\u0019\u00fb\u00bej\u00c59\u00a0S\u00dfl\u00e6\u00f1x/\u0013\u0010!\u0010\u009b\u00a9a[\u00e1\u00e51=\u00e0\u0097\u00d5c\u001a\u0099\u0018\u0084\u00d4`\u00f6\u00f59\u00fb;1oP\u0096\u009a}hy\u0001Ms\u00ad\r\u00fc\u00e7h\u00101\n\b\u00bfo~\u001f&\u00d5n\u00bbd\u00c1\u0005\u0095\u009d0\u00e4Y\u00d3\t\u00cd\u00fc\u0007\u0019\u00b7\u00e6\u001a\\\u00c6\u00b0B+\u00b7l\u00b6\u0012\u00e3\u0013x\u00b0w.\u0002\u00db0\u00b5\u00d5\u0081\u0086\u00e3\u00fb\"rH#\u008c\u00d9\u00cb\u00c4\u0007NV<\u00e8\u0010\u00b0\u00d2A\u001e\u0098cX\u0098C@+\u0017\u0017B\u0091\u00f1";
                        var17_6 = "B\u00ae\u00cd\u00ee#\u00d0\u0085\u000bH\u00fb&'g\u0081l\u00ed\u0012\u00fb\u0090\u00b7\u00df\u0093\u00c9\n\u00bd\u008c9e\u0003\u00ed%\u007f\u0010\u00ba\u0097\u00d23!\u00e9\u00dbR\u00ab[OBFSTR\u00b7nR\u0086\u0018bD\u008a\t@\u0099\u00c7\u00e6\u00f9\u0019\u00fb\u00bej\u00c59\u00a0S\u00dfl\u00e6\u00f1x/\u0013\u0010!\u0010\u009b\u00a9a[\u00e1\u00e51=\u00e0\u0097\u00d5c\u001a\u0099\u0018\u0084\u00d4`\u00f6\u00f59\u00fb;1oP\u0096\u009a}hy\u0001Ms\u00ad\r\u00fc\u00e7h\u00101\n\b\u00bfo~\u001f&\u00d5n\u00bbd\u00c1\u0005\u0095\u009d0\u00e4Y\u00d3\t\u00cd\u00fc\u0007\u0019\u00b7\u00e6\u001a\\\u00c6\u00b0B+\u00b7l\u00b6\u0012\u00e3\u0013x\u00b0w.\u0002\u00db0\u00b5\u00d5\u0081\u0086\u00e3\u00fb\"rH#\u008c\u00d9\u00cb\u00c4\u0007NV<\u00e8\u0010\u00b0\u00d2A\u001e\u0098cX\u0098C@+\u0017\u0017B\u0091\u00f1".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Icon.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0092V\rT\u00dd\u00a30\u00e4\u00c0\u00b9\u00a2m\u00c923\u0003\u00af\u00e9D\u00c2vd\u00ccU\u0010\u00ddCB\u001a;&\u0004j\u0095\u0018l\u00b8@\r\b2";
                            var17_6 = "\u0092V\rT\u00dd\u00a30\u00e4\u00c0\u00b9\u00a2m\u00c923\u0003\u00af\u00e9D\u00c2vd\u00ccU\u0010\u00ddCB\u001a;&\u0004j\u0095\u0018l\u00b8@\r\b2".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Icon.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                Icon.b = var18_3;
                Icon.c = new String[10];
                Icon.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "C<F\u0005wPNR\u0083e\u00ea\u001dp\u001c`1|\u009e\u00b1\u008c\u00d9\u00c1r\u00ec\u00d7q;\u0002$\\\OBFSTR";
                var5_15 = "C<F\u0005wPNR\u0083e\u00ea\u001dp\u001c`1|\u009e\u00b1\u008c\u00d9\u00c1r\u00ec\u00d7q;\u0002$\\\OBFSTR".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0092=\u00a9\u00ae\u00b7\u00f3\u00f8'T\u00b0,\u008eVA\u0000\u00ec";
                    var5_15 = "\u0092=\u00a9\u00ae\u00b7\u00f3\u00f8'T\u00b0,\u008eVA\u0000\u00ec".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        Icon.e = var6_12;
        Icon.f = new Integer[6];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x269B;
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
                throw new RuntimeException("su/catlean/Icon", exception);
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
            Icon.c[n11] = Icon.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Icon.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Icon" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xC1F;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Icon", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Icon.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Icon.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Icon" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Icon.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Icon.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

