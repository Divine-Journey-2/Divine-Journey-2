import sblectric.lightningcraft.recipes.LightningInfusionRecipes
import net.minecraft.item.ItemStack

// MoreTweaker converts CraftTweaker nulls to ItemStack.EMPTY, which LightningCraft
// serializes as "minecraft:air" instead of "NULL" and therefore never matches empty
// slots. Register these recipes directly so trailing slots are padded with real nulls.

def removeInfusionRecipe = { ItemStack output ->
    LightningInfusionRecipes.instance().getRecipeList().removeIf { recipe ->
        def stack = recipe.getOutput()
        stack.getItem() == output.getItem() && stack.getMetadata() == output.getMetadata()
    }
}

removeInfusionRecipe(item('lightningcraft:ingot'))
LightningInfusionRecipes.instance().addRecipe(
    item('lightningcraft:ingot'),
    30,
    item('botania:manaresource', 2),
    item('enderio:item_alloy_endergy_ingot', 1),
    item('plustic:mirioningot')
)

removeInfusionRecipe(item('lightningcraft:metal_block'))
LightningInfusionRecipes.instance().addRecipe(
    item('lightningcraft:metal_block'),
    270,
    item('botania:storage', 3),
    item('enderio:block_alloy_endergy', 1),
    item('plustic:mirionblock')
)
