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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil17;
import su.catlean.EnumHolder78;
import su.catlean.Internal17;
import su.catlean.KeyCombiner;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil20
implements Internal17 {
    @NotNull
    public static final EntityUtil20 D;
    private static boolean c;
    private static final String a;

    private EntityUtil20() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void b(long var1Fixall) {
        block19: {
            block20: {
                block18: {
                    block17: {
                        block16: {
                            EnumHolder135 = var1Fixall;
                            var3_2 = EnumHolder135 ^ 126554907529743L;
                            var5_3 = EnumHolder135 ^ 32629821194159L;
                            Proxy = EnumHolder135 ^ 31764731485198L;
                            var7_4 = (int)(Proxy >>> 56);
                            var8_5 = Proxy << 8 >>> 8;
                            var10_6 = ReflectionInterop.a("A", (long)-3390368932986119042L, (long)var1Fixall);
                            try {
                                try {
                                    ShaderManager = Mc.f(var3_2);
                                    if (var10_6 == null) break block16;
                                    if (!ShaderManager.isUsingItem()) break block17;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                ShaderManager = Mc.f(var3_2);
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (ShaderManager.getActiveItem().getItem().getUseAction(Mc.f(var3_2).getActiveItem()) != UseAction.BLOCK) break block17;
                            EnumHolder136 = true;
                            break block18;
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder136 = false;
                }
                try {
                    try {
                        try {
                            EntityUtil20.c = EnumHolder136;
                            if (!EntityUtil20.c) break block19;
                            ReflectionUtil157 = Aura.B.h6((byte)var7_4, var8_5);
                            RenderUtil08 = EnumHolder78.UNPRESS;
                            if (var1Fixall <= 0L || var10_6 == null) break block20;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        if (ReflectionUtil157 != RenderUtil08) {
                        }
                        ** GOTO lbl68
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                    ReflectionUtil157 = Aura.B.h6((byte)var7_4, var8_5);
                    RenderUtil08 = EnumHolder78.LEGIT;
                }
                catch (NumberFormatException v11) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ReflectionUtil157 != RenderUtil08) break block19;
lbl68:
                // WatermarkWidget sources

                Mc.r(var5_3).stopUsingItem((PlayerEntity)Mc.f(var3_2));
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void r(long a10, @NotNull Rotation rotation) {
        block5: {
            long l10 = a10;
            long l11 = l10 ^ 0x688C853F2254L;
            long l12 = l10 ^ 0x1FA1D65BBF09L;
            int n10 = (int)(l12 >>> 56);
            long l13 = l12 << 8 >>> 8;
            try {
                try {
                    Intrinsics.checkNotNullParameter(rotation, a);
                    if (c && Aura.B.h6((byte)n10, l13) == EnumHolder78.UNPRESS) {
                    }
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                EntityUtil17.y(Hand.OFF_HAND, l11, rotation.M(), rotation.C());
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void v(int n10, int n11, int n12) {
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(265658043848881332L, 6137642193487966072L, MethodHandles.lookup().lookupClass()).a(169451072092470L) ^ 0x67825CB2B76L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0002\u001b\u00c1\u0086\u0018\u00b9^\u0085\u0092p\u008e\u008c\u0014\u008b\u00afz".getBytes("ISO-8859-1"));
                a = EntityUtil20.a(byArray3).intern();
                D = new EntityUtil20();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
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

