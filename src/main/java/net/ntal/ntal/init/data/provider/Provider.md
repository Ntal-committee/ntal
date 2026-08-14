# Ntal Provider 开发模板（NeoForge 26.1.2）

> 适用目录：`src/main/java/net/ntal/ntal/init/data/provider/`
> 生成命令：`.\gradlew.bat runData`
> 输出目录：`src/generated/resources`

## 0. 使用流程

1. 在 `src/main/java/net/ntal/ntal/init/data/provider/` 下新建 Provider 类。
2. 在 `NtalData.gatherData(GatherDataEvent.Client event)` 里注册。
3. 跑 `.\gradlew.bat runData`。
4. 生成的 JSON 会写到 `src/generated/resources`，重复运行会覆盖旧文件。

新增一个 Provider 类型只需要记住两件事：

- 这个类负责“把什么数据写成 JSON”。
- 在 `NtalData` 里调用 `generator.addProvider(true, new XxxProvider(...))`。

如果 Provider 需要读取注册表，就把 `event.getLookupProvider()` 传进去，例如：

```java
generator.addProvider(true, new NtalTagProvider(output, lookup));
```

---

## 1. 通用 DataProvider 模板

以后要新增“当前列表里没有的 JSON 类型”时，先照这个写：

```java
package net.ntal.ntal.init.data.provider;

import com.google.gson.JsonObject;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class NtalExampleProvider implements DataProvider {

    private final PackOutput.PathProvider pathProvider;

    public NtalExampleProvider(PackOutput output) {
        // RESOURCE_PACK 写 assets，DATA_PACK 写 data
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "example");
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput output) {
        JsonObject json = new JsonObject();
        json.addProperty("example", "value");
        return DataProvider.saveStable(output, json, pathProvider.json(id("example")));
    }

    @Override
    public @NotNull String getName() {
        return "Ntal Example";
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(NtalMod.MODID, path);
    }
}
```

在 `NtalData.gatherData` 里注册：

```java
generator.addProvider(true, new NtalExampleProvider(output));
```

---

## 2. 语言文件：NtalLanguageProvider

新增物品、方块、进度、实体时，在 `nameFor()` 的 switch 里加 case：

```java
private static String nameFor(String locale, String path) {
    String name = switch (path) {
        case "example_item" -> "示例物品";
        case "example_block" -> "示例方块";
        case "example_ore" -> "示例矿石";
        default -> path.replace('_', ' ');
    };
    return "en_us".equals(locale) ? englishName(path) : name;
}
```

英文想手动指定而不是自动 Title Case 时：

```java
private static String englishName(String path) {
    return switch (path) {
        case "example_item" -> "Example Item";
        case "example_ore" -> "Example Ore";
        default -> {
            String[] words = path.split("_");
            StringBuilder builder = new StringBuilder();
            for (String word : words) {
                builder.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase(Locale.ROOT))
                        .append(' ');
            }
            yield builder.toString().trim();
        }
    };
}
```

进度、创造标签、实体等非物品键加在 `addCommonKeys()`：

```java
if ("zh_cn".equals(locale)) {
    json.addProperty("advancements.ntal.example.title", "示例成就");
    json.addProperty("advancements.ntal.example.desc", "完成示例");
}
```

---

## 3. 模型：NtalModelProvider

在 `registerModels()` 里按物品 id 分流：

```java
if ("example_item".equals(id.getPath())) {
    flatItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/misc/example_item")));
} else if ("example_sword".equals(id.getPath())) {
    handheldItem(id, new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/tools/example/example_sword")));
} else if ("example_two_layer".equals(id.getPath())) {
    twoLayerItem(
            id,
            new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/misc/example_layer0")),
            new Material(Identifier.fromNamespaceAndPath(NtalMod.MODID, "item/misc/example_layer1"))
    );
}
```

新增两个通用方法：

