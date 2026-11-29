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
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SearchInvResult;
import su.catlean.Mc;

public final class InfiniteElytra
extends ModuleBase {
    @NotNull
    public static final InfiniteElytra g;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map k;

    private InfiniteElytra(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1DE2AE394E61L;
        long cfr_ignored_0 = 0x54FE497574204CB3L ^ l10;
        super(l11, "infinite-elytra", CategoryRegistry.E(), null, 4, null);
    }

    @Flow(priority=-10)
    private final void W(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        String string;
        long l10;
        long l11;
        int n11;
        int n12;
        int n13;
        long l12;
        long l13;
        block7: {
            block8: {
                long l14 = l13 = b ^ 0x1B90B671F466L;
                long l15 = l14 ^ 0x1FDF22A4ABE9L;
                l12 = l14 ^ 0x20FB3D4B132DL;
                long l16 = l14 ^ 0x18A187B5A535L;
                n13 = (int)(l16 >>> 32);
                n12 = (int)(l16 << 32 >>> 48);
                n11 = (int)(l16 << 48 >>> 48);
                l11 = l14 ^ 0x6B7AE913B9CDL;
                l10 = l14 ^ 0x379EC694A332L;
                string = "[Lsu.catlean.ModuleBase;@6d7865d6";
                try {
                    n10 = Mc.f(l15).isGliding();
                    if (string == null) break block7;
                    if (n10 != 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            n10 = MovementEngine.v.e();
        }
        long cfr_ignored_0 = 0x5B9521BC493453C6L ^ l13;
        if (n10 >= 18) {
            block9: {
                SearchInvResult s12;
                block10: {
                    long cfr_ignoredFixall = 0x7A3447E5E797E920L ^ l13;
                    Item[] itemArray = new Item[6];
                    long cfr_ignored_2 = 0x2CFACBBAC35A247FL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.NETHERITE_CHESTPLATE, "NETHERITE_CHESTPLATE");
                    long cfr_ignored_3 = 0x38C3E2F75C2BEA1BL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.DIAMOND_CHESTPLATE, "DIAMOND_CHESTPLATE");
                    long cfr_ignored_4 = 0x1E5FFDEA54C15B37L ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.IRON_CHESTPLATE, "IRON_CHESTPLATE");
                    long cfr_ignored_5 = 0x7DC3F4C80BFAD5CBL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.GOLDEN_CHESTPLATE, "GOLDEN_CHESTPLATE");
                    long cfr_ignored_6 = 0x1070F0214087E136L ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.LEATHER_CHESTPLATE, "LEATHER_CHESTPLATE");
                    long cfr_ignored_7 = 0x4F54A8CC0F1082B9L ^ l13;
                    Intrinsics.checkNotNullExpressionValue(Items.CHAINMAIL_CHESTPLATE, "CHAINMAIL_CHESTPLATE");
                    s12 = ItemUtil.I.b(itemArray, l12);
                    try {
                        try {
                            if (string == null) break block9;
                            if (s12.y()) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_8 = 0x1536B3D6CF48BD2BL ^ l13;
                        this.K(n13, (char)n12, (short)n11, "no-armor-hotbar");
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                ItemUtil.I(ItemUtil.I, s12.I(), 0, WatermarkWidget, l11, null);
                long cfr_ignored_9 = 0x7A3447E5E797E920L ^ l13;
                LambdaFn01.K(LambdaFn01.V, 0, (byte)0, false, () -> InfiniteElytra.p(s12), 6, l10, null);
            }
            MovementEngine.v.Z(0);
        }
    }

    @Flow
    private final void o(ReceivePacket receivePacket) {
        block9: {
            ReceivePacket receivePacket2;
            block10: {
                boolean bl2;
                block8: {
                    long l10 = b ^ 0x4B4F2C6598FBL;
                    String string = "[Lsu.catlean.ModuleBase;@6d7865d6";
                    try {
                        try {
                            try {
                                bl2 = receivePacket.getPacket() instanceof PlaySoundS2CPacket;
                                if (string == null) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            receivePacket2 = receivePacket;
                            if (string == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = Intrinsics.areEqual(((PlaySoundS2CPacket)receivePacket2.getPacket()).getSound().value(), SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (!bl2) break block9;
                receivePacket2 = receivePacket;
            }
            receivePacket2.cancel();
        }
    }

    private static final void e() {
        long l10;
        long l11 = l10 = b ^ 0x7F444F7D21A9L;
        long l12 = l11 ^ 0x7B0BDBA87E26L;
        long l13 = l11 ^ 0x73C1E0515FB8L;
        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l12), ClientCommandC2SPacket.Mode.START_FALL_FLYING), l13);
        Mc.f(l12).startGliding();
    }

    private static final void p(SearchInvResult s12) {
        block4: {
            SearchInvResult s13;
            long l10;
            long l11;
            long l12;
            block5: {
                long l13 = l12 = b ^ 0x4C45E7624080L;
                long l14 = l13 ^ 0x772E6C58A7CBL;
                long l15 = l13 ^ 0x4F74D6A611D3L;
                int n10 = (int)(l15 >>> 32);
                int n11 = (int)(l15 << 32 >>> 48);
                int n12 = (int)(l15 << 48 >>> 48);
                l11 = l13 ^ 0x3CAFB8000D2BL;
                l10 = l13 ^ 0x604B978717D4L;
                Item[] itemArray = new Item[1];
                long cfr_ignored_0 = 0x1C93B00BB8E531AEL ^ l12;
                Intrinsics.checkNotNullExpressionValue(Items.ELYTRA, "ELYTRA");
                s13 = ItemUtil.I.b(itemArray, l14);
                String string = "[Lsu.catlean.ModuleBase;@6d7865d6";
                try {
                    try {
                        if (string == null) break block4;
                        if (s12.y()) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignoredFixall = 0xAD0CBBA78081F50L ^ l12;
                    g.K(n10, (char)n11, (short)n12, "no-elytra-hotbar");
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ItemUtil.I(ItemUtil.I, s13.I(), 0, WatermarkWidget, l11, null);
            long cfr_ignored_2 = 0x3BE8DEA5BA358779L ^ l12;
            LambdaFn01.K(LambdaFn01.V, 1, (byte)0, false, InfiniteElytra::e, 6, l10, null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        InfiniteElytra.b = KeyCombiner.a(1176736265753837295L, 1998333926718482918L, MethodHandles.lookup().lookupClass()).a(229096773784208L);
                        var20 = InfiniteElytra.b ^ 118444345460375L;
                        var22Fixall = var20 ^ 35753439875978L;
                        InfiniteElytra.e = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[10];
                        var16_5 = 0;
                        var15_6 = "\u0095\u0007\u00fa>\u0000\u0099\u0015\u00a9l\u008c\u0092c\u00af\u00d0\u00950>\u00bf\u00e50U#\u00c3\u0093\u00cbzzq\u000fyl(\u00ae,\u0006}\u008f\u00da\u0094\u00a4(\u00d0\u0006\u00e9e\u00e2\u00ad\u00d2\u00a3\u00ac\u009d\n\u00cf\u00c0*\u00a3\u00a6Yc\u0003\u00efQ\u00ecw\u00ec\u0094:W\u00845\u0084V\u00ce\u00cf\u001e\u00d2\u00dbm\u0013\u0097\u00fc(H=\u00bb8\u00bc\u0017\u00e2.r\u00d19!\n\u009a\u008d(b\u00a3\u00df\u00ecv\u0001\bI\"[\u00179\u00a9P\u0014\u00b9\u008d\u0007\u00c8\u00e1\u000b2k\u00dd(\u00d3Y\u0019\u00d7<\u0019yE\u0082\u00d8\u00c3x\u00ef\u00d0\u0092\u0017\"\u00e8-\u00ca\u00afm4\u00a0\u008a'\u00c1\u00b3#\u00aa*;\u00ab\u00d8ftgd\u0082a(vY-\u0010\u00d1\u00f8\u00ef\u00e5\u0097\u009eMkD\u00f2\u00b9o(m\u0010n\u00fbQ\u00bb\u00bf!\u00d9~G|\u00bc\u00d06^\u009dK\u00a9N\u0011\u00d2\u00a9\u0010O\u00b1\u00c9\u0004\u00fc\t\u0005\u0006u.\u00cc\u00cf\u0080\u00f4Q.(\u001e`\t\u00a2p\f\u00c4\u00b6\n\u000es\u0096\u00b2\u00a4\u0003q&[>\u00a4\"\u009d7f\u00d0\u009c\u009fM\u00a3\u00fc\tK\u00e6q\u00eaT\u0085\u00dc \u0004\u0018*8\u00bd\u0000%\u00f1\u00db\u00a7\u00b4\n\u008efr\u008d\u00adg\f\u0017G\u00de\u0010:\u00ec\u00f9";
                        var17_7 = "\u0095\u0007\u00fa>\u0000\u0099\u0015\u00a9l\u008c\u0092c\u00af\u00d0\u00950>\u00bf\u00e50U#\u00c3\u0093\u00cbzzq\u000fyl(\u00ae,\u0006}\u008f\u00da\u0094\u00a4(\u00d0\u0006\u00e9e\u00e2\u00ad\u00d2\u00a3\u00ac\u009d\n\u00cf\u00c0*\u00a3\u00a6Yc\u0003\u00efQ\u00ecw\u00ec\u0094:W\u00845\u0084V\u00ce\u00cf\u001e\u00d2\u00dbm\u0013\u0097\u00fc(H=\u00bb8\u00bc\u0017\u00e2.r\u00d19!\n\u009a\u008d(b\u00a3\u00df\u00ecv\u0001\bI\"[\u00179\u00a9P\u0014\u00b9\u008d\u0007\u00c8\u00e1\u000b2k\u00dd(\u00d3Y\u0019\u00d7<\u0019yE\u0082\u00d8\u00c3x\u00ef\u00d0\u0092\u0017\"\u00e8-\u00ca\u00afm4\u00a0\u008a'\u00c1\u00b3#\u00aa*;\u00ab\u00d8ftgd\u0082a(vY-\u0010\u00d1\u00f8\u00ef\u00e5\u0097\u009eMkD\u00f2\u00b9o(m\u0010n\u00fbQ\u00bb\u00bf!\u00d9~G|\u00bc\u00d06^\u009dK\u00a9N\u0011\u00d2\u00a9\u0010O\u00b1\u00c9\u0004\u00fc\t\u0005\u0006u.\u00cc\u00cf\u0080\u00f4Q.(\u001e`\t\u00a2p\f\u00c4\u00b6\n\u000es\u0096\u00b2\u00a4\u0003q&[>\u00a4\"\u009d7f\u00d0\u009c\u009fM\u00a3\u00fc\tK\u00e6q\u00eaT\u0085\u00dc \u0004\u0018*8\u00bd\u0000%\u00f1\u00db\u00a7\u00b4\n\u008efr\u008d\u00adg\f\u0017G\u00de\u0010:\u00ec\u00f9".length();
                        var14_8 = 40;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = InfiniteElytra.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u0092\u0083\u00dd\u00e9\u00f9\u00ea~X\u00bd\u00cdN\u0097\u00cc\u00b6I?\u00a4D\u001f\u00cd\u00daA\u0018\u00dc \u0012\u00e3\u0082\u00f6\u00ac*#zc\u00fa\u0018W\\\u001d)\u00da\u00cdV MI\u0001\u00f9\r\u00a0\u0087I\u0015\u0090\u00ee5\u00c9";
                            var17_7 = "\u0092\u0083\u00dd\u00e9\u00f9\u00ea~X\u00bd\u00cdN\u0097\u00cc\u00b6I?\u00a4D\u001f\u00cd\u00daA\u0018\u00dc \u0012\u00e3\u0082\u00f6\u00ac*#zc\u00fa\u0018W\\\u001d)\u00da\u00cdV MI\u0001\u00f9\r\u00a0\u0087I\u0015\u0090\u00ee5\u00c9".length();
                            var14_8 = 24;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = InfiniteElytra.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                InfiniteElytra.c = var18_4;
                InfiniteElytra.d = new String[10];
                InfiniteElytra.k = new HashMap<K, V>(13);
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
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = ";\u00eb?G\u00ddv\u00b4\u00b6x<]\u00a9\u00c8.\u0083\u00e9\u001f\u00af\u00e8\u009e\u000b\u00f8H]";
                var5_16 = ";\u00eb?G\u00ddv\u00b4\u00b6x<]\u00a9\u00c8.\u0083\u00e9\u001f\u00af\u00e8\u009e\u000b\u00f8H]".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        InfiniteElytra.f = var6_13;
        InfiniteElytra.i = new Integer[3];
        InfiniteElytra.g = new InfiniteElytra(var22Fixall);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2497;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/InfiniteElytra", exception);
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
            InfiniteElytra.d[n11] = InfiniteElytra.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InfiniteElytra.a(n10, l10);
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
            throw new RuntimeException("su/catlean/InfiniteElytra" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x45A4;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/InfiniteElytra", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InfiniteElytra.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InfiniteElytra.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/InfiniteElytra" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InfiniteElytra.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(InfiniteElytra.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

