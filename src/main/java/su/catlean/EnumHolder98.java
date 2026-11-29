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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder98
extends Enum {
    public static final EnumHolder98 AM;
    public static final EnumHolder98 AR;
    public static final EnumHolder98 EU;
    public static final EnumHolder98 BN;
    public static final EnumHolder98 BG;
    public static final EnumHolder98 CA;
    public static final EnumHolder98 CHR;
    public static final EnumHolder98 HR;
    public static final EnumHolder98 CS;
    public static final EnumHolder98 DA;
    public static final EnumHolder98 NL;
    public static final EnumHolder98 EN;
    public static final EnumHolder98 ET;
    public static final EnumHolder98 FIL;
    public static final EnumHolder98 FI;
    public static final EnumHolder98 FR;
    public static final EnumHolder98 DE;
    public static final EnumHolder98 EL;
    public static final EnumHolder98 GU;
    public static final EnumHolder98 IW;
    public static final EnumHolder98 HI;
    public static final EnumHolder98 HU;
    public static final EnumHolder98 IS;
    public static final EnumHolder98 ID;
    public static final EnumHolder98 IT;
    public static final EnumHolder98 JA;
    public static final EnumHolder98 KN;
    public static final EnumHolder98 KO;
    public static final EnumHolder98 LV;
    public static final EnumHolder98 LT;
    public static final EnumHolder98 MS;
    public static final EnumHolder98 ML;
    public static final EnumHolder98 MR;
    public static final EnumHolder98 NO;
    public static final EnumHolder98 PL;
    public static final EnumHolder98 RO;
    public static final EnumHolder98 RU;
    public static final EnumHolder98 SR;
    public static final EnumHolder98 SK;
    public static final EnumHolder98 SL;
    public static final EnumHolder98 ES;
    public static final EnumHolder98 SW;
    public static final EnumHolder98 SV;
    public static final EnumHolder98 TA;
    public static final EnumHolder98 TE;
    public static final EnumHolder98 TH;
    public static final EnumHolder98 TR;
    public static final EnumHolder98 UR;
    public static final EnumHolder98 UK;
    public static final EnumHolder98 VI;
    public static final EnumHolder98 CY;
    public static final EnumHolder98 CN;
    private static final EnumHolder98[] T;
    private static final EnumEntries c;
    private static String[] D;
    private static final long a;
    private static final long[] b;
    private static final Integer[] d;
    private static final Map e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder98() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder98[] values() {
        return (EnumHolder98[])T.clone();
    }

    public static EnumHolder98 valueOf(String value) {
        return Enum.valueOf(EnumHolder98.class, value);
    }

    @NotNull
    public static EnumEntries i() {
        return c;
    }

    private static final EnumHolder98[] v(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x54256CF649449720L ^ l10;
        EnumHolder98[] p8Array = new EnumHolder98[52];
        p8Array[0] = AM;
        p8Array[1] = AR;
        p8Array[WatermarkWidget] = EU;
        p8Array[3] = BN;
        p8Array[4] = BG;
        p8Array[5] = CA;
        long cfr_ignoredFixall = 0x43291A32B809B5FFL ^ l10;
        p8Array[6] = CHR;
        long cfr_ignored_2 = 0x5F1A8CBE543AC584L ^ l10;
        p8Array[7] = HR;
        long cfr_ignored_3 = 0x70E7B45F27933309L ^ l10;
        p8Array[8] = CS;
        long cfr_ignored_4 = 0x4231320DB96C1D23L ^ l10;
        p8Array[9] = DA;
        long cfr_ignored_5 = 0xB11256DC645FF33L ^ l10;
        p8Array[10] = NL;
        long cfr_ignored_6 = 0x4A63D3BFD6CD1468L ^ l10;
        p8Array[11] = EN;
        long cfr_ignored_7 = 0x329C7733C2889768L ^ l10;
        p8Array[12] = ET;
        long cfr_ignored_8 = 0x66C15C490E5C49DCL ^ l10;
        p8Array[13] = FIL;
        long cfr_ignored_9 = 0x27F4AA517C0039F1L ^ l10;
        p8Array[14] = FI;
        long cfr_ignored_10 = 0x26A37A7262FB75F3L ^ l10;
        p8Array[15] = FR;
        long cfr_ignored_11 = 0xC4379452780B2EDL ^ l10;
        p8Array[16] = DE;
        long cfr_ignored_12 = 0x117D6AD170503278L ^ l10;
        p8Array[17] = EL;
        long cfr_ignored_13 = 0x778034C07320351CL ^ l10;
        p8Array[18] = GU;
        long cfr_ignored_14 = 0x439429BFBCFC454AL ^ l10;
        p8Array[19] = IW;
        long cfr_ignored_15 = 0x4110D61940390113L ^ l10;
        p8Array[20] = HI;
        long cfr_ignored_16 = 0xB6EC9DADD08B22EL ^ l10;
        p8Array[21] = HU;
        long cfr_ignored_17 = 0x164733ED039AA99BL ^ l10;
        p8Array[22] = IS;
        long cfr_ignored_18 = 0x3E7FE0D1F20BE95BL ^ l10;
        p8Array[23] = ID;
        long cfr_ignored_19 = 0x655CE5D85993CF5AL ^ l10;
        p8Array[24] = IT;
        long cfr_ignored_20 = 0x7F78538435967F39L ^ l10;
        p8Array[25] = JA;
        long cfr_ignored_21 = 0x20027B24260D9EABL ^ l10;
        p8Array[26] = KN;
        long cfr_ignored_22 = 0x44DC91182A273232L ^ l10;
        p8Array[27] = KO;
        long cfr_ignored_23 = 0x769E3D16EFE27A7EL ^ l10;
        p8Array[28] = LV;
        long cfr_ignored_24 = 0x6ED4EBA75BFA8F09L ^ l10;
        p8Array[29] = LT;
        long cfr_ignored_25 = 0x5FF2EDB4E62B9AE7L ^ l10;
        p8Array[30] = MS;
        long cfr_ignored_26 = 0x2DF59B555F2ACCE6L ^ l10;
        p8Array[31] = ML;
        long cfr_ignored_27 = 0x986BC0E2795F9E0L ^ l10;
        p8Array[32] = MR;
        long cfr_ignored_28 = 0xC763729BC390E26L ^ l10;
        p8Array[33] = NO;
        long cfr_ignored_29 = 0x6C9D65F737C5F0A2L ^ l10;
        p8Array[34] = PL;
        long cfr_ignored_30 = 0x6AD839BE38229A49L ^ l10;
        p8Array[35] = RO;
        long cfr_ignored_31 = 0x3DE12AD0E7AB091BL ^ l10;
        p8Array[36] = RU;
        long cfr_ignored_32 = 0x30ABDD4D5BCC0F1CL ^ l10;
        p8Array[37] = SR;
        long cfr_ignored_33 = 0x42841B0C7BF4C3B7L ^ l10;
        p8Array[38] = SK;
        long cfr_ignored_34 = 0x19B569E76221C9AAL ^ l10;
        p8Array[39] = SL;
        long cfr_ignored_35 = 0x559146A81F0C6472L ^ l10;
        p8Array[40] = ES;
        long cfr_ignored_36 = 0x587F6ADE9FB8AC2AL ^ l10;
        p8Array[41] = SW;
        long cfr_ignored_37 = 0x75DE785CB087EE1DL ^ l10;
        p8Array[42] = SV;
        long cfr_ignored_38 = 0x2E1CE4D0D0E74A0CL ^ l10;
        p8Array[43] = TA;
        long cfr_ignored_39 = 0x5E0C77AB6FA81AD8L ^ l10;
        p8Array[44] = TE;
        long cfr_ignored_40 = 0x2F98F256E2FAD84EL ^ l10;
        p8Array[45] = TH;
        long cfr_ignored_41 = 0x5E86C2B254F06935L ^ l10;
        p8Array[46] = TR;
        long cfr_ignored_42 = 0x3B4D930DA4467831L ^ l10;
        p8Array[47] = UR;
        long cfr_ignored_43 = 0x860822C3D6A6CA8L ^ l10;
        p8Array[48] = UK;
        long cfr_ignored_44 = 0x428589F3492D5059L ^ l10;
        p8Array[49] = VI;
        long cfr_ignored_45 = 0x77220D07533E4575L ^ l10;
        p8Array[50] = CY;
        long cfr_ignored_46 = 0x5C4EE92EB42F492FL ^ l10;
        p8Array[51] = CN;
        return p8Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block22: {
            block21: {
                block20: {
                    block19: {
                        EnumHolder98.a = KeyCombiner.a(2881826833239424316L, 1818273639825636197L, MethodHandles.lookup().lookupClass()).a(47030179791386L);
                        var20 = EnumHolder98.a ^ 40781950849950L;
                        var22Fixall = var20 ^ 5168648819044L;
                        if ("[Ljava.lang.String;@69a2b3b6" == null) {
                            ReflectionInterop.a("A", (Object)new String[3], (long)1124135092607988249L, (long)var20);
                        }
                        var12_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var13_3 = 1; var13_3 < 8; ++var13_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var13_3] = (byte)(var20 << var13_3 * 8 >>> 56);
                        }
                        var12_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var11_4 = new String[52];
                        var17_5 = 0;
                        var16_6 = "\u00f0\u00c0\u0014'\u00d6\u00f2\u00d9E\b\u0004\u00d5\u00bf\u00f2\u0017t\u0002\u00b2\bA\u0087\u0012\u00e0o&M\u0081\bF\u0095\u00a4\u00ed6\u00cf\u0004P\b\u00f8q\u00d5y\u00b1\u0082\u00a4\u00f6\bc\u00a5\u00d3m\r\u009f\u009d8\b\u00cb\u00bf\u00aa=\u0018\u00ae \u009b\b<\u0080<\u0096\u00c8G\u001d>\b\u00e6\u0098\u00f1\u00d9a\u00da\u00c8\u0011\b'\u0018\u00ab\u00a4\u00d2\u0010\u00c8>\b\u00c8\u0080/\u00a7\u00c1\u00d7\u00e6\u00f8\b\u0006\u00bb\u00b8\u0010\rY\u001f\u00ca\b\u00f9\u000bR\u00fcM}\u00a2\u0092\bi\u00fa\u00ee\u00d0\u00f3\u0017\\\u00bd\b\u008b\u00bf\u00d9\u009b\r\u0012\u008c\f\b!t\u00b0_K\u00c2\u00a3\u00c5\b\u001b\u00b3p\u00beW?$\u0015\bC[y-\u00e00\fo\b\u00cc#\u00a7\u00e1\u00e3\u00de|\u00a7\b\u00ab\u001c\u00d0\u00f2\u00edO\u00e1\u00ec\b\u0002\u00fc\u00bc<\u00f9$\u00ef\u00dd\b\u00d0\u00cf\u0002X\u00ca}\u009bC\b_ZS\u00b1\u001d\"(7\b\u0016\u00b3\u00e9\u00f7\u00b4\u00f2\u0083(\b\u00db\u009f\u00f0\u00b1tE\u00cc\u0004\b\u00d6z\u0019Q\u0090?\u00aa\u0082\bd\u00f3\u00b6/a\u0089l\u009f\b\u00ea\u00cf,p\u00ba|\u0003\u000f\b\u008dl\u00b5\u00a0\u00d1\u00e4\u0094\u0096\bM\u00ff2\u00a0\n05\u00e2\bu\u007f+\f\u0093U\u00a6z\b~)\u00e1\u00b7^\u00ce\u0015#\b~\ry\u0002\u0004H|\u0095\b%\u0018\u00ac\u00f8'\u00ef]\u00c4\b+\u000b\u001d\u00e3z\u0092u2\b\u009f \u0015b\u00c6\u00ec\b\u008e\b\u0095\u00b3oU\u00b6\u00a8\u00a0\u00dc\b2\u009aS\u0097}\u009d\u009a\u00d5\b\u0083\u00ec\u00bep\u00fe\n\u0092\u00d3\b\u00c8:@\u009d\u008a\u0089\u0007j\b\u0006\u0088\u0000\u00143\r\u00eb\u00eb\bK\u008d\u00d5A\u0007\u008e\u0011]\bfI\u0098\u00ff\"9\u00dc\u0097\b\u00e8H\u00e2\u00c6\u00fc\u00b9|\n\b\n\u00d4m\u00ed\u0016\u009c\u0012\u00fc\b\u009f\u0096P?Hj&\u00c8\b\u00bf\u009e\u00df\u00e9\u000e\u00c0\u00b7\u008c\b\u0094\u00fbA\u0005\u00c2\u0007\u0092\u00f1\b\u00c5\u00de\u00f2j\u00b5\u00f6\u0013\u00f4\b\u00a2a\u0019H\u00e4\u00b5m%";
                        var18_7 = "\u00f0\u00c0\u0014'\u00d6\u00f2\u00d9E\b\u0004\u00d5\u00bf\u00f2\u0017t\u0002\u00b2\bA\u0087\u0012\u00e0o&M\u0081\bF\u0095\u00a4\u00ed6\u00cf\u0004P\b\u00f8q\u00d5y\u00b1\u0082\u00a4\u00f6\bc\u00a5\u00d3m\r\u009f\u009d8\b\u00cb\u00bf\u00aa=\u0018\u00ae \u009b\b<\u0080<\u0096\u00c8G\u001d>\b\u00e6\u0098\u00f1\u00d9a\u00da\u00c8\u0011\b'\u0018\u00ab\u00a4\u00d2\u0010\u00c8>\b\u00c8\u0080/\u00a7\u00c1\u00d7\u00e6\u00f8\b\u0006\u00bb\u00b8\u0010\rY\u001f\u00ca\b\u00f9\u000bR\u00fcM}\u00a2\u0092\bi\u00fa\u00ee\u00d0\u00f3\u0017\\\u00bd\b\u008b\u00bf\u00d9\u009b\r\u0012\u008c\f\b!t\u00b0_K\u00c2\u00a3\u00c5\b\u001b\u00b3p\u00beW?$\u0015\bC[y-\u00e00\fo\b\u00cc#\u00a7\u00e1\u00e3\u00de|\u00a7\b\u00ab\u001c\u00d0\u00f2\u00edO\u00e1\u00ec\b\u0002\u00fc\u00bc<\u00f9$\u00ef\u00dd\b\u00d0\u00cf\u0002X\u00ca}\u009bC\b_ZS\u00b1\u001d\"(7\b\u0016\u00b3\u00e9\u00f7\u00b4\u00f2\u0083(\b\u00db\u009f\u00f0\u00b1tE\u00cc\u0004\b\u00d6z\u0019Q\u0090?\u00aa\u0082\bd\u00f3\u00b6/a\u0089l\u009f\b\u00ea\u00cf,p\u00ba|\u0003\u000f\b\u008dl\u00b5\u00a0\u00d1\u00e4\u0094\u0096\bM\u00ff2\u00a0\n05\u00e2\bu\u007f+\f\u0093U\u00a6z\b~)\u00e1\u00b7^\u00ce\u0015#\b~\ry\u0002\u0004H|\u0095\b%\u0018\u00ac\u00f8'\u00ef]\u00c4\b+\u000b\u001d\u00e3z\u0092u2\b\u009f \u0015b\u00c6\u00ec\b\u008e\b\u0095\u00b3oU\u00b6\u00a8\u00a0\u00dc\b2\u009aS\u0097}\u009d\u009a\u00d5\b\u0083\u00ec\u00bep\u00fe\n\u0092\u00d3\b\u00c8:@\u009d\u008a\u0089\u0007j\b\u0006\u0088\u0000\u00143\r\u00eb\u00eb\bK\u008d\u00d5A\u0007\u008e\u0011]\bfI\u0098\u00ff\"9\u00dc\u0097\b\u00e8H\u00e2\u00c6\u00fc\u00b9|\n\b\n\u00d4m\u00ed\u0016\u009c\u0012\u00fc\b\u009f\u0096P?Hj&\u00c8\b\u00bf\u009e\u00df\u00e9\u000e\u00c0\u00b7\u008c\b\u0094\u00fbA\u0005\u00c2\u0007\u0092\u00f1\b\u00c5\u00de\u00f2j\u00b5\u00f6\u0013\u00f4\b\u00a2a\u0019H\u00e4\u00b5m%".length();
                        var15_8 = 8;
                        var14_9 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_9;
                            ReflectionUtil156 = var16_6.substring(Internal36, Internal36 + var15_8);
                            EnumHolder136 = -1;
                            break block19;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder98.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "Q\u00834i\u00d6\u00c1\u00d9M\b\u00fc\u00f7y%\u0099\u00f6U\u00f3";
                            var18_7 = "Q\u00834i\u00d6\u00c1\u00d9M\b\u00fc\u00f7y%\u0099\u00f6U\u00f3".length();
                            var15_8 = 8;
                            var14_9 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_9;
                                ReflectionUtil156 = var16_6.substring(EnumHolder137, EnumHolder137 + var15_8);
                                EnumHolder136 = 0;
                                break block19;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder98.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block20;
                            break;
                        }
                    }
                    var19_10 = var12_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                EnumHolder98.e = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[93];
                var3_14 = 0;
                var4_15 = "\u00ef\u00f6\u001c=\u0090JZTYG\u00e4\u00cf\u00df\u000e\u0083\u00a0\u00e1\u00fe\u00e6\u0087\u00f5\u0090\u001el\u00c3\u00a4\u00ac0\u00cf\u0016\u00d6f\u0019\u001a.\u00c5M\u009f\u00f0\u001a\u00ceW\n\u0086\u00ec<\u00a5\u00f2\u00d3A\u00bc\rc\u00d36\u00c8 \u00ed\u0088\u0007~0\u00df\u0087\u00ea\u0001 \u0086i\u00b2\u008f&e\u00f9\u00d6\u00dcXq;*\u0002\u00a2\u0004<o\u00ed\u0095rK\u0080o\u007f\u00d5\u00a7\u00eb\u0089\u00da\u00d5S\u00c35\u0082\u00c4\u00b3|B\u00ed\u00de\u0016R\u00d1P;G\u00f4\u0006\u0015z\u007f\u00af\u00fe\u00b7\u001f\u00d4{\u00da8\u00b8S\u00a2{\u001b\u00bb\u00fa\u00e3/\u00d1\u00ff\n\u00cd$\u0003%\u001d\u00c8\u009e;\u00ef\u0004\u00ddpE\u001b2\u0095\u0097\u0098\u00a6\u00e6{\u00d6\b\u0005}\u00d8\u00edC{6\u00f1o\u00eci\f\u00d0\u00efu\u00b9\\\u00de\u00e4\u00d0V:\u00c8\u000eFV:(\u00c9E\u00b9\"\u0093h\u00bd\u0092|\u0083\u00fd5B[\u00f2\u0002>\u00e6n\u00df\u00b2\u0099\u00b78f\u00ca\u00e8fA3HX\u00f9\\\u0098E\u00d6\u00b4JE \u00c0\u00d0v\u00eb\u0083\u00cb\u0081\u00a2Hls/s\u00a7m\u00e0\u0084`}\u008d\u00a1_~\u00f9\u0012\u00b6\u008a\u000f:GL\u0005(\u00c7\u0081\u00acO\u000e\u0080\"=\u00d1\u00a6/\u00d5N\u001d*I4\u0098a\u008d\u0006P3ha\u009b\u0089\u00d9dw\u00c0\u00e2\u00fe\u008cN$\u008b\u0088D\u00b8\u0080\u00b1\u001c\u0013|\u0089'\u00ef\u00d9yd\b\u00f4cT\u001e\u00bc\u00b2p\u00cb\u0010\u0016\u009f/Q\u00fc\u00f6\u001c\u00f2\u00ecFU\u00f1\u0018r\u00be\u00e9\u008e\u0004\u0096l!\u0001\u0088\u00b4\u00ab(g\u00bb\u00e44\u00cb[\u00de\u00d7;\u00e3\u00ca\u00b1OI\u00e9\u00e4\u00b2\u00cf\u0086\u00e0.\u00da\bhR/y\u00b1j\u00cf\u00d7\u007f\u00dbb\u0001\u0093\u001e:Hm\u009a\u00a98G\u00d8Bx\u0014^\u0017ii\u0099\u00c7R_\u00b0P\u00b899c\u00e1\u0005\u00f69\f;Z#lDM\u0088U\u007f\u00ea\u00cb\u00dd\u00d23z\u00d0>%t\u0091>\u00c0\u0086\u00f1\u0088\u00f3\u00ca\u00db\u000b\u00e5\u00d0\u00a2\u00ff\r*\u00eb\u0005\u00dcF\u00bfV-\u00f1+\u00be\u0094\u00b4\u0085Yf$\u00f6\u00d5PB5\u00d9\u00b8\u00b2&Y\u00c2\u00b0\u0016j\u00bf8\u00eb\r\u00e3R\u0093\u0001\u00a1\u00f4\u0002b\u0017\u00e0\u00947\u001f\"\u00de\u00b1\u0084\u00c9\u00efD\u0015\u00a4\n/up\u00e87\u00a1\u000bj\u001e\u00aa?\u00978&u\u0000\u0098b\u00f5\u0085_\u00da\u009e\u0092\u0000\u000b\u00da\u0016\u0095\u00ea'x\u00a1\n\u00b4\u008d\u00f5\u00c39\u0089\u00bfoC\u00b7\u00ad\u00d1A\u0002T1\u00e15<\u00edNpJ[V\u00a1\b\t\u0096\u00ab\u00d6r\u00ba\u00d4\u00aa\u00bf\u001a\u0086\u009f_\u001bg.GZ\u00f9\u00e52\u00a1@v\b$\u00e1%\u00d0\u00c6\u00da\u00b2\u00ae\u009f&\u00f9\u00bc\u00a5O\u00d4\u00dez;\u0007\u00ea\u00bco#\u001d}\u0001\u00b8\u00bb6D\u00f07\u00b1\u008c\u00b0\u00d0F\u009a\u00935\u00dc2\u00ae\u008d\u0087\u00bf\fs)\u00be\u0006\u00fa9\u00eb\u00c1\u0082g\u00d7\u0081\u00e4\u00ca\u0003\u00c5(\u00e8\u0013\u0010\u00b3\u008c\u00c2\u00a4\u009e\u0017\u00038\u00d2\u00fc/F\u00b9\u0006\u0081J\u0098g\fUEji\u00f0\u00d6_$Z\u00e1\u00cd[\u00c9\u009e'\u00a7\u00ced]TTg\u0088\u00f9\u00d1[5\u0007*\u00b8\u001c\u0089\u0007\u00f4\u00bf\u009ds\u00dbe\t=\u00f2U\u0095\u00e8\u00d4";
                var5_16 = "\u00ef\u00f6\u001c=\u0090JZTYG\u00e4\u00cf\u00df\u000e\u0083\u00a0\u00e1\u00fe\u00e6\u0087\u00f5\u0090\u001el\u00c3\u00a4\u00ac0\u00cf\u0016\u00d6f\u0019\u001a.\u00c5M\u009f\u00f0\u001a\u00ceW\n\u0086\u00ec<\u00a5\u00f2\u00d3A\u00bc\rc\u00d36\u00c8 \u00ed\u0088\u0007~0\u00df\u0087\u00ea\u0001 \u0086i\u00b2\u008f&e\u00f9\u00d6\u00dcXq;*\u0002\u00a2\u0004<o\u00ed\u0095rK\u0080o\u007f\u00d5\u00a7\u00eb\u0089\u00da\u00d5S\u00c35\u0082\u00c4\u00b3|B\u00ed\u00de\u0016R\u00d1P;G\u00f4\u0006\u0015z\u007f\u00af\u00fe\u00b7\u001f\u00d4{\u00da8\u00b8S\u00a2{\u001b\u00bb\u00fa\u00e3/\u00d1\u00ff\n\u00cd$\u0003%\u001d\u00c8\u009e;\u00ef\u0004\u00ddpE\u001b2\u0095\u0097\u0098\u00a6\u00e6{\u00d6\b\u0005}\u00d8\u00edC{6\u00f1o\u00eci\f\u00d0\u00efu\u00b9\\\u00de\u00e4\u00d0V:\u00c8\u000eFV:(\u00c9E\u00b9\"\u0093h\u00bd\u0092|\u0083\u00fd5B[\u00f2\u0002>\u00e6n\u00df\u00b2\u0099\u00b78f\u00ca\u00e8fA3HX\u00f9\\\u0098E\u00d6\u00b4JE \u00c0\u00d0v\u00eb\u0083\u00cb\u0081\u00a2Hls/s\u00a7m\u00e0\u0084`}\u008d\u00a1_~\u00f9\u0012\u00b6\u008a\u000f:GL\u0005(\u00c7\u0081\u00acO\u000e\u0080\"=\u00d1\u00a6/\u00d5N\u001d*I4\u0098a\u008d\u0006P3ha\u009b\u0089\u00d9dw\u00c0\u00e2\u00fe\u008cN$\u008b\u0088D\u00b8\u0080\u00b1\u001c\u0013|\u0089'\u00ef\u00d9yd\b\u00f4cT\u001e\u00bc\u00b2p\u00cb\u0010\u0016\u009f/Q\u00fc\u00f6\u001c\u00f2\u00ecFU\u00f1\u0018r\u00be\u00e9\u008e\u0004\u0096l!\u0001\u0088\u00b4\u00ab(g\u00bb\u00e44\u00cb[\u00de\u00d7;\u00e3\u00ca\u00b1OI\u00e9\u00e4\u00b2\u00cf\u0086\u00e0.\u00da\bhR/y\u00b1j\u00cf\u00d7\u007f\u00dbb\u0001\u0093\u001e:Hm\u009a\u00a98G\u00d8Bx\u0014^\u0017ii\u0099\u00c7R_\u00b0P\u00b899c\u00e1\u0005\u00f69\f;Z#lDM\u0088U\u007f\u00ea\u00cb\u00dd\u00d23z\u00d0>%t\u0091>\u00c0\u0086\u00f1\u0088\u00f3\u00ca\u00db\u000b\u00e5\u00d0\u00a2\u00ff\r*\u00eb\u0005\u00dcF\u00bfV-\u00f1+\u00be\u0094\u00b4\u0085Yf$\u00f6\u00d5PB5\u00d9\u00b8\u00b2&Y\u00c2\u00b0\u0016j\u00bf8\u00eb\r\u00e3R\u0093\u0001\u00a1\u00f4\u0002b\u0017\u00e0\u00947\u001f\"\u00de\u00b1\u0084\u00c9\u00efD\u0015\u00a4\n/up\u00e87\u00a1\u000bj\u001e\u00aa?\u00978&u\u0000\u0098b\u00f5\u0085_\u00da\u009e\u0092\u0000\u000b\u00da\u0016\u0095\u00ea'x\u00a1\n\u00b4\u008d\u00f5\u00c39\u0089\u00bfoC\u00b7\u00ad\u00d1A\u0002T1\u00e15<\u00edNpJ[V\u00a1\b\t\u0096\u00ab\u00d6r\u00ba\u00d4\u00aa\u00bf\u001a\u0086\u009f_\u001bg.GZ\u00f9\u00e52\u00a1@v\b$\u00e1%\u00d0\u00c6\u00da\u00b2\u00ae\u009f&\u00f9\u00bc\u00a5O\u00d4\u00dez;\u0007\u00ea\u00bco#\u001d}\u0001\u00b8\u00bb6D\u00f07\u00b1\u008c\u00b0\u00d0F\u009a\u00935\u00dc2\u00ae\u008d\u0087\u00bf\fs)\u00be\u0006\u00fa9\u00eb\u00c1\u0082g\u00d7\u0081\u00e4\u00ca\u0003\u00c5(\u00e8\u0013\u0010\u00b3\u008c\u00c2\u00a4\u009e\u0017\u00038\u00d2\u00fc/F\u00b9\u0006\u0081J\u0098g\fUEji\u00f0\u00d6_$Z\u00e1\u00cd[\u00c9\u009e'\u00a7\u00ced]TTg\u0088\u00f9\u00d1[5\u0007*\u00b8\u001c\u0089\u0007\u00f4\u00bf\u009ds\u00dbe\t=\u00f2U\u0095\u00e8\u00d4".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block21;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00bfJ\u00abr\u00e2\u0082\u00c6n(\u00e5\b\u00d46BE\u00ae";
                    var5_16 = "\u00bfJ\u00abr\u00e2\u0082\u00c6n(\u00e5\b\u00d46BE\u00ae".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block21;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block22;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder98.b = var6_13;
        EnumHolder98.d = new Integer[93];
        EnumHolder98.AM = new EnumHolder98(var11_4[19], 0);
        EnumHolder98.AR = new EnumHolder98(var11_4[21], 1);
        EnumHolder98.EU = new EnumHolder98(var11_4[50], WatermarkWidget);
        EnumHolder98.BN = new EnumHolder98(var11_4[45], 3);
        EnumHolder98.BG = new EnumHolder98(var11_4[18], 4);
        EnumHolder98.CA = new EnumHolder98(var11_4[9], 5);
        142771190165819681L ^ var20;
        EnumHolder98.CHR = new EnumHolder98(var11_4[28], 6);
        2849130252433979839L ^ var20;
        EnumHolder98.HR = new EnumHolder98(var11_4[20], 7);
        617578613534181879L ^ var20;
        EnumHolder98.CS = new EnumHolder98(var11_4[17], 8);
        4904986475601313993L ^ var20;
        EnumHolder98.DA = new EnumHolder98(var11_4[30], 9);
        6433597132201489882L ^ var20;
        EnumHolder98.NL = new EnumHolder98(var11_4[46], 10);
        1339141197936779313L ^ var20;
        EnumHolder98.EN = new EnumHolder98(var11_4[5], 11);
        9142523213076516730L ^ var20;
        EnumHolder98.ET = new EnumHolder98(var11_4[WatermarkWidget], 12);
        3978154076617574767L ^ var20;
        EnumHolder98.FIL = new EnumHolder98(var11_4[35], 13);
        1812238815587895220L ^ var20;
        EnumHolder98.FI = new EnumHolder98(var11_4[13], 14);
        5581148612786340534L ^ var20;
        EnumHolder98.FR = new EnumHolder98(var11_4[47], 15);
        7864404273889651263L ^ var20;
        EnumHolder98.DE = new EnumHolder98(var11_4[42], 16);
        1054943985762583178L ^ var20;
        EnumHolder98.EL = new EnumHolder98(var11_4[10], 17);
        8375416088870926311L ^ var20;
        EnumHolder98.GU = new EnumHolder98(var11_4[7], 18);
        5190326265707709981L ^ var20;
        EnumHolder98.IW = new EnumHolder98(var11_4[12], 19);
        9091872431744154105L ^ var20;
        EnumHolder98.HI = new EnumHolder98(var11_4[31], 20);
        4424990748560257034L ^ var20;
        EnumHolder98.HU = new EnumHolder98(var11_4[27], 21);
        3119890994326426517L ^ var20;
        EnumHolder98.IS = new EnumHolder98(var11_4[24], 22);
        2653891809801116080L ^ var20;
        EnumHolder98.ID = new EnumHolder98(var11_4[36], 23);
        4786858286597240752L ^ var20;
        EnumHolder98.IT = new EnumHolder98(var11_4[38], 24);
        7428093750180841926L ^ var20;
        EnumHolder98.JA = new EnumHolder98(var11_4[33], 25);
        3462066415172716619L ^ var20;
        EnumHolder98.KN = new EnumHolder98(var11_4[0], 26);
        6479648099811945162L ^ var20;
        EnumHolder98.KO = new EnumHolder98(var11_4[37], 27);
        3259585769550587911L ^ var20;
        EnumHolder98.LV = new EnumHolder98(var11_4[51], 28);
        4608553256883851497L ^ var20;
        EnumHolder98.LT = new EnumHolder98(var11_4[3], 29);
        6130042040647673625L ^ var20;
        EnumHolder98.MS = new EnumHolder98(var11_4[34], 30);
        8474157191762833908L ^ var20;
        EnumHolder98.ML = new EnumHolder98(var11_4[11], 31);
        1818206542655423574L ^ var20;
        EnumHolder98.MR = new EnumHolder98(var11_4[26], 32);
        6913519741288296562L ^ var20;
        EnumHolder98.NO = new EnumHolder98(var11_4[39], 33);
        368652916351871650L ^ var20;
        EnumHolder98.PL = new EnumHolder98(var11_4[1], 34);
        9133286842912711563L ^ var20;
        EnumHolder98.RO = new EnumHolder98(var11_4[48], 35);
        7069175283079863868L ^ var20;
        EnumHolder98.RU = new EnumHolder98(var11_4[23], 36);
        3305734147907513040L ^ var20;
        EnumHolder98.SR = new EnumHolder98(var11_4[8], 37);
        4443052162572828042L ^ var20;
        EnumHolder98.SK = new EnumHolder98(var11_4[6], 38);
        4772317489731039705L ^ var20;
        EnumHolder98.SL = new EnumHolder98(var11_4[25], 39);
        1306435322474934277L ^ var20;
        EnumHolder98.ES = new EnumHolder98(var11_4[49], 40);
        5621646326405606366L ^ var20;
        EnumHolder98.SW = new EnumHolder98(var11_4[43], 41);
        7431033529358023780L ^ var20;
        EnumHolder98.SV = new EnumHolder98(var11_4[41], 42);
        6559749184390949732L ^ var20;
        EnumHolder98.TA = new EnumHolder98(var11_4[15], 43);
        7212473438990956104L ^ var20;
        EnumHolder98.TE = new EnumHolder98(var11_4[32], 44);
        3339409644199358053L ^ var20;
        EnumHolder98.TH = new EnumHolder98(var11_4[4], 45);
        1893856169927451159L ^ var20;
        EnumHolder98.TR = new EnumHolder98(var11_4[16], 46);
        3028702981435700268L ^ var20;
        EnumHolder98.UR = new EnumHolder98(var11_4[44], 47);
        5932119485407764504L ^ var20;
        EnumHolder98.UK = new EnumHolder98(var11_4[14], 48);
        177414253846158047L ^ var20;
        EnumHolder98.VI = new EnumHolder98(var11_4[40], 49);
        886427799531570017L ^ var20;
        EnumHolder98.CY = new EnumHolder98(var11_4[29], 50);
        1804576213733112214L ^ var20;
        EnumHolder98.CN = new EnumHolder98(var11_4[22], 51);
        EnumHolder98.T = EnumHolder98.v(var22Fixall);
        EnumHolder98.c = EnumEntriesKt.enumEntries((Enum[])EnumHolder98.T);
    }

    public static void S(String[] stringArray) {
        D = stringArray;
    }

    public static String[] E() {
        return D;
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1A05;
        if (d[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EnumHolder98", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder98.d[n11] = n12;
        }
        return d[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder98.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EnumHolder98" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder98.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

