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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

final class EnumHolder82
extends Enum {
    @NotNull
    private final Identifier s;
    @NotNull
    private final Identifier m;
    public static final j CONTAINER;
    public static final j NORMAL;
    public static final j ABSORBING;
    private static final j[] L;
    private static final EnumEntries F;
    private static final long a;

    /*
     * WARNING - void declaration
     */
    private EnumHolder82() {
        void var4Fixall;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.s = var3_2;
        this.m = var4Fixall;
    }

    @NotNull
    public final Identifier Z(boolean half, long a10) {
        Identifier identifier;
        a10 = a ^ a10;
        try {
            identifier = half ? this.m : this.s;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return identifier;
    }

    public static j[] values() {
        return (j[])L.clone();
    }

    public static j valueOf(String value) {
        return Enum.valueOf(j.class, value);
    }

    @NotNull
    public static EnumEntries I() {
        return F;
    }

    private static final j[] M() {
        j[] jArray = new j[]{CONTAINER, NORMAL, ABSORBING};
        return jArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                j.a = KeyCombiner.a(2004556849356637553L, 1623717708319984697L, MethodHandles.lookup().lookupClass()).a(101143849888593L);
                var9 = j.a ^ 92617725419434L;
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
                var0_3 = new String[11];
                var6_4 = 0;
                var5_5 = "?\u00b5<T>\u001c\u0007\u00faJzW\u009d\u007fn\u008d~tW\u0010-76\u00a0u\f\u008e\u001d\u00c0\u00a3k\u0080\u0001\u0010\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u009b\u00cb\u0012\u00edX??\u0011\u0018\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\t!\u0011\u000e\u001d\u00d6\u008cH\u00a3\u00a2@jF&\u00ff\u00bc\u0018\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\t!\u0011\u000e\u001d\u00d6\u008cH\u00a3\u00a2@jF&\u00ff\u00bc \u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u00db\u008fA\u00fb\u00f0\u00cfh\u0092\u00c4\u00edD^\u00ff\u0010\u0005c?c\u0002 Q}9E ?\u00b5<T>\u001c\u0007\u00faJzW\u009d\u007fn\u008d~tW\u0010-76\u00a0u\f\u008e\u001d\u00c0\u00a3k\u0080\u0001\u0010\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u001bp4\u00bf\u00b3j\u00c9W\u0010\u0014\u00b7\u00ba\u00a7\u00ebB\n\u001b\u00bd\u00c7\u0000\u009c<Z&\u00fd \u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u00db\u008fA\u00fb\u00f0\u00cfh\u0092Z8\u00f87\u0083\u00df\u00a3\u001fy]\u00fb\u00a4\u00c9\u00abt8";
                var7_6 = "?\u00b5<T>\u001c\u0007\u00faJzW\u009d\u007fn\u008d~tW\u0010-76\u00a0u\f\u008e\u001d\u00c0\u00a3k\u0080\u0001\u0010\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u009b\u00cb\u0012\u00edX??\u0011\u0018\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\t!\u0011\u000e\u001d\u00d6\u008cH\u00a3\u00a2@jF&\u00ff\u00bc\u0018\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\t!\u0011\u000e\u001d\u00d6\u008cH\u00a3\u00a2@jF&\u00ff\u00bc \u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u00db\u008fA\u00fb\u00f0\u00cfh\u0092\u00c4\u00edD^\u00ff\u0010\u0005c?c\u0002 Q}9E ?\u00b5<T>\u001c\u0007\u00faJzW\u009d\u007fn\u008d~tW\u0010-76\u00a0u\f\u008e\u001d\u00c0\u00a3k\u0080\u0001\u0010\u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u001bp4\u00bf\u00b3j\u00c9W\u0010\u0014\u00b7\u00ba\u00a7\u00ebB\n\u001b\u00bd\u00c7\u0000\u009c<Z&\u00fd \u00e9]\u007f\u00ea\u00a8\u00a2\u00e3\u0006\u00db\u008fA\u00fb\u00f0\u00cfh\u0092Z8\u00f87\u0083\u00df\u00a3\u001fy]\u00fb\u00a4\u00c9\u00abt8".length();
                var4_7 = 32;
                var3_8 = -1;
lbl19:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_8;
                    ReflectionUtil156 = var5_5.substring(Internal36, Internal36 + var4_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl24:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder82.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "1\u008a\u009d\u0093\u009aw\u0011\u00d8\u0010%\u001f\u00b1\u00a3P\u0012\u00a6\u00dd\u008fR-\u00fd\u00fa{C\u0081";
                    var7_6 = "1\u008a\u009d\u0093\u009aw\u0011\u00d8\u0010%\u001f\u00b1\u00a3P\u0012\u00a6\u00dd\u008fR-\u00fd\u00fa{C\u0081".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl33:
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
lbl38:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder82.a(var8_9).intern();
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
lbl50:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil157 = var0_3[7];
        RenderUtil08 = Identifier.ofVanilla((String)var0_3[3]);
        Intrinsics.checkNotNullExpressionValue(RenderUtil08, var0_3[5]);
        ItemUtil10 = Identifier.ofVanilla((String)var0_3[WatermarkWidget]);
        Intrinsics.checkNotNullExpressionValue(ItemUtil10, var0_3[0]);
        j.CONTAINER = new EnumHolder82(ReflectionUtil157, 0, RenderUtil08, ItemUtil10);
        v10 = var0_3[9];
        v11 = Identifier.ofVanilla((String)var0_3[6]);
        Intrinsics.checkNotNullExpressionValue(v11, var0_3[0]);
        v12 = Identifier.ofVanilla((String)var0_3[1]);
        Intrinsics.checkNotNullExpressionValue(v12, var0_3[0]);
        j.NORMAL = new EnumHolder82(v10, 1, v11, v12);
        v13 = var0_3[10];
        v14 = Identifier.ofVanilla((String)var0_3[4]);
        Intrinsics.checkNotNullExpressionValue(v14, var0_3[0]);
        v15 = Identifier.ofVanilla((String)var0_3[8]);
        Intrinsics.checkNotNullExpressionValue(v15, var0_3[0]);
        j.ABSORBING = new EnumHolder82(v13, WatermarkWidget, v14, v15);
        j.L = EnumHolder82.M();
        j.F = EnumEntriesKt.enumEntries((Enum[])j.L);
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
}

