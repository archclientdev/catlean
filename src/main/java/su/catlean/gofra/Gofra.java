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
package su.catlean.gofra;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.gofra.Branch;
import su.catlean.gofra.Flow;

public final class Gofra {
    @NotNull
    public static final Gofra INSTANCE = new Gofra();
    @NotNull
    private static final ConcurrentHashMap<Object, List<Branch>> cachedBranches = new ConcurrentHashMap();
    @NotNull
    private static final ConcurrentHashMap<Object, List<Branch>> branches = new ConcurrentHashMap();

    private Gofra() {
    }

    @Nullable
    public final Unit drain(@NotNull Object event) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Branch> list = branches.get(event.getClass());
        if (list != null) {
            List<Branch> it2 = list;
            boolean bl2 = false;
            Iterable $this$forEach$iv = it2;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Branch m10 = (Branch)element$iv;
                boolean bl3 = false;
                m10.call(event);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit;
    }

    public final void plugAll(Object ... listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Object[] $this$forEach$iv = listeners;
        boolean $i$f$forEach = false;
        int n10 = $this$forEach$iv.length;
        for (int i10 = 0; i10 < n10; ++i10) {
            Object element$iv;
            Object it2 = element$iv = $this$forEach$iv[i10];
            boolean bl2 = false;
            INSTANCE.plug(it2);
        }
    }

    public final void plug(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Iterable $this$forEach$iv = this.getBranches(obj);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Branch it2 = (Branch)element$iv;
            boolean bl2 = false;
            List list = branches.computeIfAbsent(it2.getEventTarget(), arg_0 -> Gofra.plug$lambda$5$lambda$4(Gofra::plug$lambda$5$lambda$3, arg_0));
            Intrinsics.checkNotNullExpressionValue(list, "computeIfAbsent(...)");
            INSTANCE.insert(list, it2);
        }
    }

    public final void unplug(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Iterable $this$forEach$iv = this.getBranches(obj);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Branch it2 = (Branch)element$iv;
            boolean bl2 = false;
            List<Branch> list = branches.get(it2.getEventTarget());
            if (list == null) continue;
            list.remove(it2);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void insert(List<Branch> bl2, Branch b10) {
        void it2;
        int n10;
        int n11;
        int $i$f$indexOfFirst;
        List<Branch> list;
        block2: {
            void $this$indexOfFirst$iv;
            List<Branch> list2 = bl2;
            list = bl2;
            $i$f$indexOfFirst = 0;
            int index$iv = 0;
            for (Object item$iv : $this$indexOfFirst$iv) {
                Branch it3 = (Branch)item$iv;
                boolean bl3 = false;
                if (b10.getPriority() > it3.getPriority()) {
                    n11 = index$iv;
                    break block2;
                }
                ++index$iv;
            }
            n11 = -1;
        }
        $i$f$indexOfFirst = n10 = n11;
        boolean bl4 = false;
        n10 = it2 == -1 ? bl2.size() : it2;
        list.add(n10, b10);
    }

    private final List<Branch> getBranches(Object obj) {
        List list = cachedBranches.computeIfAbsent(obj, arg_0 -> Gofra.getBranches$lambda$11(arg_0 -> Gofra.getBranches$lambda$10(obj, arg_0), arg_0));
        Intrinsics.checkNotNullExpressionValue(list, "computeIfAbsent(...)");
        return list;
    }

    private final void getBranchesRecursive(List<Branch> listeners, Class<?> klass, Object obj) {
        Iterator<Method> iterator2 = ArrayIteratorKt.iterator(klass.getDeclaredMethods());
        while (iterator2.hasNext()) {
            Method method = iterator2.next();
            if (!method.isAnnotationPresent(Flow.class)) continue;
            Intrinsics.checkNotNull(method);
            listeners.add(new Branch(klass, obj, method));
        }
        if (klass.getSuperclass() != null) {
            Class<?> clazz = klass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(clazz, "getSuperclass(...)");
            this.getBranchesRecursive(listeners, clazz, obj);
        }
    }

    private static final List plug$lambda$5$lambda$3(Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new CopyOnWriteArrayList();
    }

    private static final List plug$lambda$5$lambda$4(Function1 $tmp0, Object p02) {
        return (List)$tmp0.invoke(p02);
    }

    private static final List getBranches$lambda$10(Object $obj, Object it2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(it2, "it");
        CopyOnWriteArrayList $this$getBranches_u24lambda_u2410_u24lambda_u249 = copyOnWriteArrayList = new CopyOnWriteArrayList();
        boolean bl2 = false;
        INSTANCE.getBranchesRecursive($this$getBranches_u24lambda_u2410_u24lambda_u249, $obj.getClass(), $obj);
        return copyOnWriteArrayList;
    }

    private static final List getBranches$lambda$11(Function1 $tmp0, Object p02) {
        return (List)$tmp0.invoke(p02);
    }
}

