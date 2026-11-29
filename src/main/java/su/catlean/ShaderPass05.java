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

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ShaderPass05
implements DynamicUniformStorage.Uploadable {
    @NotNull
    private final Vec2f C;
    @NotNull
    private final Vec2f c;
    private final float v;
    private final float G;
    @NotNull
    private final Matrix4f z;
    @NotNull
    private final Color b;
    private static final long a;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public ShaderPass05(@NotNull Vec2f texelSize, long a10, @NotNull Vec2f direction, float radius, float glowAlpha, @NotNull Matrix4f matrix, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(texelSize, (String)((Object)ShaderPass05.a("j", (int)13030, (long)(0x4F1F471DB64CFB10L ^ a10))));
        Intrinsics.checkNotNullParameter(direction, (String)((Object)ShaderPass05.a("j", (int)25553, (long)(0x7AC2FD7280BC2A2BL ^ a10))));
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)ShaderPass05.a("j", (int)28899, (long)(0x1F3351ACE3F93913L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ShaderPass05.a("j", (int)16452, (long)(0x16B5DB9D561409B0L ^ a10))));
        this.C = texelSize;
        this.c = direction;
        this.v = radius;
        this.G = glowAlpha;
        this.z = matrix;
        this.b = color;
    }

    @NotNull
    public final Vec2f z() {
        return this.C;
    }

    @NotNull
    public final Vec2f T() {
        return this.c;
    }

    public final float V() {
        return this.v;
    }

    public final float k() {
        return this.G;
    }

    @NotNull
    public final Matrix4f I() {
        return this.z;
    }

    @NotNull
    public final Color Q() {
        return this.b;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x29051CF64048L;
        long l12 = l11 ^ 0x36E0EB76BE70L;
        long l13 = l11 ^ 0x45D2E02EC2F0L;
        long l14 = l11 ^ 0x4F6DE70E34DBL;
        long l15 = l11 ^ 0x45DDB063AE62L;
        long cfr_ignored_0 = 0x6F9DAD01189C8166L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.C.x, this.C.y).putVec2(this.c.x, this.c.y).putFloat(this.v).putFloat(this.G).putMat4f((Matrix4fc)this.z).putVec4(RenderUtil.E.H(this.b, l14), RenderUtil.E.L(l15, this.b), RenderUtil.E.M(l12, this.b), RenderUtil.E.D(l13, this.b));
    }

    @NotNull
    public final Vec2f O() {
        return this.C;
    }

    @NotNull
    public final Vec2f H() {
        return this.c;
    }

    public final float F() {
        return this.v;
    }

    public final float s() {
        return this.G;
    }

    @NotNull
    public final Matrix4f L() {
        return this.z;
    }

    @NotNull
    public final Color r() {
        return this.b;
    }

    @NotNull
    public final ShaderPass05 I(@NotNull Vec2f texelSize, long a10, @NotNull Vec2f direction, float radius, float glowAlpha, @NotNull Matrix4f matrix, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0x3AAEDACEE09EL;
        Intrinsics.checkNotNullParameter(texelSize, (String)((Object)ShaderPass05.a("j", (int)2895, (long)(0x33BFC96C0E3EA6A2L ^ a10))));
        Intrinsics.checkNotNullParameter(direction, (String)((Object)ShaderPass05.a("j", (int)7844, (long)(0x12751299ABF03343L ^ a10))));
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)ShaderPass05.a("j", (int)24230, (long)(0x7C737538C0F87346L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ShaderPass05.a("j", (int)24104, (long)(0x79676ACD8CE173C0L ^ a10))));
        return new ShaderPass05(texelSize, l10, direction, radius, glowAlpha, matrix, color);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass05 N(ShaderPass05 var0, Vec2f var1Fixall, Vec2f var2_2, float var3_3, float var4_4, long var5_5, Matrix4f var7_6, Color var8_7, int var9_8, Object var10_9) {
        block22: {
            block23: {
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        block14: {
                                            block15: {
                                                var11_10 = (var5_5 = ShaderPass05.a ^ var5_5) ^ 111666270338629L;
                                                var13_11 = ReflectionInterop.a("A", (long)-324614688073607868L, (long)var5_5);
                                                try {
                                                    EnumHolder135 = var9_8 & 1;
                                                    if (var13_11 == null) break block14;
                                                    if (EnumHolder135 == 0) break block15;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw new NumberFormatException();
                                                }
                                                var1Fixall = var0.C;
                                            }
                                            EnumHolder135 = var9_8 & WatermarkWidget;
                                        }
                                        try {
                                            ShaderManager = var13_11;
                                            if (var5_5 > 0L) {
                                                if (ShaderManager == null) break block16;
                                                if (EnumHolder135 == 0) break block17;
                                            }
                                            ** GOTO lbl34
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var2_2 = var0.c;
                                    }
                                    EnumHolder135 = var9_8 & 4;
                                }
                                try {
                                    ShaderManager = var13_11;
lbl34:
                                    // WatermarkWidget sources

                                    if (var5_5 >= 0L) {
                                        if (ShaderManager == null) break block18;
                                        if (EnumHolder135 == 0) break block19;
                                    }
                                    ** GOTO lbl49
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var3_3 = var0.v;
                            }
                            EnumHolder135 = var9_8 & ShaderPass05.b("d", (int)11141, (long)(9187591795732142043L ^ var5_5));
                        }
                        try {
                            ShaderManager = var13_11;
lbl49:
                            // WatermarkWidget sources

                            if (var5_5 > 0L) {
                                if (ShaderManager == null) break block20;
                                if (EnumHolder135 == 0) break block21;
                            }
                            ** GOTO lbl64
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var0.G;
                    }
                    EnumHolder135 = var9_8 & ShaderPass05.b("d", (int)2858, (long)(4470672754524813169L ^ var5_5));
                }
                try {
                    ShaderManager = var13_11;
lbl64:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block22;
                    if (EnumHolder135 == 0) break block23;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var7_6 = var0.z;
            }
            EnumHolder135 = var9_8 & ShaderPass05.b("d", (int)21648, (long)(326242533246904522L ^ var5_5));
        }
        if (EnumHolder135 != 0) {
            var8_7 = var0.b;
        }
        return var0.I(var1Fixall, var11_10, var2_2, var3_3, var4_4, var7_6, var8_7);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4B389B71807AL;
        Color color = this.b;
        Matrix4f matrix4f = this.z;
        float f10 = this.G;
        float f11 = this.v;
        Vec2f vec2f = this.c;
        Vec2f vec2f2 = this.C;
        long cfr_ignored_0 = 0x415D6BA6DB5DBECBL ^ l10;
        long cfr_ignoredFixall = 0x21BF080843618CB5L ^ l10;
        long cfr_ignored_2 = 0x4E574EA3EC34B29CL ^ l10;
        long cfr_ignored_3 = 0x6B1A4383D31FEF07L ^ l10;
        long cfr_ignored_4 = 0x26FAA57C45BCE352L ^ l10;
        long cfr_ignored_5 = 0xCED8FAA825D0922L ^ l10;
        return "UniformData(texelSize=" + vec2f2 + ", direction=" + vec2f + ", radius=" + f11 + ", glowAlpha=" + f10 + ", matrix=" + matrix4f + ", color=" + color + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x6F14F95AFD6EL;
        int n10 = this.C.hashCode();
        long cfr_ignored_0 = 0x397B08725148F9FFL ^ l10;
        n10 = n10 * 31 + this.c.hashCode();
        long cfr_ignoredFixall = 0x52423414C9F51063L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.v);
        long cfr_ignored_2 = 0x52423414C9F51063L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.G);
        long cfr_ignored_3 = 0x52423414C9F51063L ^ l10;
        n10 = n10 * 31 + this.z.hashCode();
        long cfr_ignored_4 = 0x52423414C9F51063L ^ l10;
        n10 = n10 * 31 + this.b.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block46: {
            block47: {
                CallSite callSite;
                block44: {
                    ShaderPass05 a92;
                    block45: {
                        block42: {
                            block43: {
                                block40: {
                                    block41: {
                                        block38: {
                                            block39: {
                                                block36: {
                                                    block37: {
                                                        Object object;
                                                        block34: {
                                                            block35: {
                                                                block32: {
                                                                    block33: {
                                                                        long l10 = a ^ 0x6F99ABBC1901L;
                                                                        callSite = ReflectionInterop.a("A", (long)-7198278204242071008L, (long)l10);
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (callSite == null) break block32;
                                                                                if (object != other) break block33;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            return true;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    object = other;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite == null) break block34;
                                                                        if (object instanceof ShaderPass05) break block35;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    return false;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            object = other;
                                                        }
                                                        a92 = (ShaderPass05)object;
                                                        try {
                                                            try {
                                                                n10 = Intrinsics.areEqual(this.C, a92.C);
                                                                if (callSite == null) break block36;
                                                                if (n10 != 0) break block37;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return false;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    n10 = Intrinsics.areEqual(this.c, a92.c);
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block38;
                                                        if (n10 != 0) break block39;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return false;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            n10 = Float.compare(this.v, a92.v);
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block40;
                                                if (n10 == 0) break block41;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    n10 = Float.compare(this.G, a92.G);
                                }
                                try {
                                    try {
                                        if (callSite == null) break block42;
                                        if (n10 == 0) break block43;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n10 = Intrinsics.areEqual(this.z, a92.z) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite == null) break block44;
                                if (n10 != 0) break block45;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = Intrinsics.areEqual(this.b, a92.b) ? 1 : 0;
                }
                try {
                    try {
                        if (callSite == null) break block46;
                        if (n10 != 0) break block47;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ShaderPass05.a = KeyCombiner.a(6694839067599580913L, 5471967915780403498L, MethodHandles.lookup().lookupClass()).a(72684421495643L);
                        ShaderPass05.f = new HashMap<K, V>(13);
                        var11 = ShaderPass05.a ^ 25643361303301L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "q\u00ad\u00c3\u0080\u00bf\u0086V\u007f\u0018>o%-WatermarkWidget\u0086\u008b(#\u00bc\u00a8\f\u0083\u00c6H\u00d9\u00a7]RT\u00b9\u00fb\u00fc0\u0014J_W8oe\u00b0z3\u001f\u0019\u00ff>\u00c5\u008f\u00c8ms\u00af\t\u00c4\u00b6\u0013 \u0016\u00d2d\u00dbx\fxJ,\t{\u001b\u00b5\u00ff\u0088\u00fc\u001c\u0010\u00fab\u00f4q$\u00d3\u00a9\u0093>\u0010\u0093C\u00e7\u00aa\u0010\u00a3\u00cc'\u008b\u00dd\u00d0\u00d9rp\u00cd1\u0089\b!\u00e2\u00b6\u0010\u00b4\u00e0\u00c6\u0013\u0086i]M-\u00a1V\u00df#x\u0090\u00cf\u0018\u00bd\u00be\u0017\u00ea\u00ae\u00b8\u0087\u00ba\u0014\u00c6\u00aa\u00bd\u00d5\u00eb\u0086|e\u00de\u0084S\u00ff \u00a9\u00c2 \u0018]\u008e\u00bf\u00d9\u0000\u001c\u00a3UO\u00fb^\u00ce\b^\u00a7)[[\u00a4}\u00ba\u009cc\u00df\u00c5\u00f2\u0010\npS\u00ff\u0018\u00ad\u00bfSZ\u0004\u00ee'\u00fb\u00fa\u00ad>&\r{\u008ddFXyZ\u00a2\u00ca\u008b^\u0010v\u009e\u008a\u00a4\u0088cMX,R|\u00fc/\u00e0\u00fa\u00de {\u00fb\u00ac.+}\u00b8\u00ecUck\u00d1&\u00d9\u00c6+\u0005\u00c0\u00fc\u0004`\u00e6}\u00b6\u00bf\u00c3\u0007\u0080\u009d(\u00edG &\u00a2\u00ce\u00ac!;3\u00b8\u0087\u0019\u001c5\u00f8\u0090R\u00ba<\u008711\u00f48~\u00f5\u00e7\u00b3i\u001f\u00ef\u0097J%\u0010*\u00db\u007f\u0017\u009e_\u00f3\u0005\u00faNL\u00be\u009e0q\u00d0\u0018L\u0015\u00d5K\u0010h~k\u00a4U\u00ec\u0001\u00c5\u00e5%S\u00b0=\u008d*\u0006\u00a6\u0007\u0090";
                        var19_6 = "q\u00ad\u00c3\u0080\u00bf\u0086V\u007f\u0018>o%-WatermarkWidget\u0086\u008b(#\u00bc\u00a8\f\u0083\u00c6H\u00d9\u00a7]RT\u00b9\u00fb\u00fc0\u0014J_W8oe\u00b0z3\u001f\u0019\u00ff>\u00c5\u008f\u00c8ms\u00af\t\u00c4\u00b6\u0013 \u0016\u00d2d\u00dbx\fxJ,\t{\u001b\u00b5\u00ff\u0088\u00fc\u001c\u0010\u00fab\u00f4q$\u00d3\u00a9\u0093>\u0010\u0093C\u00e7\u00aa\u0010\u00a3\u00cc'\u008b\u00dd\u00d0\u00d9rp\u00cd1\u0089\b!\u00e2\u00b6\u0010\u00b4\u00e0\u00c6\u0013\u0086i]M-\u00a1V\u00df#x\u0090\u00cf\u0018\u00bd\u00be\u0017\u00ea\u00ae\u00b8\u0087\u00ba\u0014\u00c6\u00aa\u00bd\u00d5\u00eb\u0086|e\u00de\u0084S\u00ff \u00a9\u00c2 \u0018]\u008e\u00bf\u00d9\u0000\u001c\u00a3UO\u00fb^\u00ce\b^\u00a7)[[\u00a4}\u00ba\u009cc\u00df\u00c5\u00f2\u0010\npS\u00ff\u0018\u00ad\u00bfSZ\u0004\u00ee'\u00fb\u00fa\u00ad>&\r{\u008ddFXyZ\u00a2\u00ca\u008b^\u0010v\u009e\u008a\u00a4\u0088cMX,R|\u00fc/\u00e0\u00fa\u00de {\u00fb\u00ac.+}\u00b8\u00ecUck\u00d1&\u00d9\u00c6+\u0005\u00c0\u00fc\u0004`\u00e6}\u00b6\u00bf\u00c3\u0007\u0080\u009d(\u00edG &\u00a2\u00ce\u00ac!;3\u00b8\u0087\u0019\u001c5\u00f8\u0090R\u00ba<\u008711\u00f48~\u00f5\u00e7\u00b3i\u001f\u00ef\u0097J%\u0010*\u00db\u007f\u0017\u009e_\u00f3\u0005\u00faNL\u00be\u009e0q\u00d0\u0018L\u0015\u00d5K\u0010h~k\u00a4U\u00ec\u0001\u00c5\u00e5%S\u00b0=\u008d*\u0006\u00a6\u0007\u0090".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ShaderPass05.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00fa\u009b\t\u00e8\t\u001cZ\u001e\u0003\u000f>\u00a8\u0012\u009f\u00d6D&\u00ae\u000f-4\rX\u001b\u0018\u00d8\u0089)\u00ef\u00ed\u00ec\u0093\u00d3S\u00c5\u00a4\u00fb\u00bb\u0090}\u009aq\u00fe\u0019\u009a\u0097\u001e\u00cd\u00e1";
                            var19_6 = "\u00fa\u009b\t\u00e8\t\u001cZ\u001e\u0003\u000f>\u00a8\u0012\u009f\u00d6D&\u00ae\u000f-4\rX\u001b\u0018\u00d8\u0089)\u00ef\u00ed\u00ec\u0093\u00d3S\u00c5\u00a4\u00fb\u00bb\u0090}\u009aq\u00fe\u0019\u009a\u0097\u001e\u00cd\u00e1".length();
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
                            var20_3[var18_4++] = ShaderPass05.a(var21_9).intern();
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
                ShaderPass05.d = var20_3;
                ShaderPass05.e = new String[15];
                ShaderPass05.i = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u0000J\u00ed\u000b?\u00b9i\u00acJ\u00b22z\u0094\u00d7K\u00de\u00d8\u00d2\u00b1#\u00bc[\t\u00c6";
                var5_15 = "\u0000J\u00ed\u000b?\u00b9i\u00acJ\u00b22z\u0094\u00d7K\u00de\u00d8\u00d2\u00b1#\u00bc[\t\u00c6".length();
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
                    var4_14 = "\u00db=\u0016)\f\u00996\u009b\u00ba\u00c5u\u0003\u000f*\u00c8\u0007";
                    var5_15 = "\u00db=\u0016)\f\u00996\u009b\u00ba\u00c5u\u0003\u000f*\u00c8\u0007".length();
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
        ShaderPass05.g = var6_12;
        ShaderPass05.h = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2DCB;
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
                throw new RuntimeException("su/catlean/ShaderPass05", exception);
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
            ShaderPass05.e[n11] = ShaderPass05.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass05.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6BE;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/ShaderPass05", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass05.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass05.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass05.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass05.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

