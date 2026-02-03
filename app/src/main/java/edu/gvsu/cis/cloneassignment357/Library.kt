package edu.gvsu.cis.cloneassignment357

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.gvsu.cis.cloneassignment357.ui.theme.CloneAssignment357Theme


@Composable
fun Library(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    )
    {
        // Library icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = "Library",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(170.dp))
            Image(
                painter = painterResource(id = R.drawable.toprighticons),
                contentDescription = "Library Icon",
                modifier = Modifier.size(100.dp)
            )
        }
        // Playlist icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp)

        ) {
            Image(
                painter = painterResource(id = R.drawable.playlisticon),
                contentDescription = "Playlist Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Playlist",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )

        }
        // Line between Playlist and Artist
        Box(
            modifier = Modifier
                .offset(x = 57.dp, y = 0.dp)
                .width(360.dp)
                .height(0.5.dp)
                .background(Color.DarkGray)
        )
        // Artist icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.artistsicon),
                contentDescription = "Artists Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Artists",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )
        }
        // Line between Artist and Made for You
        Box(
            modifier = Modifier
                .offset(x = 57.dp, y = 0.dp)
                .width(360.dp)
                .height(0.5.dp)
                .background(Color.DarkGray)
        )
        // Made for You icon and Text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.madeforyouicon),
                contentDescription = "Made For You Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Made For You",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )
        }
        // Line between Made For You and Songs
        Box(
            modifier = Modifier
                .offset(x = 57.dp, y = 0.dp)
                .width(360.dp)
                .height(0.5.dp)
                .background(Color.DarkGray)
        )
        // Songs icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.songsicon),
                contentDescription = "Songs Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Songs",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )
        }
        // Line between Songs and Tv & Movies
        Box(
            modifier = Modifier
                .offset(x = 57.dp, y = 0.dp)
                .width(360.dp)
                .height(0.5.dp)
                .background(Color.DarkGray)
        )
        // TV & Movies icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.tvmoviesiocn),
                contentDescription = "Tv & Movies Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "TV & Movies",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )
        }
        // Line between Tv &n Movies and Downloaded
        Box(
            modifier = Modifier
                .offset(x = 57.dp, y = 0.dp)
                .width(360.dp)
                .height(0.5.dp)
                .background(Color.DarkGray)
        )
        // Downloaded icon and text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.downloadedicon),
                contentDescription = "Downloaded Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Downloaded",
                fontWeight = FontWeight.Normal,
                fontSize = 22.sp,
                color = Color.White
            )
        }
        // Recently Added text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp)
        ) {
            Text(
                text = "Recently Added",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                color = Color.White
            )
        }

    }
    // Arrow images
    Column(
        modifier = modifier
            .padding(start = 350.dp)
            .padding(top = 116.dp),
        verticalArrangement = Arrangement.Top,
    )
    {
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Image(
            painter = painterResource(id = R.drawable.arrows),
            contentDescription = "Arrow",
            modifier = Modifier.size(40.dp)
        )
    }
    // Icon at the bottom of the screen
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = modifier
            .fillMaxHeight()
            .padding(top = 787.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.directicons),
            contentDescription = "Icon on Bottom of Screen",
            modifier = Modifier.fillMaxSize()
        )

    }
    // Current song playing image
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 675.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.currentlyplayingbar),
            contentDescription = "Current Song Playing",
            modifier = Modifier.fillMaxSize()
        )

    }
    // Album icon buttons
    Row(
        horizontalArrangement = Arrangement.End,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 520.dp)
            .padding(end = 5.dp)
    ) {
        Spacer(modifier = Modifier.width(200.dp))
        IconButton(
            onClick = {},
            shape = RectangleShape,
            modifier = Modifier.size(212.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.poisoncover),
                contentDescription = "Poison Album Cover",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 520.dp)

    ) {

        IconButton(
            onClick = {},
            shape = RectangleShape,
            modifier = Modifier.width(205.dp).height(218.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.dhjocover),
                contentDescription = "Daryl Hall and John Oates Cover",
                modifier = Modifier.fillMaxSize()
            )
        }

    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 595.dp)
    )
    {
        Spacer(modifier = Modifier.width(10.dp))
        IconButton(
            onClick = {},
            modifier = Modifier.size(190.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.bottomleftalbum),
                contentDescription = "Partial Bottom Left Cover",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 600.dp)
            .padding(end = 4.dp)
    ) {
        IconButton(
            onClick = {},
            modifier = Modifier.size(190.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.bottomrightalbum),
                contentDescription = "Partial Bottom Right Cover",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    // Text for name
    Row( horizontalArrangement = Arrangement.SpaceAround,
        modifier = modifier.fillMaxWidth()) {
        Text(
            text = "<Designed By Samantha Boeve>",
            color = Color.Gray,
            fontStyle = FontStyle.Italic
        )
    }
}




@Preview(showBackground = true)
@Composable
fun LibraryPreview() {
    CloneAssignment357Theme {
        Library()
    }
}
