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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.DisconnectEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.world.EntityRemove;
import su.catlean.EntityUtil18;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.IClientService;

public final class EntityUtil19
implements IClientService {
    @NotNull
    public static final EntityUtil19 Y;
    public static final double t = -0.0784;
    public static final double I = 0.2837;
    public static final double O = 0.08511;
    public static final double G = 0.45392000000000005;
    public static final double M = 0.056740000000000006;
    @NotNull
    private static final Map H;
    private static int C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private EntityUtil19() {
    }

    @NotNull
    public final Map k() {
        return H;
    }

    @Flow(priority=20)
    private final void f(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11 = l10 = a ^ 0x6556E50A9816L;
        long l12 = l11 ^ 0x1ED12427EEC4L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0xC16EF024E5BL;
        long l14 = l11 ^ 0x300981B4E6DL;
        H.clear();
        Iterator iterator2 = Mc.i((char)n10, n11, (short)n12).getPlayers().iterator();
        String string = "[Lsu.catlean.ModuleBase;@6c33da7a";
        while (iterator2.hasNext()) {
            block5: {
                AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)iterator2.next();
                try {
                    EntityUtil18 g72;
                    try {
                        Integer n13 = abstractClientPlayerEntity.getId();
                        Intrinsics.checkNotNull(abstractClientPlayerEntity);
                        H.put(n13, new EntityUtil18(l14, (PlayerEntity)abstractClientPlayerEntity));
                        if (string == null || (g72 = (EntityUtil18)H.get(abstractClientPlayerEntity.getId())) == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    g72.G(l13);
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (string != null) continue;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Flow
    private final void r(EntityRemove entityRemove) {
        long l10 = a ^ 0x50480B929433L;
        if (entityRemove.getEntity() != null) {
            Map map;
            Map map2 = map = H;
            synchronized (map2) {
                boolean bl2 = false;
                Entity entity = entityRemove.getEntity();
                Intrinsics.checkNotNull(entity);
                EntityUtil18 g72 = (EntityUtil18)H.remove(entity.getId());
            }
        }
    }

    @Flow
    private final void V(DisconnectEvent disconnectEvent) {
        H.clear();
    }

    @NotNull
    public final synchronized Vec3d x(long a10, @NotNull PlayerEntity player, int ticks) {
        long l10 = (a10 = a ^ a10) ^ 0x27DC6569B62L;
        Intrinsics.checkNotNullParameter(player, (String)((Object)EntityUtil19.a("r", (int)24435, (long)(0x3554DAD4BF756756L ^ a10))));
        Vec3d vec3d = this.s(player, l10, ticks).getCenter().add(0.0, -player.getBoundingBox().getLengthY() / WatermarkWidget.0, 0.0);
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil19.a("r", (int)5419, (long)(0x782A6D593AF42D08L ^ a10))));
        return vec3d;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final synchronized Box s(@NotNull PlayerEntity player, long a, int ticks) {
        block26: {
            block27: {
                block25: {
                    block24: {
                        block23: {
                            block21: {
                                a = EntityUtil19.a ^ a;
                                var5_4 = ReflectionInterop.a("A", (long)1468195751090943413L, (long)a);
                                try {
                                    block22: {
                                        try {
                                            try {
                                                EnumHolder135 = player;
                                                if (var5_4 == null) break block21;
                                                Intrinsics.checkNotNullParameter(EnumHolder135, (String)EntityUtil19.a("r", (int)16524, (long)(8621823139538293413L ^ a)));
                                                if (!EntityUtil19.H.containsKey(player.getId())) break block22;
                                            }
                                            catch (NumberFormatException Proxy) {
                                                throw new NumberFormatException();
                                            }
                                            if (a < 0L || ticks != 0) break block23;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = player;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                            }
                            ReflectionUtil156 = EnumHolder135.getBoundingBox();
                            Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)EntityUtil19.a("r", (int)27374, (long)(4684969199307520198L ^ a)));
                            return ReflectionUtil156;
                        }
                        try {
                            try {
                                try {
                                    if (a < 0L || (EnumHolder136 = (EntityUtil18)EntityUtil19.H.get(player.getId())) == null) ** GOTO lbl67
                                    EnumHolder136 = EnumHolder136.l();
                                    EnumHolder137 = var5_4;
                                    if (a >= 0L) {
                                        if (EnumHolder137 == null) break block24;
                                    }
                                    ** GOTO lbl66
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                if (a < 0L) break block25;
                                EnumHolder136 = EnumHolder136;
                                if (EnumHolder136 != null) {
                                }
                                ** GOTO lbl67
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                            EnumHolder136 = (List)EnumHolder136;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (a < 0L) break block25;
                        EnumHolder137 = var5_4;
lbl66:
                        // WatermarkWidget sources

                        if (EnumHolder137 != null) break block25;
lbl67:
                        // 3 sources

                        EnumHolder136 = CollectionsKt.emptyList();
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                var6_5 = EnumHolder136;
                try {
                    try {
                        v11 = var6_5;
                        if (var5_4 == null) break block26;
                        if (!v11.isEmpty()) break block27;
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    v13 = player.getBoundingBox();
                    Intrinsics.checkNotNullExpressionValue(v13, (String)EntityUtil19.a("r", (int)32146, (long)(8461891972448513981L ^ a)));
                    return v13;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            v11 = var6_5.get(Math.min(ticks, var6_5.size() - 1));
        }
        return (Box)v11;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final Vec3d P(@NotNull PlayerEntity entity, int a, byte a, int ticks, int a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                EntityUtil19.a = KeyCombiner.a(7868309634298412647L, 6143227429197347539L, MethodHandles.lookup().lookupClass()).a(243071797221323L);
                var9 = EntityUtil19.a ^ 122529107065825L;
                EntityUtil19.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (int)0, (long)-8372428924510791097L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[8];
                var5_4 = 0;
                var4_5 = "U\u00b4\u00ce\u00c8~\u00dbV\u00ebM\u00ba\u00a9\u0092M\u00c0\u0003\u00a0\u0018\u008b{\u00f3\u00066$\u001an\u00b7\u0017\u000b`\u00edN\u00d6D\n\u009b\u00fb\u00f4[S;x(,]@0Y\u00bc\u00fa-\u00d7\u001d\u00d9\u00d11\u00ff\u00f0~\u00e5x\u0088\u00b0n\u00ab\u00b9\u0081l\u00efj<\u0003\u00ceH\u0005mE\u00d7#\u00d3\u00a1\u00f9\u0017(B\u00d9{\u000bB\u00e4\u001a\u008e\u00d1k\u0005\u00f1Cr\u00e4\u00108C\u00cd\u00c3-YK\u00b0\u0094\u009d~\u009a\u0098r\u00e45w0\u0086\u00e3\u0086\u0081\u00d2]\u0010\u0080g\u00f0=w\u00e4\u00b1\u00b1,)\u00a6\u00b9$4\u0018\u00b4(l-\u00aa\u00e6\u00ca\u00b85\u00cbS\u00c5\u00e4\u00d8T\u00a3Q\u009b'\u00bc\u00d5\u00e9\u0089\u00ab\u00a9\u00ae5}\u008f\u0092\n5I\\xrS\u0005\u0086\u0092\u00e4\"";
                var6_6 = "U\u00b4\u00ce\u00c8~\u00dbV\u00ebM\u00ba\u00a9\u0092M\u00c0\u0003\u00a0\u0018\u008b{\u00f3\u00066$\u001an\u00b7\u0017\u000b`\u00edN\u00d6D\n\u009b\u00fb\u00f4[S;x(,]@0Y\u00bc\u00fa-\u00d7\u001d\u00d9\u00d11\u00ff\u00f0~\u00e5x\u0088\u00b0n\u00ab\u00b9\u0081l\u00efj<\u0003\u00ceH\u0005mE\u00d7#\u00d3\u00a1\u00f9\u0017(B\u00d9{\u000bB\u00e4\u001a\u008e\u00d1k\u0005\u00f1Cr\u00e4\u00108C\u00cd\u00c3-YK\u00b0\u0094\u009d~\u009a\u0098r\u00e45w0\u0086\u00e3\u0086\u0081\u00d2]\u0010\u0080g\u00f0=w\u00e4\u00b1\u00b1,)\u00a6\u00b9$4\u0018\u00b4(l-\u00aa\u00e6\u00ca\u00b85\u00cbS\u00c5\u00e4\u00d8T\u00a3Q\u009b'\u00bc\u00d5\u00e9\u0089\u00ab\u00a9\u00ae5}\u008f\u0092\n5I\\xrS\u0005\u0086\u0092\u00e4\"".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil19.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "j\u00d3\u00fdY\u00e4s^\u0093\"\u009b\u00a4+\u00c3\u0003z\u00931W\u00c1\u0086\u00a1\u00b8\u00ecZdG\u009bp\u00e4\u009a\u00eaN\u0010\u00d0\u0011\u00ac\u00d7\u00f6\u00d68\u0011\u00cd\u00a0\u0081u\u00ed\u00ed\u00ab\u008b";
                    var6_6 = "j\u00d3\u00fdY\u00e4s^\u0093\"\u009b\u00a4+\u00c3\u0003z\u00931W\u00c1\u0086\u00a1\u00b8\u00ecZdG\u009bp\u00e4\u009a\u00eaN\u0010\u00d0\u0011\u00ac\u00d7\u00f6\u00d68\u0011\u00cd\u00a0\u0081u\u00ed\u00ed\u00ab\u008b".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = EntityUtil19.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        EntityUtil19.b = var7_3;
        EntityUtil19.c = new String[8];
        EntityUtil19.Y = new EntityUtil19();
        ReflectionUtil157 = Collections.synchronizedMap(new HashMap<K, V>());
        4678475818353256432L ^ var9;
        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "synchronizedMap(...)");
        EntityUtil19.H = ReflectionUtil157;
    }

    public static void Q(int n10) {
        C = n10;
    }

    public static int T() {
        return C;
    }

    public static int Z() {
        int n10 = EntityUtil19.T();
        try {
            if (n10 == 0) {
                return 45;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EntityUtil19.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6BF;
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
                throw new RuntimeException("su/catlean/EntityUtil19", exception);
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
            EntityUtil19.c[n11] = EntityUtil19.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil19.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

