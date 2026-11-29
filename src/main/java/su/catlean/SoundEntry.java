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
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ReflectionUtil77;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.SoundUtil01;
import su.catlean.Mc;

public final class SoundEntry {
    @NotNull
    private final String J;
    private final float U;
    @NotNull
    private final SoundEvent z;
    private static int[] H;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public SoundEntry(@NotNull String name, long a10, float volume) {
        long l10 = (a10 = a ^ a10) ^ 0x18A96461C6EFL;
        Intrinsics.checkNotNullParameter(name, (String)((Object)SoundEntry.a("h", (int)28224, (long)(0x7FA8C154F352811L ^ a10))));
        this.J = name;
        this.U = volume;
        Identifier identifier = ReflectionUtil77.O(l10, (String)((Object)SoundEntry.a("h", (int)11833, (long)(0x71BD838E7FC2E869L ^ a10))) + this.J);
        SoundEvent soundEvent = SoundEvent.Flight((Identifier)identifier);
        Intrinsics.checkNotNullExpressionValue(soundEvent, (String)((Object)SoundEntry.a("h", (int)16293, (long)(0x393F1DB2182CF9F3L ^ a10))));
        this.z = soundEvent;
        Registry.register((Registry)Registries.SOUND_EVENT, (Identifier)identifier, (Object)this.z);
    }

    @NotNull
    public final String u() {
        return this.J;
    }

    public final float v() {
        return this.U;
    }

