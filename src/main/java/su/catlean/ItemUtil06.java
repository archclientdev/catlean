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
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.TridentItem;
import org.jetbrains.annotations.NotNull;
import su.catlean.ItemUtil;
import su.catlean.ItemUtil05;
import su.catlean.Internal17;
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder85;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;

public final class ItemUtil06
implements Internal17 {
    @NotNull
    public static final ItemUtil06 Z;
    private static int r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private ItemUtil06() {
    }

    public final boolean X(boolean onlyWeapon, @NotNull EnumHolder85 switchMode, long a10) {
        boolean bl2;
        block26: {
            block27: {
                boolean bl3;
                block29: {
                    block33: {
                        block32: {
                            CallSite callSite;
                            long l10;
                            long l11;
                            block28: {
                                block31: {
                                    block30: {
                                        long l12 = a10 = a ^ a10;
                                        long l13 = l12 ^ 0x7631FD222016L;
                                        long l14 = l12 ^ 0x7F5F3D007CD9L;
                                        l11 = l12 ^ 0x58D88CB28A4DL;
                                        l10 = l12 ^ 0x6A9FCDCB7499L;
                                        Intrinsics.checkNotNullParameter((Object)switchMode, (String)((Object)ItemUtil06.a("x", (int)27864, (long)(0x3F8345BFCCE3657AL ^ a10))));
                                        CallSite callSite2 = ReflectionInterop.a("A", (long)9218761829304239853L, (long)a10);
                                        ItemStack itemStack = Mc.f(l14).getMainHandStack();
                                        Intrinsics.checkNotNullExpressionValue(itemStack, (String)((Object)ItemUtil06.a("x", (int)9329, (long)(0x36FA8DE7EFE7ADD0L ^ a10))));
                                        ItemStack itemStack2 = itemStack;
                                        callSite = callSite2;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                bl2 = onlyWeapon;
                                                                                if (callSite == null) break block26;
                                                                                if (!bl2) break block27;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (a10 < 0L || switchMode != EnumHolder85.NONE) break block28;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        bl3 = ItemUtil05.P(l13, itemStack2);
                                                                        if (callSite == null) break block29;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (bl3) break block30;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                bl3 = itemStack2.getItem() instanceof AxeItem;
                                                                if (callSite == null) break block29;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (bl3) break block30;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        bl3 = itemStack2.getItem() instanceof TridentItem;
                                                        if (callSite == null) break block29;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (bl3) break block30;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl3 = itemStack2.getItem() instanceof MaceItem;
                                                if (callSite == null) break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (!bl3) break block31;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    bl3 = true;
                                    break block29;
                                }
                                bl3 = false;
                                break block29;
                            }
                            try {
                                try {
                                    try {
                                        bl3 = ItemUtil.I.L(l10).y();
                                        if (callSite == null) break block29;
                                        if (bl3) break block32;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = ItemUtil.I.W(l11).y();
                                    if (callSite == null) break block29;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl3) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl3 = true;
                        break block29;
                    }
                    bl3 = false;
                }
                return bl3;
            }
            bl2 = true;
        }
        return bl2;
    }

    public final void U(short a10, boolean silent, int a11, char a12) {
        block19: {
            boolean bl2;
            SearchInvResult s12;
            CallSite callSite;
            long l10;
            block18: {
                SearchInvResult s13;
                block14: {
                    long l11;
                    block15: {
                        block16: {
                            long l12;
                            long l13 = l12 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                            l10 = l13 ^ 0x2963C59326L;
                            l11 = l13 ^ 0x251E2D176508L;
                            long l14 = l13 ^ 0x17596C6E9BDCL;
                            SearchInvResult s14 = ItemUtil.I.L(l14);
                            callSite = ReflectionInterop.a("A", (long)-8022350417029895768L, (long)l12);
                            try {
                                block17: {
                                    try {
                                        try {
                                            try {
                                                s13 = s14;
                                                if (callSite == null) break block14;
                                                if (!s13.y()) break block15;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (a12 <= '\u0000') break block16;
                                            if (!silent) break block17;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        s14.t(l10);
                                        if (callSite != null) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                s14.t(l10);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        return;
                    }
                    s13 = ItemUtil.I.W(l11);
                }
                s12 = s13;
                try {
                    bl2 = s12.y();
                    if (a10 < 0 || callSite == null) break block18;
                    if (!bl2) break block19;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = silent;
            }
            try {
                block20: {
                    try {
                        if (!bl2) break block20;
                        s12.t(l10);
                        if (callSite != null) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                s12.t(l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void W(ItemUtil06 fd2, boolean bl2, int n10, char c10, int n11, char c11, Object object) {
        boolean bl3;
        int n12;
        int n13;
        int n14;
        block3: {
            boolean bl4;
            block2: {
                void var5_6;
                void var3_4;
                void var2_3;
                long l10 = ((long)var2_3 << 32 | (long)var3_4 << 48 >>> 32 | (long)var5_6 << 48 >>> 48) ^ a;
                long l11 = l10 ^ 0x4A7BA71D9E23L;
                n14 = (int)(l11 >>> 48);
                n13 = (int)(l11 << 16 >>> 32);
                n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)3037265862022419236L, (long)l10);
                try {
                    void var4_5;
                    bl4 = var4_5 & 1;
                    if (callSite == null) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        fd2.U((short)n14, bl3, n13, (char)n12);
    }

    @Override
    public void b(long l10) {
        block5: {
            int n10;
            int n11;
            int n12;
            block4: {
                long l11 = l10;
                long l12 = l11 ^ 0x7319DC4ED20FL;
                long l13 = l11 ^ 0x5002B48B653CL;
                n12 = (int)(l13 >>> 48);
                n11 = (int)(l13 << 16 >>> 32);
                n10 = (int)(l13 << 48 >>> 48);
                long l14 = l11 ^ 0x66C764C88B4CL;
                CallSite callSite = ReflectionInterop.a("A", (long)-3370500889171023813L, (long)l10);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (Aura.B.U(l14) != EnumHolder85.SILENT) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    r = Mc.f(l12).getInventory().getSelectedSlot();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            this.U((short)n12, true, n11, (char)n10);
        }
    }

    @Override
    public void r(long a10, @NotNull Rotation rotation) {
        long l10 = a10;
        long l11 = l10 ^ 0x5DEB7ABADE05L;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        long l13 = l10 ^ 0x65857F1A684BL;
        try {
            Intrinsics.checkNotNullParameter(rotation, (String)((Object)ItemUtil06.a("x", (int)24388, (long)(0x4E75A5F0F5011B35L ^ a10))));
            if (Aura.B.U(l13) == EnumHolder85.SILENT) {
                this.G((byte)n10, l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void v(int n10, int n11, int n12) {
        long l10 = (long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48;
        long l11 = l10 ^ 0x499DAD6A198BL;
        int n13 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        this.G((byte)n13, l12);
    }

    public final void G(byte by2, long l10) {
        block5: {
            int n10;
            block4: {
                long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ a;
                long l12 = l11 ^ 0x56CA013F4D04L;
                int n11 = (int)(l12 >>> 56);
                int n12 = (int)(l12 << 8 >>> 32);
                int n13 = (int)(l12 << 40 >>> 40);
                CallSite callSite = ReflectionInterop.a("A", (long)-3993307041960906346L, (long)l11);
                try {
                    try {
                        n10 = r;
                        if (callSite == null) break block4;
                        if (n10 == -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ItemUtil.I.W((byte)n11, r, n12, n13);
                    n10 = -1;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            r = n10;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(5109641707570886973L, 773887881070086056L, MethodHandles.lookup().lookupClass()).a(159823113880195L);
        d = new HashMap(13);
        long l10 = a ^ 0x440FEADA9A3CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "\u000e\u0018\u00b8\u0081\u00ce\u00e3\u00a4*9a\u00fe\u00af\u009c\u00c6\u00a6\u00d9\u00f7\u00a0e|~q\u0012\u00cf\u001f\u00ea\u00e0\u0092\u00b6\u0015Mz(6\u00a6 \u00df\u00df<\u00d6\u00e7\u00b9b\u0090\u0096\u0015'\u00faP\u00b8\u001f\b\u00c9\u00a0\u009c\u009f\u00a1p\u0093\u00f7\u009b\u00da\u00e5\u00bd\u00a5\u00aaNJ\u00e1\u0097\u00bbR4 q\u00ee\u00ffk<\u000e&\tj8\u00f8\u00ac\u0014\u0016'\u0090a\u00f6\u00d5R\u00f4\u00be\u00a2W\u0005\u0013j\u00a8Y\u0016D~";
        int n11 = "\u000e\u0018\u00b8\u0081\u00ce\u00e3\u00a4*9a\u00fe\u00af\u009c\u00c6\u00a6\u00d9\u00f7\u00a0e|~q\u0012\u00cf\u001f\u00ea\u00e0\u0092\u00b6\u0015Mz(6\u00a6 \u00df\u00df<\u00d6\u00e7\u00b9b\u0090\u0096\u0015'\u00faP\u00b8\u001f\b\u00c9\u00a0\u009c\u009f\u00a1p\u0093\u00f7\u009b\u00da\u00e5\u00bd\u00a5\u00aaNJ\u00e1\u0097\u00bbR4 q\u00ee\u00ffk<\u000e&\tj8\u00f8\u00ac\u0014\u0016'\u0090a\u00f6\u00d5R\u00f4\u00be\u00a2W\u0005\u0013j\u00a8Y\u0016D~".length();
        int n12 = 32;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ItemUtil06.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                Z = new ItemUtil06();
                r = -1;
                return;
            }
            n12 = string.charAt(n13);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7773;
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
                throw new RuntimeException("su/catlean/ItemUtil06", exception);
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
            ItemUtil06.c[n11] = ItemUtil06.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil06.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil06.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

