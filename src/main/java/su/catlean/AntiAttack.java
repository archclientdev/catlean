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
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Criticals;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.BooleanSetting;

public final class AntiAttack
extends ModuleBase {
    @NotNull
    public static final AntiAttack y;
    static final KProperty[] r;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting m;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;

    private AntiAttack(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x41A6F8BF14ABL;
        long cfr_ignored_0 = 0x3A8CF29438A0B5FL ^ l10;
        super(l11, "anti-attack", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5BD083575EE4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, r[0], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x54AFCC953BB6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, r[1], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7AAF9B39A1D7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, r[WatermarkWidget], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void S(SendPacket var1Fixall) {
        block39: {
            block46: {
                block47: {
                    block45: {
                        EnumHolder135 = var2_2 = AntiAttack.b ^ 30756627677068L;
                        var4_3 = EnumHolder135 ^ 91975178169478L;
                        var6_4 = EnumHolder135 ^ 32430049552702L;
                        var8_5 = EnumHolder135 ^ 43062216332602L;
                        var10_6 = EnumHolder135 ^ 126279483151285L;
                        var12_7 = EnumHolder135 ^ 111836697458242L;
                        var14_8 = EnumHolder135 ^ 138156019955431L;
                        Proxy = EnumHolder135 ^ 24868666802711L;
                        var16_9 = (int)(Proxy >>> 32);
                        var17_10 = (int)(Proxy << 32 >>> 48);
                        var18_11 = (int)(Proxy << 48 >>> 48);
                        var20_12 = var1Fixall.getPacket();
                        var19_13 = ReflectionInterop.a("A", (long)-7595782451596165258L, (long)var2_2);
                        var21_14 = var20_12;
                        var22_15 = false;
                        if (var19_13 == false) break block39;
                        if (!(var21_14 instanceof PlayerInteractEntityC2SPacket)) break block39;
                        break block45;
                        catch (Exception ShaderManager) {
                            throw new Exception();
                        }
                    }
                    Internal36 = Criticals.B;
                    ReflectionUtil156 = (PlayerInteractEntityC2SPacket)var21_14;
                    if (var19_13 == false) break block46;
                    break block47;
                    catch (Exception EnumHolder136) {
                        throw new Exception();
                    }
                }
                try {
                    block48: {
                        if (Internal36.p(var6_4, ReflectionUtil156) != PlayerInteractEntityC2SPacket.InteractType.ATTACK) break block39;
                        break block48;
                        catch (Exception EnumHolder137) {
                            throw new Exception();
                        }
                    }
                    Internal36 = Criticals.B;
                    ReflectionUtil156 = (PlayerInteractEntityC2SPacket)var21_14;
                }
                catch (Exception ReflectionUtil157) {
                    throw new Exception();
                }
            }
            var23_16 = Internal36.n(ReflectionUtil156, var12_7);
            try {
                block41: {
                    block44: {
                        block43: {
                            block42: {
                                block55: {
                                    block54: {
                                        block40: {
                                            block52: {
                                                block51: {
                                                    block50: {
                                                        block49: {
                                                            RenderUtil08 = AntiAttack.y.w(var10_6);
                                                            if (var19_13 == false) break block40;
                                                            if (!RenderUtil08) ** GOTO lbl102
                                                            break block49;
                                                            catch (Exception ItemUtil10) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        RenderUtil08 = var23_16 instanceof PlayerEntity;
                                                        if (var19_13 == false) break block40;
                                                        break block50;
                                                        catch (Exception v10) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    if (!RenderUtil08) ** GOTO lbl102
                                                    break block51;
                                                    catch (Exception v11) {
                                                        throw new Exception();
                                                    }
                                                }
                                                RenderUtil08 = EntityUtil27.F(var16_9, (short)var17_10, (PlayerEntity)var23_16, var18_11);
                                                if (var19_13 == false) break block40;
                                                break block52;
                                                catch (Exception v12) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block53: {
                                                    if (RenderUtil08) break block41;
                                                    break block53;
                                                    catch (Exception v13) {
                                                        throw new Exception();
                                                    }
                                                }
                                                RenderUtil08 = AntiAttack.y.r(var14_8);
                                            }
                                            catch (Exception v14) {
                                                throw new Exception();
                                            }
                                        }
                                        if (var19_13 == false) break block42;
                                        if (!RenderUtil08) ** GOTO lbl136
                                        break block54;
                                        catch (Exception v15) {
                                            throw new Exception();
                                        }
                                    }
                                    RenderUtil08 = var23_16 instanceof VillagerEntity;
                                    if (var19_13 == false) break block42;
                                    break block55;
                                    catch (Exception v16) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    block56: {
                                        if (RenderUtil08) break block41;
                                        break block56;
                                        catch (Exception v17) {
                                            throw new Exception();
                                        }
                                    }
                                    RenderUtil08 = AntiAttack.y.e(var4_3);
                                }
                                catch (Exception v18) {
                                    throw new Exception();
                                }
                            }
                            if (var19_13 == false) break block43;
                            try {
                                block57: {
                                    if (!RenderUtil08) break block39;
                                    break block57;
                                    catch (Exception v19) {
                                        throw new Exception();
                                    }
                                }
                                RenderUtil08 = var23_16 instanceof ZombifiedPiglinEntity;
                            }
                            catch (Exception v20) {
                                throw new Exception();
                            }
                        }
                        if (var19_13 == false) break block44;
                        try {
                            block58: {
                                if (!RenderUtil08) break block39;
                                break block58;
                                catch (Exception v21) {
                                    throw new Exception();
                                }
                            }
                            RenderUtil08 = Intrinsics.areEqual(((ZombifiedPiglinEntity)var23_16).getTarget(), Mc.f(var8_5));
                        }
                        catch (Exception v22) {
                            throw new Exception();
                        }
                    }
                    if (RenderUtil08) break block39;
                }
                var1Fixall.cancel();
            }
            catch (Exception var24_17) {
                var24_17.printStackTrace();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AntiAttack.b = KeyCombiner.a(1861273707561482282L, 3436452508365949529L, MethodHandles.lookup().lookupClass()).a(114099128659645L);
                        EnumHolder135 = var20 = AntiAttack.b ^ 72188417331038L;
                        var22Fixall = EnumHolder135 ^ 73997071877954L;
                        var24_2 = EnumHolder135 ^ 95515715354761L;
                        AntiAttack.f = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[10];
                        var16_6 = 0;
                        var15_7 = "\"\u00f8h\u0012\\:\u0017\"\u00a8>{r\u00fbu \u00b4 \u00bf\u001b\u00f9l\u00d8\u0018\u00dc\u00d8\u000e\u0097S#\u00fa\u0099o\u00a1e\u0096;[Rx\u0006\u00b2\"\u0086\u0017\u0003\u00b06\u00cf\u00e0 \u00b3#\u009c\u008c\u00d9';_\u008a=\u00a7\u00dc\u00b8\u00c3?\u000e\u00d4B\u00cb\u00a0\u00e4S\u00d6\u00b9\f\u009c*\u0015m8\u0093\u0018 pp\u00dd\u00e4K\u00d6\u0012\u00ed\u00a3\u0099\u00ba\u0006\u00cfjp:\u00dc\u00bb\u00b7\u0096\u00bb\u00d7b\u00b1\u00fa\u009e\u00ef\u00fe\u0083i\u00e4)\u0010\r\u00ba4\u00a4L\u001f\u0014Fq\u00a0\f\u00f7\u0086W:\u0081\u0018\u00c8W\u0091\u00ba\u00d8\u009e\u0001\u00e3\u000e\u00d7,\u00e5\u009d|6\u009a\u0087\u00e5<,\u00eee\u00c4\u00da\u0010m\u00fe\u00ee\u00def\u00fd\b\\k5j\u00d3\u00f7\u0098\u00cb!\u0018\u009d\u00d9J\u0011\u00e5\u0096\u001eX\"\u00c9\u00d2\u008eO\u00c9\u0013D\u00f6?f\u008b\u00af\u00a4\u00fa\u00bc";
                        var17_8 = "\"\u00f8h\u0012\\:\u0017\"\u00a8>{r\u00fbu \u00b4 \u00bf\u001b\u00f9l\u00d8\u0018\u00dc\u00d8\u000e\u0097S#\u00fa\u0099o\u00a1e\u0096;[Rx\u0006\u00b2\"\u0086\u0017\u0003\u00b06\u00cf\u00e0 \u00b3#\u009c\u008c\u00d9';_\u008a=\u00a7\u00dc\u00b8\u00c3?\u000e\u00d4B\u00cb\u00a0\u00e4S\u00d6\u00b9\f\u009c*\u0015m8\u0093\u0018 pp\u00dd\u00e4K\u00d6\u0012\u00ed\u00a3\u0099\u00ba\u0006\u00cfjp:\u00dc\u00bb\u00b7\u0096\u00bb\u00d7b\u00b1\u00fa\u009e\u00ef\u00fe\u0083i\u00e4)\u0010\r\u00ba4\u00a4L\u001f\u0014Fq\u00a0\f\u00f7\u0086W:\u0081\u0018\u00c8W\u0091\u00ba\u00d8\u009e\u0001\u00e3\u000e\u00d7,\u00e5\u009d|6\u009a\u0087\u00e5<,\u00eee\u00c4\u00da\u0010m\u00fe\u00ee\u00def\u00fd\b\\k5j\u00d3\u00f7\u0098\u00cb!\u0018\u009d\u00d9J\u0011\u00e5\u0096\u001eX\"\u00c9\u00d2\u008eO\u00c9\u0013D\u00f6?f\u008b\u00af\u00a4\u00fa\u00bc".length();
                        var14_9 = 16;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AntiAttack.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "8 \u00f9Z\u0081\u00df|ZW\u00bcm\u0005zTl\u00a9\u0018`;\u0014\u008b'\u00e9\u00a7\u00efs\u00a9=\u00e8l\u00ea\u00b5^3\u00fcl\u00fd2.9\u00ba";
                            var17_8 = "8 \u00f9Z\u0081\u00df|ZW\u00bcm\u0005zTl\u00a9\u0018`;\u0014\u008b'\u00e9\u00a7\u00efs\u00a9=\u00e8l\u00ea\u00b5^3\u00fcl\u00fd2.9\u00ba".length();
                            var14_9 = 16;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AntiAttack.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                AntiAttack.d = var18_5;
                AntiAttack.e = new String[10];
                var1_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_13 = 1; var2_13 < 8; ++var2_13) {
                    v10 = v10;
                    v10[var2_13] = (byte)(var20 << var2_13 * 8 >>> 56);
                }
                var1_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_14 = new long[WatermarkWidget];
                var4_15 = 0;
                var5_16 = "\u00fa\u000e\r=\u00d2\u00c8\u00c9\u0000\r\u00cb\u007f\u009f\u001e\u009c\u0080\u00db";
                var6_17 = "\u00fa\u000e\r=\u00d2\u00c8\u00c9\u0000\r\u00cb\u007f\u009f\u001e\u009c\u0080\u00db".length();
                var3_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var0_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var3_18 < var6_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var5_16.substring(var3_18, var3_18 += 8).getBytes("ISO-8859-1");
            v11 = var4_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var1_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        var26_22 = new KProperty[3];
        3190983853911069348L ^ var20;
        701736651146804005L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(AntiAttack.class, "friends", "getFriends()Z", 0));
        953115623987181742L ^ var20;
        6495287546221908121L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(AntiAttack.class, "villagers", "getVillagers()Z", 0));
        8299111800086777140L ^ var20;
        4299554283545926624L ^ var20;
        var26_22[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AntiAttack.class, "zoglins", "getZoglins()Z", 0));
        AntiAttack.r = var26_22;
        AntiAttack.y = new AntiAttack(var24_2);
        4097163277159200611L ^ var20;
        AntiAttack.W = SettingFactory.R(AntiAttack.y, "friends", true, null, null, (int)var0_14[1], var22Fixall, null);
        2050262379401076862L ^ var20;
        AntiAttack.c = SettingFactory.R(AntiAttack.y, "villagers", true, null, null, (int)var0_14[0], var22Fixall, null);
        2373167700271888960L ^ var20;
        AntiAttack.m = SettingFactory.R(AntiAttack.y, "zoglins", true, null, null, (int)var0_14[0], var22Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2BB;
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
                throw new RuntimeException("su/catlean/AntiAttack", exception);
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
            AntiAttack.e[n11] = AntiAttack.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiAttack.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiAttack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAttack.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

