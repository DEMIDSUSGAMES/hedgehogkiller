package com.hedgehogkiller;

import java.util.function.Function;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;

public final class ModContent {
    public static final String ID = "hedgehogkiller";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    // ---- Эффект "Кровотечение" ----
    public static final Holder<MobEffect> BLEEDING =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, id("bleeding"), new BleedingEffect());

    // ---- Моб ----
    public static final ResourceKey<EntityType<?>> HEDGEHOG_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, id("hedgehog_killer"));

    public static final EntityType<HedgehogKiller> HEDGEHOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, HEDGEHOG_KEY,
            EntityType.Builder.of(HedgehogKiller::new, MobCategory.MONSTER)
                    .sized(1.1f, 0.9f)
                    .clientTrackingRange(8)
                    .build(HEDGEHOG_KEY));

    // ---- Предметы ----
    private static Item registerItem(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    public static final Item SPIKE = registerItem("hedgehog_spike", Item::new, new Item.Properties());

    public static final Item EYE = registerItem("hedgehog_eye", Item::new,
            new Item.Properties().rarity(Rarity.UNCOMMON));

    public static final Item MACE = registerItem("hedgehog_mace", HedgehogMaceItem::new,
            new Item.Properties()
                    .rarity(Rarity.RARE)
                    .durability(1200)
                    .attributes(ItemAttributeModifiers.builder()
                            .add(Attributes.ATTACK_DAMAGE,
                                    new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 8.0, AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .add(Attributes.ATTACK_SPEED,
                                    new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -3.0, AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.MAINHAND)
                            .build())
                    .component(DataComponents.WEAPON, new Weapon(1)));

    public static final Item SPAWN_EGG = registerItem("hedgehog_killer_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(HEDGEHOG));

    public static void init() {
        // вызов нужен, чтобы загрузить класс и зарегистрировать всё выше
    }

    private ModContent() {}
}
