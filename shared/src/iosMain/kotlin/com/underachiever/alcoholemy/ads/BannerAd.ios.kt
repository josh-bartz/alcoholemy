package com.underachiever.alcoholemy.ads

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.ad_status_ios
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun PlatformBannerAd(
    modifier: Modifier
) {
    // Renders the banner ad slot on iOS; can be backed by GoogleMobileAds GADBannerView via UIKitView.
    AlchemyHouseBannerPlaceholder(
        statusRes = Res.string.ad_status_ios,
        modifier = modifier
    )
}
