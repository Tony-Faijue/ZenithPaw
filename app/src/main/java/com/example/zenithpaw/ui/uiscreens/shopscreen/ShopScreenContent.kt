package com.example.zenithpaw.ui.uiscreens.shopscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import com.example.zenithpaw.ui.shop.ShopUiState
import com.example.zenithpaw.ui.uievents.ShopUiEvent
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.ProfileCard
import com.example.zenithpaw.ui.user.UserUiState
import com.example.zenithpaw.R
import com.example.zenithpaw.ui.shopitem.ShopItemUiState
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppIcon

@Composable
fun ShopScreenContent(
    uiState: ShopUiState,
    onEvent: (ShopUiEvent) -> Unit
){
    if(uiState.isBuyingVisible){
        ShopItemPreviewDialog(
            state = uiState.selectedItem ?: ShopItemUiState(),
            onDismiss = onEvent,
            modifier = Modifier.fillMaxSize()
        )
    }
    else{
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            ProfileCard(
                title = uiState.userName,
                subtitle = "User Profile",
                avatar = ImageBitmap.imageResource(R.drawable.cat_run_jump),
                avatarDescription = "User Avatar",
                stats = {
                    Column(
                        modifier = Modifier.width(150.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Row(){
                            AppIcon(
                                icon = ImageBitmap.imageResource(R.drawable.coin_sprite),
                                iconDescription = "Gold Coin",
                                iconContentScale = ContentScale.Fit,
                                iconSize = 25.dp,
                                borderColor = MaterialTheme.colorScheme.surface,
                            )
                            Text(uiState.userBalance.toString())
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            ShopItemGallery(
                uiState = uiState,
                onEvent = onEvent,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}