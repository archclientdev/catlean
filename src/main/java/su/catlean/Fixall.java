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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil05;
import su.catlean.EntityUtil04;
import su.catlean.KeyCombiner;
import su.catlean.Mc;
import su.catlean.HDhNpc;

public final class Fixall
extends ReflectionUtil05 {
    @NotNull
    public static final Fixall a;
    private static final long c;
    private static final String[] e;
    private static final String[] g;
    private static final Map i;
    private static final long j;

    private Fixall(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1D16CC3B231CL;
        long cfr_ignored_0 = 0x7CBB009533D9E541L ^ l10;
        super("fixall", l11);
    }

    @Override
    public void T(long a10, @NotNull LiteralArgumentBuilder builder) {
        long l10 = a10 ^ 0x82178E1CF76L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(builder, (String)((Object)Fixall.b("v", (int)30039, (long)(0x2198FFCF529333C8L ^ a10))));
        CallSite callSite = Fixall.b("v", (int)20051, (long)(0x4040BE6A559788CAL ^ a10));
        IntegerArgumentType integerArgumentType = IntegerArgumentType.integer();
        Intrinsics.checkNotNullExpressionValue(integerArgumentType, (String)((Object)Fixall.b("v", (int)31358, (long)(0x3061ABC48F91BCE4L ^ a10))));
        ArgumentType argumentType = (ArgumentType)integerArgumentType;
        builder.then(this.k((String)((Object)callSite), n10, (char)n11, argumentType, (short)n12).executes(Fixall::l));
        builder.executes(Fixall::L);
    }

    public final void j(long delay, long a10) {
        long l10 = a10 = c ^ a10;
        long l11 = l10 ^ 0x2837C7CE6A79L;
        long l12 = l10 ^ 0x4683236607D9L;
        long l13 = l10 ^ 0x268690598A2EL;
        Mc.Y(l13).sendChatCommand((String)((Object)Fixall.b("v", (int)5538, (long)(0x5AFD38E7EE54B591L ^ a10))));
        Mc.r(l11).clickSlot(Mc.f((long)l12).currentScreenHandler.syncId, 1, Mc.f(l12).getInventory().getSelectedSlot(), SlotActionType.SWAP, (PlayerEntity)Mc.f(l12));
        HDhNpc u12 = HDhNpc.Z;
        int n10 = 0;
        boolean bl2 = false;
        u12.d().execute(new EntityUtil04(n10, delay));
    }

    private static final int l(CommandContext commandContext) {
        long l10 = c ^ 0x2D2D6791EBB5L;
        long l11 = l10 ^ 0x1A76BE71EE66L;
        long cfr_ignored_0 = 0x678243D5C8617FB2L ^ l10;
        long l12 = ((Number)commandContext.getArgument("delay", Integer.TYPE)).intValue();
        a.j(l12, l11);
        return 1;
    }

    private static final int L(CommandContext commandContext) {
        long l10 = c ^ 0x7156303550C1L;
        long l11 = l10 ^ 0x460DE9D55512L;
        a.j(j, l11);
        return 1;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Fixall.c = KeyCombiner.a(1909341030940494772L, 1825926459973715339L, MethodHandles.lookup().lookupClass()).a(3319516106543L);
                    var14 = Fixall.c ^ 7194420378121L;
                    var16Fixall = var14 ^ 48587023190379L;
                    Fixall.i = new HashMap<K, V>(13);
                    var5_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_3 = 1; var6_3 < 8; ++var6_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_3] = (byte)(var14 << var6_3 * 8 >>> 56);
                    }
                    var5_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_4 = new String[6];
                    var10_5 = 0;
                    var9_6 = "M\u0081\u001a\u008ar\u0093\u00b3\u008f\u008c\u0010\u0011\u00eeB\u00b6\u00ee\u0015\u00b7\bu\u00a5\u00ab\u00ed\u00a4\u00b4\u00be\u00b7\u009f\u0093z\u00bb\u00f9\u00d8\u0010\u00b2Qz\u00bb\u0015\u00fd\u00f0\u001csTF\u00bd\u00ae\u00c6m\u00df \u0001\u0004A\u0099\u009f\u00e3a\u00e0p\u00b6\u00e4\u0095\u00f0\u0011\u0001\u00f5\u00e8\n\u00fd;\u00a0\u00da\u0086\u000f\u001a\u00deB\u00c91\u00d4\"\u009b\u0010}\u009c\u00d6\u0018\u00f8\u00cf\u0088\u00fc\u00c7\u00dd\u00ab\n\u00fd\u00a1\u009bF";
                    var11_7 = "M\u0081\u001a\u008ar\u0093\u00b3\u008f\u008c\u0010\u0011\u00eeB\u00b6\u00ee\u0015\u00b7\bu\u00a5\u00ab\u00ed\u00a4\u00b4\u00be\u00b7\u009f\u0093z\u00bb\u00f9\u00d8\u0010\u00b2Qz\u00bb\u0015\u00fd\u00f0\u001csTF\u00bd\u00ae\u00c6m\u00df \u0001\u0004A\u0099\u009f\u00e3a\u00e0p\u00b6\u00e4\u0095\u00f0\u0011\u0001\u00f5\u00e8\n\u00fd;\u00a0\u00da\u0086\u000f\u001a\u00deB\u00c91\u00d4\"\u009b\u0010}\u009c\u00d6\u0018\u00f8\u00cf\u0088\u00fc\u00c7\u00dd\u00ab\n\u00fd\u00a1\u009bF".length();
                    var8_8 = 32;
                    var7_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_9;
                        ReflectionUtil156 = var9_6.substring(Internal36, Internal36 + var8_8);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl27:
                    // 1 sources

                    while (true) {
                        var12_4[var10_5++] = Fixall.b(var13_10).intern();
                        if ((var7_9 += var8_8) < var11_7) {
                            var8_8 = var9_6.charAt(var7_9);
                            ** continue;
                        }
                        var9_6 = "`!\u00bfU\r_\u009d<\u00e8-0\u0081$\u0019W\u00da\u0010\u00c2\u00b0\u00bc\u00d8\u00a8)u\u000e\u00eb\u0093\u00ce\u00c1o\u0093T\u00c0";
                        var11_7 = "`!\u00bfU\r_\u009d<\u00e8-0\u0081$\u0019W\u00da\u0010\u00c2\u00b0\u00bc\u00d8\u00a8)u\u000e\u00eb\u0093\u00ce\u00c1o\u0093T\u00c0".length();
                        var8_8 = 16;
                        var7_9 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_9;
                            ReflectionUtil156 = var9_6.substring(EnumHolder137, EnumHolder137 + var8_8);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl41:
                    // 1 sources

                    while (true) {
                        var12_4[var10_5++] = Fixall.b(var13_10).intern();
                        if ((var7_9 += var8_8) < var11_7) {
                            var8_8 = var9_6.charAt(var7_9);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_10 = var5_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            Fixall.e = var12_4;
            Fixall.g = new String[6];
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_12] = (byte)(var14 << var1_12 * 8 >>> 56);
            }
            break block14;
lbl67:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = 5786902398752600595L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        Fixall.j = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        Fixall.a = new Fixall(var16Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x25E2;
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
                throw new RuntimeException("su/catlean/Fixall", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            Fixall.g[n11] = Fixall.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Fixall.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Fixall" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Fixall.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

