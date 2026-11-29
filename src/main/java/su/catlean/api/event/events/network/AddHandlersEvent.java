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
package su.catlean.api.event.events.network;

import JsonUtil24.netty.channel.ChannelPipeline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.minecraft.network.NetworkSide;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class AddHandlersEvent
extends Event {
    @NotNull
    public static final AddHandlersEvent INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    private static AtomicReference<ChannelPipeline> pipeline;
    private static NetworkSide side;
    @NotNull
    private static final ReadWriteProperty local$delegate;

    private AddHandlersEvent() {
    }

    @NotNull
    public final AtomicReference<ChannelPipeline> getPipeline() {
        AtomicReference<ChannelPipeline> atomicReference = pipeline;
        if (atomicReference != null) {
            return atomicReference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pipeline");
        return null;
    }

    @NotNull
    public final NetworkSide getSide() {
        NetworkSide networkSide = side;
        if (networkSide != null) {
            return networkSide;
        }
        Intrinsics.throwUninitializedPropertyAccessException("side");
        return null;
    }

    public final boolean getLocal() {
        return (Boolean)local$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void setLocal(boolean bl2) {
        local$delegate.setValue(this, $$delegatedProperties[0], bl2);
    }

    public final boolean call(@NotNull AtomicReference<ChannelPipeline> pipeline, @NotNull NetworkSide side, boolean local) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(side, "side");
        this.setCancelled(false);
        AddHandlersEvent.pipeline = pipeline;
        AddHandlersEvent.side = side;
        this.setLocal(local);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(AddHandlersEvent.class, "local", "getLocal()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new AddHandlersEvent();
        local$delegate = Delegates.INSTANCE.notNull();
    }
}