```java
private void handheldItem(Identifier id, Material texture) {
    Identifier model = ModelTemplates.FLAT_HANDHELD_ITEM.create(
            id.withPrefix("item/"),
            new TextureMapping().put(TextureSlot.LAYER0, texture),
            this.generatedModels::put
    );
    this.generatedClientItems.put(id, new ClientItem(
            ItemModelUtils.plainModel(model),
            ClientItem.Properties.DEFAULT
    ));
}

private void twoLayerItem(Identifier id, Material layer0, Material layer1) {
    Identifier model = ModelTemplates.TWO_LAYERED_ITEM.create(
            id.withPrefix("item/"),
            new TextureMapping()
                    .put(TextureSlot.LAYER0, layer0)
                    .put(TextureSlot.LAYER1, layer1),
            this.generatedModels::put
    );
    this.generatedClientItems.put(id, new ClientItem(
            ItemModelUtils.plainModel(model),
            ClientItem.Properties.DEFAULT
    ));
}
```

常用结论：

- 普通物品：`flatItem(id, texture)`
- 手持工具/剑：`handheldItem(id, texture)`
- 长矛：沿用现有的 `spearItem`
- 方块物品：沿用现有的 `blockItem`
- 使用 cross 模型的方块，想用 `item/generated` 显示贴图本身：`flatItem(id, 方块贴图 Material)`

---

## 4. 方块状态：NtalBlockStateProvider

普通 `cube_all` 方块不用改代码，会自动生成。

自定义方块模型时，在 `blockModel()` 里加分支：

```java
private static JsonObject blockModel(String path, Identifier model) {
    if (path.equals("example_column")) {
        JsonObject root = new JsonObject();
        root.addProperty("parent", "minecraft:block/cube_bottom_top");
        JsonObject textures = new JsonObject();
        textures.addProperty("top", textureFor(path + "_top").toString());
        textures.addProperty("bottom", textureFor(path + "_bottom").toString());
        textures.addProperty("side", textureFor(path).toString());
        root.add("textures", textures);
        return root;
    }
    if (path.equals("example_cross")) {
        return crossModel(textureFor(path));
    }
    return cubeAllModel(model);
}
```

贴图不在 `block/ores/` 时，在 `textureFor()` 里加目录分支：

```java
private static Identifier textureFor(String path) {
    String folder = "block/";
    if (path.startsWith("example")) {
        folder = "block/example/";
    } else if (path.startsWith("void_nettle")) {
        folder = "block/plants/";
    } else {
        folder = "block/ores/";
    }
    return Identifier.fromNamespaceAndPath(NtalMod.MODID, folder + path);
}
```

以后遇到带朝向的方块，再改用 `MultiVariantGenerator`：

```java
BlockStateGenerator generator = MultiVariantGenerator.multiVariant(ModBlocks.EXAMPLE_FACING.get())
        .with(PropertyDispatch.property(BlockStateProperties.FACING)
                .generate(facing -> Variant.variant()
                        .with(VariantProperties.MODEL, Identifier.fromNamespaceAndPath(NtalMod.MODID, "block/example_facing"))
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0)));

DataProvider.saveStable(output, generator.get(), blockStatePathProvider.json(key));
```

---

## 5. 装备 asset：NtalEquipmentAssetProvider

注册盔甲模型层：

```java
public class NtalEquipmentAssetProvider extends EquipmentAssetProvider {

    public NtalEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        output.accept(ModArmorMaterials.BLOOD_SILVER_ARMOR_ASSET, humanoidArmor("blood_silver_armor"));
        output.accept(ModArmorMaterials.TOUGHNESS_ARMOR_ASSET, humanoidArmor("toughness_armor"));
        // 新盔甲在这里加一行：
        // output.accept(ModArmorMaterials.EXAMPLE_ARMOR_ASSET, humanoidArmor("example_armor"));
    }

    private static EquipmentClientInfo humanoidArmor(String texture) {
        return EquipmentClientInfo.builder()
                .addHumanoidLayers(Identifier.fromNamespaceAndPath(NtalMod.MODID, texture))
                .build();
    }
}
```

---

## 6. 成就：NtalAdvancementProvider

### 6.1 先理解一个成就是什么

一个成就最终会生成一个 JSON 文件，里面包含：

- 图标物品
- 标题和描述（用语言键，不能直接写中文文本）
- 触发条件（criterion）
- 进度类型、是否弹提示等

`root` 是第一个成就，没有父级。其他成就用 `.parent(root)` 挂到它下面，形成进度树。

### 6.2 三步添加一个成就

