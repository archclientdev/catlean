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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil98 {
    private int a;
    private static String h;
    private static final long b;

    public ReflectionUtil98(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x74024ED493E8L;
        this.S(l11);
    }

    public final boolean s(long a10, int t10) {
        boolean bl2;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    long l10;
                    block9: {
                        long l11 = a10 = b ^ a10;
                        long l12 = l11 ^ 0x4094A32E8528L;
                        l10 = l11 ^ 0x1983BA249E8EL;
                        callSite = ReflectionInterop.a("A", (long)7519286482670971032L, (long)a10);
                        try {
                            try {
                                bl2 = this.b(l10);
                                if (callSite == null) break block8;
                                if (bl2 >= false) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.S(l12);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = this.b(l10);
                }
                try {
                    try {
                        if (callSite == null) break block10;
                        if (bl2 < t10) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public final boolean z(int ms2, long a10) {
        boolean bl2;
        block19: {
            boolean bl3;
            block20: {
                boolean bl4;
                CallSite callSite;
                long l10;
                block17: {
                    block18: {
                        block15: {
                            long l11;
                            block16: {
                                long l12 = a10 = b ^ a10;
                                l10 = l12 ^ 0x49E43B2F7D5BL;
                                l11 = l12 ^ 0x10F3222566FDL;
                                callSite = ReflectionInterop.a("A", (long)-8058392982593859349L, (long)a10);
                                try {
                                    try {
                                        bl4 = this.b(l11);
                                        if (callSite == null) break block15;
                                        if (bl4 >= false) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    this.S(l10);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl4 = this.b(l11);
                        }
                        try {
                            try {
                                if (callSite == null) break block17;
                                if (bl4 < ms2) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl4 = true;
                            break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl4 = false;
                }
                bl3 = bl4;
                try {
                    try {
                        bl2 = bl3;
                        if (a10 < 0L || callSite == null) break block19;
                        if (!bl2) break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.S(l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = bl3;
        }
        try {
            if (a10 > 0L && ReflectionInterop.a("A", (long)-8034172565170514454L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)-8004611349908193780L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    public final void E(int t10, long a10) {
        int n10;
        block6: {
            ClientPlayerEntity clientPlayerEntity;
            block4: {
                int n11;
                int n12;
                int n13;
                block5: {
                    long l10 = (a10 = b ^ a10) ^ 0x468DD6A443B3L;
                    n13 = (int)(l10 >>> 48);
                    n12 = (int)(l10 << 16 >>> 48);
                    n11 = (int)(l10 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)3465477116961796310L, (long)a10);
                    try {
                        try {
                            n n14 = this;
                            clientPlayerEntity = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
                            if (callSite == null) break block4;
                            if (clientPlayerEntity != null) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                ClientPlayerEntity clientPlayerEntity2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
                clientPlayerEntity = clientPlayerEntity2;
                Intrinsics.checkNotNull(clientPlayerEntity2);
            }
            n10 = clientPlayerEntity.age;
        }
        n14.a = n10 + t10;
    }

    public final void S(long l10) {
        int n10;
        block3: {
            int n11;
            int n12;
            int n13;
            block2: {
                long l11 = (l10 = b ^ l10) ^ 0x75D2318B1055L;
                n13 = (int)(l11 >>> 48);
                n12 = (int)(l11 << 16 >>> 48);
                n11 = (int)(l11 << 32 >>> 32);
                try {
                    n n14 = this;
                    if (Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player != null) break block2;
                    n10 = 0;
                    break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
            Intrinsics.checkNotNull(clientPlayerEntity);
            n10 = clientPlayerEntity.age;
        }
        n14.a = n10;
    }

    public final int C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x62DCAAFE2155L;
        return this.b(l11);
    }

    private final int b(long l10) {
        int n10;
        block6: {
            ClientPlayerEntity clientPlayerEntity;
            block4: {
                int n11;
                int n12;
                int n13;
                block5: {
                    long l11 = (l10 = b ^ l10) ^ 0x2CC528810BF3L;
                    n13 = (int)(l11 >>> 48);
                    n12 = (int)(l11 << 16 >>> 48);
                    n11 = (int)(l11 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)8671596812221937814L, (long)l10);
                    try {
                        try {
                            clientPlayerEntity = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
                            if (callSite == null) break block4;
                            if (clientPlayerEntity != null) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                ClientPlayerEntity clientPlayerEntity2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
                clientPlayerEntity = clientPlayerEntity2;
                Intrinsics.checkNotNull(clientPlayerEntity2);
            }
            n10 = clientPlayerEntity.age - this.a;
        }
        return n10;
    }

    public static void K(String string) {
        h = string;
    }

    public static String e() {
        return h;
    }

    static {
        b = KeyCombiner.a(7017454409133665764L, 7958126046740056330L, MethodHandles.lookup().lookupClass()).a(31697049081794L);
        long l10 = b ^ 0x203C9768AC0DL;
        if ("cIuiab" == null) {
            ReflectionInterop.a("A", "cIuiab", (long)2565661968249342488L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

