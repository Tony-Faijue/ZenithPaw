package com.example.zenithpaw.ui.previews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zenithpaw.R
import com.example.zenithpaw.ui.shop.ShopUiState
import com.example.zenithpaw.ui.shopitem.ShopItemUiState
import com.example.zenithpaw.ui.theme.ZenithPawTheme
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppBasicBackgroundLayout
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppBasicCard
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppButton
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppIconButton
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppImageButton
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppTextField
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.AppToggleButton
import com.example.zenithpaw.ui.uiscreens.pixelcomposables.ProfileCard
import com.example.zenithpaw.ui.uiscreens.shopscreen.ShopItemCard
import com.example.zenithpaw.ui.uiscreens.shopscreen.ShopItemGallery
import com.example.zenithpaw.ui.uiscreens.shopscreen.ShopItemPreviewDialog
import com.example.zenithpaw.ui.uiscreens.shopscreen.ShopScreenContent
import com.example.zenithpaw.ui.user.UserUiState
import zahid.neobrutal.buttons.NeoButton
import zahid.neobrutal.cards.NeoBasicCard
import zahid.neobrutal.inputs.NeoTextField

@Preview(showBackground = true, name = "AppButton Preview")
@Composable
fun AppButtonPreview() {
    // dynamic color false use custom theme instead of dynamic theme
    ZenithPawTheme (dynamicColor = false){
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            AppButton(text = "App Button", onClick = {}, shadowColor = Color.Black, shadowOffset = 12.dp, modifier = Modifier.size(width = 300.dp, height = 175.dp))
            Spacer(modifier = Modifier.height(16.dp))
            NeoButton(text = "Neo Button", onClick = {}, shadowColor = Color.Black, shadowOffset = 12.dp)
        }
    }
}

@Preview(showBackground = true, name = "AppIconButton Preview")
@Composable
fun AppIconButtonPreview() {
    val myTextStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
    val myStroke = Stroke(width = 10f)
    // dynamic color false use custom theme instead of dynamic theme
    ZenithPawTheme (dynamicColor = false){
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            AppIconButton(
                text = "App Icon Button", onClick = {}, shadowColor = Color.Black, shadowOffset = 12.dp,
                iconId = R.drawable.gift_solid_full, iconHeight = 35.dp,iconWidth = 35.dp, iconTint = Color.White,
                spacerWidth = 4.dp, stroke = myStroke, textStyle = myTextStyle,
                modifier = Modifier.size(width = 250.dp, height = 100.dp))
        }
    }
}

@Preview(showBackground = true, name = "AppToggleButton Preview")
@Composable
fun AppToggleButtonPreview() {
    val myTextStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
    val myStroke = Stroke(width = 3f)
    // dynamic color false use custom theme instead of dynamic theme
    ZenithPawTheme (dynamicColor = false){
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            AppToggleButton(
                text = "App Toggle Button", onToggle = {}, isActive = false, shadowColor = Color.Black, shadowOffset = 16.dp,
                iconId = R.drawable.check_solid_full, iconHeight = 35.dp,iconWidth = 35.dp,
                spacerWidth = 4.dp, stroke = myStroke, textStyle = myTextStyle,
                modifier = Modifier.size(width = 250.dp, height = 100.dp))
        }
    }
}

@Preview(showBackground = true, name = "AppTextField Preview")
@Composable
fun AppTextFieldPreview() {
    // dynamic color false use custom theme instead of dynamic theme
    ZenithPawTheme (dynamicColor = false){
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            AppTextField(
                value = "App TextField",
                onValueChange = {},
                label = "Label",
                placeholder = "Placeholder",
                modifier = Modifier.size(width = 300.dp, height = 80.dp),
                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 24.sp, fontFamily = FontFamily.Monospace)
            )
            Spacer(modifier = Modifier.height(16.dp))
            NeoTextField(
                value = "Neo TextField",
                onValueChange = {},
                label = "Label",
                placeholder = "Placeholder"
            )
        }
    }
}

@Preview(showBackground = true, name = "AppBasicBackgroundLayout")
@Composable
fun AppBasicBackgroundLayoutPreview() {
    ZenithPawTheme {
        AppBasicBackgroundLayout(
            content = {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize(),
                ){
                    NeoBasicCard(
                        title = { Text("Neo Basic Card") }, content = {}, backgroundColor = Color.Magenta
                    )
                }
            },
            modifier = Modifier.size(width = 300.dp, height = 300.dp),
            shadowOffset = 10.dp,
            borderWidth = 2.2.dp
        )
    }
}

@Preview(showBackground = true, name = "AppBasicCard Preview")
@Composable
fun AppBasicCardPreview() {
    ZenithPawTheme {
        AppBasicCard(
            content = {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    Text("App Basic Card")
                }
            },
            modifier = Modifier.size(width = 200.dp, height = 100.dp),
            shadowOffset = 10.dp,
            borderWidth = 2.2.dp
        )
    }
}

