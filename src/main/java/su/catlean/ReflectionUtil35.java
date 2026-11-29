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

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil37;
import su.catlean.InventorySnapshot;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil161;

public final class ReflectionUtil35
extends ReflectionUtil37 {
    @NotNull
    private final ReflectionUtil161 u;
    @NotNull
    private final File A;
    public InventorySnapshot e;
    public List N;
    private static final long b;
    private static final String[] d;
    private static final String[] g;
    private static final Map h;
    private static final long j;

    public ReflectionUtil35(@NotNull Json json, @NotNull ReflectionUtil161 sharedSource, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x547AE78F8EE3L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil35.b("i", (int)13418, (long)(0x28F6116D91C37B55L ^ a10))));
        Intrinsics.checkNotNullParameter(sharedSource, (String)((Object)ReflectionUtil35.b("i", (int)24303, (long)(0x2C8BDD30EBAC91D2L ^ a10))));
        super(n10, (char)n11, json, (char)n12);
        this.u = sharedSource;
        this.A = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil35.b("i", (int)5512, (long)(0x4C847B9F7089DAB6L ^ a10))));
    }

    @Override
    @NotNull
    public File K() {
        return this.A;
    }

    @NotNull
    public final InventorySnapshot G(long l10) {
        block4: {
            block5: {
                l10 = b ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-4726451703249068417L, (long)l10);
                try {
                    InventorySnapshot f62;
                    try {
                        if (callSite == false) break block4;
                        f62 = this.e;
                        if (f62 == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    return f62;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil35.b("i", (int)23125, (long)(0x1A4E917FB472333CL ^ l10))));
        }
        return null;
    }

    public final void d(long a10, @NotNull InventorySnapshot f62) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(f62, (String)((Object)ReflectionUtil35.b("i", (int)24967, (long)(0x5FEB720F7D80BF3EL ^ a10))));
        this.e = f62;
    }

    @NotNull
    public final List L(long l10) {
        block4: {
            block5: {
                l10 = b ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)1957665967107291964L, (long)l10);
                try {
                    List list;
                    try {
                        if (callSite == false) break block4;
                        list = this.N;
                        if (list == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    return list;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil35.b("i", (int)7829, (long)(0x58AD7252448852BAL ^ l10))));
        }
        return null;
    }

    public final void w(long a10, @NotNull List list) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil35.b("i", (int)27491, (long)(0x6C70969B3721EDDAL ^ a10))));
        this.N = list;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void N(long var1Fixall) {
        block48: {
            block47: {
                block46: {
                    EnumHolder135 = var1Fixall;
                    var3_2 = EnumHolder135 ^ 50428096119625L;
                    var5_3 = EnumHolder135 ^ 92696383072434L;
                    var7_4 = EnumHolder135 ^ 9743520555563L;
                    var9_5 = EnumHolder135 ^ 3583761379514L;
                    var11_6 = EnumHolder135 ^ 7213886294721L;
                    Proxy = ReflectionInterop.a("A", (long)4865757736823365L, (long)var1Fixall);
                    this.K().mkdirs();
                    var13_7 = Proxy;
                    var31_8 = this;
                    try {
                        block41: {
                            block42: {
                                block39: {
                                    block40: {
                                        block38: {
                                            block49: {
                                                var14_9 = this;
                                                var32_10 = var31_8;
                                                var15_11 = false;
                                                ShaderManager = var14_9.K().exists();
                                                if (var13_7 != false) break block38;
                                                if (!ShaderManager) ** GOTO lbl47
                                                break block49;
                                                catch (Exception Internal36) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block50: {
                                                    ReflectionUtil156 = var14_9.K();
                                                    if (var13_7 != false) break block39;
                                                    break block50;
                                                    catch (Exception EnumHolder136) {
                                                        throw new Exception();
                                                    }
                                                }
                                                ShaderManager = ReflectionUtil156.isDirectory();
                                            }
                                            catch (Exception EnumHolder137) {
                                                throw new Exception();
                                            }
                                        }
                                        try {
                                            if (ShaderManager) break block40;
lbl47:
                                            // WatermarkWidget sources

                                            ReflectionUtil157 = (List<T>)new ArrayList<E>();
                                            break block41;
                                        }
                                        catch (Exception RenderUtil08) {
                                            throw new Exception();
                                        }
                                    }
                                    ReflectionUtil156 = var14_9.K();
                                }
                                var16_14 = ReflectionUtil156.listFiles();
                                try {
                                    ItemUtil10 = var16_14;
                                    if (var13_7 != false) break block42;
                                    if (ItemUtil10 == null) ** break block43
                                }
                                catch (Exception v10) {
                                    throw new Exception();
                                }
                                ItemUtil10 = var16_14;
                            }
                            var17_17 = ItemUtil10;
                            var18_19 = false;
                            var19_22 = var17_17;
                            var20_25 = new ArrayList<E>();
                            var21_27 = false;
                            var22_29 = 0;
                            var23_30 = var19_22.length;
                            while (var22_29 < var23_30) {
                                block44: {
                                    block51: {
                                        block45: {
                                            block52: {
                                                var25_33 = var24_32 /* !! */  = var19_22[var22_29];
                                                var26_34 = false;
                                                Intrinsics.checkNotNull(var25_33);
                                                v11 = var13_7;
                                                if (var1Fixall < 0L) ** GOTO lbl86
                                                if (v11 != false) ** break block43
                                                v11 = var13_7;
lbl86:
                                                // WatermarkWidget sources

                                                if (var1Fixall < 0L) break block44;
                                                if (v11 != false) break block51;
                                                break block52;
                                                catch (Exception v12) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block53: {
                                                    if (!Intrinsics.areEqual(FilesKt.getExtension(var25_33), ReflectionUtil35.b("i", (int)10079, (long)(8713292421071368445L ^ var1Fixall)))) break block45;
                                                    break block53;
                                                    catch (Exception v13) {
                                                        throw new Exception();
                                                    }
                                                }
                                                var20_25.add((File)var24_32 /* !! */ );
                                            }
                                            catch (Exception v14) {
                                                throw new Exception();
                                            }
                                        }
                                        ++var22_29;
                                    }
                                    v11 = var13_7;
                                }
                                if (v11 == false) continue;
                                break;
                            }
                            var18_20 = (List)var20_25;
                            var19_23 = false;
                            var20_25 = var18_20;
                            var21_28 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var18_20, (int)ReflectionUtil35.j));
                            var22_29 = 0;
                            if (var1Fixall >= 0L) {
                                var23_31 = var20_25.iterator();
                                block27: while (var23_31.hasNext()) {
                                    var25_33 = var24_32 /* !! */  = var23_31.next();
                                    var27_35 = var21_28;
                                    var26_34 = false;
                                    var28_36 = ReflectionUtil37.D((ReflectionUtil37)var14_9);
                                    Intrinsics.checkNotNull(var25_33);
                                    var29_37 = FilesKt.readText$default(var25_33, null, 1, null);
                                    var30_38 = false;
                                    try {
                                        var28_36.getSerializersModule();
                                        var27_35.add(var28_36.decodeFromString(InventorySnapshot.z.X(), var29_37));
                                        do {
                                            v15 = var13_7;
                                            if (var1Fixall >= 0L) {
                                                if (v15 != false) ** break block43
                                                v15 = var13_7;
                                            }
                                            if (v15 == false) continue block27;
                                        } while (var1Fixall <= 0L);
                                        break;
                                    }
                                    catch (Exception v16) {
                                        throw new Exception();
                                    }
                                }
                                var18_20 = CollectionsKt.toMutableList((List)var21_28);
                                try {
                                    ReflectionUtil157 = var18_20;
                                    if (var13_7 != false) break block41;
                                    if (ReflectionUtil157 == null) ** break block43
                                }
                                catch (Exception v17) {
                                    throw new Exception();
                                }
                                ReflectionUtil157 = var18_20;
                            } else {
                                ReflectionUtil157 = new ArrayList<E>();
                            }
                        }
                        v18 = var32_10;
                        var14_9 = ReflectionUtil157;
                    }
                    catch (Exception var15_12) {
                        v18 = var31_8;
                        Mc.T().warn((String)ReflectionUtil35.b("i", (int)2407, (long)(55875345146076877L ^ var1Fixall)));
                        var14_9 = new ArrayList<E>();
                    }
                    v18.w(var5_3, (List)var14_9);
                    var15_13 = this.L(var7_4);
                    var31_8 = this;
                    var16_15 = false;
                    var17_17 = var15_13.iterator();
                    block29: while (var17_17.hasNext()) {
                        v19 = var17_17.next();
                        block30: while (true) {
                            v20 = var18_21 = v19;
                            do {
                                var19_24 = v20;
                                var20_26 = false;
                                if (!Intrinsics.areEqual(var19_24.h(), this.u.A(var3_2).x())) continue block29;
                                v19 = var18_21;
                                if (var1Fixall <= 0L) continue block30;
                            } while (var13_7 != false);
                            break;
                        }
                        break block46;
                    }
                    v19 = null;
                }
                try {
                    try {
                        v21 = var31_8;
                        v22 = v19;
                        if (var13_7 != false) break block47;
                        v23 = v22;
                        if (v22 == null) {
                        }
                        break block48;
                    }
                    catch (Exception v24) {
                        throw new Exception();
                    }
                    v22 = new InventorySnapshot(this.u.A(var3_2).x(), var11_6, new LinkedHashMap<K, V>());
                }
                catch (Exception v25) {
                    throw new Exception();
                }
            }
            var16_16 = var15_13 = v22;
            var31_8 = v21;
            var17_18 = false;
            this.L(var7_4).add(var16_16);
            v21 = var31_8;
            v23 = var15_13;
        }
        v21.d(var9_5, (InventorySnapshot)v23);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x135AD3E41D9EL;
        Iterable iterable = this.L(l11);
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-63791783468409078L, (long)l10);
        block2: for (Object t10 : iterable) {
            Object object;
            InventorySnapshot f62 = (InventorySnapshot)t10;
            boolean bl3 = false;
            Object object2 = object = new File(this.K(), f62.h() + (String)((Object)ReflectionUtil35.b("i", (int)11643, (long)(0x2BE06C2CB9090566L ^ l10))));
            boolean bl4 = false;
            ((File)object2).createNewFile();
            File file = object;
            object = this.M();
            object2 = f62;
            bl4 = false;
            try {
                ((Json)object).getSerializersModule();
                FilesKt.writeText$default(file, ((Json)object).encodeToString(InventorySnapshot.z.X(), object2), null, WatermarkWidget, null);
                do {
                    CallSite callSite2 = callSite;
                    if (l10 >= 0L) {
                        if (callSite2 == false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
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
                    ReflectionUtil35.b = KeyCombiner.a(2460762222238586319L, 5885245737116260641L, MethodHandles.lookup().lookupClass()).a(275441087102348L);
                    ReflectionUtil35.h = new HashMap<K, V>(13);
                    var5 = ReflectionUtil35.b ^ 98903775739423L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[10];
                    var12_4 = 0;
                    var11_5 = "\u00e0\u00dd\u009emJ\u00adwV\u00b9?\u009bT\t\u00f4\u00ab\u0092PM\u00bb\u00df\u0093-\u00cfpo>A\u0013\u008dn\u00cdn\u0091.\u008c\u00b3O\u00f6S\"\u0098<\u00c2Mm\u00156\u0080\u00a9?M\u0007\u00df~tmcX\u009a\u009d\u00bez@9\u009f\u009eF)\u00ffd\u000b\u0017c\u00fbt\u00b49f\u0080\u0090\u00c9\u001c~\u0018\u00ceg\u008e*\u00efx`\u00ae\u00d0f\u0002\u00faI\u0010\u00f9K\u0001\u00b2|f\u00980\u00d2T\u00e6\u0082\u0091\u008a\u00dc\u00f9\u0010xR\u00a1GU\u00cc\u00ac\u0084]\u001f\u00be\u00daa\u0016O^\u0010\u00f4n\u00eb6D\u00cb\u00c7-f1\u00dc\u00d1\u00ed\u000eUN\u0018\u0018g\u00a9\u00a6\u00fa\u009e\u001d\u00df?\u0000r\u00bcY[\u0012\u00a0/fS\u008cQ0B\u0096 \u0013\u0006XI\u0086\u00aa0\u00c0\u008a\u0087Z`:\u009a\u00be\u00f3(\u00de\u00a7}\u00b5JD\u00b2tN9\u0091\u00bb\u00aer\u00ba\u0010\u0090W'\u0015Z@\u00f7'G;\u0093\u00a7m\u00be\u000b\u00ab";
                    var13_6 = "\u00e0\u00dd\u009emJ\u00adwV\u00b9?\u009bT\t\u00f4\u00ab\u0092PM\u00bb\u00df\u0093-\u00cfpo>A\u0013\u008dn\u00cdn\u0091.\u008c\u00b3O\u00f6S\"\u0098<\u00c2Mm\u00156\u0080\u00a9?M\u0007\u00df~tmcX\u009a\u009d\u00bez@9\u009f\u009eF)\u00ffd\u000b\u0017c\u00fbt\u00b49f\u0080\u0090\u00c9\u001c~\u0018\u00ceg\u008e*\u00efx`\u00ae\u00d0f\u0002\u00faI\u0010\u00f9K\u0001\u00b2|f\u00980\u00d2T\u00e6\u0082\u0091\u008a\u00dc\u00f9\u0010xR\u00a1GU\u00cc\u00ac\u0084]\u001f\u00be\u00daa\u0016O^\u0010\u00f4n\u00eb6D\u00cb\u00c7-f1\u00dc\u00d1\u00ed\u000eUN\u0018\u0018g\u00a9\u00a6\u00fa\u009e\u001d\u00df?\u0000r\u00bcY[\u0012\u00a0/fS\u008cQ0B\u0096 \u0013\u0006XI\u0086\u00aa0\u00c0\u008a\u0087Z`:\u009a\u00be\u00f3(\u00de\u00a7}\u00b5JD\u00b2tN9\u0091\u00bb\u00aer\u00ba\u0010\u0090W'\u0015Z@\u00f7'G;\u0093\u00a7m\u00be\u000b\u00ab".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil35.b(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "1\u00d2\u00f1\u00ca\u00e2\u00e6)\u00b8:\u000fC\u0007\u00d1\u0098\u001dO\u0010\u009eW\u00f3;kY\u0010\u001alq\u001e\u001ct\u0094V\u00c9";
                        var13_6 = "1\u00d2\u00f1\u00ca\u00e2\u00e6)\u00b8:\u000fC\u0007\u00d1\u0098\u001dO\u0010\u009eW\u00f3;kY\u0010\u001alq\u001e\u001ct\u0094V\u00c9".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil35.b(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            ReflectionUtil35.d = var14_3;
            ReflectionUtil35.g = new String[10];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = 1490825600309748479L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil35.j = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5694;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil35", exception);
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
            ReflectionUtil35.g[n11] = ReflectionUtil35.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil35.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil35" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil35.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

