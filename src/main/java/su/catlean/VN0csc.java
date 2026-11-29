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
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.network.packet.Packet;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class VN0csc {
    private static String N;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public static final void G(@NotNull Packet packet, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x9FD5768DA56L;
        Intrinsics.checkNotNullParameter(packet, (String)((Object)VN0csc.a("z", (int)19281, (long)(0x5448D3AF49C2152BL ^ a10))));
        Mc.Y(l10).sendPacket(packet);
    }

    public static final void G(@NotNull Packet[] packet, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x631E5B5B5DAAL;
        Intrinsics.checkNotNullParameter(packet, (String)((Object)VN0csc.a("z", (int)31768, (long)(0x14912267B9F4A59AL ^ a10))));
        Packet[] packetArray = packet;
        boolean bl2 = false;
        int n10 = 0;
        int n11 = packetArray.length;
        CallSite callSite = ReflectionInterop.a("A", (long)-3221355309197890334L, (long)a10);
        block4: while (n10 < n11) {
            Packet packet2;
            Packet packet3 = packet2 = packetArray[n10];
            boolean bl3 = false;
            try {
                Mc.Y(l10).sendPacket(packet3);
                ++n10;
                while (a10 > 0L && callSite == null) {
                    if (callSite == null) continue block4;
                    if (a10 <= 0L) continue;
                    break block4;
                }
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3177061827434258668L, (long)a10);
            }
        }
        try {
            if (a10 >= 0L && ReflectionInterop.a("A", (long)-3206410315594869014L, (long)a10) == null) {
                ReflectionInterop.a("A", "VN0csc", (long)-3230123421203521684L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3177061827434258668L, (long)a10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void n(@NotNull SequencedPacketCreator packetCreator, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x67E331F30B39L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0xF32D88F6F12L;
        Intrinsics.checkNotNullParameter(packetCreator, (String)((Object)VN0csc.a("z", (int)21415, (long)(0x58033A11104194F1L ^ a10))));
        AutoCloseable autoCloseable = (AutoCloseable)Mc.i((char)n10, n11, (short)n12).getPendingUpdateManager().incrementSequence();
        Throwable throwable = null;
        CallSite callSite = ReflectionInterop.a("A", (long)5591912226184393267L, (long)a10);
        try {
            Object object = (PendingUpdateManager)autoCloseable;
            boolean bl2 = false;
            Packet packet = packetCreator.predict(object.getSequence());
            Intrinsics.checkNotNullExpressionValue(packet, (String)((Object)VN0csc.a("z", (int)25331, (long)(0x3F16367F322725A6L ^ a10))));
            VN0csc.G(packet, l12);
            object = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
        }
        try {
            if (a10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)5596564016950906385L, (long)a10);
            }
        }
        catch (Throwable throwable3) {
            throw ReflectionInterop.a("A", (Object)throwable3, (long)5564703092437500357L, (long)a10);
        }
    }

    public static final void I(long a10, @NotNull String command) {
        long l10 = (a10 = a ^ a10) ^ 0xBA97CBA65B1L;
        Intrinsics.checkNotNullParameter(command, (String)((Object)VN0csc.a("z", (int)27904, (long)(0x42609743BAB00C9EL ^ a10))));
        Mc.Y(l10).sendChatCommand(command);
    }

    public static void T(String string) {
        N = string;
    }

    public static String j() {
        return N;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                VN0csc.a = KeyCombiner.a(4294046384456028157L, 8340081980995728682L, MethodHandles.lookup().lookupClass()).a(14758636985661L);
                var9 = VN0csc.a ^ 75206525555344L;
                VN0csc.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", null, (long)-1885851233683527276L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "\u00bb\"v\u00bdp\u00c4\tF\u00c1R\u00e3\u008e)C\u0096\u00ef\u0018z{4\u00e9u\u0081b+\u0088\u0095\u0019\u00caAa\u0007\u007f\u00b6\u00c7\u00b6\u0097.\u00aalh q\u00827\u00e9\u0016m\u0016R>\u009etW\u00d2\u0087={4\u0097\u008a\u00df,o\u00ba\u00b1>5\u00c8\u00f7\u00b1\u00d7\u001e\u00f5";
                var6_6 = "\u00bb\"v\u00bdp\u00c4\tF\u00c1R\u00e3\u008e)C\u0096\u00ef\u0018z{4\u00e9u\u0081b+\u0088\u0095\u0019\u00caAa\u0007\u007f\u00b6\u00c7\u00b6\u0097.\u00aalh q\u00827\u00e9\u0016m\u0016R>\u009etW\u00d2\u0087={4\u0097\u008a\u00df,o\u00ba\u00b1>5\u00c8\u00f7\u00b1\u00d7\u001e\u00f5".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = VN0csc.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00db\u00ce\u0005\f\u00fal\u007fw\u0016\u00fd<\u00e7D\u00c4\u00bc\u00bf\u0010\u0004:i\u0003\u00f5\u00bav\u0015m\u00cf\u00fc\u0085\u00bd\u00a8`\u001e";
                    var6_6 = "\u00db\u00ce\u0005\f\u00fal\u007fw\u0016\u00fd<\u00e7D\u00c4\u00bc\u00bf\u0010\u0004:i\u0003\u00f5\u00bav\u0015m\u00cf\u00fc\u0085\u00bd\u00a8`\u001e".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = VN0csc.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        VN0csc.b = var7_3;
        VN0csc.c = new String[5];
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xBD1;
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
                throw new RuntimeException("su/catlean/VN0csc", exception);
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
            VN0csc.c[n11] = VN0csc.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = VN0csc.a(n10, l10);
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
            throw new RuntimeException("su/catlean/VN0csc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VN0csc.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

