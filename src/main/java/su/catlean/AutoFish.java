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
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.FishingRodItem;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil07;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder25;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.ReflectionUtil72;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.HDhNpc;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoFish
extends ModuleBase {
    @NotNull
    public static final AutoFish q;
    static final KProperty[] r;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting t;
    private static boolean C;
    @NotNull
    private static final ReflectionUtil84 J;
    @NotNull
    private static final ReflectionUtil84 B;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AutoFish(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x555569D6BEE3L;
        long cfr_ignored_0 = 0x2267132ED442F547L ^ l10;
        super(l11, "auto-fish", CategoryRegistry.e(), null, 4, null);
    }

    private final EnumHolder25 u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1FB6B9E4F8AAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder25)((Object)n.k((short)n10, this, r[0], (short)n11, n12));
    }

    private final boolean t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1177F86061BEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, r[1], (short)n11, n12);
    }

    private final boolean x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4B58779510L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, r[WatermarkWidget], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x75546F9E36C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, r[3], (short)n11, n12);
    }

    @Override
    public void a(long l10) {
        C = false;
    }

    @Flow
    private final void S(ReceivePacket receivePacket) {
        block15: {
            FishingBobberEntity fishingBobberEntity;
            int n10;
            int n11;
            int n12;
            block17: {
                Object object;
                boolean bl2;
                long l10;
                block16: {
                    long l11;
                    long l12 = l11 = b ^ 0x2654CFD46D54L;
                    long l13 = l12 ^ 0xB125B066723L;
                    l10 = l12 ^ 0x671F30324D5BL;
                    long l14 = l12 ^ 0x3A2D4709F5ABL;
                    n12 = (int)(l14 >>> 32);
                    n11 = (int)(l14 << 32 >>> 48);
                    n10 = (int)(l14 << 48 >>> 48);
                    bl2 = true;
                    try {
                        try {
                            try {
                                if (!(receivePacket.getPacket() instanceof PlaySoundS2CPacket)) break block15;
                                object = this.u(l13);
                                if (!bl2) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (object != EnumHolder25.V1_12_2) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = ((PlaySoundS2CPacket)receivePacket.getPacket()).getSound().value();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            if (!Intrinsics.areEqual(object, SoundEvents.ENTITY_FISHING_BOBBER_SPLASH)) break block15;
                            fishingBobberEntity = Mc.f((long)l10).fishHook;
                            if (!bl2) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (fishingBobberEntity == null) break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    FishingBobberEntity fishingBobberEntity2 = Mc.f((long)l10).fishHook;
                    fishingBobberEntity = fishingBobberEntity2;
                    Intrinsics.checkNotNull(fishingBobberEntity2);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (fishingBobberEntity.squaredDistanceTo(((PlaySoundS2CPacket)receivePacket.getPacket()).getX(), ((PlaySoundS2CPacket)receivePacket.getPacket()).getY(), ((PlaySoundS2CPacket)receivePacket.getPacket()).getZ()) < 4.0) {
                    this.p(n12, (char)n11, (short)n10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow(priority=-10)
    private final void h(PlayerUpdateEvent playerUpdateEvent) {
        block60: {
            boolean bl2;
            block64: {
                boolean bl3;
                block62: {
                    Object object;
                    Object object2;
                    int n10;
                    int n11;
                    int n12;
                    long l10;
                    block61: {
                        ClientPlayerEntity clientPlayerEntity;
                        long l11;
                        long l12;
                        block59: {
                            block58: {
                                int n13;
                                long l13;
                                int n14;
                                block57: {
                                    block55: {
                                        long l14;
                                        block56: {
                                            block51: {
                                                block52: {
                                                    AutoFish yv2;
                                                    int n15;
                                                    int n16;
                                                    int n17;
                                                    long l15;
                                                    block53: {
                                                        long l16 = l10 = b ^ 0x694D5A906734L;
                                                        l15 = l16 ^ 0x1EEB73917225L;
                                                        long l17 = l16 ^ 0x4ACA8FC6F457L;
                                                        long l18 = l16 ^ 0x5BF62FD100F9L;
                                                        l12 = l16 ^ 0x2806A576473BL;
                                                        l11 = l16 ^ 0x440BCE426D43L;
                                                        long l19 = l16 ^ 0x7534D24DFFCBL;
                                                        n12 = (int)(l19 >>> 32);
                                                        n11 = (int)(l19 << 32 >>> 48);
                                                        n10 = (int)(l19 << 48 >>> 48);
                                                        long l20 = l16 ^ 0x2F78006749E7L;
                                                        n17 = (int)(l20 >>> 32);
                                                        n16 = (int)(l20 << 32 >>> 48);
                                                        n15 = (int)(l20 << 48 >>> 48);
                                                        long l21 = l16 ^ 0x49BF285393DDL;
                                                        int n18 = (int)(l21 >>> 32);
                                                        int n19 = (int)(l21 << 32 >>> 48);
                                                        int n20 = (int)(l21 << 48 >>> 48);
                                                        long l22 = l16 ^ 0x1BC9FAA024A0L;
                                                        long l23 = l16 ^ 0x72FEED0FC19DL;
                                                        int n21 = (int)(l23 >>> 56);
                                                        int n22 = (int)(l23 << 8 >>> 32);
                                                        int n23 = (int)(l23 << 40 >>> 40);
                                                        l14 = l16 ^ 0x46F2E1ACF2D9L;
                                                        long l24 = l16 ^ 0x5F6130531B95L;
                                                        n14 = (int)(l24 >>> 48);
                                                        l13 = l24 << 16 >>> 16;
                                                        bl3 = true;
                                                        try {
                                                            block54: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        n13 = Mc.f(l12).getMainHandStack().getItem() instanceof FishingRodItem;
                                                                                                        if (!bl3) break block51;
                                                                                                        if (n13 == 0) break block52;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    n13 = Mc.f(l12).getMainHandStack().getDamage();
                                                                                                    if (!bl3) break block51;
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                long cfr_ignored_0 = 0x6A0D6D315504F9L ^ l10;
                                                                                                if (n13 <= 52) break block52;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            n13 = this.t(l17) ? 1 : 0;
                                                                                            if (!bl3) break block51;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (n13 == 0) break block52;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    yv2 = this;
                                                                                    if (!bl3) break block53;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (!yv2.x(l18)) break block54;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            yv2 = this;
                                                                            if (!bl3) break block53;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (yv2.Y(l22) == -1) break block54;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    long cfr_ignoredFixall = 0x726E5DC240EA03A7L ^ l10;
                                                                    ItemUtil07.F(this, n18, n19, ItemUtil07.r(this, "swapped", new Object[0], false, 4, l15, null), false, WatermarkWidget, null, n20);
                                                                    ItemUtil.I.W((byte)n21, this.Y(l22), n22, n23);
                                                                    B.a();
                                                                    if (bl3) break block52;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            yv2 = this;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    long cfr_ignored_2 = 0x6E859087BBDF95CFL ^ l10;
                                                    yv2.K(n17, (char)n16, (short)n15, ItemUtil07.r(this, "almost-broken", new Object[0], false, 4, l15, null));
                                                }
                                                long cfr_ignored_3 = 0x7CA0738F23C220DDL ^ l10;
                                                n13 = B.C(1000, l14) ? 1 : 0;
                                            }
                                            try {
                                                if (!bl3) break block55;
                                                if (n13 != 0) break block56;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return;
                                        }
                                        long cfr_ignored_4 = 0x260DD571F4EC013FL ^ l10;
                                        n13 = J.C(45000, l14) ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            try {
                                                if (!bl3) break block57;
                                                if (n13 == 0) break block58;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            clientPlayerEntity = Mc.f(l12);
                                            if (!bl3) break block59;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n13 = clientPlayerEntity.getMainHandStack().getItem() instanceof FishingRodItem;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (n13 != 0) {
                                        long cfr_ignored_5 = 0x17BA8822B3AD906AL ^ l10;
                                        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n14, 6, l13, null);
                                        Mc.f(l12).swingHand(Hand.MAIN_HAND);
                                        J.a();
                                        B.a();
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            clientPlayerEntity = Mc.f(l12);
                        }
                        try {
                            try {
                                try {
                                    if (clientPlayerEntity.fishHook == null) break block60;
                                    object2 = this.u(l11);
                                    object = EnumHolder25.V1_17;
                                    if (!bl3) break block61;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (object2 != object) break block60;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            FishingBobberEntity fishingBobberEntity = Mc.f((long)l12).fishHook;
                            Intrinsics.checkNotNull(fishingBobberEntity);
                            Object object3 = fishingBobberEntity.getDataTracker().get(FishingBobberEntity.CAUGHT_FISH);
                            object = object3;
                            object2 = object3;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    long cfr_ignored_6 = 0x2AC5F4EC9B855B11L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(object, "get(...)");
                    boolean bl4 = (Boolean)object2;
                    try {
                        block63: {
                            try {
                                try {
                                    try {
                                        try {
                                            bl2 = C;
                                            if (!bl3) break block62;
                                            if (bl2) break block63;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = bl4;
                                        if (!bl3) break block62;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block63;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                this.p(n12, (char)n11, (short)n10);
                                C = true;
                                if (bl3) break block60;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl2 = bl4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl3) break block64;
                    if (bl2) break block60;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = false;
            }
            C = bl2;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void p(int var1Fixall, char var2_2, short var3_3) {
        block6: {
            block5: {
                EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ AutoFish.b;
                var6_5 = EnumHolder135 ^ 120540175768309L;
                var8_6 = EnumHolder135 ^ 117986225913572L;
                Proxy = EnumHolder135 ^ 29441589691995L;
                var10_7 = (int)(Proxy >>> 48);
                var11_8 = Proxy << 16 >>> 16;
                var13_9 = false;
                try {
                    if (var13_9) break block5;
                    if (this.P(var8_6)) {
                    }
                    ** GOTO lbl35
                }
                catch (NumberFormatException ShaderManager) {
                    throw new NumberFormatException();
                }
                var14_10 = (int)(Random.Default.nextDouble() * 150.0 + 200.0);
                var15_11 = HDhNpc.Z;
                var16_12 = var14_10;
                var17_13 = false;
                var15_11.d().execute(new ReflectionUtil72(var16_12));
                var15_11 = HDhNpc.Z;
                var16_12 = var14_10 * WatermarkWidget;
                var17_13 = false;
                try {
                    var15_11.d().execute(new ReflectionUtil07(var16_12));
                    if (var2_2 <= '\u0000') break block5;
                    if (!var13_9) break block6;
lbl35:
                    // WatermarkWidget sources

                    3619539201926173923L ^ var4_4;
                    EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var10_7, 6, var11_8, null);
                    Mc.f(var6_5).swingHand(Hand.MAIN_HAND);
                    3619539201926173923L ^ var4_4;
                    EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var10_7, 6, var11_8, null);
                    Mc.f(var6_5).swingHand(Hand.MAIN_HAND);
                }
                catch (NumberFormatException Internal36) {
                    throw new NumberFormatException();
                }
            }
            AutoFish.J.a();
        }
    }

    /*
     * Exception decompiling
     */
    private final int Y(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static final ReflectionUtil84 H() {
        return J;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoFish.b = KeyCombiner.a(-4990676439676318864L, 1533013757821915588L, MethodHandles.lookup().lookupClass()).a(40752316947418L);
                        EnumHolder135 = var20 = AutoFish.b ^ 127415835830638L;
                        var22Fixall = EnumHolder135 ^ 68870029339704L;
                        var24_2 = EnumHolder135 ^ 13821009046475L;
                        var26_3 = EnumHolder135 ^ 123594369371377L;
                        AutoFish.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[16];
                        var16_7 = 0;
                        var15_8 = "\u00adU\u00ef\"\u00ec\u00b0\u00b0\u00fd\u000f\u009e\u00c0\u00ee\u00e5\u00e4\u00ba%\u00d7A\u0083\u0082\u00e2\u00ea\u0019\u00a4\u0094?\u00f6\u00b9\u00c3\u00e3}\u00e4 /\u00ff[]\u00b1\u00cf@\u00dd\u00f6+\u0087w\u008fW\u0012\u00b45\u009f\u009b=+\u0002Bs\u001f\u00dc\u00bcA\u008e\u00f4\u00b4\u00e3\u0018\u00ca\u00b4\u0082 \u0014\u00b3#0\u008fD\u00e2\u00d2\u00bc\u009f5J\u0087\u00c9\u00d1\b.t\u0095z\u0018\u00ef\u0006\u00fc=x\u008bAi\u00e7V\u0014O,\u00f4x,TS\u008e\u0093ya\u00e2\u0096 \u00c0\u00f2\u00faB\u00f9\u00b6\u001c\u00c2G\u00ca\u0093\u00d5\u0087\u00a6\u00bb\u0016\u00a2\u0092\u0096\u00e4\u00c0f,\u0090Q\u00de\u00a2,\u00a6\u00c74\u00b6\u0010\\\u00f6\u0017G\u00a3Z>\nF\u00116r\u00e1\u00de\u0005\u00f8 B\u0092\u00b03\u00bal\u00bf)9\u008b\u00a5\u00a3\u0019\u00e8@\u000eo\u00de\u000f\u00faV>\u0097\u00bcN\u00f8~\u00fdY\u00b5\u0090l\u0010\u00f6@WatermarkWidget?&\u0001\u001d\u00b7\u001f\u00cd\u0004zU\u00d1g\u0081 \u00be\u0081\f a\u00b4y\u001a\u00a6I\u0003p\u00a7O.\u0095\u000f\u0085\u00dc\u00de\u00c3%\u00fd\u00e6\u009b\u00a4\u009f=\u0005\u0004\u00c0\t \u00d9\u00e6,\u00af\u000f(\u0016t\u0084\u0092\u00d8\u00d0\u00b5\u0090\u0084x\u00b4\u00e7\u007fD\u00edy\u001dE3\u00f7\u009a\u009cgE\u00e2\u00a6\u0010\u00ac-qd\u00f7(\u00a9,>\u00b5\u00b1\u0080\u0089\u0099OP \f\u0019\u00f8,}\u00e4\u00f6\u00a2\u0010Z\u00d4\u00a7>\u0019s$\u001e\r\u009fM7\u00c5j\u0013\u0088\u009aA\u00eb\u00bci\u00ca\u0002\u0018\u0006T\u00e0f\u00ca\u00f7`hv;H14R\u0019\u00e4\u008dFH\u0084\u0094\u001e\u00ba\u00e98\u00cf\u00ed\u0003\u00ad\u0010R\"\u00b6w\u00a6x\u009b\u009c\u00c8\u001c1:u\u008f\u00d4\u00c4#4\u008b\u000e3G\u00db\u00e0\u00ef\u008c#\u00dfbK+\u00cf\u00f3\u00b0K\b\u00b9\u0019\u00d1\u00120+\u00acG\u001d|-\u009f\u008b\u00b2\u0012";
                        var17_9 = "\u00adU\u00ef\"\u00ec\u00b0\u00b0\u00fd\u000f\u009e\u00c0\u00ee\u00e5\u00e4\u00ba%\u00d7A\u0083\u0082\u00e2\u00ea\u0019\u00a4\u0094?\u00f6\u00b9\u00c3\u00e3}\u00e4 /\u00ff[]\u00b1\u00cf@\u00dd\u00f6+\u0087w\u008fW\u0012\u00b45\u009f\u009b=+\u0002Bs\u001f\u00dc\u00bcA\u008e\u00f4\u00b4\u00e3\u0018\u00ca\u00b4\u0082 \u0014\u00b3#0\u008fD\u00e2\u00d2\u00bc\u009f5J\u0087\u00c9\u00d1\b.t\u0095z\u0018\u00ef\u0006\u00fc=x\u008bAi\u00e7V\u0014O,\u00f4x,TS\u008e\u0093ya\u00e2\u0096 \u00c0\u00f2\u00faB\u00f9\u00b6\u001c\u00c2G\u00ca\u0093\u00d5\u0087\u00a6\u00bb\u0016\u00a2\u0092\u0096\u00e4\u00c0f,\u0090Q\u00de\u00a2,\u00a6\u00c74\u00b6\u0010\\\u00f6\u0017G\u00a3Z>\nF\u00116r\u00e1\u00de\u0005\u00f8 B\u0092\u00b03\u00bal\u00bf)9\u008b\u00a5\u00a3\u0019\u00e8@\u000eo\u00de\u000f\u00faV>\u0097\u00bcN\u00f8~\u00fdY\u00b5\u0090l\u0010\u00f6@WatermarkWidget?&\u0001\u001d\u00b7\u001f\u00cd\u0004zU\u00d1g\u0081 \u00be\u0081\f a\u00b4y\u001a\u00a6I\u0003p\u00a7O.\u0095\u000f\u0085\u00dc\u00de\u00c3%\u00fd\u00e6\u009b\u00a4\u009f=\u0005\u0004\u00c0\t \u00d9\u00e6,\u00af\u000f(\u0016t\u0084\u0092\u00d8\u00d0\u00b5\u0090\u0084x\u00b4\u00e7\u007fD\u00edy\u001dE3\u00f7\u009a\u009cgE\u00e2\u00a6\u0010\u00ac-qd\u00f7(\u00a9,>\u00b5\u00b1\u0080\u0089\u0099OP \f\u0019\u00f8,}\u00e4\u00f6\u00a2\u0010Z\u00d4\u00a7>\u0019s$\u001e\r\u009fM7\u00c5j\u0013\u0088\u009aA\u00eb\u00bci\u00ca\u0002\u0018\u0006T\u00e0f\u00ca\u00f7`hv;H14R\u0019\u00e4\u008dFH\u0084\u0094\u001e\u00ba\u00e98\u00cf\u00ed\u0003\u00ad\u0010R\"\u00b6w\u00a6x\u009b\u009c\u00c8\u001c1:u\u008f\u00d4\u00c4#4\u008b\u000e3G\u00db\u00e0\u00ef\u008c#\u00dfbK+\u00cf\u00f3\u00b0K\b\u00b9\u0019\u00d1\u00120+\u00acG\u001d|-\u009f\u008b\u00b2\u0012".length();
                        var14_10 = 32;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoFish.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00d6v)\u00d6\u008e\u00ceD\u009c\u00c4\u00e9[\u00ac\u001c/\u00fc\u00d8\u0018JV\u00e0\u001b\u00b8X\u00aa\u00e0\u0083T\u0092Q\u001c\u00d0\u00bc\u00da\u0088\\\u0086\u00e1M\u00bb\u00bd?";
                            var17_9 = "\u00d6v)\u00d6\u008e\u00ceD\u009c\u00c4\u00e9[\u00ac\u001c/\u00fc\u00d8\u0018JV\u00e0\u001b\u00b8X\u00aa\u00e0\u0083T\u0092Q\u001c\u00d0\u00bc\u00da\u0088\\\u0086\u00e1M\u00bb\u00bd?".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoFish.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoFish.c = var18_6;
                AutoFish.d = new String[16];
                AutoFish.i = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[9];
                var3_16 = 0;
                var4_17 = "O,\u00cd|\u0093\u00af\u0019\u008bn\u00f3\u00ad1\u00e4\u00a8\u009a\u00b0\u00bfn\u00fe\u00bf\u00b7\u0010\u00faV\u00d6\f\u0085H\u00023f\u00b0/\u00f3\u00c5\u00ae%J\u00f9\u00acS\u001f\u00c2\u0019d\u0094\u00b2\u00b41 \u00efO\u00f35\r\u0018";
                var5_18 = "O,\u00cd|\u0093\u00af\u0019\u008bn\u00f3\u00ad1\u00e4\u00a8\u009a\u00b0\u00bfn\u00fe\u00bf\u00b7\u0010\u00faV\u00d6\f\u0085H\u00023f\u00b0/\u00f3\u00c5\u00ae%J\u00f9\u00acS\u001f\u00c2\u0019d\u0094\u00b2\u00b41 \u00efO\u00f35\r\u0018".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u0083\u00b9\u00e1\u00f0H\u00b2\u00ae\u00fd!\u0098|A!\u00d8\Notifier";
                    var5_18 = "\u0083\u00b9\u00e1\u00f0H\u00b2\u00ae\u00fd!\u0098|A!\u00d8\Notifier".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        AutoFish.f = var6_15;
        AutoFish.g = new Integer[9];
        var28_23 = new KProperty[4];
        155851817242870453L ^ var20;
        1868038402834571246L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(AutoFish.class, "detectMode", "getDetectMode()Lsu/catlean/EnumHolder25;", 0));
        6065056019964737200L ^ var20;
        2796131497224521673L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(AutoFish.class, "rodSave", "getRodSave()Z", 0));
        5579068444196938959L ^ var20;
        7095700505849014842L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoFish.class, "changeRod", "getChangeRod()Z", 0));
        4601570912900929337L ^ var20;
        3818999177746953573L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(AutoFish.class, "legit", "getLegit()Z", 0));
        AutoFish.r = var28_23;
        AutoFish.q = new AutoFish(var26_3);
        6853854715667203890L ^ var20;
        1971500108770486193L ^ var20;
        AutoFish.n = SettingFactory.M((ModuleApi)AutoFish.q, "detect-mode", EnumHolder25.V1_17, null, null, 12, null, var22Fixall);
        6780208501942933003L ^ var20;
        4051014935499086250L ^ var20;
        AutoFish.U = SettingFactory.R(AutoFish.q, "rod-save", true, null, null, 12, var24_2, null);
        6939781051102077182L ^ var20;
        4051014935499086250L ^ var20;
        AutoFish.v = SettingFactory.R(AutoFish.q, "change-rod", false, null, null, 12, var24_2, null);
        2639320883799658920L ^ var20;
        4051014935499086250L ^ var20;
        AutoFish.t = SettingFactory.R(AutoFish.q, "legit", true, null, null, 12, var24_2, null);
        AutoFish.J = new ReflectionUtil84();
        AutoFish.B = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5D1;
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
                throw new RuntimeException("su/catlean/AutoFish", exception);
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
            AutoFish.d[n11] = AutoFish.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoFish.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoFish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xB89;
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
                throw new RuntimeException("su/catlean/AutoFish", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoFish.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoFish.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoFish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoFish.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoFish.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

