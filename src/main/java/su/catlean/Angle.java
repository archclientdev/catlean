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

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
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
import kotlin.text.StringsKt;
import net.minecraft.client.network.ClientPlayerEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Angle
extends ReflectionUtil05 {
    @NotNull
    public static final Angle I;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map g;

    private Angle(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x52B8957E115FL;
        long cfr_ignored_0 = 0x71A093C7843CFB47L ^ l11;
        super("angle", l12);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        long l10 = a10 ^ 0x82178E1CF76L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(builder, (String)((Object)Angle.b("l", (int)412, (long)(0x11603B3263054A85L ^ a10))));
        CallSite callSite = Angle.b("l", (int)4020, (long)(0x69D2681967BC4A3L ^ a10));
        StringArgumentType stringArgumentType = StringArgumentType.string();
        Intrinsics.checkNotNullExpressionValue(stringArgumentType, (String)((Object)Angle.b("l", (int)3414, (long)(0x6D8484D1D3FB4645L ^ a10))));
        ArgumentType argumentType = (ArgumentType)stringArgumentType;
        RequiredArgumentBuilder requiredArgumentBuilder = this.k((String)((Object)callSite), n10, (char)n11, argumentType, (short)n12);
        CallSite callSite2 = Angle.b("l", (int)31414, (long)(0x4D836DB3259B1A0L ^ a10));
        StringArgumentType stringArgumentType2 = StringArgumentType.string();
        Intrinsics.checkNotNullExpressionValue(stringArgumentType2, (String)((Object)Angle.b("l", (int)3733, (long)(0x65669BB4E5C64584L ^ a10))));
        argumentType = (ArgumentType)stringArgumentType2;
        ((LiteralArgumentBuilder)builder.then(requiredArgumentBuilder.then(this.k((String)((Object)callSite2), n10, (char)n11, argumentType, (short)n12).executes(Angle::N)))).executes(Angle::A);
    }

    private static final float r(long l10, String string, float f10) {
        float f11;
        block12: {
            String string2;
            block8: {
                block9: {
                    float f12;
                    block11: {
                        block10: {
                            l10 = a ^ l10;
                            CallSite callSite = ReflectionInterop.a("A", (long)-7901233580076782862L, (long)l10);
                            try {
                                Float f13;
                                try {
                                    try {
                                        string2 = string;
                                        if (callSite != false) break block8;
                                        if (!StringsKt.startsWith$default(string2, "~", false, WatermarkWidget, null)) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (l10 <= 0L || (f13 = StringsKt.toFloatOrNull(StringsKt.removePrefix(string, (CharSequence)"~"))) == null) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                f12 = f13.floatValue();
                                break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        f12 = 0.0f;
                    }
                    float f14 = f12;
                    f11 = f10 + f14;
                    break block12;
                }
                string2 = string;
            }
            try {
                Float f15 = StringsKt.toFloatOrNull(string2);
                f11 = f15 != null ? f15.floatValue() : f10;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return f11;
    }

    private static final int N(CommandContext commandContext) {
        long l10;
        long l11 = l10 = a ^ 0x6A6D84DCBE76L;
        long l12 = l11 ^ 0x66EC2F3B6D95L;
        long l13 = l11 ^ 0x59D0E8E62D4EL;
        long cfr_ignored_0 = 0x7C64EDF62295CE9EL ^ l10;
        String string = (String)commandContext.getArgument("yaw", String.class);
        long cfr_ignoredFixall = 0x5043E793AF2A3C2CL ^ l10;
        String string2 = (String)commandContext.getArgument("pitch", String.class);
        ClientPlayerEntity clientPlayerEntity = Mc.f(l12);
        Intrinsics.checkNotNull(string);
        clientPlayerEntity.setYaw(Angle.r(l13, string, Mc.f(l12).getYaw()));
        ClientPlayerEntity clientPlayerEntity2 = Mc.f(l12);
        Intrinsics.checkNotNull(string2);
        clientPlayerEntity2.setPitch(Angle.r(l13, string2, Mc.f(l12).getPitch()));
        return 1;
    }

    private static final int A(CommandContext commandContext) {
        long l10 = a ^ 0x1293ACB038D7L;
        long l11 = l10 ^ 0x4D4C0A7365A2L;
        long cfr_ignored_0 = 0x68BF9954A4C28C07L ^ l10;
        I.O("angle <yaw> <pitch>", l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                Angle.a = KeyCombiner.a(7686222034304334475L, 1353786155461014437L, MethodHandles.lookup().lookupClass()).a(119344649122329L);
                var9 = Angle.a ^ 27505298049155L;
                EnumHolder135 = var9 ^ 136415985584546L;
                var11Fixall = (int)(EnumHolder135 >>> 32);
                var12_2 = EnumHolder135 << 32 >>> 32;
                Angle.g = new HashMap<K, V>(13);
                var0_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                Proxy = SecretKeyFactory.getInstance("DES");
                ShaderManager = new byte[8];
                Internal36 = ShaderManager;
                ShaderManager[0] = (byte)(var9 >>> 56);
                for (var1_4 = 1; var1_4 < 8; ++var1_4) {
                    Internal36 = Internal36;
                    Internal36[var1_4] = (byte)(var9 << var1_4 * 8 >>> 56);
                }
                var0_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                var7_5 = new String[9];
                var5_6 = 0;
                var4_7 = "\\v\u00c0\u00edv\u00a93iJ7\u0000}\u00e8\u00da\u0087\u00e5\u00abh\u001e\u00ce\u00d0{\u007fGS\u00f2Z\u0006\u0000\u0010\u00d8\u001d Nw\u00fb\u0083\u00d4V\fD\u0015\u00ddP9\u00ee\u00da\u00c9p\u00b6\u00aa\u00d9\u00fa\u00e0\u00e0'\u00bc\u00c7\u00e9\u00f0F2\u00b8\u0012i 1\u008d\u0000\u0014\u0017\u00daA\u000b~\u00a3V\u00d2G\u0006*sVtFW3\u00d8^~\u00ab\u00059\u0094\u00b2\u00d7\u00f1\u00ea\u0010\u0089R\u00eb1\u009f\u00a8\u00e9~Zo\u00fa\u00a8M\u00bbW\u00f2\u0010%9\u001d\u0097\u00d1;\u00a3\u00c5s'T\u00b6\u00a4qO\u00e7\u0010\u00f2IX\u00a7\u00a9\u00a0\u00e9?\u00e8\u0080\u000b(\u00d4\u00d5\u00caZ\u0010\u00f2\u00c0\u00da?\u00b6\u0019\u000b\u00d1$I\u0092T\u0006WTu";
                var6_8 = "\\v\u00c0\u00edv\u00a93iJ7\u0000}\u00e8\u00da\u0087\u00e5\u00abh\u001e\u00ce\u00d0{\u007fGS\u00f2Z\u0006\u0000\u0010\u00d8\u001d Nw\u00fb\u0083\u00d4V\fD\u0015\u00ddP9\u00ee\u00da\u00c9p\u00b6\u00aa\u00d9\u00fa\u00e0\u00e0'\u00bc\u00c7\u00e9\u00f0F2\u00b8\u0012i 1\u008d\u0000\u0014\u0017\u00daA\u000b~\u00a3V\u00d2G\u0006*sVtFW3\u00d8^~\u00ab\u00059\u0094\u00b2\u00d7\u00f1\u00ea\u0010\u0089R\u00eb1\u009f\u00a8\u00e9~Zo\u00fa\u00a8M\u00bbW\u00f2\u0010%9\u001d\u0097\u00d1;\u00a3\u00c5s'T\u00b6\u00a4qO\u00e7\u0010\u00f2IX\u00a7\u00a9\u00a0\u00e9?\u00e8\u0080\u000b(\u00d4\u00d5\u00caZ\u0010\u00f2\u00c0\u00da?\u00b6\u0019\u000b\u00d1$I\u0092T\u0006WTu".length();
                var3_9 = 32;
                var2_10 = -1;
lbl25:
                // WatermarkWidget sources

                while (true) {
                    ReflectionUtil156 = ++var2_10;
                    EnumHolder136 = var4_7.substring(ReflectionUtil156, ReflectionUtil156 + var3_9);
                    EnumHolder137 = -1;
                    break block10;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    var7_5[var5_6++] = Angle.b(var8_11).intern();
                    if ((var2_10 += var3_9) < var6_8) {
                        var3_9 = var4_7.charAt(var2_10);
                        ** continue;
                    }
                    var4_7 = "\b\u00ba6\u0094O\u00e0\u009f*\u00f7@\u00cd4\u0090yM~\u0010y\u00ba\u00fd\u00bb\u00b7+y\\mj\u00b2\u00c9\u00e5\u00d1s\u00eb";
                    var6_8 = "\b\u00ba6\u0094O\u00e0\u009f*\u00f7@\u00cd4\u0090yM~\u0010y\u00ba\u00fd\u00bb\u00b7+y\\mj\u00b2\u00c9\u00e5\u00d1s\u00eb".length();
                    var3_9 = 16;
                    var2_10 = -1;
lbl39:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil157 = ++var2_10;
                        EnumHolder136 = var4_7.substring(ReflectionUtil157, ReflectionUtil157 + var3_9);
                        EnumHolder137 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    var7_5[var5_6++] = Angle.b(var8_11).intern();
                    if ((var2_10 += var3_9) < var6_8) {
                        var3_9 = var4_7.charAt(var2_10);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_11 = var0_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        Angle.c = var7_5;
        Angle.e = new String[9];
        Angle.I = new Angle(var11Fixall, var12_2);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2869;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Angle", exception);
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
            Angle.e[n11] = Angle.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Angle.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Angle" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Angle.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

