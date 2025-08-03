package com.lakshman.tripmate.data.model

import com.lakshman.tripmate.R
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class IntroPage(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    @StringRes val body: Int,
    @DrawableRes val backgroundImage: Int,
    @DrawableRes val backgroundImageDown: Int
)

val introPages = listOf(
    IntroPage(
        R.drawable.onboarding_image_1,
        R.string.intro_title_1,
        R.string.intro_body_1,
        backgroundImage = R.drawable.splash_background_1,
        backgroundImageDown = R.drawable.splash_background_down_1,
    ),
    IntroPage(
        image=R.drawable.onboarding_image_2,
        title = R.string.intro_title_2,
        body = R.string.intro_body_2,
        backgroundImage = R.drawable.splash_background_2,
        backgroundImageDown = R.drawable.splash_background_down_2,
    ),
    IntroPage(
        R.drawable.onboarding_image_3,
        R.string.intro_title_3,
        R.string.intro_body_3,
        backgroundImage = R.drawable.splash_background_3,
        backgroundImageDown = R.drawable.splash_background_down_3,
    )
)