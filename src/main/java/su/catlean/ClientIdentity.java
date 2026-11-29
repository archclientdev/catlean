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
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerInfo;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.PostTitleScreenInitEvent;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.FileUtil;
import su.catlean.ReflectionUtil27;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.MoveFix;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.RPC;
import su.catlean.Assistant;
import su.catlean.GuiDiscordPanel;
import su.catlean.IClientService;

public final class ClientIdentity
implements IClientService {
    @NotNull
    public static final ClientIdentity N;
    private static final long Z;
    @NotNull
    private static final ReflectionUtil84 T;
    private static boolean g;
    private static int[] y;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long[] f;
    private static final Long[] h;
    private static final Map i;

    private ClientIdentity() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void L(TickEvent var1Fixall) {
        block21: {
            block24: {
                block20: {
                    block22: {
                        block23: {
                            EnumHolder135 = var2_2 = ClientIdentity.a ^ 134075960771797L;
                            var4_3 = EnumHolder135 ^ 30471043216699L;
                            var6_4 = EnumHolder135 ^ 70060492567687L;
                            var8_5 = EnumHolder135 ^ 8250465151940L;
                            var10_6 = EnumHolder135 ^ 59056016629239L;
                            var12_7 = EnumHolder135 ^ 25147632142836L;
                            Proxy = EnumHolder135 ^ 65351043819997L;
                            var14_8 = (int)(Proxy >>> 48);
                            var15_9 = (int)(Proxy << 16 >>> 32);
                            var16_10 = (int)(Proxy << 48 >>> 48);
                            var17_11 = ReflectionInterop.a("A", (long)-3988065813995698181L, (long)var2_2);
                            try {
                                try {
                                    ShaderManager = RPC.x.Z(var6_4);
                                    if (var17_11 != null) break block20;
                                    if (ShaderManager) {
                                    }
                                    ** GOTO lbl78
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                if (!ClientIdentity.T.a(var8_5, (int)ClientIdentity.e)) break block21;
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                            var19_13 = var18_12 = ReflectionUtil27.P;
                            var20_14 = false;
                            try {
                                2582862836980885906L ^ var2_2;
                                var19_13.k((Long)1324838037661945876L);
                                EnumHolder136 = ((CharSequence)ClientIdentity.N.k(var10_6)).length();
                                if (var17_11 != null) break block22;
                                if (EnumHolder136 <= 0) break block23;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                            EnumHolder136 = 1;
                            break block22;
                        }
                        EnumHolder136 = 0;
                    }
                    try {
                        if (EnumHolder136 != 0) {
                            var19_13.L(ClientIdentity.N.k(var10_6));
                        }
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            5218728557097350399L ^ var2_2;
                            8436259304787808155L ^ var2_2;
                            var19_13.f(TuplesKt.AutoArmor("main", "By Pan4ur & 06ED"));
                            509661834329699398L ^ var2_2;
                            523935002916752489L ^ var2_2;
                            var19_13.A(TuplesKt.AutoArmor("Get", "https://catlean.su/"));
                            var19_13.P(ClientIdentity.N.Y(var12_7));
                            if (var17_11 == null) break block21;
lbl78:
                            // WatermarkWidget sources

                            RenderUtil08 = ReflectionUtil27.P;
                            if (var17_11 != null) break block24;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        ShaderManager = RenderUtil08.t((short)var14_8, var15_9, (short)var16_10);
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                if (!ShaderManager) break block21;
                RenderUtil08 = ReflectionUtil27.P;
            }
            RenderUtil08.k(var4_3);
        }
    }

    private final String k(long l10) {
        Object object;
        block15: {
            block14: {
                MinecraftClient minecraftClient;
                block11: {
                    int n10;
                    int n11;
                    int n12;
                    block12: {
                        ServerInfo serverInfo;
                        block13: {
                            long l11 = l10 = a ^ l10;
                            long l12 = l11 ^ 0x1F0C829C2BFBL;
                            n12 = (int)(l12 >>> 48);
                            n11 = (int)(l12 << 16 >>> 48);
                            n10 = (int)(l12 << 32 >>> 32);
                            long l13 = l11 ^ 0x5D9BBB5ED6DFL;
                            CallSite callSite = ReflectionInterop.a("A", (long)6473328183686977161L, (long)l10);
                            try {
                                try {
                                    try {
                                        try {
                                            minecraftClient = Mc.H((short)n12, (short)n11, n10);
                                            if (callSite != null) break block11;
                                            if (minecraftClient.getNetworkHandler() == null) break block12;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        serverInfo = Mc.Y(l13).getServerInfo();
                                        if (callSite != null) break block13;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (serverInfo == null) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                ServerInfo serverInfo2 = Mc.Y(l13).getServerInfo();
                                serverInfo = serverInfo2;
                                Intrinsics.checkNotNull(serverInfo2);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        long cfr_ignored_0 = 0x72F925778EF2870EL ^ l10;
                        object = "Playing HighJump " + serverInfo.address;
                        break block15;
                    }
                    minecraftClient = Mc.H((short)n12, (short)n11, n10);
                }
                try {
                    int n13 = minecraftClient.currentScreen instanceof MultiplayerScreen;
                    if (l10 > 0L) {
                        if (n13 == 0) break block14;
                        n13 = 21412;
                    }
                    object = ClientIdentity.a("p", (int)n13, (long)(0x6A6BAF397B130D72L ^ l10));
                    break block15;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            object = "";
        }
        return object;
    }

    private final String Y(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x55C183F12A2F97DAL ^ l10;
        return "public beta test";
    }

    @Flow
    private final void X(PostTitleScreenInitEvent postTitleScreenInitEvent) {
        boolean bl2;
        block8: {
            block9: {
                long l10;
                long l11 = l10 = a ^ 0x695B7EE378C1L;
                long l12 = l11 ^ 0x76B94662F632L;
                long l13 = l11 ^ 0x1CA6D9351FFEL;
                long l14 = l11 ^ 0x654D02BB069DL;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                long l15 = l11 ^ 0x6C337693FC94L;
                CallSite callSite = ReflectionInterop.a("A", (long)8409236376121834479L, (long)l10);
                try {
                    try {
                        try {
                            try {
                                bl2 = g;
                                if (callSite != null) break block8;
                                if (bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = FileUtil.S.O().A(l12).k();
                            if (callSite != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (bl2) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Assistant.K.L(l13, true);
                    RPC.x.L(l13, true);
                    MoveFix.J.L(l13, true);
                    Mc.H((short)n10, (short)n11, n12).setScreen((Screen)new GuiDiscordPanel(l15));
                    FileUtil.S.O().A(l12).i(true);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        g = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block18: {
            block17: {
                block19: {
                    block16: {
                        block15: {
                            ClientIdentity.a = KeyCombiner.a(991630701320589394L, 4410529710926722071L, MethodHandles.lookup().lookupClass()).a(113815839699226L);
                            var25 = ClientIdentity.a ^ 6824431266741L;
                            ClientIdentity.d = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)2794071818247138358L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[7];
                            var21_4 = 0;
                            var20_5 = "\u00f4C_eI^^\u00ca\u00aeid5\u00eb\u0082E\t\u00fd\u00d3\u00f2\u00f6\u00f6\u00d6c\u00c4\u0013\u00d4\u0002\u00a7\u00b3\u00e9\u00de/bJ\u0003\u00de\u00c1kz\u0001\u0010\u009c)en\u00cfQ\u008e\u001f\f\u0016\u00fd\u00b7\u00a9\u00d2+D\u0010\u00a3n\u00b8\u000f\b\u0018\u0086\u0092\u00cc\u00b9\u00e8*\u00be\u00bc\u00e4\u00cf(#y#\u00b7N\u0002'J \u009b\\q\u00f9AL\u00d5DaG\u0004\u000eq$\u008e\u00basQ\u00d7\u00a9\u00aa\u00e5\u00b9\u008a\u00d4\u0081\b\u00d5-u\u0014\u0018\u00acy\u0013\u00cc\u009bP \u001dtE\u00e0\u0012.\u00f6H\u0087\u0089r\u00baHbC\u00a1\u00ab";
                            var22_6 = "\u00f4C_eI^^\u00ca\u00aeid5\u00eb\u0082E\t\u00fd\u00d3\u00f2\u00f6\u00f6\u00d6c\u00c4\u0013\u00d4\u0002\u00a7\u00b3\u00e9\u00de/bJ\u0003\u00de\u00c1kz\u0001\u0010\u009c)en\u00cfQ\u008e\u001f\f\u0016\u00fd\u00b7\u00a9\u00d2+D\u0010\u00a3n\u00b8\u000f\b\u0018\u0086\u0092\u00cc\u00b9\u00e8*\u00be\u00bc\u00e4\u00cf(#y#\u00b7N\u0002'J \u009b\\q\u00f9AL\u00d5DaG\u0004\u000eq$\u008e\u00basQ\u00d7\u00a9\u00aa\u00e5\u00b9\u008a\u00d4\u0081\b\u00d5-u\u0014\u0018\u00acy\u0013\u00cc\u009bP \u001dtE\u00e0\u0012.\u00f6H\u0087\u0089r\u00baHbC\u00a1\u00ab".length();
                            var19_7 = 40;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ClientIdentity.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "<\u00a6Kn]\u00a4=Cg\u00c5\u009d\u0000\u0004\u0091\u0097RTf\u0092\u0093ld\u00c1\u00ed\u008av\f\u0081\u00adj\u00e7\u00e3\u0006\u00bd\u0092\u00f6:\u009e[\u0000(\u00155\u000bHZV\u00a7\u00a6W\u001f\u0095I\u00e0\u0080\u00c5\u00c4\u00f6\u001e=_\u008bm\u0097=3\u00fakX\u0089f\u00e6eh\u00c1#\u00af\u0001 \u00d2w";
                                var22_6 = "<\u00a6Kn]\u00a4=Cg\u00c5\u009d\u0000\u0004\u0091\u0097RTf\u0092\u0093ld\u00c1\u00ed\u008av\f\u0081\u00adj\u00e7\u00e3\u0006\u00bd\u0092\u00f6:\u009e[\u0000(\u00155\u000bHZV\u00a7\u00a6W\u001f\u0095I\u00e0\u0080\u00c5\u00c4\u00f6\u001e=_\u008bm\u0097=3\u00fakX\u0089f\u00e6eh\u00c1#\u00af\u0001 \u00d2w".length();
                                var19_7 = 40;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ClientIdentity.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    ClientIdentity.b = var23_3;
                    ClientIdentity.c = new String[7];
                    var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var12_11] = (byte)(var25 << var12_11 * 8 >>> 56);
                    }
                    break block19;
lbl66:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var13_12 = 2329515597943568214L;
                var15_13 = var11_10.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                ** while (true)
                ClientIdentity.e = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[WatermarkWidget] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                ClientIdentity.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var25 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v12 = v12;
                    v12[var1_15] = (byte)(var25 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[WatermarkWidget];
                var3_17 = 0;
                var4_18 = "\u00de\u0096T\u00ed\u008f\u00d7i\u00daI\u008d~[\u0095\u00ba\u00f6\u009b";
                var5_19 = "\u00de\u0096T\u00ed\u008f\u00d7i\u00daI\u008d~[\u0095\u00ba\u00f6\u009b".length();
                var2_20 = 0;
                while (true) {
                    break block17;
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    var6_16[v13] = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
                    if (var2_20 < var5_19) ** continue;
                    break block18;
                    break;
                }
            }
            var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
            v13 = var3_17++;
            var8_22 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            ** while (true)
        }
        ClientIdentity.f = var6_16;
        ClientIdentity.h = new Long[WatermarkWidget];
        var25 ^ 1328219733143427728L;
        ClientIdentity.Z = 1324838037661945876L;
        ClientIdentity.N = new ClientIdentity();
        ClientIdentity.T = new ReflectionUtil84();
    }

    public static void N(int[] nArray) {
        y = nArray;
    }

    public static int[] l() {
        return y;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F1;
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
                throw new RuntimeException("su/catlean/ClientIdentity", exception);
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
            ClientIdentity.c[n11] = ClientIdentity.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ClientIdentity.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ClientIdentity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5C30;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ClientIdentity", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ClientIdentity.h[n11] = l13;
        }
        return h[n11];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = ClientIdentity.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ClientIdentity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClientIdentity.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClientIdentity.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

