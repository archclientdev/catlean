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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.EntityUtil03;
import su.catlean.WidgetEditorScreen;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class PhaseWidget
extends WidgetBase {
    @NotNull
    public static final PhaseWidget K;
    @Nullable
    private static BlockPos Z;
    private static boolean n;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;

    private PhaseWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x60D0F563F959L;
        long cfr_ignored_0 = 0x6741F2115660904BL ^ l10;
        super("phase-widget", l11);
    }

    @Nullable
    public final BlockPos g() {
        return Z;
    }

    public final void a(@Nullable BlockPos blockPos) {
        Z = blockPos;
    }

    public final boolean x() {
        return n;
    }

    public final void l(boolean bl2) {
        n = bl2;
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        Color color;
        long l10 = a10;
        long l11 = l10 ^ 0x24B6F26D9E75L;
        long l12 = l10 ^ 0x2AC78C4EBF19L;
        long l13 = l10 ^ 0x4370F502E5BCL;
        long l14 = l10 ^ 0x57FC9DD865C3L;
        long l15 = l10 ^ 0xC1C5BA50A2CL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)PhaseWidget.b("t", (int)24960, (long)(0x683A3BA90528AEDAL ^ a10))));
        float f10 = 50.0f;
        try {
            if (Z == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        double d10 = RenderUtil.E.u(Mc.f((long)l13).lastX, Mc.f(l13).getX(), RenderUtil.E.h(l15));
        double d11 = RenderUtil.E.u(Mc.f((long)l13).lastZ, Mc.f(l13).getZ(), RenderUtil.E.h(l15));
        BlockPos blockPos = Z;
        Intrinsics.checkNotNull(blockPos);
        float f11 = (float)blockPos.getX() + 0.5f;
        BlockPos blockPos2 = Z;
        Intrinsics.checkNotNull(blockPos2);
        float f12 = (float)blockPos2.getZ() + 0.5f;
        float f13 = ((float)d10 - f11 + 0.2f) * f10;
        float f14 = ((float)d11 - f12 + 0.2f) * f10;
        context.getMatrices().pushMatrix();
        context.getMatrices().rotateAbout((float)Math.toRadians((double)(-Mc.f(l13).getYaw()) + 180.0), this.Q(l12) + f10 * 0.5f, this.b(l11) + f10 * 0.5f);
        float f15 = this.Q(l12) + f13;
        float f16 = this.b(l11) + f14;
        try {
            color = !n ? ColorPalette.I.M() : Color.RED;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Color color2 = color;
        RenderUtil.E.s(context.getMatrices(), this.Q(l12), this.b(l11), l14, f10, f10, ColorPalette.I.M());
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        Intrinsics.checkNotNull(color2);
        RenderUtil.E.s(matrix3x2fStack, f15, f16, l14, f10 * 0.6f, f10 * 0.6f, color2);
        context.getMatrices().popMatrix();
        this.Z(f10, f10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void Y(long var1Fixall, char var3_2) {
        block15: {
            block14: {
                block13: {
                    EnumHolder135 = var4_3 = var1Fixall << 16 | (long)var3_2 << 48 >>> 48;
                    Proxy = EnumHolder135 ^ 87148446234183L;
                    var6_4 = (int)(Proxy >>> 48);
                    var7_5 = (int)(Proxy << 16 >>> 32);
                    var8_6 = (int)(Proxy << 48 >>> 48);
                    var9_7 = EnumHolder135 ^ 52059410494450L;
                    ShaderManager = EnumHolder135 ^ 15167883969313L;
                    var11_8 = (int)(ShaderManager >>> 48);
                    var12_9 = (int)(ShaderManager << 16 >>> 48);
                    var13_10 = (int)(ShaderManager << 32 >>> 32);
                    var14_11 = EnumHolder135 ^ 75808878894005L;
                    Internal36 = ReflectionInterop.a("A", (long)8148774395364098222L, (long)var4_3);
                    ReflectionUtil156 = Mc.f(var9_7).getBoundingBox();
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)PhaseWidget.b("t", (int)32380, (long)(957320204006827883L ^ var4_3)));
                    var17_12 = ReflectionUtil156;
                    var16_13 = Internal36;
                    var18_14 = 1.0E-5f;
                    try {
                        try {
                            PhaseWidget.n = false;
                            EnumHolder136 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).currentScreen instanceof ChatScreen;
                            if (var16_13 != null) break block13;
                            if (!EnumHolder136) {
                            }
                            ** GOTO lbl43
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                        EnumHolder136 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).currentScreen instanceof WidgetEditorScreen;
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!EnumHolder136) break block14;
lbl43:
                    // WatermarkWidget sources

                    RenderUtil08 = BlockPos.ofFloored((Position)((Position)EntityUtil03.R(var14_11, (Entity)Mc.f(var9_7))));
                    break block15;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            RenderUtil08 = null;
        }
        PhaseWidget.Z = RenderUtil08;
        var20_15 = new BlockPos[4];
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)var17_12.minX, (double)(var17_12.minY + 0.3), (double)var17_12.minZ), (String)PhaseWidget.b("t", (int)18878, (long)(6220643621502947503L ^ var4_3)));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)var17_12.minX, (double)(var17_12.minY + 0.3), (double)(var17_12.maxZ - (double)var18_14)), (String)PhaseWidget.b("t", (int)32085, (long)(6464205216342647875L ^ var4_3)));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)(var17_12.maxX - (double)var18_14), (double)(var17_12.minY + 0.3), (double)var17_12.minZ), (String)PhaseWidget.b("t", (int)32085, (long)(6464205216342647875L ^ var4_3)));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)(var17_12.maxX - (double)var18_14), (double)(var17_12.minY + 0.3), (double)(var17_12.maxZ - (double)var18_14)), (String)PhaseWidget.b("t", (int)32085, (long)(6464205216342647875L ^ var4_3)));
        var19_16 = CollectionsKt.listOf(var20_15);
        var20_15 = var19_16.iterator();
        while (true) {
            if (var20_15.hasNext()) {
                block16: {
                    block17: {
                        var21_17 = (BlockPos)var20_15.next();
                        try {
                            try {
                                if (var3_2 <= '\u0000') break block16;
                                v10 = Mc.i((char)var6_4, var7_5, (short)var8_6).getBlockState(var21_17).isReplaceable();
                                if (var16_13 != null) break block16;
                                if (v10) break block17;
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                            PhaseWidget.Z = var21_17;
                            if (var16_13 == null) continue;
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                    }
                    v10 = PhaseWidget.n = true;
                }
                if (var16_13 == null) continue;
            }
            if (var1Fixall >= 0L) break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                PhaseWidget.c = KeyCombiner.a(-3827556088729607861L, 6530360308113623128L, MethodHandles.lookup().lookupClass()).a(84310615620088L);
                var9 = PhaseWidget.c ^ 133233571710554L;
                var11Fixall = var9 ^ 28603315503919L;
                PhaseWidget.i = new HashMap<K, V>(13);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[5];
                var5_5 = 0;
                var4_6 = "N\"\u0097\u0080_A\u0088]M9f\u00f2\u0007\u0085@\u0083\u00be\u00cb\u0097\u00e6\u00e6\u00ad\u00e7\u00fe\u0010\u001fW\u00b8C\u00ef\u00ec\u0084\u00b7z\u0005\u00c3\u0083\u00f2\u0090\u00d6\f(_\u008d\u00a8\u00ad\u0091\u00b3n\u00b4i\u0092\b%\u00d9\u00fdib\u0094\u00dc\u00c9Y\u0089\u00ce\u00b3.\u00b6\u0088\u00cf\u001e\u001f\fmy:\u00d6\u00b9\u00c7\u00cc\u00b8n\u00a6";
                var6_7 = "N\"\u0097\u0080_A\u0088]M9f\u00f2\u0007\u0085@\u0083\u00be\u00cb\u0097\u00e6\u00e6\u00ad\u00e7\u00fe\u0010\u001fW\u00b8C\u00ef\u00ec\u0084\u00b7z\u0005\u00c3\u0083\u00f2\u0090\u00d6\f(_\u008d\u00a8\u00ad\u0091\u00b3n\u00b4i\u0092\b%\u00d9\u00fdib\u0094\u00dc\u00c9Y\u0089\u00ce\u00b3.\u00b6\u0088\u00cf\u001e\u001f\fmy:\u00d6\u00b9\u00c7\u00cc\u00b8n\u00a6".length();
                var3_8 = 24;
                var2_9 = -1;
lbl22:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_9;
                    ReflectionUtil156 = var4_6.substring(Internal36, Internal36 + var3_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = PhaseWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u00f5\u00a6\u00b3\u00e0i\u00e0\u0005\u000e\u0095\u00fe\u0014\u00f1\u009c\"4\u00c8\u0014\u00dez.\u0098\u00c7\u00e2\u00ec\u0018\u0017m\u00d0|=j\u0094\u0086\u00100\u00c1\u00a8\u00c9S6\u0097\u00f2\u001f\u00a20,\u00a1\u00db\u0002";
                    var6_7 = "\u00f5\u00a6\u00b3\u00e0i\u00e0\u0005\u000e\u0095\u00fe\u0014\u00f1\u009c\"4\u00c8\u0014\u00dez.\u0098\u00c7\u00e2\u00ec\u0018\u0017m\u00d0|=j\u0094\u0086\u00100\u00c1\u00a8\u00c9S6\u0097\u00f2\u001f\u00a20,\u00a1\u00db\u0002".length();
                    var3_8 = 24;
                    var2_9 = -1;
lbl36:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_9;
                        ReflectionUtil156 = var4_6.substring(EnumHolder137, EnumHolder137 + var3_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = PhaseWidget.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        PhaseWidget.d = var7_4;
        PhaseWidget.e = new String[5];
        PhaseWidget.K = new PhaseWidget(var11Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x28ED;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/PhaseWidget", exception);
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
            PhaseWidget.e[n11] = PhaseWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PhaseWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PhaseWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PhaseWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

