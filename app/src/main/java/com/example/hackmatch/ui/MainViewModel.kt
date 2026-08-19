package com.example.hackmatch.ui

import android.app.Application
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.hackmatch.HackMatchApplication
import com.example.hackmatch.dataStore
import com.example.hackmatch.data.model.*
import com.example.hackmatch.ui.screens.TeamWithDetails
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as HackMatchApplication
    private val userRepo = app.userRepository
    private val hackathonRepo = app.hackathonRepository
    private val matchRepo = app.matchRepository
    private val teamRepo = app.teamRepository
    private val notificationHelper = NotificationHelper(app)

    companion object {
        val USER_ID_KEY = longPreferencesKey("logged_in_user_id")
    }

    // Auth state
    private val _currentUserId = MutableStateFlow<Long?>(null)
    val currentUserId: StateFlow<Long?> = _currentUserId

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _needsProfileSetup = MutableStateFlow(false)
    val needsProfileSetup: StateFlow<Boolean> = _needsProfileSetup

    // Discover
    private val _discoverUsers = MutableStateFlow<List<User>>(emptyList())
    val discoverUsers: StateFlow<List<User>> = _discoverUsers

    private val _showMatchDialog = MutableStateFlow(false)
    val showMatchDialog: StateFlow<Boolean> = _showMatchDialog

    private val _matchedUserName = MutableStateFlow("")
    val matchedUserName: StateFlow<String> = _matchedUserName

    // Matches
    private val _matches = MutableStateFlow<List<Pair<Long, User>>>(emptyList())
    val matches: StateFlow<List<Pair<Long, User>>> = _matches

    private val _lastMessages = MutableStateFlow<Map<Long, String>>(emptyMap())
    val lastMessages: StateFlow<Map<Long, String>> = _lastMessages

    // Chat
    private val _chatMessages = MutableStateFlow<List<Message>>(emptyList())
    val chatMessages: StateFlow<List<Message>> = _chatMessages

    private val _chatUser = MutableStateFlow<User?>(null)
    val chatUser: StateFlow<User?> = _chatUser

    private var currentMatchId: Long? = null

    // Hackathons
    val hackathons: StateFlow<List<Hackathon>> = hackathonRepo.getAllHackathons()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedHackathon = MutableStateFlow<Hackathon?>(null)
    val selectedHackathon: StateFlow<Hackathon?> = _selectedHackathon

    // Teams
    private val _myTeams = MutableStateFlow<List<TeamWithDetails>>(emptyList())
    val myTeams: StateFlow<List<TeamWithDetails>> = _myTeams

    init {
        // Check for saved session
        viewModelScope.launch {
            app.dataStore.data.first().let { prefs ->
                val savedId = prefs[USER_ID_KEY]
                if (savedId != null) {
                    val user = userRepo.getUserById(savedId)
                    if (user != null) {
                        _currentUserId.value = user.id
                        _currentUser.value = user
                        loadDiscoverUsers()
                        loadMatches()
                        loadTeams()
                    }
                }
                _isLoading.value = false
            }
        }
    }

    // Auth
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authError.value = null
            val user = userRepo.login(email, password)
            if (user != null) {
                _currentUserId.value = user.id
                _currentUser.value = user
                saveSession(user.id)
                loadDiscoverUsers()
                loadMatches()
                loadTeams()
            } else {
                _authError.value = "Invalid email or password"
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _authError.value = null
            val existing = userRepo.getUserByEmail(email)
            if (existing != null) {
                _authError.value = "Account with this email already exists"
                return@launch
            }
            val colors = listOf(0xFF7C4DFF, 0xFFE040FB, 0xFF00E5FF, 0xFF00E676, 0xFFFF6D00, 0xFF448AFF, 0xFFFF1744, 0xFF651FFF)
            val user = User(
                name = name,
                email = email,
                password = password,
                avatarColor = colors.random().toInt()
            )
            val id = userRepo.register(user)
            _currentUserId.value = id
            _currentUser.value = user.copy(id = id)
            _needsProfileSetup.value = true
            saveSession(id)
        }
    }

    fun completeProfileSetup(bio: String, skills: String, year: String, lookingFor: String, leetcodeId: String) {
        viewModelScope.launch {
            val user = _currentUser.value ?: return@launch
            val updated = user.copy(
                bio = bio,
                skills = skills,
                year = year,
                lookingFor = lookingFor,
                leetcodeId = leetcodeId
            )
            userRepo.updateUser(updated)
            _currentUser.value = updated
            _needsProfileSetup.value = false
            loadDiscoverUsers()
            loadMatches()
            loadTeams()
        }
    }

    fun logout() {
        viewModelScope.launch {
            app.dataStore.edit { it.remove(USER_ID_KEY) }
            _currentUserId.value = null
            _currentUser.value = null
            _discoverUsers.value = emptyList()
            _matches.value = emptyList()
            _myTeams.value = emptyList()
        }
    }

    private suspend fun saveSession(userId: Long) {
        app.dataStore.edit { it[USER_ID_KEY] = userId }
    }

    // Discover
    private fun loadDiscoverUsers() {
        val userId = _currentUserId.value ?: return
        val college = _currentUser.value?.college ?: "MIT"
        viewModelScope.launch {
            userRepo.getOtherUsersFromCollege(userId, college).collect { allUsers ->
                val swipedIds = matchRepo.getSwipedUserIds(userId)
                _discoverUsers.value = allUsers.filter { it.id !in swipedIds }
            }
        }
    }

    fun swipeLeft(user: User) {
        val currentId = _currentUserId.value ?: return
        viewModelScope.launch {
            matchRepo.recordSwipe(Swipe(swiperId = currentId, swipedId = user.id, isLike = false))
            _discoverUsers.value = _discoverUsers.value.filter { it.id != user.id }
            
            // Randomly simulate someone liked you back (for demo purposes)
            if ((1..10).random() > 8) {
                notificationHelper.showLikeNotification("A hacker")
            }
        }
    }

    fun swipeRight(user: User) {
        val currentId = _currentUserId.value ?: return
        viewModelScope.launch {
            matchRepo.recordSwipe(Swipe(swiperId = currentId, swipedId = user.id, isLike = true))

            // Check for mutual like
            val mutual = matchRepo.checkMutualLike(currentId, user.id)
            if (mutual != null) {
                // It's a match!
                matchRepo.createMatch(Match(userId1 = currentId, userId2 = user.id))
                _matchedUserName.value = user.name
                _showMatchDialog.value = true
                notificationHelper.showMatchNotification(user.name)
                loadMatches()
            }

            _discoverUsers.value = _discoverUsers.value.filter { it.id != user.id }
        }
    }

    fun dismissMatchDialog() {
        _showMatchDialog.value = false
    }

    // Matches
    private fun loadMatches() {
        val userId = _currentUserId.value ?: return
        viewModelScope.launch {
            matchRepo.getMatchesForUser(userId).collect { matchList ->
                val matchPairs = matchList.map { match ->
                    val otherId = if (match.userId1 == userId) match.userId2 else match.userId1
                    val otherUser = userRepo.getUserById(otherId)
                    match.id to otherUser
                }.filter { it.second != null }.map { it.first to it.second!! }

                _matches.value = matchPairs

                // Load last messages
                val msgs = mutableMapOf<Long, String>()
                matchList.forEach { match ->
                    val lastMsg = matchRepo.getLastMessage(match.id)
                    if (lastMsg != null) msgs[match.id] = lastMsg.content
                }
                _lastMessages.value = msgs
            }
        }
    }

    // Chat
    fun openChat(matchId: Long, otherUser: User) {
        currentMatchId = matchId
        _chatUser.value = otherUser
        viewModelScope.launch {
            matchRepo.getMessagesForMatch(matchId).collect { messages ->
                _chatMessages.value = messages
            }
        }
    }

    fun sendMessage(content: String) {
        val matchId = currentMatchId ?: return
        val userId = _currentUserId.value ?: return
        viewModelScope.launch {
            matchRepo.sendMessage(Message(matchId = matchId, senderId = userId, content = content))
        }
    }

    // Hackathons
    fun selectHackathon(hackathon: Hackathon) {
        _selectedHackathon.value = hackathon
    }

    fun clearSelectedHackathon() {
        _selectedHackathon.value = null
    }

    // Teams
    private fun loadTeams() {
        val userId = _currentUserId.value ?: return
        viewModelScope.launch {
            teamRepo.getTeamsForUser(userId).collect { teamList ->
                val details = teamList.map { team ->
                    val hackathon = hackathonRepo.getHackathonById(team.hackathonId)
                    val memberIds = if (team.memberIds.isBlank()) emptyList()
                    else team.memberIds.split(",").mapNotNull { it.trim().toLongOrNull() }
                    val allIds = (listOf(team.leaderId) + memberIds).distinct()
                    val members = userRepo.getUsersByIds(allIds)
                    TeamWithDetails(team, hackathon, members)
                }
                _myTeams.value = details
            }
        }
    }

    fun clearAuthError() {
        _authError.value = null
    }
}
