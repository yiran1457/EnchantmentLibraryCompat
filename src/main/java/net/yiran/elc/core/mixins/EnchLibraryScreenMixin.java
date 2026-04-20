package net.yiran.elc.core.mixins;

import com.google.common.base.Strings;
import dev.shadowsoffire.apotheosis.ench.library.EnchLibraryScreen;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import me.towdium.jecharacters.utils.Match;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Locale;

@Pseudo
@Mixin(targets = {"dev.shadowsoffire.apotheosis.ench.library.EnchLibraryScreen", "com.uberhelixx.enchlibathome.client.screen.LibraryScreen"})
public class EnchLibraryScreenMixin {
    @Shadow(remap = false)
    protected EditBox filter;

    @Inject(method = "isAllowedBySearch", at = @At("HEAD"), cancellable = true, remap = false)
    private void elc$isAllowedBySearch(Object2IntMap.Entry<Enchantment> e, CallbackInfoReturnable<Boolean> cir) {
        String name = I18n.get(e.getKey().getDescriptionId()).toLowerCase(Locale.ROOT);
        String search = this.filter == null ? "" : this.filter.getValue().trim().toLowerCase(Locale.ROOT);

        cir.setReturnValue(Strings.isNullOrEmpty(search) || Match.contains(ChatFormatting.stripFormatting(name), search));
    }
}
