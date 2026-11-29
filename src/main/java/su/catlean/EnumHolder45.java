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
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder45
extends Enum {
    @NotNull
    private final Item L;
    @NotNull
    private final Item j;
    @NotNull
    private final Item K;
    public static final EnumHolder45 SPEED;
    public static final EnumHolder45 STRENGTH;
    public static final EnumHolder45 FIRE_RESISTANCE;
    public static final EnumHolder45 INVISIBILITY;
    private static final /* synthetic */ EnumHolder45[] i;
    private static final /* synthetic */ EnumEntries J;
    private static int Z;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder45(Item item3) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.L = item3;
        this.j = var4_2;
        this.K = var5_3;
    }

    @NotNull
    public final Item I() {
        return this.L;
    }

    @NotNull
    public final Item A() {
        return this.j;
    }

    @NotNull
    public final Item t() {
        return this.K;
    }

    public static EnumHolder45[] values() {
        return (EnumHolder45[])i.clone();
    }

    public static EnumHolder45 valueOf(String value) {
        return Enum.valueOf(EnumHolder45.class, value);
    }

    @NotNull
    public static EnumEntries K() {
        return J;
    }

    private static final /* synthetic */ EnumHolder45[] d() {
        EnumHolder45[] eyArray = new EnumHolder45[]{SPEED, STRENGTH, FIRE_RESISTANCE, INVISIBILITY};
        return eyArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(6304504975579483250L, 6893174840701925317L, MethodHandles.lookup().lookupClass()).a(70704142464756L) ^ 135169435596548L;
                if (ReflectionInterop.a("A", (long)3449541433061351998L, (long)var9) == false) {
                    ReflectionInterop.a("A", (int)33, (long)3447987334211768646L, (long)var9);
                }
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
                var0_3 = new String[15];
                var6_4 = 0;
                var5_5 = "|\u009e\tZ\u0093\u00f4]o\u00e1\u00b4;\u0085\u00fbp\u00ddY\b\u0019\u00d5\u0097\u00b4\u00dd&\u0004\u000e\u0010\u008b\u00c4\u00a1\u001b9q\u00badZ\u0092\u00f7\u0003\u0010C^<\u0010\u00c8\f\n\u00e5^~Fh\u001b\u00e7\u00caM\u00e8\u0096\u00c2\u00c1\u0010\u0095\u00fc7\u0004\u0011o\u0001\u00de!\u00a0\u0085D\u0098\u00eb\u00df\u00c6\u0010\u001b\u009a\u00b5\u00f1\u00f2\u00db/\u00ab\u008b\u0092]5\u00e9\u0015HV\u0010=R\u00bdq\u007f\u001e\u00f3\u00de\u00ec\u00e2\u00de\u00f3mE\u00ffP\b\u0019\u00d5\u0097\u00b4\u00dd&\u0004\u000e\u0010\u00c8\f\n\u00e5^~Fh\u001b\u00e7\u00caM\u00e8\u0096\u00c2\u00c1\u0010\u00ce}\u00e5r\u00ca(?\u00ecH\u0085\u00c0\u00cd\u0095\u0018\u00f6\u00cf\u0010\u00e8\u000e\u00d7Q\b\u00c3ux=\u001a\u00ae=P}z\u0084\b\u00b5\u00cc\u00d7\u0003\u0080\u00fe\u00d4@\u0010\u0095\u00fc7\u0004\u0011o\u0001\u00de!\u00a0\u0085D\u0098\u00eb\u00df\u00c6";
                var7_6 = "|\u009e\tZ\u0093\u00f4]o\u00e1\u00b4;\u0085\u00fbp\u00ddY\b\u0019\u00d5\u0097\u00b4\u00dd&\u0004\u000e\u0010\u008b\u00c4\u00a1\u001b9q\u00badZ\u0092\u00f7\u0003\u0010C^<\u0010\u00c8\f\n\u00e5^~Fh\u001b\u00e7\u00caM\u00e8\u0096\u00c2\u00c1\u0010\u0095\u00fc7\u0004\u0011o\u0001\u00de!\u00a0\u0085D\u0098\u00eb\u00df\u00c6\u0010\u001b\u009a\u00b5\u00f1\u00f2\u00db/\u00ab\u008b\u0092]5\u00e9\u0015HV\u0010=R\u00bdq\u007f\u001e\u00f3\u00de\u00ec\u00e2\u00de\u00f3mE\u00ffP\b\u0019\u00d5\u0097\u00b4\u00dd&\u0004\u000e\u0010\u00c8\f\n\u00e5^~Fh\u001b\u00e7\u00caM\u00e8\u0096\u00c2\u00c1\u0010\u00ce}\u00e5r\u00ca(?\u00ecH\u0085\u00c0\u00cd\u0095\u0018\u00f6\u00cf\u0010\u00e8\u000e\u00d7Q\b\u00c3ux=\u001a\u00ae=P}z\u0084\b\u00b5\u00cc\u00d7\u0003\u0080\u00fe\u00d4@\u0010\u0095\u00fc7\u0004\u0011o\u0001\u00de!\u00a0\u0085D\u0098\u00eb\u00df\u00c6".length();
                var4_7 = 16;
                var3_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_8;
                    ReflectionUtil156 = var5_5.substring(Internal36, Internal36 + var4_7);
                    EnumHolder136 = -1;
                    break block11;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder45.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "6+{\u0080\u00b6?\u009fd\u00e0\u009dnD\u00f0\u00b2\u000fLd`&\u00e0I\u009b\u00e3(\bAr\u00d2\u00bc\u008fZ\u0090w";
                    var7_6 = "6+{\u0080\u00b6?\u009fd\u00e0\u009dnD\u00f0\u00b2\u000fLd`&\u00e0I\u009b\u00e3(\bAr\u00d2\u00bc\u008fZ\u0090w".length();
                    var4_7 = 24;
                    var3_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_8;
                        ReflectionUtil156 = var5_5.substring(EnumHolder137, EnumHolder137 + var4_7);
                        EnumHolder136 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder45.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_9 = var1Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil157 = var0_3[11];
        RenderUtil08 = Items.SUGAR;
        Intrinsics.checkNotNullExpressionValue(RenderUtil08, var0_3[14]);
        ItemUtil10 = Items.AIR;
        Intrinsics.checkNotNullExpressionValue(ItemUtil10, var0_3[1]);
        v10 = Items.GLOWSTONE_DUST;
        Intrinsics.checkNotNullExpressionValue(v10, var0_3[4]);
        EnumHolder45.SPEED = new EnumHolder45(ReflectionUtil157, 0, RenderUtil08, ItemUtil10, v10);
        v11 = var0_3[6];
        v12 = Items.BLAZE_POWDER;
        Intrinsics.checkNotNullExpressionValue(v12, var0_3[10]);
        v13 = Items.AIR;
        Intrinsics.checkNotNullExpressionValue(v13, var0_3[7]);
        v14 = Items.GLOWSTONE_DUST;
        Intrinsics.checkNotNullExpressionValue(v14, var0_3[12]);
        EnumHolder45.STRENGTH = new EnumHolder45(v11, 1, v12, v13, v14);
        v15 = var0_3[WatermarkWidget];
        v16 = Items.MAGMA_CREAM;
        Intrinsics.checkNotNullExpressionValue(v16, var0_3[0]);
        v17 = Items.AIR;
        Intrinsics.checkNotNullExpressionValue(v17, var0_3[7]);
        v18 = Items.REDSTONE;
        Intrinsics.checkNotNullExpressionValue(v18, var0_3[3]);
        EnumHolder45.FIRE_RESISTANCE = new EnumHolder45(v15, WatermarkWidget, v16, v17, v18);
        v19 = var0_3[9];
        v20 = Items.GOLDEN_CARROT;
        Intrinsics.checkNotNullExpressionValue(v20, var0_3[5]);
        v21 = Items.FERMENTED_SPIDER_EYE;
        Intrinsics.checkNotNullExpressionValue(v21, var0_3[13]);
        v22 = Items.REDSTONE;
        Intrinsics.checkNotNullExpressionValue(v22, var0_3[8]);
        EnumHolder45.INVISIBILITY = new EnumHolder45(v19, 3, v20, v21, v22);
        EnumHolder45.i = EnumHolder45.d();
        EnumHolder45.J = EnumEntriesKt.enumEntries((Enum[])EnumHolder45.i);
    }

    public static void z(int n10) {
        Z = n10;
    }

    public static int b() {
        return Z;
    }

    public static int L() {
        int n10 = EnumHolder45.b();
        try {
            if (n10 == 0) {
                return 117;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder45.a(numberFormatException);
        }
        return 0;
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

