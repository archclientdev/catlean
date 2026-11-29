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
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.Notifications;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.Internal14;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder137;

public final class EntityUtil26
implements Internal14 {
    @NotNull
    public static final EntityUtil26 Z;
    private static boolean T;
    private static float G;
    private static float l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil26() {
    }

    public final boolean Z() {
        return T;
    }

    public final void m(boolean bl2) {
        T = bl2;
    }

    public final float m() {
        return G;
    }

    public final void x(float f10) {
        G = f10;
    }

    public final float b() {
        return l;
    }

    public final void e(float f10) {
        l = f10;
    }

    @Override
    public void m(char a10, @NotNull PreSyncEvent e10, long a11) {
        block13: {
            ClientPlayerEntity clientPlayerEntity;
            int n10;
            int n11;
            int n12;
            block15: {
                CallSite callSite;
                int n13;
                int n14;
                int n15;
                int n16;
                long l10;
                long l11;
                long l12;
                block14: {
                    CallSite callSite2;
                    block12: {
                        long l13 = l12 = (long)a10 << 48 | a11 << 16 >>> 16;
                        long l14 = l13 ^ 0x7EC162F576DEL;
                        n12 = (int)(l14 >>> 48);
                        n11 = (int)(l14 << 16 >>> 32);
                        n10 = (int)(l14 << 48 >>> 48);
                        l11 = l13 ^ 0x1126CAD705DCL;
                        l10 = l13 ^ 0x1EDAB070336BL;
                        long l15 = l13 ^ 0x2DA8875EB078L;
                        n16 = (int)(l15 >>> 32);
                        n15 = (int)(l15 << 32 >>> 40);
                        n14 = (int)(l15 << 56 >>> 56);
                        Intrinsics.checkNotNullParameter(e10, "e");
                        CallSite callSite3 = ReflectionInterop.a("A", (long)3474368429188696727L, (long)l12);
                        ItemStack itemStack = Mc.f(l10).getEquippedStack(EquipmentSlot.CHEST);
                        Intrinsics.checkNotNullExpressionValue(itemStack, (String)((Object)EntityUtil26.a("f", (int)4720, (long)(0xBEBA2BD4C879DA0L ^ l12))));
                        ItemStack itemStack2 = itemStack;
                        callSite2 = callSite3;
                        try {
                            try {
                                n13 = itemStack2.isOf(Items.ELYTRA);
                                if (callSite2 == null) break block12;
                                if (n13 == 0) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.f(l10).setPitch(l);
                            n13 = itemStack2.getDamage();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                callSite = EntityUtil26.b("k", (int)24598, (long)(0x6BA64C7F1B86EC34L ^ l12));
                                if (a10 < '\u0000' || callSite2 == null) break block14;
                                if (n13 <= callSite) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            clientPlayerEntity = Mc.f(l10);
                            if (callSite2 == null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n13 = clientPlayerEntity.age;
                        callSite = EntityUtil26.b("k", (int)29584, (long)(0x3EB63D4C53897FB3L ^ l12));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n13 % callSite != 0) break block13;
                    Notifications.m(Notifications.e, n16, (String)((Object)EntityUtil26.a("f", (int)15110, (long)(0x601D208E465EB4D4L ^ l12))), n15, FlightEngine.k.O((String)((Object)EntityUtil26.a("f", (int)4664, (long)(0x3C7DD92DBF869DE9L ^ l12))), new Object[0], l11), WatermarkWidget, EnumHolder137.WARNING, null, (int)EntityUtil26.b("k", (int)18431, (long)(0x7ED438BCE643CBDEL ^ l12)), null, (byte)n14);
                    clientPlayerEntity = Mc.f(l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
            boolean bl2 = false;
            Mc.i((char)n12, n11, (short)n10).playSound((Entity)clientPlayerEntity2, clientPlayerEntity2.getX(), clientPlayerEntity2.getY(), clientPlayerEntity2.getZ(), (RegistryEntry)SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.AMBIENT, 10.0f, 1.0f, 0L);
        }
    }

    @Override
    public void i(long a10, @NotNull PreElytraEvent e10) {
        long l10 = a10 ^ 0x474E4AE917F7L;
        Intrinsics.checkNotNullParameter(e10, "e");
        FlightEngine.k.A(Mc.f(l10).getPitch());
        Mc.f(l10).setPitch(l);
    }

    @Override
    public void p(@NotNull AfterElytraEvent e10, long a10) {
        long l10 = a10 ^ 0x6156F66202A8L;
        Intrinsics.checkNotNullParameter(e10, "e");
        Mc.f(l10).setPitch(FlightEngine.k.Na());
    }

    @Override
    public void T(@NotNull MoveEvent e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void y(long a10, @NotNull AfterSendPacket event) {
        Intrinsics.checkNotNullParameter(event, (String)((Object)EntityUtil26.a("f", (int)15490, (long)(0x53ED557301F771F5L ^ a10))));
    }

    @Override
    public void D(long a10, @NotNull ReceivePacket e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void n(int a10, @NotNull PlayerUpdateEvent e10, char a11, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
        long l11 = l10 ^ 0x4A182D6918CBL;
        Intrinsics.checkNotNullParameter(e10, "e");
        l = this.X(l11);
    }

    @Override
    public void l(long l10) {
        double d10;
        block4: {
            block5: {
                long l11 = l10;
                long l12 = l11 ^ 0x79F3B88CBB44L;
                long l13 = l11 ^ 0x523E2E6A8101L;
                int n10 = (int)(l13 >>> 32);
                int n11 = (int)(l13 << 32 >>> 48);
                int n12 = (int)(l13 << 48 >>> 48);
                long l14 = l11 ^ 0xFCA905A9E15L;
                int n13 = (int)(l14 >>> 32);
                int n14 = (int)(l14 << 32 >>> 48);
                int n15 = (int)(l14 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-5181382005570190664L, (long)l10);
                try {
                    try {
                        double d11 = Mc.f(l12).getY() - (double)FlightEngine.k.jN(n13, (short)n14, n15);
                        d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                        if (callSite == null) break block4;
                        if (d10 >= 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    FlightEngine.k.j1(n10, (char)n11, (char)n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            d10 = 0.0;
        }
        T = d10;
    }

    @Override
    public void y(long l10) {
    }

    @Override
    public void B(long a10, @NotNull FireWorkVelocityEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void o(@NotNull SetPoseEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void n(@NotNull ReceivePacket e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final float X(long var1Fixall) {
        block39: {
            block40: {
                block38: {
                    block35: {
                        block36: {
                            block32: {
                                block33: {
                                    block34: {
                                        EnumHolder135 = var1Fixall = EntityUtil26.a ^ var1Fixall;
                                        Proxy = EnumHolder135 ^ 58005459294086L;
                                        var3_2 = (int)(Proxy >>> 48);
                                        var4_3 = (int)(Proxy << 16 >>> 32);
                                        var5_4 = (int)(Proxy << 48 >>> 48);
                                        var6_5 = EnumHolder135 ^ 93297969107507L;
                                        ShaderManager = EnumHolder135 ^ 38360644630370L;
                                        var8_6 = (int)(ShaderManager >>> 32);
                                        var9_7 = (int)(ShaderManager << 32 >>> 48);
                                        var10_8 = (int)(ShaderManager << 48 >>> 48);
                                        Internal36 = EnumHolder135 ^ 43347124370129L;
                                        var11_9 = (int)(Internal36 >>> 48);
                                        var12_10 = Internal36 << 16 >>> 16;
                                        var14_11 = ReflectionInterop.a("A", (long)-7967107787737961521L, (long)var1Fixall);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                cfr_temp_0 = Mc.f(var6_5).getY() - (double)FlightEngine.k.jN(var8_6, (short)var9_7, var10_8);
                                                                ReflectionUtil156 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                if (var14_11 == null) break block32;
                                                                if (ReflectionUtil156 < 0) {
                                                                }
                                                                ** GOTO lbl107
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            cfr_tempFixall = MovementEngine.v.h() * 72.0f - 25.0f;
                                                            EnumHolder137 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                            if (var14_11 == null) break block33;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (EnumHolder137 >= 0) break block34;
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = (int)EntityUtil26.T;
                                                    ItemUtil10 = var14_11;
                                                    if (var1Fixall >= 0L) {
                                                        if (ItemUtil10 == null) break block33;
                                                    }
                                                    ** GOTO lbl80
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                                if (EnumHolder137 != 0) break block34;
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new NumberFormatException();
                                            }
                                            EntityUtil26.T = true;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder137 = (cfr_temp_2 = MovementEngine.v.h() * 72.0f - 150.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    ItemUtil10 = var14_11;
lbl80:
                                                    // WatermarkWidget sources

                                                    if (ItemUtil10 == null) break block35;
                                                    if (EnumHolder137 <= 0) break block36;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder137 = (int)EntityUtil26.T;
                                                if (var1Fixall <= 0L || var14_11 == null) break block35;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                            if (EnumHolder137 == 0) break block36;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        EntityUtil26.T = false;
                                        if (var14_11 != null) break block36;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
lbl107:
                                    // WatermarkWidget sources

                                    ReflectionUtil156 = (double)true;
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                            }
                            EntityUtil26.T = ReflectionUtil156;
                        }
                        EnumHolder137 = EntityUtil26.T;
                    }
                    try {
                        block37: {
                            try {
                                if (EnumHolder137 == 0) break block37;
                                EntityUtil26.G += 3.0f;
                                if (var14_11 != null) break block38;
                            }
                            catch (NumberFormatException v18) {
                                throw new NumberFormatException();
                            }
                        }
                        EntityUtil26.G -= 3.0f;
                    }
                    catch (NumberFormatException v19) {
                        throw new NumberFormatException();
                    }
                }
                v20 = Mc.i((char)var3_2, var4_3, (short)var5_4).raycast(new RaycastContext(Mc.f(var6_5).getEyePos(), Mc.f(var6_5).getEyePos().add(Mc.f((long)var6_5).getVelocity().x * 10.0, Mc.f((long)var6_5).getVelocity().y * 10.0, Mc.f((long)var6_5).getVelocity().z * 10.0), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(var6_5)));
                Intrinsics.checkNotNullExpressionValue(v20, (String)EntityUtil26.a("f", (int)12235, (long)(3187871187967967556L ^ var1Fixall)));
                var15_12 = v20;
                try {
                    try {
                        if (var14_11 == null) break block39;
                        if (var15_12.getType() != HitResult.Type.BLOCK) break block40;
                    }
                    catch (NumberFormatException v21) {
                        throw new NumberFormatException();
                    }
                    Mc.f(var6_5).setPitch(-33.0f);
                    FlightEngine.h(FlightEngine.k, (short)var11_9, null, 1, var12_10, null);
                }
                catch (NumberFormatException v22) {
                    throw new NumberFormatException();
                }
            }
            EntityUtil26.G = Math.clamp(EntityUtil26.G, -40.0f, 40.0f);
        }
        return EntityUtil26.G;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EntityUtil26.a = KeyCombiner.a(5316816305597417823L, 2147716963462212942L, MethodHandles.lookup().lookupClass()).a(41400416440874L);
                        EntityUtil26.d = new HashMap<K, V>(13);
                        var11 = EntityUtil26.a ^ 131512033513752L;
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
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "X\u0084\u00f6\u0092\u00b9\u00ce\u0080\u009c\u00ce\u00d4\u00a2*\u00e9\u00f4\u00f9@\u0010\u00a6\u0095+\u00c6\u00ef\u00a0\u00e7\u00f4\u0015\u007f\u0085\u00b8\u00c2\u00a3\u00be\u00a9(\u00fd\u00fb\u0094\u00cbz\u00f0\u00b0\u00ca\u00e2\u00a6\u00d7\u001c\u00a0\u00d6)\u000b7\u00a9\u0013\u00bf\u00a1\u00e9\u00c1d\u00d20\u0098M\u0002\u00c4(w%\u00b8Arx\u00ec\u00ebQ";
                        var19_6 = "X\u0084\u00f6\u0092\u00b9\u00ce\u0080\u009c\u00ce\u00d4\u00a2*\u00e9\u00f4\u00f9@\u0010\u00a6\u0095+\u00c6\u00ef\u00a0\u00e7\u00f4\u0015\u007f\u0085\u00b8\u00c2\u00a3\u00be\u00a9(\u00fd\u00fb\u0094\u00cbz\u00f0\u00b0\u00ca\u00e2\u00a6\u00d7\u001c\u00a0\u00d6)\u000b7\u00a9\u0013\u00bf\u00a1\u00e9\u00c1d\u00d20\u0098M\u0002\u00c4(w%\u00b8Arx\u00ec\u00ebQ".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = EntityUtil26.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "j3\u00af\u00ff\u00bf\u0094#\u00e2\u00b29i\u009f\u0085\u00e0\u00d4&d\u0007b[\u00dd\u001d\u00f1\u001f\u00a6\u00be\u00d8\u00ae\u000e\u0004v\u00ea8K\u00a4?\u008c\u00c6\u0012\u00cb I9$\u0098\u00f2\u0015\u0004\u00eet_\u00a5\u00db\u00a7\u008c\u00bb\r7\u00b9\u00edN\u0004_\u00c6\u00c2\u001cr\u00fd\\\u00d2\u00f7#\u00e1";
                            var19_6 = "j3\u00af\u00ff\u00bf\u0094#\u00e2\u00b29i\u009f\u0085\u00e0\u00d4&d\u0007b[\u00dd\u001d\u00f1\u001f\u00a6\u00be\u00d8\u00ae\u000e\u0004v\u00ea8K\u00a4?\u008c\u00c6\u0012\u00cb I9$\u0098\u00f2\u0015\u0004\u00eet_\u00a5\u00db\u00a7\u008c\u00bb\r7\u00b9\u00edN\u0004_\u00c6\u00c2\u001cr\u00fd\\\u00d2\u00f7#\u00e1".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = EntityUtil26.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                EntityUtil26.b = var20_3;
                EntityUtil26.c = new String[5];
                EntityUtil26.g = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00ec\u0005Wz\u001bY\u00a3\u00fd\u00ee\u0092\u00b0\u009a\u0085\u00f8K\u00e1\u009abJ\u00b8\u00ba\u00f3\u00f9\u00e2";
                var5_15 = "\u00ec\u0005Wz\u001bY\u00a3\u00fd\u00ee\u0092\u00b0\u009a\u0085\u00f8K\u00e1\u009abJ\u00b8\u00ba\u00f3\u00f9\u00e2".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        EntityUtil26.e = var6_12;
        EntityUtil26.f = new Integer[3];
        EntityUtil26.Z = new EntityUtil26();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EB2;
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
                throw new RuntimeException("su/catlean/EntityUtil26", exception);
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
            EntityUtil26.c[n11] = EntityUtil26.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil26.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3D42;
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
                throw new RuntimeException("su/catlean/EntityUtil26", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil26.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil26.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil26.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil26.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

