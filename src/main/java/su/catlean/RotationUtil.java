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

import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.MatrixUtil;
import su.catlean.MatrixUtil01;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class RotationUtil {
    @NotNull
    public static final RotationUtil l;
    @NotNull
    private static final ArrayList B;
    private static boolean I;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    private RotationUtil() {
    }

    @Flow
    private final void Z(Render3DEvent render3DEvent) {
        block13: {
            CallSite callSite;
            long l10;
            long l11;
            int n10;
            int n11;
            int n12;
            long l12;
            long l13;
            long l14;
            block11: {
                block12: {
                    long l15 = l14 = a ^ 0x4EA1E2689D8L;
                    l13 = l15 ^ 0x5E7EC2F33E56L;
                    l12 = l15 ^ 0x15BA82FC2689L;
                    long l16 = l15 ^ 0xC5265318659L;
                    n12 = (int)(l16 >>> 48);
                    n11 = (int)(l16 << 16 >>> 48);
                    n10 = (int)(l16 << 32 >>> 32);
                    l11 = l15 ^ 0xEB4F2D576AAL;
                    l10 = l15 ^ 0x69FFEEB9F5AFL;
                    callSite = ReflectionInterop.a("A", (long)-830145437702416414L, (long)l14);
                    try {
                        try {
                            if (callSite != null) break block11;
                            if (!B.isEmpty()) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                render3DEvent.getStack().push();
                MatrixStack matrixStack = render3DEvent.getStack();
                Quaternionf quaternionf = RotationAxis.POSITIVE_Y.rotation(-ProjectionUtil.A.h());
                long cfr_ignored_0 = 0x4835550C7C043ADDL ^ l14;
                Intrinsics.checkNotNullExpressionValue(quaternionf, "rotation(...)");
                MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l13);
                MatrixStack matrixStack2 = render3DEvent.getStack();
                Quaternionf quaternionf2 = RotationAxis.POSITIVE_X.rotation(-ProjectionUtil.A.f());
                long cfr_ignoredFixall = 0x3FC88CB6FFE86D19L ^ l14;
                Intrinsics.checkNotNullExpressionValue(quaternionf2, "rotation(...)");
                MatrixUtil01.A(matrixStack2, (Quaternionfc)quaternionf2, l13);
            }
            GpuTextureView gpuTextureView = Mc.H((short)n12, (short)n11, n10).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView();
            long cfr_ignored_2 = 0x51CC3F8B24BB7753L ^ l14;
            Intrinsics.checkNotNullExpressionValue(gpuTextureView, "getTextureView(...)");
            GpuTextureView gpuTextureView2 = gpuTextureView;
            VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
            long cfr_ignored_3 = 0x6B4A6B710AE708EBL ^ l14;
            Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_TEX_COLOR");
            PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, B.size(), false, 4, l12, null);
            MatrixStack matrixStack = new MatrixStack();
            Quaternionf quaternionf = RotationAxis.POSITIVE_X.rotation(ProjectionUtil.A.f());
            long cfr_ignored_4 = 0x3FC88CB6FFE86D19L ^ l14;
            Intrinsics.checkNotNullExpressionValue(quaternionf, "rotation(...)");
            MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l13);
            Quaternionf quaternionf3 = RotationAxis.POSITIVE_Y.rotation(ProjectionUtil.A.h());
            long cfr_ignored_5 = 0x3FC88CB6FFE86D19L ^ l14;
            Intrinsics.checkNotNullExpressionValue(quaternionf3, "rotation(...)");
            MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf3, l13);
            Quaternionf quaternionf4 = new Quaternionf().rotateYXZ(-ProjectionUtil.A.r(), ProjectionUtil.A.f(), 0.0f);
            Iterable iterable = B;
            boolean bl2 = false;
            for (Object t10 : iterable) {
                block14: {
                    MatrixUtil ft2 = (MatrixUtil)t10;
                    boolean bl3 = false;
                    try {
                        try {
                            try {
                                if (callSite != null) break block13;
                                if (callSite != null) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!ProjectionUtil.A.p().intersectPoint(ft2.H().x, ft2.H().y, ft2.H().z)) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Intrinsics.checkNotNull(quaternionf4);
                        ft2.a(matrixStack, (Quaternionfc)quaternionf4, ib2, l11);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (callSite == null) continue;
                break;
            }
            long cfr_ignored_6 = 0x23ED7107E073EB9AL ^ l14;
            PolygonRenderPass.j(ib2, ShaderManager.S.H(), null, l10, null, render3DEvent.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", gpuTextureView2)), (int)e, null);
            render3DEvent.getStack().pop();
        }
    }

    @Flow
    private final void k(PlayerUpdateEvent playerUpdateEvent) {
        B.removeIf(arg_0 -> RotationUtil.N(RotationUtil::T, arg_0));
    }

    public final boolean y(@NotNull MatrixUtil p10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        return B.add(p10);
    }

    private static final boolean T(MatrixUtil ft2) {
        long l10 = a ^ 0x4903A9DBA856L;
        long l11 = l10 ^ 0x33E8DC0346ACL;
        long cfr_ignored_0 = 0x7FC9AE11932F44B3L ^ l10;
        Intrinsics.checkNotNullParameter(ft2, "it");
        return ft2.a(l11);
    }

    private static final boolean N(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    RotationUtil.a = KeyCombiner.a(9076902524234505261L, 1655367596142802056L, MethodHandles.lookup().lookupClass()).a(17179352316863L);
                    var14 = RotationUtil.a ^ 98199950846062L;
                    RotationUtil.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (boolean)false, (long)-7763686959821067622L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[6];
                    var10_4 = 0;
                    var9_5 = "\u00dejX!b\u00b3\u00c6\u00b6[F\u00d25'\u00a1\u00e5\u0004\u0084\u0090wG\u00fd\u00b0)\f\u0010\u00d9\u000b\u00b5\u00ef9!\u00be\u00de\u00dc\u00dcb\u0091N\u001bY\u00fa\u0018\u00a4*\u008f\u00e6\u009e]*\u00835b\u00d5,\u009b\u00af\u0006\ryP6\u00a1A\u0086k\u0005(\u0080\u001f]\u00a2\u00aa\u00e3\u00aa\u001cLp~c\u0089\u00b8{\u00a2T\u0004\u000f\u0095Yr\u0016\u00bcv\u0094f\u00eb)/\u00edS5U\u009b\u0014\u009a\"\u0086\u00cd";
                    var11_6 = "\u00dejX!b\u00b3\u00c6\u00b6[F\u00d25'\u00a1\u00e5\u0004\u0084\u0090wG\u00fd\u00b0)\f\u0010\u00d9\u000b\u00b5\u00ef9!\u00be\u00de\u00dc\u00dcb\u0091N\u001bY\u00fa\u0018\u00a4*\u008f\u00e6\u009e]*\u00835b\u00d5,\u009b\u00af\u0006\ryP6\u00a1A\u0086k\u0005(\u0080\u001f]\u00a2\u00aa\u00e3\u00aa\u001cLp~c\u0089\u00b8{\u00a2T\u0004\u000f\u0095Yr\u0016\u00bcv\u0094f\u00eb)/\u00edS5U\u009b\u0014\u009a\"\u0086\u00cd".length();
                    var8_7 = 24;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = RotationUtil.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "7EV\u00b2\u00d1\u009c\\\u0084\u0098&\u00b94\u00edq\u0018\u00e3\r\u00bc\u00c0\u009c\u00b9\u00a2\u00b4\u00bd0\u00c1#\r\u0080m\u00d0\u0091jkX\u0011\u000f\u00c7\u008f\u0012\u00d90\u00dac\u0081y\u00eb\u00bc\u00c5\t\u00d1z\u0002\f\u00b9\u00ea\u00a4u\u00a89\u00a1p\u00b4r\u00b3\u00fa\u00152\u0018e\u00e2\u00d2\u00a4";
                        var11_6 = "7EV\u00b2\u00d1\u009c\\\u0084\u0098&\u00b94\u00edq\u0018\u00e3\r\u00bc\u00c0\u009c\u00b9\u00a2\u00b4\u00bd0\u00c1#\r\u0080m\u00d0\u0091jkX\u0011\u000f\u00c7\u008f\u0012\u00d90\u00dac\u0081y\u00eb\u00bc\u00c5\t\u00d1z\u0002\f\u00b9\u00ea\u00a4u\u00a89\u00a1p\u00b4r\u00b3\u00fa\u00152\u0018e\u00e2\u00d2\u00a4".length();
                        var8_7 = 24;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = RotationUtil.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            RotationUtil.b = var12_3;
            RotationUtil.c = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -627299451425032431L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        RotationUtil.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        RotationUtil.l = new RotationUtil();
        RotationUtil.B = new ArrayList<E>();
    }

    public static void S(boolean bl2) {
        I = bl2;
    }

    public static boolean G() {
        return I;
    }

    public static boolean V() {
        boolean bl2 = RotationUtil.G();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw RotationUtil.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2709;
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
                throw new RuntimeException("su/catlean/RotationUtil", exception);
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
            RotationUtil.c[n11] = RotationUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RotationUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RotationUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RotationUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

