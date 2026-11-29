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
import kotlin.ranges.RangesKt;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil142 {
    @NotNull
    private final PlayerEntityModel J;
    @NotNull
    private final PlayerEntityRenderState o;
    @NotNull
    private Vec3d X;
    @NotNull
    private final Identifier T;
    private float a;
    private float G;
    @NotNull
    private Vec3d I;
    private static String[] e;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;

    public ReflectionUtil142(@NotNull PlayerEntityModel model, long a10, @NotNull PlayerEntityRenderState state, @NotNull Vec3d pos, @NotNull Identifier texture, float alpha) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(model, (String)((Object)ReflectionUtil142.a("j", (int)27233, (long)(0x1CFD8D6A18BAC9D6L ^ a10))));
        Intrinsics.checkNotNullParameter(state, (String)((Object)ReflectionUtil142.a("j", (int)26038, (long)(0x7630399BA2264603L ^ a10))));
        Intrinsics.checkNotNullParameter(pos, (String)((Object)ReflectionUtil142.a("j", (int)13980, (long)(0x52092EE73167952AL ^ a10))));
        Intrinsics.checkNotNullParameter(texture, (String)((Object)ReflectionUtil142.a("j", (int)4748, (long)(0x232401370F5D3138L ^ a10))));
        this.J = model;
        CallSite callSite = ReflectionInterop.a("A", (long)760139899380141659L, (long)a10);
        try {
            this.o = state;
            this.X = pos;
            this.T = texture;
            this.G = this.a = alpha;
            this.I = this.X;
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)759391986862377266L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @NotNull
    public final PlayerEntityModel i() {
        return this.J;
    }

    @NotNull
    public final PlayerEntityRenderState H() {
        return this.o;
    }

    @NotNull
    public final Vec3d O() {
        return this.X;
    }

    public final void B(@NotNull Vec3d vec3d, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)ReflectionUtil142.a("j", (int)14664, (long)(0x7E22C2951B41BB21L ^ a10))));
        this.X = vec3d;
    }

    @NotNull
    public final Identifier l() {
        return this.T;
    }

    public final float I() {
        return this.a;
    }

    public final void B(float f10) {
        this.a = f10;
    }

    public final boolean W(float aSpeed, float ySpeed, long a10) {
        float f10;
        block4: {
            block5: {
                a10 = b ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)8492316823548915981L, (long)a10);
                try {
                    try {
                        float f11 = this.a - 0.0f;
                        f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                        if (callSite == null) break block4;
                        if (f10 > 0) break block5;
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
            this.G = this.a;
            this.a -= aSpeed;
            this.I = this.X;
            this.X = new Vec3d(this.X.x, this.X.y + (double)ySpeed, this.X.z);
            f10 = 0.0f;
        }
        return (boolean)f10;
    }

    public final float h(long l10) {
        float f10;
        long l11 = (l10 = b ^ l10) ^ 0xB94C1F85AC6L;
        CallSite callSite = ReflectionInterop.a("A", (long)5636979752328743661L, (long)l10);
        try {
            f10 = RangesKt.coerceIn(RenderUtil.E.i(this.G, this.a, ProjectionUtil.A.s(l11)), 0.0f, 255.0f) / 255.0f;
            if (ReflectionInterop.a("A", (long)5675812629874559918L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new String[4], (long)5648678386648336127L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    @NotNull
    public final Vec3d y(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x48A23E558CF7L;
        long l13 = l11 ^ 0x5828903A66C2L;
        return ProjectionUtil.A.J(this.I, this.X, ProjectionUtil.A.s(l12), l13);
    }

    public static void A(String[] stringArray) {
        e = stringArray;
    }

    public static String[] b() {
        return e;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil142.b = KeyCombiner.a(2827582251493213249L, 6079305591789592606L, MethodHandles.lookup().lookupClass()).a(58915318688061L);
                var9 = ReflectionUtil142.b ^ 18389036036429L;
                ReflectionUtil142.f = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new String[5], (long)1004371262436509035L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "\u0001\u00df\u0007\u0005\u0080\u00e0\u0091=q\u0088\u00f8\r\u0001\u00a5x\u009a\u0010rt\u000e\u007f\u00d9\u00fd\u007f\u00ea\u007f'W\u00a8\b\u00c6\u0007\u00cf\u0010vb4\u00b4\u00b5\u00d9\u009c7\u001bv\u008f\u0019\u0000\u0089\u0010\u0019";
                var6_6 = "\u0001\u00df\u0007\u0005\u0080\u00e0\u0091=q\u0088\u00f8\r\u0001\u00a5x\u009a\u0010rt\u000e\u007f\u00d9\u00fd\u007f\u00ea\u007f'W\u00a8\b\u00c6\u0007\u00cf\u0010vb4\u00b4\u00b5\u00d9\u009c7\u001bv\u008f\u0019\u0000\u0089\u0010\u0019".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil142.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ea~\"\u00d3\u0005-\u00c2kWFi\u00a6\u0010\u00c6\u00e5\u00bf\u0010\u0001V\u0012F\u00b3\u00ed\u00c6~\u00f0^WatermarkWidget\u0090\u0016%\u00c0\u00a0";
                    var6_6 = "\u00ea~\"\u00d3\u0005-\u00c2kWFi\u00a6\u0010\u00c6\u00e5\u00bf\u0010\u0001V\u0012F\u00b3\u00ed\u00c6~\u00f0^WatermarkWidget\u0090\u0016%\u00c0\u00a0".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil142.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil142.c = var7_3;
        ReflectionUtil142.d = new String[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2813;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/ReflectionUtil142", exception);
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
            ReflectionUtil142.d[n11] = ReflectionUtil142.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil142.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil142" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil142.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

