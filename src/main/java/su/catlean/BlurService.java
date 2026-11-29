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

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import su.catlean.ShaderPass06;
import su.catlean.ReflectionUtil19;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class BlurService {
    @NotNull
    public static final BlurService Y;
    private static long b;
    @NotNull
    private static final GpuTextureView[] I;
    @NotNull
    private static Vec2f W;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private BlurService() {
    }

    @NotNull
    public final GpuTextureView S() {
        return I[0];
    }

    private final GpuTextureView M(int n10, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1FACD9A98A56L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        double d10 = 1.0 / Math.pow(WatermarkWidget.0, n10);
        int n14 = (int)((double)Mc.H((short)n11, (short)n12, n13).getWindow().getFramebufferWidth() * d10);
        int n15 = (int)((double)Mc.H((short)n11, (short)n12, n13).getWindow().getFramebufferHeight() * d10);
        long cfr_ignored_0 = 0x653A9392B5560A1BL ^ l10;
        GpuTextureView gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("ctl-blurservice-fb-" + n10, (int)BlurService.b("z", (int)28842, (long)(0x5AA55DB62E04F5BEL ^ l10)), TextureFormat.RGBA8, n14, n15, 1, 1));
        long cfr_ignoredFixall = 0x3AB22845D634EFB3L ^ l10;
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, "createTextureView(...)");
        return gpuTextureView;
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void A(long var1Fixall) {
        block40: {
            block36: {
                block37: {
                    block38: {
                        block39: {
                            block35: {
                                block34: {
                                    block32: {
                                        block31: {
                                            EnumHolder135 = var1Fixall = BlurService.a ^ var1Fixall;
                                            var3_2 = EnumHolder135 ^ 18101405591162L;
                                            var5_3 = EnumHolder135 ^ 32302991960611L;
                                            Proxy = EnumHolder135 ^ 22711217331161L;
                                            var7_4 = (int)(Proxy >>> 48);
                                            var8_5 = (int)(Proxy << 16 >>> 48);
                                            var9_6 = (int)(Proxy << 32 >>> 32);
                                            var10_7 = EnumHolder135 ^ 93311448346369L;
                                            var12_8 = ReflectionInterop.a("A", (long)-1586775689738253726L, (long)var1Fixall);
                                            try {
                                                try {
                                                    cfr_temp_0 = (double)(Mc.Z() - BlurService.b) - 1000.0 / (double)this.z(var3_2);
                                                    ShaderManager = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                    if (var12_8 != null) break block31;
                                                    if (ShaderManager <= 0) return;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-1712285235755885577L, (long)var1Fixall);
                                                }
                                                ReflectionUtil156 = BlurService.I[1];
                                                EnumHolder136 = Mc.H((short)var7_4, (short)var8_5, var9_6).getFramebuffer().getColorAttachmentView();
                                                Intrinsics.checkNotNull(EnumHolder136);
                                                this.H(ReflectionUtil156, var10_7, EnumHolder136, ShaderManager.S.h());
                                                ShaderManager = (double)true;
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-1712285235755885577L, (long)var1Fixall);
                                            }
                                        }
                                        var13_9 = ShaderManager;
                                        block18: while (var13_9 < 3) {
                                            try {
                                                this.H(BlurService.I[var13_9 + true], var10_7, BlurService.I[var13_9], ShaderManager.S.h());
                                                ++var13_9;
                                                while (var1Fixall > 0L && var12_8 == null) {
                                                    if (var12_8 == null) continue block18;
                                                    if (var1Fixall < 0L) continue;
                                                    break block18;
                                                }
                                                break block32;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-1712285235755885577L, (long)var1Fixall);
                                            }
                                        }
                                        var13_9 = 3;
                                    }
                                    try {
                                        do {
                                            try {
                                                RenderUtil08 = 0;
                                                ItemUtil10 = var13_9;
                                                if (var1Fixall >= 0L) {
                                                    if (RenderUtil08 >= ItemUtil10) break;
                                                    this.H(BlurService.I[var13_9 - true], var10_7, BlurService.I[var13_9], ShaderManager.S.T());
                                                    --var13_9;
                                                    if (var12_8 == null) {
                                                        continue;
                                                    }
                                                    break block34;
                                                }
                                                ** GOTO lbl70
                                            }
                                            catch (NumberFormatException v10) {
                                                throw ReflectionInterop.a("A", (Object)v10, (long)-1712285235755885577L, (long)var1Fixall);
                                            }
                                        } while (var12_8 == null || var1Fixall < 0L);
                                    }
                                    catch (NumberFormatException v11) {
                                        throw ReflectionInterop.a("A", (Object)v11, (long)-1712285235755885577L, (long)var1Fixall);
                                    }
                                    try {
                                        RenderUtil08 = (short)var7_4;
                                        ItemUtil10 = (short)var8_5;
lbl70:
                                        // WatermarkWidget sources

                                        v12 = (cfr_tempFixall = (float)Mc.H((short)RenderUtil08, (short)ItemUtil10, (int)var9_6).getFramebuffer().textureWidth - BlurService.W.x) == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                        if (var12_8 != null) break block35;
                                        if (v12 != false) break block34;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw ReflectionInterop.a("A", (Object)v13, (long)-1712285235755885577L, (long)var1Fixall);
                                    }
                                    v12 = (float)true;
                                    break block35;
                                }
                                v12 = (float)false;
                            }
                            try {
                                try {
                                    if (var1Fixall <= 0L) break block36;
                                    if (v12 == false) break block37;
                                    cfr_temp_2 = (float)Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).getFramebuffer().textureHeight - BlurService.W.y;
                                    v14 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                    if (var12_8 != null) break block38;
                                }
                                catch (NumberFormatException v15) {
                                    throw ReflectionInterop.a("A", (Object)v15, (long)-1712285235755885577L, (long)var1Fixall);
                                }
                                if (v14 != false) break block39;
                            }
                            catch (NumberFormatException v16) {
                                throw ReflectionInterop.a("A", (Object)v16, (long)-1712285235755885577L, (long)var1Fixall);
                            }
                            v14 = (float)true;
                            break block38;
                        }
                        v14 = (float)false;
                    }
                    if (v14 != false) break block40;
                }
                BlurService.W = new Vec2f((float)Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).getFramebuffer().textureWidth, (float)Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).getFramebuffer().textureHeight);
                var13_9 = (double)false;
                v12 = var14_10 = (float)BlurService.I.length;
            }
            block21: while (var13_9 < var14_10) {
                try {
                    BlurService.I[var13_9].close();
                    BlurService.I[var13_9] = this.M((int)var13_9, var5_3);
                    ++var13_9;
                    do {
                        v17 = var12_8;
                        if (var1Fixall > 0L) {
                            if (v17 != null) return;
                            v17 = var12_8;
                        }
                        if (v17 == null) continue block21;
                    } while (var1Fixall < 0L);
                    break;
                }
                catch (NumberFormatException v18) {
                    throw ReflectionInterop.a("A", (Object)v18, (long)-1712285235755885577L, (long)var1Fixall);
                }
            }
        }
        BlurService.b = Mc.Z();
    }

    private final void H(GpuTextureView gpuTextureView, long l10, GpuTextureView gpuTextureView2, RenderPipeline renderPipeline) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x4FF8DD832FA4L;
        long l13 = l11 ^ 0x5613D441487EL;
        long l14 = l11 ^ 0x10E464E32E90L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 32);
        int n12 = (int)(l14 << 48 >>> 48);
        PolygonRenderPass.P(new PolygonRenderPass(null, 0, false, (int)BlurService.b("z", (int)15518, (long)(0x78DF7D9413633CADL ^ l10)), l12, null).B(l13), renderPipeline, (short)n10, n11, gpuTextureView, null, ReflectionUtil19.CatleanPacket.C().write((DynamicUniformStorage.Uploadable)new ShaderPass06(0.5f / (float)gpuTextureView.getWidth(0), 0.5f / (float)gpuTextureView.getHeight(0), 5.0f)), null, null, n12, MapsKt.mapOf(TuplesKt.AutoArmor(BlurService.a("g", (int)11063, (long)(0x1CCA9B903C8DCDB1L ^ l10)), gpuTextureView2)), (int)BlurService.b("z", (int)13251, (long)(0x4003A95B66AA33F4L ^ l10)), null);
    }

    private final int z(long l10) {
        Object object;
        block5: {
            block4: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)3759562266988238772L, (long)l10);
                try {
                    GLFWVidMode gLFWVidMode;
                    try {
                        if (callSite != null || (gLFWVidMode = GLFW.glfwGetVideoMode((long)GLFW.glfwGetPrimaryMonitor())) == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3885124039734789665L, (long)l10);
                    }
                    object = gLFWVidMode.refreshRate();
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3885124039734789665L, (long)l10);
                }
            }
            object = BlurService.b("z", (int)7964, (long)(0x5C7FD09CCCDFD655L ^ l10));
        }
        return (int)object;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    BlurService.a = KeyCombiner.a(4616435755929487280L, 6042137287551091843L, MethodHandles.lookup().lookupClass()).a(12050754632550L);
                    var20 = BlurService.a ^ 132061196419895L;
                    var22Fixall = var20 ^ 58262529604536L;
                    BlurService.e = new HashMap<K, V>(13);
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var20 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                    }
                    var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var18_4 = new String[3];
                    var16_5 = 0;
                    var15_6 = "\u00cd\u00c5=\u008f\u0014>\u00e9T\u00f4\u00b1\u00e392\u0097L\u00c6\u0087\u00b3\u00ac)a\u0092\u008ew\nS\\\u00feu\u00a7\u00ed\u0081\u008cW\u0084\u00b2\u0095eL\u00fe(\u0087EA_x\u00b9:-\u0085#WatermarkWidget\u0082_\u0085s\u001a\u00ea\u00e7bnu\u000b\u00ef\u00e8\u00ed/\u00a3H\u00c4\u008e\u00c0@\u009b%W:\u00dd\u00de\u00e8\u00d9 \u00f7b\u0015\u00a2(} \u00c4\u00b7dU\u0012c\u000f\u0005U\u00f6+s\u00eea_\u00b1\u0016\b\u00bd\u001c3\u00e7S\u00f2\u0080";
                    var17_7 = "\u00cd\u00c5=\u008f\u0014>\u00e9T\u00f4\u00b1\u00e392\u0097L\u00c6\u0087\u00b3\u00ac)a\u0092\u008ew\nS\\\u00feu\u00a7\u00ed\u0081\u008cW\u0084\u00b2\u0095eL\u00fe(\u0087EA_x\u00b9:-\u0085#WatermarkWidget\u0082_\u0085s\u001a\u00ea\u00e7bnu\u000b\u00ef\u00e8\u00ed/\u00a3H\u00c4\u008e\u00c0@\u009b%W:\u00dd\u00de\u00e8\u00d9 \u00f7b\u0015\u00a2(} \u00c4\u00b7dU\u0012c\u000f\u0005U\u00f6+s\u00eea_\u00b1\u0016\b\u00bd\u001c3\u00e7S\u00f2\u0080".length();
                    var14_8 = 40;
                    var13_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl24:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = BlurService.a(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                    Internal36 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(Internal36, Internal36 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                BlurService.c = var18_4;
                BlurService.d = new String[3];
                BlurService.h = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[6];
                var3_14 = 0;
                var4_15 = "Cx\u008e\"J\u00f2\u00ad90@\u00a2\u00af\u00a7\u00a6\b\u00fc\u00b8\u00ea\u00a4\u00fb\u00bd!@%R\u00f0\u0017ON\f,\u00cf";
                var5_16 = "Cx\u008e\"J\u00f2\u00ad90@\u00a2\u00af\u00a7\u00a6\b\u00fc\u00b8\u00ea\u00a4\u00fb\u00bd!@%R\u00f0\u0017ON\f,\u00cf".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_13;
                    RenderUtil08 = var3_14++;
                    ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block14;
                    break;
                }
lbl60:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "B\u0095\u0088V\u00a8}}\u00c3\u00a9=0^p\u00bc\u0015F";
                    var5_16 = "B\u0095\u0088V\u00a8}}\u00c3\u00a9=0^p\u00bc\u0015F".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_13;
                        RenderUtil08 = var3_14++;
                        ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block14;
                        break;
                    }
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block15;
                    break;
                }
            }
            var8_19 = ItemUtil10;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl86:
                // 1 sources

                ** continue;
            }
        }
        BlurService.f = var6_13;
        BlurService.g = new Integer[6];
        BlurService.Y = new BlurService();
        var24_21 = 0;
        var25_22 = new GpuTextureView[BlurService.b("z", (int)9437, (long)(6766688880085705178L ^ var20))];
        while (var24_21 < BlurService.b("z", (int)11132, (long)(4843772668402740858L ^ var20))) {
            var26_23 = var24_21++;
            var25_22[var26_23] = BlurService.Y.M(var26_23, var22Fixall);
        }
        BlurService.I = var25_22;
        BlurService.W = new Vec2f(0.0f, 0.0f);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B29;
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
                throw new RuntimeException("su/catlean/BlurService", exception);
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
            BlurService.d[n11] = BlurService.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BlurService.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BlurService" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7D9F;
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
                throw new RuntimeException("su/catlean/BlurService", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlurService.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BlurService.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BlurService" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlurService.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlurService.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

