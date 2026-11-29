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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ItemUtil02 {
    @NotNull
    public static final ItemUtil02 P;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ItemUtil02() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final ItemStack Z(long a, int RotationUtil) {
        a = ItemUtil02.a ^ a;
        var5_3 = null;
        var6_4 = null;
        var4_5 = ReflectionInterop.a("A", (long)-8947804816488209914L, (long)a);
        try {
            EnumHolder135 = RotationUtil;
            if (var4_5 != null) {
            }
            ** GOTO lbl17
        }
        catch (NumberFormatException Proxy) {
            throw new NumberFormatException();
        }
        {
            ** switch (EnumHolder135)
        }
lbl-1000:
        // 1 sources

        {
            case -3407872: {
                EnumHolder135 = WatermarkWidget;
lbl17:
                // WatermarkWidget sources

                var8_6 = new StatusEffectInstance[EnumHolder135];
                var8_6[0] = new StatusEffectInstance(StatusEffects.RESISTANCE, (int)ItemUtil02.b("u", (int)30546, (long)(9002034918728419262L ^ a)), 0);
                var8_6[1] = new StatusEffectInstance(StatusEffects.STRENGTH, (int)ItemUtil02.b("u", (int)30272, (long)(808786170391119533L ^ a)), 3);
                var5_3 = CollectionsKt.listOf(var8_6);
                ShaderManager = Text.literal((String)ItemUtil02.a("y", (int)10481, (long)(6337516343353839294L ^ a)));
                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)ItemUtil02.a("y", (int)8567, (long)(3527656042759718714L ^ a)));
                var6_4 = (Text)ShaderManager;
                break;
            }
lbl25:
            // 1 sources

            case -16711681: {
                var8_7 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.JUMP_BOOST, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), 0), new StatusEffectInstance(StatusEffects.SPEED, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), WatermarkWidget)};
                var5_3 = CollectionsKt.listOf(var8_7);
                Internal36 = Text.literal((String)ItemUtil02.a("y", (int)31395, (long)(8313797986548538599L ^ a)));
                Intrinsics.checkNotNullExpressionValue(Internal36, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)Internal36;
                break;
            }
lbl32:
            // 1 sources

            case -65281: {
                var8_8 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.HEALTH_BOOST, (int)ItemUtil02.b("u", (int)24926, (long)(3828988396818682295L ^ a)), WatermarkWidget), new StatusEffectInstance(StatusEffects.REGENERATION, (int)ItemUtil02.b("u", (int)25642, (long)(308237255845696713L ^ a)), WatermarkWidget)};
                var5_3 = CollectionsKt.listOf(var8_8);
                ReflectionUtil156 = Text.literal((String)ItemUtil02.a("y", (int)27114, (long)(8053229576426213288L ^ a)));
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)ReflectionUtil156;
                break;
            }
lbl39:
            // 1 sources

            case -256: {
                var8_9 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, (int)ItemUtil02.b("u", (int)19618, (long)(4845333625572719693L ^ a)), 0), new StatusEffectInstance(StatusEffects.HASTE, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), 0), new StatusEffectInstance(StatusEffects.INVISIBILITY, (int)ItemUtil02.b("u", (int)25124, (long)(3733373588570297028L ^ a)), 0), new StatusEffectInstance(StatusEffects.SPEED, (int)ItemUtil02.b("u", (int)25124, (long)(3733373588570297028L ^ a)), WatermarkWidget), new StatusEffectInstance(StatusEffects.STRENGTH, (int)ItemUtil02.b("u", (int)26162, (long)(1277341213815789274L ^ a)), WatermarkWidget)};
                var5_3 = CollectionsKt.listOf(var8_9);
                EnumHolder136 = Text.literal((String)ItemUtil02.a("y", (int)29945, (long)(6554608001995756218L ^ a)));
                Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)EnumHolder136;
                break;
            }
