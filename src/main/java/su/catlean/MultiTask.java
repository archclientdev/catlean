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
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class MultiTask
extends ModuleBase {
    @NotNull
    public static final MultiTask K;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private MultiTask(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2603CF8BF206L;
        long cfr_ignored_0 = 0x652E524C6ABC61CDL ^ l10;
        super(l11, "multi-task", CategoryRegistry.e(), null, 4, null);
    }

    @Flow
    public final void m(@NotNull PlayerUpdateEvent e10) {
        String string;
        long l10;
        block43: {
            ClientPlayerEntity clientPlayerEntity;
            block46: {
                int n10;
                EntityHitResult entityHitResult;
                long l11;
                long l12;
                block45: {
                    block44: {
                        HitResult hitResult;
                        int n11;
                        int n12;
                        int n13;
                        block42: {
                            boolean bl2;
                            block37: {
                                block38: {
                                    block41: {
                                        boolean bl3;
                                        ClientPlayerInteractionManager clientPlayerInteractionManager;
                                        block39: {
                                            block40: {
                                                long l13 = l10 = b ^ 0x5A66EA118CE9L;
                                                long l14 = l13 ^ 0x40147938658EL;
                                                int n14 = (int)(l14 >>> 48);
                                                int n15 = (int)(l14 << 16 >>> 32);
                                                int n16 = (int)(l14 << 48 >>> 48);
                                                l12 = l13 ^ 0x4EBB4F154D9BL;
                                                l11 = l13 ^ 0x200FABBD203BL;
                                                long l15 = l13 ^ 0x29D214050E8L;
                                                n13 = (int)(l15 >>> 48);
                                                n12 = (int)(l15 << 16 >>> 48);
                                                n11 = (int)(l15 << 32 >>> 32);
                                                Intrinsics.checkNotNullParameter(e10, "e");
                                                string = "[Lsu.catlean.ModuleBase;@446b64b3";
                                                try {
                                                    bl2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget instanceof BlockHitResult;
                                                    if (string == null) break block37;
                                                    if (!bl2) break block38;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                HitResult hitResult2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget;
                                                long cfr_ignoredFixall = 0x720FF7F3F1D77C56L ^ l10;
                                                Intrinsics.checkNotNull(hitResult2, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                                                entityHitResult = (BlockHitResult)hitResult2;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                bl2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.attackKey.isPressed();
                                                                                if (string == null) break block37;
                                                                                if (!bl2) break block38;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            bl2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.useKey.isPressed();
                                                                            if (string == null) break block37;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (!bl2) break block38;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    bl2 = Mc.i((char)n14, n15, (short)n16).getBlockState(entityHitResult.getBlockPos()).isAir();
                                                                    if (string == null) break block37;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (bl2) break block38;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            clientPlayerInteractionManager = Mc.r(l12);
                                                            if (string == null) break block39;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!clientPlayerInteractionManager.isBreakingBlock()) break block40;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    bl3 = Mc.r(l12).updateBlockBreakingProgress(entityHitResult.getBlockPos(), entityHitResult.getSide());
                                                    break block41;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            clientPlayerInteractionManager = Mc.r(l12);
                                        }
                                        bl3 = clientPlayerInteractionManager.attackBlock(entityHitResult.getBlockPos(), entityHitResult.getSide());
                                    }
                                    Mc.f(l11).swingHand(Hand.MAIN_HAND);
                                }
                                try {
                                    hitResult = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget;
                                    if (string == null) break block42;
                                    bl2 = hitResult instanceof EntityHitResult;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (!bl2) break block43;
                                HitResult hitResult3 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget;
                                hitResult = hitResult3;
                                long cfr_ignored_2 = 0x6D93546F3F413A11L ^ l10;
                                Intrinsics.checkNotNull(hitResult3, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.EntityHitResult");
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        entityHitResult = (EntityHitResult)hitResult;
                        try {
                            try {
                                n10 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.attackKey.isPressed();
                                if (string == null) break block44;
                                if (n10 == 0) break block43;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.useKey.isPressed() ? 1 : 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (string == null) break block45;
                                if (n10 == 0) break block43;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            clientPlayerEntity = Mc.f(l11);
                            if (string == null) break block46;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        float f10 = clientPlayerEntity.getAttackCooldownProgress(0.5f) - 0.9f;
                        n10 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n10 <= 0) break block43;
                    Mc.r(l12).attackEntity((PlayerEntity)Mc.f(l11), entityHitResult.getEntity());
                    clientPlayerEntity = Mc.f(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity.swingHand(Hand.MAIN_HAND);
        }
        try {
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)2530418968290451622L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(-999711654198998880L, 7534348383478381187L, MethodHandles.lookup().lookupClass()).a(163072099442188L);
        long l10 = b ^ 0x1EC7F4175F37L;
        long l11 = l10 ^ 0x6E1B9393B64DL;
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
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "&As\f\u0088\u00bc\u00fc\u0007\nX\u00d8\n4h\u009e$\u00fd\u00f2Od9\u00f6`Zr?Lstp\u0003\u0097\u00c8 \u00a0#\u00ed\u00ae\u0097\u00fb\u00b9Rn\u0005\u000es\u0017\u001b\u00dd\f\u008a\u00ac(\u00b2\u0002\u00da$\u00ff\u00ba\u00b1\u00a6\u008aO\u0006w\u00cb\u008c2X]\u00d7\u00fe\u00a0\u00d9\u00af\u0093\u00da\u00c7i\f\u00aa\u00e7#5\u00a4n\u00afM\u00d1\u00ed9\u00ba\u00eeg\u0080\u001f=\u0012k\u0094$\u009ad\u009b[cE\u00ec\u00da\u008dk=\u00e9c\u0081\u00d8\u00b4\u00cd9\u00db\u00801H\u00a2\u00ef\u00caXjX\u00de4;\u00cc\u00058'\u00e7\u00d5o\u00a9/+\f\u00a7\u007f~\u00ef\u00d3\u00d9rV\u00b9\u0081\u00ed\u000b8\u00ddC\u00a2/\\\u0081\u00ca\u00eb\u00ee\u0018\u008b\u0005\u00ac`\u0011\u009e9Vx8\u00bac\u00f2\u00a0H\u00a2\u001b\u0097\u00e2j\u00f0\u0086)c4B\u0084\"9\u00f0\u001b\u0019\u00b8!\u0005&\u00ec\u00a4\u00bfci\u00faq\u009c\u00cd8\u00d8\u00dd\u0088\u00d6A\u0085@U\u00e5\u00eca=Q\u00ddd\u00a8\u00bd\b\u001bQ\u00d6\u00ac\u00bb\u0095]\u008d\u001a\u00a6\u00b7\u0005y\u0011\u0088v\u00a7\u00b1e\u0018\u00ec\u00ae.a\u00fb_\u0096\u00f1\u00dc;\u0005\u00be7\u00f3c\u00ae~\u00e4\u00b2\u009f\u00f1\u00b97R";
        int n11 = "&As\f\u0088\u00bc\u00fc\u0007\nX\u00d8\n4h\u009e$\u00fd\u00f2Od9\u00f6`Zr?Lstp\u0003\u0097\u00c8 \u00a0#\u00ed\u00ae\u0097\u00fb\u00b9Rn\u0005\u000es\u0017\u001b\u00dd\f\u008a\u00ac(\u00b2\u0002\u00da$\u00ff\u00ba\u00b1\u00a6\u008aO\u0006w\u00cb\u008c2X]\u00d7\u00fe\u00a0\u00d9\u00af\u0093\u00da\u00c7i\f\u00aa\u00e7#5\u00a4n\u00afM\u00d1\u00ed9\u00ba\u00eeg\u0080\u001f=\u0012k\u0094$\u009ad\u009b[cE\u00ec\u00da\u008dk=\u00e9c\u0081\u00d8\u00b4\u00cd9\u00db\u00801H\u00a2\u00ef\u00caXjX\u00de4;\u00cc\u00058'\u00e7\u00d5o\u00a9/+\f\u00a7\u007f~\u00ef\u00d3\u00d9rV\u00b9\u0081\u00ed\u000b8\u00ddC\u00a2/\\\u0081\u00ca\u00eb\u00ee\u0018\u008b\u0005\u00ac`\u0011\u009e9Vx8\u00bac\u00f2\u00a0H\u00a2\u001b\u0097\u00e2j\u00f0\u0086)c4B\u0084\"9\u00f0\u001b\u0019\u00b8!\u0005&\u00ec\u00a4\u00bfci\u00faq\u009c\u00cd8\u00d8\u00dd\u0088\u00d6A\u0085@U\u00e5\u00eca=Q\u00ddd\u00a8\u00bd\b\u001bQ\u00d6\u00ac\u00bb\u0095]\u008d\u001a\u00a6\u00b7\u0005y\u0011\u0088v\u00a7\u00b1e\u0018\u00ec\u00ae.a\u00fb_\u0096\u00f1\u00dc;\u0005\u00be7\u00f3c\u00ae~\u00e4\u00b2\u009f\u00f1\u00b97R".length();
        int n12 = 120;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = MultiTask.b(byArray3).intern();
            if ((n13 += n12) >= n11) {
                c = stringArray;
                d = new String[3];
                K = new MultiTask(l11);
                return;
            }
            n12 = string.charAt(n13);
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7EB1;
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
                throw new RuntimeException("su/catlean/MultiTask", exception);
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
            MultiTask.d[n11] = MultiTask.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MultiTask.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MultiTask" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MultiTask.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