@Preview(showBackground = true, name = "AppImageButton Preview")
@Composable
fun AppImageButtonPreview(){
    val myTextStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
    val myStroke = Stroke(width = 10f)
    // dynamic color false use custom theme instead of dynamic theme
    ZenithPawTheme (dynamicColor = false){
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            AppImageButton(
                text = "App Icon Button", onClick = {}, shadowColor = Color.Black, shadowOffset = 12.dp,
                imageId = R.drawable.coin_sprite, imageHeight = 35.dp, imageWidth = 35.dp,
                spacerWidth = 16.dp, stroke = myStroke, textStyle = myTextStyle,
                modifier = Modifier.size(width = 250.dp, height = 100.dp))
        }
    }
}

@Preview(showBackground = true, name = "ProfileCard")
@Composable
fun ProfileCardPreview() {
    ZenithPawTheme(dynamicColor = false) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally){
            val myAvatarImage: ImageBitmap = ImageBitmap.imageResource(R.drawable.cat_run_jump)
            val exampleGold = 150
            ProfileCard(
                title = "John Doe",
                subtitle = "JohnDoe@example.com",
                avatar = myAvatarImage,
                avatarDescription = "User Avatar",
                stats = {
                    // Example stats with simple gold example
                    Column(
                        modifier = Modifier.width(150.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Row(){
                            Text("Gold:")
                            Text(exampleGold.toString())
                        }
                    }
                },
                actions = {
                    // Example actions with button example
                    Column(
                        modifier = Modifier.width(150.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        AppButton(
                            modifier = Modifier
                                .height(50.dp)
                                .width(180.dp),
                            text = "Edit Profile",
                            onClick = {},
                            textStyle = TextStyle(
                                fontFamily = FontFamily.Monospace,
                                fontSize = 16.sp
                            )
                        )
                    }
                }
            )
        }
    }
}

/**
 * Simple Preview for ShopItemCard
 */
@Preview(showBackground = true, name = "ShopItemCard Preview")
@Composable
fun ShopItemCardPreview() {
    val state = ShopItemUiState("carrot", "Carrot", "", 10, "A carrot with vitamin c", 20, "shop_id_1")
    ZenithPawTheme(dynamicColor = false) {
        ShopItemCard(
            state,
            onClick = {},
            isPreviewVisible = false,
            modifier = Modifier.size(width = 250.dp, height = 150.dp),
        )
    }
}

@Preview(showBackground = true, name = "ShopItemGallery Preview")
@Composable
fun ShopItemGalleryPreview(){

    val shopItems: List<ShopItemUiState> = listOf(
        ShopItemUiState("carrot", "Carrot", "", 10, "A carrot", 20, "shop_id_1"),
        ShopItemUiState("broccoli", "Broccoli", "", 10, "A broccoli", 20, "shop_id_1"),
        ShopItemUiState("strawberry", "Strawberry", "", 10, "A strawberry", 20, "shop_id_1"),
    )

    val state = ShopUiState(
        shopId = "shop_id_1",
        name = "Food Shop",
        availableItems = shopItems
    )
    ZenithPawTheme(dynamicColor = false) {
        ShopItemGallery(
            uiState = state,
            modifier = Modifier.size(width = 400.dp, height = 200.dp),
        )
    }
}

@Preview(showBackground = true, name = "ShopItemPreviewDialog Preview")
@Composable
fun ShopItemPreviewDialogPreview(){
    val state = ShopItemUiState("carrot", "Carrot", "", 10, "Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos.\n" +
            "\n" +
            "Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos.",
        20, "shop_id_1")
    ZenithPawTheme(dynamicColor = false) {
        ShopItemPreviewDialog(
            state = state,
            onClick = {},
            modifier = Modifier.size(width = 500.dp, height = 400.dp)
        )
    }
}

@Preview(showBackground = true, name = "ShopScreenContent Preview")
@Composable
fun ShopScreenContentPreview(){
    val shopItems: List<ShopItemUiState> = listOf(
        ShopItemUiState("carrot", "Carrot", "", 10, "A carrot", 20, "shop_id_1"),
        ShopItemUiState("broccoli", "Broccoli", "", 10, "A broccoli", 20, "shop_id_1"),
        ShopItemUiState("strawberry", "Strawberry", "", 10, "A strawberry", 20, "shop_id_1"),
    )

    val shopState: ShopUiState = ShopUiState(
        shopId = "shop_id_1",
        name = "Food Shop",
        availableItems = shopItems
    )

    val userState: UserUiState = UserUiState(
        userId = "user_id_1",
        name = "John Doe",
        email = "JohnDoe@example.com",
        gold = 150
    )
    ZenithPawTheme(dynamicColor = false){
        ShopScreenContent(
            uiState = shopState,
            userState = userState
        )
    }
}