lbl46:
            // 1 sources

            case -16711936: {
                var8_10 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.HEALTH_BOOST, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), 1), new StatusEffectInstance(StatusEffects.INVISIBILITY, (int)ItemUtil02.b("u", (int)25124, (long)(3733373588570297028L ^ a)), 0), new StatusEffectInstance(StatusEffects.REGENERATION, (int)ItemUtil02.b("u", (int)20283, (long)(1998490573060636633L ^ a)), 1), new StatusEffectInstance(StatusEffects.RESISTANCE, (int)ItemUtil02.b("u", (int)10646, (long)(8268648814295095654L ^ a)), 0)};
                var5_3 = CollectionsKt.listOf(var8_10);
                EnumHolder137 = Text.literal((String)ItemUtil02.a("y", (int)23888, (long)(7341820838034766613L ^ a)));
                Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)EnumHolder137;
                break;
            }
lbl53:
            // 1 sources

            case -39424: {
                var8_11 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.BLINDNESS, (int)ItemUtil02.b("u", (int)12894, (long)(2748576110370423482L ^ a)), 0), new StatusEffectInstance(StatusEffects.GLOWING, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), 0), new StatusEffectInstance(StatusEffects.HUNGER, (int)ItemUtil02.b("u", (int)1109, (long)(3814662626412967102L ^ a)), (int)ItemUtil02.b("u", (int)9950, (long)(4999578421271139887L ^ a))), new StatusEffectInstance(StatusEffects.SLOWNESS, (int)ItemUtil02.b("u", (int)28842, (long)(8643188216223907917L ^ a)), WatermarkWidget), new StatusEffectInstance(StatusEffects.WITHER, (int)ItemUtil02.b("u", (int)17979, (long)(4681798737457542878L ^ a)), 4)};
                var5_3 = CollectionsKt.listOf(var8_11);
                ReflectionUtil157 = Text.literal((String)ItemUtil02.a("y", (int)19831, (long)(2556872450314070839L ^ a)));
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)ReflectionUtil157;
                break;
            }
lbl60:
            // 1 sources

            case -6684877: {
                var8_12 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.POISON, (int)ItemUtil02.b("u", (int)14670, (long)(5215968999850281380L ^ a)), 1), new StatusEffectInstance(StatusEffects.SLOWNESS, (int)ItemUtil02.b("u", (int)1109, (long)(3814662626412967102L ^ a)), 3), new StatusEffectInstance(StatusEffects.WEAKNESS, (int)ItemUtil02.b("u", (int)1109, (long)(3814662626412967102L ^ a)), WatermarkWidget), new StatusEffectInstance(StatusEffects.WITHER, (int)ItemUtil02.b("u", (int)27467, (long)(4033943104583556013L ^ a)), 4)};
                var5_3 = CollectionsKt.listOf(var8_12);
                RenderUtil08 = Text.literal((String)ItemUtil02.a("y", (int)24359, (long)(2778325851505293675L ^ a)));
                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)RenderUtil08;
                break;
            }
lbl67:
            // 1 sources

            case -1: {
                var8_13 = new StatusEffectInstance[]{new StatusEffectInstance(StatusEffects.BLINDNESS, (int)ItemUtil02.b("u", (int)19901, (long)(601853155212557660L ^ a)), 0), new StatusEffectInstance(StatusEffects.GLOWING, (int)ItemUtil02.b("u", (int)438, (long)(1654806887679668568L ^ a)), 0)};
                var5_3 = CollectionsKt.listOf(var8_13);
                ItemUtil10 = Text.literal((String)ItemUtil02.a("y", (int)1363, (long)(675116234902250260L ^ a)));
                Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)ItemUtil02.a("y", (int)28130, (long)(4609349489658776483L ^ a)));
                var6_4 = (Text)ItemUtil10;
                break;
            }
