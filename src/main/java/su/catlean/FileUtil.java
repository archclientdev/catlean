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

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import su.catlean.PanelScreen;
import su.catlean.api.event.events.FilesDraggedEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.JsonUtil09;
import su.catlean.ReflectionUtil33;
import su.catlean.ReflectionUtil35;
import su.catlean.LambdaFn06;
import su.catlean.LambdaFn07;
import su.catlean.gofra.Flow;
import su.catlean.RenderShapeBatch;
import su.catlean.ServiceConfig;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionUtil92;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionUtil108;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil130;
import su.catlean.ProxyScreen;
import su.catlean.Mc;
import su.catlean.ReflectionUtil136;
import su.catlean.ConfigPanel;
import su.catlean.ConfigParser;
import su.catlean.HDhNpc;
import su.catlean.Proxy;
import su.catlean.ThreadUtil02;
import su.catlean.ReflectionUtil159;
import su.catlean.ReflectionUtil161;
import su.catlean.Internal41;
import su.catlean.IClientService;

public final class FileUtil
implements IClientService {
    @NotNull
    public static final FileUtil S;
    @NotNull
    private static final Json X;
    @NotNull
    private static final ReflectionUtil161 N;
    @NotNull
    private static final LambdaFn07 f;
    @NotNull
    private static final LambdaFn06 B;
    @NotNull
    private static final ReflectionUtil33 g;
    @NotNull
    private static final ReflectionUtil92 L;
    @NotNull
    private static final ReflectionUtil159 l;
    @NotNull
    private static final ReflectionUtil130 R;
    @NotNull
    private static final ReflectionUtil136 H;
    @NotNull
    private static final ReflectionUtil35 Y;
    @NotNull
    private static final ReflectionUtil84 b;
    private static int x;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;

    private FileUtil() {
    }

    @NotNull
    public final ReflectionUtil161 O() {
        return N;
    }

    @NotNull
    public final LambdaFn07 A() {
        return f;
    }

    @NotNull
    public final LambdaFn06 H() {
        return B;
    }

    @NotNull
    public final ReflectionUtil33 v() {
        return g;
    }

    @NotNull
    public final ReflectionUtil92 G() {
        return L;
    }

    @NotNull
    public final ReflectionUtil159 o() {
        return l;
    }

    @NotNull
    public final ReflectionUtil130 i() {
        return R;
    }

    @NotNull
    public final ReflectionUtil136 L() {
        return H;
    }

    @NotNull
    public final ReflectionUtil35 T() {
        return Y;
    }

    private final void k(short s10, short s11, int n10) {
        int n11;
        boolean bl2;
        Object object;
        long l10;
        long l11;
        block7: {
            l11 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
            l10 = l11 ^ 0x5FA4F46E0836L;
            object = ReflectionUtil87.R();
            bl2 = false;
            int n12 = ((File[])object).length;
            for (int i10 = 0; i10 < n12; ++i10) {
                File file;
                File file2 = file = object[i10];
                n11 = 0;
                file2.mkdirs();
                if (n10 <= 0) {
                    if (n10 < 0) continue;
                    break;
                }
                break block7;
            }
            Field[] fieldArray = this.getClass().getDeclaredFields();
            long cfr_ignored_0 = 0x673E801E360743DAL ^ l11;
            Intrinsics.checkNotNullExpressionValue(fieldArray, "getDeclaredFields(...)");
            object = fieldArray;
            bl2 = false;
        }
        Object object2 = object;
        Collection<Object> collection = new ArrayList();
        boolean bl3 = false;
        int n13 = 0;
        n11 = ((Object[])object2).length;
        while (n13 < n11) {
            block8: {
                Object object3 = object2[n13];
                Field field = (Field)object3;
                boolean bl4 = false;
                try {
                    if (n10 > 0) break block8;
                    if (Internal41.class.isAssignableFrom(field.getType())) {
                        collection.add(object3);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)603818484198340387L, (long)l11);
                }
                ++n13;
            }
            if (s11 >= 0) continue;
            break;
        }
        object = (List)collection;
        bl2 = false;
        object2 = object.iterator();
        while (object2.hasNext()) {
            collection = object2.next();
            Field field = (Field)((Object)collection);
            n13 = 0;
            field.setAccessible(true);
            Object object4 = field.get(S);
            long cfr_ignoredFixall = 0x69B9418C51CD0454L ^ l11;
            Intrinsics.checkNotNull(object4, "null cannot be cast AutoArmor non-null type su.catlean.api.service.sources.DataSource");
            ((Internal41)object4).N(l10);
            if (n10 > 0) break;
            if (n10 <= 0) continue;
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void x(long var1Fixall) {
        EnumHolder135 = var1Fixall = FileUtil.a ^ var1Fixall;
        Proxy = EnumHolder135 ^ 17627942967076L;
        var3_2 = (int)(Proxy >>> 48);
        var4_3 = (int)(Proxy << 16 >>> 32);
        var5_4 = (int)(Proxy << 48 >>> 48);
        var6_5 = EnumHolder135 ^ 15692467975501L;
        var8_6 = EnumHolder135 ^ 93552980870699L;
        var10_7 = EnumHolder135 ^ 137886990565551L;
        var12_8 = EnumHolder135 ^ 101796078267687L;
        FileUtil.B.e((short)var3_2, var4_3, ConfigParser.w.r(), FileUtil.B.S(var12_8).b(), (char)var5_4);
        FileUtil.f.t(RenderShapeBatch.M.R(), FileUtil.GuiUtil17.a(var6_5).X(), var10_7);
        ShaderManager = this.getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)FileUtil.a("q", (int)26173, (long)(4046292239780473774L ^ var1Fixall)));
        var15_9 = ShaderManager;
        var16_10 = false;
        var17_11 = var15_9;
        var18_12 = new ArrayList<E>();
        var19_13 = false;
        var20_15 = 0;
        var21_16 = ((Object[])var17_11).length;
        var14_17 = ReflectionInterop.a("A", (long)-5061778039433621484L, (long)var1Fixall);
        block6: while (var20_15 < var21_16) {
            Internal36 = var17_11[var20_15];
lbl26:
            // WatermarkWidget sources

            while (true) {
                block11: {
                    block12: {
                        block13: {
                            var22_18 = Internal36;
                            var23_19 = (Field)var22_18;
                            var24_20 = false;
                            try {
                                try {
                                    ReflectionUtil156 = var14_17;
                                    if (var1Fixall < 0L) break block11;
                                    if (ReflectionUtil156 == false) break block12;
                                    if (!Internal41.class.isAssignableFrom(var23_19.getType())) break block13;
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5059476959833405813L, (long)var1Fixall);
                                }
                                var18_12.add(var22_18);
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-5059476959833405813L, (long)var1Fixall);
                            }
                        }
                        ++var20_15;
                    }
                    ReflectionUtil156 = var14_17;
                }
                if (ReflectionUtil156 != false) continue block6;
                break;
            }
            break;
        }
        Internal36 = (List)var18_12;
        ** while (var1Fixall <= 0L)
