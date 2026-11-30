package com.underachiever.alcoholemy.data

import alcoholemy.shared.generated.resources.*

import com.underachiever.alcoholemy.model.AlchemyElement
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.model.Recipe

object AlcoholemyCatalog {

    val elements: List<AlchemyElement> = listOf(
        // =====================================================================
        // STARTER INGREDIENTS & BASICS (isStarter = true)
        // =====================================================================
        AlchemyElement(
            id = "water",
            name = "Water",
            nameRes = Res.string.elem_water_name,
            icon = "💧",
            category = ElementCategory.INGREDIENT,
            flavorText = "Nature's hydrator, or the thing you forgot to drink between rounds.",
            flavorTextRes = Res.string.elem_water_flavor,
            abvText = "0.0% ABV",
            isStarter = true
        ),
        AlchemyElement(
            id = "fire",
            name = "Fire",
            nameRes = Res.string.elem_fire_name,
            icon = "🔥",
            category = ElementCategory.INGREDIENT,
            flavorText = "Heat, distillation, roasting, and questionable bar tricks.",
            flavorTextRes = Res.string.elem_fire_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "grain",
            name = "Grain",
            nameRes = Res.string.elem_grain_name,
            icon = "🌾",
            category = ElementCategory.INGREDIENT,
            flavorText = "Humble barley, wheat, and rye waiting to reach their liquid destiny.",
            flavorTextRes = Res.string.elem_grain_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "yeast",
            name = "Yeast",
            nameRes = Res.string.elem_yeast_name,
            icon = "🦠",
            category = ElementCategory.INGREDIENT,
            flavorText = "Microscopic alchemists that eat sugar and burp pure joy.",
            flavorTextRes = Res.string.elem_yeast_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "sugar",
            name = "Sugar",
            nameRes = Res.string.elem_sugar_name,
            icon = "🧊",
            category = ElementCategory.INGREDIENT,
            flavorText = "Sweet crystalline fuel for fermentation and hangover headaches.",
            flavorTextRes = Res.string.elem_sugar_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "fruit",
            name = "Fruit",
            nameRes = Res.string.elem_fruit_name,
            icon = "🍇",
            category = ElementCategory.INGREDIENT,
            flavorText = "Grapes, apples, and citrus—practically begging to be crushed.",
            flavorTextRes = Res.string.elem_fruit_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "herb",
            name = "Botanicals",
            nameRes = Res.string.elem_herb_name,
            icon = "🌿",
            category = ElementCategory.INGREDIENT,
            flavorText = "Hops, mint, juniper, and mysterious bitter roots.",
            flavorTextRes = Res.string.elem_herb_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "time",
            name = "Time",
            nameRes = Res.string.elem_time_name,
            icon = "⏳",
            category = ElementCategory.INGREDIENT,
            flavorText = "Ages fine whiskey in barrels and erases your memory after midnight.",
            flavorTextRes = Res.string.elem_time_flavor,
            isStarter = true
        ),
        // Starter Actions & Scenarios so players can experiment right away or unlock more!
        AlchemyElement(
            id = "music",
            name = "Music",
            nameRes = Res.string.elem_music_name,
            icon = "🎵",
            category = ElementCategory.SCENARIO,
            flavorText = "A thumping bassline that convinces you that you have rhythm.",
            flavorTextRes = Res.string.elem_music_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "phone",
            name = "Phone",
            nameRes = Res.string.elem_phone_name,
            icon = "📱",
            category = ElementCategory.SCENARIO,
            flavorText = "A pocket portal to your ex, your boss, and impulse purchases.",
            flavorTextRes = Res.string.elem_phone_flavor,
            isStarter = true
        ),
        AlchemyElement(
            id = "crowd",
            name = "Crowd",
            nameRes = Res.string.elem_crowd_name,
            icon = "👥",
            category = ElementCategory.SCENARIO,
            flavorText = "Strangers, friends, and future witnesses to your bad decisions.",
            flavorTextRes = Res.string.elem_crowd_flavor,
            isStarter = true
        ),

        // =====================================================================
        // CRAFTED INGREDIENTS & MIXERS
        // =====================================================================
        AlchemyElement(
            id = "ice",
            name = "Ice",
            nameRes = Res.string.elem_ice_name,
            icon = "❄️",
            category = ElementCategory.INGREDIENT,
            flavorText = "Cold, hard water. Shaken or stirred.",
            flavorTextRes = Res.string.elem_ice_flavor
        ),
        AlchemyElement(
            id = "roasted_grain",
            name = "Roasted Malt",
            nameRes = Res.string.elem_roasted_grain_name,
            icon = "🌰",
            category = ElementCategory.INGREDIENT,
            flavorText = "Dark, toasty grain scorched to chocolate-coffee perfection.",
            flavorTextRes = Res.string.elem_roasted_grain_flavor
        ),
        AlchemyElement(
            id = "hops",
            name = "Hops",
            nameRes = Res.string.elem_hops_name,
            icon = "🌱",
            category = ElementCategory.INGREDIENT,
            flavorText = "Piney, citrusy bitter cones that make craft bros write 400-word reviews.",
            flavorTextRes = Res.string.elem_hops_flavor
        ),
        AlchemyElement(
            id = "oak_barrel",
            name = "Oak Barrel",
            nameRes = Res.string.elem_oak_barrel_name,
            icon = "🛢️",
            category = ElementCategory.INGREDIENT,
            flavorText = "Charred timber vessel where clear moonshine becomes liquid gold.",
            flavorTextRes = Res.string.elem_oak_barrel_flavor
        ),
        AlchemyElement(
            id = "carbonation",
            name = "Bubbles",
            nameRes = Res.string.elem_carbonation_name,
            icon = "🫧",
            category = ElementCategory.INGREDIENT,
            flavorText = "Effervescent fizz that delivers alcohol to your bloodstream twice as fast.",
            flavorTextRes = Res.string.elem_carbonation_flavor
        ),
        AlchemyElement(
            id = "citrus",
            name = "Lime & Citrus",
            nameRes = Res.string.elem_citrus_name,
            icon = "🍋",
            category = ElementCategory.INGREDIENT,
            flavorText = "Tart, zesty life preserver for tequila and rum.",
            flavorTextRes = Res.string.elem_citrus_flavor
        ),
        AlchemyElement(
            id = "agave",
            name = "Blue Agave",
            nameRes = Res.string.elem_agave_name,
            icon = "🌵",
            category = ElementCategory.INGREDIENT,
            flavorText = "Spiky desert succulent harboring chaotic weekend energy.",
            flavorTextRes = Res.string.elem_agave_flavor
        ),
        AlchemyElement(
            id = "potato",
            name = "Potato",
            nameRes = Res.string.elem_potato_name,
            icon = "🥔",
            category = ElementCategory.INGREDIENT,
            flavorText = "Boil 'em, mash 'em, ferment and distill 'em into vodka.",
            flavorTextRes = Res.string.elem_potato_flavor
        ),
        AlchemyElement(
            id = "coffee",
            name = "Coffee",
            nameRes = Res.string.elem_coffee_name,
            icon = "☕",
            category = ElementCategory.INGREDIENT,
            flavorText = "Roasted bean juice to trick your brain into thinking it's still early.",
            flavorTextRes = Res.string.elem_coffee_flavor
        ),
        AlchemyElement(
            id = "cream",
            name = "Cream",
            nameRes = Res.string.elem_cream_name,
            icon = "🥛",
            category = ElementCategory.INGREDIENT,
            flavorText = "Rich dairy velvet. Never, ever mix directly with lime juice.",
            flavorTextRes = Res.string.elem_cream_flavor
        ),
        AlchemyElement(
            id = "cola",
            name = "Cola",
            nameRes = Res.string.elem_cola_name,
            icon = "🥤",
            category = ElementCategory.INGREDIENT,
            flavorText = "Caramel fizzy syrup that masks the burn of bottom-shelf liquor.",
            flavorTextRes = Res.string.elem_cola_flavor
        ),
        AlchemyElement(
            id = "energy_drink",
            name = "Energy Drink",
            nameRes = Res.string.elem_energy_drink_name,
            icon = "⚡",
            category = ElementCategory.INGREDIENT,
            flavorText = "Neon taurine battery acid that gives your poor decisions wings.",
            flavorTextRes = Res.string.elem_energy_drink_flavor
        ),
        AlchemyElement(
            id = "tonic",
            name = "Tonic Water",
            nameRes = Res.string.elem_tonic_name,
            icon = "🧪",
            category = ElementCategory.INGREDIENT,
            flavorText = "Bitter quinine fizz that glows under club blacklights.",
            flavorTextRes = Res.string.elem_tonic_flavor
        ),
        AlchemyElement(
            id = "ginger_beer",
            name = "Ginger Beer",
            nameRes = Res.string.elem_ginger_beer_name,
            icon = "🫚",
            category = ElementCategory.INGREDIENT,
            flavorText = "Spicy, snappy root brew demanding a copper mug.",
            flavorTextRes = Res.string.elem_ginger_beer_flavor
        ),
        AlchemyElement(
            id = "tomato_juice",
            name = "Tomato Juice",
            nameRes = Res.string.elem_tomato_juice_name,
            icon = "🍅",
            category = ElementCategory.INGREDIENT,
            flavorText = "Savory red nectar only consumed on airplanes or at 11 AM Sunday.",
            flavorTextRes = Res.string.elem_tomato_juice_flavor
        ),
        AlchemyElement(
            id = "bitters",
            name = "Aromatic Bitters",
            nameRes = Res.string.elem_bitters_name,
            icon = "🧴",
            category = ElementCategory.INGREDIENT,
            flavorText = "Bartender's salt and pepper—two dashes of concentrated herbal mystery.",
            flavorTextRes = Res.string.elem_bitters_flavor
        ),
        AlchemyElement(
            id = "salt",
            name = "Salt",
            nameRes = Res.string.elem_salt_name,
            icon = "🧂",
            category = ElementCategory.INGREDIENT,
            flavorText = "Crystals from evaporated tears or ocean spray, essential for rims and shots.",
            flavorTextRes = Res.string.elem_salt_flavor
        ),
        AlchemyElement(
            id = "coconut",
            name = "Coconut",
            nameRes = Res.string.elem_coconut_name,
            icon = "🥥",
            category = ElementCategory.INGREDIENT,
            flavorText = "Tropical Vacation in a hard shell.",
            flavorTextRes = Res.string.elem_coconut_flavor
        ),
        AlchemyElement(
            id = "honey",
            name = "Honey",
            nameRes = Res.string.elem_honey_name,
            icon = "🍯",
            category = ElementCategory.INGREDIENT,
            flavorText = "Liquid gold from industrious bees, ready for Viking fermentation.",
            flavorTextRes = Res.string.elem_honey_flavor
        ),
        AlchemyElement(
            id = "mint",
            name = "Fresh Mint",
            nameRes = Res.string.elem_mint_name,
            icon = "🍃",
            category = ElementCategory.INGREDIENT,
            flavorText = "Cool, fragrant leaves waiting to be muddled into oblivion.",
            flavorTextRes = Res.string.elem_mint_flavor
        ),

        // =====================================================================
        // FERMENTED BREWS & WINES
        // =====================================================================
        AlchemyElement(
            id = "beer",
            name = "Beer",
            nameRes = Res.string.elem_beer_name,
            icon = "🍺",
            category = ElementCategory.FERMENTED,
            flavorText = "Ancient liquid bread and the cornerstone of civilization.",
            flavorTextRes = Res.string.elem_beer_flavor,
            abvText = "5.0% ABV"
        ),
        AlchemyElement(
            id = "stout",
            name = "Irish Stout",
            nameRes = Res.string.elem_stout_name,
            icon = " Guinness".trim().let { "🖤" },
            category = ElementCategory.FERMENTED,
            flavorText = "Pitch-black, creamy roasted pint that eats like a meal.",
            flavorTextRes = Res.string.elem_stout_flavor,
            abvText = "4.2% ABV"
        ),
        AlchemyElement(
            id = "ipa",
            name = "Hazy IPA",
            nameRes = Res.string.elem_ipa_name,
            icon = "🌲",
            category = ElementCategory.FERMENTED,
            flavorText = "Hop-bombed craft brew served by a guy with a waxed mustache.",
            flavorTextRes = Res.string.elem_ipa_flavor,
            abvText = "7.2% ABV"
        ),
        AlchemyElement(
            id = "wine",
            name = "Wine",
            nameRes = Res.string.elem_wine_name,
            icon = "🍷",
            category = ElementCategory.FERMENTED,
            flavorText = "Fermented grape juice for classy dinners or couch confessions.",
            flavorTextRes = Res.string.elem_wine_flavor,
            abvText = "13.5% ABV"
        ),
        AlchemyElement(
            id = "champagne",
            name = "Champagne",
            nameRes = Res.string.elem_champagne_name,
            icon = "🍾",
            category = ElementCategory.FERMENTED,
            flavorText = "Sparkling celebration fuel with a weaponized cork.",
            flavorTextRes = Res.string.elem_champagne_flavor,
            abvText = "12.0% ABV"
        ),
        AlchemyElement(
            id = "cider",
            name = "Hard Cider",
            nameRes = Res.string.elem_cider_name,
            icon = "🍎",
            category = ElementCategory.FERMENTED,
            flavorText = "Crisp orchard autumn in a pint glass.",
            flavorTextRes = Res.string.elem_cider_flavor,
            abvText = "5.5% ABV"
        ),
        AlchemyElement(
            id = "mead",
            name = "Mead",
            nameRes = Res.string.elem_mead_name,
            icon = "🛡️",
            category = ElementCategory.FERMENTED,
            flavorText = "Fermented honey wine worthy of a tavern bard or Viking raid.",
            flavorTextRes = Res.string.elem_mead_flavor,
            abvText = "11.0% ABV"
        ),
        AlchemyElement(
            id = "sake",
            name = "Sake",
            nameRes = Res.string.elem_sake_name,
            icon = "🍶",
            category = ElementCategory.FERMENTED,
            flavorText = "Polished rice brew served warm or chilled in tiny ceramic cups.",
            flavorTextRes = Res.string.elem_sake_flavor,
            abvText = "15.0% ABV"
        ),
        AlchemyElement(
            id = "vermouth",
            name = "Vermouth",
            nameRes = Res.string.elem_vermouth_name,
            icon = "🥀",
            category = ElementCategory.FERMENTED,
            flavorText = "Botanical-fortified wine that whispers across a martini glass.",
            flavorTextRes = Res.string.elem_vermouth_flavor,
            abvText = "17.0% ABV"
        ),

        // =====================================================================
        // DISTILLED SPIRITS & LIQUEURS
        // =====================================================================
        AlchemyElement(
            id = "alcohol",
            name = "Pure Spirit",
            nameRes = Res.string.elem_alcohol_name,
            icon = "⚗️",
            category = ElementCategory.SPIRIT,
            flavorText = "Aqua Vitae—the distilled essence of fermentation.",
            flavorTextRes = Res.string.elem_alcohol_flavor,
            abvText = "40-95% ABV"
        ),
        AlchemyElement(
            id = "vodka",
            name = "Vodka",
            nameRes = Res.string.elem_vodka_name,
            icon = "🧊",
            category = ElementCategory.SPIRIT,
            flavorText = "Clear, neutral, odorless stealth spirit that blends into anything.",
            flavorTextRes = Res.string.elem_vodka_flavor,
            abvText = "40.0% ABV"
        ),
        AlchemyElement(
            id = "whiskey",
            name = "Whiskey",
            nameRes = Res.string.elem_whiskey_name,
            icon = "🥃",
            category = ElementCategory.SPIRIT,
            flavorText = "Barrel-aged grain spirit tastes like oak, vanilla, and bold confidence.",
            flavorTextRes = Res.string.elem_whiskey_flavor,
            abvText = "43.0% ABV"
        ),
        AlchemyElement(
            id = "scotch",
            name = "Single Malt Scotch",
            nameRes = Res.string.elem_scotch_name,
            icon = "🏴󠁧󠁢󠁳󠁣󠁴󠁿",
            category = ElementCategory.SPIRIT,
            flavorText = "Smoky campfire peat and 18 years of dignified contemplation.",
            flavorTextRes = Res.string.elem_scotch_flavor,
            abvText = "46.0% ABV"
        ),
        AlchemyElement(
            id = "rum",
            name = "Rum",
            nameRes = Res.string.elem_rum_name,
            icon = "🏴‍☠️",
            category = ElementCategory.SPIRIT,
            flavorText = "Distilled sugarcane spirit favored by pirates and beach bums.",
            flavorTextRes = Res.string.elem_rum_flavor,
            abvText = "40.0% ABV"
        ),
        AlchemyElement(
            id = "tequila",
            name = "Tequila",
            nameRes = Res.string.elem_tequila_name,
            icon = "🦎",
            category = ElementCategory.SPIRIT,
            flavorText = "Liquid courage distilled from blue agave. Rarefied chaos in a shot glass.",
            flavorTextRes = Res.string.elem_tequila_flavor,
            abvText = "40.0% ABV"
        ),
        AlchemyElement(
            id = "mezcal",
            name = "Mezcal",
            nameRes = Res.string.elem_mezcal_name,
            icon = "💨",
            category = ElementCategory.SPIRIT,
            flavorText = "Tequila's smoky, mysterious cousin roasted in underground fire pits.",
            flavorTextRes = Res.string.elem_mezcal_flavor,
            abvText = "45.0% ABV"
        ),
        AlchemyElement(
            id = "gin",
            name = "Gin",
            nameRes = Res.string.elem_gin_name,
            icon = "🌲",
            category = ElementCategory.SPIRIT,
            flavorText = "A sophisticated bouquet of juniper berries and herbal botanicals.",
            flavorTextRes = Res.string.elem_gin_flavor,
            abvText = "42.0% ABV"
        ),
        AlchemyElement(
            id = "brandy",
            name = "Brandy",
            nameRes = Res.string.elem_brandy_name,
            icon = "🍇",
            category = ElementCategory.SPIRIT,
            flavorText = "Distilled wine best swirled in a snifter by a roaring fireplace.",
            flavorTextRes = Res.string.elem_brandy_flavor,
            abvText = "40.0% ABV"
        ),
        AlchemyElement(
            id = "absinthe",
            name = "Absinthe",
            nameRes = Res.string.elem_absinthe_name,
            icon = "🧚",
            category = ElementCategory.SPIRIT,
            flavorText = "The Green Fairy. High-proof wormwood elixir of 19th-century poets.",
            flavorTextRes = Res.string.elem_absinthe_flavor,
            abvText = "68.0% ABV"
        ),
        AlchemyElement(
            id = "irish_cream",
            name = "Irish Cream",
            nameRes = Res.string.elem_irish_cream_name,
            icon = "☘️",
            category = ElementCategory.SPIRIT,
            flavorText = "Sweet whiskey-laced cream that goes down dangerously like chocolate milk.",
            flavorTextRes = Res.string.elem_irish_cream_flavor,
            abvText = "17.0% ABV"
        ),
        AlchemyElement(
            id = "coffee_liqueur",
            name = "Coffee Liqueur",
            nameRes = Res.string.elem_coffee_liqueur_name,
            icon = "🫘",
            category = ElementCategory.SPIRIT,
            flavorText = "Dark, sweet espresso spirit that ties the room together.",
            flavorTextRes = Res.string.elem_coffee_liqueur_flavor,
            abvText = "20.0% ABV"
        ),
        AlchemyElement(
            id = "triple_sec",
            name = "Orange Liqueur",
            nameRes = Res.string.elem_triple_sec_name,
            icon = "🍊",
            category = ElementCategory.SPIRIT,
            flavorText = "Sweet citrus peel liqueur hiding in every top-shelf margarita.",
            flavorTextRes = Res.string.elem_triple_sec_flavor,
            abvText = "30.0% ABV"
        ),
        AlchemyElement(
            id = "herbal_liqueur",
            name = "Jäger / Herbal Liqueur",
            nameRes = Res.string.elem_herbal_liqueur_name,
            icon = "🦌",
            category = ElementCategory.SPIRIT,
            flavorText = "56 secret herbs and spices traditionally served straight from the freezer.",
            flavorTextRes = Res.string.elem_herbal_liqueur_flavor,
            abvText = "35.0% ABV"
        ),
        AlchemyElement(
            id = "moonshine",
            name = "Moonshine",
            nameRes = Res.string.elem_moonshine_name,
            icon = "🫙",
            category = ElementCategory.SPIRIT,
            flavorText = "Unaged rustic corn spirit bottled in a classic mason jar.",
            flavorTextRes = Res.string.elem_moonshine_flavor,
            abvText = "75.0% ABV"
        ),

        // =====================================================================
        // COCKTAILS & SHOTS
        // =====================================================================
        AlchemyElement(
            id = "irish_car_bomb",
            name = "Irish Car Bomb",
            nameRes = Res.string.elem_irish_car_bomb_name,
            icon = "💣",
            category = ElementCategory.COCKTAIL,
            flavorText = "A shot of Irish Cream and Whiskey dropped into a pint of Stout—famous for curdling if left sitting too long.",
            flavorTextRes = Res.string.elem_irish_car_bomb_flavor,
            abvText = "8.5% ABV"
        ),
        AlchemyElement(
            id = "margarita",
            name = "Margarita",
            nameRes = Res.string.elem_margarita_name,
            icon = "🍸",
            category = ElementCategory.COCKTAIL,
            flavorText = "Tequila, lime, and salt on the rim. Dangerously refreshing in a fishbowl.",
            flavorTextRes = Res.string.elem_margarita_flavor,
            abvText = "18.0% ABV"
        ),
        AlchemyElement(
            id = "mojito",
            name = "Mojito",
            nameRes = Res.string.elem_mojito_name,
            icon = "🌿",
            category = ElementCategory.COCKTAIL,
            flavorText = "Muddled mint, lime, sugar, and rum. Every busy bartender's secret nemesis.",
            flavorTextRes = Res.string.elem_mojito_flavor,
            abvText = "13.0% ABV"
        ),
        AlchemyElement(
            id = "old_fashioned",
            name = "Old Fashioned",
            nameRes = Res.string.elem_old_fashioned_name,
            icon = "🥃",
            category = ElementCategory.COCKTAIL,
            flavorText = "Whiskey, sugar, bitters, and ice. Timeless, stoic, and dangerously strong.",
            flavorTextRes = Res.string.elem_old_fashioned_flavor,
            abvText = "32.0% ABV"
        ),
        AlchemyElement(
            id = "martini",
            name = "Dry Martini",
            nameRes = Res.string.elem_martini_name,
            icon = "🍸",
            category = ElementCategory.COCKTAIL,
            flavorText = "Gin and a polite nod in the direction of France. Shaken or stirred.",
            flavorTextRes = Res.string.elem_martini_flavor,
            abvText = "30.0% ABV"
        ),
        AlchemyElement(
            id = "moscow_mule",
            name = "Moscow Mule",
            nameRes = Res.string.elem_moscow_mule_name,
            icon = "🫏",
            category = ElementCategory.COCKTAIL,
            flavorText = "Vodka, spicy ginger beer, and lime in an icy copper mug.",
            flavorTextRes = Res.string.elem_moscow_mule_flavor,
            abvText = "12.0% ABV"
        ),
        AlchemyElement(
            id = "bloody_mary",
            name = "Bloody Mary",
            nameRes = Res.string.elem_bloody_mary_name,
            icon = "🌶️",
            category = ElementCategory.COCKTAIL,
            flavorText = "Vodka and spicy tomato salad in a glass. Socially acceptable breakfast cocktail.",
            flavorTextRes = Res.string.elem_bloody_mary_flavor,
            abvText = "12.0% ABV"
        ),
        AlchemyElement(
            id = "mimosa",
            name = "Mimosa",
            nameRes = Res.string.elem_mimosa_name,
            icon = "🥂",
            category = ElementCategory.COCKTAIL,
            flavorText = "Champagne with a performative splash of citrus juice for brunch plausible deniability.",
            flavorTextRes = Res.string.elem_mimosa_flavor,
            abvText = "10.0% ABV"
        ),
        AlchemyElement(
            id = "white_russian",
            name = "White Russian",
            nameRes = Res.string.elem_white_russian_name,
            icon = "🎳",
            category = ElementCategory.COCKTAIL,
            flavorText = "Vodka, coffee liqueur, and cream. Best enjoyed in a bathrobe.",
            flavorTextRes = Res.string.elem_white_russian_flavor,
            abvText = "18.0% ABV"
        ),
        AlchemyElement(
            id = "espresso_martini",
            name = "Espresso Martini",
            nameRes = Res.string.elem_espresso_martini_name,
            icon = "☕",
            category = ElementCategory.COCKTAIL,
            flavorText = "Rich roasted espresso shaken ice-cold with vodka to a velvety crema foam.",
            flavorTextRes = Res.string.elem_espresso_martini_flavor,
            abvText = "20.0% ABV"
        ),
        AlchemyElement(
            id = "jagerbomb",
            name = "Jägerbomb",
            nameRes = Res.string.elem_jagerbomb_name,
            icon = "🦌",
            category = ElementCategory.COCKTAIL,
            flavorText = "Herbal liqueur depth-charged into an energy drink. Smells like 2009.",
            flavorTextRes = Res.string.elem_jagerbomb_flavor,
            abvText = "14.0% ABV"
        ),
        AlchemyElement(
            id = "rum_and_coke",
            name = "Rum & Coke",
            nameRes = Res.string.elem_rum_and_coke_name,
            icon = "🥤",
            category = ElementCategory.COCKTAIL,
            flavorText = "The universal well drink. Add lime and call it a Cuba Libre.",
            flavorTextRes = Res.string.elem_rum_and_coke_flavor,
            abvText = "12.0% ABV"
        ),
        AlchemyElement(
            id = "gin_and_tonic",
            name = "Gin & Tonic",
            nameRes = Res.string.elem_gin_and_tonic_name,
            icon = "🍋",
            category = ElementCategory.COCKTAIL,
            flavorText = "Crisp botanical fizz that fought off malaria and conquered patio season.",
            flavorTextRes = Res.string.elem_gin_and_tonic_flavor,
            abvText = "11.0% ABV"
        ),
        AlchemyElement(
            id = "long_island",
            name = "Long Island Iced Tea",
            nameRes = Res.string.elem_long_island_name,
            icon = "🏝️",
            category = ElementCategory.COCKTAIL,
            flavorText = "Five clear spirits trench-coated in a splash of cola pretending to be iced tea.",
            flavorTextRes = Res.string.elem_long_island_flavor,
            abvText = "22.0% ABV"
        ),
        AlchemyElement(
            id = "pina_colada",
            name = "Piña Colada",
            nameRes = Res.string.elem_pina_colada_name,
            icon = "🍍",
            category = ElementCategory.COCKTAIL,
            flavorText = "Rum, coconut, and tropical fruit blended for getting caught in the rain.",
            flavorTextRes = Res.string.elem_pina_colada_flavor,
            abvText = "13.0% ABV"
        ),
        AlchemyElement(
            id = "sangria",
            name = "Sangria",
            nameRes = Res.string.elem_sangria_name,
            icon = "🍷",
            category = ElementCategory.COCKTAIL,
            flavorText = "Wine punch loaded with boozy fruit chunks that ambush you at the bottom.",
            flavorTextRes = Res.string.elem_sangria_flavor,
            abvText = "14.0% ABV"
        ),
        AlchemyElement(
            id = "irish_coffee",
            name = "Irish Coffee",
            nameRes = Res.string.elem_irish_coffee_name,
            icon = "☘️",
            category = ElementCategory.COCKTAIL,
            flavorText = "Hot coffee, Irish whiskey, sugar, and a collar of cold cream.",
            flavorTextRes = Res.string.elem_irish_coffee_flavor,
            abvText = "11.0% ABV"
        ),
        AlchemyElement(
            id = "boilermaker",
            name = "Boilermaker",
            nameRes = Res.string.elem_boilermaker_name,
            icon = "🔨",
            category = ElementCategory.COCKTAIL,
            flavorText = "A shot of whiskey and a beer chaser. Zero frills, maximum efficiency.",
            flavorTextRes = Res.string.elem_boilermaker_flavor,
            abvText = "10.0% ABV"
        ),
        AlchemyElement(
            id = "flaming_shot",
            name = "Flaming Shot",
            nameRes = Res.string.elem_flaming_shot_name,
            icon = "☄️",
            category = ElementCategory.COCKTAIL,
            flavorText = "A theatrical bar-top presentation with a flickering blue flame on top.",
            flavorTextRes = Res.string.elem_flaming_shot_flavor,
            abvText = "50.0% ABV"
        ),
        AlchemyElement(
            id = "sake_bomb",
            name = "Sake Bomb",
            nameRes = Res.string.elem_sake_bomb_name,
            icon = "🥢",
            category = ElementCategory.COCKTAIL,
            flavorText = "A ceramic sake cup balanced on chopsticks over a fizzy glass of lager.",
            flavorTextRes = Res.string.elem_sake_bomb_flavor,
            abvText = "8.0% ABV"
        ),
        AlchemyElement(
            id = "jungle_juice",
            name = "Jungle Juice",
            nameRes = Res.string.elem_jungle_juice_name,
            icon = "🪣",
            category = ElementCategory.COCKTAIL,
            flavorText = "Mystery fruit punch mixed in a five-gallon cooler with floating orange slices.",
            flavorTextRes = Res.string.elem_jungle_juice_flavor,
            abvText = "19.0% ABV"
        ),

        // =====================================================================
        // ACTIONS
        // =====================================================================
        AlchemyElement(
            id = "dancing",
            name = "Dancing",
            nameRes = Res.string.elem_dancing_name,
            icon = "🕺",
            category = ElementCategory.ACTION,
            flavorText = "Rhythmic flailing that feels like Michael Jackson and looks like Elaine Benes.",
            flavorTextRes = Res.string.elem_dancing_flavor
        ),
        AlchemyElement(
            id = "karaoke",
            name = "Karaoke",
            nameRes = Res.string.elem_karaoke_name,
            icon = "🎤",
            category = ElementCategory.ACTION,
            flavorText = "Screaming 'Mr. Brightside' or 'Bohemian Rhapsody' off-key into a sticky mic.",
            flavorTextRes = Res.string.elem_karaoke_flavor
        ),
        AlchemyElement(
            id = "drunk_texting",
            name = "Drunk Texting",
            nameRes = Res.string.elem_drunk_texting_name,
            icon = "📲",
            category = ElementCategory.ACTION,
            flavorText = "'u up??' sent at 2:47 AM with zero spellcheck and infinite audacity.",
            flavorTextRes = Res.string.elem_drunk_texting_flavor
        ),
        AlchemyElement(
            id = "flirting",
            name = "Bold Flirting",
            nameRes = Res.string.elem_flirting_name,
            icon = "😏",
            category = ElementCategory.ACTION,
            flavorText = "Winking with both eyes and deploying a pickup line from 2004.",
            flavorTextRes = Res.string.elem_flirting_flavor
        ),
        AlchemyElement(
            id = "crying",
            name = "Emotional Crying",
            nameRes = Res.string.elem_crying_name,
            icon = "😭",
            category = ElementCategory.ACTION,
            flavorText = "Sobbing in the bathroom stall because your Uber driver had a really nice dog.",
            flavorTextRes = Res.string.elem_crying_flavor
        ),
        AlchemyElement(
            id = "online_shopping",
            name = "Impulse Shopping",
            nameRes = Res.string.elem_online_shopping_name,
            icon = "🛒",
            category = ElementCategory.ACTION,
            flavorText = "One-click ordering a medieval broadsword and a 12-pack of kazoo sets.",
            flavorTextRes = Res.string.elem_online_shopping_flavor
        ),
        AlchemyElement(
            id = "gambling",
            name = "All-In Gambling",
            nameRes = Res.string.elem_gambling_name,
            icon = "🎰",
            category = ElementCategory.ACTION,
            flavorText = "Putting rent money on 17 Black because it 'feels lucky tonight'.",
            flavorTextRes = Res.string.elem_gambling_flavor
        ),
        AlchemyElement(
            id = "toast_speech",
            name = "Unfiltered Toast",
            nameRes = Res.string.elem_toast_speech_name,
            icon = "🥂",
            category = ElementCategory.ACTION,
            flavorText = "Clinking a fork against a glass to say things that should have stayed secret.",
            flavorTextRes = Res.string.elem_toast_speech_flavor
        ),
        AlchemyElement(
            id = "brawling",
            name = "Loud Sports Debate",
            nameRes = Res.string.elem_brawling_name,
            icon = "🗣️",
            category = ElementCategory.ACTION,
            flavorText = "Passionate arguing about a 1998 referee call with everyone at the counter.",
            flavorTextRes = Res.string.elem_brawling_flavor
        ),

        // =====================================================================
        // SCENARIOS
        // =====================================================================
        AlchemyElement(
            id = "dive_bar",
            name = "Dive Bar",
            nameRes = Res.string.elem_dive_bar_name,
            icon = "🏮",
            category = ElementCategory.SCENARIO,
            flavorText = "Neon beer signs, sticky floors, cash-only register, and a jukebox stuck on classic rock.",
            flavorTextRes = Res.string.elem_dive_bar_flavor
        ),
        AlchemyElement(
            id = "nightclub",
            name = "Nightclub",
            nameRes = Res.string.elem_nightclub_name,
            icon = "🪩",
            category = ElementCategory.SCENARIO,
            flavorText = "$22 cover charge, laser beams, and bass loud enough to rearrange your organs.",
            flavorTextRes = Res.string.elem_nightclub_flavor
        ),
        AlchemyElement(
            id = "wedding",
            name = "Open-Bar Wedding",
            nameRes = Res.string.elem_wedding_name,
            icon = "💒",
            category = ElementCategory.SCENARIO,
            flavorText = "Free top-shelf liquor, distant relatives, and a dangerous microphone near the cake.",
            flavorTextRes = Res.string.elem_wedding_flavor
        ),
        AlchemyElement(
            id = "office_party",
            name = "Holiday Office Party",
            nameRes = Res.string.elem_office_party_name,
            icon = "👔",
            category = ElementCategory.SCENARIO,
            flavorText = "Drink tickets, awkward small talk with the CEO, and career hazards around every corner.",
            flavorTextRes = Res.string.elem_office_party_flavor
        ),
        AlchemyElement(
            id = "first_date",
            name = "First Date",
            nameRes = Res.string.elem_first_date_name,
            icon = "🕯️",
            category = ElementCategory.SCENARIO,
            flavorText = "Trying to look mysterious and composed while calculating the bill split.",
            flavorTextRes = Res.string.elem_first_date_flavor
        ),
        AlchemyElement(
            id = "frat_party",
            name = "Basement Frat Party",
            nameRes = Res.string.elem_frat_party_name,
            icon = "🏠",
            category = ElementCategory.SCENARIO,
            flavorText = "Red solo cups, ping-pong balls on the floor, and zero furniture survival.",
            flavorTextRes = Res.string.elem_frat_party_flavor
        ),
        AlchemyElement(
            id = "brunch",
            name = "Sunday Brunch",
            nameRes = Res.string.elem_brunch_name,
            icon = "🥞",
            category = ElementCategory.SCENARIO,
            flavorText = "Sunglasses indoors, eggs benedict, and dissecting last night's crimes.",
            flavorTextRes = Res.string.elem_brunch_flavor
        ),
        AlchemyElement(
            id = "vegas",
            name = "Las Vegas Strip",
            nameRes = Res.string.elem_vegas_name,
            icon = "🎲",
            category = ElementCategory.SCENARIO,
            flavorText = "No clocks, free casino drinks, and a 24-hour Elvis wedding chapel.",
            flavorTextRes = Res.string.elem_vegas_flavor
        ),
        AlchemyElement(
            id = "late_night_diner",
            name = "2 AM Taco Stand",
            nameRes = Res.string.elem_late_night_diner_name,
            icon = "🌮",
            category = ElementCategory.SCENARIO,
            flavorText = "Fluorescent lights and greasy burritos that taste like Michelin-star cuisine.",
            flavorTextRes = Res.string.elem_late_night_diner_flavor
        ),

        // =====================================================================
        // CONSEQUENCES & REGRETS (THE GRAND FINALE TIER — COMEDIC & CARTOONISH)
        // =====================================================================
        AlchemyElement(
            id = "being_single",
            name = "Being Single",
            nameRes = Res.string.elem_being_single_name,
            icon = "💔",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Your date watched you mix an Irish Car Bomb and attempt the Worm on a sticky dance floor. Relationship status: Solo.",
            flavorTextRes = Res.string.elem_being_single_flavor
        ),
        AlchemyElement(
            id = "curdled_regret",
            name = "Curdled Mixer Disaster",
            nameRes = Res.string.elem_curdled_regret_name,
            icon = "🧀",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Wait more than 6 seconds and the acidic stout curdles the cream into a lumpy cottage-cheese science experiment.",
            flavorTextRes = Res.string.elem_curdled_regret_flavor
        ),
        AlchemyElement(
            id = "hangover",
            name = "Groggy Sunday Morning",
            nameRes = Res.string.elem_hangover_name,
            icon = "⏰",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Sunglasses indoors, a desperate craving for hashbrowns, and a solemn vow to drink more water.",
            flavorTextRes = Res.string.elem_hangover_flavor
        ),
        AlchemyElement(
            id = "blocked_by_ex",
            name = "Blocked Everywhere",
            nameRes = Res.string.elem_blocked_by_ex_name,
            icon = "🚫",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Blocked on iMessage, Instagram, LinkedIn, and somehow even Venmo.",
            flavorTextRes = Res.string.elem_blocked_by_ex_flavor
        ),
        AlchemyElement(
            id = "viral_tiktok",
            name = "4M Views on TikTok",
            nameRes = Res.string.elem_viral_tiktok_name,
            icon = "📹",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Your off-key karaoke solo is now the #1 trending comedy sound of the week.",
            flavorTextRes = Res.string.elem_viral_tiktok_flavor
        ),
        AlchemyElement(
            id = "hr_meeting",
            name = "9 AM HR Meeting",
            nameRes = Res.string.elem_hr_meeting_name,
            icon = "📋",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Subject: 'Follow-up regarding Friday's photocopier incident and challenging the VP to an arm-wrestle.'",
            flavorTextRes = Res.string.elem_hr_meeting_flavor
        ),
        AlchemyElement(
            id = "vegas_marriage",
            name = "Accidental Vegas Marriage",
            nameRes = Res.string.elem_vegas_marriage_name,
            icon = "💍",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Officiated by an Elvis impersonator at 4:15 AM. You don't even know their middle name.",
            flavorTextRes = Res.string.elem_vegas_marriage_flavor
        ),
        AlchemyElement(
            id = "mystery_packages",
            name = "Mystery Cardboard Boxes",
            nameRes = Res.string.elem_mystery_packages_name,
            icon = "📦",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Surprise delivery! Late-Night You ordered an inflatable kayak and 40 pounds of gourmet cheese.",
            flavorTextRes = Res.string.elem_mystery_packages_flavor
        ),
        AlchemyElement(
            id = "missing_eyebrows",
            name = "Scorched Cocktail Umbrella",
            nameRes = Res.string.elem_missing_eyebrows_name,
            icon = "🧯",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "The theatrical flaming garnish flared up and turned the little paper umbrella into a birthday sparkler.",
            flavorTextRes = Res.string.elem_missing_eyebrows_flavor
        ),
        AlchemyElement(
            id = "broken_table",
            name = "Collapsed Ping-Pong Table",
            nameRes = Res.string.elem_broken_table_name,
            icon = "🏓",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Somebody leaned on the flimsy folding table and sent forty plastic cups flying across the room.",
            flavorTextRes = Res.string.elem_broken_table_flavor
        ),
        AlchemyElement(
            id = "ruined_wedding",
            name = "Toppled Wedding Cake",
            nameRes = Res.string.elem_ruined_wedding_name,
            icon = "🎂",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Your toast started with 'I didn't think they'd last' and ended with four tiers of lopsided buttercream.",
            flavorTextRes = Res.string.elem_ruined_wedding_flavor
        ),
        AlchemyElement(
            id = "the_dude",
            name = "The Dude Abides",
            nameRes = Res.string.elem_the_dude_name,
            icon = "🕶️",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Zero stress, bowling slippers on, White Russian in hand. That rug really tied the room together.",
            flavorTextRes = Res.string.elem_the_dude_flavor
        ),
        AlchemyElement(
            id = "wide_awake_drunk",
            name = "3 AM Ceiling Stare",
            nameRes = Res.string.elem_wide_awake_drunk_name,
            icon = "🦉",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Wide awake at 3:30 AM alphabetizing your spice rack because you mixed espresso with an energy drink.",
            flavorTextRes = Res.string.elem_wide_awake_drunk_flavor
        ),
        AlchemyElement(
            id = "lost_one_shoe",
            name = "Waking Up With One Shoe",
            nameRes = Res.string.elem_lost_one_shoe_name,
            icon = "👟",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Where is the left sneaker? Why is there a traffic cone in the hallway? Nobody knows.",
            flavorTextRes = Res.string.elem_lost_one_shoe_flavor
        ),
        AlchemyElement(
            id = "hair_of_the_dog",
            name = "Brunch Revival",
            nameRes = Res.string.elem_hair_of_the_dog_name,
            icon = "😇",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "A stack of pancakes, greasy tacos, and a savory tomato garnish restore your Sunday spirit.",
            flavorTextRes = Res.string.elem_hair_of_the_dog_flavor
        ),
        AlchemyElement(
            id = "overshared_trauma",
            name = "Ghosting After Date #1",
            nameRes = Res.string.elem_overshared_trauma_name,
            icon = "👻",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Before the appetizers arrived, you explained your entire childhood and your credit score on a napkin.",
            flavorTextRes = Res.string.elem_overshared_trauma_flavor
        ),
        AlchemyElement(
            id = "bouncer_ban",
            name = "Lifetime Photo on Wall",
            nameRes = Res.string.elem_bouncer_ban_name,
            icon = "🚷",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Politely escorted out by a bouncer named Tiny. Your Polaroid now hangs behind the cash register.",
            flavorTextRes = Res.string.elem_bouncer_ban_flavor
        ),
        AlchemyElement(
            id = "floor_nap",
            name = "Couch Cushion Fort",
            nameRes = Res.string.elem_floor_nap_name,
            icon = "🛋️",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Fell asleep fully dressed on a friend's lumpy futon using a decorative throw pillow as a blanket.",
            flavorTextRes = Res.string.elem_floor_nap_flavor
        ),
        AlchemyElement(
            id = "being_taken_to_collections",
            name = "Being Taken to Collections",
            nameRes = Res.string.elem_being_taken_to_collections_name,
            icon = "💸",
            category = ElementCategory.CONSEQUENCE,
            flavorText = "Ninety days after a Buy-Now-Pay-Later spree, a debt collector is calling about an overdue medieval broadsword.",
            flavorTextRes = Res.string.elem_being_taken_to_collections_flavor
        )
    )