lbl74:
            // 1 sources

            default: {
                var8_14 = new ItemStack((ItemConvertible)Items.SPLASH_POTION);
                var8_14.set(DataComponentTypes.CUSTOM_NAME, (Object)Text.literal((String)ItemUtil02.a("y", (int)9361, (long)(2283009720398774999L ^ a))));
                return var8_14;
            }
        }
        var7_15 = new ItemStack((ItemConvertible)Items.SPLASH_POTION);
        var7_15.set(DataComponentTypes.POTION_CONTENTS, (Object)new PotionContentsComponent(Optional.empty(), Optional.empty(), var5_3, Optional.empty()));
        var7_15.set(DataComponentTypes.CUSTOM_NAME, (Object)var6_4);
        return var7_15;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemUtil02.a = KeyCombiner.a(6406519312198232674L, 6599618800250864707L, MethodHandles.lookup().lookupClass()).a(12801108937197L);
                        ItemUtil02.d = new HashMap<K, V>(13);
                        var11 = ItemUtil02.a ^ 117661600917897L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[11];
                        var18_4 = 0;
                        var17_5 = "\u00de\u0099\u0003)\u00d49\u0084;+\u00ed\u009e\u0099\u0017K\u00bb\u00bb\u00b3\u00b3,\u00bb\u00fe\u00910;\u009b1\u00f6\u00a3,\u00de\u00f7\u00bb\u00fd\u000f\u00ebzjJ4+H\u00f2\u00d9\u0095\u00f1\u001e#\u00e7}\u0096u\u00fd$\u00c3\u00c4\u00e2\u0095\u0098\u00b9\u00bd\u00df\u00daXY'0\u00a7s)\u00bcd\u0014\u0091\u00b1777\u0000\u00b9\u00ceHh\u0085N\u0016\u00f2\u008d\u00cc\u00dc\u00e8\u00f8t\u00b1\u00a3\u00ba\u00c0\u0016mO\u00ad\u00b5\u00ff\u00b3\u0093\u00dcY\u00bf\u00b7p!\u000b\u00c7\u0082A\u00a5t8\u009f\u00d3.)\u00fbs\u008b\u008a2\u00c5Q\u00ae\u0004B\u0098K\u0019\\\u0085\u00b4`l\u00f7xeOCC{\u00e0\u008cs\b\u001a/O@R\u008e_\u0086p-\u00f8\u001b\u00e1%\u00c9@Ae\u00e5\u00c3\"\u0093\u0006\u00b2\u00ef\u00e4\u00f3s\u009e|\u00a4I\u001bY\u00eb\u0014\u00fa\u0017\u00e7\u0087R\u00b2kx\u00d3\u00e9\u00af\u00db,\u00fc\u0091\u0087\u00ccR5\u00dd\u0097\u000f\u0080\u00c8\u00b2F[\u00ba\u00bf}\u00df\u001e@Hr\u00eeIp\u00b2\u00cf+)j\u00a4)\u009a^\u0082\u009c\u00adBo7\b\u00b4\u00d5F|\u008d\u00e1\u00f8\u008er\u00b9#\u00e5\u00ee\u00b2\u0001\u0096E&J\u0086\u007f\u009c\u00f8\u00c5=R*\u00e4M\u00cd\u009fwX7\u0012\u00d5\u00abaDv`(\u00d8 .h\u00e7\u00a3a\u0007\u0097\u0011\u00b8\u009cb\u00f3\u00c2L\u0005\u00ee|\u00fcy?\u00a4o\u0000@n\u00c21\u00e8dK \u008dX\u00957\t\u0080\u00c5\u009c\"A\u00aa\u00cd\u001d\u00f1I\u001dC\u00c8\u00a0\u00d8[\u0081\u00ae\u0006j\u0099%\u007f\u008aO\u00a5\u00b3\u00d9\u0098\u00e7\u0007\u0019\u00a2V\u00ce\u00d1\u00b8c\u00d5\u0095\u00a3U\u00ae5H\\\u00a1\u00eb\u001d}\u000fL\u0093_Xqo\u00ef+\u00e8\u001c\u000e\u00b4\u00edA\u0081}\u0092P\u00a8\u0084\u00c8?r\u00f6k9\u00dbo\u009a\u00cb %\u009d\u00d1H\u00c3\u00c1O.\u007f\u00f1\u0088NcLfW\u001c\u00ef\u00b0\u00cf\u00fc\u00c9\u00f9\u00bc9<\u00c2\u00d5\u0096\u00beM\u009a\u00d0*\u008e\u001fK\u00ec\u0011mI]d9\u00d0\u0013\u0011B\u00f5[\u009a1\u00bd\u00da\u00c5\u0002\u0013J\u00b7\f\u00fa\u0002\u0014\b\u0094?B\u009a\u00be\u00e2!\u00c7\u0092\u00afN\u00c0Poo\u00bd~\u00d2z\"\u00f2s\u0099\u0004\u00e2LY}Y\u009e\u0082~\u00c0Z?\u00ebV\u00ef.\u00c5\u009f04x\u0011\u00e3\u00e0\u009a\"\u0080g\u00e8B\u0000:\u008acA\u0002\u00c9\u00fc\u00cf\u00ecf=F9\u0017\u00c7\u0094G\fg=\u00a9\u00b7\u00f2\u00e4V\u00b7\u0006\u00a1mx\u00be\u0082\u00ef\u00b2*\u00dd,\u00e5J \u00cbK\r\u00d2\u00ac\u00e1\u0002\u00b5_\u00c9C\u00ed\u00a4!\u00fa\u00ac\u000f\u0018\u00efSMd\u00c7k\u00e0\u00c0+\u0093\u00bc\u008c'\u00c9";
                        var19_6 = "\u00de\u0099\u0003)\u00d49\u0084;+\u00ed\u009e\u0099\u0017K\u00bb\u00bb\u00b3\u00b3,\u00bb\u00fe\u00910;\u009b1\u00f6\u00a3,\u00de\u00f7\u00bb\u00fd\u000f\u00ebzjJ4+H\u00f2\u00d9\u0095\u00f1\u001e#\u00e7}\u0096u\u00fd$\u00c3\u00c4\u00e2\u0095\u0098\u00b9\u00bd\u00df\u00daXY'0\u00a7s)\u00bcd\u0014\u0091\u00b1777\u0000\u00b9\u00ceHh\u0085N\u0016\u00f2\u008d\u00cc\u00dc\u00e8\u00f8t\u00b1\u00a3\u00ba\u00c0\u0016mO\u00ad\u00b5\u00ff\u00b3\u0093\u00dcY\u00bf\u00b7p!\u000b\u00c7\u0082A\u00a5t8\u009f\u00d3.)\u00fbs\u008b\u008a2\u00c5Q\u00ae\u0004B\u0098K\u0019\\\u0085\u00b4`l\u00f7xeOCC{\u00e0\u008cs\b\u001a/O@R\u008e_\u0086p-\u00f8\u001b\u00e1%\u00c9@Ae\u00e5\u00c3\"\u0093\u0006\u00b2\u00ef\u00e4\u00f3s\u009e|\u00a4I\u001bY\u00eb\u0014\u00fa\u0017\u00e7\u0087R\u00b2kx\u00d3\u00e9\u00af\u00db,\u00fc\u0091\u0087\u00ccR5\u00dd\u0097\u000f\u0080\u00c8\u00b2F[\u00ba\u00bf}\u00df\u001e@Hr\u00eeIp\u00b2\u00cf+)j\u00a4)\u009a^\u0082\u009c\u00adBo7\b\u00b4\u00d5F|\u008d\u00e1\u00f8\u008er\u00b9#\u00e5\u00ee\u00b2\u0001\u0096E&J\u0086\u007f\u009c\u00f8\u00c5=R*\u00e4M\u00cd\u009fwX7\u0012\u00d5\u00abaDv`(\u00d8 .h\u00e7\u00a3a\u0007\u0097\u0011\u00b8\u009cb\u00f3\u00c2L\u0005\u00ee|\u00fcy?\u00a4o\u0000@n\u00c21\u00e8dK \u008dX\u00957\t\u0080\u00c5\u009c\"A\u00aa\u00cd\u001d\u00f1I\u001dC\u00c8\u00a0\u00d8[\u0081\u00ae\u0006j\u0099%\u007f\u008aO\u00a5\u00b3\u00d9\u0098\u00e7\u0007\u0019\u00a2V\u00ce\u00d1\u00b8c\u00d5\u0095\u00a3U\u00ae5H\\\u00a1\u00eb\u001d}\u000fL\u0093_Xqo\u00ef+\u00e8\u001c\u000e\u00b4\u00edA\u0081}\u0092P\u00a8\u0084\u00c8?r\u00f6k9\u00dbo\u009a\u00cb %\u009d\u00d1H\u00c3\u00c1O.\u007f\u00f1\u0088NcLfW\u001c\u00ef\u00b0\u00cf\u00fc\u00c9\u00f9\u00bc9<\u00c2\u00d5\u0096\u00beM\u009a\u00d0*\u008e\u001fK\u00ec\u0011mI]d9\u00d0\u0013\u0011B\u00f5[\u009a1\u00bd\u00da\u00c5\u0002\u0013J\u00b7\f\u00fa\u0002\u0014\b\u0094?B\u009a\u00be\u00e2!\u00c7\u0092\u00afN\u00c0Poo\u00bd~\u00d2z\"\u00f2s\u0099\u0004\u00e2LY}Y\u009e\u0082~\u00c0Z?\u00ebV\u00ef.\u00c5\u009f04x\u0011\u00e3\u00e0\u009a\"\u0080g\u00e8B\u0000:\u008acA\u0002\u00c9\u00fc\u00cf\u00ecf=F9\u0017\u00c7\u0094G\fg=\u00a9\u00b7\u00f2\u00e4V\u00b7\u0006\u00a1mx\u00be\u0082\u00ef\u00b2*\u00dd,\u00e5J \u00cbK\r\u00d2\u00ac\u00e1\u0002\u00b5_\u00c9C\u00ed\u00a4!\u00fa\u00ac\u000f\u0018\u00efSMd\u00c7k\u00e0\u00c0+\u0093\u00bc\u008c'\u00c9".length();
                        var16_7 = 80;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ItemUtil02.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00f4\u00f0\u0005sr\u00e9\u00d1>?Bu\u00cdK\u00bf\u00f0\u0007!\u00c3\u009fp\u00f3\\\u0016\u000e\u00c5\u00f1!\u00ef\u0013\u008dB\u00939\u00f9\u00cas\u00cb)\u00c5^_\u00c6`\u00ac%\u00d6\u008ei\u00e6\u0092\u00f4G\\'\u00ba\u0083o\u0010\u00cf\u00cbm\u0096\u00dc\u0083\u00f6\u00e0\u0098\u00ecU\u00a38\u0095\u0012t\u0086IZX2\u00ab\u00c0\u00d4\u00c2\u00be\u00f2I\u00d9SX\u00a8\t<:J\u0090\u00cc\u00b4\u00f8F\u0087\u0002\u0097\u00bd\u00b6\u007f\u00aa\u00e1\u00aaoj\u00c7\u00edHr\u00ed\u00d3Q\u00c3\u00a7\u000f\u00b3,\u00b4\u00ce\u00e4\u009b\u00b8C7\u0090J\u009f\u00ecd\u0087\u00b4\u009e\u00ae\u00b6*\u001aX\u00c3\u00c7E\u009c\u00a8YCb\u000eD\u00c5^\u00fd\u00c3\u00c5j\u0092\u00a4\u00f3>\u00c1\u0098\u008c\u00e8\u0003\u00be-\u00b3DLA\u00af\u009b\u00ac\u008f";
                            var19_6 = "\u00f4\u00f0\u0005sr\u00e9\u00d1>?Bu\u00cdK\u00bf\u00f0\u0007!\u00c3\u009fp\u00f3\\\u0016\u000e\u00c5\u00f1!\u00ef\u0013\u008dB\u00939\u00f9\u00cas\u00cb)\u00c5^_\u00c6`\u00ac%\u00d6\u008ei\u00e6\u0092\u00f4G\\'\u00ba\u0083o\u0010\u00cf\u00cbm\u0096\u00dc\u0083\u00f6\u00e0\u0098\u00ecU\u00a38\u0095\u0012t\u0086IZX2\u00ab\u00c0\u00d4\u00c2\u00be\u00f2I\u00d9SX\u00a8\t<:J\u0090\u00cc\u00b4\u00f8F\u0087\u0002\u0097\u00bd\u00b6\u007f\u00aa\u00e1\u00aaoj\u00c7\u00edHr\u00ed\u00d3Q\u00c3\u00a7\u000f\u00b3,\u00b4\u00ce\u00e4\u009b\u00b8C7\u0090J\u009f\u00ecd\u0087\u00b4\u009e\u00ae\u00b6*\u001aX\u00c3\u00c7E\u009c\u00a8YCb\u000eD\u00c5^\u00fd\u00c3\u00c5j\u0092\u00a4\u00f3>\u00c1\u0098\u008c\u00e8\u0003\u00be-\u00b3DLA\u00af\u009b\u00ac\u008f".length();
                            var16_7 = 88;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ItemUtil02.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ItemUtil02.b = var20_3;
                ItemUtil02.c = new String[11];
                ItemUtil02.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[18];
                var3_13 = 0;
                var4_14 = "\u008b#\u00b1n\u001c\u00c3\u00a1\u0098\u000e5\u00a5\u00f42_\u009bz\u00ef:\u00c79\u00df\u0003v1\u008f\u00dd[\u000ef\u0003\u00c4D\u00b7\u00b9Zkm\u0094\u00f1\u00aa\ElytraSwap\u00d0\u0087iq\u0006weU\u00c7g\u00a0\u0082\u00d6\u0005\u00a1N3\u00d5\t\u0002\u00e7\u001fko&\u00f8+\u00b6\u00ba\u00e59[\u00d9\u00e7\u0019\u00a2!\u00c8\u00bd`\u0098\u00b4\u00e7\u00feA0\u00ce\u0092\u00f2L\u0015\u00ec\u00d4\u0010\u00bf\u00be\u000e\u00c2\u00c3\u008eF\u00a8\u00c8!yE*\u00e0\u0093\u0081\u008b-\u008cX\u00c0\u00ee\u00eb$?r%]\u00b5(3\u00b8";
                var5_15 = "\u008b#\u00b1n\u001c\u00c3\u00a1\u0098\u000e5\u00a5\u00f42_\u009bz\u00ef:\u00c79\u00df\u0003v1\u008f\u00dd[\u000ef\u0003\u00c4D\u00b7\u00b9Zkm\u0094\u00f1\u00aa\ElytraSwap\u00d0\u0087iq\u0006weU\u00c7g\u00a0\u0082\u00d6\u0005\u00a1N3\u00d5\t\u0002\u00e7\u001fko&\u00f8+\u00b6\u00ba\u00e59[\u00d9\u00e7\u0019\u00a2!\u00c8\u00bd`\u0098\u00b4\u00e7\u00feA0\u00ce\u0092\u00f2L\u0015\u00ec\u00d4\u0010\u00bf\u00be\u000e\u00c2\u00c3\u008eF\u00a8\u00c8!yE*\u00e0\u0093\u0081\u008b-\u008cX\u00c0\u00ee\u00eb$?r%]\u00b5(3\u00b8".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00d9&`>|\n\u00a5\u00f2K\u0011\u0081D\u00dc\u0006\u0013\u00eb";
                    var5_15 = "\u00d9&`>|\n\u00a5\u00f2K\u0011\u0081D\u00dc\u0006\u0013\u00eb".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        ItemUtil02.e = var6_12;
        ItemUtil02.f = new Integer[18];
        ItemUtil02.P = new ItemUtil02();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2564;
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
                throw new RuntimeException("su/catlean/ItemUtil02", exception);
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
            ItemUtil02.c[n11] = ItemUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x33C1;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemUtil02.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemUtil02.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ItemUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

