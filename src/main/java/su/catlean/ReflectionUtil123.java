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
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil123 {
    private final int H;
    private final int C;
    private final int W;
    @NotNull
    private final SlotActionType B;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil123(long a10, int syncId, int slotId, int button, @NotNull SlotActionType actionType, char a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(actionType, (String)((Object)ReflectionUtil123.a("b", (int)15099, (long)(0x1F8DCFAE5FAD2168L ^ l10))));
        this.H = syncId;
        this.C = slotId;
        this.W = button;
        this.B = actionType;
    }

    public final int R() {
        return this.H;
    }

    public final int I() {
        return this.C;
    }

    public final int a() {
        return this.W;
    }

    @NotNull
    public final SlotActionType D() {
        return this.B;
    }

    public final int B() {
        return this.H;
    }

    public final int K() {
        return this.C;
    }

    public final int m() {
        return this.W;
    }

    @NotNull
    public final SlotActionType E() {
        return this.B;
    }

    @NotNull
    public final ReflectionUtil123 K(int syncId, int slotId, long a10, int button, @NotNull SlotActionType actionType) {
        long l10 = (a10 = a ^ a10) ^ 0x57F69D5D1AA2L;
        long l11 = l10 >>> 16;
        int n10 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(actionType, (String)((Object)ReflectionUtil123.a("b", (int)1936, (long)(0x49047565E8F9EDACL ^ a10))));
        return new ReflectionUtil123(l11, syncId, slotId, button, actionType, (char)n10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ ReflectionUtil123 D(ReflectionUtil123 var0, int var1Fixall, int var2_2, int var3_3, SlotActionType var4_4, int var5_5, long var6_6, Object var8_7) {
        block15: {
            block16: {
                block13: {
                    block14: {
                        block11: {
                            block12: {
                                var9_8 = (var6_6 = ReflectionUtil123.a ^ var6_6) ^ 87485608750294L;
                                var11_9 = ReflectionInterop.a("A", (long)-4491634262956748970L, (long)var6_6);
                                try {
                                    EnumHolder135 = var5_5 & 1;
                                    if (var11_9 == null) break block11;
                                    if (EnumHolder135 == 0) break block12;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.H;
                            }
                            EnumHolder135 = var5_5 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var6_6 >= 0L) {
                                if (ShaderManager == null) break block13;
                                if (EnumHolder135 == 0) break block14;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.C;
                    }
                    EnumHolder135 = var5_5 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block15;
                    if (EnumHolder135 == 0) break block16;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.W;
            }
            EnumHolder135 = var5_5 & ReflectionUtil123.b("n", (int)29359, (long)(5008403612894298894L ^ var6_6));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.B;
        }
        try {
            EnumHolder136 = var0.K(var1Fixall, var2_2, var9_8, var3_3, var4_4);
            if (var6_6 > 0L && ReflectionInterop.a("A", (long)-4516305514367499208L, (long)var6_6) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-4505126729302034078L, (long)var6_6);
            }
        }
        catch (NumberFormatException EnumHolder137) {
            throw new NumberFormatException();
        }
        return EnumHolder136;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x340F7FFDB831L;
        SlotActionType slotActionType = this.B;
        int n10 = this.W;
        int n11 = this.C;
        int n12 = this.H;
        long cfr_ignored_0 = 0x35535B931F17CE1EL ^ l10;
        long cfr_ignoredFixall = 0x485CF4C60C28D0A7L ^ l10;
        long cfr_ignored_2 = 0x4947737FCDE90F8EL ^ l10;
        long cfr_ignored_3 = 0x6897A0414E406DC0L ^ l10;
        return "ClickData(syncId=" + n12 + ", slotId=" + n11 + ", button=" + n10 + ", actionType=" + slotActionType + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0xE8F4867F7E3L;
        int n11 = Integer.hashCode(this.H);
        long cfr_ignored_0 = 0x493E741510BC1FAEL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.C);
        long cfr_ignoredFixall = 0x58ACDB45759DCD2L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.W);
        long cfr_ignored_2 = 0x58ACDB45759DCD2L ^ l10;
        n11 = n11 * 31 + this.B.hashCode();
        String string = "[Ljava.lang.String;@195580ba";
        try {
            n10 = n11;
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-7079139123451699590L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        ReflectionUtil123 r22;
        ReflectionUtil123 r23;
        block32: {
            int n10;
            int n11;
            block30: {
                String string;
                block31: {
                    block28: {
                        block29: {
                            Object object;
                            block26: {
                                block27: {
                                    block24: {
                                        block25: {
                                            long l10 = a ^ 0x1DC3CF67574DL;
                                            string = "[Ljava.lang.String;@195580ba";
                                            try {
                                                try {
                                                    object = this;
                                                    if (string == null) break block24;
                                                    if (object != other) break block25;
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
                                        object = other;
                                    }
                                    try {
                                        try {
                                            if (string == null) break block26;
                                            if (object instanceof ReflectionUtil123) break block27;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        return false;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                object = other;
                            }
                            r23 = (ReflectionUtil123)object;
                            try {
                                try {
                                    n11 = this.H;
                                    n10 = r23.H;
                                    if (string == null) break block28;
                                    if (n11 == n10) break block29;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                return false;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n11 = this.C;
                        n10 = r23.C;
                    }
                    try {
                        try {
                            if (string == null) break block30;
                            if (n11 == n10) break block31;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return false;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    r22 = this;
                    if (string == null) break block32;
                    n11 = r22.W;
                    n10 = r23.W;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n11 != n10) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            r22 = this;
        }
        try {
            if (r22.B != r23.B) {
                return false;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil123.a = KeyCombiner.a(9118474222230271529L, 2632672612426033160L, MethodHandles.lookup().lookupClass()).a(243710692468620L);
                        ReflectionUtil123.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil123.a ^ 118682347232383L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u0005D\u0098\u0096{\u008d\u00b1\u00c4\u007f\u00c8\u00f8\u00b2\u0087R\u00d5\u00a0D\u00f8OrZ\u009f\u0018v\u001ddF[\u00b3;E\u00a3\u0018\u00aa};\u00b3\u00ac^\u00adI\u00b4\u00cc\"\t\u00d9~\u00c5\u00fe\u0004\t|\u0098J\u00ab(\u0015\u0018\u009e\u00ea\u0089ge\u0006Z\u0006\u009b\u001d\u00bbY\u008bI\u00a6\u00caB~\u00b0-\u000e\u00ec\u00fb\u00b5(g\u009e\u00ecZ;/PTM\u00c7wXF\u00ddJ\u008d\u00a2\u00c1xP<\u00ec\u001e\u00f4\u0011k\u00e2\u00e3\u00a6p\u00b4\u00b08\u0088\u00da\u00964PW\u0007";
                        var19_6 = "\u0005D\u0098\u0096{\u008d\u00b1\u00c4\u007f\u00c8\u00f8\u00b2\u0087R\u00d5\u00a0D\u00f8OrZ\u009f\u0018v\u001ddF[\u00b3;E\u00a3\u0018\u00aa};\u00b3\u00ac^\u00adI\u00b4\u00cc\"\t\u00d9~\u00c5\u00fe\u0004\t|\u0098J\u00ab(\u0015\u0018\u009e\u00ea\u0089ge\u0006Z\u0006\u009b\u001d\u00bbY\u008bI\u00a6\u00caB~\u00b0-\u000e\u00ec\u00fb\u00b5(g\u009e\u00ecZ;/PTM\u00c7wXF\u00ddJ\u008d\u00a2\u00c1xP<\u00ec\u001e\u00f4\u0011k\u00e2\u00e3\u00a6p\u00b4\u00b08\u0088\u00da\u00964PW\u0007".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil123.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u000b\u00a4\u00ec\u00f4\u0004\u00a3n~\u00b8\u007f'\u00ad\u0014\u0087[\u0016v\u00fa\"f\u0080qOy\u00bf\u00d9R\u00d1*\u00c5M\u00e7 \u00b0G\u009e;P\AutoGapple\u00fcrQ7\u00a4\r'\u00f5\u00fc\u0015,a\u008a\u00a4$\u0096\u008a\u009c\u0096\u00bd\u00dcq\u00a6;\u00e6";
                            var19_6 = "\u000b\u00a4\u00ec\u00f4\u0004\u00a3n~\u00b8\u007f'\u00ad\u0014\u0087[\u0016v\u00fa\"f\u0080qOy\u00bf\u00d9R\u00d1*\u00c5M\u00e7 \u00b0G\u009e;P\AutoGapple\u00fcrQ7\u00a4\r'\u00f5\u00fc\u0015,a\u008a\u00a4$\u0096\u008a\u009c\u0096\u00bd\u00dcq\u00a6;\u00e6".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil123.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                ReflectionUtil123.b = var20_3;
                ReflectionUtil123.c = new String[6];
                ReflectionUtil123.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u0001\u00b8'\u00c3\u00c3]h\u00b3\u0094\u00c4T\u00a4K\u0018?\u008c\u00d1 \u00e9\u0083\u0002\u0002\u0089~";
                var5_15 = "\u0001\u00b8'\u00c3\u00c3]h\u00b3\u0094\u00c4T\u00a4K\u0018?\u008c\u00d1 \u00e9\u0083\u0002\u0002\u0089~".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ReflectionUtil123.e = var6_12;
        ReflectionUtil123.f = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D63;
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
                throw new RuntimeException("su/catlean/ReflectionUtil123", exception);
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
            ReflectionUtil123.c[n11] = ReflectionUtil123.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil123.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil123" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3125;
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
                throw new RuntimeException("su/catlean/ReflectionUtil123", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil123.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil123.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil123" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil123.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil123.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

