package com.example.zenithpaw.ui.uiscreens.shopscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.zenithpaw.R
import com.example.zenithpaw.ui.shopitem.ShopItemUiState
import com.example.zenithpaw.ui.uievents.ShopUiEvent
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppIconButton

@Composable
fun ShopItemPreviewDialog(
    state: ShopItemUiState,
    onDismiss: (ShopUiEvent) -> Unit,
    modifier: Modifier,
    itemWidth: Dp = 250.dp,
    itemHeight: Dp = 150.dp
){
    Dialog(
        onDismissRequest = { onDismiss(ShopUiEvent.OnDismissConfirmBuyDialogClicked) }
    ){
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            ShopItemPreviewCard(
                state = state,
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(width = itemWidth, height = itemHeight)
            )
            AppIconButton(
                onClick = { onDismiss(ShopUiEvent.OnDismissConfirmBuyDialogClicked)},
                iconHeight = 50.dp,
                iconWidth = 50.dp,
                iconTint = Color.White,
                iconId = R.drawable.xmark_solid_full,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(width = 50.dp, height = 50.dp),
                backgroundColor = MaterialTheme.colorScheme.primary
            )
        }
    }
}