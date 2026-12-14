package com.pueblosmagicoshidalgo.guia.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pueblosmagicoshidalgo.guia.R
import com.pueblosmagicoshidalgo.guia.data.ModoTema
import com.pueblosmagicoshidalgo.guia.ui.acerca.AcercaScreen
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleScreen
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleUiState
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleViewModel
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaContenido
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaViewModel
import com.pueblosmagicoshidalgo.guia.ui.navigation.Destinos
import com.pueblosmagicoshidalgo.guia.ui.theme.PueblosTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PueblosApp(
    windowWidthSizeClass: WindowWidthSizeClass,
    appViewModel: AppViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val modoTema by appViewModel.modoTema.collectAsStateWithLifecycle()
    PueblosTheme(modoTema = modoTema) {
        val navController = rememberNavController()
        val entrada by navController.currentBackStackEntryAsState()
        val rutaActual = entrada?.destination?.route ?: Destinos.LISTA
        val esInicio = rutaActual == Destinos.LISTA

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            stringResource(
                                when (rutaActual) {
                                    Destinos.ACERCA -> R.string.acerca
                                    Destinos.DETALLE -> R.string.detalle
                                    else -> R.string.titulo_corto
                                },
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    navigationIcon = {
                        if (!esInicio) {
                            IconButton(onClick = { navController.navigateUp() }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.regresar))
                            }
                        }
                    },
                    actions = {
                        IconButton(onClick = { appViewModel.cambiarModoTema(siguienteModo(modoTema)) }) {
                            Icon(
                                when (modoTema) {
                                    ModoTema.SISTEMA -> Icons.Filled.BrightnessAuto
                                    ModoTema.CLARO -> Icons.Filled.LightMode
                                    ModoTema.OSCURO -> Icons.Filled.DarkMode
                                },
                                contentDescription = stringResource(
                                    when (modoTema) {
                                        ModoTema.SISTEMA -> R.string.tema_sistema
                                        ModoTema.CLARO -> R.string.tema_claro
                                        ModoTema.OSCURO -> R.string.tema_oscuro
                                    },
                                ),
                            )
                        }
                        if (rutaActual != Destinos.ACERCA) {
                            IconButton(onClick = { navController.navigate(Destinos.ACERCA) }) {
                                Icon(Icons.Filled.Info, contentDescription = stringResource(R.string.acerca))
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                )
            },
        ) { innerPadding ->
            NavHost(navController = navController, startDestination = Destinos.LISTA) {
                composable(Destinos.LISTA) {
                    val vm: ListaViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val uiState by vm.uiState.collectAsStateWithLifecycle()
                    ListaContenido(
                        uiState = uiState,
                        windowWidthSizeClass = windowWidthSizeClass,
                        onBusquedaCambia = vm::actualizarBusqueda,
                        onSoloFavoritosCambia = vm::cambiarSoloFavoritos,
                        onPuebloClick = { p ->
                            if (windowWidthSizeClass == WindowWidthSizeClass.Expanded) {
                                vm.seleccionar(p.id)
                            } else {
                                navController.navigate(Destinos.detalle(p.id))
                            }
                        },
                        onFavoritoClick = vm::cambiarFavorito,
                        contentPadding = innerPadding,
                    )
                }
                composable(
                    route = Destinos.DETALLE,
                    arguments = listOf(navArgument(Destinos.ARG_ID) { type = NavType.IntType }),
                ) {
                    val vm: DetalleViewModel = viewModel(factory = AppViewModelProvider.Factory)
                    val uiState: DetalleUiState by vm.uiState.collectAsStateWithLifecycle()
                    DetalleScreen(
                        uiState = uiState,
                        onFavoritoClick = vm::cambiarFavorito,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
                composable(Destinos.ACERCA) {
                    AcercaScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

private fun siguienteModo(actual: ModoTema): ModoTema = when (actual) {
    ModoTema.SISTEMA -> ModoTema.CLARO
    ModoTema.CLARO -> ModoTema.OSCURO
    ModoTema.OSCURO -> ModoTema.SISTEMA
}
