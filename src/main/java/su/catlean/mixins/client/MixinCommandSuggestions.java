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
package su.catlean.mixins.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.command.CommandSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.client.InputSuggestorEvent;

@Mixin(value={ChatInputSuggestor.class})
public abstract class MixinCommandSuggestions {
    @Final
    @Shadow
    TextFieldWidget field_21599;
    @Shadow
    boolean field_21614;
    @Shadow
    private ParseResults<CommandSource> field_21610;
    @Shadow
    private CompletableFuture<Suggestions> field_21611;
    @Shadow
    private ChatInputSuggestor.SuggestionWindow field_21612;

    @Shadow
    protected abstract void method_23937();

    @Inject(method={"method_23934"}, GuiLayoutManager={@At(value="INVOKE", target="Lcom/mojang/brigadier/StringReader;canRead()Z", remap=false)}, cancellable=true)
    public void refreshHook(CallbackInfo ci2, @Local StringReader reader) {
        if (InputSuggestorEvent.INSTANCE.call() && reader.canRead(InputSuggestorEvent.INSTANCE.getPrefix().length()) && reader.getString().startsWith(InputSuggestorEvent.INSTANCE.getPrefix(), reader.getCursor())) {
            int cursor;
            reader.setCursor(reader.getCursor() + 1);
            if (this.field_21610 == null) {
                this.field_21610 = Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getDispatcher()).parse(reader, (Object)((CommandSource)Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getSource())));
            }
            if (!((cursor = this.field_21599.getCursor()) < 1 || this.field_21612 != null && this.field_21614)) {
                this.field_21611 = Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getDispatcher()).getCompletionSuggestions(this.field_21610, cursor);
                this.field_21611.thenRun(() -> {
                    if (this.field_21611.isDone()) {
                        this.method_23937();
                    }
                });
            }
            ci2.cancel();
        }
    }
}