    public final void S(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x48D1D76EB93AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).executeSync(() -> SoundEntry.W(this));
    }

    public final void G(@NotNull Vec3d vec, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x3B9E8A3EC272L;
        Intrinsics.checkNotNullParameter(vec, (String)((Object)SoundEntry.a("h", (int)3404, (long)(0x1BBBE455C6555575L ^ a10))));
        this.A(vec.x, vec.y, l10, vec.z);
    }

    public final void A(double x10, double y10, long a10, double z10) {
        long l10 = (a10 = a ^ a10) ^ 0x13BB4EFE72A3L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).executeSync(() -> SoundEntry.U(x10, y10, z10, this));
    }

    @NotNull
    public final String z() {
        return this.J;
    }

    public final float h() {
        return this.U;
    }

    @NotNull
    public final SoundEntry L(@NotNull String name, float volume, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x3936DEE80635L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)SoundEntry.a("h", (int)26964, (long)(0xB0C6AC36A5286B0L ^ a10))));
        return new SoundEntry(name, l10, volume);
    }

    public static SoundEntry l(SoundEntry g62, byte by2, int n10, String string, float f10, int n11, int n12, Object object) {
        SoundEntry g63;
        block9: {
            int n13;
            long l10;
            long l11;
            block7: {
                block8: {
                    l11 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ a;
                    l10 = l11 ^ 0x2466F118F84CL;
                    CallSite callSite = ReflectionInterop.a("A", (long)908885598304235453L, (long)l11);
                    try {
                        n13 = n11 & 1;
                        if (callSite == null) break block7;
                        if (n13 == 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    string = g62.J;
                }
                n13 = n11 & WatermarkWidget;
            }
            if (n13 != 0) {
                f10 = g62.U;
            }
            try {
                g63 = g62.L(string, f10, l10);
                Object object2 = ReflectionInterop.a("A", (long)886625404405549351L, (long)l11);
                if (n10 >= 0) {
                    if (object2 != null) break block9;
                    object2 = new int[1];
                }
                ReflectionInterop.a("A", (Object)object2, (long)869289622637575601L, (long)l11);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return g63;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1D7FFB6454F7L;
        long cfr_ignored_0 = 0x7E298066961027B7L ^ l10;
        long cfr_ignoredFixall = 0x630726EC9EA934C4L ^ l10;
        return "Sound(name=" + this.J + ", volume=" + this.U + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x47DA82769440L;
        int n11 = this.J.hashCode();
        n11 = n11 * (int)e + Float.hashCode(this.U);
        CallSite callSite = ReflectionInterop.a("A", (long)-4989366208893298206L, (long)l10);
        try {
            n10 = n11;
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-4978261990954927790L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    SoundEntry g62;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x2DF94FC92B3CL;
                                        callSite = ReflectionInterop.a("A", (long)413873759840921246L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite == null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite == null) break block18;
                                        if (object instanceof SoundEntry) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            object = other;
                        }
                        g62 = (SoundEntry)object;
                        try {
                            try {
                                n10 = Intrinsics.areEqual(this.J, g62.J);
                                if (callSite == null) break block20;
                                if (n10 != 0) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = Float.compare(this.U, g62.U);
                }
                try {
                    try {
                        if (callSite == null) break block22;
                        if (n10 == 0) break block23;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    private static final void W(SoundEntry g62) {
        long l10 = a ^ 0x50095345C049L;
        long l11 = l10 ^ 0x66F3B7E29D15L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        SoundEvent soundEvent = g62.z;
        SoundCategory soundCategory = SoundCategory.VOICE;
        Random random = SoundInstance.createRandom();
        Mc.H((short)n10, (short)n11, n12).getSoundManager().play((SoundInstance)new SoundUtil01(soundEvent, soundCategory, random));
    }

    private static final void U(double d10, double d11, double d12, SoundEntry g62) {
        long l10 = a ^ 0x49802BE1F886L;
        long l11 = l10 ^ 0x3DF3973E90BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Mc.i((char)n10, n11, (short)n12).playSoundClient(d10, d11, d12, g62.z, SoundCategory.PLAYERS, g62.U, 1.0f, true);
    }

    public static void z(int[] nArray) {
        H = nArray;
    }

    public static int[] C() {
        return H;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    SoundEntry.a = KeyCombiner.a(1900013488683415826L, 4195209014737179696L, MethodHandles.lookup().lookupClass()).a(5518647073885L);
                    var14 = SoundEntry.a ^ 86412641263787L;
                    SoundEntry.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new int[4], (long)5682362998792505040L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[7];
                    var10_4 = 0;
                    var9_5 = "\u0085\u00ec\u008e\u00a6\u008a\u0095h\u00c7\u00efS#=\u00b6\u0015\u00bb\u00cd;*\u00fb\u00be\u009b\u00b1b\u00c7]\u00cf[\u0083;\u00d5\u00ab\u00d0 \u0010\u00f9\u00ddg\u009b\u00b1\r:\u00bfj4\u0003Cmm\u00c7\u00f2\u0096\u000bB\u00d7|\u009d\u00aa,\u00eb\u0091\u00c2|\u0003\u00ac_ \u00be`-\u008e0z\"\u0084\u00c7\u0011\u0010<\u00aa\u00fb\u00e9\u0082\u001d\u000e\u0006\u00a8\u00bd\u00d8\u00f2\u0086o|\u00f1%fH\u00a9\u0007\u0010\u0086\u0095%\u00bb\u001c\u0096\u00c679\u00c4\u00df\u00d6g\u00e5Am8\u00c7\u00c1k\u00e8\u0085kl\u008d\u00e5Ye\u001f\u00f6]\u00bf\u009dT\bQ\u00f0'\u00c1\u0015\u00b8\u00b2.\u0089\u00eeCP\u00f8\u000f\u0082GwW\u00ea\u00a7\u00fa\u009a\u0090\u0081\u00e2\u00c6\u00d9{Ry\u00103,\u00b2\u00fcs\u0013\u00e6";
                    var11_6 = "\u0085\u00ec\u008e\u00a6\u008a\u0095h\u00c7\u00efS#=\u00b6\u0015\u00bb\u00cd;*\u00fb\u00be\u009b\u00b1b\u00c7]\u00cf[\u0083;\u00d5\u00ab\u00d0 \u0010\u00f9\u00ddg\u009b\u00b1\r:\u00bfj4\u0003Cmm\u00c7\u00f2\u0096\u000bB\u00d7|\u009d\u00aa,\u00eb\u0091\u00c2|\u0003\u00ac_ \u00be`-\u008e0z\"\u0084\u00c7\u0011\u0010<\u00aa\u00fb\u00e9\u0082\u001d\u000e\u0006\u00a8\u00bd\u00d8\u00f2\u0086o|\u00f1%fH\u00a9\u0007\u0010\u0086\u0095%\u00bb\u001c\u0096\u00c679\u00c4\u00df\u00d6g\u00e5Am8\u00c7\u00c1k\u00e8\u0085kl\u008d\u00e5Ye\u001f\u00f6]\u00bf\u009dT\bQ\u00f0'\u00c1\u0015\u00b8\u00b2.\u0089\u00eeCP\u00f8\u000f\u0082GwW\u00ea\u00a7\u00fa\u009a\u0090\u0081\u00e2\u00c6\u00d9{Ry\u00103,\u00b2\u00fcs\u0013\u00e6".length();
                    var8_7 = 32;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = SoundEntry.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "r\u00c3\u0017;(\u00dd\u00c9x\u008a\u00ce\u0001\u00ca\u00a4e\u00ff}\u0010\u00d08\u00caw\u00fc\u0085r\u00cf\u00866\u0005T\u0006g\u00fd\u0002";
                        var11_6 = "r\u00c3\u0017;(\u00dd\u00c9x\u008a\u00ce\u0001\u00ca\u00a4e\u00ff}\u0010\u00d08\u00caw\u00fc\u0085r\u00cf\u00866\u0005T\u0006g\u00fd\u0002".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = SoundEntry.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl52:
                    // 1 sources

                    ** continue;
                }
            }
            SoundEntry.b = var12_3;
            SoundEntry.c = new String[7];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = 3643739952938527221L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        SoundEntry.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x35B1;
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
                throw new RuntimeException("su/catlean/SoundEntry", exception);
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
            SoundEntry.c[n11] = SoundEntry.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SoundEntry.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SoundEntry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SoundEntry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

