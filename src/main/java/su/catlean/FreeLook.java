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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.profiler.Profilers;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.api.event.events.player.EventPostPlayerTravel;
import su.catlean.api.event.events.player.JumpEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.UpdateCrosshairTarget;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.InputManager;

public final class FreeLook
extends ModuleBase {
    @NotNull
    public static final FreeLook i;
    @NotNull
    private static Rotation z;
    @NotNull
    private static Rotation L;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map k;

    private FreeLook(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x66F5CA6E29F5L;
        long cfr_ignored_0 = 0x64C6B4C748F3C99AL ^ l10;
        super(l11, "free-look", CategoryRegistry.g(), null, 4, null);
    }

    @NotNull
    public final Rotation G() {
        return z;
    }

    public final void Z(@NotNull Rotation qq2, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(qq2, (String)((Object)FreeLook.b("a", (int)3437, (long)(0x35EC78C6B99A98FFL ^ a10))));
        z = qq2;
    }

    @Override
    public void n(long l10) {
        block10: {
            MinecraftClient minecraftClient;
            block11: {
                long l11;
                int n10;
                int n11;
                int n12;
                long l12;
                block12: {
                    block8: {
                        long l13 = l10;
                        long l14 = l13 ^ 0x778F81C074D6L;
                        int n13 = (int)(l14 >>> 32);
                        int n14 = (int)(l14 << 32 >>> 40);
                        int n15 = (int)(l14 << 56 >>> 56);
                        l12 = l13 ^ 0x5D8B83D8A190L;
                        long l15 = l13 ^ 0x7F190925D143L;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 48);
                        n10 = (int)(l15 << 32 >>> 32);
                        l11 = l13 ^ 0x22926D996761L;
                        CallSite callSite = ReflectionInterop.a("A", (long)-6705220522442183025L, (long)l10);
                        try {
                            block9: {
                                try {
                                    try {
                                        try {
                                            if (callSite == false) break block8;
                                            if (Mc.H((short)((short)n12), (short)((short)n11), (int)n10).player == null) break block9;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (l10 < 0L) break block10;
                                        minecraftClient = Mc.H((short)n12, (short)n11, n10);
                                        if (callSite == false) break block11;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (minecraftClient.world != null) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            this.l(n13, n14, (byte)n15);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return;
                }
                z = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l11, false, null, (int)FreeLook.c("i", (int)6462, (long)(0x7705921AB2C42944L ^ l10)), null);
                minecraftClient = Mc.H((short)n12, (short)n11, n10);
            }
            minecraftClient.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Override
    public void a(long l10) {
        MinecraftClient minecraftClient;
        long l11;
        block9: {
            int n10;
            int n11;
            int n12;
            block10: {
                CallSite callSite;
                block8: {
                    long l12 = l10;
                    l11 = l12 ^ 0xEF0A5DD38BAL;
                    long l13 = l12 ^ 0x2C622F204869L;
                    n12 = (int)(l13 >>> 48);
                    n11 = (int)(l13 << 16 >>> 48);
                    n10 = (int)(l13 << 32 >>> 32);
                    callSite = ReflectionInterop.a("A", (long)4312220896034633637L, (long)l10);
                    try {
                        try {
                            minecraftClient = Mc.H((short)n12, (short)n11, n10);
                            if (callSite == false) break block8;
                            if (minecraftClient.player == null) return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        minecraftClient = Mc.H((short)n12, (short)n11, n10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (callSite == false) break block9;
                        if (minecraftClient.world != null) break block10;
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            minecraftClient = Mc.H((short)n12, (short)n11, n10);
        }
        minecraftClient.options.setPerspective(Perspective.FIRST_PERSON);
        Mc.f(l11).setYaw(z.M());
        Mc.f(l11).setPitch(z.C());
    }

    @Flow
    private final void J(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = b ^ 0x72851A57267BL;
        long l11 = l10 ^ 0x6FBF44EC8038L;
        InputManager.Z.j(l11, z, 0);
    }

    @Flow
    private final void P(JumpEvent jumpEvent) {
        jumpEvent.setYaw(z.M());
        jumpEvent.cancel();
    }

    @Flow
    public final void E(@NotNull EventPlayerTravel e10) {
        long l10;
        long l11 = l10 = b ^ 0x541E179AD427L;
        long l12 = l11 ^ 0x62EAF2DB08BCL;
        long l13 = l11 ^ 0x1DF31C9ACE4DL;
        Intrinsics.checkNotNullParameter(e10, "e");
        long cfr_ignored_0 = 0x7705AD7BC3C78068L ^ l10;
        L = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l13, false, null, 12, null);
        Mc.f(l12).setYaw(z.M());
        Mc.f(l12).setPitch(z.C());
        boolean bl2 = false;
        try {
            if (bl2) {
                ReflectionInterop.a("A", (Object)new int[3], (long)836148082561959969L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void w(@NotNull EventPostPlayerTravel e10) {
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = b ^ 0x7D5241A0E23EL;
                    long l11 = l10 ^ 0x4BA6A4E13EA5L;
                    Intrinsics.checkNotNullParameter(e10, "e");
                    Mc.f(l11).setYaw(L.M());
                    Mc.f(l11).setPitch(L.C());
                    boolean bl3 = false;
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block4;
                            if (!bl3) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)4456574733289046787L, (long)l10);
        }
    }

    @Flow
    private final void S(UpdateCrosshairTarget updateCrosshairTarget) {
        block13: {
            Entity entity;
            block17: {
                block16: {
                    HitResult hitResult;
                    block15: {
                        MinecraftClient minecraftClient;
                        boolean bl2;
                        long l10;
                        int n10;
                        int n11;
                        int n12;
                        int n13;
                        long l11;
                        block14: {
                            block12: {
                                long l12;
                                long l13 = l12 = b ^ 0x189849B2B261L;
                                l11 = l13 ^ 0x2E6CACF36EFAL;
                                long l14 = l13 ^ 0xCFE260E1E29L;
                                n13 = (int)(l14 >>> 48);
                                n12 = (int)(l14 << 16 >>> 48);
                                n11 = (int)(l14 << 32 >>> 32);
                                long l15 = l13 ^ 0x74D3373BC837L;
                                n10 = (int)(l15 >>> 32);
                                l10 = l15 << 32 >>> 32;
                                Profilers.get().pop();
                                updateCrosshairTarget.cancel();
                                bl2 = true;
                                try {
                                    try {
                                        minecraftClient = Mc.H((short)n13, (short)n12, n11);
                                        if (!bl2) break block12;
                                        if (minecraftClient.getCameraEntity() == null) break block13;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    minecraftClient = Mc.H((short)n13, (short)n12, n11);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (!bl2) break block14;
                                    if (minecraftClient.world == null) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                minecraftClient = Mc.H((short)n13, (short)n12, n11);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        if (minecraftClient.player == null) break block13;
                        HitResult hitResult2 = MovementEngine.v.t(n10, Mc.f(l11).getBlockInteractionRange(), Mc.f(l11).getEntityInteractionRange(), z.M(), l10, z.C());
                        try {
                            try {
                                Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget = hitResult2;
                                MinecraftClient minecraftClient2 = Mc.H((short)n13, (short)n12, n11);
                                hitResult = hitResult2;
                                if (!bl2) break block15;
                                if (!(hitResult instanceof EntityHitResult)) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            hitResult = hitResult2;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    entity = ((EntityHitResult)hitResult).getEntity();
                    break block17;
                }
                entity = null;
            }
            minecraftClient2.targetedEntity = entity;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10;
        b = KeyCombiner.a(699734860400603749L, 4849255603766270987L, MethodHandles.lookup().lookupClass()).a(252494589526637L);
        long l11 = l10 = b ^ 0x4A9EA73A44BBL;
        long l12 = l11 ^ 0x373AC3A5ED1L;
        long l13 = l11 ^ 0x7AB4C55B7632L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 32);
        int n12 = (int)(l13 << 48 >>> 48);
        e = new HashMap(13);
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
        String[] stringArray = new String[WatermarkWidget];
        int n13 = 0;
        String string = "\u00cf\u00dc\u00f7)\u001f3\u008e\u00e7u\u00be8\u00a8\u007fb\u00c36\u0097\u009e\u00fcP\u0088L\u00b0\"\u0010\u00c7(i\b\\;\u00f5\u00c1w\u009d2$\u00cc\u00d4\u00eb\u009b";
        int n14 = "\u00cf\u00dc\u00f7)\u001f3\u008e\u00e7u\u00be8\u00a8\u007fb\u00c36\u0097\u009e\u00fcP\u0088L\u00b0\"\u0010\u00c7(i\b\\;\u00f5\u00c1w\u009d2$\u00cc\u00d4\u00eb\u009b".length();
        int n15 = 24;
        int n16 = -1;
        while (true) {
            int n17 = ++n16;
            byte[] byArray3 = cipher.doFinal(string.substring(n17, n17 + n15).getBytes("ISO-8859-1"));
            stringArray[n13++] = FreeLook.b(byArray3).intern();
            if ((n16 += n15) >= n14) break;
            n15 = string.charAt(n16);
        }
        c = stringArray;
        d = new String[WatermarkWidget];
        k = new HashMap(13);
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
        long[] lArray = new long[WatermarkWidget];
        int n18 = 0;
        String string2 = "\u00b0\u00bb\u0018:.\u0088\u00d5)\u00f2\u00f4\u001a+h|\u0086\u00bc";
        int n19 = "\u00b0\u00bb\u0018:.\u0088\u00d5)\u00f2\u00f4\u001a+h|\u0086\u00bc".length();
        int n20 = 0;
        do {
            byte[] byArray6 = string2.substring(n20, n20 += 8).getBytes("ISO-8859-1");
            int n21 = n18++;
            long l14 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l14 >>> 56), (byte)(l14 >>> 48), (byte)(l14 >>> 40), (byte)(l14 >>> 32), (byte)(l14 >>> 24), (byte)(l14 >>> 16), (byte)(l14 >>> 8), (byte)l14});
            lArray[n21] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n20 < n19);
        f = lArray;
        g = new Integer[WatermarkWidget];
        i = new FreeLook((char)n10, n11, (char)n12);
        long cfr_ignored_0 = 0x39316B805B2F0504L ^ l10;
        z = new Rotation(0.0f, 0.0f, l12, false, null, 12, null);
        long cfr_ignoredFixall = 0x7705B3FB736710F4L ^ l10;
        L = new Rotation(0.0f, 0.0f, l12, false, null, 12, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2188;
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
                throw new RuntimeException("su/catlean/FreeLook", exception);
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
            FreeLook.d[n11] = FreeLook.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FreeLook.a(n10, l10);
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
            throw new RuntimeException("su/catlean/FreeLook" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x13E1;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/FreeLook", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FreeLook.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FreeLook.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FreeLook" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FreeLook.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FreeLook.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

