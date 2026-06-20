package com.example.mvalmacen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvalmacen.ui.theme.MVAlmacenTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVAlmacenTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                         CenterAlignedTopAppBar(
                            title = { Text("MV Almacén", fontWeight = FontWeight.Bold) },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                ) { innerPadding ->
                    DashboardContent(
                        modifier = Modifier.padding(innerPadding),
                        onRegistrarClick = {
                            startActivity(Intent(this, RegistrarEntradaActivity::class.java))
                        },
                        onAltaSkuClick = {
                            startActivity(Intent(this, AltaSkuActivity::class.java))
                        },
                        onVerInventarioClick = {
                            startActivity(Intent(this, HistorialActivity::class.java))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardContent(
    modifier: Modifier = Modifier,
    onRegistrarClick: () -> Unit,
    onAltaSkuClick: () -> Unit,
    onVerInventarioClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        
        DashboardCard(
            title = "Registrar Entradas",
            subtitle = "Escaneo de tarimas y SKUs",
            icon = Icons.Default.Inventory,
            onClick = onRegistrarClick,
            containerColor = MaterialTheme.colorScheme.primary
        )

        DashboardCard(
            title = "Alta de SKUs",
            subtitle = "Gestionar catálogo de productos",
            icon = Icons.Default.Add,
            onClick = onAltaSkuClick,
            containerColor = MaterialTheme.colorScheme.secondary
        )

        DashboardCard(
            title = "Ver Historial",
            subtitle = "Consultar entradas registradas",
            icon = Icons.Default.History,
            onClick = onVerInventarioClick,
            containerColor = MaterialTheme.colorScheme.tertiary
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    containerColor: androidx.compose.ui.graphics.Color
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor.copy(alpha = 0.9f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                )
            }
        }
    }
}
