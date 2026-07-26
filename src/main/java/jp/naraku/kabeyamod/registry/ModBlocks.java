package jp.naraku.kabeyamod.registry;

import jp.naraku.kabeyamod.Kabeyamod;
import jp.naraku.kabeyamod.Kabeyamod;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(
                    ForgeRegistries.BLOCKS,
                    Kabeyamod.MOD_ID
            );

    public static final RegistryObject<Block> KABEYA_BLOCK =
            BLOCKS.register(
                    "kabeya_block",
                    () -> new Block(
                            BlockBehaviour.Properties
                                    .of()
                                    .strength(5.0f,6.0f)
                                    .sound(SoundType.METAL)
                                    .requiresCorrectToolForDrops()
                    )
            );

    public static final RegistryObject<Block> KABEYA_ORE =
            BLOCKS.register(
                    "kabeya_ore",
                    () -> new DropExperienceBlock(
                            BlockBehaviour.Properties
                                    .of()
                                    .mapColor(MapColor.STONE)
                                    .strength(3.0F,3.0F)
                                    .requiresCorrectToolForDrops(),
                            UniformInt.of(2,5)
                    )
            );

    public static final RegistryObject<Block> DEEPSLATE_KABEYA_ORE =
            BLOCKS.register(
                    "deepslate_kabeya_ore",
                    () -> new DropExperienceBlock(
                            BlockBehaviour.Properties
                                    .of()
                                    .mapColor(MapColor.DEEPSLATE)
                                    .strength(4.5F,3.0F)
                                    .requiresCorrectToolForDrops(),
                            UniformInt.of(3,6)
                    )
            );
}
