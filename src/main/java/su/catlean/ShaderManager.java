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

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.io.Closeable;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.ShaderApplyEvent;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil77;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ShaderManager {
    @NotNull
    public static final ShaderManager S;
    @NotNull
    private static final List I;
    private static boolean l;
    @NotNull
    private static final RenderPipeline.Snippet T;
    @NotNull
    private static final RenderPipeline Y;
    @NotNull
    private static final RenderPipeline m;
    @NotNull
    private static final RenderPipeline q;
    @NotNull
    private static final RenderPipeline y;
    @NotNull
    private static final RenderPipeline i;
    @NotNull
    private static final RenderPipeline U;
    @NotNull
    private static final RenderPipeline L;
    @NotNull
    private static final RenderPipeline r;
    @NotNull
    private static final RenderPipeline C;
    @NotNull
    private static final RenderPipeline G;
    @NotNull
    private static final RenderPipeline g;
    @NotNull
    private static final RenderPipeline X;
    @NotNull
    private static final RenderPipeline s;
    @NotNull
    private static final RenderPipeline E;
    @NotNull
    private static final RenderPipeline o;
    @NotNull
    private static final RenderPipeline e;
    @NotNull
    private static final RenderPipeline u;
    @NotNull
    private static final RenderPipeline n;
    @NotNull
    private static final RenderPipeline p;
    @NotNull
    private static final RenderPipeline V;
    @NotNull
    private static final RenderPipeline c;
    @NotNull
    private static final RenderPipeline D;
    @NotNull
    private static final RenderPipeline z;
    @NotNull
    private static final RenderPipeline Q;
    @NotNull
    private static final RenderPipeline v;
    @NotNull
    private static final RenderPipeline K;
    private static String b;
    private static final long a;
    private static final String[] d;
    private static final String[] f;
    private static final Map h;

    private ShaderManager() {
    }

    public final boolean p() {
        return l;
    }

    public final void R(boolean bl2) {
        l = bl2;
    }

    @NotNull
    public final RenderPipeline x() {
        return Y;
    }

    @NotNull
    public final RenderPipeline y() {
        return m;
    }

    @NotNull
    public final RenderPipeline i() {
        return q;
    }

    @NotNull
    public final RenderPipeline Y() {
        return y;
    }

    @NotNull
    public final RenderPipeline N() {
        return i;
    }

    @NotNull
    public final RenderPipeline B() {
        return U;
    }

    @NotNull
    public final RenderPipeline w() {
        return L;
    }

    @NotNull
    public final RenderPipeline h() {
        return r;
    }

    @NotNull
    public final RenderPipeline T() {
        return C;
    }

    @NotNull
    public final RenderPipeline k() {
        return G;
    }

    @NotNull
    public final RenderPipeline R() {
        return g;
    }

    @NotNull
    public final RenderPipeline m() {
        return X;
    }

    @NotNull
    public final RenderPipeline E() {
        return s;
    }

    @NotNull
    public final RenderPipeline W() {
        return E;
    }

    @NotNull
    public final RenderPipeline I() {
        return o;
    }

    @NotNull
    public final RenderPipeline U() {
        return e;
    }

    @NotNull
    public final RenderPipeline s() {
        return u;
    }

    @NotNull
    public final RenderPipeline t() {
        return n;
    }

    @NotNull
    public final RenderPipeline H() {
        return p;
    }

    @NotNull
    public final RenderPipeline v() {
        return V;
    }

    @NotNull
    public final RenderPipeline c() {
        return c;
    }

    @NotNull
    public final RenderPipeline b() {
        return D;
    }

    @NotNull
    public final RenderPipeline u() {
        return z;
    }

    @NotNull
    public final RenderPipeline z() {
        return Q;
    }

    @NotNull
    public final RenderPipeline d() {
        return v;
    }

    @NotNull
    public final RenderPipeline C() {
        return K;
    }

    @Flow
    private final void b(ShaderApplyEvent shaderApplyEvent) {
        block4: {
            long l10 = a ^ 0x300ACA7AF086L;
            Iterable iterable = I;
            boolean bl2 = false;
            Iterator iterator2 = iterable.iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)-5195784679457926020L, (long)l10);
            while (iterator2.hasNext()) {
                Object t10 = iterator2.next();
                RenderPipeline renderPipeline = (RenderPipeline)t10;
                boolean bl3 = false;
                try {
                    RenderSystem.getDevice().precompilePipeline(renderPipeline, ShaderManager::Y);
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            l = true;
        }
    }

    private final RenderPipeline D(RenderPipeline renderPipeline) {
        I.add(renderPipeline);
        return renderPipeline;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final String Y(Identifier identifier, ShaderType shaderType) {
        long l10 = a ^ 0xDE59E294541L;
        long l11 = l10 ^ 0x57FE93CA7000L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x2D13D04284C3A543L ^ l10;
        Intrinsics.checkNotNullParameter(identifier, "id");
        long cfr_ignoredFixall = 0x6C8999E5EAAFFE0FL ^ l10;
        Intrinsics.checkNotNullParameter(shaderType, "<unused var>");
        Closeable closeable = ((Resource)Mc.H((short)n10, (short)n11, n12).getResourceManager().getResource(identifier).get()).getInputStream();
        Throwable throwable = null;
        try {
            InputStream inputStream = (InputStream)closeable;
            boolean bl2 = false;
            String string = IOUtils.toString((InputStream)inputStream, (Charset)StandardCharsets.UTF_8);
            return string;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ShaderManager.a = KeyCombiner.a(4827712800468271153L, 9112568169686728897L, MethodHandles.lookup().lookupClass()).a(52464884332835L);
                var9 = ShaderManager.a ^ 127704982167812L;
                var11Fixall = var9 ^ 31805509256846L;
                ShaderManager.h = new HashMap<K, V>(13);
                ReflectionInterop.a("A", "K4f4e", (long)7426710793153139116L, (long)var9);
                var0_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_3] = (byte)(var9 << var1_3 * 8 >>> 56);
                }
                var0_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_4 = new String[69];
                var5_5 = 0;
                var4_6 = "\u00e9\u000bR\u00daB\u0085\u00e8F\u00e7\u00e9\u0001\u00a6\u00b4Y\u00b4\u00fe~\u0081\u00cd9O\u00b2\u00d4\u000b@Y\u009e\u00eb\u00b4UFN\u00a8T\u0014\u00c9\u0093\u00b9'\u00f6s\u008dj\u0007\u0006\u0086\u00ebT\u008dL\u00ea`\u00ae\u00bdO#\u00bc\u00e7\u0091l\u00e6\u0019\u00edO\u0081\u009e\u0081\u008dl\u00a9\u00d3\u0086R\r\u00ef\u00c3\u00c3\u00b8\u00db=(\u00d0\u00d0\u0011Af\u00e4\u00cb_\u0096\u00b6\u00a4t\u000f~\u00c8~hL^\u00fff\u0080L\u00b8T\u00f3l\u0011\u00f0\u00cc\u00c6+0\u00fc\u00a0 0~\u00feaH\u00d5\u00b2\u00fa\r\u00a1!\u001bP\u00bd\u008b%TO\u0013\u00e6j\u0095(4a6?S\u0089.\u0013!\u0094)\u00b9z\u00fc\u00bdb\u0090e\u00c6\u00cc\u00ec+5(\u000b\u0091\u0086\u00deL\u0015\u001a\u0087\u0016\u00a2j\u00be\u00e5;oVC\u0012\u00a9C\u001c\u00ea:\u00cdMkCk6n\u0018\u00a1\u0015Q/\u000e\u00f3\u00b0\u00e0\u00f9\u00d7?_<\n\u00e8\u00c4L*\u00bd\u00a2\u00af!\u008e\u00b8P\u00d0u\u00107\u008d\u001b\u00d5\u00d5\u00f95\u00ef\u0095k\u00d5\u00dcuBb\u00fd\u0016W\u00dcK\u00b0d\u00bc \u001c\u00d7\u008c\th4\u001cH SQ\u001d>\u000b\u00f3\u00a0\u0000\u00b7\u0010lN\u001eG\u00a3+n-\u00a2\u00c4\u001ed`\u000f7\u008cjDg\u0002T\r\u0016\u0087\r\u00cc(\u00b8\u000f0w\u00e5Q\u0013P\u000b\u00c7\u00e2\u00df\u0003\"\u00ef\u00cf\u0006\u00bbD\u0081\u00a6\u0082\t\u009e\u00cd;$\u0098K\u00ae\u00bc\u009d\u0099%~%#\u008f\u00e6l\n\u00d3s\u0001?JQh\u00a4\u001a\u008e\u00b4T\u00b3\u00a7\u00ae\u0017\u0016C5\u00e1\u0013\u00f9RlN\u00de\u0017\u0007p#v\u00cc.W\u00b1\u001d\u000b\u001d;o\u0015?z#Y}\u009a@0\u001b8Wv\u00b0\u001d\u00fb\u00b1\u0086@<\u00f4[\u00faw\u00eb\u00e5\u00be\u0097\u00b9j\u00aa:q\u001c\u0095\u00f4-\u0089\u00f0\u00f9=0\u00ce\u00e8\u00b2\u000e\u0002\u0015\u00fbG\u00f9\f.Z\u00ef=8\u00ef\u008b\u00cdRfl\t\u00dc\u00d9h\u00842\u0084|\u00e1@0\u0003f\u00ddP\u00076\b-f! Z\u00b1\u00f3\u00b8\u00d0%\u00f2\u0085\u00f3\u00b5P\u00d9Q\u00e30\u00ce\u000f6\u0004\u0017\u00ad\u00b6\u0012\u0097\u0092\u00a4\f'\u0091\u00a3\u00d1mu\u0000\u00e5\u0010\u00b3\u00a8\u00fb\u00da 0uK\u00de\u00b0\u008f\u008a\u00a4\u00b4\u00a0M\u0018:\u00bc\u00d0\u00ae\u0005\u0011\u00fa\u0080(\u00d1\u00c1?\u00e7\u00a2\u00da\r\u00e9\u008f\u00fa\u00cd\u00f4\u000f \u008b i\u001e\u00ba\u00d0\u001d\u00f0\b\u001fR\u0014\u00bbU/\u001f\u00d3\u00eb\u00f2\u00a8\u0099\u00c6\u00a5\u00c4\u008dG\u00c34&M\u00bbv\u0088\u00e9(\u0005\u00cb\u00f1\u0099\u00e9=\u0010.\u009b\u001b!\u00f8\u00e0\u00c2u\u008bi\u00b1\u00fd\u0097\u00b4f2~vo4g\u009e\u0096\u00f4\u00af+6\b\u0017\u009bx\u0006\u00e60|3G\u00f9\u00ddq\u00cf\u0010\u00f6\u00d9w1\u00b5.4\u00e5\u0018\u0001\u00d3\u00cfdk\u00e3B\u0083(\u00c5t\u00bd\u00ce\u00b2\u00ea\u00af\u00f5\u008b\u0086\u0006V\u00bf\f(-+\u00c4A$\u00c5\u00c9@\u00a2\u0086\u00fb\u00fc\u00a7\u00b6d\n(\"\u008e\u00d2X\u00bdB\u0096\u0017n;#z\u00c8\u0001\u0004\u007f\u008a\u00d7\u00d3\u0001\b]\u0093k\u00ee\u0088\u00ef\u0010H\u00e6\u00a4\u00e9\u00c0\u009b\u00ab5G\u00bc\u00f3\u00cc\u00f3\u0016\u00eb\u00bdJ\u00c8\u00b3M\u00a07\u00b7 \u00981\u00018\u00f0\u00b3\u00b1\u00a4\u0006\u0012&\u0011HQ\u00acaG\u00a8\n\u0098\u00ffN\u00d6-\u00a1\u00c2\u00d9\u009b&\u00a4D_\u00f3\u00e9` \u00aa\u001d\u00d3\u00de\u0016\u00a5\u00bd\u00d2\u00c5}\u009e\u000fTu\u00b6\u00e2K\u00ba\u00cd\u00b8\u00df/\u00f9X >e+\u00fc\u001fa>\u00df\u00b5a\u0099Jti\u00d6ea\u00b20\u00c1\u00f2\u00eb\u00ee\u00b5PX0\u00c5G\u00ee}\u001a(M\u00df\u0085\u0091\u00ed\u0002\u007f/\u0091QXi\u0097aXW\u00d3\u00f5\u0083\u0005\t\u00ca\u0018\u00f0'\u00e3\b\u0005d\u0019\u000e\u00af\u00c7\u0093\u0089\u0000s\u00ed\u00d1]@\u00d5U\u00a3\u0091=#G\u00d0<\bkVu`\u008a\u00d6\u00e1\u0013t-w\"\u00c9\u00a6\u009d3\u0097(\u0006&;z\u00c8\u00adY\u00bf\u00bd\u00cf&(\u00e22\u00b8\u00f9o\u009c\u0018`\u001a\u00e5\u00c7Z\u00a5\u00f9h\u00c9\u00c3\u0015\u0084\b_\u0018\u0094\u00f9(\u0010\u00ca{A\u007f\u00c9o\u009d\OBFSTR|x|pl\u00c90y\u000eaL\u00be\u0085t\u00d8#\u00f0x\u00b82\r\u00fe\u00aa5\u00c4Yk5\u0089]P\u0094`\u001a\u00bc\u00ad\u00bdo'\u000by\u0005D\u0085\u00cc\u009f\u001d\u00e9s\r\u008bd\u0019\u00db\u0081\u0095\\\u0002\u00aa\u0090\u0006\u00b0\u00868|`\u00bc@W\"\u00ea\u00f4\u0096(\u00a3)\u001b\u00efa?~\u00f6\u00b5\u0092O\u00f6\u0099\u008f1\u0012\u0096\u00eb\f\u00e0h\u001d\u00fd\u000ejr\u009c+>\u00b8\u00a7\u00e9\u00a3\u00d6r\u00fbx0\u008bY-\u00c9\u00ed\u00bc\u00eb\u0083\u0011\u0012\u0011\u00c1\u0011\u00a3\u00ce\u00f0\u00db\u00dd\u0091\u00b71\u00ed\u00bcM\u00b52\u00b8\u0082\u00fe\u0019\u0016\u00caM\u00b0 \u0086[x1\u00c5X\u00f5\u0019rB\u001e\u001a\u00da(\u000fZJU\u0092T\u00d0\u0010v\u00f8R\u0084\u0089\u0003?A\u00b6\u0084\u00a3\u001d\u00b3B\u00f0Ox\u009a`\u00cb|U\u001c\u00fd\u00e3\u00aaWw\u00e7\u00e9;\u00f28\u00ea1s\u00cb\u00a3\u00e2\u00a6\u0017>U3q\u001d\u00f8\u00cb\u00e9\u0083\u00ea\u00b8f\u00c4\u0083\u0092\u0081\"\u0083\u00c5\u0092\u0081\u00a4\u0086\u00dch\u00c6\u00a6z\u00b3\u00cf\u0016\u00f0t\u00ebe\u0087H\u00c6?{G\u00ca\u0013\u00ce\u0086\u008f\u00d9\u00b7\u00101\u00f9\u00aaG\u00aeH\u0097\u0090jY\u00c5\u00c7V\u0005\u0006*H\u008c`o_X\u0094\u009f&\u00cf\u0087\u00eb#\u00a4\u0007\u000fX;{\u00af@\u0095\u00de\u00dd+\u00d0\b7\u000f\u001f\u0088f[\u00c7\u00d1\u0083f\u00e6\u00b9\u00fb\u0011\u00ed\u00ffl\u00002\u00dcF\u00d0\u00aa\u007fL\"G\u008c\u0011\u00e9\u00ff\u00b6js\u00b0\u00ec\u0084&\u00edj\u00a9/m\u00b4\rYPK\u00a3\u00cd1\u00d5\u009c\u00893\u00b9i\u0090f\u00ad\u00c8\u0088:\u00c8/\u00fd\u0086\u0085\u00d9\f\u00841.\u00f5\u00cf\u00a2\u00b0\u0091&\u0007\u00e2Y\u00ff\u0006]g\u00d2\u00caT8@\u00d2\u00ec\u0082|\u00b4T\u00b0n\u00bc\u00f5\u00d9\u00d9\u00c5\"D\u001a\u0091\u00cdre\u00d7\u001bn{\u00a2U\u00a0\u0013\u00b7\u00dd\u00eb\u008f\u00aeQLW\u0010\u00cb\u00e4y\u0096\u0092\u001d\u0091e\u00c7\u00f9S\u00a4+\u00e0\u0082C \u0099\u00e8\u00ecW\u0082\u00fa%\u0088\u0015N\u0018 \u00f1zf\u00c1\u0098\u00e7/S\u0080\u009f;\u009d\u0099\u0091k\u00de\u00aa\u0092`\u00f3(\u008c\u0007u\u00a8\u00f5_\u001c\u0090\u008c'L\u00f6\u00c3P\u00ca\r\u0084\u0019oG1%|\u0098\u00f1\u0013\u008d\u00b0\u00eb\u00ee\u0012u\u008e\u00c2\u00c0g\u00d8\u00ac}WatermarkWidget j\u00ef\u00c1\u001aHm\u009b\u00caK.\u0095\u00e16\u001a\u00afx\u00cf\u00da[\u00b06\u00b4\u00ddp\u00b5\u00bd\u00ba4EO|6PF\u00eev!\u00cd!\f\u0001Q\u007f\u008c\u0081{\u00cb\u00d4P\u0011\u0089\t\u008fY\u00e6\u00c7\u0012=\u00e7n\u00fc>\u00ee\u00e9<1\u00c1\u00955\u00e0\u0015\u00b9)I\u00f8(\u00cf\u00ce\u00bd\u00e50\u00a5\u0096V\u00d1\u00a1_\u00948trD\u00ff\u00db\u00e8\u00dc\u0087\u00e1\u00b5w\u00f4?\u00a20\u0099Rn\u0007\u0084\u00d5\u00b5<w(#\u008a\u00de\u00b7\u0086\u00f4\u00f7q\u00cbZ\u00ea\u0081}\u00fd\u00d0\u009f'\u00ed\u00ce*\u00fe\u00f5w:.\u0089\u00f2o1otE\u00b9\u0012F\u0006\u00bf\u0094(\u00ecP/\u000f\u00f2\u00af\u0083\u00d0\u008e*j|_\u0005\u00fb\u00aev\u00c6(\u00e96\u001a\u00e2\u00b2\\\u00d9\u00bc\u00dcv\u00a7\u0011vS\u00f3\u00bc\u00f0\u00d9\u0096\u0001\r\n\u000fK&\u00b7\u00db\u0017\u008e\u0016\u0007)m\u00b1OR\fg\u00ab\u0003\u00f5J\u001b\u00c0\u00be\u0002\"\u00a5B\u0010\u00a7?\u00c8g]\u00c8\u008f\u0019i\u00b4\u0003n\u00b90\u0003\u00bfcj\u0083J\u00ad\u008e\u0081h\u000fv\"1nO\u00b5\u0093\u0090,E(\u00ab\u00e5\u0003\u00f2\u000f1\\z\u0095\u0099\u00b7$\u00f6\u00f1\u00b2\u001e\u00f256\u00e5&\u00a5'u\u00cd\u00ea0~;\u0088\u0011\u0013\u00f8\u00a3_\u00a2\u00c3\u009a\\\u00f6F;Xr\u00f8\u0006\u008f\u00efKu\u00df\"s\u008c\u00d9\u001fP\u00f9/\u00fe\u00a1\u00e1\u0099\u009b)4x\u00e5\u000ed\u0093r\u00fb#|@W\u00f8:\u00faqCF\u00efV\u0018\u0083~G\u00af\u00145ig<\u000bH\u00f2q\u00b0\u00c9\u00ab.[\u001f\u00e6C\u0019\u00ed\u008d\u0017[\u00c1\"9o\u00bdG\u00a5-T\u00d7\u00a8Z%q\bT\u00c2AYC\u0002\u00e5\u0087h)\u0087\u007f\u00a60^\u0085\u00a2ktl\u00aa\u001a \u00bf\u0081/\u00f4\u00e69\u0098E\u00ef\u00be\u00c5J-G(\u00dd\u00fd'\u0093\u00d5D\u00c4Z\u00f6\u00d7\u000b\u00f5\u0085\u00f8\u00f12\u00a7d\u0082\u00ff]\u0007\u008fg@\u00d8\u00a6\u008d\u0014Z\u0016{\\z\u00c8\u00d8\u00ea\u0082\u00f1K\u001e,\r\u001f\u0004^sPG\u008b\u0000k\u00ef\u0003\u00d6\u009c\u0099s\u00ae\u00d5\u00cd\u00cb\u00a6\u00e0\u009d\u00b35[\u0004\u0094\fP\u00e1z\u0089\u00e3\u00dc\u00af\u00ba0;\u00c1,\u0001\u001ed\u009b\u00baM@\u00b9HIi\u00bcq\u00bb\u000b\u0093\u00f8\u0004M\u0094\f\u0092\u0083\u00e7n\u00b9\u001a\u0013zW\u0017iu\u00c5L\u001bDs\u000e eIk`\u0090o\u00bf\n\u00c6\u00a4B{\u00bb\u00a4\u0082\u00f2W\u00d1\u00ca\u0017o\u00b7\u00e4\u00a4\u009b\u0083\u00e6^f\u001a\u00ddPn\u00e4\u0091:\u00b6\u009d\u001c8^dE\u00c8[\u00e3\u00a8.Lo\u00fa!U]\u00a7\u00a3|\u0016L\u00ad\u0006\u00cf\u00cb/\u009e\u00d28\u00ce\u00ac\u00d1\u0099\OBFSTR\f\u00c9J\"\u00cb\u001f\u0087jD\u00f8 \u009ff\u00f3&\u0011\u009b\u008d\u00db\u00aa@\u00c4\u00ba\u0099CU\u00ba\u00f2\u0096t4\u00dc~\u0094y;\u00ab w8\u0004\u0091s\u00ffD\u00d0\u00f6\u00eeB]\u0017\u00b4\u00a1\u00c4\u00cd\u00a4\u001b y\u00e4r\u00ba\u00d3y_A\u00c3z\u0099P\u00b6\u00a3 \u00b9tw\u00f7\u009fY\u00c0\u00ef\u001e\u00b3\u00fb|\u001e\u00e4\u00c5-\u00cb\u0000k\u00df\u00e2\u00bd\u00d5(x\u00b9(\u000b.VU\u00ac\u0084\u000b\u00a9W\u008d\u00e6`\u00d0\u00fa\u00cb\u00e6m\u00ab\u00cb\u00cc}\u00f6\u0096\u00baP\u00d4\u00f7\u00edZg/\u00ac\u008a\u00df\"]P\u0010\u001d\u00e1\u00c2\u00cd\u00fce\u0007,\u00b4JB\u0085\u00fc\u00e0\u0085\u000e@\u00c0\u0013r\u00aaJ\u00bb\u00de\u00d4\u00c3\u00b6\"N\u0001%\u00d4\u00cfq\u0006[i\u00f3 \u0084t\u00b9F\u00bb\u008c\u008f1u\u00d8-\u00f0\u00bafh \u00b8\u00b2\u00a9]B\u00e5\u00ce>7\u00f3\u000b\u00eeU\u00dab1#V>\u0081=\u000fk~\u0005\u00ea S!\u001a\u0006*L\u0001\u00ae\u0099{I\u00d0-\u00f8\u00f5\u0012\u00d7\u00c5\u0019z\u00c0\u00e6\u00eb\u00c4\u00f2\u00c0NE\u00fa3\u00abo@\u00c5\u00b3:\u00dc\u00db\u00d8iVT\u0003\u000f\u0084\u0090\u0081\u00b3[\u0002\u00b6\u00ce\u0092\u0096\u0004\u0087\u00f1v\u00c2\u0085j\u0083\u00f7\u0004\u00ff\u0083\u00e6$\u008a9\u0014M(?\u00c3\u00dd\u00ae\u007f\u0082&'\u00a5i\u0098\u009bL\u0082\u0096'}\u0080\u00b1>+\u009ae\u00c1Hk\flB\u0006)Q\u009e\u009eZ\u00f2\u0083\u00e5RS\u00e3\u0004<\u0099\u0019\u008b\u0080\u0099\u0005\u00cfk\u009d6\u00e7d\u00d9\u00aa\u00d9\u0092;{Q\u00b0p\u0017d\u0003=D\u00b4\u00bc\u00fa}'\u00e2\u00b7?G\u0010m\u0083\u0084(\u0018ur\u00e2C\u00d4\u00de\u0000\u00bf\u009c\u00cc\u0091q\u00fc(\u0013\f\OBFSTR\u00d7e\u00a8\u00fd\u00ec\u00f1^\u009d\u0095\u00f8\u0084\u00e5\u001f\u00ad\u0095\u008d\u00c9\u00cbH\u00efQ\u00c5bj\u00f0\u00ed\u00a1\u0011\u00a5gw\u00dd\bU\u00f4T8E\u00a6\u00c4\u00b0mS\u00f4\u009c\r9\u00a8\u00b9\u00a7j\u00df\n\u00c0\u00e9\u0095#\u00853\u00f8WRU\u00e6Q:#\u0096\u0091\u00f3\u00feh\u00bdWL\u00f4\u00ae\u00d2\u00d9b\u007f\u00e4\u0015cB\"U\u007fJ\u00c5\u00b0:\u0088@\t\u00ab\u00b6\u0001's]\u000f\u0004M\u00fb8\u00b7z\u00ba%\u00eb\u00f6\u00cb\u0091\b\u00f2j\u0011\u0015'\u00a4e\u00e0\u008e\u00c0[\u00afL\u0095O\t\u00cc\u00c4|c\u00b4\u00c5\u00b9\u00b0\u00fc\u00d7\u00eb\u0097\u00bf\u0002\u0096v\u00a0\u00d0\u00d1\u009a%S\u00ba\u00c4\u00d4\u00fdo(9\u008b\u009a\u009d\u0095\u00dc\u00c6FSh\u00cd\u000fu\u0094\u001c\u00cf/\u008a}<\u0085\"\u00cfW*\u00df-\u00e1\u00d4\u00b4\u00c8\u0016\u00a0\u000e\u0007\u009c\u00c9\u00b0@\u00eb(^\u009b\u00a3%\u00ae\u009f\u00c9\t\r\u0019F&[~\u00d3\u00b2.\u0007\"f\u00c3\u00e8\u00b0\u00bav\u0085\u0090\u0085-=H\u00e4\u00f9ARd\u00b9&%\u00e6@\u00cf\u00eeN\u009b#O\u0082\u009b\u00d6m\u009bLX\u0012\u0010O\u00cc\u00b6\u0012\u0092\u00f8'\b\u00ce&\u00a3Q\u00f7\u00a0\u00c1J\u0081\u00c3r\u00f1*\u00d9*\u0081\u00e9\u00df\u00f0k\u009c\u00d5\u00f4\u0013[\u0016\u00ad@\u00be\u00db\u00e8+|\u00c5'\u00f4\u00e2\u0015\u0094\u00c0\u00c9@\u0094\u00f0\u008b\u0088\u00e0\u008ajVB\u00c4\u00f7\u00f6s9ysC\u00a4\u000f\u00d8M\u00d2/\u0097\u00ff\u00f4>\u00ae\u00e9w5K1x\u00ba;=\u00e1\u00b2\u0097z\u0003-t\u007f{\u00e5\u0089\u00da\u00bbF,\u008f&\u0086\u0098\u00d5\u001at\u00f8\u00a6\u0082\u00f4#(\u0001\u00a2\u00be\u00b2\u00c3\u00f4\u007f3\u00ff\r\u00fe\u0016\u001fJ\u00e1\u00aas\u0095YH=i&c\u00c3\u00d1v\u0001\u00ca\u00f2\u00eb\u00a5\u00a9\u00a2z\u001b\u0086 v\u00a2(\u00d0\u00b1\u00df/oF\u00079\u009a\u0086I\u001a\u0000\u00d8\u0083\u001f\u008bJ|S\u0094\u009a\u0099\u00d3\u0004\u0085\u00c2-\u0011\u00d6H\u0017\u0004\u001d\u00fa5n\u007fkw8\u00c7\r\u0099\u0019\u00a0\u00feB\u00b2\u00feR\u00b6lxd>6Y@\u00fd\u00e3\u00f0\u0004\u00a8\u0097\u009b\u0015\u00db\u00d9\u00eb\u000e\u0012\u00e8\u00f6{\u0080p\u00dcKce\u00df\u00b7-\u000eqj\u00f2,\u0092~\"z\u00f6E\u0004\u00f98\u0015d\u00d9cC\u00f6\u00b8\u0002u\u00b3\u00ecg\u00ec\u00b4c@(\u00f0\u00f8~\u00fe\u00c4\u0002\u00f8\u009f\u00db\u0001\\\u00b2(\"t\u00f4\u001d\u0014\u00cb\u0016\u00c2\u00d9\u0007m\u00ff\u008b;!\u0019\u00158~\u00ab=N\u00dd\u0085nL8\u001e\u009c\u00d9\u00d6E\u001f\u00eaF\u00aaT\u00bd>\u000b\u00fb\u00d2[\u00ac\u00f6m\u0092.\u0003\u00dc\u00e7\u009d=e\u00b7\u00a3G\u00b1\u00ed)O\u0002<\u00eam\u00b8_i|\u0004,\u00de\u0018i\u00cfr\u00b4\u0086\u00bc2K:\u00c383\u0019\u00e5\u0005l\rp\u00dd\u00df;\u00ec\u00ae\u00e0\u00b8c\u00d5\u00ecHw)\u00f2\u0004G7\u00f0C\u00e5\u00f8\u00a6\u00b7\u00dd_\u00e0\u0099\u00d7\u00f5l\u001b\u00dd\u001b\u00f7``\u0010\u00c4\u008e\u00c3\u008c\u00f20`\OBFSTR\u0003\u00ecuP\u00cdN\u00b4\u00a5\u00e7\u00e7\u001a;m\u0003}\u00f4\u00189\u00b5x.\u00bf`[.\u0015+\u0093\\\u0012b\u00a0$\u00a9e\u0092.a\u0093Q\u0099\u00c94\u00c2\u00f1\u0013\u00f1s\u00ca\u0005\u008b\u008b\u00fc\u0018\u00c4\u0003\u00ac\u00f4\u008a\u00d2\u0089T\u009e\u00fe=\u000b\u009e\u00d2\u00a4\u00eaJ4\u00e4\u0084\u00ab\u00ea\r\u0092[\u00d0hx{\u00ec\u0018A\u00d6`p\u00ed\u00b7\u00c1\u00a7p\u00bdW\u009b\u0096dUpV!Q\u001foeu\u00ac0Xla\u00fa\u00da\u00f6x\u00a6\u00c6\"D%eH\u00c7\u00d9\u00c0\u00bbh\u0013-\u001a\u00c9\u0092\u008b%U\u0081B\u00db\u0089\u0082 t\u00bft\u00f0i\u0014\u00b1\u00ed\u0015\u00b7\u009d\u00d8\u00a1G(@\u0001\u00eae\u001e_\u0000\u00a1F \u00d7\u00de\r\u00e8K@3\u00f0\u0080\u00d93@\u0018\u0013\u00da\u0018\u00dc/W\u00c7[!\u00e6[_\u00c2\u0019@\u00f6\u00bb\u0099x\u0082\u00e5W\n\u00fe\u00ae\u00eb\u00d3\u00a0Zl\u00ec-\u0088]\u000f\u0000\u009d&+\u0015\u00a0\u0080\u0010\u00fa\u00b6\u00f2\u00aeN\u0013\u00c5L\u00d1\u0001\u0012\u00c9\u00aa\u009e^\u00dcH\u00ce\u00bdY\u00fa\u00e3\u0015J\u00d2\u00b0\u000fvM@\u0096\u00ed\u009e\u00f1\u0010\"_\u00a9E\u00e5\u00bc\u00a9\u00bc0b\u009b4\u00f0\u00c2\u00a6\u00cb\u00af\u00ce\u0017ua\u001fo\u00d2/\u0002\u000f\u00ae\u00ba\u00a6{a\u0096\u00fd\u00ba\u00ec<\u00a9\u00e6\u0019\u00c98K\u00aa^\u00a07\u0000\u009f\u00a0O\u0013\u0091\u00010\u00f2\u009d\u00e6_\u000f\u00ad\u00d6\u00fd_\u0099]$\u00d7K\u0011\u000b_\u00c4\u0087\u0082-\u0096b=\u00bdN\u00df\u00ab6$\u0016\u0014\u000f\u00fb\u00db\u00cf?\u00fd\u00c8\ToolSaver\u00e3yW'U\u00d7\u00d1@9q$=\u00edP\u00c7\u0002MCd\u0095\u00f8\u00b1\u00cd-\u009f\u0014\u0098\u0002\u00cc\u00c3\u00a9\u00d04\f\u00bc\b_{\u001d\u00db\u008f3\u001e>\u00b4L \u00eeq^8\u00fc\u00cb\u00e5\u00b0\u00a6\u0007\u0080\u00f1\u0013DMb\u00e8\u0088\u0099\n\u00f6\u00e7\u00f9\u00b2\u00b2";
                var6_7 = "\u00e9\u000bR\u00daB\u0085\u00e8F\u00e7\u00e9\u0001\u00a6\u00b4Y\u00b4\u00fe~\u0081\u00cd9O\u00b2\u00d4\u000b@Y\u009e\u00eb\u00b4UFN\u00a8T\u0014\u00c9\u0093\u00b9'\u00f6s\u008dj\u0007\u0006\u0086\u00ebT\u008dL\u00ea`\u00ae\u00bdO#\u00bc\u00e7\u0091l\u00e6\u0019\u00edO\u0081\u009e\u0081\u008dl\u00a9\u00d3\u0086R\r\u00ef\u00c3\u00c3\u00b8\u00db=(\u00d0\u00d0\u0011Af\u00e4\u00cb_\u0096\u00b6\u00a4t\u000f~\u00c8~hL^\u00fff\u0080L\u00b8T\u00f3l\u0011\u00f0\u00cc\u00c6+0\u00fc\u00a0 0~\u00feaH\u00d5\u00b2\u00fa\r\u00a1!\u001bP\u00bd\u008b%TO\u0013\u00e6j\u0095(4a6?S\u0089.\u0013!\u0094)\u00b9z\u00fc\u00bdb\u0090e\u00c6\u00cc\u00ec+5(\u000b\u0091\u0086\u00deL\u0015\u001a\u0087\u0016\u00a2j\u00be\u00e5;oVC\u0012\u00a9C\u001c\u00ea:\u00cdMkCk6n\u0018\u00a1\u0015Q/\u000e\u00f3\u00b0\u00e0\u00f9\u00d7?_<\n\u00e8\u00c4L*\u00bd\u00a2\u00af!\u008e\u00b8P\u00d0u\u00107\u008d\u001b\u00d5\u00d5\u00f95\u00ef\u0095k\u00d5\u00dcuBb\u00fd\u0016W\u00dcK\u00b0d\u00bc \u001c\u00d7\u008c\th4\u001cH SQ\u001d>\u000b\u00f3\u00a0\u0000\u00b7\u0010lN\u001eG\u00a3+n-\u00a2\u00c4\u001ed`\u000f7\u008cjDg\u0002T\r\u0016\u0087\r\u00cc(\u00b8\u000f0w\u00e5Q\u0013P\u000b\u00c7\u00e2\u00df\u0003\"\u00ef\u00cf\u0006\u00bbD\u0081\u00a6\u0082\t\u009e\u00cd;$\u0098K\u00ae\u00bc\u009d\u0099%~%#\u008f\u00e6l\n\u00d3s\u0001?JQh\u00a4\u001a\u008e\u00b4T\u00b3\u00a7\u00ae\u0017\u0016C5\u00e1\u0013\u00f9RlN\u00de\u0017\u0007p#v\u00cc.W\u00b1\u001d\u000b\u001d;o\u0015?z#Y}\u009a@0\u001b8Wv\u00b0\u001d\u00fb\u00b1\u0086@<\u00f4[\u00faw\u00eb\u00e5\u00be\u0097\u00b9j\u00aa:q\u001c\u0095\u00f4-\u0089\u00f0\u00f9=0\u00ce\u00e8\u00b2\u000e\u0002\u0015\u00fbG\u00f9\f.Z\u00ef=8\u00ef\u008b\u00cdRfl\t\u00dc\u00d9h\u00842\u0084|\u00e1@0\u0003f\u00ddP\u00076\b-f! Z\u00b1\u00f3\u00b8\u00d0%\u00f2\u0085\u00f3\u00b5P\u00d9Q\u00e30\u00ce\u000f6\u0004\u0017\u00ad\u00b6\u0012\u0097\u0092\u00a4\f'\u0091\u00a3\u00d1mu\u0000\u00e5\u0010\u00b3\u00a8\u00fb\u00da 0uK\u00de\u00b0\u008f\u008a\u00a4\u00b4\u00a0M\u0018:\u00bc\u00d0\u00ae\u0005\u0011\u00fa\u0080(\u00d1\u00c1?\u00e7\u00a2\u00da\r\u00e9\u008f\u00fa\u00cd\u00f4\u000f \u008b i\u001e\u00ba\u00d0\u001d\u00f0\b\u001fR\u0014\u00bbU/\u001f\u00d3\u00eb\u00f2\u00a8\u0099\u00c6\u00a5\u00c4\u008dG\u00c34&M\u00bbv\u0088\u00e9(\u0005\u00cb\u00f1\u0099\u00e9=\u0010.\u009b\u001b!\u00f8\u00e0\u00c2u\u008bi\u00b1\u00fd\u0097\u00b4f2~vo4g\u009e\u0096\u00f4\u00af+6\b\u0017\u009bx\u0006\u00e60|3G\u00f9\u00ddq\u00cf\u0010\u00f6\u00d9w1\u00b5.4\u00e5\u0018\u0001\u00d3\u00cfdk\u00e3B\u0083(\u00c5t\u00bd\u00ce\u00b2\u00ea\u00af\u00f5\u008b\u0086\u0006V\u00bf\f(-+\u00c4A$\u00c5\u00c9@\u00a2\u0086\u00fb\u00fc\u00a7\u00b6d\n(\"\u008e\u00d2X\u00bdB\u0096\u0017n;#z\u00c8\u0001\u0004\u007f\u008a\u00d7\u00d3\u0001\b]\u0093k\u00ee\u0088\u00ef\u0010H\u00e6\u00a4\u00e9\u00c0\u009b\u00ab5G\u00bc\u00f3\u00cc\u00f3\u0016\u00eb\u00bdJ\u00c8\u00b3M\u00a07\u00b7 \u00981\u00018\u00f0\u00b3\u00b1\u00a4\u0006\u0012&\u0011HQ\u00acaG\u00a8\n\u0098\u00ffN\u00d6-\u00a1\u00c2\u00d9\u009b&\u00a4D_\u00f3\u00e9` \u00aa\u001d\u00d3\u00de\u0016\u00a5\u00bd\u00d2\u00c5}\u009e\u000fTu\u00b6\u00e2K\u00ba\u00cd\u00b8\u00df/\u00f9X >e+\u00fc\u001fa>\u00df\u00b5a\u0099Jti\u00d6ea\u00b20\u00c1\u00f2\u00eb\u00ee\u00b5PX0\u00c5G\u00ee}\u001a(M\u00df\u0085\u0091\u00ed\u0002\u007f/\u0091QXi\u0097aXW\u00d3\u00f5\u0083\u0005\t\u00ca\u0018\u00f0'\u00e3\b\u0005d\u0019\u000e\u00af\u00c7\u0093\u0089\u0000s\u00ed\u00d1]@\u00d5U\u00a3\u0091=#G\u00d0<\bkVu`\u008a\u00d6\u00e1\u0013t-w\"\u00c9\u00a6\u009d3\u0097(\u0006&;z\u00c8\u00adY\u00bf\u00bd\u00cf&(\u00e22\u00b8\u00f9o\u009c\u0018`\u001a\u00e5\u00c7Z\u00a5\u00f9h\u00c9\u00c3\u0015\u0084\b_\u0018\u0094\u00f9(\u0010\u00ca{A\u007f\u00c9o\u009d\OBFSTR|x|pl\u00c90y\u000eaL\u00be\u0085t\u00d8#\u00f0x\u00b82\r\u00fe\u00aa5\u00c4Yk5\u0089]P\u0094`\u001a\u00bc\u00ad\u00bdo'\u000by\u0005D\u0085\u00cc\u009f\u001d\u00e9s\r\u008bd\u0019\u00db\u0081\u0095\\\u0002\u00aa\u0090\u0006\u00b0\u00868|`\u00bc@W\"\u00ea\u00f4\u0096(\u00a3)\u001b\u00efa?~\u00f6\u00b5\u0092O\u00f6\u0099\u008f1\u0012\u0096\u00eb\f\u00e0h\u001d\u00fd\u000ejr\u009c+>\u00b8\u00a7\u00e9\u00a3\u00d6r\u00fbx0\u008bY-\u00c9\u00ed\u00bc\u00eb\u0083\u0011\u0012\u0011\u00c1\u0011\u00a3\u00ce\u00f0\u00db\u00dd\u0091\u00b71\u00ed\u00bcM\u00b52\u00b8\u0082\u00fe\u0019\u0016\u00caM\u00b0 \u0086[x1\u00c5X\u00f5\u0019rB\u001e\u001a\u00da(\u000fZJU\u0092T\u00d0\u0010v\u00f8R\u0084\u0089\u0003?A\u00b6\u0084\u00a3\u001d\u00b3B\u00f0Ox\u009a`\u00cb|U\u001c\u00fd\u00e3\u00aaWw\u00e7\u00e9;\u00f28\u00ea1s\u00cb\u00a3\u00e2\u00a6\u0017>U3q\u001d\u00f8\u00cb\u00e9\u0083\u00ea\u00b8f\u00c4\u0083\u0092\u0081\"\u0083\u00c5\u0092\u0081\u00a4\u0086\u00dch\u00c6\u00a6z\u00b3\u00cf\u0016\u00f0t\u00ebe\u0087H\u00c6?{G\u00ca\u0013\u00ce\u0086\u008f\u00d9\u00b7\u00101\u00f9\u00aaG\u00aeH\u0097\u0090jY\u00c5\u00c7V\u0005\u0006*H\u008c`o_X\u0094\u009f&\u00cf\u0087\u00eb#\u00a4\u0007\u000fX;{\u00af@\u0095\u00de\u00dd+\u00d0\b7\u000f\u001f\u0088f[\u00c7\u00d1\u0083f\u00e6\u00b9\u00fb\u0011\u00ed\u00ffl\u00002\u00dcF\u00d0\u00aa\u007fL\"G\u008c\u0011\u00e9\u00ff\u00b6js\u00b0\u00ec\u0084&\u00edj\u00a9/m\u00b4\rYPK\u00a3\u00cd1\u00d5\u009c\u00893\u00b9i\u0090f\u00ad\u00c8\u0088:\u00c8/\u00fd\u0086\u0085\u00d9\f\u00841.\u00f5\u00cf\u00a2\u00b0\u0091&\u0007\u00e2Y\u00ff\u0006]g\u00d2\u00caT8@\u00d2\u00ec\u0082|\u00b4T\u00b0n\u00bc\u00f5\u00d9\u00d9\u00c5\"D\u001a\u0091\u00cdre\u00d7\u001bn{\u00a2U\u00a0\u0013\u00b7\u00dd\u00eb\u008f\u00aeQLW\u0010\u00cb\u00e4y\u0096\u0092\u001d\u0091e\u00c7\u00f9S\u00a4+\u00e0\u0082C \u0099\u00e8\u00ecW\u0082\u00fa%\u0088\u0015N\u0018 \u00f1zf\u00c1\u0098\u00e7/S\u0080\u009f;\u009d\u0099\u0091k\u00de\u00aa\u0092`\u00f3(\u008c\u0007u\u00a8\u00f5_\u001c\u0090\u008c'L\u00f6\u00c3P\u00ca\r\u0084\u0019oG1%|\u0098\u00f1\u0013\u008d\u00b0\u00eb\u00ee\u0012u\u008e\u00c2\u00c0g\u00d8\u00ac}WatermarkWidget j\u00ef\u00c1\u001aHm\u009b\u00caK.\u0095\u00e16\u001a\u00afx\u00cf\u00da[\u00b06\u00b4\u00ddp\u00b5\u00bd\u00ba4EO|6PF\u00eev!\u00cd!\f\u0001Q\u007f\u008c\u0081{\u00cb\u00d4P\u0011\u0089\t\u008fY\u00e6\u00c7\u0012=\u00e7n\u00fc>\u00ee\u00e9<1\u00c1\u00955\u00e0\u0015\u00b9)I\u00f8(\u00cf\u00ce\u00bd\u00e50\u00a5\u0096V\u00d1\u00a1_\u00948trD\u00ff\u00db\u00e8\u00dc\u0087\u00e1\u00b5w\u00f4?\u00a20\u0099Rn\u0007\u0084\u00d5\u00b5<w(#\u008a\u00de\u00b7\u0086\u00f4\u00f7q\u00cbZ\u00ea\u0081}\u00fd\u00d0\u009f'\u00ed\u00ce*\u00fe\u00f5w:.\u0089\u00f2o1otE\u00b9\u0012F\u0006\u00bf\u0094(\u00ecP/\u000f\u00f2\u00af\u0083\u00d0\u008e*j|_\u0005\u00fb\u00aev\u00c6(\u00e96\u001a\u00e2\u00b2\\\u00d9\u00bc\u00dcv\u00a7\u0011vS\u00f3\u00bc\u00f0\u00d9\u0096\u0001\r\n\u000fK&\u00b7\u00db\u0017\u008e\u0016\u0007)m\u00b1OR\fg\u00ab\u0003\u00f5J\u001b\u00c0\u00be\u0002\"\u00a5B\u0010\u00a7?\u00c8g]\u00c8\u008f\u0019i\u00b4\u0003n\u00b90\u0003\u00bfcj\u0083J\u00ad\u008e\u0081h\u000fv\"1nO\u00b5\u0093\u0090,E(\u00ab\u00e5\u0003\u00f2\u000f1\\z\u0095\u0099\u00b7$\u00f6\u00f1\u00b2\u001e\u00f256\u00e5&\u00a5'u\u00cd\u00ea0~;\u0088\u0011\u0013\u00f8\u00a3_\u00a2\u00c3\u009a\\\u00f6F;Xr\u00f8\u0006\u008f\u00efKu\u00df\"s\u008c\u00d9\u001fP\u00f9/\u00fe\u00a1\u00e1\u0099\u009b)4x\u00e5\u000ed\u0093r\u00fb#|@W\u00f8:\u00faqCF\u00efV\u0018\u0083~G\u00af\u00145ig<\u000bH\u00f2q\u00b0\u00c9\u00ab.[\u001f\u00e6C\u0019\u00ed\u008d\u0017[\u00c1\"9o\u00bdG\u00a5-T\u00d7\u00a8Z%q\bT\u00c2AYC\u0002\u00e5\u0087h)\u0087\u007f\u00a60^\u0085\u00a2ktl\u00aa\u001a \u00bf\u0081/\u00f4\u00e69\u0098E\u00ef\u00be\u00c5J-G(\u00dd\u00fd'\u0093\u00d5D\u00c4Z\u00f6\u00d7\u000b\u00f5\u0085\u00f8\u00f12\u00a7d\u0082\u00ff]\u0007\u008fg@\u00d8\u00a6\u008d\u0014Z\u0016{\\z\u00c8\u00d8\u00ea\u0082\u00f1K\u001e,\r\u001f\u0004^sPG\u008b\u0000k\u00ef\u0003\u00d6\u009c\u0099s\u00ae\u00d5\u00cd\u00cb\u00a6\u00e0\u009d\u00b35[\u0004\u0094\fP\u00e1z\u0089\u00e3\u00dc\u00af\u00ba0;\u00c1,\u0001\u001ed\u009b\u00baM@\u00b9HIi\u00bcq\u00bb\u000b\u0093\u00f8\u0004M\u0094\f\u0092\u0083\u00e7n\u00b9\u001a\u0013zW\u0017iu\u00c5L\u001bDs\u000e eIk`\u0090o\u00bf\n\u00c6\u00a4B{\u00bb\u00a4\u0082\u00f2W\u00d1\u00ca\u0017o\u00b7\u00e4\u00a4\u009b\u0083\u00e6^f\u001a\u00ddPn\u00e4\u0091:\u00b6\u009d\u001c8^dE\u00c8[\u00e3\u00a8.Lo\u00fa!U]\u00a7\u00a3|\u0016L\u00ad\u0006\u00cf\u00cb/\u009e\u00d28\u00ce\u00ac\u00d1\u0099\OBFSTR\f\u00c9J\"\u00cb\u001f\u0087jD\u00f8 \u009ff\u00f3&\u0011\u009b\u008d\u00db\u00aa@\u00c4\u00ba\u0099CU\u00ba\u00f2\u0096t4\u00dc~\u0094y;\u00ab w8\u0004\u0091s\u00ffD\u00d0\u00f6\u00eeB]\u0017\u00b4\u00a1\u00c4\u00cd\u00a4\u001b y\u00e4r\u00ba\u00d3y_A\u00c3z\u0099P\u00b6\u00a3 \u00b9tw\u00f7\u009fY\u00c0\u00ef\u001e\u00b3\u00fb|\u001e\u00e4\u00c5-\u00cb\u0000k\u00df\u00e2\u00bd\u00d5(x\u00b9(\u000b.VU\u00ac\u0084\u000b\u00a9W\u008d\u00e6`\u00d0\u00fa\u00cb\u00e6m\u00ab\u00cb\u00cc}\u00f6\u0096\u00baP\u00d4\u00f7\u00edZg/\u00ac\u008a\u00df\"]P\u0010\u001d\u00e1\u00c2\u00cd\u00fce\u0007,\u00b4JB\u0085\u00fc\u00e0\u0085\u000e@\u00c0\u0013r\u00aaJ\u00bb\u00de\u00d4\u00c3\u00b6\"N\u0001%\u00d4\u00cfq\u0006[i\u00f3 \u0084t\u00b9F\u00bb\u008c\u008f1u\u00d8-\u00f0\u00bafh \u00b8\u00b2\u00a9]B\u00e5\u00ce>7\u00f3\u000b\u00eeU\u00dab1#V>\u0081=\u000fk~\u0005\u00ea S!\u001a\u0006*L\u0001\u00ae\u0099{I\u00d0-\u00f8\u00f5\u0012\u00d7\u00c5\u0019z\u00c0\u00e6\u00eb\u00c4\u00f2\u00c0NE\u00fa3\u00abo@\u00c5\u00b3:\u00dc\u00db\u00d8iVT\u0003\u000f\u0084\u0090\u0081\u00b3[\u0002\u00b6\u00ce\u0092\u0096\u0004\u0087\u00f1v\u00c2\u0085j\u0083\u00f7\u0004\u00ff\u0083\u00e6$\u008a9\u0014M(?\u00c3\u00dd\u00ae\u007f\u0082&'\u00a5i\u0098\u009bL\u0082\u0096'}\u0080\u00b1>+\u009ae\u00c1Hk\flB\u0006)Q\u009e\u009eZ\u00f2\u0083\u00e5RS\u00e3\u0004<\u0099\u0019\u008b\u0080\u0099\u0005\u00cfk\u009d6\u00e7d\u00d9\u00aa\u00d9\u0092;{Q\u00b0p\u0017d\u0003=D\u00b4\u00bc\u00fa}'\u00e2\u00b7?G\u0010m\u0083\u0084(\u0018ur\u00e2C\u00d4\u00de\u0000\u00bf\u009c\u00cc\u0091q\u00fc(\u0013\f\OBFSTR\u00d7e\u00a8\u00fd\u00ec\u00f1^\u009d\u0095\u00f8\u0084\u00e5\u001f\u00ad\u0095\u008d\u00c9\u00cbH\u00efQ\u00c5bj\u00f0\u00ed\u00a1\u0011\u00a5gw\u00dd\bU\u00f4T8E\u00a6\u00c4\u00b0mS\u00f4\u009c\r9\u00a8\u00b9\u00a7j\u00df\n\u00c0\u00e9\u0095#\u00853\u00f8WRU\u00e6Q:#\u0096\u0091\u00f3\u00feh\u00bdWL\u00f4\u00ae\u00d2\u00d9b\u007f\u00e4\u0015cB\"U\u007fJ\u00c5\u00b0:\u0088@\t\u00ab\u00b6\u0001's]\u000f\u0004M\u00fb8\u00b7z\u00ba%\u00eb\u00f6\u00cb\u0091\b\u00f2j\u0011\u0015'\u00a4e\u00e0\u008e\u00c0[\u00afL\u0095O\t\u00cc\u00c4|c\u00b4\u00c5\u00b9\u00b0\u00fc\u00d7\u00eb\u0097\u00bf\u0002\u0096v\u00a0\u00d0\u00d1\u009a%S\u00ba\u00c4\u00d4\u00fdo(9\u008b\u009a\u009d\u0095\u00dc\u00c6FSh\u00cd\u000fu\u0094\u001c\u00cf/\u008a}<\u0085\"\u00cfW*\u00df-\u00e1\u00d4\u00b4\u00c8\u0016\u00a0\u000e\u0007\u009c\u00c9\u00b0@\u00eb(^\u009b\u00a3%\u00ae\u009f\u00c9\t\r\u0019F&[~\u00d3\u00b2.\u0007\"f\u00c3\u00e8\u00b0\u00bav\u0085\u0090\u0085-=H\u00e4\u00f9ARd\u00b9&%\u00e6@\u00cf\u00eeN\u009b#O\u0082\u009b\u00d6m\u009bLX\u0012\u0010O\u00cc\u00b6\u0012\u0092\u00f8'\b\u00ce&\u00a3Q\u00f7\u00a0\u00c1J\u0081\u00c3r\u00f1*\u00d9*\u0081\u00e9\u00df\u00f0k\u009c\u00d5\u00f4\u0013[\u0016\u00ad@\u00be\u00db\u00e8+|\u00c5'\u00f4\u00e2\u0015\u0094\u00c0\u00c9@\u0094\u00f0\u008b\u0088\u00e0\u008ajVB\u00c4\u00f7\u00f6s9ysC\u00a4\u000f\u00d8M\u00d2/\u0097\u00ff\u00f4>\u00ae\u00e9w5K1x\u00ba;=\u00e1\u00b2\u0097z\u0003-t\u007f{\u00e5\u0089\u00da\u00bbF,\u008f&\u0086\u0098\u00d5\u001at\u00f8\u00a6\u0082\u00f4#(\u0001\u00a2\u00be\u00b2\u00c3\u00f4\u007f3\u00ff\r\u00fe\u0016\u001fJ\u00e1\u00aas\u0095YH=i&c\u00c3\u00d1v\u0001\u00ca\u00f2\u00eb\u00a5\u00a9\u00a2z\u001b\u0086 v\u00a2(\u00d0\u00b1\u00df/oF\u00079\u009a\u0086I\u001a\u0000\u00d8\u0083\u001f\u008bJ|S\u0094\u009a\u0099\u00d3\u0004\u0085\u00c2-\u0011\u00d6H\u0017\u0004\u001d\u00fa5n\u007fkw8\u00c7\r\u0099\u0019\u00a0\u00feB\u00b2\u00feR\u00b6lxd>6Y@\u00fd\u00e3\u00f0\u0004\u00a8\u0097\u009b\u0015\u00db\u00d9\u00eb\u000e\u0012\u00e8\u00f6{\u0080p\u00dcKce\u00df\u00b7-\u000eqj\u00f2,\u0092~\"z\u00f6E\u0004\u00f98\u0015d\u00d9cC\u00f6\u00b8\u0002u\u00b3\u00ecg\u00ec\u00b4c@(\u00f0\u00f8~\u00fe\u00c4\u0002\u00f8\u009f\u00db\u0001\\\u00b2(\"t\u00f4\u001d\u0014\u00cb\u0016\u00c2\u00d9\u0007m\u00ff\u008b;!\u0019\u00158~\u00ab=N\u00dd\u0085nL8\u001e\u009c\u00d9\u00d6E\u001f\u00eaF\u00aaT\u00bd>\u000b\u00fb\u00d2[\u00ac\u00f6m\u0092.\u0003\u00dc\u00e7\u009d=e\u00b7\u00a3G\u00b1\u00ed)O\u0002<\u00eam\u00b8_i|\u0004,\u00de\u0018i\u00cfr\u00b4\u0086\u00bc2K:\u00c383\u0019\u00e5\u0005l\rp\u00dd\u00df;\u00ec\u00ae\u00e0\u00b8c\u00d5\u00ecHw)\u00f2\u0004G7\u00f0C\u00e5\u00f8\u00a6\u00b7\u00dd_\u00e0\u0099\u00d7\u00f5l\u001b\u00dd\u001b\u00f7``\u0010\u00c4\u008e\u00c3\u008c\u00f20`\OBFSTR\u0003\u00ecuP\u00cdN\u00b4\u00a5\u00e7\u00e7\u001a;m\u0003}\u00f4\u00189\u00b5x.\u00bf`[.\u0015+\u0093\\\u0012b\u00a0$\u00a9e\u0092.a\u0093Q\u0099\u00c94\u00c2\u00f1\u0013\u00f1s\u00ca\u0005\u008b\u008b\u00fc\u0018\u00c4\u0003\u00ac\u00f4\u008a\u00d2\u0089T\u009e\u00fe=\u000b\u009e\u00d2\u00a4\u00eaJ4\u00e4\u0084\u00ab\u00ea\r\u0092[\u00d0hx{\u00ec\u0018A\u00d6`p\u00ed\u00b7\u00c1\u00a7p\u00bdW\u009b\u0096dUpV!Q\u001foeu\u00ac0Xla\u00fa\u00da\u00f6x\u00a6\u00c6\"D%eH\u00c7\u00d9\u00c0\u00bbh\u0013-\u001a\u00c9\u0092\u008b%U\u0081B\u00db\u0089\u0082 t\u00bft\u00f0i\u0014\u00b1\u00ed\u0015\u00b7\u009d\u00d8\u00a1G(@\u0001\u00eae\u001e_\u0000\u00a1F \u00d7\u00de\r\u00e8K@3\u00f0\u0080\u00d93@\u0018\u0013\u00da\u0018\u00dc/W\u00c7[!\u00e6[_\u00c2\u0019@\u00f6\u00bb\u0099x\u0082\u00e5W\n\u00fe\u00ae\u00eb\u00d3\u00a0Zl\u00ec-\u0088]\u000f\u0000\u009d&+\u0015\u00a0\u0080\u0010\u00fa\u00b6\u00f2\u00aeN\u0013\u00c5L\u00d1\u0001\u0012\u00c9\u00aa\u009e^\u00dcH\u00ce\u00bdY\u00fa\u00e3\u0015J\u00d2\u00b0\u000fvM@\u0096\u00ed\u009e\u00f1\u0010\"_\u00a9E\u00e5\u00bc\u00a9\u00bc0b\u009b4\u00f0\u00c2\u00a6\u00cb\u00af\u00ce\u0017ua\u001fo\u00d2/\u0002\u000f\u00ae\u00ba\u00a6{a\u0096\u00fd\u00ba\u00ec<\u00a9\u00e6\u0019\u00c98K\u00aa^\u00a07\u0000\u009f\u00a0O\u0013\u0091\u00010\u00f2\u009d\u00e6_\u000f\u00ad\u00d6\u00fd_\u0099]$\u00d7K\u0011\u000b_\u00c4\u0087\u0082-\u0096b=\u00bdN\u00df\u00ab6$\u0016\u0014\u000f\u00fb\u00db\u00cf?\u00fd\u00c8\ToolSaver\u00e3yW'U\u00d7\u00d1@9q$=\u00edP\u00c7\u0002MCd\u0095\u00f8\u00b1\u00cd-\u009f\u0014\u0098\u0002\u00cc\u00c3\u00a9\u00d04\f\u00bc\b_{\u001d\u00db\u008f3\u001e>\u00b4L \u00eeq^8\u00fc\u00cb\u00e5\u00b0\u00a6\u0007\u0080\u00f1\u0013DMb\u00e8\u0088\u0099\n\u00f6\u00e7\u00f9\u00b2\u00b2".length();
                var3_8 = 80;
                var2_9 = -1;
lbl23:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_9;
                    ReflectionUtil156 = var4_6.substring(Internal36, Internal36 + var3_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = ShaderManager.a(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    var4_6 = "*\u00d1\u00fcH\u009c\u00a0;$\u00bdU\u009cW\u00fa\u00b4cg\u0005\u00cb\u00c2[\u00a9\u00a7\u0011lvr5\u008d\u00b2\u00f3\u00b7)\u0012\u00ef\u0004S\u009co4\u0092\u00c1\u00c7\u001f\u00e6\u0085\u008dC\u00af\u00f1:\u00d2\u00e1\u009f/\u0098\u009d\u0010mT\u00a5\u00ba\u0005H\u00d5\u001bf\u00ca\u00c2\u009d\u00f9r'\u00b6";
                    var6_7 = "*\u00d1\u00fcH\u009c\u00a0;$\u00bdU\u009cW\u00fa\u00b4cg\u0005\u00cb\u00c2[\u00a9\u00a7\u0011lvr5\u008d\u00b2\u00f3\u00b7)\u0012\u00ef\u0004S\u009co4\u0092\u00c1\u00c7\u001f\u00e6\u0085\u008dC\u00af\u00f1:\u00d2\u00e1\u009f/\u0098\u009d\u0010mT\u00a5\u00ba\u0005H\u00d5\u001bf\u00ca\u00c2\u009d\u00f9r'\u00b6".length();
                    var3_8 = 56;
                    var2_9 = -1;
lbl37:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_9;
                        ReflectionUtil156 = var4_6.substring(EnumHolder137, EnumHolder137 + var3_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_4[var5_5++] = ShaderManager.a(var8_10).intern();
                    if ((var2_9 += var3_8) < var6_7) {
                        var3_8 = var4_6.charAt(var2_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var0_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        ShaderManager.d = var7_4;
        ShaderManager.f = new String[69];
        ShaderManager.S = new ShaderManager();
        ShaderManager.I = new ArrayList<E>();
        3193643989497796327L ^ var9;
        ReflectionUtil157 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withUniform("VertexUBO", UniformType.UNIFORM_BUFFER).buildSnippet();
        8865950613233393535L ^ var9;
        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "buildSnippet(...)");
        ShaderManager.T = ReflectionUtil157;
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        5654211527233811596L ^ var9;
        4252311695163660627L ^ var9;
        6884524965826158468L ^ var9;
        1085202222522924513L ^ var9;
        6884524965826158468L ^ var9;
        689955043003834098L ^ var9;
        7806278584935056382L ^ var9;
        5803961086334717780L ^ var9;
        RenderUtil08 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/default")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/default/default.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        6147506698531164701L ^ var9;
        Intrinsics.checkNotNullExpressionValue(RenderUtil08, "build(...)");
        ShaderManager.Y = ShaderManager.S.D(RenderUtil08);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        4002272725191431899L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        6687857347072174399L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        ItemUtil10 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/camouflage")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/camouflage/camouflage.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(ItemUtil10, "build(...)");
        ShaderManager.m = ShaderManager.S.D(ItemUtil10);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        21693407614352356L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        6780618054638488660L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v10 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/doubleglow")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/doubleglow/doubleglow.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v10, "build(...)");
        ShaderManager.q = ShaderManager.S.D(v10);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        1041528020140840503L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        7560908429341290839L ^ var9;
        6670899887893680768L ^ var9;
        3794172557213406887L ^ var9;
        35288874181402324L ^ var9;
        v11 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/mirror")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/mirror/mirror.fsh")).withSampler("Sampler0").withSampler("Sampler1").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v11, "build(...)");
        ShaderManager.y = ShaderManager.S.D(v11);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        7026237372113983098L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        4630048903434880482L ^ var9;
        6670899887893680768L ^ var9;
        4138089210035040311L ^ var9;
        35288874181402324L ^ var9;
        v12 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/bloom")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/bloom/bloom.fsh")).withSampler("Sampler0").withSampler("Sampler1").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v12, "build(...)");
        ShaderManager.i = ShaderManager.S.D(v12);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        9105194492791556149L ^ var9;
        6884524965826158468L ^ var9;
        4075636089142384530L ^ var9;
        6884524965826158468L ^ var9;
        7875030167840149927L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v13 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/multidefault")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/multidefault/multidefault.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/multidefault/multidefault.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v13, "build(...)");
        ShaderManager.U = ShaderManager.S.D(v13);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        8559737016518193252L ^ var9;
        6884524965826158468L ^ var9;
        6402549300323594844L ^ var9;
        6884524965826158468L ^ var9;
        8899754384388271998L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v14 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/lines")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/lines/lines.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/lines/lines.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v14, "build(...)");
        ShaderManager.L = ShaderManager.S.D(v14);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        3774683197497891129L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        7937497131595082672L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v15 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/kawase/downscale")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/kawase/downscale.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v15, "build(...)");
        ShaderManager.r = ShaderManager.S.D(v15);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        1619362380362922170L ^ var9;
        6884524965826158468L ^ var9;
        3026996918944054143L ^ var9;
        6884524965826158468L ^ var9;
        6483958405696758103L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v16 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/post/kawase/upscale")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/post.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/post/kawase/upscale.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v16, "build(...)");
        ShaderManager.C = ShaderManager.S.D(v16);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        8314447260250598579L ^ var9;
        6884524965826158468L ^ var9;
        7634600276426250991L ^ var9;
        6884524965826158468L ^ var9;
        2201967949046798416L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v17 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/rect/textured")).withVertexFormat(VertexFormats.POSITION, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/textured_rect.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/textured_rect.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v17, "build(...)");
        ShaderManager.G = ShaderManager.S.D(v17);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        4875577111645116785L ^ var9;
        6884524965826158468L ^ var9;
        1896031426317317771L ^ var9;
        6884524965826158468L ^ var9;
        134203970288989496L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v18 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/rect/blurred")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/blurred_rect.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/blurred_rect.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v18, "build(...)");
        ShaderManager.g = ShaderManager.S.D(v18);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        5716550236514610370L ^ var9;
        6884524965826158468L ^ var9;
        6594695753033879056L ^ var9;
        6884524965826158468L ^ var9;
        3261139292116791286L ^ var9;
        6670899887893680768L ^ var9;
        35288874181402324L ^ var9;
        v19 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/rect/blurred")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/blurred_rect.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/blurred_rect.fsh")).withSampler("Sampler0").withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(true).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v19, "build(...)");
        ShaderManager.X = ShaderManager.S.D(v19);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        2053187257002882048L ^ var9;
        6884524965826158468L ^ var9;
        5476786210590055846L ^ var9;
        6884524965826158468L ^ var9;
        3064676589686368708L ^ var9;
        35288874181402324L ^ var9;
        v20 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/rect/rect")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/rect.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/rect/rect.fsh")).withUniform("UBO", UniformType.UNIFORM_BUFFER).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v20, "build(...)");
        ShaderManager.s = ShaderManager.S.D(v20);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        8465135726200083946L ^ var9;
        6884524965826158468L ^ var9;
        3638046659506665135L ^ var9;
        6884524965826158468L ^ var9;
        9167735564363020092L ^ var9;
        6670899887893680768L ^ var9;
        v21 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v21, "build(...)");
        ShaderManager.E = ShaderManager.S.D(v21);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        8147247267111683551L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v22 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v22, "build(...)");
        ShaderManager.o = ShaderManager.S.D(v22);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        1712558684922168459L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v23 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture_cull")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(true).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v23, "build(...)");
        ShaderManager.e = ShaderManager.S.D(v23);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        2517935319325735135L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v24 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture_cull_depth")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST).withDepthWrite(true).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v24, "build(...)");
        ShaderManager.u = ShaderManager.S.D(v24);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        199421023203336306L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v25 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture_alt_blend")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.LIGHTNING).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v25, "build(...)");
        ShaderManager.n = ShaderManager.S.D(v25);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        378838661821684867L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v26 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture_alt_blend_depthtest")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.LIGHTNING).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v26, "build(...)");
        ShaderManager.p = ShaderManager.S.D(v26);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        5909530409328299714L ^ var9;
        6884524965826158468L ^ var9;
        2331557265643044049L ^ var9;
        6884524965826158468L ^ var9;
        1913327845710221749L ^ var9;
        6670899887893680768L ^ var9;
        v27 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/colored_texture_alt_blend_2")).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/colored_texture.fsh")).withSampler("Sampler0").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(new BlendFunction(SourceFactor.ZERO, DestFactor.ONE_MINUS_SRC_COLOR, SourceFactor.ONE, DestFactor.ZERO)).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v27, "build(...)");
        ShaderManager.V = ShaderManager.S.D(v27);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        4002002551378610503L ^ var9;
        6884524965826158468L ^ var9;
        2052235941553183420L ^ var9;
        6884524965826158468L ^ var9;
        2820677122467226307L ^ var9;
        v28 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color_alt_blend_depth")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST).withDepthWrite(true).withBlend(BlendFunction.LIGHTNING).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v28, "build(...)");
        ShaderManager.c = ShaderManager.S.D(v28);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        6874491009759787123L ^ var9;
        6884524965826158468L ^ var9;
        6784659076569684823L ^ var9;
        6884524965826158468L ^ var9;
        2131283796232256295L ^ var9;
        v29 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v29, "build(...)");
        ShaderManager.D = ShaderManager.S.D(v29);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        3798201289198223764L ^ var9;
        6884524965826158468L ^ var9;
        6784659076569684823L ^ var9;
        6884524965826158468L ^ var9;
        2131283796232256295L ^ var9;
        v30 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color_depth")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v30, "build(...)");
        ShaderManager.z = ShaderManager.S.D(v30);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        1070152915481124322L ^ var9;
        6884524965826158468L ^ var9;
        6784659076569684823L ^ var9;
        6884524965826158468L ^ var9;
        2131283796232256295L ^ var9;
        v31 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color_no_blend")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withoutBlend().withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v31, "build(...)");
        ShaderManager.Q = ShaderManager.S.D(v31);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        86228098783929785L ^ var9;
        6884524965826158468L ^ var9;
        6784659076569684823L ^ var9;
        6884524965826158468L ^ var9;
        2131283796232256295L ^ var9;
        v32 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color_lines")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.DEBUG_LINES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.TRANSLUCENT).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v32, "build(...)");
        ShaderManager.v = ShaderManager.S.D(v32);
        var13_11 = new RenderPipeline.Snippet[]{ShaderManager.T};
        6884524965826158468L ^ var9;
        3574746504817125415L ^ var9;
        6884524965826158468L ^ var9;
        6784659076569684823L ^ var9;
        6884524965826158468L ^ var9;
        2131283796232256295L ^ var9;
        v33 = RenderPipeline.builder((RenderPipeline.Snippet[])var13_11).withLocation(ReflectionUtil77.o(var11Fixall, "catlean", "program/default/pos_color_lines_alt")).withVertexFormat(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.DEBUG_LINES).withVertexShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.vsh")).withFragmentShader(ReflectionUtil77.o(var11Fixall, "catlean", "shaders/core/default/pos_color.fsh")).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withBlend(BlendFunction.LIGHTNING).withCull(false).build();
        7514093136591382981L ^ var9;
        Intrinsics.checkNotNullExpressionValue(v33, "build(...)");
        ShaderManager.K = ShaderManager.S.D(v33);
    }

    public static void y(String string) {
        b = string;
    }

    public static String O() {
        return b;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B61;
        if (f[n11] == null) {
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
                throw new RuntimeException("su/catlean/ShaderManager", exception);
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
            ShaderManager.f[n11] = ShaderManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

