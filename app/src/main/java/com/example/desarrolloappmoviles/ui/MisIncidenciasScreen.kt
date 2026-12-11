package com.example.desarrolloappmoviles.ui

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.desarrolloappmoviles.model.IncidenciaEntity
import com.example.desarrolloappmoviles.viewmodel.IncidenciaViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MisIncidenciasScreen(
    viewModel: IncidenciaViewModel,
    crearReporte: () -> Unit,
    modifier: Modifier = Modifier,
    abrirDetalle: (IncidenciaEntity) -> Unit = {}
) {
    val incidencias by viewModel.incidencias.collectAsState()
    var pestanaSeleccionada by rememberSaveable { mutableIntStateOf(0) }
    var estadoSeleccionado by rememberSaveable { mutableStateOf("Todos") }
    var menuEstadosAbierto by remember { mutableStateOf(false) }
    var incidenciaPorEliminar by remember { mutableStateOf<IncidenciaEntity?>(null) }

    val correoUsuario = viewModel.correoUsuarioActual
        .trim()
        .lowercase()

    val incidenciasPropias = incidencias.filter {
        it.correoUsuario?.trim()?.lowercase() == correoUsuario
    }

    val incidenciasOtrosSectores = incidencias.filter {
        it.correoUsuario?.trim()?.lowercase() != correoUsuario
    }

    val incidenciasVisibles = if (pestanaSeleccionada == 0) {
        incidenciasPropias
    } else {
        incidenciasOtrosSectores
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.List,
                    contentDescription = "Lista de incidencias",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(34.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Incidencias comunitarias",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text("Consulta tus reportes y los de otros usuarios ficticios.")
                }
            }
        }

        if (viewModel.errorConsulta.isNotEmpty()) {
            Text(viewModel.errorConsulta, color = MaterialTheme.colorScheme.error)
            OutlinedButton(
                onClick = {
                    if (estadoSeleccionado == "Todos") {
                        viewModel.cargarIncidencias()
                    } else {
                        viewModel.filtrarIncidenciasPorEstado(estadoSeleccionado)
                    }
                }
            ) {
                Text("Reintentar")
            }
        }

        PrimaryTabRow(selectedTabIndex = pestanaSeleccionada) {
            Tab(
                selected = pestanaSeleccionada == 0,
                onClick = { pestanaSeleccionada = 0 },
                text = { Text("Mis incidencias (${incidenciasPropias.size})") }
            )
            Tab(
                selected = pestanaSeleccionada == 1,
                onClick = { pestanaSeleccionada = 1 },
                text = { Text("Comunidad (${incidenciasOtrosSectores.size})") }
            )
        }

        Box {
            OutlinedButton(
                onClick = { menuEstadosAbierto = true },
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Estado: $estadoSeleccionado")
            }

            DropdownMenu(
                expanded = menuEstadosAbierto,
                onDismissRequest = { menuEstadosAbierto = false }
            ) {
                listOf("Todos", "Ingresada", "En revisión", "Cerrada").forEach { estado ->
                    DropdownMenuItem(
                        text = { Text(estado) },
                        onClick = {
                            estadoSeleccionado = estado
                            menuEstadosAbierto = false
                            if (estado == "Todos") {
                                viewModel.cargarIncidencias()
                            } else {
                                viewModel.filtrarIncidenciasPorEstado(estado)
                            }
                        }
                    )
                }
            }
        }

        if (incidenciasVisibles.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(36.dp)
                    )

                    Text(
                        text = if (pestanaSeleccionada == 0) {
                            "Aún no has registrado incidencias."
                        } else {
                            "Aún no hay reportes de otros usuarios ficticios."
                        },
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (pestanaSeleccionada == 0) {
                        OutlinedButton(
                            onClick = crearReporte,
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text("Crear mi primer reporte")
                        }
                    }
                }
            }
        } else {
            incidenciasVisibles.forEach { incidencia ->
                IncidenciaCard(
                    incidencia = incidencia,
                    alTocar = { abrirDetalle(incidencia) },
                    alSolicitarEliminar = if (pestanaSeleccionada == 0) {
                        { incidenciaPorEliminar = incidencia }
                    } else {
                        null
                    }
                )
            }
        }
    }

    incidenciaPorEliminar?.let { incidencia ->
        AlertDialog(
            onDismissRequest = { incidenciaPorEliminar = null },
            title = { Text("Eliminar incidencia") },
            text = {
                Text("¿Quieres eliminar este reporte? Esta acción no se puede deshacer.")
            },
            confirmButton = {
                TextButton(
                    enabled = !viewModel.eliminandoIncidencia,
                    onClick = {
                        viewModel.eliminarIncidencia(incidencia.id)
                        incidenciaPorEliminar = null
                    }
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { incidenciaPorEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun IncidenciaCard(
    incidencia: IncidenciaEntity,
    alTocar: () -> Unit,
    alSolicitarEliminar: (() -> Unit)? = null
) {
    val foto = remember(incidencia.id, incidencia.fotoEvidencia) {
        incidencia.fotoEvidencia?.let { bytes ->
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        }
    }

    val fecha = remember(incidencia.fechaRegistro) {
        SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date(incidencia.fechaRegistro))
    }

    val estadoNormalizado = incidencia.estado.trim().lowercase()

    val colorFondoEstado = when (estadoNormalizado) {
        "cerrada" -> MaterialTheme.colorScheme.tertiaryContainer
        "en revisión" -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.primaryContainer
    }

    val colorTextoEstado = when (estadoNormalizado) {
        "cerrada" -> MaterialTheme.colorScheme.onTertiaryContainer
        "en revisión" -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = alTocar),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (foto != null) {
                Image(
                    bitmap = foto.asImageBitmap(),
                    contentDescription = "Foto de la incidencia",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clip(RoundedCornerShape(14.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = incidencia.categoria.ifBlank { "Reporte comunitario" },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    color = colorFondoEstado,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = incidencia.estado.ifBlank { "Sin estado" },
                        color = colorTextoEstado,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        )
                    )
                }
            }

            if (alSolicitarEliminar != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(onClick = alSolicitarEliminar) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = "Eliminar mi incidencia",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = incidencia.sector.ifBlank { "Sector sin especificar" },
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Text(
                text = "Prioridad: ${incidencia.prioridad.ifBlank { "Sin especificar" }}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Fecha: $fecha",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Toca para ver los detalles",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}