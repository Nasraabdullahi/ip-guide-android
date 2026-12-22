package dk.ipguide.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun IpRightsScreen(
    onBack: () -> Unit
) {
    var rightsList by remember { mutableStateOf<List<IpRightMetadata>>(defaultIpRights) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            val apiRights = withContext(Dispatchers.IO) {
                RetrofitClient.api.getIpRights()
            }
            if (apiRights.isNotEmpty()) {
                rightsList = apiRights.map {
                    IpRightMetadata(
                        category = IpCategory.VAREMAERKE,
                        title = it.name ?: "IP-rettighed",
                        subtitle = it.description ?: "",
                        description = it.guideText ?: ""
                    )
                }
            }
        } catch (_: Exception) {
            rightsList = defaultIpRights
        } finally {
            isLoading = false
        }
    }

    GuideLayout(
        title = "IP-rettigheder",
        actionText = "Tilbage",
        onAction = onBack
    ) {
        Text(
            text = "Overblik over rettighedstyper (Backend API)",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            rightsList.forEach { item ->
                MetaCard(item = item)
            }
        }
    }
}

@Composable
fun MetaCard(
    item: IpRightMetadata,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
