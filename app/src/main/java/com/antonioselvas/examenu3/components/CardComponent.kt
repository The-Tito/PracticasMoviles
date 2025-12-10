package com.antonioselvas.examenu3.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.antonioselvas.examenu3.R
import com.antonioselvas.examenu3.ui.theme.bgColorCard
import com.antonioselvas.examenu3.ui.theme.shadowColor
import com.antonioselvas.examenu3.util.Constants.Companion.BASE_URL
import com.antonioselvas.examenu3.util.Constants.Companion.BASE_URL_IMG


@Composable
fun CardComponent(
    title: String,
    overview: String,
    vote_average: Double,
    vote_count: Int,
    poster_path: String,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    isFavorite: Boolean
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp)
            .padding(horizontal = 14.dp)
            .clickable(
                onClick = {
                    onClick()
                }
            )
        ,
    ) {
        Row(
            modifier = Modifier
                .dropShadow(
                    shape = RoundedCornerShape(24.dp),
                    shadow = Shadow(
                        radius = 24.dp,
                        spread = 2.dp,
                        color = shadowColor,
                        offset = DpOffset(4.dp, 4.dp)
                    )
                )
                .clip(RoundedCornerShape(24.dp))
                .background(bgColorCard)
                .height(200.dp)
        ) {
            AsyncImage(
                model = BASE_URL_IMG + "w185" + poster_path,
                contentDescription = "",
                modifier = Modifier
                    .fillMaxHeight()
                    .width(135.dp)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop

            )
            Column(
                Modifier
                    .fillMaxHeight()
                    .padding(vertical = 24.dp)
                    .padding(start = 8.dp, end = 8.dp),
                verticalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 16.sp
                )
                Text(
                    text = overview,
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.White
                )

                Row(
                    modifier = Modifier,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.ThumbUp,
                        contentDescription = "votes_average",
                        tint = Color.Yellow,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = vote_average.toString(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Yellow
                    )
                }
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                Text(
                    text = vote_count.toString(),
                    color = Color.White
                )
                    IconButton(
                        onClick = { onFavoriteClick()}
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Favorite,
                            contentDescription = "favorite",
                            tint = if (isFavorite) Color.Red else Color.LightGray
                        )
                    }

                }


            }
        }
    }
}
