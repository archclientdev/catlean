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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.RedstoneOreBlock;
import net.minecraft.block.TargetBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.InteractBlockEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class NoInteract
extends ModuleBase {
    @NotNull
    public static final NoInteract e;
    static final /* synthetic */ KProperty[] U;
    @NotNull
    private static final BooleanSetting S;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;

    private NoInteract(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2739096CCB29L;
        long cfr_ignored_0 = 0x6446C1411BB22970L ^ l10;
        super(l11, "no-interact", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean Y(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x2E8349A06920L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, U[0], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void m(InteractBlockEvent var1Fixall) {
        block66: {
            block65: {
                block63: {
                    block61: {
                        block62: {
                            block60: {
                                block59: {
                                    block58: {
                                        block57: {
                                            block56: {
                                                block55: {
                                                    block54: {
                                                        EnumHolder135 = var2_2 = NoInteract.b ^ 117134915309836L;
                                                        Proxy = EnumHolder135 ^ 54511891468205L;
                                                        var4_3 = (int)(Proxy >>> 48);
                                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                                        var7_6 = EnumHolder135 ^ 89678303201816L;
                                                        ShaderManager = EnumHolder135 ^ 130824663075569L;
                                                        var9_7 = (int)(ShaderManager >>> 48);
                                                        var10_8 = ShaderManager << 16 >>> 16;
                                                        var12_9 = EnumHolder135 ^ 57215714295909L;
                                                        Internal36 = ReflectionInterop.a("A", (long)669245096988553275L, (long)var2_2);
                                                        ReflectionUtil156 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var1Fixall.getHitResult().getBlockPos()).getBlock();
                                                        308528824501854076L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, "getBlock(...)");
                                                        var15_10 = ReflectionUtil156;
                                                        var14_11 = Internal36;
                                                        try {
                                                            try {
                                                                EnumHolder136 = this.Y((short)var9_7, var10_8);
                                                                if (var14_11 != null) break block54;
                                                                if (!EnumHolder136) {
                                                                }
                                                                ** GOTO lbl151
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder136 = InteractUtil.j.n(var12_9, var15_10);
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var14_11 != null) break block55;
                                                            if (!EnumHolder136) {
                                                            }
                                                            ** GOTO lbl151
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder136 = var15_10 instanceof FenceBlock;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var14_11 != null) break block56;
                                                        if (!EnumHolder136) {
                                                        }
                                                        ** GOTO lbl151
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder136 = var15_10 instanceof FenceGateBlock;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var14_11 != null) break block57;
                                                    if (!EnumHolder136) {
                                                    }
                                                    ** GOTO lbl151
                                                }
                                                catch (NumberFormatException v12) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder136 = var15_10 instanceof TrapdoorBlock;
                                            }
                                            catch (NumberFormatException v13) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var14_11 != null) break block58;
                                                if (!EnumHolder136) {
                                                }
                                                ** GOTO lbl151
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder136 = var15_10 instanceof DoorBlock;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var14_11 != null) break block59;
                                            if (!EnumHolder136) {
                                            }
                                            ** GOTO lbl151
                                        }
                                        catch (NumberFormatException v16) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder136 = var15_10 instanceof TargetBlock;
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (var14_11 != null) break block60;
                                        if (!EnumHolder136) {
                                        }
                                        ** GOTO lbl151
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = var15_10 instanceof RedstoneOreBlock;
                                }
                                catch (NumberFormatException v19) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var14_11 != null) break block61;
                                    if (!EnumHolder136) break block62;
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
lbl151:
                                // 8 sources

                                var1Fixall.cancel();
                            }
                            catch (NumberFormatException v21) {
                                throw new NumberFormatException();
                            }
                        }
                        EnumHolder136 = Intrinsics.areEqual(Mc.f(var7_6).getOffHandStack().getItem(), Items.PLAYER_HEAD);
                    }
                    try {
                        block64: {
                            try {
                                try {
                                    try {
                                        if (var14_11 != null) break block63;
                                        if (!EnumHolder136) break block64;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    v23 = var1Fixall;
                                    if (var14_11 != null) break block65;
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                if (v23.getHand() != Hand.OFF_HAND) {
                                }
                                ** GOTO lbl210
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                        }
                        EnumHolder136 = Intrinsics.areEqual(Mc.f(var7_6).getMainHandStack().getItem(), Items.PLAYER_HEAD);
                    }
                    catch (NumberFormatException v26) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            if (!EnumHolder136) break block66;
                            v23 = var1Fixall;
                            if (var14_11 != null) break block65;
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                        if (v23.getHand() != Hand.MAIN_HAND) break block66;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
lbl210:
                    // WatermarkWidget sources

                    v23 = var1Fixall;
                }
                catch (NumberFormatException v29) {
                    throw new NumberFormatException();
                }
            }
            v23.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    NoInteract.b = KeyCombiner.a(3791808187370892063L, 6197738559655395582L, MethodHandles.lookup().lookupClass()).a(248569083253019L);
                    EnumHolder135 = var16 = NoInteract.b ^ 82453040846337L;
                    var18Fixall = EnumHolder135 ^ 87697297829823L;
                    Proxy = EnumHolder135 ^ 64988112094804L;
                    var20_2 = (int)(Proxy >>> 32);
                    var21_3 = (int)(Proxy << 32 >>> 48);
                    var22_4 = (int)(Proxy << 48 >>> 48);
                    NoInteract.f = new HashMap<K, V>(13);
                    var7_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    ShaderManager = SecretKeyFactory.getInstance("DES");
                    Internal36 = new byte[8];
                    ReflectionUtil156 = Internal36;
                    Internal36[0] = (byte)(var16 >>> 56);
                    for (var8_6 = 1; var8_6 < 8; ++var8_6) {
                        ReflectionUtil156 = ReflectionUtil156;
                        ReflectionUtil156[var8_6] = (byte)(var16 << var8_6 * 8 >>> 56);
                    }
                    var7_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                    var14_7 = new String[5];
                    var12_8 = 0;
                    var11_9 = "4\u00aa?\u00b2>\"\u00b4-u\u0092\u008e\u008c\u0094J\u00dd\u00da-\u0097F\u0093\u00013\u0088j\u0012/Q<(\u00b4\u0094\u00cc\u00182~c\u0081\u0004\u00fcA\r\u00b5\u00ba\u00ce\u00e6\u00ac\u008f\u00cbNKX$\u0013\u00c1/\u00dc\u00b0 G\u00be\u00b4rx!\\\u00ef^\u001fN\u001c\u00dc\u001f\u0081\u0011\u00e22\u00c0\u009d\u000b\u00e5]\u0014\u001c\u00db\u00ee)\u00c1aO\u00ac";
                    var13_10 = "4\u00aa?\u00b2>\"\u00b4-u\u0092\u008e\u008c\u0094J\u00dd\u00da-\u0097F\u0093\u00013\u0088j\u0012/Q<(\u00b4\u0094\u00cc\u00182~c\u0081\u0004\u00fcA\r\u00b5\u00ba\u00ce\u00e6\u00ac\u008f\u00cbNKX$\u0013\u00c1/\u00dc\u00b0 G\u00be\u00b4rx!\\\u00ef^\u001fN\u001c\u00dc\u001f\u0081\u0011\u00e22\u00c0\u009d\u000b\u00e5]\u0014\u001c\u00db\u00ee)\u00c1aO\u00ac".length();
                    var10_11 = 32;
                    var9_12 = -1;
lbl27:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder136 = ++var9_12;
                        EnumHolder137 = var11_9.substring(EnumHolder136, EnumHolder136 + var10_11);
                        ReflectionUtil157 = -1;
                        break block12;
                        break;
                    }
lbl32:
                    // 1 sources

                    while (true) {
                        var14_7[var12_8++] = NoInteract.b(var15_13).intern();
                        if ((var9_12 += var10_11) < var13_10) {
                            var10_11 = var11_9.charAt(var9_12);
                            ** continue;
                        }
                        var11_9 = "~\u009c\u00bb\u00ca\u00ca\u00e3b\u00ce\u00bf\u0003  ?\u00d8\u00aai\u0083q\u00ea\u0005X\u00b1>\u008c3\u001e\u0091\u0003\u00ee\u00d0w\u0015 F\u00ca\u00bdi\u00f9\u00abP\u00a2n\u0096\u00fe;\u00df\u00f5\u00f6\"\u00d0\u0006ab\b\u00f3S\u00a1\u00ee\u0085\u00dc\u00a5\u00f8\u000b-\u00ba";
                        var13_10 = "~\u009c\u00bb\u00ca\u00ca\u00e3b\u00ce\u00bf\u0003  ?\u00d8\u00aai\u0083q\u00ea\u0005X\u00b1>\u008c3\u001e\u0091\u0003\u00ee\u00d0w\u0015 F\u00ca\u00bdi\u00f9\u00abP\u00a2n\u0096\u00fe;\u00df\u00f5\u00f6\"\u00d0\u0006ab\b\u00f3S\u00a1\u00ee\u0085\u00dc\u00a5\u00f8\u000b-\u00ba".length();
                        var10_11 = 32;
                        var9_12 = -1;
lbl41:
                        // WatermarkWidget sources

                        while (true) {
                            RenderUtil08 = ++var9_12;
                            EnumHolder137 = var11_9.substring(RenderUtil08, RenderUtil08 + var10_11);
                            ReflectionUtil157 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl46:
                    // 1 sources

                    while (true) {
                        var14_7[var12_8++] = NoInteract.b(var15_13).intern();
                        if ((var9_12 += var10_11) < var13_10) {
                            var10_11 = var11_9.charAt(var9_12);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_13 = var7_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                switch (ReflectionUtil157) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl58:
                    // 1 sources

                    ** continue;
                }
            }
            NoInteract.c = var14_7;
            NoInteract.d = new String[5];
            var2_14 = Cipher.getInstance("DES/CBC/NoPadding");
            ItemUtil10 = SecretKeyFactory.getInstance("DES");
            v10 = new byte[8];
            v11 = v10;
            v10[0] = (byte)(var16 >>> 56);
            for (var3_15 = 1; var3_15 < 8; ++var3_15) {
                v11 = v11;
                v11[var3_15] = (byte)(var16 << var3_15 * 8 >>> 56);
            }
            break block14;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
        var4_17 = -2499730171460679546L;
        var6_18 = var2_14.doFinal(new byte[]{(byte)(var4_17 >>> 56), (byte)(var4_17 >>> 48), (byte)(var4_17 >>> 40), (byte)(var4_17 >>> 32), (byte)(var4_17 >>> 24), (byte)(var4_17 >>> 16), (byte)(var4_17 >>> 8), (byte)var4_17});
        ** while (true)
        var0_16 = ((long)var6_18[0] & 255L) << 56 | ((long)var6_18[1] & 255L) << 48 | ((long)var6_18[WatermarkWidget] & 255L) << 40 | ((long)var6_18[3] & 255L) << 32 | ((long)var6_18[4] & 255L) << 24 | ((long)var6_18[5] & 255L) << 16 | ((long)var6_18[6] & 255L) << 8 | (long)var6_18[7] & 255L;
        var23_19 = new KProperty[1];
        173966310063614790L ^ var16;
        3700641875750365901L ^ var16;
        var23_19[0] = Reflection.property1(new PropertyReference1Impl(NoInteract.class, "allBlocks", "getAllBlocks()Z", 0));
        NoInteract.U = var23_19;
        NoInteract.e = new NoInteract(var20_2, (char)var21_3, var22_4);
        8007845891352810515L ^ var16;
        NoInteract.S = SettingFactory.R(NoInteract.e, "all-blocks", false, null, null, (int)var0_16, var18Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1A15;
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
                throw new RuntimeException("su/catlean/NoInteract", exception);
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
            NoInteract.d[n11] = NoInteract.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoInteract.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoInteract" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoInteract.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

