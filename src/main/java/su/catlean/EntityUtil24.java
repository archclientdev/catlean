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
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.EnumHolder36;
import su.catlean.VN0csc;
import su.catlean.Internal14;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ElytraSwap;

public final class EntityUtil24
implements Internal14 {
    @NotNull
    public static final EntityUtil24 m;
    private static ModuleBase[] O;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil24() {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void m(char a, @NotNull PreSyncEvent e, long a) {
        block29: {
            block32: {
                block33: {
                    block31: {
                        block30: {
                            block27: {
                                EnumHolder135 = var5_4 = (long)a << 48 | a << 16 >>> 16;
                                var7_5 = EnumHolder135 ^ 33924611847019L;
                                var9_6 = EnumHolder135 ^ 15408679288107L;
                                var11_7 = EnumHolder135 ^ 24260316304117L;
                                Proxy = EnumHolder135 ^ 71512471407954L;
                                var13_8 = (int)(Proxy >>> 48);
                                var14_9 = (int)(Proxy << 16 >>> 48);
                                var15_10 = (int)(Proxy << 32 >>> 32);
                                var16_11 = EnumHolder135 ^ 55045807272907L;
                                var18_12 = EnumHolder135 ^ 128993972837877L;
                                var20_13 = EnumHolder135 ^ 17419924241552L;
                                ShaderManager = ReflectionInterop.a("A", (long)3474368429188696727L, (long)var5_4);
                                Intrinsics.checkNotNullParameter(e, "e");
                                var22_14 = ShaderManager;
                                try {
                                    block28: {
                                        try {
                                            try {
                                                try {
                                                    Internal36 = this.T(var9_6);
                                                    if (var22_14 == null) break block27;
                                                    if (Internal36 == 0) break block28;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = FlightEngine.k.jv(var18_12);
                                                EnumHolder136 = var22_14;
                                                if (a >= '\u0000') {
                                                    if (EnumHolder136 == null) break block27;
                                                }
                                                ** GOTO lbl56
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw new NumberFormatException();
                                            }
                                            if (Internal36 != 0) break block29;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Internal36 = FlightEngine.k.h((short)var13_8, (short)var14_9, var15_10);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder136 = var22_14;
lbl56:
                                    // WatermarkWidget sources

                                    if (a > 0L) {
                                        if (EnumHolder136 == null) break block30;
                                        if (Internal36 == 0) break block29;
                                    }
                                    ** GOTO lbl75
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                Internal36 = FlightEngine.k.jd(var20_13);
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                EnumHolder136 = var22_14;
lbl75:
                                // WatermarkWidget sources

                                if (a < '\u0000') ** GOTO lbl95
                                if (EnumHolder136 == null) break block31;
                                if (Internal36 == 0) {
                                }
                                ** GOTO lbl102
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                            Internal36 = Mc.f(var7_5).isGliding();
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (a <= 0L) break block32;
                            EnumHolder136 = var22_14;
lbl95:
                            // WatermarkWidget sources

                            if (EnumHolder136 == null) break block32;
                            if (Internal36 != 0) break block33;
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
lbl102:
                        // WatermarkWidget sources

                        ElytraSwap.P.x(true);
                        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var7_5), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var11_7);
                    }
                    catch (NumberFormatException v14) {
                        throw new NumberFormatException();
                    }
                }
                Internal36 = Mc.f((long)var7_5).age % 3;
            }
            try {
                try {
                    if (Internal36 == 0 || FlightEngine.k.t(var16_11) != EnumHolder36.Motion) break block29;
                }
                catch (NumberFormatException v15) {
                    throw new NumberFormatException();
                }
                e.cancel();
            }
            catch (NumberFormatException v16) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void i(long a10, @NotNull PreElytraEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void p(@NotNull AfterElytraEvent e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Exception decompiling
     */
    @Override
    public void T(@NotNull MoveEvent e, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void y(long a10, @NotNull AfterSendPacket event) {
        Intrinsics.checkNotNullParameter(event, (String)((Object)EntityUtil24.a("f", (int)20587, (long)(0x3AD1AA8D1F970C6EL ^ a10))));
    }

    @Override
    public void D(long a10, @NotNull ReceivePacket e10) {
        block10: {
            int n10;
            block11: {
                Packet<?> packet;
                CallSite callSite;
                long l10;
                block9: {
                    l10 = a10 ^ 0x11DA4AF338F5L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)4299073616825073929L, (long)a10);
                    Intrinsics.checkNotNullParameter(e10, "e");
                    callSite = callSite2;
                    try {
                        try {
                            packet = e10.getPacket();
                            if (callSite == null) break block9;
                            if (!(packet instanceof EntityTrackerUpdateS2CPacket)) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Packet<?> packet2 = e10.getPacket();
                        packet = packet2;
                        Intrinsics.checkNotNull(packet2, (String)((Object)EntityUtil24.a("f", (int)7271, (long)(0x2A239417E02E0959L ^ a10))));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                EntityTrackerUpdateS2CPacket entityTrackerUpdateS2CPacket = (EntityTrackerUpdateS2CPacket)packet;
                try {
                    try {
                        n10 = entityTrackerUpdateS2CPacket.id();
                        if (callSite == null) break block11;
                        if (n10 != Mc.f(l10).getId()) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = entityTrackerUpdateS2CPacket.trackedValues().isEmpty() ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (n10 != 0) {
                return;
            }
            e10.cancel();
        }
    }

    @Override
    public void n(int a10, @NotNull PlayerUpdateEvent e10, char a11, int a12) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void l(long l10) {
    }

    @Override
    public void y(long l10) {
        long l11 = l10 ^ 0x5F9862FF06DFL;
        Mc.f((long)l11).getAbilities().flying = false;
        Mc.f(l11).getAbilities().setFlySpeed(0.05f);
    }

    @Override
    public void B(long a10, @NotNull FireWorkVelocityEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void o(@NotNull SetPoseEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void n(@NotNull ReceivePacket e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    public final boolean T(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0xD20494FE03FL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x6D3B9BCAA58AL;
        return Mc.i((char)n10, n11, (short)n12).getBlockCollisions((Entity)Mc.f(l13), Mc.f(l13).getBoundingBox().expand(-0.25, 0.0, -0.25).offset(0.0, -0.3, 0.0)).iterator().hasNext();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7112927831214341952L, 7901232619855633715L, MethodHandles.lookup().lookupClass()).a(62738936191608L);
        long l10 = a ^ 0x26AC4D1BCD9EL;
        d = new HashMap(13);
        ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-6343014602361005975L, (long)l10);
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
        int n10 = 0;
        String string = "\u0089\u00eahe\u00ebP\u0002je%\tY\u00af\u00f5E \u00a0!b}\u0092\u00ddl\u00ab\u00e2\u00f8l5\u0012\u0006\u00aa\u00f7\u00af\u0018\u00c9A\u00d8i<8(\u00d2M\u00df\u00b4\u00a1B&OH\u00e6\u00a3\u0096\"V\u0019\u00a0:\u00dc:\u000b\u00b1\u009f\tJ\u00cf5\u00c9\u00a9\u001a\u00a0\u00b4X\u00d3\u0010\u009c\u0083\u00f1&\u00d2\u00dd\b\u00bbxf\u00d5` \u008a\u008f\u00d7\u00ca\u00f0k$\u00fdeh\u00cc\u0014\u0087B\u0081\u00cd\u00db\u0093l\u00bb\u0011D\u001f\u00f3\u00eb\u00af$z1\u0005\u00ab\u0093\u0087\u00e3\"V\u00975C\u0081\u00077\u00ea\u00a3\u0004K\u00cc\n\u00f9\u0012\u0080n\u00f1%\u0006+l!R\u0010\u00faa\u00cf\u00da4\u00c7\u009b\u0010_\u0092*r\u00969\u00c69\u00c8\u00d9\u00be\u00ec\u00d7!\u00dc\u00b5k\u009c\u00c2\u00d5\u00c1";
        int n11 = "\u0089\u00eahe\u00ebP\u0002je%\tY\u00af\u00f5E \u00a0!b}\u0092\u00ddl\u00ab\u00e2\u00f8l5\u0012\u0006\u00aa\u00f7\u00af\u0018\u00c9A\u00d8i<8(\u00d2M\u00df\u00b4\u00a1B&OH\u00e6\u00a3\u0096\"V\u0019\u00a0:\u00dc:\u000b\u00b1\u009f\tJ\u00cf5\u00c9\u00a9\u001a\u00a0\u00b4X\u00d3\u0010\u009c\u0083\u00f1&\u00d2\u00dd\b\u00bbxf\u00d5` \u008a\u008f\u00d7\u00ca\u00f0k$\u00fdeh\u00cc\u0014\u0087B\u0081\u00cd\u00db\u0093l\u00bb\u0011D\u001f\u00f3\u00eb\u00af$z1\u0005\u00ab\u0093\u0087\u00e3\"V\u00975C\u0081\u00077\u00ea\u00a3\u0004K\u00cc\n\u00f9\u0012\u0080n\u00f1%\u0006+l!R\u0010\u00faa\u00cf\u00da4\u00c7\u009b\u0010_\u0092*r\u00969\u00c69\u00c8\u00d9\u00be\u00ec\u00d7!\u00dc\u00b5k\u009c\u00c2\u00d5\u00c1".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EntityUtil24.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[WatermarkWidget];
        g = new HashMap(13);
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
        int n15 = 0;
        String string2 = "\u001f/\u00db\r\u009e(v\u00ad@\u00e2_- P{\u00c6";
        int n16 = "\u001f/\u00db\r\u009e(v\u00ad@\u00e2_- P{\u00c6".length();
        int n17 = 0;
        do {
            byte[] byArray6 = string2.substring(n17, n17 += 8).getBytes("ISO-8859-1");
            int n18 = n15++;
            long l11 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
            lArray[n18] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n17 < n16);
        e = lArray;
        f = new Integer[WatermarkWidget];
        m = new EntityUtil24();
    }

    public static void u(ModuleBase[] k9Array) {
        O = k9Array;
    }

    public static ModuleBase[] X() {
        return O;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2FC0;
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
                throw new RuntimeException("su/catlean/EntityUtil24", exception);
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
            EntityUtil24.c[n11] = EntityUtil24.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil24.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x31A5;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil24", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil24.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil24.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil24.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil24.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