lbl54:
        // 1 sources

        var15_9 = Internal36;
        var16_10 = false;
        var17_11 = var15_9.iterator();
        block8: while (var17_11.hasNext()) {
            var18_12 = var17_11.next();
            var19_14 = (Field)var18_12;
            var20_15 = 0;
            try {
                var19_14.setAccessible(true);
                ReflectionUtil157 = var19_14.get(FileUtil.S);
                Intrinsics.checkNotNull(ReflectionUtil157, (String)FileUtil.a("q", (int)10963, (long)(4824079421301040968L ^ var1Fixall)));
                ((Internal41)ReflectionUtil157).i(var8_6);
                do {
                    RenderUtil08 = var14_17;
                    if (var1Fixall >= 0L) {
                        if (RenderUtil08 == false) break block8;
                        RenderUtil08 = var14_17;
                    }
                    if (RenderUtil08 != false) continue block8;
                } while (var1Fixall <= 0L);
                break;
            }
            catch (NumberFormatException ItemUtil10) {
                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5059476959833405813L, (long)var1Fixall);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Flow
    private final void i(FilesDraggedEvent filesDraggedEvent) {
        Object object;
        Object object2;
        boolean bl2;
        File file;
        long l10;
        long l11;
        block39: {
            long l12;
            block40: {
                block47: {
                    int n10;
                    long l13;
                    int n11;
                    long l14;
                    int n12;
                    int n13;
                    int n14;
                    long l15;
                    block41: {
                        block42: {
                            long l16;
                            long l17;
                            block49: {
                                block48: {
                                    long l18 = l12 = a ^ 0x7013AE9BB1F2L;
                                    l11 = l18 ^ 0x417DBDBFA60AL;
                                    l17 = l18 ^ 0x72AC85B6FD03L;
                                    l15 = l18 ^ 0x1D6B57AA0E7AL;
                                    long l19 = l18 ^ 0x519CA2898DB1L;
                                    n14 = (int)(l19 >>> 48);
                                    n13 = (int)(l19 << 16 >>> 48);
                                    n12 = (int)(l19 << 32 >>> 32);
                                    l16 = l18 ^ 0x692FB24DD68FL;
                                    l14 = l18 ^ 0x1708DD5F12B9L;
                                    l10 = l18 ^ 0x1D6B57AA0E7AL;
                                    long l20 = l18 ^ 0x773312034DD4L;
                                    n11 = (int)(l20 >>> 32);
                                    l13 = l20 << 32 >>> 32;
                                    file = new File(((Object)CollectionsKt.first(filesDraggedEvent.getPaths())).toString());
                                    n10 = 0;
                                    bl2 = Mc.H((short)((short)n14), (short)((short)n13), (int)n12).currentScreen instanceof PanelScreen;
                                    if (n10 == 0) break block39;
                                    if (!bl2) break block40;
                                    break block48;
                                    catch (Throwable throwable) {
                                        throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                    }
                                }
                                if (ProxyScreen.m.D() == null) break block40;
                                break block49;
                                catch (Throwable throwable) {
                                    throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                }
                            }
                            try {
                                block50: {
                                    String string = file.getName();
                                    long cfr_ignored_0 = 0x208ED1BC7AB2B803L ^ l12;
                                    Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                                    long cfr_ignoredFixall = 0x3E54280A397F055EL ^ l12;
                                    bl2 = StringsKt.contains$default((CharSequence)string, ".txt", false, WatermarkWidget, null);
                                    if (n10 == 0) break block41;
                                    break block50;
                                    catch (Throwable throwable) {
                                        throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                    }
                                }
                                if (!bl2) break block42;
                            }
                            catch (Throwable throwable) {
                                throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                            }
                            try {
                                object2 = new BufferedReader(new FileReader(file));
                                object = null;
                                try {
                                    Object object3 = (BufferedReader)object2;
                                    boolean bl3 = false;
                                    while (((BufferedReader)object3).ready()) {
                                        int n15;
                                        String string;
                                        String string2;
                                        Proxy v12;
                                        Proxy v13;
                                        ThreadUtil02 vb2;
                                        String[] stringArray;
                                        block46: {
                                            block45: {
                                                List<Object> list;
                                                Object object4;
                                                boolean bl4;
                                                Object object5;
                                                block44: {
                                                    block43: {
                                                        Object object6;
                                                        block51: {
                                                            String string3 = ((BufferedReader)object3).readLine();
                                                            long cfr_ignored_2 = 0x743DA6136C03158EL ^ l12;
                                                            Intrinsics.checkNotNullExpressionValue(string3, "readLine(...)");
                                                            object5 = new String[]{":"};
                                                            long cfr_ignored_3 = 0x36002DE2DB6FEF58L ^ l12;
                                                            object5 = StringsKt.split$default((CharSequence)string3, (String[])object5, false, 0, 6, null);
                                                            bl4 = false;
                                                            object6 = object5;
                                                            if (n10 == 0) break block51;
                                                            try {
                                                                block52: {
                                                                    bl2 = object6.isEmpty();
                                                                    if (n10 == 0) break block41;
                                                                    break block52;
                                                                    catch (Throwable throwable) {
                                                                        throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                                                    }
                                                                }
                                                                if (bl2) break block43;
                                                            }
                                                            catch (Throwable throwable) {
                                                                throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                                            }
                                                            object6 = object5;
                                                        }
                                                        object4 = object6.listIterator(object5.size());
                                                        block35: while (object4.hasPrevious()) {
                                                            list = object4.previous();
                                                            do {
                                                                String string4 = (String)((Object)list);
                                                                boolean bl5 = false;
                                                                int n16 = ((CharSequence)string4).length();
                                                                if (n10 != 0) {
                                                                    n16 = n16 == 0 ? 1 : 0;
                                                                }
                                                                if (n16 != 0) continue block35;
                                                                list = CollectionsKt.take((Iterable)object5, object4.nextIndex() + 1);
                                                            } while (n10 == 0);
                                                            break block44;
                                                        }
                                                    }
                                                    list = CollectionsKt.emptyList();
                                                }
                                                object5 = list;
                                                bl4 = false;
                                                object4 = object5;
                                                stringArray = object4.toArray(new String[0]);
                                                try {
                                                    Proxy v14;
                                                    vb2 = ThreadUtil02.p;
                                                    v13 = v14;
                                                    v12 = v14;
                                                    long cfr_ignored_4 = 0x311AF23F1E23A5F7L ^ l12;
                                                    long cfr_ignored_5 = 0x33639A84C8873596L ^ l12;
                                                    string2 = "proxy_" + (int)(Random.Default.nextFloat() * (float)10000);
                                                    string = stringArray[0];
                                                    Integer n17 = StringsKt.toIntOrNull(stringArray[1]);
                                                    if (n17 == null) break block45;
                                                    n15 = n17;
                                                    break block46;
                                                }
                                                catch (Throwable throwable) {
                                                    throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                                }
                                            }
                                            long cfr_ignored_6 = 0x1BC1C357FBA9B982L ^ l12;
                                            n15 = 80;
                                        }
                                        long cfr_ignored_7 = 0x29B369ADA90B9D92L ^ l12;
                                        v13(string2, string, n15, stringArray[WatermarkWidget], stringArray[3], false, l17, 0, 64, null);
                                        vb2.Z(l16, v12);
                                        if (n10 != 0) continue;
                                        break;
                                    }
                                    object3 = Unit.INSTANCE;
                                }
                                catch (Throwable throwable) {
                                    try {
                                        object = throwable;
                                        throw throwable;
                                    }
                                    catch (Throwable throwable2) {
                                        CloseableKt.closeFinally((Closeable)object2, (Throwable)object);
                                        throw throwable2;
                                    }
                                }
                                CloseableKt.closeFinally((Closeable)object2, (Throwable)object);
                                ProxyScreen.m.K(null);
                                ProxyScreen.m.y(l15);
                            }
                            catch (Exception exception) {
                                if (n10 == 0) break block42;
                                try {
                                    ClientPlayerEntity clientPlayerEntity;
                                    block54: {
                                        clientPlayerEntity = Mc.H((short)((short)n14), (short)((short)n13), (int)n12).player;
                                        if (clientPlayerEntity == null) break block42;
                                        break block54;
                                        catch (Throwable throwable) {
                                            throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                        }
                                    }
                                    long cfr_ignored_8 = 0x4893B3604497F99L ^ l12;
                                    clientPlayerEntity.sendMessage(Text.Flight((String)ReflectionUtil99.s.G("gui.proxy.import-error", l14, new Object[0])), false);
                                }
                                catch (Throwable throwable) {
                                    throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                }
                            }
                        }
                        String string = file.getName();
                        long cfr_ignored_9 = 0x52DF17448053B505L ^ l12;
                        Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                        long cfr_ignored_10 = 0x526F71501DCA16E4L ^ l12;
                        bl2 = StringsKt.contains$default((CharSequence)string, ".ctlon", false, WatermarkWidget, null);
                    }
                    try {
                        if (n10 == 0) break block39;
                        if (!bl2) break block40;
                    }
                    catch (Throwable throwable) {
                        throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                    }
                    try {
                        List list = l.O(n11, l13).H();
                        object2 = X;
                        object = FilesKt.readText$default(file, null, 1, null);
                        boolean bl6 = false;
                        ((Json)object2).getSerializersModule();
                        list.addAll(((JsonUtil09)((Json)object2).decodeFromString(JsonUtil09.p.X(), (String)object)).H());
                        ProxyScreen.m.K(null);
                        ProxyScreen.m.y(l15);
                    }
                    catch (Exception exception) {
                        if (n10 == 0) break block47;
                        try {
                            ClientPlayerEntity clientPlayerEntity;
                            block55: {
                                clientPlayerEntity = Mc.H((short)((short)n14), (short)((short)n13), (int)n12).player;
                                if (clientPlayerEntity == null) break block47;
                                break block55;
                                catch (Throwable throwable) {
                                    throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                                }
                            }
                            long cfr_ignored_11 = 0x7BF6CBBADCE0F456L ^ l12;
                            clientPlayerEntity.sendMessage(Text.Flight((String)ReflectionUtil99.s.G("gui.proxy.import-error", l14, new Object[0])), false);
                        }
                        catch (Throwable throwable) {
                            throw ReflectionInterop.a("A", (Object)throwable, (long)-144113369332645566L, (long)l12);
                        }
                    }
                }
                return;
            }
            String string = file.getName();
            long cfr_ignored_12 = 0x52DF17448053B505L ^ l12;
            Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
            long cfr_ignored_13 = 0x537ECD5E8D1BCC10L ^ l12;
            bl2 = StringsKt.contains$default((CharSequence)string, ".ctlon", false, WatermarkWidget, null);
        }
        if (bl2) {
            try {
                List list = B.T(l11);
                object2 = X;
                object = FilesKt.readText$default(file, null, 1, null);
                boolean bl7 = false;
                ((Json)object2).getSerializersModule();
                list.add(((Json)object2).decodeFromString(ServiceConfig.C.m(), (String)object));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            ConfigPanel.P.y(l10);
        }
    }

    @Flow
    private final void a(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        ReflectionUtil84 iv2;
        long l10;
        block3: {
            long l11;
            block4: {
                long l12 = l11 = a ^ 0x2313B40EABAEL;
                long l13 = l12 ^ 0x29CB81C97EDL;
                int n11 = (int)(l13 >>> 48);
                int n12 = (int)(l13 << 16 >>> 48);
                int n13 = (int)(l13 << 32 >>> 32);
                l10 = l12 ^ 0x70FACC4C46A0L;
                int n14 = 1206385166;
                try {
                    iv2 = b;
                    n10 = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).currentScreen instanceof PanelScreen;
                    if (n14 != 0) break block3;
                    if (n10 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1991626056127341794L, (long)l11);
                }
                long cfr_ignored_0 = 0x5C2CF65B98207E62L ^ l11;
                n10 = 2500;
                break block3;
            }
            long cfr_ignoredFixall = 0x43B087FBB85D757L ^ l11;
            n10 = 60000;
        }
        if (iv2.a(l10, n10)) {
            HDhNpc u12 = HDhNpc.Z;
            int n15 = 0;
            boolean bl2 = false;
            u12.d().execute(new ReflectionUtil108(n15));
        }
    }

    private static final Unit b(JsonBuilder jsonBuilder) {
        long l10 = a ^ 0x34C5B8C4FC6DL;
        long cfr_ignored_0 = 0x697EDE8F175C482CL ^ l10;
        Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
        jsonBuilder.setPrettyPrint(true);
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        FileUtil.a = KeyCombiner.a(510961337130899187L, 149196397076502127L, MethodHandles.lookup().lookupClass()).a(83869541902875L);
                        EnumHolder135 = var20 = FileUtil.a ^ 135585671356462L;
                        Proxy = EnumHolder135 ^ 80915234171175L;
                        var22Fixall = (int)(Proxy >>> 48);
                        var23_2 = (int)(Proxy << 16 >>> 48);
                        var24_3 = (int)(Proxy << 32 >>> 32);
                        var25_4 = EnumHolder135 ^ 85820556150050L;
                        ShaderManager = EnumHolder135 ^ 109616869198691L;
                        var27_5 = (int)(ShaderManager >>> 56);
                        var28_6 = ShaderManager << 8 >>> 8;
                        Internal36 = EnumHolder135 ^ 25153913849389L;
                        var30_7 = (int)(Internal36 >>> 48);
                        var31_8 = (int)(Internal36 << 16 >>> 48);
                        var32_9 = (int)(Internal36 << 32 >>> 32);
                        var33_10 = EnumHolder135 ^ 14693691197759L;
                        ReflectionUtil156 = EnumHolder135 ^ 117748660629715L;
                        var35_11 = (int)(ReflectionUtil156 >>> 48);
                        var36_12 = (int)(ReflectionUtil156 << 16 >>> 32);
                        var37_13 = (int)(ReflectionUtil156 << 48 >>> 48);
                        var38_14 = EnumHolder135 ^ 55630767940028L;
                        var40_15 = EnumHolder135 ^ 43828656620853L;
                        var42_16 = EnumHolder135 ^ 92080633450163L;
                        var44_17 = EnumHolder135 ^ 128166751219940L;
                        FileUtil.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)8001529319878682819L, (long)var20);
                        var11_18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder136 = SecretKeyFactory.getInstance("DES");
                        EnumHolder137 = new byte[8];
                        ReflectionUtil157 = EnumHolder137;
                        EnumHolder137[0] = (byte)(var20 >>> 56);
                        for (var12_19 = 1; var12_19 < 8; ++var12_19) {
                            ReflectionUtil157 = ReflectionUtil157;
                            ReflectionUtil157[var12_19] = (byte)(var20 << var12_19 * 8 >>> 56);
                        }
                        var11_18.init(WatermarkWidget, (Key)EnumHolder136.generateSecret(new DESKeySpec(ReflectionUtil157)), new IvParameterSpec(new byte[8]));
                        var18_20 = new String[14];
                        var16_21 = 0;
                        var15_22 = "]\u0093\"-\u00bbLt\u000e\u00bc\u008af0K2Z\u00e7n\u001f\u00c2\u0096\u0090\u008f\u00ba%#\u0080=\u00f6X\u00d4\u00e4\u00e2\u0007\u00c0\u00a37\u00eb\u00d6\u00a7\u00ff\u0010j]\"\u00b5\u00bd\u00f4\u00a1\u00dez\u0098\u0089\u00f8C-\u00e2\u0086(\u00e3@\u0001\u0019c\u0092\u00e7\u00a4\u001e\u00b9'\u00ea|\u00ec\u00a7\u00d3\u00b9\u0093\u00ddC\u00f5\u00a0f\u0083!M\r\u00b1\u008e\u00bd\u00cd\"\u0011\u00a9\"O\r\u00bfI_\u0018;\u00b5\u0019\u0011\u0086\u00a0\u00b4\u00cb*/C\u00181r\u00f9 \u00c0\u001b\u00da\u00f1\u0017\u0012\u00e0\u00f3\u00181\u00fc\u0087W\u0086S;\u00b6\u00d0G\u00d0\u001f*;\u0081\u008b\u00c1\u00d9I!\u0083\u0093\u00c6/\u0080\u00bb\u00b7\u0097\u00f9)!\u008e\u00a7'\u00a5\u00fc\u00b3\u00bd\b\u008d\u00ce\u0084c\u00e6R}\u0003\u0019`H\u00179\u00f6\u00b6\u00cb\u001e;x\u00c2$\u00c0\u009f\u000b@t\u0015\u0005\u00f9\u0002\u00fa^\u00db?3\f\u00b9\u0087t\u0011\\\u00f9\u00f2 ?\u00f6\u000e|\u0094y\u0086suH\u00b9\u0089\u00ce:\u008e\u00b4.\u009a\u00d2Fr\u0084\u00c5\u00a6\u0083\u00b5q\u0092%\u00a5?\u00f7P\u0081\u001f\u00e9v\u00db6\u00fd(\u0013\u0016\u00ea\u0092\u009f'\u00bb|d\u00e2|\u00f8wr\u0013\u0097\u001c<\nZ?\u00d0f\u009d\u0002\b7\u00fb4 eR\u008f0\u00b8\u0004\u00bfk8\u00f5\u008b}\u00c2tPE\u0016\u00f6\u0089\u00d3\u00b8\u0012\u00b4:\u001b!\u00fc\u00f1G\u00d4\u00e5\u00b1\u00101\u001e\u00c3H\u00a62\u00f2jnerv9\u00d3\u00fe\u00e3x\u00bb\u00d2D\u00a8Z\u00b7\u0004\u00e0\u0017\u0014\u0006j\u001e\u00eb\u00eb\u00e2f\u00a9\u0002T6\u00dc\u00b62Rj\u00e0\u0092\u000e_\u00ac\u0099\u00d1\u00c1\u009c^\u00b5\u00c7\u0007\u00d6\u0016\u008f\u00c42\u00bc\u00b6\u00a2.N\u00d5\bL\u008f\u0015\u0096\u00db\u00f5\u00dar\u00d2\u00b9\u0098\u00d6\u00bb\u00dao\u00b6\u0019\u008a\u000b1\u00b8\u008e\u00f4\u0004\u00d2a\u0000\u00e0[\u00ae\u0088\u00d2H\u0080\u00bd\u00eaxw\u0014\u00a9`Q\u0096\u00e4\u00d9\u0081)\u00e3\u00beg?\u0097\u0098\u00d5ci\"\u00c0\u0001X}\u000b\u009c\u00f8.\u0085\u00ea\u008c\u0006\u0010[\u00a0\u00bc0\u00f0\u00ce\u00ff\u00b8B\u00ab\u0010\u009fo\u00b4\u0094\u0007 PF\u00d0T\u00b16\u00d9\u00bes\u00a4\u00ba\u00f9Pj\u0017Rnt\u008a8E\u00cf1X\u0084\u00a5fF;\u0088\u001a\u009b(\u008f\n4\u008b\u00818\u00d0\u00ef8\u0000\u00eb\u00a6\u00c9\u00c3\u00c2.\u00cf\u007f\u00ef\u0092\u00ecm\u0017\u00fc\u00d2]^\b*~W\u00ea\u00dcr\u00b9\u00bf\u008d%\u0099\u00aa";
                        var17_23 = "]\u0093\"-\u00bbLt\u000e\u00bc\u008af0K2Z\u00e7n\u001f\u00c2\u0096\u0090\u008f\u00ba%#\u0080=\u00f6X\u00d4\u00e4\u00e2\u0007\u00c0\u00a37\u00eb\u00d6\u00a7\u00ff\u0010j]\"\u00b5\u00bd\u00f4\u00a1\u00dez\u0098\u0089\u00f8C-\u00e2\u0086(\u00e3@\u0001\u0019c\u0092\u00e7\u00a4\u001e\u00b9'\u00ea|\u00ec\u00a7\u00d3\u00b9\u0093\u00ddC\u00f5\u00a0f\u0083!M\r\u00b1\u008e\u00bd\u00cd\"\u0011\u00a9\"O\r\u00bfI_\u0018;\u00b5\u0019\u0011\u0086\u00a0\u00b4\u00cb*/C\u00181r\u00f9 \u00c0\u001b\u00da\u00f1\u0017\u0012\u00e0\u00f3\u00181\u00fc\u0087W\u0086S;\u00b6\u00d0G\u00d0\u001f*;\u0081\u008b\u00c1\u00d9I!\u0083\u0093\u00c6/\u0080\u00bb\u00b7\u0097\u00f9)!\u008e\u00a7'\u00a5\u00fc\u00b3\u00bd\b\u008d\u00ce\u0084c\u00e6R}\u0003\u0019`H\u00179\u00f6\u00b6\u00cb\u001e;x\u00c2$\u00c0\u009f\u000b@t\u0015\u0005\u00f9\u0002\u00fa^\u00db?3\f\u00b9\u0087t\u0011\\\u00f9\u00f2 ?\u00f6\u000e|\u0094y\u0086suH\u00b9\u0089\u00ce:\u008e\u00b4.\u009a\u00d2Fr\u0084\u00c5\u00a6\u0083\u00b5q\u0092%\u00a5?\u00f7P\u0081\u001f\u00e9v\u00db6\u00fd(\u0013\u0016\u00ea\u0092\u009f'\u00bb|d\u00e2|\u00f8wr\u0013\u0097\u001c<\nZ?\u00d0f\u009d\u0002\b7\u00fb4 eR\u008f0\u00b8\u0004\u00bfk8\u00f5\u008b}\u00c2tPE\u0016\u00f6\u0089\u00d3\u00b8\u0012\u00b4:\u001b!\u00fc\u00f1G\u00d4\u00e5\u00b1\u00101\u001e\u00c3H\u00a62\u00f2jnerv9\u00d3\u00fe\u00e3x\u00bb\u00d2D\u00a8Z\u00b7\u0004\u00e0\u0017\u0014\u0006j\u001e\u00eb\u00eb\u00e2f\u00a9\u0002T6\u00dc\u00b62Rj\u00e0\u0092\u000e_\u00ac\u0099\u00d1\u00c1\u009c^\u00b5\u00c7\u0007\u00d6\u0016\u008f\u00c42\u00bc\u00b6\u00a2.N\u00d5\bL\u008f\u0015\u0096\u00db\u00f5\u00dar\u00d2\u00b9\u0098\u00d6\u00bb\u00dao\u00b6\u0019\u008a\u000b1\u00b8\u008e\u00f4\u0004\u00d2a\u0000\u00e0[\u00ae\u0088\u00d2H\u0080\u00bd\u00eaxw\u0014\u00a9`Q\u0096\u00e4\u00d9\u0081)\u00e3\u00beg?\u0097\u0098\u00d5ci\"\u00c0\u0001X}\u000b\u009c\u00f8.\u0085\u00ea\u008c\u0006\u0010[\u00a0\u00bc0\u00f0\u00ce\u00ff\u00b8B\u00ab\u0010\u009fo\u00b4\u0094\u0007 PF\u00d0T\u00b16\u00d9\u00bes\u00a4\u00ba\u00f9Pj\u0017Rnt\u008a8E\u00cf1X\u0084\u00a5fF;\u0088\u001a\u009b(\u008f\n4\u008b\u00818\u00d0\u00ef8\u0000\u00eb\u00a6\u00c9\u00c3\u00c2.\u00cf\u007f\u00ef\u0092\u00ecm\u0017\u00fc\u00d2]^\b*~W\u00ea\u00dcr\u00b9\u00bf\u008d%\u0099\u00aa".length();
                        var14_24 = 40;
                        var13_25 = -1;
