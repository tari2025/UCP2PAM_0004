
package com.example.ternak.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternak.ui.theme.*
import com.example.ternak.viewmodel.AuthViewModel
import com.example.ternak.viewmodel.HewanViewModel

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel = viewModel(),
    hewanViewModel: HewanViewModel = viewModel()
) {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            LaunchedEffect(authViewModel.loggedIn) {
                val loggedIn = authViewModel.loggedIn

                if (loggedIn != null) {
                    navController.navigate(
                        if (loggedIn) "home" else "login"
                    ) {
                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                }
            }

            LoadingScreen()
        }

        composable("login") {
            LoginScreen(
                loading = authViewModel.loading,
                error = authViewModel.error,

                onLoginClick = { email, password ->
                    authViewModel.login(email, password) {
                        navController.navigate("home") {
                            popUpTo("login") {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                },

                onRegisterClick = {
                    authViewModel.clearError()
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterClick = { username, email, password ->
                    authViewModel.register(
                        username,
                        email,
                        password
                    ) {
                        Toast.makeText(
                            context,
                            "Registrasi berhasil",
                            Toast.LENGTH_SHORT
                        ).show()

                        navController.popBackStack()
                    }
                },

                onLoginClick = {
                    authViewModel.clearError()
                    navController.popBackStack()
                }
            )

            if (authViewModel.error.isNotBlank()) {
                AlertDialog(
                    onDismissRequest = {
                        authViewModel.clearError()
                    },
                    title = { Text("Register gagal") },
                    text = { Text(authViewModel.error) },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                authViewModel.clearError()
                            }
                        ) {
                            Text("OK")
                        }
                    }
                )
            }
        }

        composable("home") {
            LaunchedEffect(Unit) {
                hewanViewModel.getHewan()
            }

            HomeScreen(
                daftarHewan = hewanViewModel.daftarHewan,
                loading = hewanViewModel.loading,
                error = hewanViewModel.error,

                onDetailClick = { id ->
                    hewanViewModel.clearError()
                    navController.navigate("detail/$id")
                },

                onTambahClick = {
                    hewanViewModel.clearError()
                    navController.navigate("tambah")
                },

                onRefreshClick = {
                    hewanViewModel.getHewan()
                },

                onLogoutClick = {
                    authViewModel.logout {
                        hewanViewModel.clearData()

                        navController.navigate("login") {
                            popUpTo("home") {
                                inclusive = true
                            }
                        }
                    }
                }
            )
        }

        composable("tambah") {
            HewanFormScreen(
                loading = hewanViewModel.loading,
                error = hewanViewModel.error,

                onBackClick = {
                    hewanViewModel.clearError()
                    navController.popBackStack()
                },

                onSaveClick = { request ->
                    hewanViewModel.tambahHewan(request) {
                        Toast.makeText(
                            context,
                            "Hewan berhasil ditambahkan",
                            Toast.LENGTH_SHORT
                        ).show()

                        navController.popBackStack()
                    }
                }
            )
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getInt("id") ?: 0

            LaunchedEffect(id) {
                hewanViewModel.getDetail(id)
            }

            val detail = hewanViewModel.detailHewan

            when {
                detail != null && detail.id == id -> {
                    DetailScreen(
                        hewan = detail,
                        loading = hewanViewModel.loading,
                        error = hewanViewModel.error,

                        onBackClick = {
                            hewanViewModel.clearError()
                            navController.popBackStack()
                        },

                        onBuyClick = {
                            hewanViewModel.beliHewan(detail) {
                                Toast.makeText(
                                    context,
                                    "Pembelian berhasil",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },

                        onEditClick = {
                            hewanViewModel.clearError()
                            navController.navigate("edit/$id")
                        },

                        onDeleteClick = {
                            hewanViewModel.hapusHewan(id) {
                                Toast.makeText(
                                    context,
                                    "Hewan berhasil dihapus",
                                    Toast.LENGTH_SHORT
                                ).show()

                                navController.popBackStack()
                            }
                        }
                    )
                }

                hewanViewModel.error.isNotBlank() -> {
                    ErrorScreen(
                        message = hewanViewModel.error,
                        onBackClick = {
                            hewanViewModel.clearError()
                            navController.popBackStack()
                        }
                    )
                }

                else -> LoadingScreen()
            }
        }

        composable(
            route = "edit/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getInt("id") ?: 0

            LaunchedEffect(id) {
                if (hewanViewModel.detailHewan?.id != id) {
                    hewanViewModel.getDetail(id)
                }
            }

            val detail = hewanViewModel.detailHewan

            when {
                detail != null && detail.id == id -> {
                    HewanFormScreen(
                        hewan = detail,
                        loading = hewanViewModel.loading,
                        error = hewanViewModel.error,

                        onBackClick = {
                            hewanViewModel.clearError()
                            navController.popBackStack()
                        },

                        onSaveClick = { request ->
                            hewanViewModel.editHewan(
                                id,
                                request
                            ) {
                                Toast.makeText(
                                    context,
                                    "Data berhasil diperbarui",
                                    Toast.LENGTH_SHORT
                                ).show()

                                navController.popBackStack()
                            }
                        }
                    )
                }

                hewanViewModel.error.isNotBlank() -> {
                    ErrorScreen(
                        message = hewanViewModel.error,
                        onBackClick = {
                            hewanViewModel.clearError()
                            navController.popBackStack()
                        }
                    )
                }

                else -> LoadingScreen()
            }
        }
    }
}

@Composable
private fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorScreen(
    message: String,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error
        )

        Button(onClick = onBackClick) {
            Text("Kembali")
        }
    }
}
