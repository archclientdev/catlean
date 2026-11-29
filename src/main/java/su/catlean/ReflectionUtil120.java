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

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.StorageEsp;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil120
implements DynamicUniformStorage.Uploadable {
    @NotNull
    private final Vec2f J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil120(@NotNull Vec2f halfTexelSize, long a10, short a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(halfTexelSize, (String)((Object)ReflectionUtil120.a("t", (int)19751, (long)(0x748DDB3E66248C7BL ^ l10))));
        this.J = halfTexelSize;
    }

    @NotNull
    public final Vec2f S() {
        return this.J;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x66E21E896A3DL;
        long l12 = l11 ^ 0x5544F2298B2CL;
        long l13 = l11 ^ 0x799062F0984DL;
        long l14 = l11 ^ 0x36FCCC5777DDL;
        long cfr_ignored_0 = 0x26E8D61157B78EAEL ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.J.x, this.J.y).putFloat(Math.abs(RenderUtil.E.i((float)(Mc.f((long)l13).age - 1) / 48.0f, (float)Mc.f((long)l13).age / 48.0f, RenderUtil.E.h(l14)))).putInt(StorageEsp.A.L(l12).ordinal());
    }

    @NotNull
    public final Vec2f m() {
        return this.J;
    }

    @NotNull
    public final ReflectionUtil120 E(@NotNull Vec2f halfTexelSize, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x210713F9DA28L;
        long l11 = l10 >>> 16;
        int n10 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(halfTexelSize, (String)((Object)ReflectionUtil120.a("t", (int)26952, (long)(0x46AFA897F0AF8245L ^ a10))));
        return new ReflectionUtil120(halfTexelSize, l11, (short)n10);
    }

    public static ReflectionUtil120 V(long l10, ReflectionUtil120 qw2, Vec2f vec2f, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x6CBC1A8F0C83L;
        if ((n10 & 1) != 0) {
            vec2f = qw2.J;
        }
        return qw2.E(vec2f, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x17693D0F43A1L;
        long cfr_ignored_0 = 0x3122D59BF20D258L ^ l10;
        return "UniformData(halfTexelSize=" + this.J + ")";
    }

    public int hashCode() {
        return this.J.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block16: {
            block17: {
                Object object;
                CallSite callSite;
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                long l10 = a ^ 0x4630F5739108L;
                                callSite = ReflectionInterop.a("A", (long)6983007025778527954L, (long)l10);
                                try {
                                    try {
                                        object = this;
                                        if (callSite == null) break block12;
                                        if (object != other) break block13;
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
                                if (callSite == null) break block14;
                                if (object instanceof ReflectionUtil120) break block15;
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
                ReflectionUtil120 qw2 = (ReflectionUtil120)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.J, qw2.J);
                        if (callSite == null) break block16;
                        if (bl2) break block17;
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
        block11: {
            block10: {
                ReflectionUtil120.a = KeyCombiner.a(6510623101805465588L, 3290833919744643294L, MethodHandles.lookup().lookupClass()).a(80119048453298L);
                ReflectionUtil120.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil120.a ^ 103770660092722L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00a3\u00f2Wq\u00ba \u00bc\u0003|k\u001c\u00c7\u0090\u00e3\u00c36\u00fb\u008a\u00fb\u008a\u008c\u00ady0\r\u00f3?\u0096\u009bv\u00c5{8\u00fc}\u00b6v\u00a9\u00eab\u008fZS\u00a1\u0094K*\u00b4\u00e8hQ\u001c}\u0086k\u008e\u009f\u00af=e\u00b9\u00c7\u000bC\u0086\u001a\u00c3$s:\u0097\u00d4\u009c\u00da'\u00d3\u00a9,\u0005MAS\u00fc\u009e\u008c\u0089\u00d4W\u00ae";
                var8_6 = "\u00a3\u00f2Wq\u00ba \u00bc\u0003|k\u001c\u00c7\u0090\u00e3\u00c36\u00fb\u008a\u00fb\u008a\u008c\u00ady0\r\u00f3?\u0096\u009bv\u00c5{8\u00fc}\u00b6v\u00a9\u00eab\u008fZS\u00a1\u0094K*\u00b4\u00e8hQ\u001c}\u0086k\u008e\u009f\u00af=e\u00b9\u00c7\u000bC\u0086\u001a\u00c3$s:\u0097\u00d4\u009c\u00da'\u00d3\u00a9,\u0005MAS\u00fc\u009e\u008c\u0089\u00d4W\u00ae".length();
                var5_7 = 32;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil120.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "m\u00f2R\u00c5\u00a45%\u00d0,\u00d5L\fd6:WatermarkWidget \u0096\u00bc(\u00848\u0013\u009e\u00876P\u00a5\u00ea\u00a4`n\u00da\u001fM\u0005\b\u00067bi\u008cs?\u00a9\u0085\u00ba\u00d1J";
                    var8_6 = "m\u00f2R\u00c5\u00a45%\u00d0,\u00d5L\fd6:WatermarkWidget \u0096\u00bc(\u00848\u0013\u009e\u00876P\u00a5\u00ea\u00a4`n\u00da\u001fM\u0005\b\u00067bi\u008cs?\u00a9\u0085\u00ba\u00d1J".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil120.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil120.b = var9_3;
        ReflectionUtil120.c = new String[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2C97;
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
                throw new RuntimeException("su/catlean/ReflectionUtil120", exception);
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
            ReflectionUtil120.c[n11] = ReflectionUtil120.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil120.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil120" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil120.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

