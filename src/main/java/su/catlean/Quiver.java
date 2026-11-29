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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.Rotation;
import su.catlean.ReflectionUtil121;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.InputManager;

public final class Quiver
extends ModuleBase {
    @NotNull
    public static final Quiver I;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private Quiver(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x55918970772DL;
        long cfr_ignored_0 = 0x54457461BD60BF66L ^ l10;
        super(l11, "Quiver", CategoryRegistry.N(), null, 4, null);
    }

    @Flow
    private final void v(PlayerUpdateEvent playerUpdateEvent) {
        block10: {
            int n10;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            block11: {
                CallSite callSite;
                long l15;
                block9: {
                    long l16 = l14 = b ^ 0x471335044311L;
                    l13 = l16 ^ 0x3979C18ABCD5L;
                    l12 = l16 ^ 0x331516C60D79L;
                    l11 = l16 ^ 0x153EEAC83831L;
                    l15 = l16 ^ 0x447694137CBEL;
                    l10 = l16 ^ 0x6A270489FEC0L;
                    callSite = ReflectionInterop.a("A", (long)4260325975977502889L, (long)l14);
                    try {
                        try {
                            n10 = Intrinsics.areEqual(Mc.f(l11).getMainHandStack().getItem(), Items.BOW);
                            if (callSite != null) break block9;
                            if (n10 == 0) break block10;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        n10 = Mc.f(l11).getItemUseTime();
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    try {
                        if (callSite != null) break block11;
                        if (n10 < 4) break block10;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                    n10 = this.A(l15) ? 1 : 0;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
            if (n10 != 0) {
                long cfr_ignored_0 = 0x2957B1291117734DL ^ l14;
                Function0<Unit> function0 = Quiver::R;
                int n11 = 0;
                Rotation qq2 = new Rotation(Mc.f(l11).getPitch(), -90.0f, l10, false, null, 12, null);
                InputManager.Z.l(l13, new LambdaFn25(l12, qq2, n11, function0));
            }
        }
    }

    /*
     * Iterators could be improved
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean A(long var1Fixall) {
        block35: {
            block33: {
                block34: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    block26: {
                                        EnumHolder135 = var1Fixall = Quiver.b ^ var1Fixall;
                                        var3_2 = EnumHolder135 ^ 126157610630565L;
                                        Proxy = EnumHolder135 ^ 86123227538814L;
                                        var5_3 = (int)(Proxy >>> 48);
                                        var6_4 = (int)(Proxy << 16 >>> 32);
                                        var7_5 = (int)(Proxy << 48 >>> 48);
                                        ShaderManager = EnumHolder135 ^ 94385820432279L;
                                        var8_6 = (int)(ShaderManager >>> 32);
                                        var9_7 = ShaderManager << 32 >>> 32;
                                        7062827835119914737L ^ var1Fixall;
                                        var13_8 = new IntRange(0, 35);
                                        var14_10 = false;
                                        var15_12 = var13_8;
                                        1777970046668140458L ^ var1Fixall;
                                        var16_15 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var13_8, 10));
                                        var11_16 = ReflectionInterop.a("A", (long)4506924982594121021L, (long)var1Fixall);
                                        var17_17 = false;
                                        var18_19 = var15_12.iterator();
                                        while (var18_19.hasNext()) {
                                            block28: {
                                                block27: {
                                                    var20_23 = var19_21 = ((IntIterator)var18_19).nextInt();
                                                    var23_27 = var16_15;
                                                    var21_25 = false;
                                                    Internal36 = Mc.f(var3_2).getInventory();
                                                    if (var11_16 != null) break block26;
                                                    7331815084423917164L ^ var1Fixall;
                                                    Intrinsics.checkNotNullExpressionValue(Internal36.getStack(var20_23), "getItem(...)");
                                                    try {
                                                        if (!(var22_26.getItem() instanceof ArrowItem)) break block27;
                                                        ReflectionUtil156 = ((PotionContentsComponent)var22_26.getOrDefault(DataComponentTypes.POTION_CONTENTS, (Object)PotionContentsComponent.DEFAULT)).getEffects();
                                                        7640658323121838580L ^ var1Fixall;
                                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, "getAllEffects(...)");
                                                        EnumHolder136 = new ReflectionUtil121(var20_23, (StatusEffectInstance)CollectionsKt.firstOrNull(ReflectionUtil156));
                                                        break block28;
                                                    }
                                                    catch (NoSuchElementException EnumHolder137) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                EnumHolder136 = null;
                                            }
                                            var23_27.add(EnumHolder136);
                                            if (var11_16 == null) continue;
                                            break;
                                        }
                                        Internal36 = (List)var16_15;
                                        if (var1Fixall >= 0L) {
                                            // empty if block
                                        }
                                    }
                                    var12_28 = CollectionsKt.filterNotNull(Internal36);
                                    try {
                                        try {
                                            ReflectionUtil157 = var12_28;
                                            if (var11_16 != null) break block29;
                                            if (!ReflectionUtil157.isEmpty()) break block30;
                                        }
                                        catch (NoSuchElementException RenderUtil08) {
                                            throw new NoSuchElementException();
                                        }
                                        return false;
                                    }
                                    catch (NoSuchElementException ItemUtil10) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                ReflectionUtil157 = var12_28;
                            }
                            var14_11 = ReflectionUtil157;
                            var15_13 = false;
                            var16_15 = var14_11.iterator();
                            try {
                                try {
                                    v10 = var16_15;
                                    if (var11_16 != null) break block31;
                                    if (v10.hasNext()) break block32;
                                }
                                catch (NoSuchElementException v11) {
                                    throw new NoSuchElementException();
                                }
                                throw new NoSuchElementException();
                            }
                            catch (NoSuchElementException v12) {
                                throw new NoSuchElementException();
                            }
                        }
                        v10 = var16_15.next();
                    }
                    var17_18 = v10;
                    try {
                        try {
                            v13 = var16_15;
                            if (var11_16 != null) break block33;
                            if (v13.hasNext()) break block34;
                        }
                        catch (NoSuchElementException v14) {
                            throw new NoSuchElementException();
                        }
                        v15 = var17_18;
                        break block35;
                    }
                    catch (NoSuchElementException v16) {
                        throw new NoSuchElementException();
                    }
                }
                v13 = var17_18;
            }
            var18_19 = (ReflectionUtil121)v13;
            var19_21 = 0;
            var18_20 = var18_19.V();
            block19: while (true) {
                var19_22 = var16_15.next();
                var20_24 = (ReflectionUtil121)var19_22;
                var21_25 = false;
                var20_23 = var20_24.V();
                if (var18_20 <= var20_23) ** GOTO lbl135
                v17 /* !! */  = var19_22;
                block20: while (true) {
                    var17_18 = v17 /* !! */ ;
                    do {
                        var18_20 = var20_23;
lbl135:
                        // WatermarkWidget sources

                        if (var16_15.hasNext()) continue block19;
                        v17 /* !! */  = var11_16;
                        if (var1Fixall <= 0L) continue block20;
                    } while (v17 /* !! */  != null);
                    break;
                }
                break;
            }
            v15 = var17_18;
        }
        var13_9 = ((ReflectionUtil121)v15).V();
        for (ReflectionUtil121 var15_14 : var12_28) {
            v18 = this.d((char)var5_3, var15_14, var6_4, (char)var7_5);
            while (v18 != 0) {
                v18 = var15_14.V();
                if (var1Fixall < 0L) continue;
                v19 = var11_16;
                while (v19 == null) {
                    block36: {
                        block37: {
                            try {
                                try {
                                    v19 = var11_16;
                                    if (var1Fixall <= 0L) continue;
                                    if (v19 != null) break block36;
                                    if (v18 == var13_9) break block37;
                                }
                                catch (NoSuchElementException v20) {
                                    throw new NoSuchElementException();
                                }
                                1153019043375312797L ^ var1Fixall;
                                EntityUtil17.G(var15_14.V(), 0, var8_6, null, false, 14, var9_7, null);
                                5316601428138440466L ^ var1Fixall;
                                EntityUtil17.G(var13_9, 0, var8_6, null, false, 14, var9_7, null);
                                8108045171661570141L ^ var1Fixall;
                                EntityUtil17.G(var15_14.V(), 0, var8_6, null, true, 6, var9_7, null);
                            }
                            catch (NoSuchElementException v21) {
                                throw new NoSuchElementException();
                            }
                        }
                        v22 = true;
                    }
                    return v22;
                }
            }
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean d(char var1Fixall, ReflectionUtil121 var2_2, int var3_3, char var4_4) {
        block36: {
            block39: {
                block43: {
                    block40: {
                        block44: {
                            block41: {
                                block42: {
                                    block38: {
                                        block37: {
                                            block34: {
                                                block31: {
                                                    block35: {
                                                        block32: {
                                                            block33: {
                                                                block30: {
                                                                    block29: {
                                                                        var5_5 = ((long)var1Fixall << 48 | (long)var3_3 << 32 >>> 16 | (long)var4_4 << 48 >>> 48) ^ Quiver.b;
                                                                        EnumHolder135 = var5_5 ^ 67683655897378L;
                                                                        var7_6 = (int)(EnumHolder135 >>> 48);
                                                                        var8_7 = (int)(EnumHolder135 << 16 >>> 48);
                                                                        var9_8 = (int)(EnumHolder135 << 32 >>> 32);
                                                                        var10_9 = ReflectionInterop.a("A", (long)2512935773552193897L, (long)var5_5);
                                                                        try {
                                                                            try {
                                                                                if (var10_9 != null || (Proxy = var2_2.T()) == null) break block29;
                                                                            }
                                                                            catch (NoSuchElementException ShaderManager) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            Internal36 = Proxy.getEffectType();
                                                                            break block30;
                                                                        }
                                                                        catch (NoSuchElementException ReflectionUtil156) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                    }
                                                                    Internal36 = null;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            block45: {
                                                                                EnumHolder136 = Intrinsics.areEqual(Internal36, StatusEffects.STRENGTH);
                                                                                if (var3_3 < 0) break block45;
                                                                                if (EnumHolder136 == 0) ** GOTO lbl80
                                                                                if (var1Fixall < '\u0000') break block31;
                                                                                EnumHolder136 = (short)var7_6;
                                                                            }
                                                                            if ((EnumHolder137 = Mc.H((short)EnumHolder136, (short)((short)var8_7), (int)var9_8).player) == null) break block31;
                                                                        }
                                                                        catch (NoSuchElementException ReflectionUtil157) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        RenderUtil08 = EnumHolder137.hasStatusEffect(StatusEffects.STRENGTH);
                                                                        if (var10_9 != null) break block32;
                                                                    }
                                                                    catch (NoSuchElementException ItemUtil10) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    if (RenderUtil08) break block33;
                                                                }
                                                                catch (NoSuchElementException v10) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                RenderUtil08 = true;
                                                                break block32;
                                                            }
                                                            RenderUtil08 = false;
                                                        }
                                                        try {
                                                            if (var1Fixall < '\u0000') break block34;
                                                            if (!RenderUtil08) break block35;
                                                            RenderUtil08 = true;
                                                            break block34;
                                                        }
                                                        catch (NoSuchElementException v11) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    RenderUtil08 = false;
                                                    break block34;
                                                }
                                                RenderUtil08 = false;
                                            }
                                            try {
                                                try {
                                                    if (var1Fixall < '\u0000') break block36;
                                                    if (RenderUtil08) ** GOTO lbl147
lbl80:
                                                    // WatermarkWidget sources

                                                    if (var3_3 <= 0 || (v12 = var2_2.T()) == null) break block37;
                                                }
                                                catch (NoSuchElementException v13) {
                                                    throw new NoSuchElementException();
                                                }
                                                v14 = v12.getEffectType();
                                                break block38;
                                            }
                                            catch (NoSuchElementException v15) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        v14 = null;
                                    }
                                    try {
                                        try {
                                            try {
                                                v16 = Intrinsics.areEqual(v14, StatusEffects.SPEED);
                                                if (var3_3 >= 0) {
                                                    if (v16 == 0) break block39;
                                                    if (var1Fixall < '\u0000') break block40;
                                                    v16 = (short)var7_6;
                                                }
                                                if ((v17 = Mc.H((short)v16, (short)((short)var8_7), (int)var9_8).player) == null) break block40;
                                            }
                                            catch (NoSuchElementException v18) {
                                                throw new NoSuchElementException();
                                            }
                                            RenderUtil08 = v17.hasStatusEffect(StatusEffects.SPEED);
                                            if (var10_9 != null) break block41;
                                        }
                                        catch (NoSuchElementException v19) {
                                            throw new NoSuchElementException();
                                        }
                                        if (RenderUtil08) break block42;
                                    }
                                    catch (NoSuchElementException v20) {
                                        throw new NoSuchElementException();
                                    }
                                    RenderUtil08 = true;
                                    break block41;
                                }
                                RenderUtil08 = false;
                            }
                            try {
                                if (var1Fixall < '\u0000') break block43;
                                if (!RenderUtil08) break block44;
                                RenderUtil08 = true;
                                break block43;
                            }
                            catch (NoSuchElementException v21) {
                                throw new NoSuchElementException();
                            }
                        }
                        RenderUtil08 = false;
                        break block43;
                    }
                    RenderUtil08 = false;
                }
                try {
                    if (var4_4 <= '\u0000') break block36;
                    if (!RenderUtil08) break block39;
lbl147:
                    // WatermarkWidget sources

                    RenderUtil08 = true;
                    break block36;
                }
                catch (NoSuchElementException v22) {
                    throw new NoSuchElementException();
                }
            }
            RenderUtil08 = false;
        }
        return RenderUtil08;
    }

    private static final Unit R() {
        long l10;
        long l11 = l10 = b ^ 0x79C4E75ECA0FL;
        long l12 = l11 ^ 0x2BE93892B12FL;
        long l13 = l11 ^ 0x2323036B90B1L;
        VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Mc.f(l12).getHorizontalFacing()), l13);
        Mc.f(l12).stopUsingItem();
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Quiver.b = KeyCombiner.a(8056424238563697675L, 5800853169787815167L, MethodHandles.lookup().lookupClass()).a(171079489148906L);
                    var20 = Quiver.b ^ 34441961789371L;
                    var22Fixall = var20 ^ 30910973656042L;
                    Quiver.e = new HashMap<K, V>(13);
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
                    var18_4 = new String[3];
                    var16_5 = 0;
                    var15_6 = "I\b\u00d9s\u00c7o\u00e0vA\u0090V\u008da\u00e6\u00bf\u001c\u0006\u00d5vU\u0096Y9\u008e\u00ef\u00b3\u00b0\u0011)4\u0016M\"\u00d2-Y\u00c5T\u0010\u00f6\u0010\u00fb\u00bc\b\u00e0\u00c2\u008bL\u009dX\u0086'\u00ac+\u00c9\u00b1\u0088\u0018\u00f4\u00b5V\u00db\u00c7,\u0010\u0007\u00dd\u0089&B0\u00fe\u00bac\u000b\u00a6\u00d7\u008a\u00d7\u00a1\u0016\u00b3";
                    var17_7 = "I\b\u00d9s\u00c7o\u00e0vA\u0090V\u008da\u00e6\u00bf\u001c\u0006\u00d5vU\u0096Y9\u008e\u00ef\u00b3\u00b0\u0011)4\u0016M\"\u00d2-Y\u00c5T\u0010\u00f6\u0010\u00fb\u00bc\b\u00e0\u00c2\u008bL\u009dX\u0086'\u00ac+\u00c9\u00b1\u0088\u0018\u00f4\u00b5V\u00db\u00c7,\u0010\u0007\u00dd\u0089&B0\u00fe\u00bac\u000b\u00a6\u00d7\u008a\u00d7\u00a1\u0016\u00b3".length();
                    var14_8 = 40;
                    var13_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl24:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = Quiver.b(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(Internal36, Internal36 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                Quiver.c = var18_4;
                Quiver.d = new String[3];
                Quiver.i = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[6];
                var3_14 = 0;
                var4_15 = "\u0000\u00c8\f&v_\u00ae\u009b\u00ed\u00bb\u0000\u008d\u00d7\"[OI\f\u00d3v\u00a3-\u008b\u0001/4\t\u0098E=\b\u00cf";
                var5_16 = "\u0000\u00c8\f&v_\u00ae\u009b\u00ed\u00bb\u0000\u008d\u00d7\"[OI\f\u00d3v\u00a3-\u008b\u0001/4\t\u0098E=\b\u00cf".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_13;
                    RenderUtil08 = var3_14++;
                    ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl60:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u0011a@:\u00ed.m\u00b0D\"\u00a9\u008f\u00b8H\u00ad\u00bc";
                    var5_16 = "\u0011a@:\u00ed.m\u00b0D\"\u00a9\u008f\u00b8H\u00ad\u00bc".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_13;
                        RenderUtil08 = var3_14++;
                        ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = ItemUtil10;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl86:
                // 1 sources

                ** continue;
            }
        }
        Quiver.f = var6_13;
        Quiver.g = new Integer[6];
        Quiver.I = new Quiver(var22Fixall);
    }

    private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
        return noSuchElementException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5836;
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
                throw new RuntimeException("su/catlean/Quiver", exception);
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
            Quiver.d[n11] = Quiver.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Quiver.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Quiver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2894;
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
                throw new RuntimeException("su/catlean/Quiver", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Quiver.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Quiver.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Quiver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Quiver.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Quiver.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

