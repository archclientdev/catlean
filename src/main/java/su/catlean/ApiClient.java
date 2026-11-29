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
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.ReflectionUtil62;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil70;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil115;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.HDhNpc;
import su.catlean.IClientService;

public final class ApiClient
implements IClientService {
    @NotNull
    public static final ApiClient l;
    @NotNull
    private static final String g;
    @NotNull
    private static final String C;
    private static int X;
    private static boolean A;
    private static boolean Y;
    @NotNull
    private static final ReflectionUtil84 t;
    @NotNull
    private static final ReflectionUtil84 d;
    @NotNull
    private static CopyOnWriteArrayList y;
    @NotNull
    private static ConcurrentHashMap T;
    private static String[] Q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    private ApiClient() {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void N(TickEvent var1Fixall) {
        block57: {
            block56: {
                block55: {
                    block50: {
                        block53: {
                            block54: {
                                block52: {
                                    block51: {
                                        block48: {
                                            block49: {
                                                block47: {
                                                    block42: {
                                                        block45: {
                                                            block46: {
                                                                block44: {
                                                                    block43: {
                                                                        EnumHolder135 = var2_2 = ApiClient.a ^ 128937369771095L;
                                                                        Proxy = EnumHolder135 ^ 98978832022043L;
                                                                        var4_3 = (int)(Proxy >>> 48);
                                                                        var5_4 = (int)(Proxy << 16 >>> 48);
                                                                        var6_5 = (int)(Proxy << 32 >>> 32);
                                                                        var7_6 = EnumHolder135 ^ 44406645173078L;
                                                                        var9_7 = ReflectionInterop.a("A", (long)661727342623367387L, (long)var2_2);
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        ShaderManager = ApiClient.Y;
                                                                                        if (var9_7 != null) break block42;
                                                                                        if (!ShaderManager) {
                                                                                        }
                                                                                        ** GOTO lbl83
                                                                                    }
                                                                                    catch (NumberFormatException Internal36) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ReflectionUtil156 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession();
                                                                                    if (var9_7 != null) break block43;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (ReflectionUtil156 != null) {
                                                                                }
                                                                                ** GOTO lbl83
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ReflectionUtil156 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession();
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            RenderUtil08 /* !! */  = ReflectionUtil156.getUsername();
                                                                            if (var9_7 != null) break block44;
                                                                            if (RenderUtil08 /* !! */  != null) {
                                                                            }
                                                                            ** GOTO lbl83
                                                                        }
                                                                        catch (NumberFormatException ItemUtil10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v10 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession().getUsername();
                                                                        7975610192055955912L ^ var2_2;
                                                                        Intrinsics.checkNotNullExpressionValue(v10, "getName(...)");
                                                                        RenderUtil08 /* !! */  = v10;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    v12 = RenderUtil08 /* !! */ .length();
                                                                    if (var9_7 != null) break block45;
                                                                    if (v12 <= 0) break block46;
                                                                }
                                                                catch (NumberFormatException v13) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v12 = 1;
                                                                break block45;
                                                            }
                                                            v12 = 0;
                                                        }
                                                        try {
                                                            if (v12 != 0) break block47;
lbl83:
                                                            // 4 sources

                                                            3971582932394943405L ^ var2_2;
                                                            ShaderManager = ApiClient.ItemUtil03.a(var7_6, 150000);
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        if (var9_7 != null) break block48;
                                                        if (!ShaderManager) break block49;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ApiClient.Y = true;
                                                var10_8 = HDhNpc.Z;
                                                var11_9 = 0;
                                                var12_10 = false;
                                                var10_8.d().execute(new ReflectionUtil62(var11_9));
                                            }
                                            ShaderManager = ApiClient.A;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var9_7 != null) break block50;
                                                        if (!ShaderManager) {
                                                        }
                                                        ** GOTO lbl183
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v17 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession();
                                                    if (var9_7 != null) break block51;
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v17 != null) {
                                                }
                                                ** GOTO lbl183
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession();
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            v21 /* !! */  = v17.getUsername();
                                            if (var9_7 != null) break block52;
                                            if (v21 /* !! */  != null) {
                                            }
                                            ** GOTO lbl183
                                        }
                                        catch (NumberFormatException v22) {
                                            throw new NumberFormatException();
                                        }
                                        v23 = Mc.H((short)var4_3, (short)var5_4, var6_5).getSession().getUsername();
                                        5142083810109244391L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v23, "getName(...)");
                                        v21 /* !! */  = v23;
                                    }
                                    catch (NumberFormatException v24) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    v25 = v21 /* !! */ .length();
                                    if (var9_7 != null) break block53;
                                    if (v25 <= 0) break block54;
                                }
                                catch (NumberFormatException v26) {
                                    throw new NumberFormatException();
                                }
                                v25 = 1;
                                break block53;
                            }
                            v25 = 0;
                        }
                        try {
                            if (v25 != 0) break block55;
lbl183:
                            // 4 sources

                            4077543527591548382L ^ var2_2;
                            ShaderManager = ApiClient.CatleanPacket.a(var7_6, 30000);
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (var9_7 != null) break block56;
                        if (!ShaderManager) break block57;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                }
                ShaderManager = true;
            }
            ApiClient.A = ShaderManager;
            var10_8 = HDhNpc.Z;
            var11_9 = 0;
            var12_10 = false;
            var10_8.d().execute(new ReflectionUtil115(var11_9));
        }
    }

    public final void F(long a10, @NotNull String name) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ApiClient.a("n", (int)16785, (long)(0x2DDB61194E46721CL ^ a10))));
        String string = (String)((Object)ApiClient.a("n", (int)13341, (long)(0x2AB127989FAE879BL ^ a10))) + name + (String)((Object)ApiClient.a("n", (int)14480, (long)(0x2629A30FF7AC8B15L ^ a10)));
        HttpRequest httpRequest = HttpRequest.newBuilder(URI.create((String)((Object)ApiClient.a("n", (int)26803, (long)(0x4132F27AEFF75B3AL ^ a10))))).header((String)((Object)ApiClient.a("n", (int)32303, (long)(0x3B025AC3E31B4DAFL ^ a10))), (String)((Object)ApiClient.a("n", (int)8316, (long)(0x1D10C7EE76C913F8L ^ a10)))).POST(HttpRequest.BodyPublishers.ofString(string)).build();
        try {
            HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    @NotNull
    public final List l(char c10, int n10, int n11) {
        Object object;
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ a;
        HttpRequest httpRequest = HttpRequest.newBuilder(URI.create((String)((Object)ApiClient.a("n", (int)28582, (long)(0x16530B605F323C0AL ^ l10))))).GET().build();
        try {
            List list;
            object = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
            if (object.statusCode() == ApiClient.b("k", (int)15971, (long)(0x447E97DAA3739AAFL ^ l10))) {
                Json json = ReflectionUtil70.m();
                Object t10 = object.body();
                Intrinsics.checkNotNullExpressionValue(t10, (String)((Object)ApiClient.a("n", (int)28340, (long)(0x2F79A685640F3D19L ^ l10))));
                String string = (String)t10;
                boolean bl2 = false;
                json.getSerializersModule();
                list = (List)json.decodeFromString((DeserializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), string);
            } else {
                list = new ArrayList();
            }
            object = list;
        }
        catch (Exception exception) {
            object = new ArrayList();
        }
        return object;
    }

    public final boolean a(long a10, @NotNull String string) {
        String string2;
        long l10;
        block5: {
            boolean bl2;
            block4: {
                l10 = (a10 = a ^ a10) ^ 0x4A1C86BE9FB5L;
                CallSite callSite = ReflectionInterop.a("A", (long)4062712245874626964L, (long)a10);
                Intrinsics.checkNotNullParameter(string, (String)((Object)ApiClient.a("n", (int)25709, (long)(0x3708070E048FAC24L ^ a10))));
                string2 = string + (String)((Object)ApiClient.a("n", (int)28483, (long)(0x40B074B3ACBBA700L ^ a10)));
                CallSite callSite2 = callSite;
                try {
                    try {
                        bl2 = T.contains(string2);
                        if (callSite2 != null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Object v10 = T.get(string2);
                    Intrinsics.checkNotNull(v10);
                    bl2 = (Boolean)v10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            return bl2;
        }
        String string3 = this.d(string2, l10);
        boolean bl3 = Lists.newArrayList(y.iterator()).contains(string3);
        ((Map)T).put(string2, bl3);
        return bl3;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final String d(String var1Fixall, long var2_2) {
        var4_3 = (var2_2 = ApiClient.a ^ var2_2) ^ 109686922208551L;
        var8_4 = var1Fixall;
        EnumHolder135 = ReflectionInterop.a("A", (long)3693392959471458996L, (long)var2_2);
        Proxy = var8_4.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(Proxy, (String)ApiClient.a("n", (int)25702, (long)(7431661043747464972L ^ var2_2)));
        var7_5 = Proxy;
        var6_6 = EnumHolder135;
        var9_7 = ApiClient.a("n", (int)18039, (long)(5305877662371349770L ^ var2_2));
        ShaderManager = var9_7.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)ApiClient.a("n", (int)20948, (long)(5161814228369183400L ^ var2_2)));
        var8_4 = ShaderManager;
        var9_7 = new byte[var7_5.length];
        var10_8 = 0;
        var11_9 = var7_5.length;
        while (var10_8 < var11_9) {
            var9_7[var10_8] = (byte)(var7_5[var10_8] ^ var8_4[var10_8 % ((Object)var8_4).length]);
            ++var10_8;
lbl19:
            // WatermarkWidget sources

            ** while (var6_6 != null)
lbl20:
            // 1 sources

        }
lbl21:
        // WatermarkWidget sources

        if (var2_2 <= 0L) ** GOTO lbl19
        return this.X(var4_3, (byte[])var9_7);
    }

    private final String X(long l10, byte[] byArray) {
        l10 = a ^ l10;
        String string = Base64.getEncoder().encodeToString(byArray);
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)ApiClient.a("n", (int)7522, (long)(0x130C13BCD54BAFBBL ^ l10))));
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, (char)ApiClient.b("k", (int)28321, (long)(0x738625A752D5AB12L ^ l10)), (char)ApiClient.b("k", (int)902, (long)(0x6FCF7FDE5159C63BL ^ l10)), false, 4, null), (char)ApiClient.b("k", (int)17507, (long)(0x2FAE8A1FCF01DFL ^ l10)), (char)ApiClient.b("k", (int)1394, (long)(0xFD2C7854BF40C5L ^ l10)), false, 4, null), (char)ApiClient.b("k", (int)31327, (long)(0x44E5174DBE8B3FE9L ^ l10)), (char)ApiClient.b("k", (int)8527, (long)(0x24D00D9E44AD64FFL ^ l10)), false, 4, null);
    }

    public static final String q(char a10, ApiClient $this, int a11, int a12, String input) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3B121A38DB08L;
        return $this.d(input, l11);
    }

    public static final int V() {
        return X;
    }

    public static final CopyOnWriteArrayList S() {
        return y;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ApiClient.a = KeyCombiner.a(2708943992478377876L, 8736964012571691095L, MethodHandles.lookup().lookupClass()).a(271048536979605L);
                        var20 = ApiClient.a ^ 130213167098943L;
                        ApiClient.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)8725092071535099752L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[18];
                        var16_4 = 0;
                        var15_5 = "+\u00c86\u00b2\u001asN\u00f0\u00f4\u0083>t\u00dd\u0014\u009f\u00e7([\u00f6M_k\u00f9\u0092\t\u00e2Y[>K\u00d3\u00c70-p\u0014\u00adA\u00c5\u00f8@C\u0091\u0090\u0002\u00d6\u0089r5\u00e1\u009a\u007f\u0010\u00ea\u00a6\u00e7\u00f8 \u00a2y\u0001\u0085\u00bfB-Gl::/3\u0088\u009cBy\u0096\u00c9#\u00cay\u0091FpBwB\u00d8ZE\u00c5 DmT\u00f1z\u0007Y\u00d5\u00eb\u00d2\u0084(1Og\u00e9\b\u00db\u00d4s\u00ac\u00a1\u00a0)k#\u00c8\u009f\u00b4YK\u0084\u0010b\u001e)*\u0003*\u00e5\u00d6\u00d1\u00c4\u00a0\u0000\u0098NoW\u0018\t\u00da\u001ey\u00d5x\u0017I\u00e6q4\u0004\u00ba'\u00b0\u00cc\u0095\u00b3%\u0080JurH(\u0084\u00a6m\u00d9\u00ea7{\u00d0\u00c6\u0082'|\u001b\u00eaO\u0088\u00f6OB\u00ef\u0011\u000b\u00aeG@\u00e6\u0080)\u00b9\u001d\u00c7&\u0010\u00e5\u00ccJ\u00e7^\u00b8?\u0018\r\u00b2U\u00ed\u00d5\u00d7\u0016\u009d\u00bdW.\u00db\u00c0o2I@\u00a8\u0017\u00e8\u0095\u00ef\u001f\u00dd\u0010\u0003\u00b7D\u00a1\u00det/\u00c2j\u00e7\u00e6\u00d8\u00d8O@\u00a98V~\u00f5\u0089\u0003\u00a3*\u00eb\u00b0\u00b5;\u00ac\u0086\u00f1\u00d0\u00d1\u00b4\u00ee[\u0089'\u008f\u00c6\u00c6E\u00a1\u00b6\u001a\u00ed\u00e37T\u009em\u00de\u00bf\u00f2,\u00acj\u00e6\u0017\u009c\u00a9\u00e6\u000fY\"3\u00d7=~\u00d3}C\u00e3 \u0084'c\u00e8\u00ab\u00a6\u009fI\u00d28\t\u0005\u00b1\u0080j\u00e6\u0084\u00a2,\u009b\u0012\u0096\u00e15\u00d5.\u001ew\t\u00f3Uy@\u00da\u0018\u00b0S\u00b6x\u00c0\u0096W\u0087\u00b0]\u001e\u00aeJ\fB\u00c0:O\u00bd\u0082\u00cc\u00b9\u001dE\u00d0a\u00be\u00dc\u0016\u00e3^|pB\u00f7\u00c4D\u00a7\u00b5+W\u0082\u001a\u00e7?v\u0013^D\u00b3T\u00dfc\u00c4\u00db\u0002\u00bb\u00ca\u000b\u0091Z\u008e0\u00bd\u0004T\u0085o\u0001O{>MoAs\u00d1\u00bd3\u0001\u00b8\u00b41G\u00c3\r\u00dd\u00f2\u00de\u00e8-n;PAE\u009e\u00d6<K\u00b6\u0095\u00a0|Y\u0002@{\u0013\u00e2&\u0018\u00eb\u0081$\u00e9\u0098L\\\u009e\u00b0h\u00abi\u00ec\u00f0\u00b0\u00d7\u00cfw\u009f\u001dC\u00ff7(\u0010\u00cc\bN\u00bc)<'\u00a8\u009a\u00f3\u00a9\u0081\u00dc1\u00fd\u00d2 HE\u00b0\u00e3\u0098\u00dd\u008c,\u00a8\u00d4\u00f7>S\u00cf\u00c3\u00c6I\u0002D\u00eeL\u00f9b\u00c5\u00d2X\u001a\u00cb\u00e8\u00db\u00d2\u0094";
                        var17_6 = "+\u00c86\u00b2\u001asN\u00f0\u00f4\u0083>t\u00dd\u0014\u009f\u00e7([\u00f6M_k\u00f9\u0092\t\u00e2Y[>K\u00d3\u00c70-p\u0014\u00adA\u00c5\u00f8@C\u0091\u0090\u0002\u00d6\u0089r5\u00e1\u009a\u007f\u0010\u00ea\u00a6\u00e7\u00f8 \u00a2y\u0001\u0085\u00bfB-Gl::/3\u0088\u009cBy\u0096\u00c9#\u00cay\u0091FpBwB\u00d8ZE\u00c5 DmT\u00f1z\u0007Y\u00d5\u00eb\u00d2\u0084(1Og\u00e9\b\u00db\u00d4s\u00ac\u00a1\u00a0)k#\u00c8\u009f\u00b4YK\u0084\u0010b\u001e)*\u0003*\u00e5\u00d6\u00d1\u00c4\u00a0\u0000\u0098NoW\u0018\t\u00da\u001ey\u00d5x\u0017I\u00e6q4\u0004\u00ba'\u00b0\u00cc\u0095\u00b3%\u0080JurH(\u0084\u00a6m\u00d9\u00ea7{\u00d0\u00c6\u0082'|\u001b\u00eaO\u0088\u00f6OB\u00ef\u0011\u000b\u00aeG@\u00e6\u0080)\u00b9\u001d\u00c7&\u0010\u00e5\u00ccJ\u00e7^\u00b8?\u0018\r\u00b2U\u00ed\u00d5\u00d7\u0016\u009d\u00bdW.\u00db\u00c0o2I@\u00a8\u0017\u00e8\u0095\u00ef\u001f\u00dd\u0010\u0003\u00b7D\u00a1\u00det/\u00c2j\u00e7\u00e6\u00d8\u00d8O@\u00a98V~\u00f5\u0089\u0003\u00a3*\u00eb\u00b0\u00b5;\u00ac\u0086\u00f1\u00d0\u00d1\u00b4\u00ee[\u0089'\u008f\u00c6\u00c6E\u00a1\u00b6\u001a\u00ed\u00e37T\u009em\u00de\u00bf\u00f2,\u00acj\u00e6\u0017\u009c\u00a9\u00e6\u000fY\"3\u00d7=~\u00d3}C\u00e3 \u0084'c\u00e8\u00ab\u00a6\u009fI\u00d28\t\u0005\u00b1\u0080j\u00e6\u0084\u00a2,\u009b\u0012\u0096\u00e15\u00d5.\u001ew\t\u00f3Uy@\u00da\u0018\u00b0S\u00b6x\u00c0\u0096W\u0087\u00b0]\u001e\u00aeJ\fB\u00c0:O\u00bd\u0082\u00cc\u00b9\u001dE\u00d0a\u00be\u00dc\u0016\u00e3^|pB\u00f7\u00c4D\u00a7\u00b5+W\u0082\u001a\u00e7?v\u0013^D\u00b3T\u00dfc\u00c4\u00db\u0002\u00bb\u00ca\u000b\u0091Z\u008e0\u00bd\u0004T\u0085o\u0001O{>MoAs\u00d1\u00bd3\u0001\u00b8\u00b41G\u00c3\r\u00dd\u00f2\u00de\u00e8-n;PAE\u009e\u00d6<K\u00b6\u0095\u00a0|Y\u0002@{\u0013\u00e2&\u0018\u00eb\u0081$\u00e9\u0098L\\\u009e\u00b0h\u00abi\u00ec\u00f0\u00b0\u00d7\u00cfw\u009f\u001dC\u00ff7(\u0010\u00cc\bN\u00bc)<'\u00a8\u009a\u00f3\u00a9\u0081\u00dc1\u00fd\u00d2 HE\u00b0\u00e3\u0098\u00dd\u008c,\u00a8\u00d4\u00f7>S\u00cf\u00c3\u00c6I\u0002D\u00eeL\u00f9b\u00c5\u00d2X\u001a\u00cb\u00e8\u00db\u00d2\u0094".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ApiClient.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0099\u007f\u00e9\u00e6?+Q\u00a6>\u009eN>\f\u00ef\u00ae\u00a2\OBFSTR\u00ac\u0082{\u00b13e\u0018j\u00c6\u001f\u00f6A#\u00f8\u00f5P$\u00d3\u00ef\u008c`\u0005V\u00b7Q\u00ed\u0094md$~";
                            var17_6 = "\u0099\u007f\u00e9\u00e6?+Q\u00a6>\u009eN>\f\u00ef\u00ae\u00a2\OBFSTR\u00ac\u0082{\u00b13e\u0018j\u00c6\u001f\u00f6A#\u00f8\u00f5P$\u00d3\u00ef\u008c`\u0005V\u00b7Q\u00ed\u0094md$~".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ApiClient.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ApiClient.b = var18_3;
                ApiClient.c = new String[18];
                6844028815002465237L ^ var20;
                ApiClient.C = "https://api.catlean.su/v1";
                3943889488864663463L ^ var20;
                ApiClient.g = "sahur1337";
                ApiClient.i = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u0098\u008e\u00a5\u00a6\u00cc\u00d5>\u00a0\u0016\u00a8\u009d\u0017X3+\u00d4\u00e0\u00a0y\u0094\u00b4pL\u00aa`\u00b7\u00fc\u00cb\u009a\u00a3\u00bd%\u00f2[\u0091\u009a\u00a74\u00a9f&\u00fb\u00b3\u0086\u00eb\u0090\u00ff\u00b6z\u00c1(WatermarkWidget\u001d\u001d\u00ae\u0094N\u0006\u00dd?\u00b2\u001dT\u0003";
                var5_15 = "\u0098\u008e\u00a5\u00a6\u00cc\u00d5>\u00a0\u0016\u00a8\u009d\u0017X3+\u00d4\u00e0\u00a0y\u0094\u00b4pL\u00aa`\u00b7\u00fc\u00cb\u009a\u00a3\u00bd%\u00f2[\u0091\u009a\u00a74\u00a9f&\u00fb\u00b3\u0086\u00eb\u0090\u00ff\u00b6z\u00c1(WatermarkWidget\u001d\u001d\u00ae\u0094N\u0006\u00dd?\u00b2\u001dT\u0003".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl87:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "p\u0096\u001f\u00cb\u00ca[u\u00a1\u0018\u008e\u0093\u00eat!P\u00d6";
                    var5_15 = "p\u0096\u001f\u00cb\u00ca[u\u00a1\u0018\u008e\u0093\u00eat!P\u00d6".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl113:
                // 1 sources

                ** continue;
            }
        }
        ApiClient.f = var6_12;
        ApiClient.h = new Integer[10];
        ApiClient.l = new ApiClient();
        ApiClient.X = -1;
        ApiClient.t = new ReflectionUtil84();
        ApiClient.d = new ReflectionUtil84();
        ApiClient.y = new CopyOnWriteArrayList<E>();
        ApiClient.T = new ConcurrentHashMap<K, V>();
        2105267829370431706L ^ var20;
        ApiClient.X = Random.Default.nextInt(0, 99999999);
    }

    public static void s(String[] stringArray) {
        Q = stringArray;
    }

    public static String[] T() {
        return Q;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71C0;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/ApiClient", exception);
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
            ApiClient.c[n11] = ApiClient.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ApiClient.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ApiClient" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6AB;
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
                throw new RuntimeException("su/catlean/ApiClient", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ApiClient.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ApiClient.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ApiClient" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ApiClient.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ApiClient.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

