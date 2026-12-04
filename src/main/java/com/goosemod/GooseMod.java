package com.goosemod;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(GooseMod.MODID)
public class GooseMod {
    public static final String MODID = "goosemod";

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<GooseEntity>> GOOSE =
            ENTITY_TYPES.register("goose", () ->
                    EntityType.Builder.of(GooseEntity::new, MobCategory.CREATURE)
                            .sized(0.5F, 0.9F)
                            .eyeHeight(0.75F)
                            .clientTrackingRange(8)
                            .build("goose"));

    public static final DeferredItem<DeferredSpawnEggItem> GOOSE_SPAWN_EGG =
            ITEMS.register("goose_spawn_egg", () ->
                    new DeferredSpawnEggItem(GOOSE, 0xF4F4F0, 0xFF961E, new Item.Properties()));

    public GooseMod(IEventBus modBus) {
        ENTITY_TYPES.register(modBus);
        ITEMS.register(modBus);
        modBus.addListener(this::registerAttributes);
        modBus.addListener(this::registerSpawns);
        modBus.addListener(this::addToCreativeTab);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(GOOSE.get(), GooseEntity.createAttributes().build());
    }

    private void registerSpawns(RegisterSpawnPlacementsEvent event) {
        event.register(GOOSE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GooseEntity::checkGooseSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(GOOSE_SPAWN_EGG);
        }
    }
}
