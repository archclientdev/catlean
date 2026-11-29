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
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.KeyCombiner;
import su.catlean.GuiUtil21;

public final class Gps
extends ReflectionUtil05 {
    @NotNull
    public static final Gps e;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map i;

    private Gps(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x22EFFF7EAF1DL;
        long cfr_ignored_0 = 0x28EDC1B884E586D7L ^ l10;
        super("gps", l11);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        long l10 = a10;
        long l11 = l10 ^ 0x82178E1CF76L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x3FF73AC42688L;
        Intrinsics.checkNotNullParameter(builder, (String)((Object)Gps.b("m", (int)31641, (long)(0x4588C2D3D7CB9CD8L ^ a10))));
        builder.then(this.t(l12, (String)((Object)Gps.b("m", (int)20916, (long)(0x648D7886E50FB6F0L ^ a10)))).executes(Gps::F));
        IntegerArgumentType integerArgumentType = IntegerArgumentType.integer();
        Intrinsics.checkNotNullExpressionValue(integerArgumentType, (String)((Object)Gps.b("m", (int)20662, (long)(0x2C815D0290D337F0L ^ a10))));
        ArgumentType argumentType = (ArgumentType)integerArgumentType;
        RequiredArgumentBuilder requiredArgumentBuilder = this.k("x", n10, (char)n11, argumentType, (short)n12);
        IntegerArgumentType integerArgumentType2 = IntegerArgumentType.integer();
        Intrinsics.checkNotNullExpressionValue(integerArgumentType2, (String)((Object)Gps.b("m", (int)31704, (long)(0x7597D482C2B09C9FL ^ a10))));
        argumentType = (ArgumentType)integerArgumentType2;
        builder.then(requiredArgumentBuilder.then(this.k("z", n10, (char)n11, argumentType, (short)n12).executes(Gps::P)));
        builder.executes(Gps::s);
    }

    private static final int F(CommandContext commandContext) {
        GuiUtil21.A.J(null);
        return 1;
    }

    private static final int P(CommandContext commandContext) {
        Integer n10 = (Integer)commandContext.getArgument("x", Integer.TYPE);
        Integer n11 = (Integer)commandContext.getArgument("z", Integer.TYPE);
        Intrinsics.checkNotNull(n10);
        int n12 = n10;
        Intrinsics.checkNotNull(n11);
        GuiUtil21.A.J(new BlockPos(n12, 0, n11.intValue()));
        return 1;
    }

    private static final int s(CommandContext commandContext) {
        long l10 = a ^ 0xFDE1E3E4B95L;
        long l11 = l10 ^ 0x1E80C7A47D0L;
        long cfr_ignored_0 = 0x67D0EF6488D39ED4L ^ l10;
        e.O("gps <off / x z>", l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                Gps.a = KeyCombiner.a(6145295821228050489L, 4577888435940690091L, MethodHandles.lookup().lookupClass()).a(70752589199977L);
                var9 = Gps.a ^ 92082163088251L;
                var11Fixall = var9 ^ 78053099668504L;
                Gps.i = new HashMap<K, V>(13);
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
                var7_4 = new String[6];
                var5_5 = 0;
                var4_6 = "L\u00d3g\u001c,\u00a0V\u0018\u00bc\u00a2*FakePlayer\u008f\u00ec<\u0010\u00dc\u00fcR\u00ab\u00ba!\u00cc\u00c2\u00bb\u0015\u0087\u0005\u00ff\u00c9\u00b5q \u00eeE<\u0094\u0005R<\u001dv\u00a25`Q\u00d3\u00af\u0086\u00f5\u00e1\u00fboH\u00ee5\u0095\"\u00f3(b\u009ft\u00eaP \u00ed\u00ff\n\u00aa(\u00a6H\u00cb\u00da\u00e8\u00c2}\u0010\u00dfFV\u00e7\u008f(\u00d6\u00e4\u0016\u00f1\u009c\u00e8K\r\u00f1\u0090\u00a7\u00e4\u00d5";
                var6_7 = "L\u00d3g\u001c,\u00a0V\u0018\u00bc\u00a2*FakePlayer\u008f\u00ec<\u0010\u00dc\u00fcR\u00ab\u00ba!\u00cc\u00c2\u00bb\u0015\u0087\u0005\u00ff\u00c9\u00b5q \u00eeE<\u0094\u0005R<\u001dv\u00a25`Q\u00d3\u00af\u0086\u00f5\u00e1\u00fboH\u00ee5\u0095\"\u00f3(b\u009ft\u00eaP \u00ed\u00ff\n\u00aa(\u00a6H\u00cb\u00da\u00e8\u00c2}\u0010\u00dfFV\u00e7\u008f(\u00d6\u00e4\u0016\u00f1\u009c\u00e8K\r\u00f1\u0090\u00a7\u00e4\u00d5".length();
                var3_8 = 16;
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
                    var7_4[var5_5++] = Gps.b(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "\u0002\u00bc\u0082\u0098\u00e8H\u0097;\u0090\u00d8\u001ff6\u0089\u00c9F U\u00c7\u00c5*v$\u00b6f\u00f0\u00bf\u001d\u00e4\u0006\u00079El\u009e\u00ed\u00b8$\u0093\u0080\u00063nk\u00dd\u0012\f>\u00c2";
                    var6_7 = "\u0002\u00bc\u0082\u0098\u00e8H\u0097;\u0090\u00d8\u001ff6\u0089\u00c9F U\u00c7\u00c5*v$\u00b6f\u00f0\u00bf\u001d\u00e4\u0006\u00079El\u009e\u00ed\u00b8$\u0093\u0080\u00063nk\u00dd\u0012\f>\u00c2".length();
                    var3_8 = 16;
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
                    var7_4[var5_5++] = Gps.b(var8_10).intern();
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
        Gps.c = var7_4;
        Gps.g = new String[6];
        Gps.e = new Gps(var11Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x43D;
        if (g[n11] == null) {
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
                throw new RuntimeException("su/catlean/Gps", exception);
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
            Gps.g[n11] = Gps.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Gps.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Gps" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Gps.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

