package com.lakshman.tripmate.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.hilt.navigation.compose.hiltViewModel
import com.lakshman.tripmate.R
import com.lakshman.tripmate.data.model.introPages
import com.lakshman.tripmate.ui.screens.components.PrimaryButton
import com.lakshman.tripmate.ui.screens.components.showToast
import com.lakshman.tripmate.ui.screens.viewmodels.OnboardingUiState
import com.lakshman.tripmate.ui.screens.viewmodels.OnboardingViewModel
import kotlin.math.absoluteValue

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onLocationGranted: () -> Unit,
    onExit: () -> Unit = {},
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    // If onboarding is completely done, just proceed to main app
    if (!viewModel.shouldShowOnboarding()) {
        LaunchedEffect(Unit) {
            onLocationGranted()
        }
        return
    }

    // Handle error messages
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            context.showToast(message)
            viewModel.clearError()
        }
    }

    // Show onboarding flow
    if (uiState.showOnboarding) {
        OnboardingContent(
            modifier = modifier,
            onSkipClick = viewModel::onSkipOnboarding,
            onGetStartedClick = viewModel::onGetStarted
        )
    } else {
        LocationAccessScreen(
            modifier = modifier,
            uiState = uiState,
            onLocationGranted = {
                viewModel.completeOnboarding()
                onLocationGranted()
            },
            onLocationPermissionResult = viewModel::onLocationPermissionResult,
            onSkip = {
                viewModel.completeOnboarding()
                onLocationGranted()
            },
            onCheckPermission = { viewModel.checkLocationPermission(context) },
            onExit = onExit
        )
    }
}

@Composable
private fun OnboardingContent(
    onSkipClick: () -> Unit,
    onGetStartedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(pageCount = { introPages.size })

    Box(
        modifier = modifier.background(Color.White)
    ) {
        BackgroundImages(pagerState = pagerState)

        OnboardingForeground(
            pagerState = pagerState,
            onSkipClick = onSkipClick,
            onGetStartedClick = onGetStartedClick,
            modifier = Modifier.padding(
                horizontal = dimensionResource(R.dimen.spacing_large),
                vertical = dimensionResource(R.dimen.spacing_massive)
            )
        )
    }
}

@Composable
private fun BackgroundImages(pagerState: PagerState) {
    Column(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(introPages[pagerState.currentPage].backgroundImage),
            contentDescription = stringResource(R.string.cd_onboarding_image),
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f),
            contentScale = ContentScale.Crop
        )
        Image(
            painter = painterResource(introPages[pagerState.currentPage].backgroundImageDown),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.25f),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun OnboardingForeground(
    pagerState: PagerState,
    onSkipClick: () -> Unit,
    onGetStartedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.spacing_xl))
        )

        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(
                horizontal = dimensionResource(R.dimen.padding_horizontal_content)
            ),
        ) { pageIndex ->
            OnboardingPageItem(
                pagerState = pagerState,
                pageIndex = pageIndex
            )
        }

        OnboardingPageContent(pagerState = pagerState)

        Spacer(Modifier.weight(1f))

        OnboardingBottomSection(
            pagerState = pagerState,
            onSkipClick = onSkipClick,
            onGetStartedClick = onGetStartedClick
        )
    }
}

@Composable
private fun OnboardingPageContent(pagerState: PagerState) {
    Column {
        Text(
            text = stringResource(introPages[pagerState.currentPage].title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = stringResource(introPages[pagerState.currentPage].body),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.spacing_small))
        )
    }
}

@Composable
private fun OnboardingBottomSection(
    pagerState: PagerState,
    onSkipClick: () -> Unit,
    onGetStartedClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = dimensionResource(R.dimen.spacing_medium))
            .height(dimensionResource(R.dimen.button_height)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        DotsIndicator(
            totalDots = introPages.size,
            selectedIndex = pagerState.currentPage
        )
        Spacer(Modifier.weight(1f))

        if (pagerState.currentPage == pagerState.pageCount - 1) {
            GetStartedButton(onClick = onGetStartedClick)
        } else {
            SkipButton(onClick = onSkipClick)
        }
    }
}