1. 先在 `NtalLanguageProvider` 里加上标题和描述的语言键。
2. 再在 `NtalAdvancementProvider.generate()` 里写成就代码。
3. 跑 `runData`，然后去 `src/generated/resources/data/ntal/advancement/` 看生成的 JSON。

语言键先加这两行：

```java
// NtalLanguageProvider 的 addCommonKeys()，zh_cn 分支里
if ("zh_cn".equals(locale)) {
    json.addProperty("advancements.ntal.example.title", "获得示例物品");
    json.addProperty("advancements.ntal.example.desc", "第一次获得示例物品");
}
```

### 6.3 display 参数逐行解释

```java
@Override
public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> writer) {
    AdvancementHolder root = Advancement.Builder.advancement()
            .display(
                    ModItems.EXAMPLE_ITEM.get(),          // 1. 图标物品
                    Component.translatable("advancements.ntal.example.title"), // 2. 标题语言键
                    Component.translatable("advancements.ntal.example.desc"),  // 3. 描述语言键
                    null,                                  // 4. 根进度背景图，子进度填 null
                    AdvancementType.TASK,                  // 5. 进度类型
                    false,                                 // 6. 完成时是否弹 toast
                    false,                                 // 7. 完成时是否发公告
                    false                                  // 8. 是否隐藏
            )
            .addCriterion("has_example",
                    InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.EXAMPLE_ITEM.get()))
            .requirements(AdvancementRequirements.Strategy.OR)
            .save(writer, NtalMod.MODID + ":example/root");
}
```

`AdvancementType` 常用值：

- `TASK`：普通进度，只显示在进度列表里
- `GOAL`：目标，完成时会有特别提示
- `CHALLENGE`：挑战，完成时会放烟花

### 6.4 子进度怎么写

子进度就是在同一个 `generate()` 里再写一个 `Advancement.Builder`，并用 `.parent(root)` 连上去：

```java
Advancement.Builder.advancement()
        .display(
                ModItems.EXAMPLE_ITEM_2.get(),
                Component.translatable("advancements.ntal.example.child.title"),
                Component.translatable("advancements.ntal.example.child.desc"),
                null,
                AdvancementType.GOAL,
                true,
                true,
                true
        )
        .parent(root)
        .addCriterion("has_example_2",
                InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.EXAMPLE_ITEM_2.get()))
        .requirements(AdvancementRequirements.Strategy.OR)
        .save(writer, NtalMod.MODID + ":example/child");
```

### 6.5 多个触发条件

一个成就可以有多个 criterion，名字不能重复：

```java
// 下面几行接在 .display(...) 后面、.save(...) 前面
.addCriterion("has_item_a", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ITEM_A.get()))
.addCriterion("has_item_b", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ITEM_B.get()))
.requirements(AdvancementRequirements.Strategy.AND) // 必须全部满足
```

`requirements` 策略：

- `AND`：所有 criterion 都满足才算完成
- `OR`：任意一个 criterion 满足就算完成

### 6.6 其他常用触发条件

杀死任意实体：

```java
.addCriterion("kill_entity", KilledTrigger.TriggerInstance.playerKilledEntity())
```

需要 `import net.minecraft.advancements.criterion.KilledTrigger;`

### 6.7 常见错误

- 语言键忘记加：游戏里标题会直接显示 `advancements.ntal.example.title`。
- 子进度忘记 `.parent(root)`：不会出现在进度树里。
- 同一个成就里 criterion 名字重复：生成会失败。
- 两个成就用了同一个保存 ID：后生成的会覆盖先生成的。

---

## 7. 战利品表：NtalLootTableProvider

```java
@Override
protected void generate() {
    // 普通方块掉落自身
    this.dropSelf(ModBlocks.EXAMPLE_BLOCK.get());

    // 矿石掉落物品，自动带精准采集
    this.add(ModBlocks.EXAMPLE_ORE.get(),
            block -> this.createOreDrop(block, ModItems.EXAMPLE_RAW.get()));

    // 自定义数量 + 时运
    this.add(ModBlocks.EXAMPLE_ORE.get(), block -> createSilkTouchDispatchTable(
            block,
            (LootPoolEntryContainer.Builder<?>) applyExplosionDecay(
                    block,
                    LootItem.lootTableItem(ModItems.EXAMPLE_RAW.get())
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                            .apply(ApplyBonusCount.addOreBonusCount(
                                    this.registries.lookupOrThrow(Registries.ENCHANTMENT)
                                            .getOrThrow(Enchantments.FORTUNE)
                            ))
            )
    ));

    // 不想掉东西
    this.add(ModBlocks.EXAMPLE_PLANT.get(), noDrop());
}
```

