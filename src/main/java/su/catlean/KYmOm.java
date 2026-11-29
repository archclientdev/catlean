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
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class KYmOm {
    @NotNull
    private final UUID c;
    @NotNull
    private final PlayerEntity Y;
    private long O;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public KYmOm(@NotNull UUID uuid, long a10, @NotNull PlayerEntity player, long logTime) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(uuid, (String)((Object)KYmOm.a("o", (int)32653, (long)(0x2EB7D254684EFB21L ^ a10))));
        Intrinsics.checkNotNullParameter(player, (String)((Object)KYmOm.a("o", (int)14846, (long)(0x7C2342EE18FDBD54L ^ a10))));
        this.c = uuid;
        this.Y = player;
        this.O = logTime;
    }

    @NotNull
    public final UUID u() {
        return this.c;
    }

    @NotNull
    public final PlayerEntity W() {
        return this.Y;
    }

    public final long J() {
        return this.O;
    }

    public final void j(long l10) {
        this.O = l10;
    }

    @NotNull
    public final UUID l() {
        return this.c;
    }

    @NotNull
    public final PlayerEntity t() {
        return this.Y;
    }

    public final long s() {
        return this.O;
    }

    @NotNull
    public final KYmOm y(@NotNull UUID uuid, long a10, @NotNull PlayerEntity player, long logTime) {
        long l10 = (a10 = a ^ a10) ^ 0x73832234F4BDL;
        Intrinsics.checkNotNullParameter(uuid, (String)((Object)KYmOm.a("o", (int)29060, (long)(0x558F63E8D4146102L ^ a10))));
        Intrinsics.checkNotNullParameter(player, (String)((Object)KYmOm.a("o", (int)28150, (long)(0xA27B5DDBE5FD73L ^ a10))));
        return new KYmOm(uuid, l10, player, logTime);
    }

    public static /* synthetic */ KYmOm Y(KYmOm hPhaseWidget, UUID uUID, int n10, short s10, PlayerEntity playerEntity, long l10, int n11, short s11, Object object) {
        int n12;
        long l11;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        long l12 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ a;
                        l11 = l12 ^ 0x18959D747F2AL;
                        callSite = ReflectionInterop.a("A", (long)551734776812487339L, (long)l12);
                        try {
                            n12 = n11 & 1;
                            if (callSite != null) break block5;
                            if (n12 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        uUID = hPhaseWidget.c;
                    }
                    n12 = n11 & WatermarkWidget;
                }
                try {
                    if (callSite != null) break block7;
                    if (n12 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                playerEntity = hPhaseWidget.Y;
            }
            n12 = n11 & 4;
        }
        if (n12 != 0) {
            l10 = hPhaseWidget.O;
        }
        return hPhaseWidget.y(uUID, l11, playerEntity, l10);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5D195BEEF7FCL;
        long l11 = this.O;
        PlayerEntity playerEntity = this.Y;
        UUID uUID = this.c;
        long cfr_ignored_0 = 0x7BE0FAD900D15DEAL ^ l10;
        long cfr_ignoredFixall = 0x5D6443BD7AA996B4L ^ l10;
        long cfr_ignored_2 = 0x1E63CADCB5A93223L ^ l10;
        return "LogoutSpot(uuid=" + uUID + ", player=" + playerEntity + ", logTime=" + l11 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x171B97F9F36CL;
        int n11 = this.c.hashCode();
        CallSite callSite = ReflectionInterop.a("A", (long)1341886626047678364L, (long)l10);
        long cfr_ignored_0 = 0x3E413F4CFFF0ADBCL ^ l10;
        n11 = n11 * 31 + this.Y.hashCode();
        long cfr_ignoredFixall = 0x323E24056791C3A9L ^ l10;
        n11 = n11 * 31 + Long.hashCode(this.O);
        try {
            n10 = n11;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "KYmOm", (long)1368621281431171234L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                CallSite callSite;
                block26: {
                    KYmOm hPhaseWidget;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x7524F233B138L;
                                                callSite = ReflectionInterop.a("A", (long)5821805190573004232L, (long)l10);
                                                try {
                                                    try {
                                                        object = this;
                                                        if (callSite != null) break block20;
                                                        if (object != other) break block21;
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
                                                if (callSite != null) break block22;
                                                if (object instanceof KYmOm) break block23;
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
                                hPhaseWidget = (KYmOm)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.c, hPhaseWidget.c);
                                        if (callSite != null) break block24;
                                        if (bl2) break block25;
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
                            bl2 = Intrinsics.areEqual(this.Y, hPhaseWidget.Y);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (bl2) break block27;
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
                    long l10 = this.O - hPhaseWidget.O;
                    bl2 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (!bl2) break block29;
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
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        KYmOm.a = KeyCombiner.a(4506439178668419887L, 7547848824031977349L, MethodHandles.lookup().lookupClass()).a(75522050761396L);
                        KYmOm.e = new HashMap<K, V>(13);
                        var11 = KYmOm.a ^ 30532348410857L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "\u00b5(n-I\u0094\u00dbj\"6\u00c0p\u00ec\u00e5\u00b0\u00c5 \u00f8(\u00b5\u0095\u009b\\\u0084D\u0015\u00f1\u00bcQ~%H\u00ef9\u00d0\u0094q\u0003J\u0014 \u0087\u00ef\u00ddx\u00ba\u00cb\u0080\u00a0\u00c7\r\u00f3vI5R\u00e8\u0090\u00c0:\u00b7x\u00eeJ$\u00b79< \u00c0\u0098\u0095\u00a2\u0010`\u0093v\u0096\u00bc\u001e\u00f4/\u00d3\u0002SL\u00beN[\u00ed S\u00b1\u00d8\u0016\u0004\u00ca`[\u00a5\u008d\u00a3]\u0018\u001f\u00c1\u00ae\u00f6\u00a5\u00e5r;\u0081\u00bf&\u0097\u0010(\u00bd\u008cF50\u0010\b\u009d\u00da\u0099\"\u009d\u00a4`s\u00ffs\u00f2\u0015\n\u0012o";
                        var19_6 = "\u00b5(n-I\u0094\u00dbj\"6\u00c0p\u00ec\u00e5\u00b0\u00c5 \u00f8(\u00b5\u0095\u009b\\\u0084D\u0015\u00f1\u00bcQ~%H\u00ef9\u00d0\u0094q\u0003J\u0014 \u0087\u00ef\u00ddx\u00ba\u00cb\u0080\u00a0\u00c7\r\u00f3vI5R\u00e8\u0090\u00c0:\u00b7x\u00eeJ$\u00b79< \u00c0\u0098\u0095\u00a2\u0010`\u0093v\u0096\u00bc\u001e\u00f4/\u00d3\u0002SL\u00beN[\u00ed S\u00b1\u00d8\u0016\u0004\u00ca`[\u00a5\u008d\u00a3]\u0018\u001f\u00c1\u00ae\u00f6\u00a5\u00e5r;\u0081\u00bf&\u0097\u0010(\u00bd\u008cF50\u0010\b\u009d\u00da\u0099\"\u009d\u00a4`s\u00ffs\u00f2\u0015\n\u0012o".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = KYmOm.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u008d\u00eb\u00d8\u00ca\u00a1\r\u00d0\u00b2\u0091\u00c2\u00d2\u0092k\u00f4C\u0000\u0010\f\u00fd}\u00a1\u001ea\u00b6\u00aa\u00da(\u00a0\u000bgd^\u0086";
                            var19_6 = "\u008d\u00eb\u00d8\u00ca\u00a1\r\u00d0\u00b2\u0091\u00c2\u00d2\u0092k\u00f4C\u0000\u0010\f\u00fd}\u00a1\u001ea\u00b6\u00aa\u00da(\u00a0\u000bgd^\u0086".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = KYmOm.a(var21_9).intern();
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
                KYmOm.b = var20_3;
                KYmOm.d = new String[7];
                KYmOm.h = new HashMap<K, V>(13);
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
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "H%\u00cb\u0097N~\u00d54\u0093V\u00a4yg\u00ef\u0084\r";
                var5_15 = "H%\u00cb\u0097N~\u00d54\u0093V\u00a4yg\u00ef\u0084\r".length();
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
        KYmOm.f = var6_12;
        KYmOm.g = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x9F2;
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
                throw new RuntimeException("su/catlean/KYmOm", exception);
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
            KYmOm.d[n11] = KYmOm.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = KYmOm.a(n10, l10);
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
            throw new RuntimeException("su/catlean/KYmOm" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4213;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/KYmOm", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            KYmOm.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = KYmOm.b(n10, l10);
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
            throw new RuntimeException("su/catlean/KYmOm" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(KYmOm.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(KYmOm.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

