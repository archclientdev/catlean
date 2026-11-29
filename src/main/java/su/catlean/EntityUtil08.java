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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public abstract class EntityUtil08 {
    @NotNull
    private Vec3d w;
    private static ModuleBase[] h;
    private static final long CrystalDamageCalc;
    private static final String[] ItemMacroSerializer;
    private static final String[] LambdaFn04;
    private static final Map JsonUtil18;
    private static final long PolygonRenderPass;

    public EntityUtil08(long l10) {
        l10 = CrystalDamageCalc ^ l10;
        Vec3d vec3d = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil08.a("t", (int)6914, (long)(0x3F99546D9AF436CEL ^ l10))));
        this.w = vec3d;
    }

    @NotNull
    public abstract Rotation J(@NotNull Entity var1, @NotNull Rotation var2, long var3, boolean var5);

    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        Vec3d vec3d;
        Entity entity;
        CallSite callSite;
        long l10;
        block12: {
            int n10;
            block10: {
                long l11;
                block11: {
                    long l12 = a10;
                    l11 = l12 ^ 0x2DFE62FDCEF9L;
                    l10 = l12 ^ 0x4655C51AA6BEL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-3635495789866293468L, (long)a10);
                    Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil08.a("t", (int)20530, (long)(0x496BD3DB539C2A53L ^ a10))));
                    callSite = callSite2;
                    try {
                        try {
                            n10 = Mc.f(l11).isGliding();
                            if (callSite != null) break block10;
                            if (n10 == 0) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Vec3d vec3d2 = target.getEyePos();
                        Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)EntityUtil08.a("t", (int)166, (long)(0x42E282B9148B7AC6L ^ a10))));
                        return vec3d2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    entity = Mc.f(l11);
                    if (a10 <= 0L || callSite != null) break block12;
                    n10 = entity.age % (int)PolygonRenderPass;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (n10 == 0) {
                double d10 = RenderUtil.E.s(-0.1, 0.1, Math.random()) * 0.1;
                this.w = new Vec3d(d10, d10, d10);
            }
            entity = target;
        }
        try {
            Vec3d vec3d3 = EntityUtil03.R(l10, entity).add(this.w.x, (double)target.getHeight() / WatermarkWidget.0 + this.w.y, this.w.z);
            vec3d = vec3d3;
            Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)EntityUtil08.a("t", (int)32453, (long)(0x7C5F1C40B20684A6L ^ a10))));
            if (a10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-3611931616850735516L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return vec3d;
    }

    public boolean r() {
        return true;
    }

    public boolean w() {
        return true;
    }

    public static void U(ModuleBase[] k9Array) {
        h = k9Array;
    }

    public static ModuleBase[] d() {
        return h;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil08.ab = KeyCombiner.a(5195275657351140253L, 3996438825134264518L, MethodHandles.lookup().lookupClass()).a(58979978559319L);
                    var14 = EntityUtil08.ab ^ 71114005451588L;
                    EntityUtil08.eb = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", null, (long)9141507405763918479L, (long)var14);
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
                    var12_3 = new String[4];
                    var10_4 = 0;
                    var9_5 = "\u00b9\u0004\u00b3\u00ab]q\u008fbt1\u0093\u0088'\b\u00a2M(\u0087\u001d\u00eb{E$9\u00c4'\u00dfp\u00002RZYD\u00b8\u00ec\u00baK\u008d\u00e2\u00e8\u00ec\u00f8O\u00e9\u00deM\u00ce?\u00b3\u00b2\u00aa|\u00b4[+I";
                    var11_6 = "\u00b9\u0004\u00b3\u00ab]q\u008fbt1\u0093\u0088'\b\u00a2M(\u0087\u001d\u00eb{E$9\u00c4'\u00dfp\u00002RZYD\u00b8\u00ec\u00baK\u008d\u00e2\u00e8\u00ec\u00f8O\u00e9\u00deM\u00ce?\u00b3\u00b2\u00aa|\u00b4[+I".length();
                    var8_7 = 16;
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
                        var12_3[var10_4++] = EntityUtil08.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "z\u0087H\u00fe\u00a0\u009a\u00b5\u0016\"\u00a3\u0017\u00ed:/\u0099\u00e3\u00ef\u00b8\u00bd\u00ea\u00ad\u00e7^\u00a6PHM{U<p~\u0010Fr\t\u00e8\u008d\u00b5%}\u001c\u0015*\u0002o\u00e3'@";
                        var11_6 = "z\u0087H\u00fe\u00a0\u009a\u00b5\u0016\"\u00a3\u0017\u00ed:/\u0099\u00e3\u00ef\u00b8\u00bd\u00ea\u00ad\u00e7^\u00a6PHM{U<p~\u0010Fr\t\u00e8\u008d\u00b5%}\u001c\u0015*\u0002o\u00e3'@".length();
                        var8_7 = 32;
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
                        var12_3[var10_4++] = EntityUtil08.a(var13_9).intern();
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
            EntityUtil08.cb = var12_3;
            EntityUtil08.db = new String[4];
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
        var2_12 = -9137420868943209256L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityUtil08.ib = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3692;
        if (LambdaFn04[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])JsonUtil18.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    JsonUtil18.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil08", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = ItemMacroSerializer[n11].getBytes("ISO-8859-1");
            EntityUtil08.db[n11] = EntityUtil08.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return LambdaFn04[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

