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

import com.mojang.authlib.GameProfile;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.StaffDetector;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class LambdaFn22 {
    @NotNull
    private final GameProfile H;
    private boolean x;
    @NotNull
    private final PlayerListEntry z;
    @Nullable
    private String o;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public LambdaFn22(short a10, @NotNull GameProfile profile, boolean announced, long a11) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        Intrinsics.checkNotNullParameter(profile, (String)((Object)LambdaFn22.a("e", (int)9341, (long)(0x204DDD7314CA25F5L ^ l10))));
        this.H = profile;
        this.x = announced;
        this.z = new PlayerListEntry(this.H, false);
    }

    @NotNull
    public final GameProfile T() {
        return this.H;
    }

    public final boolean L() {
        return this.x;
    }

    public final void u(boolean bl2) {
        this.x = bl2;
    }

    @NotNull
    public final PlayerListEntry B() {
        return this.z;
    }

    @Nullable
    public final String f(long l10) {
        String string;
        block5: {
            block6: {
                long l11 = (l10 = a ^ l10) ^ 0x51F3A2A88E95L;
                CallSite callSite = ReflectionInterop.a("A", (long)8271519893733446431L, (long)l10);
                try {
                    try {
                        string = this.o;
                        if (callSite == null) break block5;
                        if (string == null) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.o = StaffDetector.N.N(l11, this.z).getString();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            string = this.o;
        }
        return string;
    }

    private final String Q(int n10, long l10) {
        block18: {
            PlayerListEntry playerListEntry;
            long l11;
            block17: {
                PlayerListEntry playerListEntry2;
                CallSite callSite;
                block16: {
                    block15: {
                        String string;
                        long l12;
                        block14: {
                            block13: {
                                long l13 = l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ a;
                                long l14 = l13 ^ 0x776755276BEEL;
                                l12 = l13 ^ 0x3F014CA84EFEL;
                                string = this.H.name();
                                CallSite callSite2 = ReflectionInterop.a("A", (long)-4471762888329093084L, (long)l11);
                                Intrinsics.checkNotNull(string);
                                PlayerEntity playerEntity = StaffDetector.N.V(l14, string);
                                callSite = callSite2;
                                try {
                                    try {
                                        if (callSite == null) break block13;
                                        if (playerEntity == null) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    this.x = false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            return Formatting.YELLOW + (String)((Object)LambdaFn22.a("e", (int)27076, (long)(0x40B634BB48E9FE81L ^ l11))) + Formatting.RESET;
                        }
                        playerListEntry2 = Mc.Y(l12).getPlayerListEntry(string);
                        try {
                            try {
                                if (callSite == null) break block15;
                                if (!Mc.Y(l12).getPlayerList().stream().map(arg_0 -> LambdaFn22.W(LambdaFn22::k, arg_0)).noneMatch(arg_0 -> LambdaFn22.h(arg_0 -> LambdaFn22.V(string, arg_0), arg_0))) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.x = true;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return Formatting.RED + (String)((Object)LambdaFn22.a("e", (int)19708, (long)(0x511680BD93C9DBBBL ^ l11))) + Formatting.RESET;
                }
                try {
                    playerListEntry = playerListEntry2;
                    if (n10 <= 0 || callSite == null) break block17;
                    if (playerListEntry == null) break block18;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                playerListEntry = playerListEntry2;
            }
            try {
                if (playerListEntry.getGameMode() == GameMode.SPECTATOR) {
                    this.x = false;
                    return Formatting.YELLOW + (String)((Object)LambdaFn22.a("e", (int)7386, (long)(0x53C88AC4ED268B9CL ^ l11))) + Formatting.RESET;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        this.x = false;
        return "";
    }

    @NotNull
    public final String m(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x6A3631225CA4L;
        int n10 = (int)(l12 >>> 32);
        long l13 = l12 << 32 >>> 32;
        long l14 = l11 ^ 0x26EA9AF3EF9FL;
        return this.Q(n10, l13) + " " + this.f(l14);
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block11: {
            block10: {
                Object object;
                String string;
                block8: {
                    block9: {
                        long l10 = a ^ 0x354CFE0F7F38L;
                        string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                        try {
                            try {
                                object = this;
                                if (string == null) break block8;
                                if (object != other) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return true;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    object = other;
                }
                try {
                    try {
                        if (object == null) break block10;
                        bl2 = Intrinsics.areEqual(this.getClass(), other.getClass());
                        if (string == null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (!bl2) break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                LambdaFn22 r72 = (LambdaFn22)other;
                return Intrinsics.areEqual(this.H.name(), r72.H.name());
            }
            bl2 = false;
        }
        return bl2;
    }

    public int hashCode() {
        return this.getClass().hashCode();
    }

    private static final String k(PlayerListEntry playerListEntry) {
        return playerListEntry.getProfile().name();
    }

    private static final String W(Function1 function1, Object object) {
        return (String)function1.invoke(object);
    }

    private static final boolean V(String string, String string2) {
        return string2.equals(string);
    }

    private static final boolean h(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                LambdaFn22.a = KeyCombiner.a(7934620337953504694L, 2770578454572055915L, MethodHandles.lookup().lookupClass()).a(32626710154641L);
                LambdaFn22.d = new HashMap<K, V>(13);
                var0 = LambdaFn22.a ^ 53242574833246L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "[M'\u00b9\u00b6#\u00c0\u00dd\u00ce6\u0007w\u00a7#e\u00e6\u0010(0*\u00d3\u00a7K\u001b\u00af\u0081U\u008d\u00c4\u00f6\u00d1\u0098<";
                var8_6 = "[M'\u00b9\u00b6#\u00c0\u00dd\u00ce6\u0007w\u00a7#e\u00e6\u0010(0*\u00d3\u00a7K\u001b\u00af\u0081U\u008d\u00c4\u00f6\u00d1\u0098<".length();
                var5_7 = 16;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LambdaFn22.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "z\fw\u001ep\u0098\u0087\u00d4\u00e9?h\u00ead{ \u00e8\u0010\u009e\u00fawU\u009d\u00f7EA[T\u00f7]tF\u00caf";
                    var8_6 = "z\fw\u001ep\u0098\u0087\u00d4\u00e9?h\u00ead{ \u00e8\u0010\u009e\u00fawU\u009d\u00f7EA[T\u00f7]tF\u00caf".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LambdaFn22.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        LambdaFn22.b = var9_3;
        LambdaFn22.c = new String[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5647;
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
                throw new RuntimeException("su/catlean/LambdaFn22", exception);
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
            LambdaFn22.c[n11] = LambdaFn22.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn22.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn22.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