lbl47:
                        // WatermarkWidget sources

                        while (true) {
                            RenderUtil08 = ++var13_25;
                            ItemUtil10 = var15_22.substring(RenderUtil08, RenderUtil08 + var14_24);
                            v10 = -1;
                            break block18;
                            break;
                        }
lbl52:
                        // 1 sources

                        while (true) {
                            var18_20[var16_21++] = FileUtil.a(var19_26).intern();
                            if ((var13_25 += var14_24) < var17_23) {
                                var14_24 = var15_22.charAt(var13_25);
                                ** continue;
                            }
                            var15_22 = "\u0098[\u00b7\u0019lgh\u0019F2\u000b\u009dto\u00fa\u00e7\u0018JC\u007f%\u0095\u0081(\u00e0\u0096W\u00ce\u00b8\u00ea<\u0019\u0003\u00fd\u0005\u00f2V\u0001:\u0010c";
                            var17_23 = "\u0098[\u00b7\u0019lgh\u0019F2\u000b\u009dto\u00fa\u00e7\u0018JC\u007f%\u0095\u0081(\u00e0\u0096W\u00ce\u00b8\u00ea<\u0019\u0003\u00fd\u0005\u00f2V\u0001:\u0010c".length();
                            var14_24 = 16;
                            var13_25 = -1;
lbl61:
                            // WatermarkWidget sources

                            while (true) {
                                v11 = ++var13_25;
                                ItemUtil10 = var15_22.substring(v11, v11 + var14_24);
                                v10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl66:
                        // 1 sources

                        while (true) {
                            var18_20[var16_21++] = FileUtil.a(var19_26).intern();
                            if ((var13_25 += var14_24) < var17_23) {
                                var14_24 = var15_22.charAt(var13_25);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_26 = var11_18.doFinal(ItemUtil10.getBytes("ISO-8859-1"));
                    switch (v10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl78:
                        // 1 sources

                        ** continue;
                    }
                }
                FileUtil.c = var18_20;
                FileUtil.d = new String[14];
                FileUtil.j = new HashMap<K, V>(13);
                var0_27 = Cipher.getInstance("DES/CBC/NoPadding");
                v12 = SecretKeyFactory.getInstance("DES");
                v13 = new byte[8];
                v14 = v13;
                v13[0] = (byte)(var20 >>> 56);
                for (var1_28 = 1; var1_28 < 8; ++var1_28) {
                    v14 = v14;
                    v14[var1_28] = (byte)(var20 << var1_28 * 8 >>> 56);
                }
                var0_27.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
                var6_29 = new long[6];
                var3_30 = 0;
                var4_31 = "!\u0012\u0080\u00cf\u00fa\u008cN\u00b6\u00ea\u00ed\u0099\u0083k\t\u008e\u0006\u00a9\u00c7\u00f9\u00f7aQ)}p\u00d9Nm\u009a\u00ef\u0010O";
                var5_32 = "!\u0012\u0080\u00cf\u00fa\u008cN\u00b6\u00ea\u00ed\u0099\u0083k\t\u008e\u0006\u00a9\u00c7\u00f9\u00f7aQ)}p\u00d9Nm\u009a\u00ef\u0010O".length();
                var2_33 = 0;
                while (true) {
                    var7_34 = var4_31.substring(var2_33, var2_33 += 8).getBytes("ISO-8859-1");
                    v15 = var6_29;
                    v16 = var3_30++;
                    v17 = ((long)var7_34[0] & 255L) << 56 | ((long)var7_34[1] & 255L) << 48 | ((long)var7_34[WatermarkWidget] & 255L) << 40 | ((long)var7_34[3] & 255L) << 32 | ((long)var7_34[4] & 255L) << 24 | ((long)var7_34[5] & 255L) << 16 | ((long)var7_34[6] & 255L) << 8 | (long)var7_34[7] & 255L;
                    v18 = -1;
                    break block20;
                    break;
                }
lbl105:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_33 < var5_32) ** continue;
                    var4_31 = "\u0088<\u00f8\u001b.\u00a6\u0011\u00cc\u00e8\u001b\u0087\u0005\u00b0Xj\u00b5";
                    var5_32 = "\u0088<\u00f8\u001b.\u00a6\u0011\u00cc\u00e8\u001b\u0087\u0005\u00b0Xj\u00b5".length();
                    var2_33 = 0;
                    while (true) {
                        var7_34 = var4_31.substring(var2_33, var2_33 += 8).getBytes("ISO-8859-1");
                        v15 = var6_29;
                        v16 = var3_30++;
                        v17 = ((long)var7_34[0] & 255L) << 56 | ((long)var7_34[1] & 255L) << 48 | ((long)var7_34[WatermarkWidget] & 255L) << 40 | ((long)var7_34[3] & 255L) << 32 | ((long)var7_34[4] & 255L) << 24 | ((long)var7_34[5] & 255L) << 16 | ((long)var7_34[6] & 255L) << 8 | (long)var7_34[7] & 255L;
                        v18 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl118:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_33 < var5_32) ** continue;
                    break block21;
                    break;
                }
            }
            var8_35 = v17;
            var10_36 = var0_27.doFinal(new byte[]{(byte)(var8_35 >>> 56), (byte)(var8_35 >>> 48), (byte)(var8_35 >>> 40), (byte)(var8_35 >>> 32), (byte)(var8_35 >>> 24), (byte)(var8_35 >>> 16), (byte)(var8_35 >>> 8), (byte)var8_35});
            v19 = ((long)var10_36[0] & 255L) << 56 | ((long)var10_36[1] & 255L) << 48 | ((long)var10_36[WatermarkWidget] & 255L) << 40 | ((long)var10_36[3] & 255L) << 32 | ((long)var10_36[4] & 255L) << 24 | ((long)var10_36[5] & 255L) << 16 | ((long)var10_36[6] & 255L) << 8 | (long)var10_36[7] & 255L;
            switch (v18) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl131:
                // 1 sources

                ** continue;
            }
        }
        FileUtil.h = var6_29;
        FileUtil.i = new Integer[6];
        FileUtil.S = new FileUtil();
        FileUtil.X = JsonKt.Json$default(null, (Function1<JsonBuilder, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, b(kotlinx.serialization.json.JsonBuilder ), (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit;)(), 1, null);
        FileUtil.N = new ReflectionUtil161(var38_14, FileUtil.X);
        FileUtil.f = new LambdaFn07(FileUtil.X, var40_15, FileUtil.N);
        FileUtil.B = new LambdaFn06(var25_4, FileUtil.X, FileUtil.N);
        FileUtil.g = new ReflectionUtil33(var33_10, FileUtil.X, FileUtil.N);
        FileUtil.L = new ReflectionUtil92((byte)var27_5, var28_6, FileUtil.X);
        FileUtil.l = new ReflectionUtil159(FileUtil.X, var44_17);
        FileUtil.R = new ReflectionUtil130((char)var35_11, var36_12, FileUtil.X, (char)var37_13);
        FileUtil.H = new ReflectionUtil136((char)var30_7, (short)var31_8, var32_9, FileUtil.X);
        FileUtil.Y = new ReflectionUtil35(FileUtil.X, FileUtil.N, var42_16);
        FileUtil.b = new ReflectionUtil84();
        FileUtil.S.k((short)var22Fixall, (short)var23_2, var24_3);
    }

    public static void q(int n10) {
        x = n10;
    }

    public static int U() {
        return x;
    }

    public static int r() {
        int n10 = FileUtil.U();
        try {
            if (n10 == 0) {
                return 109;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw FileUtil.a(numberFormatException);
        }
        return 0;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3532;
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
                throw new RuntimeException("su/catlean/FileUtil", exception);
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
            FileUtil.d[n11] = FileUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FileUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/FileUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6824;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/FileUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FileUtil.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FileUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FileUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FileUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FileUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

