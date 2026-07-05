package com.sup.sup.presentation.bottomnavigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sup.sup.R

@Composable
fun BottomNavigationBar(
    navController: NavController,
    onClick: (index: Int) -> Unit,
    selectedItem: Int
) {

    val items = listOf(
        NavigationItem(
            "Chats",
            R.drawable.chat_icon,
            R.drawable.outline_chat_24
        ),
        NavigationItem(
            "Updates",
            R.drawable.update_icon,
            R.drawable.update_icon
        ),
        NavigationItem(
            "Communities",
            R.drawable.baseline_groups_24,
            R.drawable.outline_groups_24
        ),
        NavigationItem(
            "Calls",
            R.drawable.telephone,
            R.drawable.outline_phone_24
        )
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(80.dp)
    ) {

        items.forEachIndexed { index, item ->

            NavigationBarItem(
                selected = selectedItem == index,

                onClick = {
                    onClick(index)
                },

                label = {
                    Text(
                        text = item.name,
                        color = if (selectedItem == index)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },

                icon = {
                    Icon(
                        painter = painterResource(
                            id = if (selectedItem == index) {
                                item.selectedIcon
                            } else {
                                item.unselectedIcon
                            }
                        ),
                        contentDescription = item.name,
                        tint = if (selectedItem == index) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                },

                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = colorResource(R.color.mint_purple)
                )
            )
        }
    }
}

data class NavigationItem(
    val name: String,

    @DrawableRes
    val selectedIcon: Int,

    @DrawableRes
    val unselectedIcon: Int
)