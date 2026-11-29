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
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class PortalGodMode
extends ModuleBase {
    @NotNull
    public static final PortalGodMode n;
    @NotNull
    private static final ReflectionUtil84 x;
    private static final long b;
    private static final String c;
    private static final long d;

    private PortalGodMode(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x38447390AE71L;
        super(l11, c, CategoryRegistry.e(), null, 4, null);
    }

    @Flow
    public final void H(@NotNull SendPacket e10) {
        long l10;
        block11: {
            int n10;
            block10: {
                l10 = b ^ 0x3E733801ED58L;
                CallSite callSite = ReflectionInterop.a("A", (long)-8195027146940778761L, (long)l10);
                Intrinsics.checkNotNullParameter(e10, "e");
                CallSite callSite2 = callSite;
                try {
                    try {
                        n10 = e10.getPacket() instanceof TeleportConfirmC2SPacket;
                        if (callSite2 != null) break block10;
                        if (n10 == 0) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long l11 = x.D() - d;
                    n10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 < 0) {
                    e10.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-8187637958532813669L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void e(@NotNull PlayerUpdateEvent e10) {
        long l10;
        long l11 = l10 = b ^ 0x746C13E0B7ADL;
        long l12 = l11 ^ 0x37C5E34692C3L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x57DE31C3D776L;
        Intrinsics.checkNotNullParameter(e10, "e");
        int n13 = (int)(Mc.f(l13).getX() - (double)WatermarkWidget);
        CallSite callSite = ReflectionInterop.a("A", (long)-3120959195427886078L, (long)l10);
        int n14 = (int)(Mc.f(l13).getX() + (double)WatermarkWidget);
        block2: while (true) {
            int n15 = n13;
            block3: while (n15 < n14) {
                int n16 = (int)(Mc.f(l13).getZ() - (double)WatermarkWidget);
                int n17 = (int)(Mc.f(l13).getZ() + (double)WatermarkWidget);
                block4: while (true) {
                    int n18 = n16;
                    block5: while (n18 < n17) {
                        n15 = (int)(Mc.f(l13).getY() + (double)WatermarkWidget);
                        if (callSite != null) continue block3;
                        int n19 = n15;
                        for (int i10 = (int)(Mc.f(l13).getY() - (double)WatermarkWidget); i10 < n19; ++i10) {
                            n18 = Intrinsics.areEqual(Mc.i((char)n10, n11, (short)n12).getBlockState(BlockPos.ofFloored((double)n13, (double)i10, (double)n16)).getBlock(), Blocks.NETHER_PORTAL) ? 1 : 0;
                            if (callSite != null) continue block5;
                            try {
                                if (n18 == 0) continue;
                                LambdaFn27.a();
                                continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        ++n16;
                        if (callSite == null) continue block4;
                    }
                    break;
                }
                ++n13;
                if (callSite == null) continue block2;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(7885428268856983335L, 5178541007809019426L, MethodHandles.lookup().lookupClass()).a(33003608452112L);
        long l10 = b ^ 0x63DFB1013B17L;
        long l11 = l10 ^ 0xD446A9E8E1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u00bc0\u00d8Z\u009e\u00cf\u00d6\u00ea\u001d#\u00a6-?DS\u00a4".getBytes("ISO-8859-1"));
        c = PortalGodMode.b(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long l12 = 674900419773919876L;
        byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l12 >>> 56), (byte)(l12 >>> 48), (byte)(l12 >>> 40), (byte)(l12 >>> 32), (byte)(l12 >>> 24), (byte)(l12 >>> 16), (byte)(l12 >>> 8), (byte)l12});
        long l13 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray7 = new byte[8];
        byte[] byArray8 = byArray7;
        byArray7[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher3.init(WatermarkWidget, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray8)), new IvParameterSpec(new byte[8]));
                long l14 = 8223909747987691528L;
                byte[] byArray9 = cipher3.doFinal(new byte[]{(byte)(l14 >>> 56), (byte)(l14 >>> 48), (byte)(l14 >>> 40), (byte)(l14 >>> 32), (byte)(l14 >>> 24), (byte)(l14 >>> 16), (byte)(l14 >>> 8), (byte)l14});
                d = ((long)byArray9[0] & 0xFFL) << 56 | ((long)byArray9[1] & 0xFFL) << 48 | ((long)byArray9[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray9[3] & 0xFFL) << 32 | ((long)byArray9[4] & 0xFFL) << 24 | ((long)byArray9[5] & 0xFFL) << 16 | ((long)byArray9[6] & 0xFFL) << 8 | (long)byArray9[7] & 0xFFL;
                n = new PortalGodMode(l11);
                x = new ReflectionUtil84();
                x.H((int)l13);
                return;
            }
            byArray8 = byArray8;
            byArray8[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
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
}

