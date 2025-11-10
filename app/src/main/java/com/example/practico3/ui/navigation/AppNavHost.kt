package com.example.practico3.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.practico3.data.models.Lugar
import com.example.practico3.data.models.Viaje
import com.example.practico3.ui.screens.detalle.DetalleLugarScreen
import com.example.practico3.ui.screens.detalle.DetalleViajeScreen
import com.example.practico3.ui.screens.lista.ListaViajesScreen
import com.example.practico3.ui.screens.misviajes.AgregarLugarScreen
import com.example.practico3.ui.screens.misviajes.CrearViajeScreen
import com.example.practico3.ui.screens.misviajes.MisViajesScreen
import com.example.practico3.ui.screens.splash.SplashLoginScreen
import com.example.practico3.ui.viewmodels.AgregarLugarViewModel
import com.example.practico3.ui.viewmodels.CrearViajeViewModel
import com.example.practico3.ui.viewmodels.DetalleViajeViewModel
import com.example.practico3.ui.viewmodels.ListaViajesViewModel
import com.example.practico3.ui.viewmodels.MisViajesViewModel

object Routes {
    const val SPLASH = "splash"
    const val LIST = "list"
    const val MIS_VIAJES = "mis_viajes"
    const val CREAR_VIAJE = "crear_viaje"
    const val DETAIL = "detail"
    const val LUGAR_DETAIL = "lugar"
    const val AGREGAR_LUGAR = "agregar_lugar"
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier, startRoute: String = Routes.SPLASH) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startRoute, modifier = modifier) {

        composable(Routes.SPLASH) {
            SplashLoginScreen(onLoginSuccess = { usuario ->
                navController.navigate(Routes.LIST)
            })
        }

        composable(Routes.LIST) {
            val listaVM: ListaViajesViewModel = viewModel()
            ListaViajesScreen(
                usuarioActual = "usuario_demo",
                onVolverLogin = { navController.popBackStack() },
                onViajeClick = { viaje ->
                    navController.navigate("${Routes.DETAIL}/${viaje.id}")
                },
                onMisViajesClick = { navController.navigate(Routes.MIS_VIAJES) },
                onCrearViajeClick = { navController.navigate(Routes.CREAR_VIAJE) },
                viewModel = listaVM
            )
        }

        composable(Routes.MIS_VIAJES) {
            val misVM: MisViajesViewModel = viewModel()
            MisViajesScreen(
                usuarioActual = "usuario_demo",
                onBackClick = { navController.popBackStack() },
                onViajeClick = { viaje ->
                    navController.navigate("${Routes.DETAIL}/${viaje.id}")
                },
                onCrearViajeClick = { navController.navigate(Routes.CREAR_VIAJE) },
                viewModel = misVM
            )
        }

        composable(Routes.CREAR_VIAJE) {
            val crearVM: CrearViajeViewModel = viewModel()
            CrearViajeScreen(
                viewModel = crearVM,
                usuarioActual = "usuario_demo",
                onBackClick = { navController.popBackStack() },
                onViajeCreado = { nuevoId ->
                    if (nuevoId > 0) {
                        navController.popBackStack()
                        navController.navigate("${Routes.DETAIL}/$nuevoId")
                    } else {
                        navController.popBackStack()
                    }
                }
            )
        }

        composable(
            route = "${Routes.DETAIL}/{viajeId}",
            arguments = listOf(navArgument("viajeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val viajeId = backStackEntry.arguments?.getInt("viajeId") ?: 0
            val detalleVM: DetalleViajeViewModel = viewModel()

            val viajeDemo = Viaje(
                id = viajeId,
                usuario = "usuario_demo",
                nombreViaje = "Viaje demo",
                pais = "País demo",
                descripcion = "Descripción demo"
            )

            DetalleViajeScreen(
                viaje = viajeDemo,
                onBackClick = { navController.popBackStack() },
                onLugarClick = { lugar ->
                    navController.navigate("${Routes.LUGAR_DETAIL}/${lugar.id}")
                },
                onAgregarLugarClick = {
                    navController.navigate("${Routes.AGREGAR_LUGAR}?viajeId=$viajeId&nombre=${viajeDemo.nombreViaje}")
                },
                viewModel = detalleVM
            )
        }

        composable(
            route = "${Routes.AGREGAR_LUGAR}?viajeId={viajeId}&nombre={nombre}",
            arguments = listOf(
                navArgument("viajeId") { type = NavType.IntType; defaultValue = 0 },
                navArgument("nombre") { type = NavType.StringType; defaultValue = "" }
            )
        ) { backStackEntry ->
            val viajeId = backStackEntry.arguments?.getInt("viajeId") ?: 0
            val nombreViaje = backStackEntry.arguments?.getString("nombre") ?: ""
            val agregarVM: AgregarLugarViewModel = viewModel()

            AgregarLugarScreen(
                viajeId = viajeId,
                nombreViaje = nombreViaje,
                onBackClick = { navController.popBackStack() },
                onLugarAgregado = { nuevoId ->
                    navController.popBackStack()

                    if (nuevoId != null && nuevoId > 0) {
                        navController.navigate("${Routes.LUGAR_DETAIL}/$nuevoId")
                    }
                },
                viewModel = agregarVM
            )
        }

        composable(
            route = "${Routes.LUGAR_DETAIL}/{lugarId}",
            arguments = listOf(navArgument("lugarId") { type = NavType.IntType })
        ) { backStackEntry ->
            val lugarId = backStackEntry.arguments?.getInt("lugarId") ?: 0

            val lugarDemo = Lugar(
                id = lugarId,
                viajeId = 0,
                nombre = "Lugar #$lugarId",
                ciudad = "",
                descripcion = "",
                indicaciones = "",
                tiempoRecomendado = "",
                precio = "",
                imagenRes = android.R.drawable.ic_menu_camera
            )

            DetalleLugarScreen(
                lugar = lugarDemo,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
