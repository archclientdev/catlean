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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn43;

public final class PearlPhaseEsp
extends ModuleBase {
    @NotNull
    public static final PearlPhaseEsp A;
    static final KProperty[] q;
    @NotNull
    private static final LambdaFn33 Y;
    @NotNull
    private static final LambdaFn43 d;
    @NotNull
    private static final LambdaFn43 Q;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;

    private PearlPhaseEsp(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x3387CD3A7694L;
        long cfr_ignored_0 = 0x17257D4A5FCA583EL ^ l10;
        super(l11, "pearl-phase-esp", CategoryRegistry.W(), null, 4, null);
    }

    private final float p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5270675E49FAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Y.k((short)n10, this, q[0], (short)n11, n12)).floatValue();
    }

    private final Color K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4738D6168B7CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)d.k((short)n10, this, q[1], (short)n11, n12);
    }

    private final Color L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x38CE3C9A686EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)Q.k((short)n10, this, q[WatermarkWidget], (short)n11, n12);
    }

    @Flow
    private final void A(Render3DEvent render3DEvent) {
        int n10;
        long l10;
        long l11;
        long l12;
        long l13;
        block12: {
            block11: {
                boolean bl2;
                block10: {
                    long l14;
                    long l15 = l14 = b ^ 0x6AF9827C6D27L;
                    long l16 = l15 ^ 0x3421630C4CADL;
                    int n11 = (int)(l16 >>> 48);
                    int n12 = (int)(l16 << 16 >>> 32);
                    int n13 = (int)(l16 << 48 >>> 48);
                    long l17 = l15 ^ 0x543AB1890918L;
                    l13 = l15 ^ 0x28824DF09887L;
                    l12 = l15 ^ 0x6C0DEE1E4FCCL;
                    long l18 = l15 ^ 0x6DB44086860AL;
                    l11 = l15 ^ 0xC2B8CC93F03L;
                    l10 = l15 ^ 0x1A90556455C2L;
                    n10 = 0;
                    try {
                        try {
                            bl2 = Mc.f(l17).isOnGround();
                            if (n10 != 0) break block10;
                            if (bl2) {
                            }
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = Mc.i((char)n11, n12, (short)n13).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(l18, (Entity)Mc.f(l17)).add(0.0, 0.21, 0.0)))).isReplaceable();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (bl2) break block12;
            }
            return;
        }
        Map map = this.s(l10);
        for (Map.Entry entry : map.entrySet()) {
            ProjectionUtil.Y(ProjectionUtil.A, (Box)entry.getKey(), (Color)entry.getValue(), null, 4, null, l12);
            ProjectionUtil.B(ProjectionUtil.A, (Box)entry.getKey(), RenderUtil.E.e(l13, (Color)entry.getValue(), 1.0f), null, 4, null, l11);
            if (n10 == 0) continue;
        }
    }

    private final Map s(long l10) {
        Map map;
        block5: {
            long l11 = l10 = b ^ l10;
            long l12 = l11 ^ 0x61AAFF1B7F5AL;
            int n10 = (int)(l12 >>> 48);
            int n11 = (int)(l12 << 16 >>> 32);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x1B12D9E3AEFL;
            long l14 = l11 ^ 0x5FF25403E5F7L;
            long l15 = l11 ^ 0x354C0FC7C463L;
            long l16 = l11 ^ 0x4ABAE54B2771L;
            Map map2 = new LinkedHashMap();
            Iterator iterator2 = Mc.i((char)n10, n11, (short)n12).getBlockCollisions((Entity)Mc.f(l13), Mc.f(l13).getBoundingBox().expand((double)this.p(l14), 0.0, (double)this.p(l14)).withMinY(Mc.f(l13).getY() + 0.21).withMaxY(Mc.f(l13).getY() + 0.21)).iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)4043115388845556454L, (long)l10);
            while (iterator2.hasNext()) {
                Color color;
                Box box;
                block7: {
                    block6: {
                        Object t10 = iterator2.next();
                        Intrinsics.checkNotNullExpressionValue(t10, (String)((Object)PearlPhaseEsp.b("v", (int)27541, (long)(0x3628FEE2FE7BAC1EL ^ l10))));
                        VoxelShape voxelShape = (VoxelShape)t10;
                        try {
                            try {
                                map = map2;
                                if (callSite != false) break block5;
                                Box box2 = voxelShape.getBoundingBox().withMaxY(voxelShape.getBoundingBox().minY);
                                box = box2;
                                Intrinsics.checkNotNullExpressionValue(box2, (String)((Object)PearlPhaseEsp.b("v", (int)20072, (long)(0x1C5463A6A8E509E6L ^ l10))));
                                if (!Mc.i((char)n10, n11, (short)n12).getBlockState(BlockPos.ofFloored((Position)((Position)voxelShape.getBoundingBox().getCenter())).down()).isReplaceable()) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            color = this.L(l15);
                            break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    color = this.K(l16);
                }
                map.put(box, color);
                if (callSite == false) continue;
            }
            map = map2;
        }
        return map;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PearlPhaseEsp.b = KeyCombiner.a(-1587878162163100493L, 4213104142086877144L, MethodHandles.lookup().lookupClass()).a(186331368632711L);
                        EnumHolder135 = var20 = PearlPhaseEsp.b ^ 44122317432451L;
                        Proxy = EnumHolder135 ^ 85183734467435L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 137274027301889L;
                        var27_5 = EnumHolder135 ^ 33634458115380L;
                        PearlPhaseEsp.f = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[12];
                        var16_9 = 0;
                        var15_10 = "\u00e8\u00e6\u00c6L\u00ec\u00f7\u0082\u0081\u0013\r\u00b6.\u00c2\u00b8\u00fbZ C`\u008d\"\u000f+u\u0014\u00d0\u0015#\u00ebh\u00e6\u00d1\u008fG\u00cfIc\u0090e\u0013?\u0085a\u0095\u000e\u00e2\u00ebc\u00a7 N\u00edf \u00d6G\u00c7\u00af\u0088\u001cL\u00ff\u00d77\u00ee\u00c3\u0099\u00d0+\u00f4\u00b1C\u0016D\u00f0\u000b\u00fbZ\u00f4\u00ac\u00c3G8/\u009b\u00f2\u0017\u00bfv5\u0085\u00e7\u00d9\u00d2\u0013\u00a7&\u008c\u008e\u00e9\u00eb\u00be\u00e1R\u00e82\u00ac9.\u00b2\u00b0\u00c3\u00a83\u00c1\u00c3Ab\u0090\u000fd\u00b3\u00f4\u00bb\u0085\u0006\u00f1\u00fc\u0012\u00e3_\u00ee{\u001d\u00e9P)\b\u00af\u0010}\u00c1\u00c6I\u00ceM\u00f1\u0002\u008b)@\u0090\u00aa\u00ed\b\u0089 \u00921qH\u00b83)RR\u0097\u000b\u000f7Iey\u00a8./\u00ae\u00a5\u00b5\u001f\u008aT[\u00df)\u0084K\u00f2\u0085\u0010`>\u0017\u00ef]\u00ef\u000b\u00e7D\u00eab\u00e3\u0087\u001f?\u000f \u0098\u00d7\u0000\u00a9\u00bd\u0013\u00b1P\u00c8\u00bb\u000b\u009b\u0006\u00d5\u00a8\u00fa\u0018\u00bd~\u0017B\u00a6\u0092=\u00e1W\u00a5Q&\u009f\t\u00cf\u0010\u000b\u00b4\u00bf6\u00a0\u00c4\u00a0/\u00c3\u00f9_\b{\u00e4\u0094\u00e8\u0010\u00b1*\u0003P\u00ba\u00c1E\u0001\u00020<H1\u0019\u009c`";
                        var17_11 = "\u00e8\u00e6\u00c6L\u00ec\u00f7\u0082\u0081\u0013\r\u00b6.\u00c2\u00b8\u00fbZ C`\u008d\"\u000f+u\u0014\u00d0\u0015#\u00ebh\u00e6\u00d1\u008fG\u00cfIc\u0090e\u0013?\u0085a\u0095\u000e\u00e2\u00ebc\u00a7 N\u00edf \u00d6G\u00c7\u00af\u0088\u001cL\u00ff\u00d77\u00ee\u00c3\u0099\u00d0+\u00f4\u00b1C\u0016D\u00f0\u000b\u00fbZ\u00f4\u00ac\u00c3G8/\u009b\u00f2\u0017\u00bfv5\u0085\u00e7\u00d9\u00d2\u0013\u00a7&\u008c\u008e\u00e9\u00eb\u00be\u00e1R\u00e82\u00ac9.\u00b2\u00b0\u00c3\u00a83\u00c1\u00c3Ab\u0090\u000fd\u00b3\u00f4\u00bb\u0085\u0006\u00f1\u00fc\u0012\u00e3_\u00ee{\u001d\u00e9P)\b\u00af\u0010}\u00c1\u00c6I\u00ceM\u00f1\u0002\u008b)@\u0090\u00aa\u00ed\b\u0089 \u00921qH\u00b83)RR\u0097\u000b\u000f7Iey\u00a8./\u00ae\u00a5\u00b5\u001f\u008aT[\u00df)\u0084K\u00f2\u0085\u0010`>\u0017\u00ef]\u00ef\u000b\u00e7D\u00eab\u00e3\u0087\u001f?\u000f \u0098\u00d7\u0000\u00a9\u00bd\u0013\u00b1P\u00c8\u00bb\u000b\u009b\u0006\u00d5\u00a8\u00fa\u0018\u00bd~\u0017B\u00a6\u0092=\u00e1W\u00a5Q&\u009f\t\u00cf\u0010\u000b\u00b4\u00bf6\u00a0\u00c4\u00a0/\u00c3\u00f9_\b{\u00e4\u0094\u00e8\u0010\u00b1*\u0003P\u00ba\u00c1E\u0001\u00020<H1\u0019\u009c`".length();
                        var14_12 = 16;
                        var13_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = PearlPhaseEsp.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "/\u00c5\u00e6o%B\u00c6Cn\nK\u00f5f\u00c2\u00c3^0\u008e\u00a8\u00e1w\u00c2\u001cZ\u001f\u008f\u00dc oeN\u00ad\u00b2,\u00caV\u009e\u00fe\u001e\u00eb)\f^\u00fb\u0014\u00ce\u00aa\u008e\u0000r1jg5\\\u00ba\u00d0\u00d52$\u00c8\u0089[\u00e8\u0080";
                            var17_11 = "/\u00c5\u00e6o%B\u00c6Cn\nK\u00f5f\u00c2\u00c3^0\u008e\u00a8\u00e1w\u00c2\u001cZ\u001f\u008f\u00dc oeN\u00ad\u00b2,\u00caV\u009e\u00fe\u001e\u00eb)\f^\u00fb\u0014\u00ce\u00aa\u008e\u0000r1jg5\\\u00ba\u00d0\u00d52$\u00c8\u0089[\u00e8\u0080".length();
                            var14_12 = 16;
                            var13_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = PearlPhaseEsp.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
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
                PearlPhaseEsp.c = var18_8;
                PearlPhaseEsp.e = new String[12];
                var1_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var2_16 = 1; var2_16 < 8; ++var2_16) {
                    v11 = v11;
                    v11[var2_16] = (byte)(var20 << var2_16 * 8 >>> 56);
                }
                var1_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var0_17 = new long[9];
                var4_18 = 0;
                var5_19 = "*\u00d1\u00b4\u0098n\u00d1jWK\u0000\u00bb\u0093\u001b\u000e\u00fe\u0012\u00f7\u00c6\u00ee`\u008e\u009cf\u00b9`\u000f\u00baR\u0085\u00b2H\u00e8Bg\b?*F\u00f2I\u00f4\u000e\u00de\u00c7:>N\u0088\u00dc`\u00ed\u00b6m\u00f5\u001e\u0082";
                var6_20 = "*\u00d1\u00b4\u0098n\u00d1jWK\u0000\u00bb\u0093\u001b\u000e\u00fe\u0012\u00f7\u00c6\u00ee`\u008e\u009cf\u00b9`\u000f\u00baR\u0085\u00b2H\u00e8Bg\b?*F\u00f2I\u00f4\u000e\u00de\u00c7:>N\u0088\u00dc`\u00ed\u00b6m\u00f5\u001e\u0082".length();
                var3_21 = 0;
                while (true) {
                    var7_22 = var5_19.substring(var3_21, var3_21 += 8).getBytes("ISO-8859-1");
                    v12 = var0_17;
                    v13 = var4_18++;
                    v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var3_21 < var6_20) ** continue;
                    var5_19 = "\u00f0#\u00a8%\u0091\u00d8\u00b5M\u0010\u00c4\u00c2\u009f<`\u00da\u00e8";
                    var6_20 = "\u00f0#\u00a8%\u0091\u00d8\u00b5M\u0010\u00c4\u00c2\u009f<`\u00da\u00e8".length();
                    var3_21 = 0;
                    while (true) {
                        var7_22 = var5_19.substring(var3_21, var3_21 += 8).getBytes("ISO-8859-1");
                        v12 = var0_17;
                        v13 = var4_18++;
                        v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var3_21 < var6_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v14;
            var10_24 = var1_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v16 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        var29_25 = new KProperty[3];
        3749433879989257138L ^ var20;
        491680184046844931L ^ var20;
        var29_25[0] = Reflection.property1(new PropertyReference1Impl(PearlPhaseEsp.class, "range", "getRange()F", 0));
        6683549751879114704L ^ var20;
        1688468854883498699L ^ var20;
        var29_25[1] = Reflection.property1(new PropertyReference1Impl(PearlPhaseEsp.class, "safe", "getSafe()Ljava/awt/Color;", 0));
        762030822925506997L ^ var20;
        6687320214329966384L ^ var20;
        var29_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(PearlPhaseEsp.class, "unsafe", "getUnsafe()Ljava/awt/Color;", 0));
        PearlPhaseEsp.q = var29_25;
        PearlPhaseEsp.A = new PearlPhaseEsp(var22Fixall, (short)var23_2, var24_3);
        7296750185614116713L ^ var20;
        PearlPhaseEsp.Y = SettingFactory.g(PearlPhaseEsp.A, "range", 1.0f, RangesKt.rangeTo(0.01f, 3.0f), null, null, (int)var0_17[8], var25_4, null);
        2136929842409562048L ^ var20;
        PearlPhaseEsp.d = SettingFactory.F(PearlPhaseEsp.A, "safe", new Color((int)var0_17[WatermarkWidget], (int)var0_17[7], (int)var0_17[7], (int)var0_17[4]), null, null, (int)var0_17[1], var27_5, null);
        5130088869739622431L ^ var20;
        PearlPhaseEsp.Q = SettingFactory.F(PearlPhaseEsp.A, "unsafe", new Color((int)var0_17[7], (int)var0_17[0], (int)var0_17[5], (int)var0_17[6]), null, null, (int)var0_17[3], var27_5, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F6C;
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
                throw new RuntimeException("su/catlean/PearlPhaseEsp", exception);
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
            PearlPhaseEsp.e[n11] = PearlPhaseEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PearlPhaseEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PearlPhaseEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PearlPhaseEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

