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
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import su.catlean.EnumHolder15;
import su.catlean.KeyCombiner;
import su.catlean.Internal21;
import su.catlean.ReflectionUtil109;
import su.catlean.ReflectionInterop;

public abstract class JsonUtil36 {
    private static String K;
    private static final long b;
    private static final String[] f;
    private static final String[] g;
    private static final Map h;
    private static final long l;

    public final void a(int a10, char a11, @NotNull EnumHolder15 opcode, char a12, @NotNull JsonElement element) {
        ByteBuffer byteBuffer;
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x32C65437CB49L;
        CallSite callSite = ReflectionInterop.a("A", (long)-4599345457363113608L, (long)l10);
        Intrinsics.checkNotNullParameter((Object)opcode, (String)((Object)JsonUtil36.a("x", (int)27585, (long)(0x2E2F64B7AB5AB9EDL ^ l10))));
        Intrinsics.checkNotNullParameter(element, (String)((Object)JsonUtil36.a("x", (int)9712, (long)(0x23D652EAA371F7DFL ^ l10))));
        Map<CallSite, JsonPrimitive> map = MapsKt.toMutableMap(JsonElementKt.getJsonObject(element));
        map.put(JsonUtil36.a("x", (int)25667, (long)(0x207713F64366366DL ^ l10)), JsonElementKt.JsonPrimitive(UUID.randomUUID().toString()));
        Object object = ReflectionUtil109.K();
        Object object2 = new JsonObject(map);
        boolean bl2 = false;
        ((Json)object).getSerializersModule();
        object = ((Json)object).encodeToString((SerializationStrategy)JsonObject.Companion.serializer(), object2);
        byte[] byArray = ((String)object).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(byArray, (String)((Object)JsonUtil36.a("x", (int)25721, (long)(0x7BC97B86D0013654L ^ l10))));
        object2 = object = (Object)byArray;
        bl2 = false;
        ByteBuffer byteBuffer2 = byteBuffer = ByteBuffer.allocate(((Object)object2).length + (int)l);
        JsonUtil36 p02 = this;
        boolean bl3 = false;
        byteBuffer2.putInt(Internal21.y(opcode.ordinal()));
        byteBuffer2.putInt(Internal21.y(((Object)object2).length));
        CallSite callSite2 = callSite;
        try {
            byteBuffer2.put((byte[])object2);
            byteBuffer2.flip();
            ByteBuffer byteBuffer3 = byteBuffer;
            Intrinsics.checkNotNullExpressionValue(byteBuffer3, (String)((Object)JsonUtil36.a("x", (int)27200, (long)(0x37481234FD86B869L ^ l10))));
            p02.N(l11, byteBuffer3);
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-4545866279222967470L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    protected abstract void N(long var1, @NotNull ByteBuffer var3);

    public abstract void E();

    public static void f(String string) {
        K = string;
    }

    public static String R() {
        return K;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    JsonUtil36.b = KeyCombiner.a(5112603630244204387L, 3183057712569906324L, MethodHandles.lookup().lookupClass()).a(56268190328179L);
                    var14 = JsonUtil36.b ^ 104307929880224L;
                    JsonUtil36.h = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", null, (long)7786428428122815558L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[5];
                    var10_4 = 0;
                    var9_5 = "\u00f7B\u00b0k\u00aa\u00a2\u00c0\u00eb5\u00a6^\u008d\u00f8\u00ce\u008c\u00ee\u00a0\u000e\u009eu]\u0010\"\u0011\u0097\u0081\u00f2\u0004\u00c5\u0090>\u0094\u0010\u009b2bR\u00f9\u00e2I7`\u00cb\u00fe7\u00b9\u00dc\u0098\u00f5\u0010C\u008e\u00c4#O\u00a6\u00ac\u00bem\u00e9Be\u0010\u00c4\u00a4R";
                    var11_6 = "\u00f7B\u00b0k\u00aa\u00a2\u00c0\u00eb5\u00a6^\u008d\u00f8\u00ce\u008c\u00ee\u00a0\u000e\u009eu]\u0010\"\u0011\u0097\u0081\u00f2\u0004\u00c5\u0090>\u0094\u0010\u009b2bR\u00f9\u00e2I7`\u00cb\u00fe7\u00b9\u00dc\u0098\u00f5\u0010C\u008e\u00c4#O\u00a6\u00ac\u00bem\u00e9Be\u0010\u00c4\u00a4R".length();
                    var8_7 = 32;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = JsonUtil36.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00b7\u00ce\u008dqw\u00ba\u000f\u001a\u0085\u00af\u00ec\u00cb\u00db\u00c2\u0089\u00bd Kw\u008c\u00f4\u00b2\u00f0/MqFr\u0005cHH\u001f\u00eb\u00d0A\u0019\u008a\u0012\u00fd\u0083M\u00c9&\u009cN\u0015\u0085v";
                        var11_6 = "\u00b7\u00ce\u008dqw\u00ba\u000f\u001a\u0085\u00af\u00ec\u00cb\u00db\u00c2\u0089\u00bd Kw\u008c\u00f4\u00b2\u00f0/MqFr\u0005cHH\u001f\u00eb\u00d0A\u0019\u008a\u0012\u00fd\u0083M\u00c9&\u009cN\u0015\u0085v".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = JsonUtil36.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            JsonUtil36.f = var12_3;
            JsonUtil36.g = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -3392538323084401223L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        JsonUtil36.l = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x13E8;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/JsonUtil36", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = f[n11].getBytes("ISO-8859-1");
            JsonUtil36.g[n11] = JsonUtil36.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil36.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil36" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil36.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

