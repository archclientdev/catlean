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

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.ItemMacroSerializer;
import su.catlean.KeyCombiner;
import su.catlean.ChatMacroSerializer;
import su.catlean.ChatMacro;
import su.catlean.SettingMacro;
import su.catlean.SettingMacroSerializer;
import su.catlean.Internal34;
import su.catlean.ItemMacro;

public final class JsonUtil47 {
    static final JsonUtil47 c;
    private static final long a;
    private static final String b;

    private JsonUtil47() {
    }

    @NotNull
    public final KSerializer l(long l10) {
        l10 = a ^ l10;
        Object[] objectArray = new KClass[]{Reflection.getOrCreateKotlinClass(ChatMacro.class), Reflection.getOrCreateKotlinClass(ItemMacro.class), Reflection.getOrCreateKotlinClass(SettingMacro.class)};
        KClass[] kClassArray = objectArray;
        objectArray = new KSerializer[]{ChatMacroSerializer.O, ItemMacroSerializer.r, SettingMacroSerializer.g};
        return new SealedClassSerializer(b, Reflection.getOrCreateKotlinClass(Internal34.class), kClassArray, (KSerializer<? extends T>[])objectArray, new Annotation[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7011774414387169009L, 1397942080077561886L, MethodHandles.lookup().lookupClass()).a(181460632713772L);
        long l10 = a ^ 0x38C022BD0034L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00dbI|\u00ab\u001b@\u00adUf\u001c\u0016\u00a61\u008f80".getBytes("ISO-8859-1"));
                b = JsonUtil47.a(byArray3).intern();
                c = new JsonUtil47();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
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
}

