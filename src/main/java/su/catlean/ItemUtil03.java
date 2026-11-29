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
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ItemUtil03 {
    private static int[] D;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public static final boolean Q(@NotNull ItemStack stack, long a10, @NotNull RegistryKey enchantment) {
        long l10 = (a10 = a ^ a10) ^ 0x33C1E87A8C80L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(stack, (String)((Object)su.catlean.ItemUtil03.a("p", (int)20357, (long)(0x360554F4E8E3272BL ^ a10))));
        Intrinsics.checkNotNullParameter(enchantment, (String)((Object)su.catlean.ItemUtil03.a("p", (int)5151, (long)(0x249C439D95987CB2L ^ a10))));
        return EnchantmentHelper.getEnchantments((ItemStack)stack).getEnchantments().contains(Mc.i((char)n10, n11, (short)n12).getRegistryManager().getOptionalEntry(enchantment).get());
    }

    public static final int F(@NotNull ItemStack stack, long a10, @NotNull RegistryKey enchantment) {
        long l10 = (a10 = a ^ a10) ^ 0x4271622FB035L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(stack, (String)((Object)su.catlean.ItemUtil03.a("p", (int)748, (long)(0x7E4684F8D2B456F6L ^ a10))));
        Intrinsics.checkNotNullParameter(enchantment, (String)((Object)su.catlean.ItemUtil03.a("p", (int)26814, (long)(0x1E04988E597A3CA7L ^ a10))));
        return EnchantmentHelper.getLevel((RegistryEntry)((RegistryEntry)Mc.i((char)n10, n11, (short)n12).getRegistryManager().getOptionalEntry(enchantment).get()), (ItemStack)stack);
    }

    public static void W(int[] nArray) {
        D = nArray;
    }

    public static int[] G() {
        return D;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                su.catlean.ItemUtil03.a = KeyCombiner.a(5451801125443356115L, 7754912051318391452L, MethodHandles.lookup().lookupClass()).a(110851071228830L);
                var9 = su.catlean.ItemUtil03.a ^ 103384439359957L;
                su.catlean.ItemUtil03.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", null, (long)-4266280117178227011L, (long)var9);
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
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "A\u00d5v\u00fec\u00e8\u00e5\u00d7\u008c\u008ab\u0012\u00b1\u0090G\u0082\u00dfm\u00ce\u00a4\u00d0p\u00a8Ch\u00b4\u00b6+\u00e3*qt\u0018\u00f2r&\u00a4\u008e\u00da\u00e4V~]XmDz\u00b7x\u0081\u001dpc\u0088b\u0011\u0000";
                var6_6 = "A\u00d5v\u00fec\u00e8\u00e5\u00d7\u008c\u008ab\u0012\u00b1\u0090G\u0082\u00dfm\u00ce\u00a4\u00d0p\u00a8Ch\u00b4\u00b6+\u00e3*qt\u0018\u00f2r&\u00a4\u008e\u00da\u00e4V~]XmDz\u00b7x\u0081\u001dpc\u0088b\u0011\u0000".length();
                var3_7 = 32;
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
                    var7_3[var5_4++] = su.catlean.ItemUtil03.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "J#\u00e2\u0000#WatermarkWidget+\u0090\u0012O\u00fd-{n\u00fe\u00bd\u0010\u0010M]\u00e5Z\u0017/\u00dd5\u00fb8xQ\u00b6\u00e9\u00b8";
                    var6_6 = "J#\u00e2\u0000#WatermarkWidget+\u0090\u0012O\u00fd-{n\u00fe\u00bd\u0010\u0010M]\u00e5Z\u0017/\u00dd5\u00fb8xQ\u00b6\u00e9\u00b8".length();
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
                    var7_3[var5_4++] = su.catlean.ItemUtil03.a(var8_9).intern();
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
        su.catlean.ItemUtil03.b = var7_3;
        su.catlean.ItemUtil03.c = new String[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2392;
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
                throw new RuntimeException("su/catlean/ItemUtil03", exception);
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
            su.catlean.ItemUtil03.c[n11] = su.catlean.ItemUtil03.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = su.catlean.ItemUtil03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(d.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

