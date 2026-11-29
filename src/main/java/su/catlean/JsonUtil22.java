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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

final class JsonUtil22
implements KSerializer {
    @NotNull
    private final SerialDescriptor A;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public JsonUtil22(long l10) {
        l10 = a ^ l10;
        this.A = SerialDescriptorsKt.PrimitiveSerialDescriptor((String)((Object)JsonUtil22.a("m", (int)17464, (long)(0x32A8E3C304768211L ^ l10))), PrimitiveKind.STRING.INSTANCE);
    }

    @Override
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.A;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public Item z(int a, @NotNull Decoder decoder, short a, char a) {
        block14: {
            block13: {
                block12: {
                    var5_5 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ JsonUtil22.a;
                    EnumHolder135 = ReflectionInterop.a("A", (long)6371395481756173653L, (long)var5_5);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil22.a("m", (int)11500, (long)(3288030145388008203L ^ var5_5)));
                    var7_6 = EnumHolder135;
                    var8_7 = decoder.decodeString();
                    var9_8 = false;
                    Proxy = Registries.ITEM;
                    Intrinsics.checkNotNullExpressionValue(Proxy, (String)JsonUtil22.a("m", (int)1741, (long)(8729476151859411244L ^ var5_5)));
                    var10_9 = (Iterable)Proxy;
                    var11_10 = false;
                    block6: for (Object ShaderManager : var10_9) {
                        block7: while (true) {
                            Internal36 = var13_12 = ShaderManager;
                            do {
                                var14_13 = Internal36;
                                var15_14 = false;
                                if (!Intrinsics.areEqual(var14_13.getTranslationKey(), var8_7)) continue block6;
                                ShaderManager = var13_12;
                                if (a < '\u0000') continue block7;
                            } while (var7_6 == null);
                            break;
                        }
                        break block12;
                    }
                    ShaderManager = null;
                }
                try {
                    try {
                        ReflectionUtil156 = ShaderManager;
                        EnumHolder136 = var7_6;
                        if (a > 0) {
                            if (EnumHolder136 == null) break block13;
                            ReflectionUtil156 = ReflectionUtil156;
                            if (ReflectionUtil156 != null) break block13;
                        }
                        ** GOTO lbl49
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    ReflectionUtil157 = Items.AIR;
                    ReflectionUtil156 = ReflectionUtil157;
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)JsonUtil22.a("m", (int)17701, (long)(3647981379022895815L ^ var5_5)));
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
            }
            try {
                EnumHolder136 = ReflectionInterop.a("A", (long)6383467927211957756L, (long)var5_5);
lbl49:
                // WatermarkWidget sources

                if (a > 0) {
                    if (EnumHolder136 != null) break block14;
                    EnumHolder136 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)EnumHolder136, (long)6392467804444740026L, (long)var5_5);
            }
            catch (NumberFormatException ItemUtil10) {
                throw new NumberFormatException();
            }
        }
        return ReflectionUtil156;
    }

    public void X(@NotNull Encoder encoder, short a10, @NotNull Item value, int a11, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil22.a("m", (int)16963, (long)(0x5F98BFAF3AABA4B9L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil22.a("m", (int)18094, (long)(0x69C4F0D061D8A052L ^ l10))));
        String string = value.getTranslationKey();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)JsonUtil22.a("m", (int)32155, (long)(0x2B92E237EBCF1B66L ^ l10))));
        encoder.encodeString(string);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x657996CFE8ACL;
        long l11 = l10 ^ 0x3F36DE6DB1EDL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.z(n10, decoder, (short)n11, (char)n12);
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x5EF8030CC39CL;
        long l11 = l10 ^ 0x3778926003C4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        this.X(encoder, (short)n10, (Item)value, n11, (char)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil22.a = KeyCombiner.a(3120646470930012271L, 2386325224517130681L, MethodHandles.lookup().lookupClass()).a(246358072902386L);
                JsonUtil22.d = new HashMap<K, V>(13);
                var0 = JsonUtil22.a ^ 27584953510475L;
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
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00db\u00ab\u001d\u00de\u00c7^E\u0016\u0014\u00ea\u00a6-\u008a\u0004~\u00c7\u0010.\u008fg\u00874\u0098+\"N\u00ff\u0014\u009e\u00c0<\u00dfi\u0018g\u00ad\u00d7\u00a4\b[\u00d4\u009bn\u001c\u00d41vH\u00ce\u00b3\u00a8u\u00e1\u0019F\u0098\u001fb\u0010\u00db\u0080\u00b4%{\u00a2\u00f3\u00e5\u00d7\u0012\u00e5\u009e}\u000f\u00fel\u0010\u00c5\u00e8#\u000b\ReFiller\u00ecss3\u00fd\u00e3\u00a0W\u0082\u00a1";
                var8_6 = "\u00db\u00ab\u001d\u00de\u00c7^E\u0016\u0014\u00ea\u00a6-\u008a\u0004~\u00c7\u0010.\u008fg\u00874\u0098+\"N\u00ff\u0014\u009e\u00c0<\u00dfi\u0018g\u00ad\u00d7\u00a4\b[\u00d4\u009bn\u001c\u00d41vH\u00ce\u00b3\u00a8u\u00e1\u0019F\u0098\u001fb\u0010\u00db\u0080\u00b4%{\u00a2\u00f3\u00e5\u00d7\u0012\u00e5\u009e}\u000f\u00fel\u0010\u00c5\u00e8#\u000b\ReFiller\u00ecss3\u00fd\u00e3\u00a0W\u0082\u00a1".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = JsonUtil22.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "%^S\u00f9?r\u0004\u00be\u0084\u00ed\u009ez\u001b\u00c2V\u00f4\u00a1\u0095\u00f2\u00f8\u00f7r\u00f0\u008c\u00d0l\u00e1\u00f4G=\u00bf\u00da\u001b)h\u0010\u00e2\u00d5|I\u0010\u0097G*\u00d1n\u001b \u0002\u009c<#\u00a3.\u0010wS";
                    var8_6 = "%^S\u00f9?r\u0004\u00be\u0084\u00ed\u009ez\u001b\u00c2V\u00f4\u00a1\u0095\u00f2\u00f8\u00f7r\u00f0\u008c\u00d0l\u00e1\u00f4G=\u00bf\u00da\u001b)h\u0010\u00e2\u00d5|I\u0010\u0097G*\u00d1n\u001b \u0002\u009c<#\u00a3.\u0010wS".length();
                    var5_7 = 40;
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
                    var9_3[var7_4++] = JsonUtil22.a(var10_9).intern();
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
        JsonUtil22.b = var9_3;
        JsonUtil22.c = new String[7];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x26A0;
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
                throw new RuntimeException("su/catlean/JsonUtil22", exception);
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
            JsonUtil22.c[n11] = JsonUtil22.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil22.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil22.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

