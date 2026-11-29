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

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.command.CommandSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionfc;
import su.catlean.obfMemberC;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.ReflectionUtil02;
import su.catlean.obfMemberA;
import su.catlean.ReflectionUtil05;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.obfMemberA;
import su.catlean.api.event.events.client.InputSuggestorEvent;
import su.catlean.api.event.events.network.SendMessageEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.Tracers;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;
import su.catlean.IClientService;

public final class GuiUtil21
implements IClientService {
    @NotNull
    public static final GuiUtil21 A;
    @NotNull
    private static String s;
    @Nullable
    private static BlockPos C;
    @NotNull
    private static final List q;
    @NotNull
    private static final CommandDispatcher m;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private GuiUtil21() {
    }

    @NotNull
    public final String j() {
        return s;
    }

    public final void j(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)GuiUtil21.a("c", (int)7802, (long)(0x1969B7EFF4D0CF01L ^ a10))));
        s = string;
    }

    @Nullable
    public final BlockPos u() {
        return C;
    }

    public final void J(@Nullable BlockPos blockPos) {
        C = blockPos;
    }

    @NotNull
    public final List I() {
        return q;
    }

    @NotNull
    public final CommandDispatcher c() {
        return m;
    }

    private final void H(char c10, int n10, ReflectionUtil05 _i2, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5FA4680DC19DL;
        _i2.k(l11, m);
        q.add(_i2);
    }

    @Flow
    private final void a(SendMessageEvent sendMessageEvent) {
        block5: {
            block4: {
                int n10;
                long l10 = a ^ 0x123E8328DBE5L;
                long l11 = l10 ^ 0x3BB21A18A3D0L;
                int n11 = (int)(l11 >>> 48);
                int n12 = (int)(l11 << 16 >>> 48);
                int n13 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-3392978025504800623L, (long)l10);
                try {
                    n10 = StringsKt.startsWith$default(sendMessageEvent.getMessage(), s, false, WatermarkWidget, null);
                    if (callSite != null) break block4;
                    if (n10 == 0) break block5;
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    throw ReflectionInterop.a("A", (Object)((Object)commandSyntaxException), (long)-3457164441831090691L, (long)l10);
                }
                try {
                    String string = sendMessageEvent.getMessage().substring(s.length());
                    Intrinsics.checkNotNullExpressionValue(string, (String)((Object)GuiUtil21.a("c", (int)6498, (long)(0x19AADD45BEF706E1L ^ l10))));
                    ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n11, (short)n12, n13).getNetworkHandler();
                    Intrinsics.checkNotNull(clientPlayNetworkHandler);
                    n10 = m.execute(string, (Object)clientPlayNetworkHandler.getCommandSource());
                }
                catch (CommandSyntaxException commandSyntaxException) {
                    // empty catch block
                }
            }
            sendMessageEvent.cancel();
        }
    }

    @Flow
    private final void n(InputSuggestorEvent inputSuggestorEvent) {
        long l10 = a ^ 0x14862B33635BL;
        long l11 = l10 ^ 0x3D0AB2031B6EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
        Intrinsics.checkNotNull(clientPlayNetworkHandler);
        inputSuggestorEvent.setSource(clientPlayNetworkHandler.getCommandSource());
        inputSuggestorEvent.setPrefix(s);
        inputSuggestorEvent.setDispatcher((CommandDispatcher<CommandSource>)m);
        inputSuggestorEvent.cancel();
    }

    @Flow
    private final void F(Render2DEvent render2DEvent) {
        long l10;
        long l11 = l10 = a ^ 0x6EAE90CFB846L;
        long l12 = l11 ^ 0x6E721316A77FL;
        long l13 = l11 ^ 0x605C5C9EFDDFL;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l11 ^ 0x65B08302B0A0L;
        long l15 = l11 ^ 0x1EEAAA26A997L;
        long l16 = l11 ^ 0x2BD56ECFA2AL;
        long l17 = l11 ^ 0x472209FFC073L;
        int n13 = (int)(l17 >>> 48);
        int n14 = (int)(l17 << 16 >>> 48);
        int n15 = (int)(l17 << 32 >>> 32);
        long l18 = l11 ^ 0x25BB211C5CF8L;
        long l19 = l11 ^ 0x2E0623665F95L;
        long l20 = l11 ^ 0x395AFE8D8432L;
        long l21 = l11 ^ 0x2E2A8F8E377CL;
        if (C != null) {
            float f10 = (float)Mc.H((short)n13, (short)n14, n15).getWindow().getScaledWidth() / WatermarkWidget.0f;
            float f11 = 40.0f;
            MatrixStack matrixStack = new MatrixStack();
            matrixStack.push();
            matrixStack.translate(f10, f11, 0.0f);
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(90.0f / Math.abs(90.0f / Math.clamp(55.0f, Mc.f(l14).getPitch(), 90.0f)) - (float)GuiUtil21.b("j", (int)15251, (long)(0x4DA935957C9DB1C4L ^ l10))));
            matrixStack.translate(-f10, -f11, 0.0f);
            matrixStack.push();
            double d10 = RenderUtil.E.s(Mc.f((long)l14).lastX, Mc.f(l14).getX(), ProjectionUtil.A.s(l12));
            double d11 = RenderUtil.E.s(Mc.f((long)l14).lastZ, Mc.f(l14).getZ(), ProjectionUtil.A.s(l12));
            BlockPos blockPos = C;
            Intrinsics.checkNotNull(blockPos);
            double d12 = (double)blockPos.getZ() - d11;
            BlockPos blockPos2 = C;
            Intrinsics.checkNotNull(blockPos2);
            float f12 = (float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(d12, (double)blockPos2.getX() - d10)) - 90.0)) - Mc.f(l14).getYaw();
            matrixStack.translate(f10, f11, 0.0f);
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f12));
            matrixStack.translate(-f10, -f11, 0.0f);
            Tracers.f.J(l15, matrixStack, f10, f11, 32.0f, ColorPalette.I.Z(l18, 0));
            matrixStack.translate(f10, f11, 0.0f);
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(-f12));
            matrixStack.translate(-f10, -f11, 0.0f);
            matrixStack.pop();
            matrixStack.pop();
            BlockPos blockPos3 = C;
            Intrinsics.checkNotNull(blockPos3);
            double d13 = blockPos3.toCenterPos().x;
            BlockPos blockPos4 = C;
            Intrinsics.checkNotNull(blockPos4);
            String string = (int)MovementEngine.v.w(d13, l16, blockPos4.toCenterPos().z) + "m";
            float f13 = ReflectionUtil61.D(l21).e(l19, string);
            Matrix3x2fStack matrix3x2fStack = render2DEvent.getContext().getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiUtil21.a("c", (int)24561, (long)(0x3427DEAF980AA3D3L ^ l10))));
            ReflectionUtil02.M(matrix3x2fStack, f10 - f13 / WatermarkWidget.0f - WatermarkWidget.0f, 56.0f, f13 + 4.0f, 11.0f, 3.0f, n10, 1.5f, 0.0f, (char)n11, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n12, 0.0f, (int)GuiUtil21.b("j", (int)16835, (long)(0x2C4EF644D9C74B95L ^ l10)), null);
            LambdaFn10 fc2 = ReflectionUtil61.D(l21);
            DrawContext drawContext = render2DEvent.getContext();
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, (String)((Object)GuiUtil21.a("c", (int)6427, (long)(0x1FDF1E3D74E8E53AL ^ l10))));
            fc2.R(drawContext, string, f10, 60.0f, l20, color);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        GuiUtil21.a = KeyCombiner.a(6208067395165980373L, 6437606776725086090L, MethodHandles.lookup().lookupClass()).a(60553838512971L);
                        var20 = GuiUtil21.a ^ 119674904434301L;
                        EnumHolder135 = var20 ^ 125535000429727L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = (int)(EnumHolder135 << 16 >>> 32);
                        var24_3 = (int)(EnumHolder135 << 48 >>> 48);
                        GuiUtil21.d = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[4];
                        var16_7 = 0;
                        var15_8 = "\u0004sv;\u0098\u00dc{\"\\\u0092\u00c4\u0019[Dp\u0084\u00963\u001f\u00998V1\u00fb[r|E<wAl\u0010z\u00cc\u000b~Yi\u00ades\u00c8\u00b4\u0082\u00d3-\u00fa\u00d0";
                        var17_9 = "\u0004sv;\u0098\u00dc{\"\\\u0092\u00c4\u0019[Dp\u0084\u00963\u001f\u00998V1\u00fb[r|E<wAl\u0010z\u00cc\u000b~Yi\u00ades\u00c8\u00b4\u0082\u00d3-\u00fa\u00d0".length();
                        var14_10 = 32;
                        var13_11 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = GuiUtil21.a(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "xY}<\u00f6\u00cd\u00fc\u0086U7r<A\u0098F:\u0004\u0007\u001a\u00ee)=(\u00ac\u0010\u00bc~]x\u00d4Y+\u0082\u00c6\u00f8\u0004\u000b\n'|!";
                            var17_9 = "xY}<\u00f6\u00cd\u00fc\u0086U7r<A\u0098F:\u0004\u0007\u001a\u00ee)=(\u00ac\u0010\u00bc~]x\u00d4Y+\u0082\u00c6\u00f8\u0004\u000b\n'|!".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = GuiUtil21.a(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                GuiUtil21.b = var18_6;
                GuiUtil21.c = new String[4];
                GuiUtil21.g = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[WatermarkWidget];
                var3_16 = 0;
                var4_17 = "Yh\u00b7\u00d3\u00af\u0091\"\u00f6\u00b3\u00f5\t\u00e6\u00a2\u0006)\u00cd";
                var5_18 = "Yh\u00b7\u00d3\u00af\u0091\"\u00f6\u00b3\u00f5\t\u00e6\u00a2\u0006)\u00cd".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        GuiUtil21.e = var6_15;
        GuiUtil21.f = new Integer[WatermarkWidget];
        GuiUtil21.A = new GuiUtil21();
        GuiUtil21.s = "^";
        GuiUtil21.q = new ArrayList<E>();
        GuiUtil21.m = new CommandDispatcher();
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.B, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.S, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.g, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.e, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.a, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.I, var24_3);
        GuiUtil21.A.H((char)var22Fixall, var23_2, obfMemberA.R, var24_3);
    }

    private static CommandSyntaxException a(CommandSyntaxException commandSyntaxException) {
        return commandSyntaxException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4E88;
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
                throw new RuntimeException("su/catlean/GuiUtil21", exception);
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
            GuiUtil21.c[n11] = GuiUtil21.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil21.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x38FC;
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
                throw new RuntimeException("su/catlean/GuiUtil21", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil21.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil21.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil21.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

