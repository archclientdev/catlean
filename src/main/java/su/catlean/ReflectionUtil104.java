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

import java.io.RandomAccessFile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.EnumHolder15;
import su.catlean.ReflectionUtil27;
import su.catlean.PacketPayload;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil36;
import su.catlean.ReflectionUtil109;
import su.catlean.ReflectionInterop;
import su.catlean.CatleanPacket;

public final class ReflectionUtil104
extends JsonUtil36 {
    @NotNull
    private final RandomAccessFile e;
    private static boolean B;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map i;
    private static final long j;
    private static final long k;

    public ReflectionUtil104(int a10, @NotNull String name, char a11, int a12) {
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                    Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil104.b("x", (int)25652, (long)(0x55FD5105832DE0AAL ^ l10))));
                    CallSite callSite = ReflectionInterop.a("A", (long)6836654263436524900L, (long)l10);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            this.e = new RandomAccessFile(name, (String)((Object)ReflectionUtil104.b("x", (int)15231, (long)(0x3CC8192C20C13FE7L ^ l10))));
                            ThreadsKt.thread$default(true, false, null, (String)((Object)ReflectionUtil104.b("x", (int)20520, (long)(0x154ED89463D854B7L ^ l10))), 0, () -> ReflectionUtil104.O(this), (int)j, null);
                            if (ReflectionInterop.a("A", (long)6802032377239395087L, (long)l10) != null) break block4;
                            if (callSite2 == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)6792266716573606263L, (long)l10);
        }
    }

    @Override
    protected void N(long a10, @NotNull ByteBuffer buffer) {
        block2: {
            Object object;
            long l10 = a10 ^ 0x521A473937E7L;
            Intrinsics.checkNotNullParameter(buffer, (String)((Object)ReflectionUtil104.b("x", (int)9642, (long)(0x2002705AFCCA7408L ^ a10))));
            Object object2 = this;
            try {
                object = object2;
                boolean bl2 = false;
                ((ReflectionUtil104)object).e.write(buffer.array());
                object = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            Throwable throwable = Result.exceptionOrNull-impl(object2);
            if (throwable == null) break block2;
            Object object3 = object = throwable;
            boolean bl3 = false;
            ReflectionUtil27.P.k(l10);
        }
    }

    private final void L(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1F29DF2ADCDFL;
        long l13 = l11 ^ 0x232F23CD4A34L;
        long l14 = l11 ^ 0x5EAC82BA20FBL;
        int n10 = (int)(l14 >>> 32);
        long l15 = l14 << 32 >>> 32;
        ByteBuffer byteBuffer = ByteBuffer.allocate(4);
        while (true) {
            String string;
            Intrinsics.checkNotNull(byteBuffer);
            this.W(l12, byteBuffer);
            EnumHolder15 bk2 = (EnumHolder15)((Object)EnumHolder15.o().get(Integer.reverseBytes(byteBuffer.getInt(0))));
            this.W(l12, byteBuffer);
            int n11 = Integer.reverseBytes(byteBuffer.getInt(0));
            ByteBuffer byteBuffer2 = ByteBuffer.allocate(n11);
            Intrinsics.checkNotNull(byteBuffer2);
            this.W(l12, byteBuffer2);
            Intrinsics.checkNotNullExpressionValue(Charset.defaultCharset().decode(byteBuffer2.rewind()).toString(), (String)((Object)ReflectionUtil104.b("x", (int)17542, (long)(0x7348BB88119BA069L ^ l10))));
            Json json = ReflectionUtil109.K();
            String string2 = string;
            boolean bl2 = false;
            json.getSerializersModule();
            ReflectionUtil27.P.I(new CatleanPacket(bk2, l13, (PacketPayload)json.decodeFromString(PacketPayload.j.Q(), string2)), n10, l15);
        }
    }

    private final void W(long l10, ByteBuffer byteBuffer) {
        block7: {
            l10 = a ^ l10;
            CallSite callSite = ReflectionInterop.a("A", (long)3513508815407946633L, (long)l10);
            byteBuffer.rewind();
            CallSite callSite2 = callSite;
            block2: while (this.e.length() < (long)byteBuffer.remaining()) {
                try {
                    Thread.onSpinWait();
                    Thread.sleep(k);
                    do {
                        CallSite callSite3 = callSite2;
                        if (l10 >= 0L) {
                            if (callSite3 != false) break block7;
                            callSite3 = callSite2;
                        }
                        if (callSite3 == false) continue block2;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            while (byteBuffer.hasRemaining()) {
                this.e.getChannel().read(byteBuffer);
                if (callSite2 == false) continue;
            }
        }
    }

    @Override
    public void E() {
        ReflectionUtil104 pm2 = this;
        try {
            Object object = pm2;
            boolean bl2 = false;
            ((ReflectionUtil104)object).e.close();
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
    }

    private static final Unit O(ReflectionUtil104 pm2) {
        long l10 = a ^ 0x2B1ACB688CF9L;
        long l11 = l10 ^ 0x7A5F41B53339L;
        pm2.L(l11);
        return Unit.INSTANCE;
    }

    public static void P(boolean bl2) {
        B = bl2;
    }

    public static boolean M() {
        return B;
    }

    public static boolean Y() {
        boolean bl2 = ReflectionUtil104.M();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil104.b(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        ReflectionUtil104.a = KeyCombiner.a(-7830471038378043887L, 9165838038009625521L, MethodHandles.lookup().lookupClass()).a(202670660639882L);
                        var19 = ReflectionUtil104.a ^ 46676449104318L;
                        ReflectionUtil104.i = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)4806685104634543489L, (long)var19);
                        var10Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var19 >>> 56);
                        for (var11_2 = 1; var11_2 < 8; ++var11_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var11_2] = (byte)(var19 << var11_2 * 8 >>> 56);
                        }
                        var10Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var17_3 = new String[5];
                        var15_4 = 0;
                        var14_5 = "\u008bZdn\u00d2p\u0084\u0081\u00e5\"\u00a8\u00a2\u00e9c\u008eg '\u00be\u00fb\u0011\u00b1\u00e2\u00bc\u00ae\u000b\u00f1\u00d9\u0082\u008f\u00e3\u008euC \u00cd\u008a_\u0006\u00fbf\u008e\u00172\u00bb\u00e9m[\u0082\u0010\u00ed3'4`\u00d0\u00d8$\n\u008fb\u0002\u00e2\u0006\u00023";
                        var16_6 = "\u008bZdn\u00d2p\u0084\u0081\u00e5\"\u00a8\u00a2\u00e9c\u008eg '\u00be\u00fb\u0011\u00b1\u00e2\u00bc\u00ae\u000b\u00f1\u00d9\u0082\u008f\u00e3\u008euC \u00cd\u008a_\u0006\u00fbf\u008e\u00172\u00bb\u00e9m[\u0082\u0010\u00ed3'4`\u00d0\u00d8$\n\u008fb\u0002\u00e2\u0006\u00023".length();
                        var13_7 = 16;
                        var12_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var12_8;
                            ReflectionUtil156 = var14_5.substring(Internal36, Internal36 + var13_7);
                            EnumHolder136 = -1;
                            break block14;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var17_3[var15_4++] = ReflectionUtil104.b(var18_9).intern();
                            if ((var12_8 += var13_7) < var16_6) {
                                var13_7 = var14_5.charAt(var12_8);
                                ** continue;
                            }
                            var14_5 = "J\u0095\u00c2\u0086y\u00e9\u00f4\u00c6\u0082\u00de\u00dcb\u00884MZ\u00b5lN5\u00f50N\u00a3\u00b5\u0090o\u00c4\u00074DCs\u008c\u00c8\u00b7k\u001a\u000b\u0014\u00c1j\u00d9\u00c1\u00eblTb\u0010(\u00dd\"QuM\u0002$\u0080ZW\u00b7\u00d3S-\u00a2";
                            var16_6 = "J\u0095\u00c2\u0086y\u00e9\u00f4\u00c6\u0082\u00de\u00dcb\u00884MZ\u00b5lN5\u00f50N\u00a3\u00b5\u0090o\u00c4\u00074DCs\u008c\u00c8\u00b7k\u001a\u000b\u0014\u00c1j\u00d9\u00c1\u00eblTb\u0010(\u00dd\"QuM\u0002$\u0080ZW\u00b7\u00d3S-\u00a2".length();
                            var13_7 = 48;
                            var12_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var12_8;
                                ReflectionUtil156 = var14_5.substring(EnumHolder137, EnumHolder137 + var13_7);
                                EnumHolder136 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var17_3[var15_4++] = ReflectionUtil104.b(var18_9).intern();
                            if ((var12_8 += var13_7) < var16_6) {
                                var13_7 = var14_5.charAt(var12_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var18_9 = var10Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                ReflectionUtil104.c = var17_3;
                ReflectionUtil104.d = new String[5];
                var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var19 >>> 56);
                for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var6_11] = (byte)(var19 << var6_11 * 8 >>> 56);
                }
                break block16;
lbl66:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
            var7_12 = -646063905220658243L;
            var9_13 = var5_10.doFinal(new byte[]{(byte)(var7_12 >>> 56), (byte)(var7_12 >>> 48), (byte)(var7_12 >>> 40), (byte)(var7_12 >>> 32), (byte)(var7_12 >>> 24), (byte)(var7_12 >>> 16), (byte)(var7_12 >>> 8), (byte)var7_12});
            ** while (true)
            ReflectionUtil104.j = ((long)var9_13[0] & 255L) << 56 | ((long)var9_13[1] & 255L) << 48 | ((long)var9_13[WatermarkWidget] & 255L) << 40 | ((long)var9_13[3] & 255L) << 32 | ((long)var9_13[4] & 255L) << 24 | ((long)var9_13[5] & 255L) << 16 | ((long)var9_13[6] & 255L) << 8 | (long)var9_13[7] & 255L;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var19 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v12 = v12;
                v12[var1_15] = (byte)(var19 << var1_15 * 8 >>> 56);
            }
            break block17;
lbl87:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_16 = 5611368027624558377L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        ReflectionUtil104.k = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[WatermarkWidget] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B2E;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/ReflectionUtil104", exception);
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
            ReflectionUtil104.d[n11] = ReflectionUtil104.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil104.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil104" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil104.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

