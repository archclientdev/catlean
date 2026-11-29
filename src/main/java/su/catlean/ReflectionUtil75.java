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
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class ReflectionUtil75 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public static final MutableText X(long a10, @NotNull MutableText $this$applyFormatting, @NotNull String addition, @NotNull Formatting formatting) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$applyFormatting, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5401AEAE4A927L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069AED6003263E5L ^ a10))));
        Intrinsics.checkNotNullParameter(formatting, (String)((Object)ReflectionUtil75.a("i", (int)14272, (long)(0x4D6D680E1CA4EDC1L ^ a10))));
        MutableText mutableText = $this$applyFormatting.append((Text)Text.literal((String)addition).formatted(formatting));
        Intrinsics.checkNotNullExpressionValue(mutableText, (String)((Object)ReflectionUtil75.a("i", (int)26292, (long)(0x24298806E1D2BCB0L ^ a10))));
        return mutableText;
    }

    @NotNull
    public static final MutableText s(long a10, @NotNull MutableText $this$black, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x67DA1064B504L;
        Intrinsics.checkNotNullParameter($this$black, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C55D1AC8833316L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069B3D62255F9D4L ^ a10))));
        return ReflectionUtil75.X(l10, $this$black, addition, Formatting.BLACK);
    }

    @NotNull
    public static final MutableText e(int a10, @NotNull MutableText $this$green, short a11, @NotNull String addition, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5A952185CC22L;
        Intrinsics.checkNotNullParameter($this$green, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C56055F9624A30L ^ l10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x10698E9913B480F2L ^ l10))));
        return ReflectionUtil75.X(l11, $this$green, addition, Formatting.GREEN);
    }

    @NotNull
    public static final MutableText r(@NotNull MutableText $this$white, long a10, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x604AC6362D4CL;
        Intrinsics.checkNotNullParameter($this$white, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C55A8A1ED1AB5EL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069B446F407619CL ^ a10))));
        return ReflectionUtil75.X(l10, $this$white, addition, Formatting.WHITE);
    }

    @NotNull
    public static final MutableText Q(long a10, @NotNull MutableText $this$gray, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x4C445B1FB243L;
        Intrinsics.checkNotNullParameter($this$gray, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5768483F83451L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x10699848692EFE93L ^ a10))));
        return ReflectionUtil75.X(l10, $this$gray, addition, Formatting.GRAY);
    }

    @NotNull
    public static final MutableText y(@NotNull MutableText $this$aqua, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1CEF63F89917L;
        Intrinsics.checkNotNullParameter($this$aqua, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5262FBB1F1F05L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069C8E351C9D5C7L ^ a10))));
        return ReflectionUtil75.X(l10, $this$aqua, addition, Formatting.AQUA);
    }

    @NotNull
    public static final MutableText g(@NotNull MutableText $this$darkBlue, short a10, short a11, @NotNull String addition, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x7E973EC786D1L;
        Intrinsics.checkNotNullParameter($this$darkBlue, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C54457E62000C3L ^ l10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069AA9B0CF6CA01L ^ l10))));
        return ReflectionUtil75.X(l11, $this$darkBlue, addition, Formatting.DARK_BLUE);
    }

    @NotNull
    public static final MutableText m(@NotNull MutableText $this$darkGreen, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x51B7B5CAFF00L;
        Intrinsics.checkNotNullParameter($this$darkGreen, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C56B776D2D7912L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x106985BB87FBB3D0L ^ a10))));
        return ReflectionUtil75.X(l10, $this$darkGreen, addition, Formatting.DARK_GREEN);
    }

    @NotNull
    public static final MutableText M(@NotNull MutableText $this$darkAqua, long a10, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x3DC9FBE87DDAL;
        Intrinsics.checkNotNullParameter($this$darkAqua, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C50709230FFBC8L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069E9C5C9D9310AL ^ a10))));
        return ReflectionUtil75.X(l10, $this$darkAqua, addition, Formatting.DARK_AQUA);
    }

    @NotNull
    public static final MutableText a(@NotNull MutableText $this$darkRed, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x197C356620B7L;
        Intrinsics.checkNotNullParameter($this$darkRed, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C523BCED81A6A5L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069CD7007576C67L ^ a10))));
        return ReflectionUtil75.X(l10, $this$darkRed, addition, Formatting.DARK_RED);
    }

    @NotNull
    public static final MutableText c(int a10, @NotNull MutableText $this$darkPurple, @NotNull String addition, long a11) {
        long l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x3BCEC4D46F6CL;
        Intrinsics.checkNotNullParameter($this$darkPurple, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5010E1C33E97EL ^ l10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069EFC2F6E523BCL ^ l10))));
        return ReflectionUtil75.X(l11, $this$darkPurple, addition, Formatting.DARK_PURPLE);
    }

    @NotNull
    public static final MutableText C(long a10, @NotNull MutableText $this$gold, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x313D782B54D2L;
        Intrinsics.checkNotNullParameter($this$gold, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C50BFDA0CCD2C0L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069E5314A1A1802L ^ a10))));
        return ReflectionUtil75.X(l10, $this$gold, addition, Formatting.GOLD);
    }

    @NotNull
    public static final MutableText X(int a10, @NotNull MutableText $this$darkGray, int a11, char a12, @NotNull String addition) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3218A6F77E16L;
        Intrinsics.checkNotNullParameter($this$darkGray, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C508D87E10F804L ^ l10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069E61494C632C6L ^ l10))));
        return ReflectionUtil75.X(l11, $this$darkGray, addition, Formatting.DARK_GRAY);
    }

    @NotNull
    public static final MutableText n(long a10, @NotNull MutableText $this$blue, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x6344D456556AL;
        Intrinsics.checkNotNullParameter($this$blue, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C559840CB1D378L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069B748E66719BAL ^ a10))));
        return ReflectionUtil75.X(l10, $this$blue, addition, Formatting.BLUE);
    }

    @NotNull
    public static final MutableText H(@NotNull MutableText $this$red, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x6ABF50B18C8L;
        Intrinsics.checkNotNullParameter($this$red, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C53C6B2DEC9EDAL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069D2A7C73A5418L ^ a10))));
        return ReflectionUtil75.X(l10, $this$red, addition, Formatting.RED);
    }

    @NotNull
    public static final MutableText I(@NotNull MutableText $this$lightPurple, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x4DA6A279AEC7L;
        Intrinsics.checkNotNullParameter($this$lightPurple, (String)((Object)ReflectionUtil75.a("i", (int)31880, (long)(0x59798F9E89B3A779L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)10434, (long)(0x5ACF315E8CEA7335L ^ a10))));
        return ReflectionUtil75.X(l10, $this$lightPurple, addition, Formatting.LIGHT_PURPLE);
    }

    @NotNull
    public static final MutableText i(@NotNull MutableText $this$yellow, long a10, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x4FE86CD8C599L;
        Intrinsics.checkNotNullParameter($this$yellow, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C57528B43F438BL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x10699BE45EE98949L ^ a10))));
        return ReflectionUtil75.X(l10, $this$yellow, addition, Formatting.YELLOW);
    }

    @NotNull
    public static final MutableText j(@NotNull MutableText $this$obf, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x333CC591E88FL;
        Intrinsics.checkNotNullParameter($this$obf, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C509FC1D766E9DL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069E730F7A0A45FL ^ a10))));
        return ReflectionUtil75.X(l10, $this$obf, addition, Formatting.OBFUSCATED);
    }

    @NotNull
    public static final MutableText x(int a10, short a11, int a12, @NotNull MutableText $this$bold, @NotNull String addition) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x7F87E3419E16L;
        Intrinsics.checkNotNullParameter($this$bold, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C545473BA61804L ^ l10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069AB8BD170D2C6L ^ l10))));
        return ReflectionUtil75.X(l11, $this$bold, addition, Formatting.BOLD);
    }

    @NotNull
    public static final MutableText U(@NotNull MutableText $this$strikethrough, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x72B7F8B2092DL;
        Intrinsics.checkNotNullParameter($this$strikethrough, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5487720558F3FL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069A6BBCA8345FDL ^ a10))));
        return ReflectionUtil75.X(l10, $this$strikethrough, addition, Formatting.STRIKETHROUGH);
    }

    @NotNull
    public static final MutableText p(@NotNull MutableText $this$underline, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x39508E448E5EL;
        Intrinsics.checkNotNullParameter($this$underline, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C5039056A3084CL ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069ED5CBC75C28EL ^ a10))));
        return ReflectionUtil75.X(l10, $this$underline, addition, Formatting.UNDERLINE);
    }

    @NotNull
    public static final MutableText S(@NotNull MutableText $this$italic, @NotNull String addition, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2A2BF973BA07L;
        Intrinsics.checkNotNullParameter($this$italic, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C510EB21943C15L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069FE27CB42F6D7L ^ a10))));
        return ReflectionUtil75.X(l10, $this$italic, addition, Formatting.ITALIC);
    }

    @NotNull
    public static final MutableText F(long a10, @NotNull MutableText $this$reset, @NotNull String addition) {
        long l10 = (a10 = a ^ a10) ^ 0x7371B9C62405L;
        Intrinsics.checkNotNullParameter($this$reset, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C549B16121A217L ^ a10))));
        Intrinsics.checkNotNullParameter(addition, (String)((Object)ReflectionUtil75.a("i", (int)14819, (long)(0x1069A77D8BF768D5L ^ a10))));
        return ReflectionUtil75.X(l10, $this$reset, addition, Formatting.RESET);
    }

    @NotNull
    public static final MutableText f(long l10) {
        l10 = a ^ l10;
        MutableText mutableText = Text.empty();
        Intrinsics.checkNotNullExpressionValue(mutableText, (String)((Object)ReflectionUtil75.a("i", (int)11863, (long)(0x402668D0387F7B11L ^ l10))));
        return mutableText;
    }

    @NotNull
    public static final Text W(int a10, int a11, @NotNull String $this$text) {
        long l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter($this$text, (String)((Object)ReflectionUtil75.a("i", (int)29472, (long)(0x25C51B8E5D426846L ^ l10))));
        Text text = Text.Flight((String)$this$text);
        Intrinsics.checkNotNullExpressionValue(text, (String)((Object)ReflectionUtil75.a("i", (int)30359, (long)(0x5DB4A44CCAA76DF6L ^ l10))));
        return text;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil75.a = KeyCombiner.a(3944859498461947828L, 6143958134542060022L, MethodHandles.lookup().lookupClass()).a(98083323749144L);
                ReflectionUtil75.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil75.a ^ 130218572432124L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "o\u00cb\u00d0\u0088\u00dd\u00c2\u00bbt\u00d5\u00a1\u0005^\u00f2\u00bf+\u001c\u00bd<jSup\u0000`[\u009b\u0015\u00b8\u00e2\u00f2\u00a3\u008e \u000b\u00115\u00d2\u0015\u00b6[\u000e\u00c6\u00a60\n\u0084\u00fb\u00f9[\u00e5\u0089mQ\u00fc\u0015\u00b7\u00b9\u00f7\u0094\u00f6!fL\u00bc\u00b1 dy{\u00e9Y\u00fc\u00b9\u0000D\u00f4\u0099\u00cf\u00bbt\u0014in\u00e1\u008cX\u0094\b|+0\u00d9hh;\u00e9\u0089\u00fe\u0010Ae\u00b8\u00e1\u00cd\u0004\n\u001fP,\u00d642\u0096\u0098\u00fa(f*\u0080\u00e4(\u00d5\u00ac\u00ac\u00c8\u00f96b!\u00ebTo\u00107$q\u00be\u0007\u00ed\u0091+\u00ca\u0005W\u00fd0\u001f\u00e3i)Y\u00abzzC) \u00fb\u00f2b\u0017\"\u00f0\u00ca\u0019v\u00d58\u00e0G\u00b6\u00b0Xx\u00aa\u00da*\u00a3\u00a3z\u00ac\u0003\u0007\u00aa8\u00ca\u00b5v\u00fd";
                var8_6 = "o\u00cb\u00d0\u0088\u00dd\u00c2\u00bbt\u00d5\u00a1\u0005^\u00f2\u00bf+\u001c\u00bd<jSup\u0000`[\u009b\u0015\u00b8\u00e2\u00f2\u00a3\u008e \u000b\u00115\u00d2\u0015\u00b6[\u000e\u00c6\u00a60\n\u0084\u00fb\u00f9[\u00e5\u0089mQ\u00fc\u0015\u00b7\u00b9\u00f7\u0094\u00f6!fL\u00bc\u00b1 dy{\u00e9Y\u00fc\u00b9\u0000D\u00f4\u0099\u00cf\u00bbt\u0014in\u00e1\u008cX\u0094\b|+0\u00d9hh;\u00e9\u0089\u00fe\u0010Ae\u00b8\u00e1\u00cd\u0004\n\u001fP,\u00d642\u0096\u0098\u00fa(f*\u0080\u00e4(\u00d5\u00ac\u00ac\u00c8\u00f96b!\u00ebTo\u00107$q\u00be\u0007\u00ed\u0091+\u00ca\u0005W\u00fd0\u001f\u00e3i)Y\u00abzzC) \u00fb\u00f2b\u0017\"\u00f0\u00ca\u0019v\u00d58\u00e0G\u00b6\u00b0Xx\u00aa\u00da*\u00a3\u00a3z\u00ac\u0003\u0007\u00aa8\u00ca\u00b5v\u00fd".length();
                var5_7 = 32;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil75.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "R9\u00ff3\u0095O\u00b9\u0096\u00f3\u00c0\u0092\u001a'\u00e8\u0096\u00a6\u0094doV*5'W\u0010\u0017\u00ff\u00e9\u00b5\u00111\n]\u0088\u00fe\u00f0/l*(p";
                    var8_6 = "R9\u00ff3\u0095O\u00b9\u0096\u00f3\u00c0\u0092\u001a'\u00e8\u0096\u00a6\u0094doV*5'W\u0010\u0017\u00ff\u00e9\u00b5\u00111\n]\u0088\u00fe\u00f0/l*(p".length();
                    var5_7 = 24;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil75.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil75.b = var9_3;
        ReflectionUtil75.c = new String[8];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x66BC;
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
                throw new RuntimeException("su/catlean/ReflectionUtil75", exception);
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
            ReflectionUtil75.c[n11] = ReflectionUtil75.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil75.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil75" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil75.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