注意：同一个方块只能 `add` 一次，重复添加会报错。

---

## 8. 配方：NtalRecipeProvider
### 8.1 文件结构

配方生成器现在放在 `init/data/provider/recipe/` 下，按方块拆成独立文件：

- `NtalRecipeProvider.java`：主入口和 Runner，只负责调度
- `NtalCraftingRecipes.java`：工作台（有序合成、无序合成）
- `NtalCookingRecipes.java`：熔炉、高炉、烟熏炉、营火
- `NtalSmithingRecipes.java`：锻造台
- `NtalStonecuttingRecipes.java`：切石机
- `NtalBrewingRecipes.java`：酿造台，走事件注册，不生成 JSON

主入口只负责调用：

```java
@Override
protected void buildRecipes() {
    NtalCraftingRecipes.generate(this);
    NtalCookingRecipes.generate(this);
    NtalSmithingRecipes.generate(this);
    NtalStonecuttingRecipes.generate(this);
}
```

新增配方时，去对应生成器的 `generate()` 里加一行调用，再写一个 `private static void` 方法。

### 8.2 生成器统一写法

生成器里不直接碰 `this.items` / `this.output`，统一通过主 Provider 拿：

- `provider.items()`：物品注册表
- `provider.output()`：配方输出
- `provider.hasItem(物品)`：解锁条件
- `NtalRecipeProvider.key("id")`：配方 ID，也是 JSON 文件名

### 8.3 工作台：ShapedRecipeBuilder / ShapelessRecipeBuilder

有序合成：

```java
ShapedRecipeBuilder.shaped(provider.items(), RecipeCategory.MISC, ModItems.EXAMPLE_ITEM.get())
        .pattern("ABA")
        .pattern("B B")
        .pattern("ABA")
        .define('A', ModItems.EXAMPLE_MATERIAL.get())
        .define('B', Items.IRON_INGOT)
        .unlockedBy("has_material", provider.hasItem(ModItems.EXAMPLE_MATERIAL.get()))
        .save(provider.output(), NtalRecipeProvider.key("example_item"));
```

无序合成：

```java
ShapelessRecipeBuilder.shapeless(provider.items(), RecipeCategory.MISC, ModItems.EXAMPLE_NUGGET.get(), 9)
        .requires(ModItems.EXAMPLE_INGOT.get())
        .unlockedBy("has_ingot", provider.hasItem(ModItems.EXAMPLE_INGOT.get()))
        .save(provider.output(), NtalRecipeProvider.key("example_nugget"));
```

### 8.4 熔炉类：SimpleCookingRecipeBuilder

```java
SimpleCookingRecipeBuilder.smelting(
                Ingredient.of(ModItems.EXAMPLE_RAW.get()),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.EXAMPLE_INGOT.get(),
                0.7F,
                200
        )
        .unlockedBy("has_raw", provider.hasItem(ModItems.EXAMPLE_RAW.get()))
        .save(provider.output(), NtalRecipeProvider.key("example_ingot_from_smelting"));
```

常用变体：`smelting` 熔炉、`blasting` 高炉、`smoking` 烟熏炉、`campfireCooking` 营火。

### 8.5 锻造台：SmithingTransformRecipeBuilder

```java
SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(ModItems.EXAMPLE_TEMPLATE.get()),
                Ingredient.of(Items.IRON_SWORD),
                Ingredient.of(ModItems.EXAMPLE_INGOT.get()),
                RecipeCategory.COMBAT,
                ModItems.EXAMPLE_SWORD.get()
        )
        .unlocks("has_template", provider.hasItem(ModItems.EXAMPLE_TEMPLATE.get()))
        .save(provider.output(), NtalRecipeProvider.key("example_sword_smithing"));
```

注意锻造用的是 `.unlocks(...)`，不是 `.unlockedBy(...)`。

### 8.6 切石机：SingleItemRecipeBuilder

