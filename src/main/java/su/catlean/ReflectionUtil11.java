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
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.Notifications;
import su.catlean.AsyncTerrainLoader;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.IPasteable;
import su.catlean.ReflectionUtil12;
import su.catlean.ReflectionUtil22;
import su.catlean.FileUtil;
import su.catlean.ItemUtil;
import su.catlean.StaffDetector;
import su.catlean.RenderUtil;
import su.catlean.EntityUtil19;
import su.catlean.gofra.Gofra;
import su.catlean.RenderShapeBatch;
import su.catlean.MovementEngine;
import su.catlean.RotationUtil;
import su.catlean.KeyCombiner;
import su.catlean.WorldUtil04;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil99;
import su.catlean.ClientIdentity;
import su.catlean.InteractionManager;
import su.catlean.GuiUtil21;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.ConfigParser;
import su.catlean.HDhNpc;
import su.catlean.ServerPlayers;
import su.catlean.ReflectionUtil152;
import su.catlean.ShaderManager;
import su.catlean.RenderUtil08;
import su.catlean.ThreadUtil02;
import su.catlean.EntityUtil28;
import su.catlean.EntityUtil29;
import su.catlean.ReflectionUtil165;
import su.catlean.InputManager;
import su.catlean.ApiClient;

public final class ReflectionUtil11 {
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;

    public static final void p(long a10, @NotNull IPasteable $this$bus) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$bus, b);
        CallSite callSite = ReflectionInterop.a("A", (long)1901840943959849119L, (long)a10);
        Object[] objectArray = new Object[ReflectionUtil11.a("k", (int)29130, (long)(0x1ABBDD650D6ED189L ^ a10))];
        objectArray[0] = $this$bus;
        objectArray[1] = FileUtil.S;
        objectArray[WatermarkWidget] = ConfigParser.w;
        objectArray[3] = ReflectionUtil152.F;
        objectArray[4] = CrystalDamageCalc.O;
        objectArray[5] = RenderShapeBatch.M;
        objectArray[ReflectionUtil11.a("k", (int)8444, (long)(0x4E5B786205AA80A4L ^ a10))] = StaffDetector.N;
        objectArray[ReflectionUtil11.a("k", (int)17781, (long)(0x57F16F86056A652CL ^ a10))] = EntityUtil28.o;
        objectArray[ReflectionUtil11.a("k", (int)4144, (long)(0x73C697C1079A3067L ^ a10))] = InputManager.Z;
        objectArray[ReflectionUtil11.a("k", (int)22592, (long)(0x7CFE15F1D135F80FL ^ a10))] = ItemUtil.I;
        objectArray[ReflectionUtil11.a("k", (int)20579, (long)(0x58A26312B763F032L ^ a10))] = GuiUtil21.A;
        objectArray[ReflectionUtil11.a("k", (int)7558, (long)(0x60B8D40F27573DD0L ^ a10))] = ReflectionUtil165.E;
        objectArray[ReflectionUtil11.a("k", (int)18379, (long)(0x7A8E8338646D6786L ^ a10))] = Notifications.e;
        objectArray[ReflectionUtil11.a("k", (int)2895, (long)(0xBAA5DC97F042B1CL ^ a10))] = MovementEngine.v;
        objectArray[ReflectionUtil11.a("k", (int)28570, (long)(0x9379FB59DF8CFC8L ^ a10))] = ServerPlayers.c;
        objectArray[ReflectionUtil11.a("k", (int)1575, (long)(0x6B3D74B812012663L ^ a10))] = RotationUtil.l;
        objectArray[ReflectionUtil11.a("k", (int)31080, (long)(0x3C7C248B53C9D936L ^ a10))] = InteractionManager.n;
        objectArray[ReflectionUtil11.a("k", (int)19432, (long)(0x4ABEB64D68A76BBDL ^ a10))] = EntityUtil29.o;
        objectArray[ReflectionUtil11.a("k", (int)26119, (long)(0x53BB50665D6A4642L ^ a10))] = ThreadUtil02.p;
        objectArray[ReflectionUtil11.a("k", (int)13746, (long)(0x258C05EC3C3B95FEL ^ a10))] = HDhNpc.Z;
        objectArray[ReflectionUtil11.a("k", (int)28678, (long)(0xA156B81615D046L ^ a10))] = ClientIdentity.N;
        objectArray[ReflectionUtil11.a("k", (int)24023, (long)(0x5A06200A8DC27D99L ^ a10))] = WorldUtil04.s;
        objectArray[ReflectionUtil11.a("k", (int)17462, (long)(0x563EC121064BE47FL ^ a10))] = InteractUtil.j;
        objectArray[ReflectionUtil11.a("k", (int)31478, (long)(0x86637576C17DAB0L ^ a10))] = ReflectionUtil12.a;
        objectArray[ReflectionUtil11.a("k", (int)7679, (long)(0x40997B354BA63DAFL ^ a10))] = RenderUtil08.M;
        objectArray[ReflectionUtil11.a("k", (int)2671, (long)(0x752560FA96952A25L ^ a10))] = ReflectionUtil22.x;
        objectArray[ReflectionUtil11.a("k", (int)5635, (long)(0x4765505623973642L ^ a10))] = ApiClient.l;
        objectArray[ReflectionUtil11.a("k", (int)11310, (long)(0x7E6680E3364F8C75L ^ a10))] = EntityUtil19.Y;
        objectArray[ReflectionUtil11.a("k", (int)16275, (long)(0x789F8DC0DDCA1FD1L ^ a10))] = LambdaFn01.V;
        objectArray[ReflectionUtil11.a("k", (int)4817, (long)(0x5FA9756099E5B299L ^ a10))] = AsyncTerrainLoader.f;
        objectArray[ReflectionUtil11.a("k", (int)24984, (long)(0x5603C7078FFD41CCL ^ a10))] = RenderUtil.E;
        objectArray[ReflectionUtil11.a("k", (int)8702, (long)(0x1DD426BD7B301A4L ^ a10))] = ProjectionUtil.A;
        objectArray[ReflectionUtil11.a("k", (int)14816, (long)(0x1CE75E00795019ABL ^ a10))] = ShaderManager.S;
        objectArray[ReflectionUtil11.a("k", (int)80, (long)(0x30BCB9DC28D02017L ^ a10))] = ReflectionUtil99.s;
        Gofra.INSTANCE.plugAll(objectArray);
        CallSite callSite2 = callSite;
        try {
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)1890827075558300038L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    ReflectionUtil11.a = KeyCombiner.a(4745096041572159429L, 7660033832410172300L, MethodHandles.lookup().lookupClass()).a(210561845123891L);
                    var11 = ReflectionUtil11.a ^ 137251239986737L;
                    var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    break block12;