    val elementById: Map<String, AlchemyElement> = elements.associateBy { it.id }

    // =========================================================================
    // RECIPES (Order-independent: A + B == B + A)
    // =========================================================================
    val recipes: List<Recipe> = listOf(
        // --- Ingredients & Mixers ---
        Recipe("water", "time", "ice", "Left in the freezer long enough to chill any spirit."),
        Recipe("water", "water", "ice", "Double-chilled water crystallizes into bar ice."),
        Recipe("grain", "fire", "roasted_grain", "Kiln-fired barley darkens into rich roasted malt."),
        Recipe("herb", "grain", "hops", "Bitter brewing flowers bred to balance sweet malt."),
        Recipe("hops", "beer", "ipa", "Extra hop cones dry-hopped directly into the brew."),
        Recipe("herb", "time", "oak_barrel", "Aged timber coopering forms a charred oak barrel."),
        Recipe("fire", "time", "oak_barrel", "Charred wood and patience create a spirit-aging barrel."),
        Recipe("water", "yeast", "carbonation", "Active yeast releases millions of tiny CO2 bubbles."),
        Recipe("water", "fire", "carbonation", "Boiling agitation sparks effervescent fizz."),
        Recipe("fruit", "water", "citrus", "Fresh-squeezed tart lime and lemon juice."),
        Recipe("fruit", "sugar", "citrus", "Sweet and sour citrus bar mix."),
        Recipe("fruit", "fire", "agave", "Desert sun-baked succulent produces blue agave."),
        Recipe("herb", "fire", "agave", "Sun-scorched desert plant yields blue agave piñas."),
        Recipe("grain", "sugar", "potato", "Hearty starchy earth tuber ready for the mash tun."),
        Recipe("grain", "grain", "potato", "Starchy harvest yields humble potatoes."),
        Recipe("roasted_grain", "water", "coffee", "Dark roasted beans brewed into liquid alertness."),
        Recipe("herb", "roasted_grain", "coffee", "Aromatic roasted beans ground for espresso."),
        Recipe("water", "sugar", "cream", "Whipped rich and silky bar cream."),
        Recipe("sugar", "time", "cream", "Smooth churned cream for decadent cocktails."),
        Recipe("carbonation", "sugar", "cola", "Caramelized sugar and fizz become classic cola."),
        Recipe("water", "coffee", "cola", "Caffeinated sweet mixer for well drinks."),
        Recipe("coffee", "carbonation", "energy_drink", "Carbonated caffeine overload creates an Energy Drink!"),
        Recipe("coffee", "sugar", "energy_drink", "Liquid turbo fuel for late-night questionable choices."),
        Recipe("carbonation", "herb", "tonic", "Quinine bark and sparkling water form Tonic Water."),
        Recipe("water", "herb", "mint", "Irrigated botanicals sprout crisp, muddling mint leaves."),
        Recipe("herb", "ice", "mint", "Cool, frosty spearmint leaves."),
        Recipe("herb", "sugar", "ginger_beer", "Spicy botanical root brewed with cane sugar."),
        Recipe("beer", "sugar", "ginger_beer", "Sweet, fiery ginger brew."),
        Recipe("fruit", "herb", "tomato_juice", "Savory garden fruit pressed with herbs."),
        Recipe("fruit", "salt", "tomato_juice", "Salted ripe tomatoes pressed into savory mixer."),
        Recipe("herb", "alcohol", "bitters", "High-proof botanical tincture creates Aromatic Bitters."),
        Recipe("herb", "whiskey", "bitters", "Concentrated herbal cocktail seasoning."),
        Recipe("water", "citrus", "salt", "Briny citrus rim calls for coarse kosher salt."),
        Recipe("fire", "salt", "salt", "Kiln-dried coarse flake salt for cocktail rims."),
        Recipe("fruit", "cream", "coconut", "Rich tropical fruit yields creamy coconut."),
        Recipe("fruit", "time", "honey", "Blossoms and patient bees produce golden honey."),
        Recipe("sugar", "Crystallized".let { "sugar" }, "honey", "Caramelized golden nectar spun into honey."),

        // --- Fermented Brews & Wines ---
        Recipe("grain", "yeast", "beer", "Yeast feasts on malted grain to brew classic Beer!"),
        Recipe("water", "grain", "beer", "Mash, boil, and ferment: the oldest brew on Earth."),
        Recipe("beer", "roasted_grain", "stout", "Dark roasted malt turns golden beer into velvety Irish Stout."),
        Recipe("beer", "coffee", "stout", "Roasty coffee notes infuse into a dark Irish Stout."),
        Recipe("beer", "herb", "ipa", "Botanical hops overload transforms lager into a Hazy IPA."),
        Recipe("fruit", "yeast", "wine", "Crushed grapes and wild yeast ferment into Wine."),
        Recipe("wine", "carbonation", "champagne", "Secondary fermentation traps stars in the glass: Champagne!"),
        Recipe("wine", "time", "champagne", "Cellar-aged sparkling Champagne ready to pop."),
        Recipe("fruit", "beer", "cider", "Orchard apples pressed and fermented into crisp Hard Cider."),
        Recipe("fruit", "carbonation", "cider", "Sparkling fermented fruit becomes Hard Cider."),
        Recipe("honey", "yeast", "mead", "Fermented honey becomes Viking Mead!"),
        Recipe("honey", "water", "mead", "Golden honey and water ferment into tavern Mead."),
        Recipe("honey", "wine", "mead", "Honeyed wine worthy of Valhalla."),
        Recipe("grain", "wine", "sake", "Polished rice brewed like beer, sipped like wine: Sake."),
        Recipe("grain", "time", "sake", "Patient rice fermentation yields smooth Sake."),
        Recipe("wine", "herb", "vermouth", "Wine fortified with alpine roots and herbs becomes Vermouth."),

        // --- Distilled Spirits & Liqueurs ---
        Recipe("beer", "fire", "alcohol", "Boiling fermented mash in a copper still captures Pure Spirit."),
        Recipe("wine", "fire", "brandy", "Burnt wine distilled in copper becomes warm Brandy."),
        Recipe("yeast", "sugar", "alcohol", "Pure sugar wash ferments into raw Spirit."),
        Recipe("potato", "alcohol", "vodka", "Triple-distilled potato spirit filtered into crystal Vodka."),
        Recipe("potato", "fire", "vodka", "Distilled potato mash becomes 80-proof Vodka."),
        Recipe("potato", "yeast", "vodka", "Fermented and distilled tuber spirit: Vodka!"),
        Recipe("alcohol", "water", "vodka", "Pure spirit cut with spring water to 40% ABV Vodka."),
        Recipe("beer", "oak_barrel", "whiskey", "Distilled malted wash aged in charred oak becomes Whiskey."),
        Recipe("alcohol", "oak_barrel", "whiskey", "Clear spirit sleeps in charred timber and wakes up as Whiskey."),
        Recipe("grain", "alcohol", "whiskey", "Grain mash distilled into bold Whiskey."),
        Recipe("phone", "water", "whiskey", "A waterlogged phone in a bag of rice pairs naturally with a neat glass of Whiskey."),
        Recipe("whiskey", "time", "scotch", "Aged 18 years with Highland peat smoke: Single Malt Scotch."),
        Recipe("whiskey", "fire", "scotch", "Peat-smoked malt whiskey becomes Single Malt Scotch."),
        Recipe("whiskey", "oak_barrel", "scotch", "Double-cask matured into prized Single Malt Scotch."),
        Recipe("sugar", "alcohol", "rum", "Molasses and sugarcane distilled into Caribbean Rum."),
        Recipe("sugar", "fire", "rum", "Caramelized cane sugar fermented and distilled into Rum."),
        Recipe("agave", "alcohol", "tequila", "Blue Weber agave heart distilled into Jalisco Tequila!"),
        Recipe("agave", "fire", "mezcal", "Pit-roasted smoky agave distilled into artisanal Mezcal."),
        Recipe("agave", "yeast", "tequila", "Fermented blue agave piñas become Tequila."),
        Recipe("tequila", "fire", "mezcal", "Infused with woodsmoke into earthy Mezcal."),
        Recipe("vodka", "herb", "gin", "Neutral spirit steeped with juniper botanicals becomes Gin."),
        Recipe("alcohol", "fruit", "brandy", "Orchard and vineyard fruit distilled into smooth Brandy."),
        Recipe("gin", "herb", "absinthe", "Grand wormwood, anise, and fennel birth the Green Fairy: Absinthe!"),
        Recipe("alcohol", "mint", "absinthe", "Emerald herbal distillate at perilous proof: Absinthe."),
        Recipe("whiskey", "cream", "irish_cream", "Smooth Irish whiskey blended with sweet dairy cream."),
        Recipe("coffee", "alcohol", "coffee_liqueur", "Espresso beans and cane sugar steeped in spirit."),
        Recipe("coffee", "rum", "coffee_liqueur", "Dark rum infused with roasted espresso beans."),
        Recipe("citrus", "alcohol", "triple_sec", "Sun-dried orange peels distilled into sweet Orange Liqueur."),
        Recipe("citrus", "sugar", "triple_sec", "Sweetened citrus peel cordial."),
        Recipe("bitters", "sugar", "herbal_liqueur", "56 herbs, roots, and star anise macerated into dark Herbal Liqueur."),
        Recipe("herb", "brandy", "herbal_liqueur", "Monastic alpine herbs steeped into dark Herbal Liqueur."),
        Recipe("alcohol", "fire", "moonshine", "Double-run white lightning straight off the backyard copper coil."),
        Recipe("whiskey", "alcohol", "moonshine", "Uncut, unaged cask-strength white lightning in a mason jar."),

        // --- Cocktails & Shots ---
        Recipe("stout", "irish_cream", "irish_car_bomb", "Drop the shot into the stout pint and chug before it curdles!"),
        Recipe("stout", "whiskey", "irish_car_bomb", "Irish stout depth-charged with a whiskey cream shot!"),
        Recipe("beer", "irish_cream", "irish_car_bomb", "Creamy shot bombed into dark beer: Irish Car Bomb!"),
        Recipe("tequila", "citrus", "margarita", "Tequila, fresh lime, and agave—shaken cold!"),
        Recipe("tequila", "triple_sec", "margarita", "Top-shelf cadillac Margarita with orange liqueur."),
        Recipe("tequila", "salt", "margarita", "Salted rim and silver tequila make a classic Margarita."),
        Recipe("rum", "mint", "mojito", "White rum, muddled mint, lime, and soda: a Havana Mojito!"),
        Recipe("rum", "citrus", "mojito", "Bright lime, mint, and rum refreshed over crushed ice."),
        Recipe("whiskey", "bitters", "old_fashioned", "Whiskey, bitters, sugar cube, and an orange twist."),
        Recipe("whiskey", "sugar", "old_fashioned", "The original cocktail: Spirit, sugar, water, and bitters."),
        Recipe("whiskey", "ice", "old_fashioned", "Served over a single massive crystal-clear ice sphere."),
        Recipe("gin", "vermouth", "martini", "Stirred ice-cold with dry vermouth and an olive."),
        Recipe("vodka", "vermouth", "martini", "007's choice: Vodka Martini, shaken, not stirred."),
        Recipe("gin", "ice", "martini", "Bone-dry Martini where the vermouth merely bows from across the room."),
        Recipe("vodka", "ginger_beer", "moscow_mule", "Vodka and snappy ginger beer served in a frosty copper mug."),
        Recipe("vodka", "tomato_juice", "bloody_mary", "Savory brunch remedy garnished with a whole celery stalk."),
        Recipe("champagne", "citrus", "mimosa", "Sparkling wine with two drops of orange juice for plausible deniability."),
        Recipe("champagne", "fruit", "mimosa", "Bottomless brunch fuel in a flute."),
        Recipe("vodka", "coffee_liqueur", "espresso_martini", "Shaken hard to create a velvety three-bean crema foam."),
        Recipe("coffee_liqueur", "cream", "white_russian", "Vodka, Kahlúa, and heavy cream. The Dude's signature beverage."),
        Recipe("vodka", "cream", "white_russian", "Creamy Caucasian cocktail mixed for maximum relaxation."),
        Recipe("vodka", "coffee", "espresso_martini", "High-altitude caffeine + 80-proof vodka."),
        Recipe("herbal_liqueur", "energy_drink", "jagerbomb", "Drop the herbal shot glass into the neon energy drink!"),
        Recipe("alcohol", "energy_drink", "jagerbomb", "Caffeinated depth charge guaranteed to extend the night by 4 hours."),
        Recipe("rum", "cola", "rum_and_coke", "Classic Rum & Coke—simple, sweet, undefeated."),
        Recipe("gin", "tonic", "gin_and_tonic", "Crisp juniper gin and sparkling quinine tonic with a lime wedge."),
        Recipe("vodka", "rum", "long_island", "Combining clear spirits on the path to a Long Island Iced Tea!"),
        Recipe("tequila", "gin", "long_island", "Four white liquors united under a thin disguise of cola."),
        Recipe("rum_and_coke", "tequila", "long_island", "Spiked well drink escalates into a Long Island Iced Tea."),
        Recipe("rum_and_coke", "vodka", "long_island", "Every clear bottle on the speed rail poured into one tall glass."),
        Recipe("rum", "coconut", "pina_colada", "Blended rum, coconut cream, and pineapple with a little paper umbrella."),
        Recipe("wine", "fruit", "sangria", "Red wine steeped with chopped citrus, apples, and brandy."),
        Recipe("wine", "brandy", "sangria", "Fortified Spanish fruit punch."),
        Recipe("whiskey", "coffee", "irish_coffee", "Piping hot coffee spiked with Irish whiskey under whipped cream."),
        Recipe("irish_cream", "coffee", "irish_coffee", "Velvety spiked coffee for cold rainy nights."),
        Recipe("beer", "whiskey", "boilermaker", "A shot of whiskey and a cold pint chaser."),
        Recipe("beer", "alcohol", "boilermaker", "Shot and a beer—the blue-collar classic."),
        Recipe("moonshine", "fire", "flaming_shot", "Blue flames dancing atop a brim-full shot glass!"),
        Recipe("absinthe", "fire", "flaming_shot", "Caramelized sugar louche ignites into a Flaming Shot!"),
        Recipe("rum", "fire", "flaming_shot", "Overproof 151 rum lit ablaze on the bar top."),
        Recipe("sake", "beer", "sake_bomb", "Sake cup balanced on chopsticks above a mug of lager—3, 2, 1, POUND!"),
        Recipe("moonshine", "fruit", "jungle_juice", "150-proof grain alcohol disguised with fruit punch in a 20-gallon cooler."),
        Recipe("vodka", "fruit", "jungle_juice", "Mystery party punch scooped out with a plastic cup."),

        // --- Actions ---
        Recipe("music", "alcohol", "dancing", "Two drinks in, your hips decide they are fluent in salsa."),
        Recipe("music", "crowd", "dancing", "The beat drops and everybody surges onto the floor."),
        Recipe("music", "tequila", "karaoke", "Tequila convinces you that you can hit Freddie Mercury's high notes."),
        Recipe("music", "whiskey", "karaoke", "Raspy baritone ballad belted into a sticky microphone."),
        Recipe("dancing", "music", "karaoke", "Dancing wasn't enough—now you demand the stage microphone."),
        Recipe("phone", "alcohol", "drunk_texting", "Autocorrect can no longer save you from typing 'I miss u'."),
        Recipe("phone", "wine", "drunk_texting", "Half a bottle of Pinot Noir unlocks your sent messages folder."),
        Recipe("phone", "tequila", "drunk_texting", "Zero hesitation, 14 consecutive texts, 3 typos per word."),
        Recipe("crowd", "alcohol", "flirting", "Sudden charismatic confidence deployed at the bar rail."),
        Recipe("crowd", "wine", "flirting", "Making intense eye contact over a stemmed glass."),
        Recipe("crowd", "margarita", "flirting", "Offering to buy a round of salt-rimmed shots for a stranger."),
        Recipe("gin", "water", "crying", "Mother's Ruin lives up to its Victorian reputation."),
        Recipe("wine", "salt", "crying", "Salty tears splashing into a half-empty glass of Pinot."),
        Recipe("phone", "sugar", "online_shopping", "Dopamine + saved credit card = 'Order Confirmed'."),
        Recipe("phone", "beer", "online_shopping", "Browsing late-night auctions after three pints."),
        Recipe("phone", "champagne", "online_shopping", "Treating yourself to luxury items your bank account disagrees with."),
        Recipe("whiskey", "crowd", "gambling", "Swaggering up to the blackjack table with a neat bourbon."),
        Recipe("whiskey", "phone", "gambling", "Parlay app opened after three glasses of bourbon."),
        Recipe("champagne", "crowd", "toast_speech", "Ding-ding-ding! Everyone quiet down, I have an announcement!"),
        Recipe("mead", "crowd", "toast_speech", "Raising a horn of mead to improvise a dangerous speech."),
        Recipe("moonshine", "crowd", "brawling", "Shirt comes off in the parking lot for no clear reason."),
        Recipe("beer", "crowd", "brawling", "Heated sports debate escalates to chest-bumping."),

        // --- Scenarios ---
        Recipe("beer", "music", "dive_bar", "Neon sign buzzing, jukebox playing, peanut shells underfoot."),
        Recipe("boilermaker", "crowd", "dive_bar", "Where everybody knows your tab and the bartender pours heavy."),
        Recipe("dancing", "crowd", "nightclub", "Strobe lights, velvet rope, and $18 well drinks."),
        Recipe("jagerbomb", "music", "nightclub", "Thumping EDM and sticky VIP booth leather."),
        Recipe("espresso_martini", "music", "nightclub", "Midnight second wind under the disco ball."),
        Recipe("champagne", "dancing", "wedding", "Aunt Linda is doing the Electric Slide by the open bar."),
        Recipe("toast_speech", "champagne", "wedding", "Four-tier cake, rented tuxedos, and unlimited top-shelf pours."),
        Recipe("wine", "flirting", "first_date", "Candlelight dinner where one drink relaxes you and four drinks doom you."),
        Recipe("martini", "flirting", "first_date", "Trying to look suave like James Bond across a tiny bistro table."),
        Recipe("jungle_juice", "crowd", "frat_party", "Red plastic cups, sticky linoleum, and somebody chanting 'CHUG!'"),
        Recipe("beer", "dancing", "frat_party", "Basement pong tournament in full swing."),
        Recipe("mimosa", "crowd", "brunch", "Bottomless carafes and eggs benedict at 11:30 AM."),
        Recipe("bloody_mary", "crowd", "brunch", "Hair-of-the-dog patio session with sunglasses indoors."),
        Recipe("gambling", "nightclub", "vegas", "Welcome to Fabulous Las Vegas—what happens here stays on your credit report."),
        Recipe("gambling", "champagne", "vegas", "High-roller comps and slot machine sirens."),
        Recipe("long_island", "crowd", "office_party", "Corporate holiday bash where the open bar was a trap."),
        Recipe("old_fashioned", "crowd", "office_party", "Networking with management while three drinks past your limit."),
        Recipe("beer", "time", "late_night_diner", "2:15 AM quest for greasy tacos to absorb the evening."),
        Recipe("margarita", "time", "late_night_diner", "Post-bar carnitas tacos eaten standing up by the salsa bar."),

        // =====================================================================
        // CONSEQUENCES & REGRETS (Including Irish Car Bomb + Dancing = Being Single!)
        // =====================================================================
        Recipe(
            "irish_car_bomb",
            "dancing",
            "being_single",
            "Irish Car Bomb while dancing = Being Single! The table collapsed mid-riverdance and your partner walked out."
        ),
        Recipe(
            "flirting",
            "wedding",
            "being_single",
            "Hitting on the bridesmaid while your date watched from the buffet line = Being Single."
        ),
        Recipe(
            "irish_car_bomb",
            "time",
            "curdled_regret",
            "You hesitated! The acidic stout curdled the Irish cream into an undrinkable cement clump."
        ),
        Recipe(
            "irish_cream",
            "citrus",
            "curdled_regret",
            "Citric acid + dairy cream = the dreaded Cement Mixer shot!"
        ),
        Recipe(
            "alcohol",
            "time",
            "hangover",
            "What goes up at 11 PM comes crashing down at 8 AM with a jackhammer headache."
        ),
        Recipe(
            "beer",
            "wine",
            "hangover",
            "Beer then wine, or wine then beer—either way, tomorrow morning is cancelled."
        ),
        Recipe(
            "tequila",
            "time",
            "hangover",
            "Agave vengeance arrives at sunrise."
        ),
        Recipe(
            "champagne",
            "sugar",
            "hangover",
            "Sweet bubbles deliver the most ferocious morning headache known to science."
        ),
        Recipe(
            "drunk_texting",
            "being_single",
            "blocked_by_ex",
            "You sent 19 voice memos singing 'Nothing Compares 2 U'. Blocked across all platforms."
        ),
        Recipe(
            "drunk_texting",
            "tequila",
            "blocked_by_ex",
            "Tequila-fueled 3 AM essay to your ex earns an instant block."
        ),
        Recipe(
            "drunk_texting",
            "phone",
            "blocked_by_ex",
            "Double-texting turns into septuple-texting. Number disconnected."
        ),
        Recipe(
            "karaoke",
            "tequila",
            "viral_tiktok",
            "Somebody filmed your table-top 'Livin' on a Prayer' high note. 4 million views by noon."
        ),
        Recipe(
            "karaoke",
            "phone",
            "viral_tiktok",
            "Livestreamed to the entire internet in 4K Ultra HD."
        ),
        Recipe(
            "karaoke",
            "nightclub",
            "viral_tiktok",
            "You hijacked the DJ booth mic and became a viral meme."
        ),
        Recipe(
            "office_party",
            "long_island",
            "hr_meeting",
            "Two Long Islands at the corporate party and you told the CEO his toupee looked 'aerodynamic'."
        ),
        Recipe(
            "office_party",
            "dancing",
            "hr_meeting",
            "Breakdancing in the conference room leads to a mandatory Monday 9 AM calendar invite."
        ),
        Recipe(
            "office_party",
            "karaoke",
            "hr_meeting",
            "Dedicating an explicit rap song to the Accounting department summoned HR."
        ),
        Recipe(
            "office_party",
            "toast_speech",
            "hr_meeting",
            "Using the holiday microphone to demand a 40% raise and four-day weekends."
        ),
        Recipe(
            "vegas",
            "absinthe",
            "vegas_marriage",
            "The Green Fairy guided you straight into a 24-hour drive-thru wedding chapel."
        ),
        Recipe(
            "vegas",
            "tequila",
            "vegas_marriage",
            "Woke up at Caesars Palace with a plastic ring and a marriage certificate signed by Elvis."
        ),
        Recipe(
            "vegas",
            "flirting",
            "vegas_marriage",
            "'What if we just got married right now as a joke?' Spoiler: It is legally binding."
        ),
        Recipe(
            "online_shopping",
            "wine",
            "mystery_packages",
            "Three days later, UPS delivers a life-size cardboard cutout of Danny DeVito."
        ),
        Recipe(
            "online_shopping",
            "ambrosia".let { "whiskey" },
            "mystery_packages",
            "Drunk You generously gifted Sober You an antique accordion."
        ),
        Recipe(
            "online_shopping",
            "time",
            "being_taken_to_collections",
            "Impulse shopping + Time = Being Taken to Collections! Those 'four easy payments' eventually caught up with you."
        ),
        Recipe(
            "flaming_shot",
            "dancing",
            "missing_eyebrows",
            "Taking a Flaming Shot while moving on the dance floor—goodbye, eyebrows!"
        ),
        Recipe(
            "flaming_shot",
            "moonshine",
            "missing_eyebrows",
            " leaned in too close before blowing out the flame. Poof!"
        ),
        Recipe(
            "frat_party",
            "brawling",
            "broken_table",
            "Attempted a pro-wrestling elbow drop onto the beer pong table. Crushed in half!"
        ),
        Recipe(
            "sake_bomb",
            "brawling",
            "broken_table",
            "Slammed the table so hard to drop the Sake Bomb that the legs gave out."
        ),
        Recipe(
            "frat_party",
            "beer",
            "broken_table",
            "No folding table survives a third-quarter tailgate or basement bash."
        ),
        Recipe(
            "wedding",
            "toast_speech",
            "ruined_wedding",
            "'Before I toast the groom, let's talk about Cancun 2019...' followed by falling into the cake."
        ),
        Recipe(
            "wedding",
            "open_bar".let { "long_island" },
            "ruined_wedding",
            "Four Long Islands at a formal reception ends with a toppled fondant masterpiece."
        ),
        Recipe(
            "white_russian",
            "time",
            "the_dude",
            "Abiding peacefully in a robe and sunglasses while everyone else panics."
        ),
        Recipe(
            "white_russian",
            "dive_bar",
            "the_dude",
            "Bowling alley zen achieved. The Dude abides."
        ),
        Recipe(
            "espresso_martini",
            "jagerbomb",
            "wide_awake_drunk",
            "Your body wants to sleep, your brain is writing a symphony, and your heart is tap-dancing."
        ),
        Recipe(
            "jagerbomb",
            "nightclub",
            "wide_awake_drunk",
            "Staring at the ceiling fan at 5:30 AM vibrating like an idling chainsaw."
        ),
        Recipe(
            "espresso_martini",
            "time",
            "wide_awake_drunk",
            "Three Espresso Martinis after dinner means zero REM sleep tonight."
        ),
        Recipe(
            "jungle_juice",
            "frat_party",
            "lost_one_shoe",
            "You made it home safely, plus a stolen street sign, minus your left shoe."
        ),
        Recipe(
            "absinthe",
            "dancing",
            "lost_one_shoe",
            "Chased the Green Fairy across four city blocks and lost a boot along the way."
        ),
        Recipe(
            "hangover",
            "bloody_mary",
            "hair_of_the_dog",
            "Electrolytes, hot sauce, and vodka pull you back from the shadow realm."
        ),
        Recipe(
            "hangover",
            "late_night_diner",
            "hair_of_the_dog",
            "Carne asada fries and water restore your humanity by 85%."
        ),
        Recipe(
            "hangover",
            "brunch",
            "hair_of_the_dog",
            "Hashbrowns, sunglasses, and a mimosa revive the fallen."
        ),
        Recipe(
            "first_date",
            "margarita",
            "overshared_trauma",
            "By chip basket #2, you were drawing a diagram of your therapist's notes on a napkin."
        ),
        Recipe(
            "first_date",
            "crying",
            "overshared_trauma",
            "They asked 'So what do you do for fun?' and you wept for twenty minutes. No second date."
        ),
        Recipe(
            "brawling",
            "nightclub",
            "bouncer_ban",
            "Tried to argue dress code policy with a bouncer whose neck is wider than your torso."
        ),
        Recipe(
            "brawling",
            "dive_bar",
            "bouncer_ban",
            "86'd for life! Your mugshot is now taped next to the 'No Bad Checks' sign."
        ),
        Recipe(
            "crying",
            "gin",
            "floor_nap",
            "Curled up on the cool bathroom floor tiles hugging a decorative towel."
        ),
        Recipe(
            "hangover",
            "crying",
            "floor_nap",
            "Surrendered to gravity on the chilly bathroom tile floor."
        ),
        Recipe(
            "tequila",
            "crying",
            "floor_nap",
            "From 'WOOOO!' at midnight to sleeping next to the bathmat by 2:15 AM."
        )
    )

    private val recipeMap: Map<Pair<String, String>, Recipe> = buildMap {
        for (recipe in recipes) {
            put(recipe.canonicalKey(), recipe)
        }
    }

    /**
     * Set of element IDs that can be used as an ingredient in at least one recipe.
     * Elements NOT in this set are "terminal" (like in classic Alchemy, marked as final creations).
     */
    val nonTerminalElementIds: Set<String> = buildSet {
        for (recipe in recipes) {
            add(recipe.firstId)
            add(recipe.secondId)
        }
    }

    fun isTerminal(elementId: String): Boolean = elementId !in nonTerminalElementIds

    fun findRecipe(firstId: String, secondId: String): Recipe? {
        val key = if (firstId <= secondId) firstId to secondId else secondId to firstId
        return recipeMap[key]
    }

    fun getElement(id: String): AlchemyElement? = elementById[id]

    fun getRecipesForResult(resultId: String): List<Recipe> =
        recipes.filter { it.resultId == resultId }

    fun getStarterIds(): Set<String> =
        elements.filter { it.isStarter }.map { it.id }.toSet()
}
