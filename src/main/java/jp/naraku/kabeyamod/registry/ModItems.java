package jp.naraku.kabeyamod.registry;

import jp.naraku.kabeyamod.Kabeyamod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(
                    ForgeRegistries.ITEMS,
                    Kabeyamod.MOD_ID
            );

    public static final RegistryObject<Item> KABEYA_INGOT =
            ITEMS.register(
                    "kabeya_ingot",
                    () -> new Item(
                            new Item.Properties()
                    )
            );

    public static final RegistryObject<Item> KABEYA_DUST =
            ITEMS.register(
                    "kabeya_dust",
                    () -> new Item(
                            new Item.Properties()
                    )
            );

    public static final RegistryObject<Item> KABEYA_BLOCK =
            ITEMS.register(
                    "kabeya_block",
                    () -> new BlockItem(
                            ModBlocks.KABEYA_BLOCK.get(),
                            new Item.Properties()
                    )
            );

    public static final RegistryObject<Item> KABEYA_ORE =
            ITEMS.register(
                    "kabeya_ore",
                    () -> new BlockItem(
                            ModBlocks.KABEYA_ORE.get(),
                            new Item.Properties()
                    )
            );

    public static final RegistryObject<Item> DEEPSLATE_KABEYA_ORE =
            ITEMS.register(
                    "deepslate_kabeya_ore",
                    () -> new BlockItem(
                            ModBlocks.DEEPSLATE_KABEYA_ORE.get(),
                            new Item.Properties()
                    )
            );
}