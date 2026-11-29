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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.Offhand;
import su.catlean.HDhNpc;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class MainhandTotem
extends ModuleBase {
    @NotNull
    public static final MainhandTotem A;
    static final /* synthetic */ KProperty[] n;
    @NotNull
    private static final LambdaFn33 b;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final ReflectionUtil84 x;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private MainhandTotem(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1131CDE1C718L;
        long cfr_ignored_0 = 0x7106468C94613DB8L ^ l10;
        super(l11, "mainhand-totem", CategoryRegistry.N(), null, 4, null);
    }

    private final float L(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x65EC22FAE3CCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)b.k((short)n10, this, n[0], (short)n11, n12)).floatValue();
    }

    private final boolean t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3CA8B62F5D9AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, n[1], (short)n11, n12);
    }

    @Flow
    private final void n(PlayerUpdateEvent playerUpdateEvent) {
        block12: {
            float f10;
            long l10;
            long l11;
            block13: {
                int n10;
                long l12;
                block11: {
                    long l13;
                    long l14 = l13 = c ^ 0x2933EFD1FCE2L;
                    long l15 = l14 ^ 0x579C9DE602ECL;
                    int n11 = (int)(l15 >>> 48);
                    int n12 = (int)(l15 << 16 >>> 32);
                    int n13 = (int)(l15 << 48 >>> 48);
                    l12 = l14 ^ 0x7B209051B5CFL;
                    l11 = l14 ^ 0x4D7F5D747C50L;
                    l10 = l14 ^ 0x614B1B438BB1L;
                    long l16 = l14 ^ 0x7E2FE01DEDF3L;
                    long l17 = l14 ^ 0x15D4D48B002DL;
                    n10 = 63;
                    try {
                        try {
                            float f11 = this.h((short)n11, n12, n13) - this.L(l16);
                            f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                            if (n10 == 0) break block11;
                            if (f10 > 0) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        long cfr_ignoredFixall = 0x54D69AD3803A7A56L ^ l13;
                        f10 = (float)x.C(1000, l17);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                try {
                    try {
                        if (n10 == 0) break block13;
                        if (f10 == false) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    f10 = (float)Mc.f(l12).isUsingItem();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            try {
                if (f10 == false) {
                    this.d(l11, this.S(l10));
                    LambdaFn27.a();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void f(@NotNull ReceivePacket e) {
        block37: {
            EnumHolder135 = var2_2 = MainhandTotem.c ^ 28014750625787L;
            Proxy = EnumHolder135 ^ 114167804957173L;
            var4_3 = (int)(Proxy >>> 48);
            var5_4 = (int)(Proxy << 16 >>> 32);
            var6_5 = (int)(Proxy << 48 >>> 48);
            ShaderManager = EnumHolder135 ^ 47769100706659L;
            var7_6 = (int)(ShaderManager >>> 48);
            var8_7 = (int)(ShaderManager << 16 >>> 32);
            var9_8 = (int)(ShaderManager << 48 >>> 48);
            var10_9 = EnumHolder135 ^ 82917812479702L;
            var12_10 = EnumHolder135 ^ 137670947237705L;
            var14_11 = EnumHolder135 ^ 89070203050152L;
            Internal36 = EnumHolder135 ^ 114870246016673L;
            var16_12 = Internal36 >>> 32;
            var18_13 = (int)(Internal36 << 32 >>> 32);
            var19_14 = EnumHolder135 ^ 122199522955253L;
            var21_15 = EnumHolder135 ^ 86203190640362L;
            Intrinsics.checkNotNullParameter(e, "e");
            var32_16 = e.getPacket();
            var31_17 = 0;
            try {
                ReflectionUtil156 = HDhNpc.Z.q(var16_12, var18_13);
                if (var31_17 == 0) {
                    if (ReflectionUtil156 == 0) break block37;
                }
                ** GOTO lbl41
            }
            catch (Exception EnumHolder136) {
                throw new Exception();
            }
            try {
                block43: {
                    block42: {
                        block52: {
                            block40: {
                                block41: {
                                    block50: {
                                        block49: {
                                            block48: {
                                                block47: {
                                                    block38: {
                                                        block39: {
                                                            block44: {
                                                                ReflectionUtil156 = var32_16 instanceof EntitySpawnS2CPacket;
lbl41:
                                                                // 3 sources

                                                                if (var31_17 != 0) break block38;
                                                                if (ReflectionUtil156 == 0) break block39;
                                                                break block44;
                                                                catch (Exception EnumHolder137) {
                                                                    throw new Exception();
                                                                }
                                                            }
                                                            try {
                                                                block45: {
                                                                    ReflectionUtil156 = (int)Intrinsics.areEqual(((EntitySpawnS2CPacket)var32_16).getEntityType(), EntityType.END_CRYSTAL);
                                                                    if (var31_17 != 0) break block38;
                                                                    break block45;
                                                                    catch (Exception ReflectionUtil157) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                if (ReflectionUtil156 == 0) break block39;
                                                            }
                                                            catch (Exception RenderUtil08) {
                                                                throw new Exception();
                                                            }
                                                            3110417528762991889L ^ var2_2;
                                                            var23_18 = null;
                                                            var24_19 = 56;
                                                            var25_20 = false;
                                                            var26_21 = null;
                                                            var27_22 = false;
                                                            var28_23 = 3;
                                                            var29_24 = (PlayerEntity)Mc.f(var10_9);
                                                            var30_25 = new Vec3d(((EntitySpawnS2CPacket)var32_16).getX(), ((EntitySpawnS2CPacket)var32_16).getY(), ((EntitySpawnS2CPacket)var32_16).getZ());
                                                            cfr_temp_0 = this.h((short)var4_3, var5_4, var6_5) - CrystalDamageCalc.X(CrystalDamageCalc.O, var19_14, var30_25, var29_24, var28_23, var27_22, var26_21, var25_20, var24_19, var23_18) - this.L(var21_15);
                                                            ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                            if (var31_17 != 0) break block38;
                                                            try {
                                                                block46: {
                                                                    if (ReflectionUtil156 > 0) break block39;
                                                                    break block46;
                                                                    catch (Exception ItemUtil10) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                this.d(var12_10, this.S(var14_11));
                                                            }
                                                            catch (Exception v10) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        ReflectionUtil156 = var32_16 instanceof EntityStatusS2CPacket;
                                                    }
                                                    if (var31_17 != 0) break block40;
                                                    if (ReflectionUtil156 == 0) break block41;
                                                    break block47;
                                                    catch (Exception v11) {
                                                        throw new Exception();
                                                    }
                                                }
                                                ReflectionUtil156 = ((EntityStatusS2CPacket)var32_16).getStatus();
                                                if (var31_17 != 0) break block40;
                                                break block48;
                                                catch (Exception v12) {
                                                    throw new Exception();
                                                }
                                            }
                                            1372739323142316046L ^ var2_2;
                                            if (ReflectionUtil156 != 35) break block41;
                                            break block49;
                                            catch (Exception v13) {
                                                throw new Exception();
                                            }
                                        }
                                        ReflectionUtil156 = (int)Intrinsics.areEqual(((EntityStatusS2CPacket)var32_16).getEntity((World)Mc.i((char)var7_6, var8_7, (short)var9_8)), Mc.f(var10_9));
                                        if (var31_17 != 0) break block40;
                                        break block50;
                                        catch (Exception v14) {
                                            throw new Exception();
                                        }
                                    }
                                    try {
                                        block51: {
                                            if (ReflectionUtil156 == 0) break block41;
                                            break block51;
                                            catch (Exception v15) {
                                                throw new Exception();
                                            }
                                        }
                                        this.d(var12_10, this.S(var14_11));
                                    }
                                    catch (Exception v16) {
                                        throw new Exception();
                                    }
                                }
                                ReflectionUtil156 = var32_16 instanceof HealthUpdateS2CPacket;
                            }
                            if (var31_17 != 0) break block42;
                            if (ReflectionUtil156 == 0) break block37;
                            break block52;
                            catch (Exception v17) {
                                throw new Exception();
                            }
                        }
                        try {
                            block53: {
                                v18 = this;
                                if (var31_17 != 0) break block43;
                                break block53;
                                catch (Exception v19) {
                                    throw new Exception();
                                }
                            }
                            cfr_tempFixall = v18.h((short)var4_3, var5_4, var6_5) - this.L(var21_15);
                            ReflectionUtil156 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                        }
                        catch (Exception v20) {
                            throw new Exception();
                        }
                    }
                    if (ReflectionUtil156 > 0) break block37;
                    v18 = this;
                }
                v18.d(var12_10, this.S(var14_11));
            }
            catch (Exception var33_26) {
                8454628152999639387L ^ var2_2;
                System.out.println((Object)("Mainhand Totem Error: " + var33_26.getLocalizedMessage()));
            }
        }
        try {
            if (var31_17 != 0) {
                ReflectionInterop.a("A", (Object)new int[5], (long)2733880426981746251L, (long)var2_2);
            }
        }
        catch (Exception v21) {
            throw new Exception();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void d(long var1Fixall, int var3_2) {
        block24: {
            block25: {
                block26: {
                    block22: {
                        block23: {
                            block20: {
                                block21: {
                                    EnumHolder135 = var1Fixall = MainhandTotem.c ^ var1Fixall;
                                    var4_3 = EnumHolder135 ^ 81225024431314L;
                                    var6_4 = EnumHolder135 ^ 109988377611994L;
                                    var8_5 = EnumHolder135 ^ 23726609629880L;
                                    var10_6 = EnumHolder135 ^ 137818961673317L;
                                    Proxy = EnumHolder135 ^ 87325280961566L;
                                    var12_7 = (int)(Proxy >>> 56);
                                    var13_8 = (int)(Proxy << 8 >>> 32);
                                    var14_9 = (int)(Proxy << 40 >>> 40);
                                    var15_10 = ReflectionInterop.a("A", (long)-9140052987987071625L, (long)var1Fixall);
                                    try {
                                        try {
                                            ShaderManager = var3_2;
                                            if (var15_10 != false) break block20;
                                            if (ShaderManager != -1) break block21;
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new Exception();
                                        }
                                        return;
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new Exception();
                                    }
                                }
                                ShaderManager = (int)Mc.f(var8_5).isUsingItem();
                            }
                            try {
                                try {
                                    try {
                                        if (var15_10 != false) break block22;
                                        if (ShaderManager == 0) break block23;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new Exception();
                                    }
                                    ShaderManager = (int)this.t(var4_3);
                                    EnumHolder137 /* !! */  = var15_10;
                                    if (var1Fixall > 0L) {
                                        if (EnumHolder137 /* !! */  != false) break block22;
                                    }
                                    ** GOTO lbl78
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new Exception();
                                }
                                if (ShaderManager == 0) break block23;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new Exception();
                            }
                            return;
                        }
                        try {
                            ItemUtil10 = ItemUtil.I;
                            v10 = var15_10;
                            if (var1Fixall <= 0L) break block24;
                            if (v10 != false) break block25;
                            v11 = Items.TOTEM_OF_UNDYING;
                            Intrinsics.checkNotNullExpressionValue(v11, (String)MainhandTotem.b("t", (int)15544, (long)(8441430939257831646L ^ var1Fixall)));
                            ShaderManager = ItemUtil10.P(var6_4, v11);
                        }
                        catch (NumberFormatException v12) {
                            throw new Exception();
                        }
                    }
                    try {
                        try {
                            block27: {
                                if (var1Fixall < 0L) break block27;
                                EnumHolder137 /* !! */  = (CallSite)true;
lbl78:
                                // WatermarkWidget sources

                                if (ShaderManager > EnumHolder137 /* !! */ ) break block26;
                                ShaderManager = (int)Offhand.t.Z(var10_6);
                            }
                            if (ShaderManager == 0) break block26;
                        }
                        catch (NumberFormatException v13) {
                            throw new Exception();
                        }
                        return;
                    }
                    catch (NumberFormatException v14) {
                        throw new Exception();
                    }
                }
                ItemUtil10 = ItemUtil.I;
            }
            v10 = (byte)var12_7;
        }
        ItemUtil10.W(v10, var3_2, var13_8, var14_9);
    }

    private final int S(long l10) {
        int n10;
        block8: {
            SearchInvResult s12;
            block10: {
                SearchInvResult s13;
                block11: {
                    long l11 = l10 = c ^ l10;
                    long l12 = l11 ^ 0x68411FBCD9DL;
                    long l13 = l11 ^ 0x39A00E147559L;
                    CallSite callSite = ReflectionInterop.a("A", (long)8559423210917960342L, (long)l10);
                    Item[] itemArray = new Item[1];
                    Intrinsics.checkNotNullExpressionValue(Items.TOTEM_OF_UNDYING, (String)((Object)MainhandTotem.b("t", (int)27239, (long)(0x3A6CB152916B21E5L ^ l10))));
                    s13 = ItemUtil.I.b(itemArray, l12);
                    CallSite callSite2 = callSite;
                    try {
                        block9: {
                            try {
                                try {
                                    try {
                                        n10 = s13.y();
                                        if (callSite2 != false) break block8;
                                        if (n10 == 0) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    s12 = s13;
                                    if (callSite2 != false) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                if (s12.I() != Mc.f(l13).getInventory().getSelectedSlot()) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        n10 = -1;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                s12 = s13;
            }
            n10 = s12.I();
        }
        return n10;
    }

    private final float h(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0xF7788B1FC04L;
        return Mc.f(l11).getHealth() + Mc.f(l11).getAbsorptionAmount();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MainhandTotem.c = KeyCombiner.a(1211369012125034234L, 6596831549677838756L, MethodHandles.lookup().lookupClass()).a(73212885167191L);
                        EnumHolder135 = var20 = MainhandTotem.c ^ 91748427871318L;
                        var22Fixall = EnumHolder135 ^ 22676313565234L;
                        var24_2 = EnumHolder135 ^ 118030175200198L;
                        var26_3 = EnumHolder135 ^ 69659602870225L;
                        MainhandTotem.f = new HashMap<K, V>(13);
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
                        var18_6 = new String[10];
                        var16_7 = 0;
                        var15_8 = "w\u00bf\u00dd\u00e0\u008c{5;\u00d7c\u00a8bM\u00013L(%WatermarkWidget\u00d2)?\u0010\u00f2.\u00b4\u008cafX\u00045\u00ed\u00c3u\u00d3\u00dc%\u00e2\u00d4\u009b\u00d8C\u00a5e\u0089EV\u00d20\u00c2\u001f\u00c2\u00ab\u00c1M?(E'(Ic\u00b1\u001b9V7\u009a<,\u00c5\u00b3>\u0010Hi\u0006\u00e3\u00f9\u00b0\u00e1[\u00b2\u0099g\u00d8\u0087\u0003\u00f5R\u00ebJ\u0081$\u0005\u00ae\u00fa(\u00ef\u00b4\u00a7\u00d1\u00df\u00df\u00d6\u00c8)\u00e5\u00cd\u00a4\u009c\u001b\u00ea<5\u00d5P\u001f\u00d2\u00a9\u008d:/+\u00ff&)j\u00a5\u00ec{\u0085\u00ae\u0007\u00c2\u00be\u009a\u008d0j\u00c4b&\u0019l\u00a1W\u00ce\u0017\u00d1\u00e1a/V\u00da\u00bb\u0090\u00c8I|\u00db\u00a9@\u00d6\u00ba9\u00cc!K8|\u00fe\u00feh\u0000\u0083K\u0085\u00d3>d\u00c3}\u00b64\u00c8\u000f\u0010\u00c2Y0@!\u00e6\u00f5\u00e8w\u00e9\u00cc+~6\u00c7\u009f \u0096\r\u008c\u009e\u001c\u00ce\"\u00b1\u00a2\u009c\u00bb\u001d\u00c8\t\u00ac\u009e\u00bf\u00f6\u00ec\u00b4\u007fM\u00c7}\u0094W%\u0017IXk\u00ef \u008cV\u00df\u00f0\u00fb\u009d_\u001e\u00ea`\u0002\u00e1\u0000\u00a3\u00e1k\u00856G\u000b\u00f9\\\u00a1C\u00e43\u0005\u00d7\u00fb%\u0006\u008b";
                        var17_9 = "w\u00bf\u00dd\u00e0\u008c{5;\u00d7c\u00a8bM\u00013L(%WatermarkWidget\u00d2)?\u0010\u00f2.\u00b4\u008cafX\u00045\u00ed\u00c3u\u00d3\u00dc%\u00e2\u00d4\u009b\u00d8C\u00a5e\u0089EV\u00d20\u00c2\u001f\u00c2\u00ab\u00c1M?(E'(Ic\u00b1\u001b9V7\u009a<,\u00c5\u00b3>\u0010Hi\u0006\u00e3\u00f9\u00b0\u00e1[\u00b2\u0099g\u00d8\u0087\u0003\u00f5R\u00ebJ\u0081$\u0005\u00ae\u00fa(\u00ef\u00b4\u00a7\u00d1\u00df\u00df\u00d6\u00c8)\u00e5\u00cd\u00a4\u009c\u001b\u00ea<5\u00d5P\u001f\u00d2\u00a9\u008d:/+\u00ff&)j\u00a5\u00ec{\u0085\u00ae\u0007\u00c2\u00be\u009a\u008d0j\u00c4b&\u0019l\u00a1W\u00ce\u0017\u00d1\u00e1a/V\u00da\u00bb\u0090\u00c8I|\u00db\u00a9@\u00d6\u00ba9\u00cc!K8|\u00fe\u00feh\u0000\u0083K\u0085\u00d3>d\u00c3}\u00b64\u00c8\u000f\u0010\u00c2Y0@!\u00e6\u00f5\u00e8w\u00e9\u00cc+~6\u00c7\u009f \u0096\r\u008c\u009e\u001c\u00ce\"\u00b1\u00a2\u009c\u00bb\u001d\u00c8\t\u00ac\u009e\u00bf\u00f6\u00ec\u00b4\u007fM\u00c7}\u0094W%\u0017IXk\u00ef \u008cV\u00df\u00f0\u00fb\u009d_\u001e\u00ea`\u0002\u00e1\u0000\u00a3\u00e1k\u00856G\u000b\u00f9\\\u00a1C\u00e43\u0005\u00d7\u00fb%\u0006\u008b".length();
                        var14_10 = 16;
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
                            var18_6[var16_7++] = MainhandTotem.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00ba\u00d2t\u00ea\u009b,\u00c6/\u001ds5Ax\"_\b\u00d1Q!\u00fa\u0016\u00d0\u001a7\u00b5\u008e\u008d\u001c>g\u001c\u00e4#\u00a2\u00a8la\u00db\u0006\u00e9 9ZDQ>\u00e6\u0011\u00da\u0096w{>p\u00b1_C \u00de\u0093\u00ac|\u00ae\u00dc\u00dd\u0013/g}\u00be\u00b9S\u00ab";
                            var17_9 = "\u00ba\u00d2t\u00ea\u009b,\u00c6/\u001ds5Ax\"_\b\u00d1Q!\u00fa\u0016\u00d0\u001a7\u00b5\u008e\u008d\u001c>g\u001c\u00e4#\u00a2\u00a8la\u00db\u0006\u00e9 9ZDQ>\u00e6\u0011\u00da\u0096w{>p\u00b1_C \u00de\u0093\u00ac|\u00ae\u00dc\u00dd\u0013/g}\u00be\u00b9S\u00ab".length();
                            var14_10 = 40;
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
                            var18_6[var16_7++] = MainhandTotem.b(var19_12).intern();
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
                MainhandTotem.d = var18_6;
                MainhandTotem.e = new String[10];
                MainhandTotem.k = new HashMap<K, V>(13);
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
                var6_15 = new long[5];
                var3_16 = 0;
                var4_17 = "T\t\t\u0084\u0002\u00f1+\u0018+gI\u00a9e\u00fc\u00dcX\u009cs\u00b7\u00c2\u00ab\u0007\u00ea^";
                var5_18 = "T\t\t\u0084\u0002\u00f1+\u0018+gI\u00a9e\u00fc\u00dcX\u009cs\u00b7\u00c2\u00ab\u0007\u00ea^".length();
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
                    var4_17 = "K@\u00b9\u00de\u0087\u0018z-z\u0087\u00dd\u001chf\u00cfl";
                    var5_18 = "K@\u00b9\u00de\u0087\u0018z-z\u0087\u00dd\u001chf\u00cfl".length();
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
        MainhandTotem.g = var6_15;
        MainhandTotem.i = new Integer[5];
        var28_23 = new KProperty[WatermarkWidget];
        2597252923365649382L ^ var20;
        5209850185469801251L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(MainhandTotem.class, "hp", "getHp()F", 0));
        585837665971642940L ^ var20;
        7609610691629726242L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(MainhandTotem.class, "pauseOnEating", "getPauseOnEating()Z", 0));
        MainhandTotem.n = var28_23;
        MainhandTotem.A = new MainhandTotem(var22Fixall);
        3258097200319469941L ^ var20;
        7273187004549398899L ^ var20;
        MainhandTotem.b = SettingFactory.g(MainhandTotem.A, "hp", 16.0f, RangesKt.rangeTo(0.0f, 36.0f), null, null, 24, var24_2, null);
        630827650951261618L ^ var20;
        1556516802549231204L ^ var20;
        MainhandTotem.C = SettingFactory.R(MainhandTotem.A, "pause-while-eating", false, null, null, 12, var26_3, null);
        MainhandTotem.x = new ReflectionUtil84();
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3CD0;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MainhandTotem", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            MainhandTotem.e[n11] = MainhandTotem.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MainhandTotem.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MainhandTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2C47;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/MainhandTotem", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MainhandTotem.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MainhandTotem.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MainhandTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MainhandTotem.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MainhandTotem.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

