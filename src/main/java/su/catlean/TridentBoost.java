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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentType;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.TridentUseEvent;
import su.catlean.api.event.events.player.TridentWeatherEvent;
import su.catlean.EnumHolder26;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class TridentBoost
extends ModuleBase {
    @NotNull
    public static final TridentBoost I;
    static final KProperty[] N;
    @NotNull
    private static final LambdaFn41 K;
    @NotNull
    private static final LambdaFn33 w;
    @NotNull
    private static final LambdaFn29 L;
    @NotNull
    private static final BooleanSetting k;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private TridentBoost(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x661D78D5F92AL;
        long cfr_ignored_0 = 0x140BA930932E73F1L ^ l10;
        super(l11, "trident-boost", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder26 b(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x26BF0034A65DL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder26)((Object)K.k((short)n12, this, N[0], (short)n13, n14));
    }

    private final float V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3669AE2FD81EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, N[1], (short)n11, n12)).floatValue();
    }

    public final int w(int n10, int n11, int n12) {
        int n13;
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x62624AE7E51DL;
        int n14 = (int)(l11 >>> 48);
        int n15 = (int)(l11 << 16 >>> 48);
        int n16 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)1642638857217606587L, (long)l10);
        try {
            n13 = ((Number)L.k((short)n14, this, N[WatermarkWidget], (short)n15, n16)).intValue();
            if (ReflectionInterop.a("A", (long)1591926394485609341L, (long)l10) == null) {
                ReflectionInterop.a("A", "Cw4yrc", (long)1642064383963968397L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n13;
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x24A6A24FECFBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, N[3], (short)n11, n12);
    }

    @Flow
    public final void q(@NotNull TridentUseEvent e10) {
        CallSite callSite;
        long l10;
        block25: {
            block26: {
                ClientPlayerEntity clientPlayerEntity;
                long l11;
                int n10;
                int n11;
                int n12;
                block33: {
                    block34: {
                        float f10;
                        float f11;
                        float f12;
                        float f13;
                        float f14;
                        block32: {
                            TridentBoost ox2;
                            long l12;
                            block30: {
                                block31: {
                                    float f15;
                                    float f16;
                                    int n13;
                                    int n14;
                                    int n15;
                                    block29: {
                                        int n16;
                                        block27: {
                                            long l13 = l10 = b ^ 0x334DFC8023C6L;
                                            long l14 = l13 ^ 0xF14B4DB3F2DL;
                                            n12 = (int)(l14 >>> 48);
                                            n11 = (int)(l14 << 16 >>> 32);
                                            n10 = (int)(l14 << 48 >>> 48);
                                            long l15 = l13 ^ 0x63DF9B513406L;
                                            int n17 = (int)(l15 >>> 32);
                                            int n18 = (int)(l15 << 32 >>> 48);
                                            int n19 = (int)(l15 << 48 >>> 48);
                                            l11 = l13 ^ 0x6F0F665E7A98L;
                                            l12 = l13 ^ 0x37D47F990905L;
                                            long l16 = l13 ^ 0x2702D1827746L;
                                            n15 = (int)(l16 >>> 48);
                                            n14 = (int)(l16 << 16 >>> 32);
                                            n13 = (int)(l16 << 48 >>> 48);
                                            long l17 = l13 ^ 0x251B73F93DE0L;
                                            CallSite callSite2 = ReflectionInterop.a("A", (long)8762207257401027817L, (long)l10);
                                            Intrinsics.checkNotNullParameter(e10, "e");
                                            callSite = callSite2;
                                            try {
                                                if (callSite != null) break block25;
                                                if (Mc.f(l11).getItemUseTime() < this.w(n17, n18, n19)) break block26;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            f16 = EnchantmentHelper.getTridentSpinAttackStrength((ItemStack)Mc.f(l11).getActiveItem(), (LivingEntity)((LivingEntity)Mc.f(l11)));
                                            try {
                                                try {
                                                    block28: {
                                                        try {
                                                            try {
                                                                try {
                                                                    n16 = this.R(l17);
                                                                    if (callSite != null) break block27;
                                                                    if (n16 != 0) break block28;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                n16 = Mc.f(l11).isTouchingWaterOrRain() ? 1 : 0;
                                                                if (callSite != null) break block27;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (n16 == 0) break block26;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    f15 = f16;
                                                    if (callSite != null) break block29;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                float f17 = f15 - 0.0f;
                                                n16 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (n16 <= 0) break block26;
                                            f15 = Mc.f(l11).getYaw();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    float f18 = f15;
                                    float f19 = Mc.f(l11).getPitch();
                                    f14 = -((float)Math.sin(f18 * ((float)Math.PI / 180))) * (float)Math.cos(f19 * ((float)Math.PI / 180));
                                    f13 = -((float)Math.sin(f19 * ((float)Math.PI / 180)));
                                    f12 = (float)Math.cos(f18 * ((float)Math.PI / 180)) * (float)Math.cos(f19 * ((float)Math.PI / 180));
                                    f11 = (float)Math.sqrt(f14 * f14 + f13 * f13 + f12 * f12);
                                    try {
                                        try {
                                            ox2 = this;
                                            if (callSite != null) break block30;
                                            if (ox2.b((char)n15, n14, n13) != EnumHolder26.Factor) break block31;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        f10 = this.V(l12) * 3.0f * ((1.0f + f16) / 4.0f);
                                        break block32;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ox2 = this;
                            }
                            f10 = ox2.V(l12);
                        }
                        float f20 = f10;
                        f14 *= f20 / f11;
                        f13 *= f20 / f11;
                        f12 *= f20 / f11;
                        try {
                            try {
                                Mc.f(l11).addVelocity((double)f14, (double)f13, (double)f12);
                                long cfr_ignoredFixall = 0x67E77755554C010FL ^ l10;
                                Mc.f(l11).useRiptide(20, 8.0f, Mc.f(l11).getActiveItem());
                                clientPlayerEntity = Mc.f(l11);
                                if (callSite != null) break block33;
                                if (!clientPlayerEntity.isOnGround()) break block34;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.f(l11).move(MovementType.SELF, new Vec3d(0.0, 1.1999999284744263, 0.0));
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    clientPlayerEntity = EnchantmentHelper.getEffect((ItemStack)Mc.f(l11).getActiveItem(), (ComponentType)EnchantmentEffectComponentTypes.TRIDENT_SOUND).orElse(SoundEvents.ITEM_TRIDENT_THROW);
                }
                RegistryEntry registryEntry = (RegistryEntry)clientPlayerEntity;
                Mc.i((char)n12, n11, (short)n10).playSoundFromEntity(null, (Entity)Mc.f(l11), (SoundEvent)registryEntry.value(), SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            e10.cancel();
        }
        try {
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)8772613663627393541L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void H(@NotNull TridentWeatherEvent e10) {
        block5: {
            TridentWeatherEvent tridentWeatherEvent;
            block4: {
                long l10 = b ^ 0x15629C5C34C8L;
                long l11 = l10 ^ 0x33413252AEEL;
                CallSite callSite = ReflectionInterop.a("A", (long)7969043936077478887L, (long)l10);
                try {
                    try {
                        tridentWeatherEvent = e10;
                        if (callSite != null) break block4;
                        Intrinsics.checkNotNullParameter(tridentWeatherEvent, "e");
                        if (!this.R(l11)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    tridentWeatherEvent = e10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            tridentWeatherEvent.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TridentBoost.b = KeyCombiner.a(-8291282183587499105L, 4512401975219351156L, MethodHandles.lookup().lookupClass()).a(170444308358129L);
                        EnumHolder135 = var20 = TridentBoost.b ^ 87908376714666L;
                        var22Fixall = EnumHolder135 ^ 12034371315864L;
                        var24_2 = EnumHolder135 ^ 34891855634861L;
                        var26_3 = EnumHolder135 ^ 133637707586121L;
                        var28_4 = EnumHolder135 ^ 50066926528094L;
                        Proxy = EnumHolder135 ^ 139848753872892L;
                        var30_5 = (int)(Proxy >>> 56);
                        var31_6 = (int)(Proxy << 8 >>> 32);
                        var32_7 = (int)(Proxy << 40 >>> 40);
                        TridentBoost.e = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[13];
                        var16_11 = 0;
                        var15_12 = "\u00ae\u00bckKE\b\u00d6\u00c6p\u00f5*gdK#q\u000e\u00b2\u00fcrv\u0088\u0093\u0098 \u00e8\u00fd\u007f\u00a1_\u0011 \u00ab\"\u00a5=\u00c4\u00cf\u00acX\u00a96\u0090y\u00e5\u00e5\u00f2\u00bc^q\u00e4\u00e8\u00a7$/&\u0001(\u00e7\u00ec\u008a\u00d3\u009e\u00033M\u009dG<&ds\u001dI\u0018\u008d!\u0017\n\u00b8\u00c4\f\u00aa\\\u0019;\u00eb\u009d\u00ee<90\u00ff\u001d\u001e\u00aer\u00ec\u0010\u00b34\u0093\u0000\u0087\f \u00c7\u0019*\u00f3\u00a9\u0004\u0084\u00d6\u000b\u0010u&\u0081I\u0004Xg\u00d4@\u00b0\u00e4i\u001c\u00c4\u00c0\u001a\u0010d\u0095\u00be\u00e8\\\u00b2Z\u00b6\u00e0\u00c2\u00da\u00d8\u00f86O2\u0018\u008a\u00b6\u008c\"\u00b2n\u0093$\u00dcs\u0017\u009e\u00c1\u009a\\e<\u001a08FP-\u00990\u00e8b\u00b5\u00bcL\u007f\u0093t,`\u0098VG \u00dfE\u00e3\u00d8\u0003xV$\u00fc\u0015\u009c\u00f7\u00c1)\u00bbV\u00f6=\u00902\u0098\u00da[\u0010ME\u00b0%K\u00b4K\u0080X\r\u0010 (\u00d0\u00f4\u001f\u00b9n\u0087\u00c3L^$\u00c7%&\u0011\u0010\u00ab\u008a\u00ac\u0012\u0007\u00e0\u00afc2.\u009d!\u00c8\u00a6\u0004j0\u00ba\u0018]\u0095\u00a4\t\u00c8\u00aa\u00c1\u0099ZeC\u009c\u00f6h\u00c0\u0081\u00a5P\u00ee\u008b\u00f6)%\u0019`\u0084?\u00af\u00b5\u00b7'\u00ccq(e-\u0099\u00c7>\u00d4\r\u00828\u0001X\b";
                        var17_13 = "\u00ae\u00bckKE\b\u00d6\u00c6p\u00f5*gdK#q\u000e\u00b2\u00fcrv\u0088\u0093\u0098 \u00e8\u00fd\u007f\u00a1_\u0011 \u00ab\"\u00a5=\u00c4\u00cf\u00acX\u00a96\u0090y\u00e5\u00e5\u00f2\u00bc^q\u00e4\u00e8\u00a7$/&\u0001(\u00e7\u00ec\u008a\u00d3\u009e\u00033M\u009dG<&ds\u001dI\u0018\u008d!\u0017\n\u00b8\u00c4\f\u00aa\\\u0019;\u00eb\u009d\u00ee<90\u00ff\u001d\u001e\u00aer\u00ec\u0010\u00b34\u0093\u0000\u0087\f \u00c7\u0019*\u00f3\u00a9\u0004\u0084\u00d6\u000b\u0010u&\u0081I\u0004Xg\u00d4@\u00b0\u00e4i\u001c\u00c4\u00c0\u001a\u0010d\u0095\u00be\u00e8\\\u00b2Z\u00b6\u00e0\u00c2\u00da\u00d8\u00f86O2\u0018\u008a\u00b6\u008c\"\u00b2n\u0093$\u00dcs\u0017\u009e\u00c1\u009a\\e<\u001a08FP-\u00990\u00e8b\u00b5\u00bcL\u007f\u0093t,`\u0098VG \u00dfE\u00e3\u00d8\u0003xV$\u00fc\u0015\u009c\u00f7\u00c1)\u00bbV\u00f6=\u00902\u0098\u00da[\u0010ME\u00b0%K\u00b4K\u0080X\r\u0010 (\u00d0\u00f4\u001f\u00b9n\u0087\u00c3L^$\u00c7%&\u0011\u0010\u00ab\u008a\u00ac\u0012\u0007\u00e0\u00afc2.\u009d!\u00c8\u00a6\u0004j0\u00ba\u0018]\u0095\u00a4\t\u00c8\u00aa\u00c1\u0099ZeC\u009c\u00f6h\u00c0\u0081\u00a5P\u00ee\u008b\u00f6)%\u0019`\u0084?\u00af\u00b5\u00b7'\u00ccq(e-\u0099\u00c7>\u00d4\r\u00828\u0001X\b".length();
                        var14_14 = 24;
                        var13_15 = -1;
lbl30:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl35:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = TridentBoost.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "\u00a2-B[C\u00bc8\u00bc\u00af\u0095u]\u00d8\u00c9\f\u00d8\u00a3\u0080\u00b2\u00b2XN\u0002\u0099\u007f\u008e\u00c5\u001b\u00ec\u0010\u00f0/ \u0003,h\u00a4\u008fss\u0012\u0082\u00f8\u0000lg\u00da\u00f7\u0089\u00a5H\u0091\u00d1\u0094\u00bc\u00e9\u0000q\u00f4\u008b\u00a25*%\u00a4";
                            var17_13 = "\u00a2-B[C\u00bc8\u00bc\u00af\u0095u]\u00d8\u00c9\f\u00d8\u00a3\u0080\u00b2\u00b2XN\u0002\u0099\u007f\u008e\u00c5\u001b\u00ec\u0010\u00f0/ \u0003,h\u00a4\u008fss\u0012\u0082\u00f8\u0000lg\u00da\u00f7\u0089\u00a5H\u0091\u00d1\u0094\u00bc\u00e9\u0000q\u00f4\u008b\u00a25*%\u00a4".length();
                            var14_14 = 32;
                            var13_15 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_15;
                                EnumHolder137 = var15_12.substring(RenderUtil08, RenderUtil08 + var14_14);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = TridentBoost.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl61:
                        // 1 sources

                        ** continue;
                    }
                }
                TridentBoost.c = var18_10;
                TridentBoost.d = new String[13];
                TridentBoost.i = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v11 = v11;
                    v11[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[7];
                var3_20 = 0;
                var4_21 = ">\u0011\u00f2>\u00d6g9\u00e8\u00a7\u00cac\u00f2(\u00f5{(\u00c8\u00bf\u008a\u0014C\u0093\u00c3\u00bcx\u00fa>\u001bpo\u00ab\u00aa\u0014{\u0018]3\u00bc\u008e\u0005";
                var5_22 = ">\u0011\u00f2>\u00d6g9\u00e8\u00a7\u00cac\u00f2(\u00f5{(\u00c8\u00bf\u008a\u0014C\u0093\u00c3\u00bcx\u00fa>\u001bpo\u00ab\u00aa\u0014{\u0018]3\u00bc\u008e\u0005".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v12 = var6_19;
                    v13 = var3_20++;
                    v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl88:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "\u0099\u00b4BB\u0005q\u00c0\u009d\u000e\u00eff@w\u00fde\u00f8";
                    var5_22 = "\u0099\u00b4BB\u0005q\u00c0\u009d\u000e\u00eff@w\u00fde\u00f8".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v12 = var6_19;
                        v13 = var3_20++;
                        v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl101:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v14;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v16 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl114:
                // 1 sources

                ** continue;
            }
        }
        TridentBoost.f = var6_19;
        TridentBoost.g = new Integer[7];
        var33_27 = new KProperty[4];
        7381035508260175050L ^ var20;
        3551574267603293619L ^ var20;
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(TridentBoost.class, "mode", "getMode()Lsu/catlean/EnumHolder26;", 0));
        11302463872832283L ^ var20;
        9195733668651554916L ^ var20;
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(TridentBoost.class, "factor", "getFactor()F", 0));
        964906082927075244L ^ var20;
        8016223784649654037L ^ var20;
        var33_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(TridentBoost.class, "cooldown", "getCooldown$catlean()I", 0));
        8384541235241597328L ^ var20;
        1203374153944641393L ^ var20;
        var33_27[3] = Reflection.property1(new PropertyReference1Impl(TridentBoost.class, "anyWeather", "getAnyWeather()Z", 0));
        TridentBoost.N = var33_27;
        TridentBoost.I = new TridentBoost((byte)var30_5, var31_6, var32_7);
        742432866627982909L ^ var20;
        3592589116318011331L ^ var20;
        TridentBoost.K = SettingFactory.M((ModuleApi)TridentBoost.I, "mode", EnumHolder26.Motion, null, null, 12, null, var24_2);
        5637507341551478657L ^ var20;
        81067256852720244L ^ var20;
        TridentBoost.w = SettingFactory.g(TridentBoost.I, "factor", 1.0f, RangesKt.rangeTo(0.1f, 20.0f), null, null, 24, var26_3, null);
        129962540668354266L ^ var20;
        4381024798196730250L ^ var20;
        5382365189367674999L ^ var20;
        381390268629967774L ^ var20;
        TridentBoost.L = SettingFactory.o(TridentBoost.I, "delay", 10, new IntRange(0, 20), var22Fixall, null, null, 24, null);
        5304359081665339281L ^ var20;
        2031624221535208519L ^ var20;
        TridentBoost.k = SettingFactory.R(TridentBoost.I, "rain-spoof", true, null, null, 12, var28_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x78F8;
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
                throw new RuntimeException("su/catlean/TridentBoost", exception);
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
            TridentBoost.d[n11] = TridentBoost.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TridentBoost.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TridentBoost" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5079;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TridentBoost", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TridentBoost.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TridentBoost.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TridentBoost" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TridentBoost.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TridentBoost.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