lbl13:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var15_3 = var13Fixall.doFinal("\u00fb\u0017X\u0006\u00839\u00ba#".getBytes("ISO-8859-1"));
                ** while (true)
                ReflectionUtil11.b = ReflectionUtil11.a(var15_3).intern();
                ReflectionUtil11.e = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                Internal36 = SecretKeyFactory.getInstance("DES");
                ReflectionUtil156 = new byte[8];
                EnumHolder136 = ReflectionUtil156;
                ReflectionUtil156[0] = (byte)(var11 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    EnumHolder136 = EnumHolder136;
                    EnumHolder136[var1_5] = (byte)(var11 << var1_5 * 8 >>> 56);
                }
                var0_4.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[29];
                var3_7 = 0;
                var4_8 = "\r\u00ca\u00d6\u000e\u00ad\u0087\u0001\u008cy\u00cf\u00f7\t\u00ba8q\u001e\u0091\u00b7\u0093q\u00ea,\u00few]\u00825\u00cc =\u007fWh\u00a4\\\u00bcJt\u009d\u00f1-A\u0015\u00cfY\u00b1\u0088R\u0080\u0093\u00d4\u0090<\u00f9\u00bb\u00d2`p-\u00ef\u00ea~\u000b\u0007f\u00da\u0018\u00d9\u00edy\u0094\u00d6\u00d1W\u0089%+j\u001e\u00ab!\u00a1[\u00d7\u0013\u00ff\u00b0\u0090\u0000\u00b9\u001a4\"4\u00e8\u00e9\u00eb\u00d6\u00d6\u00c3\u00c06mK\u00f6\u00c6.\u00f3\u00e5\u001f\u00b6\u00bc\u00c4F\u00d8\u00fd+\u00cd\u00e5XgK\u008d;h\u0007R\u0097\u00f2\u009a\u00b9*\u00fa\u00eb\u0001`NO\u009d\u00abw\u00d6\u0002\u009e\u00c1\u00d8\u00c1\u0014\u00f5|;\u0096\u00ad\u0083\u00e7\u00f2XZ#3Td\u00c9\u00bcK\u00baU\u00078\u00f2\u0004BkaQK\u00dc\u00d8\u0015\u0082&5\u001e\u00e2 \u00e3\u0012\u00c7?\u00cbv\u0089ct\u0097A!\r\u0082\u00a7\u00f7oo\u00ee\u0006w\u0001\u00c2+\u00ab\u00ca\t\u000e\u00e6\u00c0\u00de";
                var5_9 = "\r\u00ca\u00d6\u000e\u00ad\u0087\u0001\u008cy\u00cf\u00f7\t\u00ba8q\u001e\u0091\u00b7\u0093q\u00ea,\u00few]\u00825\u00cc =\u007fWh\u00a4\\\u00bcJt\u009d\u00f1-A\u0015\u00cfY\u00b1\u0088R\u0080\u0093\u00d4\u0090<\u00f9\u00bb\u00d2`p-\u00ef\u00ea~\u000b\u0007f\u00da\u0018\u00d9\u00edy\u0094\u00d6\u00d1W\u0089%+j\u001e\u00ab!\u00a1[\u00d7\u0013\u00ff\u00b0\u0090\u0000\u00b9\u001a4\"4\u00e8\u00e9\u00eb\u00d6\u00d6\u00c3\u00c06mK\u00f6\u00c6.\u00f3\u00e5\u001f\u00b6\u00bc\u00c4F\u00d8\u00fd+\u00cd\u00e5XgK\u008d;h\u0007R\u0097\u00f2\u009a\u00b9*\u00fa\u00eb\u0001`NO\u009d\u00abw\u00d6\u0002\u009e\u00c1\u00d8\u00c1\u0014\u00f5|;\u0096\u00ad\u0083\u00e7\u00f2XZ#3Td\u00c9\u00bcK\u00baU\u00078\u00f2\u0004BkaQK\u00dc\u00d8\u0015\u0082&5\u001e\u00e2 \u00e3\u0012\u00c7?\u00cbv\u0089ct\u0097A!\r\u0082\u00a7\u00f7oo\u00ee\u0006w\u0001\u00c2+\u00ab\u00ca\t\u000e\u00e6\u00c0\u00de".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    EnumHolder137 = var6_6;
                    ReflectionUtil157 = var3_7++;
                    RenderUtil08 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[WatermarkWidget] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    ItemUtil10 = -1;
                    break block10;
                    break;
                }
lbl44:
                // 1 sources

                while (true) {
                    EnumHolder137[ReflectionUtil157] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "\u00bd\u00c6\u00f2q!W\u00cc\u00e3\u0019\u00d2\u00c5\u0096\u00d7\u0086P\u0099";
                    var5_9 = "\u00bd\u00c6\u00f2q!W\u00cc\u00e3\u0019\u00d2\u00c5\u0096\u00d7\u0086P\u0099".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        EnumHolder137 = var6_6;
                        ReflectionUtil157 = var3_7++;
                        RenderUtil08 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[WatermarkWidget] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        ItemUtil10 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl57:
                // 1 sources

                while (true) {
                    EnumHolder137[ReflectionUtil157] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block11;
                    break;
                }
            }
            var8_12 = RenderUtil08;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[WatermarkWidget] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (ItemUtil10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl70:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil11.c = var6_6;
        ReflectionUtil11.d = new Integer[29];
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B53;
        if (d[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = c[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil11", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil11.d[n11] = n12;
        }
        return d[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil11.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

