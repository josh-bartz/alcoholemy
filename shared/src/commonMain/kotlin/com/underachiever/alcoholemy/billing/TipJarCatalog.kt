package com.underachiever.alcoholemy.billing

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.tip_10_desc
import alcoholemy.shared.generated.resources.tip_10_name
import alcoholemy.shared.generated.resources.tip_1_desc
import alcoholemy.shared.generated.resources.tip_1_name
import alcoholemy.shared.generated.resources.tip_2_desc
import alcoholemy.shared.generated.resources.tip_2_name
import alcoholemy.shared.generated.resources.tip_3_desc
import alcoholemy.shared.generated.resources.tip_3_name
import alcoholemy.shared.generated.resources.tip_4_desc
import alcoholemy.shared.generated.resources.tip_4_name
import alcoholemy.shared.generated.resources.tip_5_desc
import alcoholemy.shared.generated.resources.tip_5_name
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.StringResource

data class TipDrinkTier(
    val id: String,
    val productId: String,
    val amountDollars: Int,
    val priceDisplay: String,
    val icon: String,
    val defaultName: String,
    val nameRes: StringResource,
    val descriptionRes: StringResource,
    val accentColor: Color
)

object TipJarCatalog {
    val tiers: List<TipDrinkTier> = listOf(
        TipDrinkTier(
            id = "tip_1",
            productId = "tip_2006_1_dollar_draft",
            amountDollars = 1,
            priceDisplay = "$1",
            icon = "🍺",
            defaultName = "Dollar Draft Pint",
            nameRes = Res.string.tip_1_name,
            descriptionRes = Res.string.tip_1_desc,
            accentColor = Color(0xFFD4A037)
        ),
        TipDrinkTier(
            id = "tip_2",
            productId = "tip_2006_2_well_tequila",
            amountDollars = 2,
            priceDisplay = "$2",
            icon = "🥃",
            defaultName = "Well Tequila Shot",
            nameRes = Res.string.tip_2_name,
            descriptionRes = Res.string.tip_2_desc,
            accentColor = Color(0xFF66A182)
        ),
        TipDrinkTier(
            id = "tip_3",
            productId = "tip_2006_3_irish_stout",
            amountDollars = 3,
            priceDisplay = "$3",
            icon = "🖤",
            defaultName = "Imported Irish Stout",
            nameRes = Res.string.tip_3_name,
            descriptionRes = Res.string.tip_3_desc,
            accentColor = Color(0xFFC2956B)
        ),
        TipDrinkTier(
            id = "tip_4",
            productId = "tip_2006_4_jagerbomb",
            amountDollars = 4,
            priceDisplay = "$4",
            icon = "🦌",
            defaultName = "College Bar Jägerbomb",
            nameRes = Res.string.tip_4_name,
            descriptionRes = Res.string.tip_4_desc,
            accentColor = Color(0xFF5CA0E6)
        ),
        TipDrinkTier(
            id = "tip_5",
            productId = "tip_2006_5_long_island",
            amountDollars = 5,
            priceDisplay = "$5",
            icon = "🏝️",
            defaultName = "Long Island Iced Tea",
            nameRes = Res.string.tip_5_name,
            descriptionRes = Res.string.tip_5_desc,
            accentColor = Color(0xFFD86C4F)
        ),
        TipDrinkTier(
            id = "tip_10",
            productId = "tip_2006_10_top_shelf",
            amountDollars = 10,
            priceDisplay = "$10",
            icon = "🍸",
            defaultName = "Top-Shelf Martini & Scotch",
            nameRes = Res.string.tip_10_name,
            descriptionRes = Res.string.tip_10_desc,
            accentColor = Color(0xFFB37EE8)
        )
    )
}
