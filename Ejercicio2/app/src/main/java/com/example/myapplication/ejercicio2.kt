package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ejercicio2(
    modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier.fillMaxHeight()

    ) {
        val image = painterResource(R.drawable.bg_compose_background)


        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .safeDrawingPadding(),
            contentScale = ContentScale.FillWidth

        )

        Box {
            Text(
                text = stringResource(R.string.title),
                fontSize = 24.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

        Box {
            Text(
                text = stringResource(R.string.text1),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                textAlign = TextAlign.Justify
            )
        }

        Box {
            Text(
                text = stringResource(R.string.text2),
                modifier = Modifier.padding(16.dp),
                textAlign = TextAlign.Justify
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticuloPreview() {
    ejercicio2()
}