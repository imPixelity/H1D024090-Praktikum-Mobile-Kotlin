package com.pemmob.koneksiphp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pemmob.koneksiphp.ui.theme.KoneksiphpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoneksiphpTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LayoutSigma(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LayoutSigma(modifier: Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(Color.Black)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(id = R.drawable.gedung_teknik),
            contentDescription = "Gedung tekniks",
            modifier = Modifier
                .height(150.dp),
            contentScale = ContentScale.FillBounds
        )

        Text(
            text = "Selamat datang di Prodi Informatika,\nFakultas Teknik,\nUniversitas Jenderal Soedirman",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Program Studi Informatika di Universitas Jenderal Soedirman (Unsoed) berdiri pada " +
                    "tahun 2008, berawal dari kebutuhan yang semakin mendesak akan tenaga ahli di bidang " +
                    "teknologi informasi dan komunikasi. Saat itu, perkembangan teknologi yang pesat di " +
                    "Indonesia dan dunia memerlukan adanya program pendidikan tinggi yang mampu mencetak lulusan " +
                    "dengan kompetensi tinggi di bidang informatika." +
                    "\nPada tahun tersebut, Fakultas Sains dan Teknik (FST) Unsoed mengambil inisiatif untuk " +
                    "mendirikan Program Studi Informatika. Pembentukan program studi ini bertujuan untuk " +
                    "memenuhi tuntutan masyarakat dan industri yang membutuhkan tenaga profesional dalam " +
                    "bidang teknologi informasi. Kurikulum yang disusun dirancang untuk memberikan pendidikan " +
                    "berkualitas, menggabungkan aspek praktis dan teoritis dan informatika, seperti pemrograman, " +
                    "sistem informasi, jaringan komputer, dan kecerdasan buatan",
            color = Color.White,
            fontSize = 12.sp,
            textAlign = TextAlign.Justify,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text("NEXT")
            }
        }
    }
}