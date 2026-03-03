package com.example.githubexplorer.feature.repoList.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.githubexplorer.feature.repoList.presentation.model.RepoItem

@Composable
fun RepoRow(
    modifier: Modifier = Modifier,
    item: RepoItem
){
    Card (
        modifier = modifier.clip(shape = RoundedCornerShape(15.dp))
            .clickable(onClick = { })
    ) {
        Row (
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically

        ) {
            AsyncImage(
                modifier = Modifier.size(80.dp)
                    .padding(all = 5.dp)
                    .clip(CircleShape),
                model = item.profPic,
                contentDescription = null,
            )
            Spacer(modifier = Modifier.padding(horizontal = 5.dp))
            Text(
                text = item.author,
                fontSize = 28.sp
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 5.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(3f),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = item.fullName,
                    fontSize = 20.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Start
                )
                Text(
                    text = item.description,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 1
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Stars: " + item.starGazers.toString(),
                    fontSize = 14.sp,
                    color = Color.Black
                )
                Text(
                    text = item.language,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun RepoRowPreview(){
    MaterialTheme {
        RepoRow(item = RepoItem(
            id = 1,
            fullName = "kts-android-02-26-GitHubExplorer-CourseProject",
            description = "KMP Course Project for KTS Metaclass",
            starGazers = 0,
            language = "Kotlin",
            author = "HopHey0"
        ))
    }
}