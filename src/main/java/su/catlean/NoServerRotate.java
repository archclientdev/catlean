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
import kotlin.reflect.KProperty;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.FlagEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.ClientboundPlayerPositionPacketAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class NoServerRotate
extends ModuleBase {
    @NotNull
    public static final NoServerRotate c;
    static final /* synthetic */ KProperty[] Q;
    @NotNull
    private static final BooleanSetting W;
    private static float V;
    private static float f;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map g;

    private NoServerRotate(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2FAFA75ABBFCL;
        long cfr_ignored_0 = 0x5D0B241ACE7F88CEL ^ l10;
        super(l11, "no-server-rotate", CategoryRegistry.e(), null, 4, null);
    }

    public final boolean v(long l10) {
        boolean bl2;
        long l11 = (l10 = b ^ l10) ^ 0x78E03C694493L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        String string = "[Lsu.catlean.ModuleBase;@7caf1e5";
        try {
            bl2 = (Boolean)W.k((short)n10, this, Q[0], (short)n11, n12);
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-5232407188894878503L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    @Flow
    private final void j(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = b ^ 0x720837C4B3D9L;
        long l11 = l10 ^ 0x2C6EFC4A8DF0L;
        V = Mc.f(l11).getYaw();
        f = Mc.f(l11).getPitch();
    }

    @Flow
    private final void Y(FlagEvent flagEvent) {
        block5: {
            long l10;
            block4: {
                long l11;
                long l12 = l11 = b ^ 0x17D4239C5235L;
                long l13 = l12 ^ 0x5DC432C3E47BL;
                l10 = l12 ^ 0x49B2E8126C1CL;
                String string = "[Lsu.catlean.ModuleBase;@7caf1e5";
                try {
                    try {
                        if (string == null) break block4;
                        if (!this.v(l13)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Mc.f(l10).setYaw(V + 1.0E-6f);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Mc.f(l10).setPitch(f + 1.0E-6f);
        }
    }

    @Flow
    private final void y(ReceivePacket receivePacket) {
        block6: {
            boolean bl2;
            long l10;
            long l11;
            block5: {
                long l12 = l11 = b ^ 0x33DB229A8778L;
                long l13 = l12 ^ 0x79CB33C53136L;
                l10 = l12 ^ 0x6DBDE914B951L;
                String string = "[Lsu.catlean.ModuleBase;@7caf1e5";
                try {
                    try {
                        bl2 = receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket;
                        if (string == null) break block5;
                        if (!bl2) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.v(l13);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (!bl2) {
                Packet<?> packet = receivePacket.getPacket();
                EntityPosition entityPosition = ((PlayerPositionLookS2CPacket)packet).change();
                long cfr_ignored_0 = 0x7CD6C55C2731C3L ^ l11;
                Intrinsics.checkNotNullExpressionValue(entityPosition, "change(...)");
                EntityPosition entityPositioPhaseWidget = entityPosition;
                Packet<?> packet2 = packet;
                long cfr_ignoredFixall = 0x7E721A7D781A7975L ^ l11;
                Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientboundPlayerPositionPacketAccessor");
                ((ClientboundPlayerPositionPacketAccessor)packet2).setChange(new EntityPosition(entityPositioPhaseWidget.position(), entityPositioPhaseWidget.deltaMovement(), Mc.f(l10).getYaw(), Mc.f(l10).getPitch()));
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    NoServerRotate.b = KeyCombiner.a(17085999951527675L, 3895519399247695100L, MethodHandles.lookup().lookupClass()).a(145301915321381L);
                    EnumHolder135 = var16 = NoServerRotate.b ^ 73409372455644L;
                    var18Fixall = EnumHolder135 ^ 65644225897052L;
                    var20_2 = EnumHolder135 ^ 38059786509919L;
                    NoServerRotate.g = new HashMap<K, V>(13);
                    var7_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var16 >>> 56);
                    for (var8_4 = 1; var8_4 < 8; ++var8_4) {
                        Internal36 = Internal36;
                        Internal36[var8_4] = (byte)(var16 << var8_4 * 8 >>> 56);
                    }
                    var7_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var14_5 = new String[6];
                    var12_6 = 0;
                    var11_7 = "\u00b7\u009cz(\u0091\u00cb\u001d@\u00ca\u00b6\u00af\u00ed\u00b4\u0005A\u00eb0=\u00e1/\u001f\u00c04\u00af\u0006\u00a0\u00e1\u00ef|\u008e\u0018\u00a4\u00c3\u001f\u0096y\u0012[\u00e6\u00cc\u00a8\u00faB\u00e0\u0014\u00ab\u009d\u0018G\u0099\u0014ak:\u008bxI\u000e9\u008c\u00d3\u00d8\u00f2635b\u00c6.\u00fck0Nf\u00b3\u0006\u00e7\u00e8\u008c\u00004\u00fc{\u0002\u0002\u0095T\u0090\u00b4\n\\M\u0086\u00ad\u00e6+}\u000fR\u009c\u00ce\u007f\u00df\u00a9G\b4\u009a\u00c4\u00d5\u00d8\u00a1\u0080\u00e7\u00e7\t\u009fA\u00f6\u00b2v\u00c0qV\u00b3\u00d0&\u00d5E\u00ef\u00f2\u00a7\u00ae\u0096\u00f7\u00bbdc\u00ae\u00c5\u00da1\u00f8\u00d74\u00fb\u00cd\u00b5\u00b4\u008c\u00c5\u00ca\u0011\u00fcQ\u00c4\u00fe\u00c3g\u0019\u0015n\u00d9^*\u0015\u00b6z\u00b2'\u0004\u00f1U\u0002\u001b\u0099&D\u00ad\u009a3T.S\u00cd:\u00ddA\\\u00c3\u0013\u001f\u000571\u0013\u00bd\u00ce\u00cb\u0016}\u00a7\u0097\u001d\u00b3\u0098\u00db\u00cc\u00d4\u0010\u009f\u001ag\u009d\u00ffEi`._K\u00d9Y\u001dw\u0094\u0010\u00014x8qjP\u00b8\u00ab\u00a19\u0016w\u00e9\u00c4\r";
                    var13_8 = "\u00b7\u009cz(\u0091\u00cb\u001d@\u00ca\u00b6\u00af\u00ed\u00b4\u0005A\u00eb0=\u00e1/\u001f\u00c04\u00af\u0006\u00a0\u00e1\u00ef|\u008e\u0018\u00a4\u00c3\u001f\u0096y\u0012[\u00e6\u00cc\u00a8\u00faB\u00e0\u0014\u00ab\u009d\u0018G\u0099\u0014ak:\u008bxI\u000e9\u008c\u00d3\u00d8\u00f2635b\u00c6.\u00fck0Nf\u00b3\u0006\u00e7\u00e8\u008c\u00004\u00fc{\u0002\u0002\u0095T\u0090\u00b4\n\\M\u0086\u00ad\u00e6+}\u000fR\u009c\u00ce\u007f\u00df\u00a9G\b4\u009a\u00c4\u00d5\u00d8\u00a1\u0080\u00e7\u00e7\t\u009fA\u00f6\u00b2v\u00c0qV\u00b3\u00d0&\u00d5E\u00ef\u00f2\u00a7\u00ae\u0096\u00f7\u00bbdc\u00ae\u00c5\u00da1\u00f8\u00d74\u00fb\u00cd\u00b5\u00b4\u008c\u00c5\u00ca\u0011\u00fcQ\u00c4\u00fe\u00c3g\u0019\u0015n\u00d9^*\u0015\u00b6z\u00b2'\u0004\u00f1U\u0002\u001b\u0099&D\u00ad\u009a3T.S\u00cd:\u00ddA\\\u00c3\u0013\u001f\u000571\u0013\u00bd\u00ce\u00cb\u0016}\u00a7\u0097\u001d\u00b3\u0098\u00db\u00cc\u00d4\u0010\u009f\u001ag\u009d\u00ffEi`._K\u00d9Y\u001dw\u0094\u0010\u00014x8qjP\u00b8\u00ab\u00a19\u0016w\u00e9\u00c4\r".length();
                    var10_9 = 40;
                    var9_10 = -1;
lbl23:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var9_10;
                        EnumHolder136 = var11_7.substring(ReflectionUtil156, ReflectionUtil156 + var10_9);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = NoServerRotate.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        var11_7 = "\u009d2\u00a6}\t\u00d8\u001a\u0084\u009f=w\\\u0082\u0090\u009a\u0082u\u008f\u00cd\u00e3\u0084\u00bfZ\u00b9\u0015(\"&\u000f\u00c4\u00dbH\u0018\u001aL\u00101+\u0001\u001e\u0099(]d\u001e\u00e9\u00eb\u008a`m\u00c8\u009e\u00b7?_\u00b0\u008d";
                        var13_8 = "\u009d2\u00a6}\t\u00d8\u001a\u0084\u009f=w\\\u0082\u0090\u009a\u0082u\u008f\u00cd\u00e3\u0084\u00bfZ\u00b9\u0015(\"&\u000f\u00c4\u00dbH\u0018\u001aL\u00101+\u0001\u001e\u0099(]d\u001e\u00e9\u00eb\u008a`m\u00c8\u009e\u00b7?_\u00b0\u008d".length();
                        var10_9 = 32;
                        var9_10 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var9_10;
                            EnumHolder136 = var11_7.substring(ReflectionUtil157, ReflectionUtil157 + var10_9);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = NoServerRotate.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_11 = var7_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl54:
                    // 1 sources

                    ** continue;
                }
            }
            NoServerRotate.d = var14_5;
            NoServerRotate.e = new String[6];
            var2_12 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var16 >>> 56);
            for (var3_13 = 1; var3_13 < 8; ++var3_13) {
                v10 = v10;
                v10[var3_13] = (byte)(var16 << var3_13 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var4_15 = 7032204376070930458L;
        var6_16 = var2_12.doFinal(new byte[]{(byte)(var4_15 >>> 56), (byte)(var4_15 >>> 48), (byte)(var4_15 >>> 40), (byte)(var4_15 >>> 32), (byte)(var4_15 >>> 24), (byte)(var4_15 >>> 16), (byte)(var4_15 >>> 8), (byte)var4_15});
        ** while (true)
        var0_14 = ((long)var6_16[0] & 255L) << 56 | ((long)var6_16[1] & 255L) << 48 | ((long)var6_16[WatermarkWidget] & 255L) << 40 | ((long)var6_16[3] & 255L) << 32 | ((long)var6_16[4] & 255L) << 24 | ((long)var6_16[5] & 255L) << 16 | ((long)var6_16[6] & 255L) << 8 | (long)var6_16[7] & 255L;
        var22_17 = new KProperty[1];
        1485493450250139496L ^ var16;
        8096767485623515738L ^ var16;
        var22_17[0] = Reflection.property1(new PropertyReference1Impl(NoServerRotate.class, "legit", "getLegit()Z", 0));
        NoServerRotate.Q = var22_17;
        NoServerRotate.c = new NoServerRotate(var18Fixall);
        4068147566599946586L ^ var16;
        NoServerRotate.W = SettingFactory.R(NoServerRotate.c, "legit", true, null, null, (int)var0_14, var20_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7B9E;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoServerRotate", exception);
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
            NoServerRotate.e[n11] = NoServerRotate.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoServerRotate.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoServerRotate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoServerRotate.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

