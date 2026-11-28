package tamaized.datagenutil.data.recipe;

import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import tamaized.beanification.Component;
import tamaized.pkginfoutil.PublicApi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class RecipeProviderUtil {

	@PublicApi
	public Criterion<InventoryChangeTrigger.TriggerInstance> has(HolderGetter<Item> registry, ItemLike itemLike) {
		return inventoryTrigger(ItemPredicate.Builder.item().of(registry, itemLike));
	}

	@PublicApi
	public Criterion<InventoryChangeTrigger.TriggerInstance> has(HolderGetter<Item> registry, TagKey<Item> itemTagKey) {
		return inventoryTrigger(ItemPredicate.Builder.item().of(registry, itemTagKey));
	}

	@PublicApi
	public Criterion<InventoryChangeTrigger.TriggerInstance> inventoryTrigger(ItemPredicate.Builder... items) {
		return inventoryTrigger(Arrays.stream(items).map(ItemPredicate.Builder::build).toArray(ItemPredicate[]::new));
	}

	@PublicApi
	public Criterion<InventoryChangeTrigger.TriggerInstance> inventoryTrigger(ItemPredicate... predicates) {
		return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(predicates)));
	}

}
