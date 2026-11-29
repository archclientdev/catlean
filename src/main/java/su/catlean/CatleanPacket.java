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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder15;
import su.catlean.PacketPayload;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class CatleanPacket {
    @NotNull
    private final EnumHolder15 c;
    @NotNull
    private final PacketPayload y;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    public CatleanPacket(@NotNull EnumHolder15 opcode, long a10, @NotNull PacketPayload data) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter((Object)opcode, (String)((Object)CatleanPacket.a("w", (int)17071, (long)(0x65E675380DE3724BL ^ a10))));
        Intrinsics.checkNotNullParameter(data, (String)((Object)CatleanPacket.a("w", (int)22133, (long)(0x356EBB55A0A0E693L ^ a10))));
        this.c = opcode;
        this.y = data;
    }

    @NotNull
    public final EnumHolder15 C() {
        return this.c;
    }

    @NotNull
    public final PacketPayload D() {
        return this.y;
    }

    @NotNull
    public final EnumHolder15 l() {
        return this.c;
    }

    @NotNull
    public final PacketPayload b() {
        return this.y;
    }

    @NotNull
    public final t I(@NotNull EnumHolder15 opcode, long a10, @NotNull PacketPayload data) {
        long l10 = (a10 = a ^ a10) ^ 0x26C6D9221DC5L;
        Intrinsics.checkNotNullParameter((Object)opcode, (String)((Object)CatleanPacket.a("w", (int)30379, (long)(0x2CEDDA0DB4B1BCA2L ^ a10))));
        Intrinsics.checkNotNullParameter(data, (String)((Object)CatleanPacket.a("w", (int)4072, (long)(0x45A2D250B1A945E4L ^ a10))));
        return new CatleanPacket(opcode, l10, data);
    }

    public static /* synthetic */ t n(t t10, EnumHolder15 bk2, PacketPayload h22, int n10, Object object, long l10) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x37A5A140D135L;
                CallSite callSite = ReflectionInterop.a("A", (long)6854108946896286725L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bk2 = t10.c;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            h22 = t10.y;
        }
        return t10.I(bk2, l11, h22);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5672F57EB3FAL;
        long cfr_ignored_0 = 0x9DEA2D0E3A5FBEEL ^ l10;
        long cfr_ignoredFixall = 0x19322C8590E3204BL ^ l10;
        return "Packet(opcode=" + this.c + ", data=" + this.y + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x7089349D0E56L;
        int n10 = this.c.hashCode();
        n10 = n10 * (int)f + this.y.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                t t10;
                t t11;
                CallSite callSite;
                block20: {
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x6243E8E05B91L;
                                        callSite = ReflectionInterop.a("A", (long)4434830191541753488L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite != null) break block18;
                                        if (object instanceof t) break block19;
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
                        t11 = (t)object;
                        try {
                            try {
                                t10 = this;
                                if (callSite != null) break block20;
                                if (t10.c == t11.c) break block21;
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
                    t10 = this;
                }
                try {
                    try {
                        bl2 = Intrinsics.areEqual(t10.y, t11.y);
                        if (callSite != null) break block22;
                        if (bl2) break block23;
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
        block14: {
            block13: {
                block12: {
                    t.a = KeyCombiner.a(6454280400755042860L, 8054824023644068905L, MethodHandles.lookup().lookupClass()).a(45170596086492L);
                    t.e = new HashMap<K, V>(13);
                    var5 = t.a ^ 110294051883908L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "\u0092\u00d8\u00b1P71\u009cp\u00d9\u00f1P\u00b9\u00b4\u00eb;\u0000\u0010(\u00bd\u00ce~G\u008dd \u00fb\u00c8\u00af\u00f7O\":\u00ce\u0010\u00faQ9\u0019\u0084I\u00f6\u00c9\u0017\u00bf\u0092\u00eb>Z\u00eae\u00100\u00fc\u00f7\u0017[ysC\u0092Kf:\u0014\u001f\u0003O";
                    var13_6 = "\u0092\u00d8\u00b1P71\u009cp\u00d9\u00f1P\u00b9\u00b4\u00eb;\u0000\u0010(\u00bd\u00ce~G\u008dd \u00fb\u00c8\u00af\u00f7O\":\u00ce\u0010\u00faQ9\u0019\u0084I\u00f6\u00c9\u0017\u00bf\u0092\u00eb>Z\u00eae\u00100\u00fc\u00f7\u0017[ysC\u0092Kf:\u0014\u001f\u0003O".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = CatleanPacket.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "rj\u0089\u0090ny\u00b3\u0005q T\u00a7m\r\u00d2\u00ce\u0018\u00f0\u00ad\u00e2\u00d6\u00ad\u00d2\u001d\u00ef<\u0017\u00d8GyHN\u00e5r:-^\n\u0096\u00d8F";
                        var13_6 = "rj\u0089\u0090ny\u00b3\u0005q T\u00a7m\r\u00d2\u00ce\u0018\u00f0\u00ad\u00e2\u00d6\u00ad\u00d2\u001d\u00ef<\u0017\u00d8GyHN\u00e5r:-^\n\u0096\u00d8F".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = CatleanPacket.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            t.b = var14_3;
            t.d = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -8161235787292317327L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        t.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2239;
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
                throw new RuntimeException("su/catlean/CatleanPacket", exception);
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
            t.d[n11] = CatleanPacket.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CatleanPacket.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CatleanPacket" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(t.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

