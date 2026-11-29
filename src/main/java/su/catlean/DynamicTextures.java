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

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil77;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class DynamicTextures {
    @NotNull
    public static final DynamicTextures P;
    @NotNull
    private static final ConcurrentHashMap e;
    @NotNull
    private static final ConcurrentHashMap q;
    @NotNull
    private static final Identifier n;
    private static int R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private DynamicTextures() {
    }

    @NotNull
    public final Identifier y(int a10, int a11, @NotNull String url, int a12) {
        Object object;
        Object object2;
        long l10;
        block2: {
            block3: {
                l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                CallSite callSite = ReflectionInterop.a("A", (long)1555302386392167949L, (long)l10);
                Intrinsics.checkNotNullParameter(url, (String)((Object)DynamicTextures.a("i", (int)6079, (long)(0x6C2C7B764F1D8A7L ^ l10))));
                CallSite callSite2 = callSite;
                try {
                    Identifier identifier = (Identifier)e.get(url);
                    object2 = identifier;
                    object = identifier;
                    if (callSite2 != null) break block2;
                    if (object2 == null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Identifier identifier = object;
                boolean bl2 = false;
                return identifier;
            }
            CompletableFuture completableFuture = q.computeIfAbsent(url, arg_0 -> DynamicTextures.c(arg_0 -> DynamicTextures.W(url, arg_0), arg_0));
            object2 = completableFuture;
            object = completableFuture;
        }
        Intrinsics.checkNotNullExpressionValue(object2, (String)((Object)DynamicTextures.a("i", (int)8173, (long)(0x62101D302274D0F8L ^ l10))));
        CompletableFuture completableFuture = (CompletableFuture)object;
        return n;
    }

    @NotNull
    public final BufferedImage A(char a10, int a11, @NotNull BufferedImage image, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(image, (String)((Object)DynamicTextures.a("i", (int)26039, (long)(0x2681FD7A7B350B66L ^ l10))));
        int n10 = image.getWidth();
        int n11 = image.getHeight();
        int n12 = Math.min(n10, n11);
        int n13 = (n10 - n12) / WatermarkWidget;
        int n14 = (n11 - n12) / WatermarkWidget;
        BufferedImage bufferedImage = image.getSubimage(n13, n14, n12, n12);
        Intrinsics.checkNotNullExpressionValue(bufferedImage, (String)((Object)DynamicTextures.a("i", (int)30582, (long)(0x73B9C03AB47C19A0L ^ l10))));
        return bufferedImage;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final NativeImage D(@NotNull NativeImage image, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [10[DOLOOP]], but top level block is 12[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private static final String L(int n10) {
        long l10 = a ^ 0x355BFBA8524AL;
        long cfr_ignored_0 = 0x631F01AEC276E779L ^ l10;
        return "ctl_dyn_texture_" + n10;
    }

    private static final void z(Identifier identifier, NativeImage nativeImage, String string, CompletableFuture completableFuture, int n10) {
        long l10 = a ^ 0x6B90C7E5E69CL;
        long l11 = l10 ^ 0x1D6E9CE93652L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n11, (short)n12, n13).getTextureManager().registerTexture(identifier, (AbstractTexture)new NativeImageBackedTexture(() -> DynamicTextures.L(n10), nativeImage));
        ((Map)e).put(string, identifier);
        completableFuture.complete(identifier);
        q.remove(string);
    }

    private static final void M(String string, CompletableFuture completableFuture) {
        long l10;
        long l11 = l10 = a ^ 0x64EE659B2F59L;
        long l12 = l11 ^ 0x12103E97FF97L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x51B5E720B842L;
        try {
            long cfr_ignored_0 = 0x318E388EF8C53A9DL ^ l10;
            long cfr_ignoredFixall = 0x5998D2F474216896L ^ l10;
            Identifier identifier = ReflectionUtil77.O(l13, "catlean-img-" + (int)(Random.Default.nextFloat() * (float)100000));
            InputStream inputStream = URI.create(string).toURL().openStream();
            NativeImage nativeImage = NativeImage.read((InputStream)inputStream);
            long cfr_ignored_2 = 0x276A3079C7000620L ^ l10;
            Intrinsics.checkNotNullExpressionValue(nativeImage, "read(...)");
            NativeImage nativeImage2 = nativeImage;
            int n13 = ++R;
            Mc.H((short)n10, (short)n11, n12).execute(() -> DynamicTextures.z(identifier, nativeImage2, string, completableFuture, n13));
        }
        catch (Exception exception) {
            completableFuture.complete(n);
            q.remove(string);
        }
    }

    private static final CompletableFuture W(String string, String string2) {
        CompletableFuture completableFuture;
        long l10 = a ^ 0x38DF7C5C5F80L;
        long cfr_ignored_0 = 0x6A3E2E53145D5EFDL ^ l10;
        Intrinsics.checkNotNullParameter(string2, "it");
        CompletableFuture completableFuture2 = completableFuture = new CompletableFuture();
        boolean bl2 = false;
        new Thread(() -> DynamicTextures.M(string, completableFuture2)).start();
        return completableFuture;
    }

    private static final CompletableFuture c(Function1 function1, Object object) {
        return (CompletableFuture)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        DynamicTextures.a = KeyCombiner.a(5510980684998063454L, 4905631597437325377L, MethodHandles.lookup().lookupClass()).a(171107702391506L);
                        var20 = DynamicTextures.a ^ 42977312418302L;
                        var22Fixall = var20 ^ 109108670934011L;
                        DynamicTextures.d = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[11];
                        var16_5 = 0;
                        var15_6 = "-p\u00e0\u00b2\u0007\u0080\u00b2\u00d1\u00ac\u00d5\u000fIoe:6\u0010\u0097\t\u000b\u00da\u00aa\u008e\u00c5A\t\u009d6\u00876;\u0005\u00c4 \u00b2\u00dc\u00c3\u0012\u00d7\u00fe}jg\u00ba\u0018Q \\\u0089\u00aa\u00b7\u0081\u00d6\u00ad\u0093\"\u0017\u001a\u00c8\u00eb\u0006C\f\u0006\u00cb\u0015\u0010\u0097]5\u00dd\u0090\u0016\u00ae\u0014\u00c5=a\u0006\u008c\u00eaX\n\u0018\u00a8u\u00ad\u009c\u00fa\u0002\u0083\u00e4\u0003\u0002g\u0006\u00cb\u00bc\rt\u0086\u0018\u00fd\u00e9\u00ff\u000e \u009308\u00af0\u00ac\u0016<:\u00ba\fZ\u00f6\\\u001bO\u00e7\u00fb\u0011|U\u00ab\u00b7\u00c8Z\u00b2\u001f\u00fe\u00f2A\u00e1\u00e9\u00e7\u00d3\u0099\u00164L\u00ab\u00bdO\u00ea\u00f8c\t@m*\u00e1\u0010(\u008e8\u00c2{V\u008aW\f\u00c7`x\u00fc-\u008e2a\u000b\u0004Q\u009e\u00deB\u00fcB\u00c7VN\u00ecbu\u00ca\u00da\u00a3\u00d0\u007f\u001a\u0091\u00ccy\u00e80\u009ez\u0003P\u008e\u0088\u007f\u00cf\u00a3\u009e\u00de\u00d2\u00cb\u0089\u00aeJ\"\u00a1\u00ae\u0080\u00ed\u00c7\u00d2\u00d3\u00b1\u00a7\u0094\u001d\u00accs\u00a3\u00f1U\u00cf\u00e3\u0096k!vf\u00b9\u0080\u00e5\u00ce\u00ff\u00f5\u0019\u0010\u00ce\u0001qD\u00dc\u00b6q\u0097\u00b9\u00c8\u0018W\u0014% \u00a5";
                        var17_7 = "-p\u00e0\u00b2\u0007\u0080\u00b2\u00d1\u00ac\u00d5\u000fIoe:6\u0010\u0097\t\u000b\u00da\u00aa\u008e\u00c5A\t\u009d6\u00876;\u0005\u00c4 \u00b2\u00dc\u00c3\u0012\u00d7\u00fe}jg\u00ba\u0018Q \\\u0089\u00aa\u00b7\u0081\u00d6\u00ad\u0093\"\u0017\u001a\u00c8\u00eb\u0006C\f\u0006\u00cb\u0015\u0010\u0097]5\u00dd\u0090\u0016\u00ae\u0014\u00c5=a\u0006\u008c\u00eaX\n\u0018\u00a8u\u00ad\u009c\u00fa\u0002\u0083\u00e4\u0003\u0002g\u0006\u00cb\u00bc\rt\u0086\u0018\u00fd\u00e9\u00ff\u000e \u009308\u00af0\u00ac\u0016<:\u00ba\fZ\u00f6\\\u001bO\u00e7\u00fb\u0011|U\u00ab\u00b7\u00c8Z\u00b2\u001f\u00fe\u00f2A\u00e1\u00e9\u00e7\u00d3\u0099\u00164L\u00ab\u00bdO\u00ea\u00f8c\t@m*\u00e1\u0010(\u008e8\u00c2{V\u008aW\f\u00c7`x\u00fc-\u008e2a\u000b\u0004Q\u009e\u00deB\u00fcB\u00c7VN\u00ecbu\u00ca\u00da\u00a3\u00d0\u007f\u001a\u0091\u00ccy\u00e80\u009ez\u0003P\u008e\u0088\u007f\u00cf\u00a3\u009e\u00de\u00d2\u00cb\u0089\u00aeJ\"\u00a1\u00ae\u0080\u00ed\u00c7\u00d2\u00d3\u00b1\u00a7\u0094\u001d\u00accs\u00a3\u00f1U\u00cf\u00e3\u0096k!vf\u00b9\u0080\u00e5\u00ce\u00ff\u00f5\u0019\u0010\u00ce\u0001qD\u00dc\u00b6q\u0097\u00b9\u00c8\u0018W\u0014% \u00a5".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = DynamicTextures.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u009f\u0095\u00d1\u007f.\u00f8r>Il\u00b7\u0089\u00a1\u0085\u00cbM\u0089\u00d4\u001c\u00dd\u00ad\u00d4o\u00fd$i\u0010t\u00d8e=\u00b5\u0094\\\u00e37\u008e$\u00aaJ\u0010V\b\u0090y\u00f0@\u0090\u00ceW\u00bf\u00c8sc\u0081,&";
                            var17_7 = "\u009f\u0095\u00d1\u007f.\u00f8r>Il\u00b7\u0089\u00a1\u0085\u00cbM\u0089\u00d4\u001c\u00dd\u00ad\u00d4o\u00fd$i\u0010t\u00d8e=\u00b5\u0094\\\u00e37\u008e$\u00aaJ\u0010V\b\u0090y\u00f0@\u0090\u00ceW\u00bf\u00c8sc\u0081,&".length();
                            var14_8 = 40;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = DynamicTextures.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                DynamicTextures.b = var18_4;
                DynamicTextures.c = new String[11];
                DynamicTextures.h = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = "X\u00009lT@\u00db\u0097\u00fa\u00a9\u00c5\u00caXv\u00e4\u00f6\u00b7Z\u00b9$\u0019\u00d6\u00b4\u00df";
                var5_16 = "X\u00009lT@\u00db\u0097\u00fa\u00a9\u00c5\u00caXv\u00e4\u00f6\u00b7Z\u00b9$\u0019\u00d6\u00b4\u00df".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        DynamicTextures.f = var6_13;
        DynamicTextures.g = new Integer[3];
        DynamicTextures.P = new DynamicTextures();
        DynamicTextures.e = new ConcurrentHashMap<K, V>();
        DynamicTextures.q = new ConcurrentHashMap<K, V>();
        3379604307997521797L ^ var20;
        9163741763874188859L ^ var20;
        DynamicTextures.n = ReflectionUtil77.o(var22Fixall, "catlean", "textures/ui/windows/config.png");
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5A7D;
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
                throw new RuntimeException("su/catlean/DynamicTextures", exception);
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
            DynamicTextures.c[n11] = DynamicTextures.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DynamicTextures.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DynamicTextures" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x24E1;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/DynamicTextures", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DynamicTextures.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = DynamicTextures.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DynamicTextures" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DynamicTextures.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DynamicTextures.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

