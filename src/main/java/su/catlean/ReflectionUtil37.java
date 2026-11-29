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

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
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
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Internal41;

public abstract class ReflectionUtil37
implements Internal41 {
    @NotNull
    private final Json U;
    private static boolean J;
    private static final long a;
    private static final String[] c;
    private static final String[] f;
    private static final Map i;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;

    public ReflectionUtil37(int a10, char a11, @NotNull Json json, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil37.a("c", (int)4414, (long)(0x41DFF0D415C17258L ^ l10))));
        this.U = json;
    }

    @NotNull
    protected final Json M() {
        return this.U;
    }

    @NotNull
    public abstract File K();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final /* synthetic */ List J(long l10) {
        List list;
        block39: {
            boolean bl2;
            File file;
            File[] fileArray;
            CallSite callSite;
            block38: {
                File file2;
                block37: {
                    boolean bl3;
                    block36: {
                        l10 = a ^ l10;
                        boolean bl4 = false;
                        callSite = ReflectionInterop.a("A", (long)918159167234191296L, (long)l10);
                        try {
                            try {
                                try {
                                    bl3 = this.K().exists();
                                    if (callSite != false) break block36;
                                    if (!bl3) return new ArrayList();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                file2 = this.K();
                                if (callSite != false) break block37;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl3 = file2.isDirectory();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!bl3) {
                            return new ArrayList();
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    file2 = this.K();
                }
                File[] fileArray2 = file2.listFiles();
                try {
                    fileArray = fileArray2;
                    if (callSite != false) break block38;
                    if (fileArray == null) break block39;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                fileArray = fileArray2;
            }
            File[] fileArray3 = fileArray;
            boolean bl5 = false;
            File[] fileArray4 = fileArray3;
            Iterable<File> iterable = new ArrayList();
            boolean bl6 = false;
            int n10 = 0;
            int n11 = fileArray4.length;
            block22: while (n10 < n11) {
                int n12;
                CallSite callSite2;
                File file3;
                file = file3 = fileArray4[n10];
                bl2 = false;
                try {
                    try {
                        try {
                            Intrinsics.checkNotNull(file);
                            callSite2 = callSite;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                do {
                    if (l10 >= 0L) {
                        if (callSite2 != false) break block39;
                        callSite2 = callSite;
                    }
                    if (l10 >= 0L) {
                        if (callSite2 == false) {
                            if (Intrinsics.areEqual(FilesKt.getExtension(file), ReflectionUtil37.a("c", (int)20092, (long)(0x13BBAC8E3E42A198L ^ l10)))) {
                                iterable.add((File)file3);
                            }
                            ++n10;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block22;
                    n12 = WatermarkWidget;
                } while (l10 < 0L);
                ReflectionInterop.a("A", (Object)new int[n12], (long)926870553842863975L, (long)l10);
                break;
            }
            List list2 = (List)iterable;
            boolean bl7 = false;
            iterable = list2;
            Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, (int)ReflectionUtil37.c("n", (int)4508, (long)(0x458515E42408E8EDL ^ l10))));
            n10 = 0;
            block24: for (Object e10 : iterable) {
                file = (File)e10;
                Collection collectioPhaseWidget = collection;
                bl2 = false;
                Json json = this.U;
                Intrinsics.checkNotNull(file);
                String string = FilesKt.readText$default(file, null, 1, null);
                boolean bl8 = false;
                SerializersModule serializersModule = json.getSerializersModule();
                try {
                    Intrinsics.reifiedOperationMarker((int)ReflectionUtil37.c("n", (int)8768, (long)(0x4FD6B64E86045B30L ^ l10)), "T");
                    MagicApiIntrinsics.voidMagicApiCall(ReflectionUtil37.a("c", (int)26188, (long)(0xD188C61CF1289AAL ^ l10)));
                    collectioPhaseWidget.add(json.decodeFromString((DeserializationStrategy)SerializersKt.serializer(serializersModule, null), string));
                    do {
                        CallSite callSite3 = callSite;
                        if (l10 > 0L) {
                            if (callSite3 != false) break block39;
                            callSite3 = callSite;
                        }
                        if (callSite3 == false) continue block24;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            list2 = CollectionsKt.toMutableList((List)collection);
            try {
                try {
                    list = list2;
                    if (callSite != false) return list;
                    if (list == null) break block39;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                list = list2;
                return list;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        list = new ArrayList();
        return list;
    }

    public static void E(boolean bl2) {
        J = bl2;
    }

    public static boolean e() {
        return J;
    }

    public static boolean X() {
        boolean bl2 = ReflectionUtil37.e();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil37.a(numberFormatException);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(8846127377073450855L, 5957841776735354573L, MethodHandles.lookup().lookupClass()).a(269995254182452L);
        long l10 = a ^ 0x5B02DD5776CFL;
        i = new HashMap(13);
        ReflectionInterop.a("A", (boolean)false, (long)-2166435821599886603L, (long)l10);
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
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "\u00d8V&\u00f3\u00eat\u00f1\u00c0\u00abl\u00ff\u00b9\u00e9\u0094\u00c5\u00a4\u00a7\u0005G\u001b\u0088(Il\fr84\t\u00c0\u00a6Za\u0091c%C\u0096\u00de\u00a0\u001eV\u00e8\u00db\u0092P\u00bb\u00aeJ\u00e3\u00c8\u001e\u00e9\u00c8\u008ex\u00dd&\u009f\u00e6x\u0093\u00dc\u009e2nm\u00eb\u0004)\u001f\"\u00c2n\u0096\u00c0\u00c1\u0007\b\u00e4\u0010,\u00a7\u00d7\u0006\u0085\u00b6\u009e\b\u0018\u009fR\\\u0005\u0093x\u00b8\u0010\u001c{kP\u00ef{X\u00e8\u00be\u0091\r\u0097a\u00acv\u00cc";
        int n11 = "\u00d8V&\u00f3\u00eat\u00f1\u00c0\u00abl\u00ff\u00b9\u00e9\u0094\u00c5\u00a4\u00a7\u0005G\u001b\u0088(Il\fr84\t\u00c0\u00a6Za\u0091c%C\u0096\u00de\u00a0\u001eV\u00e8\u00db\u0092P\u00bb\u00aeJ\u00e3\u00c8\u001e\u00e9\u00c8\u008ex\u00dd&\u009f\u00e6x\u0093\u00dc\u009e2nm\u00eb\u0004)\u001f\"\u00c2n\u0096\u00c0\u00c1\u0007\b\u00e4\u0010,\u00a7\u00d7\u0006\u0085\u00b6\u009e\b\u0018\u009fR\\\u0005\u0093x\u00b8\u0010\u001c{kP\u00ef{X\u00e8\u00be\u0091\r\u0097a\u00acv\u00cc".length();
        int n12 = 80;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil37.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        c = stringArray;
        f = new String[3];
        n = new HashMap(13);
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
        String string2 = "\u000f\u00ad\u00fbO\u00c5\u0089b\u00fd\u00bd\u0003P\u00baQ(\u0090\u00e5";
        int n16 = "\u000f\u00ad\u00fbO\u00c5\u0089b\u00fd\u00bd\u0003P\u00baQ(\u0090\u00e5".length();
        int n17 = 0;
        do {
            byte[] byArray6 = string2.substring(n17, n17 += 8).getBytes("ISO-8859-1");
            int n18 = n15++;
            long l11 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
            lArray[n18] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n17 < n16);
        l = lArray;
        m = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6216;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil37", exception);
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
            ReflectionUtil37.f[n11] = ReflectionUtil37.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil37.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil37" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7480;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil37", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil37.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil37.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil37" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil37.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil37.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

