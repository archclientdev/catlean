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
import kotlin.text.StringsKt;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class AntiResourcePack
extends ModuleBase {
    @NotNull
    public static final AntiResourcePack v;
    private static boolean m;
    private static boolean Q;
    private static int M;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AntiResourcePack(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x18685FB70603L;
        long cfr_ignored_0 = 0x6D91AD7A5613C9EAL ^ l10;
        super(l11, "anti-resource-pack", CategoryRegistry.V(), null, 4, null);
    }

    @Flow
    public final void Y(@NotNull ReceivePacket e10) {
        block10: {
            boolean bl2;
            long l10;
            block12: {
                block11: {
                    CallSite callSite;
                    block9: {
                        int n10;
                        block8: {
                            l10 = b ^ 0x7560B0233DF5L;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-5542202968091789589L, (long)l10);
                            Intrinsics.checkNotNullParameter(e10, "e");
                            callSite = callSite2;
                            try {
                                try {
                                    n10 = e10.getPacket() instanceof ResourcePackSendS2CPacket;
                                    if (callSite == false) break block8;
                                    if (n10 == 0) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                m = true;
                                Q = false;
                                n10 = 0;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        M = n10;
                        e10.cancel();
                    }
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block10;
                            if (callSite == false) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-5536439780827537065L, (long)l10);
        }
    }

    @Flow
    public final void U(@NotNull PlayerUpdateEvent e10) {
        CallSite callSite;
        long l10;
        block39: {
            double d10;
            block43: {
                long l11;
                long l12;
                block42: {
                    block40: {
                        block41: {
                            int n10;
                            block38: {
                                boolean bl2;
                                int n11;
                                int n12;
                                int n13;
                                block36: {
                                    block34: {
                                        block37: {
                                            CharSequence charSequence;
                                            Object object;
                                            block35: {
                                                long l13 = l10 = b ^ 0x63EBAF208B96L;
                                                long l14 = l13 ^ 0x110EFCE7D3C4L;
                                                n13 = (int)(l14 >>> 32);
                                                n12 = (int)(l14 << 32 >>> 40);
                                                n11 = (int)(l14 << 56 >>> 56);
                                                l12 = l13 ^ 0x3B0AFEFF0682L;
                                                long l15 = l13 ^ 0x5B0F4DC08B75L;
                                                l11 = l13 ^ 0x33C0C506271CL;
                                                CallSite callSite2 = ReflectionInterop.a("A", (long)393279128818040968L, (long)l10);
                                                Intrinsics.checkNotNullParameter(e10, "e");
                                                callSite = callSite2;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (callSite == false || (object = Mc.Y(l15).getServerInfo()) == null) break block34;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            String string = object.address;
                                                            charSequence = string;
                                                            object = string;
                                                            if (callSite == false) break block35;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (charSequence == null) break block34;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    object = (CharSequence)object;
                                                    long cfr_ignored_2 = 0x759485D766BE54D4L ^ l10;
                                                    charSequence = "crystalpvp.cc";
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    bl2 = StringsKt.contains$default((CharSequence)object, charSequence, false, WatermarkWidget, null);
                                                    if (callSite == false) break block36;
                                                    if (!bl2) break block37;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl2 = true;
                                                break block36;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        bl2 = false;
                                        break block36;
                                    }
                                    bl2 = false;
                                }
                                try {
                                    if (bl2) {
                                        this.l(n13, n12, (byte)n11);
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                try {
                                    n10 = m;
                                    if (callSite == false) break block38;
                                    if (n10 == 0) break block39;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n10 = M;
                            }
                            int n14 = n10;
                            try {
                                try {
                                    try {
                                        try {
                                            M = n14 + 1;
                                            long cfr_ignored_3 = 0x598457AEC118D706L ^ l10;
                                            long cfr_ignored_4 = 0x6FFF5D21E2BD0D40L ^ l10;
                                            double d11 = (double)M - ((double)15 + Math.random() * (double)15);
                                            d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                            if (callSite == false) break block40;
                                            if (d10 <= 0) break block41;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        d10 = (double)Q;
                                        if (callSite == false) break block40;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (d10 != false) break block41;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                VN0csc.G((Packet)new ResourcePackStatusC2SPacket(Mc.f(l12).getUuid(), ResourcePackStatusC2SPacket.Status.ACCEPTED), l11);
                                Q = true;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        long cfr_ignored_5 = 0x79016C12D8D39767L ^ l10;
                        long cfr_ignored_6 = 0x6935E9B78C09BE0EL ^ l10;
                        double d12 = (double)M - ((double)40 + Math.random() * (double)20);
                        d10 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                    }
                    try {
                        if (callSite == false) break block42;
                        if (d10 <= 0) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    d10 = (double)Q;
                }
                try {
                    try {
                        if (callSite == false) break block43;
                        if (d10 == false) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    VN0csc.G((Packet)new ResourcePackStatusC2SPacket(Mc.f(l12).getUuid(), ResourcePackStatusC2SPacket.Status.SUCCESSFULLY_LOADED), l11);
                    d10 = 0.0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            m = d10;
        }
        try {
            if (callSite == false) {
                ReflectionInterop.a("A", (Object)new int[1], (long)406662760594589215L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    AntiResourcePack.b = KeyCombiner.a(468768140031570180L, 984274718356653562L, MethodHandles.lookup().lookupClass()).a(33937356076377L);
                    var20 = AntiResourcePack.b ^ 93248135923395L;
                    EnumHolder135 = var20 ^ 29106754067388L;
                    var22Fixall = (int)(EnumHolder135 >>> 48);
                    var23_2 = (int)(EnumHolder135 << 16 >>> 32);
                    var24_3 = (int)(EnumHolder135 << 48 >>> 48);
                    AntiResourcePack.e = new HashMap<K, V>(13);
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
                    var18_6 = new String[WatermarkWidget];
                    var16_7 = 0;
                    var15_8 = "\u00a5@\u0004\u0081m\u00c3\u00eb\u0090\u00f4,\u00e6\u00b8\Quiver\u0018\u00c2\u009bj\u0090\u00ff\u00ae\u00c4\u00e2\u00aa(\u00faz\u0007\u0090\u00d81\u00da\u00f1\bc\u00af\u00c1\u0005l\u009f\u00ca\u00e60i\u0080\u0010>\u00d9&\u00a2xO\u000ec\u00dd\\\u000b\u008e\u00c6\u00c2\u00d32@\u009b\u008d";
                    var17_9 = "\u00a5@\u0004\u0081m\u00c3\u00eb\u0090\u00f4,\u00e6\u00b8\Quiver\u0018\u00c2\u009bj\u0090\u00ff\u00ae\u00c4\u00e2\u00aa(\u00faz\u0007\u0090\u00d81\u00da\u00f1\bc\u00af\u00c1\u0005l\u009f\u00ca\u00e60i\u0080\u0010>\u00d9&\u00a2xO\u000ec\u00dd\\\u000b\u008e\u00c6\u00c2\u00d32@\u009b\u008d".length();
                    var14_10 = 24;
                    var13_11 = -1;
lbl26:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var18_6[var16_7++] = AntiResourcePack.b(var19_12).intern();
                        if ((var13_11 += var14_10) < var17_9) {
                            var14_10 = var15_8.charAt(var13_11);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    ReflectionUtil156 = ++var13_11;
                    var19_12 = var11_4.doFinal(var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                AntiResourcePack.c = var18_6;
                AntiResourcePack.d = new String[WatermarkWidget];
                AntiResourcePack.i = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder136 = SecretKeyFactory.getInstance("DES");
                EnumHolder137 = new byte[8];
                ReflectionUtil157 = EnumHolder137;
                EnumHolder137[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    ReflectionUtil157 = ReflectionUtil157;
                    ReflectionUtil157[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)EnumHolder136.generateSecret(new DESKeySpec(ReflectionUtil157)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[4];
                var3_16 = 0;
                var4_17 = "4 \u00ba\u00c2\u0017\u0095\u00b9\u00f1|\u009b\t\u00fd$5\u00c4]";
                var5_18 = "4 \u00ba\u00c2\u0017\u0095\u00b9\u00f1|\u009b\t\u00fd$5\u00c4]".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    RenderUtil08 = var6_15;
                    ItemUtil10 = var3_16++;
                    v10 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v11 = -1;
                    break block13;
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    RenderUtil08[ItemUtil10] = v12;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u00d4\u00c36aru\u00e1\u00fb\u00e6{xd\u00d3r\u000b\u00a6";
                    var5_18 = "\u00d4\u00c36aru\u00e1\u00fb\u00e6{xd\u00d3r\u000b\u00a6".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        RenderUtil08 = var6_15;
                        ItemUtil10 = var3_16++;
                        v10 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v11 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    RenderUtil08[ItemUtil10] = v12;
                    if (var2_19 < var5_18) ** continue;
                    break block14;
                    break;
                }
            }
            var8_21 = v10;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v12 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v11) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl90:
                // 1 sources

                ** continue;
            }
        }
        AntiResourcePack.f = var6_15;
        AntiResourcePack.g = new Integer[4];
        AntiResourcePack.v = new AntiResourcePack((short)var22Fixall, var23_2, (short)var24_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4257;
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
                throw new RuntimeException("su/catlean/AntiResourcePack", exception);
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
            AntiResourcePack.d[n11] = AntiResourcePack.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiResourcePack.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiResourcePack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6CCE;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiResourcePack", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiResourcePack.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiResourcePack.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AntiResourcePack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiResourcePack.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiResourcePack.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

