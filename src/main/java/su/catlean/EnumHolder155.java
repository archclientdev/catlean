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

import java.lang.invoke.MethodHandles;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class EnumHolder155
extends Enum {
    @NotNull
    private final String E;
    @NotNull
    private final Map c;
    public static final EnumHolder155 EN;
    public static final EnumHolder155 RU;
    public static final EnumHolder155 PL;
    private static final EnumHolder155[] D;
    private static final EnumEntries W;

    /*
     * WARNING - void declaration
     */
    private EnumHolder155() {
        void var4Fixall;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.E = var3_2;
        this.c = var4Fixall;
    }

    @NotNull
    public final String P() {
        return this.E;
    }

    @NotNull
    public final Map i() {
        return this.c;
    }

    public static EnumHolder155[] values() {
        return (EnumHolder155[])D.clone();
    }

    public static EnumHolder155 valueOf(String value) {
        return Enum.valueOf(EnumHolder155.class, value);
    }

    @NotNull
    public static EnumEntries c() {
        return W;
    }

    private static final EnumHolder155[] T() {
        EnumHolder155[] xzArray = new EnumHolder155[]{EN, RU, PL};
        return xzArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(367492728980698720L, 4336052257538944999L, MethodHandles.lookup().lookupClass()).a(222359567328554L) ^ 43863496037438L;
                var1Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[6];
                var6_4 = 0;
                var5_5 = "\u00dfL\u00ad|\u00f8g?\u00d7\b3y\u00e1i\"X\u000f\u0018\b}I\u0006SP\u00c1L.\b\u00f13m\u00bb eu\u009a";
                var7_6 = "\u00dfL\u00ad|\u00f8g?\u00d7\b3y\u00e1i\"X\u000f\u0018\b}I\u0006SP\u00c1L.\b\u00f13m\u00bb eu\u009a".length();
                var4_7 = 8;
                var3_8 = -1;
lbl18:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_8;
                    ReflectionUtil156 = var5_5.substring(Internal36, Internal36 + var4_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl23:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder155.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00bc\u0001\u00b6\u00f8v\u00d7\u00f77\b\u00a5\u00ba\u00a3\u001f/\u00f9\u0000\u009b";
                    var7_6 = "\u00bc\u0001\u00b6\u00f8v\u00d7\u00f77\b\u00a5\u00ba\u00a3\u001f/\u00f9\u0000\u009b".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl32:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_8;
                        ReflectionUtil156 = var5_5.substring(EnumHolder137, EnumHolder137 + var4_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl37:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder155.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl49:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder155.EN = new EnumHolder155(var0_3[0], 0, var0_3[5], (Map)new LinkedHashMap<K, V>());
        EnumHolder155.RU = new EnumHolder155(var0_3[WatermarkWidget], 1, var0_3[3], (Map)new LinkedHashMap<K, V>());
        EnumHolder155.PL = new EnumHolder155(var0_3[1], WatermarkWidget, var0_3[4], (Map)new LinkedHashMap<K, V>());
        EnumHolder155.D = EnumHolder155.T();
        EnumHolder155.W = EnumEntriesKt.enumEntries((Enum[])EnumHolder155.D);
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
}

