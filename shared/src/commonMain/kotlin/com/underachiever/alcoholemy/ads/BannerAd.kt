package com.underachiever.alcoholemy.ads

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.ad_badge
import alcoholemy.shared.generated.resources.ad_house_subtitle
import alcoholemy.shared.generated.resources.ad_house_title
import alcoholemy.shared.generated.resources.ad_status_sponsored
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.underachiever.alcoholemy.ui.AlchemyPalette
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

object AdConfig {
    // Official Google AdMob standard 320x50 Banner Test Ad Unit IDs.
    // Replace with your live AdMob Banner Ad Unit IDs before production release.
    const val ANDROID_BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/6300978111"
    const val IOS_BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/2934735716"
}

/**
 * Platform-specific banner ad view (Google AdMob `AdView` on Android, iOS banner slot on iOS).
 */
@Composable
expect fun PlatformBannerAd(
    modifier: Modifier = Modifier
)

/**
 * Vintage Alchemy-framed Banner Ad Dock placed at the bottom of the screen.
 * Preserves a fixed 58dp height so ad loads never cause layout shifts during drag-and-drop gameplay.
 */
@Composable
fun AlchemyBannerAdBar(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(58.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(AlchemyPalette.PanelSurface)
            .border(1.dp, AlchemyPalette.BrassMuted.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
            .padding(horizontal = 6.dp, vertical = 3.dp),
        contentAlignment = Alignment.Center
    ) {
        PlatformBannerAd(
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/**
 * Fallback / loading banner shown while a live network ad is being fetched, offline, or in UI Previews.
 */
@Composable
fun AlchemyHouseBannerPlaceholder(
    statusRes: StringResource = Res.string.ad_status_sponsored,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(AlchemyPalette.ObsidianBg)
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(AlchemyPalette.BrassDark)
                    .border(0.8.dp, AlchemyPalette.BrassGold, RoundedCornerShape(4.dp))
                    .padding(horizontal = 5.dp, vertical = 2.dp)
            ) {
                Text(
                    text = stringResource(Res.string.ad_badge),
                    color = AlchemyPalette.BrassBright,
                    fontSize = 9.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(8.dp))

            Text(
                text = "🍺",
                fontSize = 18.sp
            )

            Spacer(Modifier.width(8.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(Res.string.ad_house_title),
                    color = AlchemyPalette.ParchmentLight,
                    fontSize = 11.5.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(Res.string.ad_house_subtitle),
                    color = AlchemyPalette.ParchmentDim,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        Text(
            text = stringResource(statusRes),
            color = AlchemyPalette.BrassMuted,
            fontSize = 9.sp,
            fontFamily = FontFamily.Monospace
        )
    }
}