```java
SingleItemRecipeBuilder.stonecutting(
                Ingredient.of(ModBlocks.EXAMPLE_STONE.get()),
                RecipeCategory.BUILDING_BLOCKS,
                ModBlocks.EXAMPLE_SLAB.get(),
                2
        )
        .unlockedBy("has_stone", provider.hasItem(ModBlocks.EXAMPLE_STONE.get()))
        .save(provider.output(), NtalRecipeProvider.key("example_slab_from_stonecutting"));
```

### 8.7 酿造台

酿造配方不是 runData 的 JSON，而是启动时通过 `RegisterBrewingRecipesEvent` 注册。`NtalBrewingRecipes.register(...)` 已经在 `NtalMod` 里挂好，需要时直接在方法里写：

```java
builder.addStartMix(ModItems.EXAMPLE_ITEM.get(), Potions.NIGHT_VISION);
builder.addMix(Potions.AWKWARD, ModItems.EXAMPLE_ITEM.get(), Potions.HEALING);
```

改完不需要跑 `runData`。

### 8.8 RecipeCategory 怎么选

常用值：`BUILDING_BLOCKS`、`DECORATIONS`、`REDSTONE`、`TRANSPORTATION`、`TOOLS`、`COMBAT`、`FOOD`、`BREWING`、`MISC`。

### 8.9 常见错误

- 写了方法但忘了在对应生成器的 `generate()` 里调用：不会生成 JSON。
- `pattern` 三行长度不一致：生成失败。
- `pattern` 里不要留没用的字母：不一定报错，但 JSON 会多出无意义的 key。
- 配方 ID 重复：后生成的覆盖先生成的，容易看不出问题。
- 使用了还没注册的物品：编译期直接报错。
- 酿造配方写成了 JSON Provider：不需要，酿造走事件。

---

## 9. 标签：NtalTagProvider

物品标签：

```java
tag(ItemTags.PICKAXES).add(ModItems.EXAMPLE_PICKAXE.get());
tag(ItemTags.SWORDS).add(ModItems.EXAMPLE_SWORD.get());
tag(ItemTags.DURABILITY_ENCHANTABLE).add(ModItems.EXAMPLE_SWORD.get());
```

自定义物品标签：

```java
TagKey<Item> exampleItemTag = TagKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(NtalMod.MODID, "example_items")
);
tag(exampleItemTag).add(ModItems.EXAMPLE_ITEM.get());
```

方块标签：

```java
tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.EXAMPLE_ORE.get());
tag(BlockTags.NEEDS_IRON_TOOL).add(ModBlocks.EXAMPLE_ORE.get());
```

挖掘等级对应关系：

- `NEEDS_STONE_TOOL`：石镐
- `NEEDS_IRON_TOOL`：铁镐
- `NEEDS_DIAMOND_TOOL`：钻石镐

实体、伤害类型这类特殊标签沿用现在的 `NtalEntityTypeTagsProvider`、`NtalDamageTypeTagsProvider`，在 `addTags()` 里写即可。

---

## 10. 新增 Provider 类型的完整步骤

1. 新建类，可以 `implements DataProvider`，也可以继承 `TagsProvider`、`LootTableProvider`、`AdvancementProvider` 等现成基类。
2. 确定输出目录：
   - `PackOutput.Target.RESOURCE_PACK`：写到 `assets/`
   - `PackOutput.Target.DATA_PACK`：写到 `data/`
3. 在 `NtalData.gatherData()` 注册。
4. 需要动态注册表的 Provider，必须先保证 `NtalRegistriesProvider.register(event)` 在它前面执行。
5. 跑 `runData`，确认 JSON 出现后再关掉任务。

示例注册代码：

```java
generator.addProvider(true, new NtalLanguageProvider(output));
generator.addProvider(true, new NtalModelProvider(output));
generator.addProvider(true, new NtalBlockStateProvider(output));
generator.addProvider(true, new NtalEquipmentAssetProvider(output));
generator.addProvider(true, new NtalRecipeProvider.Runner(output, lookup));
generator.addProvider(true, new NtalTagProvider(output, lookup));
generator.addProvider(true, new NtalLootTableProvider(output, lookup));
generator.addProvider(true, NtalAdvancementProvider.create(output, lookup));
```
