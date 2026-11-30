package com.example.zenithpaw.ui.uiscreens.shopscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zenithpaw.ui.shopitem.ShopItemResourceMapper
import com.example.zenithpaw.ui.shopitem.ShopItemUiState
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppBasicCard

@Composable
fun ShopItemPreviewCard(
    state: ShopItemUiState,
    modifier: Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.background,
    shadowColor: Color = Color.Black,
    shadowOffset: Dp = 8.dp,
    borderWidth: Dp = 2.2.dp,
    imageWidth: Dp = 50.dp,
    imageHeight: Dp = 50.dp,
    shape: Shape = RectangleShape,
    textStyle: TextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp),
    descriptionStyle: TextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp)
    ){
    AppBasicCard(
        modifier = modifier,
        backgroundColor = backgroundColor,
        shadowColor = shadowColor,
        shadowOffset = shadowOffset,
        borderWidth = borderWidth,
        shape = shape,
        content = {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize()
            ){
                // Item Title
                Text(
                    text = state.name,
                    style = textStyle,
                )
                // Item Image
                Image(
                    bitmap = ImageBitmap.imageResource(ShopItemResourceMapper.getResourceId(state.shopItemId)),
                    contentDescription = state.description,
                    modifier = Modifier.size(width = imageWidth, height = imageHeight),
                    filterQuality = FilterQuality.None,
                )
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = state.description,
                    style = descriptionStyle,
                    // Scrollable description
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                )
            }
        }
    )

}