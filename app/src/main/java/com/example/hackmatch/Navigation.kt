package com.example.hackmatch

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.hackmatch.theme.*
import com.example.hackmatch.ui.MainViewModel
import com.example.hackmatch.ui.screens.*

private enum class BottomTab(val label: String, val icon: ImageVector, val key: NavKey) {
    DISCOVER("Discover", Icons.Default.Explore, com.example.hackmatch.Discover),
    HACKATHONS("Hackathons", Icons.Default.EmojiEvents, com.example.hackmatch.Hackathons),
    MATCHES("Matches", Icons.Default.Favorite, com.example.hackmatch.Matches),
    TEAMS("Teams", Icons.Default.Groups, com.example.hackmatch.MyTeams),
    PROFILE("Profile", Icons.Default.Person, com.example.hackmatch.MyProfile),
}

@Composable
fun MainNavigation() {
    val viewModel: MainViewModel = viewModel()

    val currentUserId by viewModel.currentUserId.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val authError by viewModel.authError.collectAsStateWithLifecycle()
    val needsProfileSetup by viewModel.needsProfileSetup.collectAsStateWithLifecycle()

    // Discover state
    val discoverUsers by viewModel.discoverUsers.collectAsStateWithLifecycle()
    val showMatchDialog by viewModel.showMatchDialog.collectAsStateWithLifecycle()
    val matchedUserName by viewModel.matchedUserName.collectAsStateWithLifecycle()

    // Matches state
    val matches by viewModel.matches.collectAsStateWithLifecycle()
    val lastMessages by viewModel.lastMessages.collectAsStateWithLifecycle()

    // Chat state
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val chatUser by viewModel.chatUser.collectAsStateWithLifecycle()

    // Hackathons state
    val hackathons by viewModel.hackathons.collectAsStateWithLifecycle()
    val selectedHackathon by viewModel.selectedHackathon.collectAsStateWithLifecycle()

    // Teams state
    val myTeams by viewModel.myTeams.collectAsStateWithLifecycle()

    // Navigation state
    val backStack = rememberNavBackStack(Splash)
    var selectedTab by remember { mutableStateOf(BottomTab.DISCOVER) }

    // Handle auth state changes for navigation
    LaunchedEffect(currentUserId, isLoading, needsProfileSetup) {
        if (isLoading) return@LaunchedEffect

        val backstackKeys = backStack.toList()
        val isOnAuthScreen = backstackKeys.any { it is Splash || it is Login || it is Register || it is ProfileSetup }

        if (currentUserId != null && needsProfileSetup) {
            backStack.clear()
            backStack.add(ProfileSetup)
        } else if (currentUserId != null && isOnAuthScreen) {
            backStack.clear()
            backStack.add(Discover)
        } else if (currentUserId == null && !isOnAuthScreen && !isLoading) {
            backStack.clear()
            backStack.add(Login)
        }
    }

    // Show bottom bar only on main tabs
    val currentKey = backStack.lastOrNull()
    val showBottomBar = currentKey is com.example.hackmatch.Discover ||
            currentKey is com.example.hackmatch.Hackathons ||
            currentKey is com.example.hackmatch.Matches ||
            currentKey is com.example.hackmatch.MyTeams ||
            currentKey is com.example.hackmatch.MyProfile

    Scaffold(
        containerColor = HMBackground,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = HMSurface,
                    tonalElevation = 4.dp
                ) {
                    BottomTab.entries.forEach { tab ->
                        val isSelected = when (tab) {
                            BottomTab.DISCOVER -> currentKey is com.example.hackmatch.Discover
                            BottomTab.HACKATHONS -> currentKey is com.example.hackmatch.Hackathons
                            BottomTab.MATCHES -> currentKey is com.example.hackmatch.Matches
                            BottomTab.TEAMS -> currentKey is com.example.hackmatch.MyTeams
                            BottomTab.PROFILE -> currentKey is com.example.hackmatch.MyProfile
                        }
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                selectedTab = tab
                                // Replace current tab instead of stacking
                                val current = backStack.lastOrNull()
                                if (current != tab.key) {
                                    backStack.removeLastOrNull()
                                    backStack.add(tab.key)
                                }
                            },
                            icon = { Icon(tab.icon, tab.label) },
                            label = { Text(tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = HMPurple,
                                selectedTextColor = HMPurple,
                                indicatorColor = HMPurple.copy(alpha = 0.1f),
                                unselectedIconColor = HMOnSurfaceVariant,
                                unselectedTextColor = HMOnSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                entryProvider = entryProvider {
                    entry<Splash> {
                        SplashScreen(
                            onSplashFinished = {
                                backStack.clear()
                                if (currentUserId != null) {
                                    backStack.add(Discover)
                                } else {
                                    backStack.add(Login)
                                }
                            }
                        )
                    }

                    entry<Login> {
                        LoginScreen(
                            onLogin = { email, password ->
                                viewModel.login(email, password)
                            },
                            onNavigateToRegister = {
                                backStack.removeLastOrNull()
                                backStack.add(Register)
                            },
                            errorMessage = authError
                        )
                    }

                    entry<Register> {
                        RegisterScreen(
                            onRegister = { name, email, password ->
                                viewModel.register(name, email, password)
                            },
                            onNavigateToLogin = {
                                backStack.removeLastOrNull()
                                backStack.add(Login)
                            },
                            errorMessage = authError
                        )
                    }

                    entry<ProfileSetup> {
                        ProfileSetupScreen(
                            onComplete = { bio, skills, year, lookingFor, leetcodeId ->
                                viewModel.completeProfileSetup(bio, skills, year, lookingFor, leetcodeId)
                            }
                        )
                    }

                    entry<Discover> {
                        DiscoverScreen(
                            users = discoverUsers,
                            onSwipeLeft = { viewModel.swipeLeft(it) },
                            onSwipeRight = { viewModel.swipeRight(it) },
                            showMatchDialog = showMatchDialog,
                            matchedUserName = matchedUserName,
                            onDismissMatchDialog = { viewModel.dismissMatchDialog() }
                        )
                    }

                    entry<Matches> {
                        MatchesScreen(
                            matches = matches,
                            lastMessages = lastMessages,
                            onMatchClick = { matchId, user ->
                                viewModel.openChat(matchId, user)
                                backStack.add(Chat(matchId = matchId, userId = user.id))
                            }
                        )
                    }

                    entry<Chat> { key ->
                        val user = chatUser
                        if (user != null) {
                            ChatScreen(
                                otherUser = user,
                                messages = chatMessages,
                                currentUserId = currentUserId ?: 0L,
                                onSendMessage = { viewModel.sendMessage(it) },
                                onBack = { backStack.removeLastOrNull() }
                            )
                        }
                    }

                    entry<Hackathons> {
                        HackathonsScreen(
                            hackathons = hackathons,
                            onHackathonClick = { hackathon ->
                                viewModel.selectHackathon(hackathon)
                                backStack.add(HackathonDetail(hackathonId = hackathon.id))
                            }
                        )
                    }

                    entry<HackathonDetail> { key ->
                        val hackathon = selectedHackathon
                        if (hackathon != null) {
                            HackathonDetailScreen(
                                hackathon = hackathon,
                                onBack = {
                                    viewModel.clearSelectedHackathon()
                                    backStack.removeLastOrNull()
                                },
                                onJoin = {
                                    // Navigate to Discover tab so user can find teammates
                                    viewModel.clearSelectedHackathon()
                                    backStack.clear()
                                    backStack.add(Discover)
                                    selectedTab = BottomTab.DISCOVER
                                }
                            )
                        }
                    }

                    entry<MyTeams> {
                        MyTeamScreen(teams = myTeams)
                    }

                    entry<MyProfile> {
                        val user = currentUser
                        if (user != null) {
                            MyProfileScreen(
                                user = user,
                                onLogout = {
                                    viewModel.logout()
                                    backStack.clear()
                                    backStack.add(Login)
                                }
                            )
                        }
                    }
                }
            )
        }
    }
}