@Composable
private fun OnboardingPageItem(
    pagerState: PagerState,
    pageIndex: Int
) {
    val pageOffset = (
            pagerState.currentPage - pageIndex + pagerState.currentPageOffsetFraction
            ).absoluteValue

    val scale = 0.75f + (1f - pageOffset.coerceIn(0f, 1f)) * 0.25f
    val alpha = 0.5f + (1f - pageOffset.coerceIn(0f, 1f)) * 0.5f

    val alignment = when (pageIndex) {
        0 -> Alignment.CenterEnd
        1 -> Alignment.Center
        else -> Alignment.CenterStart
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                this.alpha = alpha
            },
        contentAlignment = alignment
    ) {
        Image(
            painter = painterResource(introPages[pageIndex].image),
            contentDescription = stringResource(R.string.cd_onboarding_image),
            modifier = Modifier
                .padding(vertical = dimensionResource(R.dimen.spacing_xxxl))
                .width(dimensionResource(R.dimen.onboarding_image_width))
                .height(dimensionResource(R.dimen.onboarding_image_height))
                .clip(RoundedCornerShape(dimensionResource(R.dimen.onboarding_image_corner_radius))),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun LocationAccessScreen(
    uiState: OnboardingUiState,
    onLocationGranted: () -> Unit,
    onLocationPermissionResult: (Boolean) -> Unit,
    onSkip: () -> Unit,
    onExit: () -> Unit,
    onCheckPermission: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.values.any { it }
        onLocationPermissionResult(granted)

        if (granted) {
            onLocationGranted()
        }
    }

    LaunchedEffect(Unit) {
        onCheckPermission()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LocationHeader(onSkip = onSkip,onExit = onExit)

        Image(
            painter = painterResource(R.drawable.location_access_background),
            contentDescription = stringResource(R.string.cd_location_background),
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )

        LocationContent()

        Spacer(Modifier.weight(1f))

        LocationButtons(
            hasLocationPermission = uiState.hasLocationPermission,
            isLoading = uiState.isLoading,
            onLocationGranted = onLocationGranted,
            onRequestPermission = {
                locationPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        )

        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_huge)))
    }
}

// Rest of the composable functions with similar resource extraction...
// (LocationHeader, LocationContent, LocationButtons, SkipButton, GetStartedButton, DotsIndicator)

@Composable
private fun DotsIndicator(
    totalDots: Int,
    selectedIndex: Int,
    modifier: Modifier = Modifier,
    selectedColor: Color = MaterialTheme.colorScheme.primary,
    unselectedColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))
    ) {
        items(totalDots) { index ->
            Box(
                modifier = Modifier
                    .size(
                        width = if (index == selectedIndex) {
                            dimensionResource(R.dimen.dot_selected_width)
                        } else {
                            dimensionResource(R.dimen.dot_size)
                        },
                        height = dimensionResource(R.dimen.dot_size)
                    )
                    .background(
                        color = if (index == selectedIndex) selectedColor else unselectedColor,
                        shape = RoundedCornerShape(dimensionResource(R.dimen.dot_corner_radius))
                    )
                    .animateContentSize(
                        animationSpec = tween(integerResource(R.integer.animation_duration_short))
                    )
            )
        }
    }
}

@Composable
private fun LocationHeader(onSkip: () -> Unit,onExit: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = dimensionResource(R.dimen.spacing_large),
                start = dimensionResource(R.dimen.spacing_small),
                end = dimensionResource(R.dimen.spacing_small)
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.padding(dimensionResource(R.dimen.spacing_xxl))
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow_icon_18),
                contentDescription = stringResource(R.string.cd_back_arrow),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.icon_size_medium))
                    .clickable { onExit() }
            )
        }
        Spacer(Modifier.weight(1f))
        SkipButton(onClick = onSkip)
    }
}

@Composable
private fun LocationContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_large))
    ) {
        Text(
            text = stringResource(R.string.location_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = stringResource(R.string.location_description),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = dimensionResource(R.dimen.spacing_large))
        )
    }
}

@Composable
private fun LocationButtons(
    hasLocationPermission: Boolean,
    isLoading: Boolean,
    onLocationGranted: () -> Unit,
    onRequestPermission: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_large))
    ) {
        PrimaryButton(
            onClick = {
                if (hasLocationPermission) {
                    onLocationGranted()
                } else {
                    onRequestPermission()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            textId = if (hasLocationPermission) {
                R.string.continue_text
            } else {
                R.string.allow_location_access
            },
        )

        TextButton(
            onClick = { /* Handle manual location setting */ },
            enabled = !isLoading
        ) {
            Text(
                text = stringResource(R.string.set_location_manually),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun SkipButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.skip),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge
        )

        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacing_xs)))

        Icon(
            painter = painterResource(R.drawable.arrow_icon_6),
            contentDescription = stringResource(R.string.cd_next_arrow),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size_medium))
        )
    }
}

@Composable
private fun GetStartedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    PrimaryButton(
        modifier = modifier,
        textId = R.string.get_started,
        showIcon = true,
        onClick = onClick
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_icon_6),
            contentDescription = stringResource(R.string.cd_next_arrow),
            tint = Color.White,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size_small))
        )
    }
}
