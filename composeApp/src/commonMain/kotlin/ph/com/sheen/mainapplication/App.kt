package ph.com.sheen.mainapplication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mainapplication.composeapp.generated.resources.Res
import mainapplication.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ph.com.sheen.encryption.api.Crypto
import ph.com.sheen.encryption.model.CryptoKey

@Composable
@Preview
fun App() {
    MaterialTheme {

        Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            LoadingSkeleton()
        }
//        val encrypData1 by remember { mutableStateOf("") }
//        val key = "SheenSheenSheen1".encodeToByteArray()
//        val crypto = Crypto()
//        val encrypData =
//            crypto.symmetricCrypto.encrypt("Sheen".encodeToByteArray(), CryptoKey(raw = key))
//        val decryptedData =
//            crypto.symmetricCrypto.decrypt(encrypData.encodeToByteArray(), CryptoKey(raw = key))
//        var showContent by remember { mutableStateOf(false) }
//        Column(
//            modifier = Modifier
//                .background(MaterialTheme.colorScheme.primaryContainer)
//                .safeContentPadding()
//                .fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//            Button(onClick = { showContent = !showContent }) {
//                Text("Click me!")
//            }
//            AnimatedVisibility(showContent) {
//                val greeting = remember { Greeting().greet() }
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                ) {
//                    Image(painterResource(Res.drawable.compose_multiplatform), null)
//                    Text(encrypData)
//                    Text(decryptedData)
//                }
//            }
//        }
    }
}