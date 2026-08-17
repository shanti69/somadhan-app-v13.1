package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.data.entity.AdditionalChargeEntity
import com.example.data.entity.CategoryEntity
import com.example.data.entity.EscrowEntity
import com.example.data.entity.ReputationEventEntity
import com.example.data.repository.FirestoreAdminMetrics
import com.example.ui.navigation.Screen
import com.example.ui.components.ReputationBadge
import com.example.ui.components.RoleBadge
import com.example.ui.components.StatCard
import com.example.ui.components.StatusBadge
import com.example.ui.components.RealtimeLocationBar
import com.example.ui.theme.SomadhanBg
import com.example.ui.theme.SomadhanBorder
import com.example.ui.theme.SomadhanCardBg
import com.example.ui.theme.SomadhanDivider
import com.example.ui.theme.SomadhanError
import com.example.ui.theme.SomadhanErrorLight
import com.example.ui.theme.SomadhanInfo
import com.example.ui.theme.SomadhanOrange
import com.example.ui.theme.SomadhanOrangeLight
import com.example.ui.theme.SomadhanSuccess
import com.example.ui.theme.SomadhanSuccessLight
import com.example.ui.theme.SomadhanTextHint
import com.example.ui.theme.SomadhanTextPrimary
import com.example.ui.theme.SomadhanTextSecondary
import com.example.ui.viewmodel.SomadhanViewModel
import com.example.util.DistanceUtil
import com.example.util.Formatters
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    viewModel: SomadhanViewModel,
    onNavigateBack: () -> Unit,
    onNavigate: (String) -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val allUsers by viewModel.allUsers.collectAsStateWithLifecycle()
    val allProblems by viewModel.allProblems.collectAsStateWithLifecycle()
    val allCategories by viewModel.allCategories.collectAsStateWithLifecycle()
    val allWithdrawals by viewModel.allWithdrawals.collectAsStateWithLifecycle()
    val allAdminNotifications by viewModel.allAdminNotifications.collectAsStateWithLifecycle()
    val allHeldEscrows by viewModel.allHeldEscrows.collectAsStateWithLifecycle()
    val allAdditionalCharges by viewModel.allAdditionalCharges.collectAsStateWithLifecycle()
    val allTransactions by viewModel.allTransactions.collectAsStateWithLifecycle()
    val adminMetrics by viewModel.firestoreAdminMetrics.collectAsStateWithLifecycle()
    val liveLocation by viewModel.liveLocation.collectAsStateWithLifecycle()
    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    data class AdminDrawerItem(
        val index: Int,
        val title: String,
        val icon: androidx.compose.ui.graphics.vector.ImageVector
    )

    val drawerItems = listOf(
        AdminDrawerItem(0, "পরিসংখ্যান ও চার্ট", Icons.Default.BarChart),
        AdminDrawerItem(1, "কেওয়াইসি", Icons.Default.VerifiedUser),
        AdminDrawerItem(2, "উইথড্রয়াল", Icons.Default.AccountBalanceWallet),
        AdminDrawerItem(3, "বিজ্ঞপ্তি প্রেরণ", Icons.Default.NotificationsActive),
        AdminDrawerItem(4, "ইউজারগণ", Icons.Default.Group),
        AdminDrawerItem(5, "সমস্যাসমূহ", Icons.Default.Assignment),
        AdminDrawerItem(6, "ক্যাটাগরি", Icons.Default.Category),
        AdminDrawerItem(7, "Escrow", Icons.Default.Shield),
        AdminDrawerItem(8, "অতিরিক্ত চার্জ", Icons.Default.PostAdd),
        AdminDrawerItem(9, "লেনদেন হিস্ট্রি", Icons.Default.ReceiptLong),
        AdminDrawerItem(10, "সেটিংস", Icons.Default.Settings)
    )

    var showAddCategoryDialog by remember { mutableStateOf(false) }
    var newCatName by remember { mutableStateOf("") }
    var newCatMinBudget by remember { mutableStateOf("") }
    var newCatMaxBudget by remember { mutableStateOf("") }
    var newCatIsPhysical by remember { mutableStateOf(true) }

    if (showAddCategoryDialog) {
        AlertDialog(
            onDismissRequest = { showAddCategoryDialog = false },
            title = { Text("নতুন ক্যাটাগরি যুক্ত করুন", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary) },
            text = {
                Column {
                    OutlinedTextField(
                        value = newCatName,
                        onValueChange = { newCatName = it },
                        label = { Text("ক্যাটাগরির নাম (বাংলায়)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newCatMinBudget,
                        onValueChange = { newCatMinBudget = it },
                        label = { Text("ডিফল্ট সর্বনিম্ন বাজেট (৳)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newCatMaxBudget,
                        onValueChange = { newCatMaxBudget = it },
                        label = { Text("ডিফল্ট সর্বোচ্চ বাজেট (৳)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = { newCatIsPhysical = true },
                            colors = ButtonDefaults.buttonColors(containerColor = if (newCatIsPhysical) SomadhanOrange else SomadhanCardBg),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text("ফিজিক্যাল", color = if (newCatIsPhysical) Color.White else SomadhanTextPrimary)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = { newCatIsPhysical = false },
                            colors = ButtonDefaults.buttonColors(containerColor = if (!newCatIsPhysical) SomadhanOrange else SomadhanCardBg),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text("ভার্চুয়াল", color = if (!newCatIsPhysical) Color.White else SomadhanTextPrimary)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newCatName.isNotBlank()) {
                            viewModel.adminAddCategory(
                                CategoryEntity(
                                    id = "cat_" + System.currentTimeMillis(),
                                    nameBangla = newCatName,
                                    nameEnglish = newCatName,
                                    isPhysical = newCatIsPhysical,
                                    iconName = "Build",
                                    keywords = newCatName,
                                    minBudget = newCatMinBudget.toDoubleOrNull() ?: 300.0,
                                    maxBudget = newCatMaxBudget.toDoubleOrNull() ?: 1000.0
                                )
                            )
                            showAddCategoryDialog = false
                            newCatName = ""
                            newCatMinBudget = ""
                            newCatMaxBudget = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange)
                ) {
                    Text("সংরক্ষণ")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCategoryDialog = false }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = SomadhanBg,
                drawerContentColor = SomadhanTextPrimary,
                modifier = Modifier.width(300.dp)
            ) {
                // Header section: "সমাধান" ব্র্যান্ড নাম + "অ্যাডমিন কন্ট্রোল প্যানেল" সাবটাইটেল
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(SomadhanOrange, Color(0xFFE65100))
                            )
                        )
                        .padding(horizontal = 20.dp, vertical = 24.dp)
                ) {
                    Column {
                        Text(
                            text = "সমাধান",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "অ্যাডমিন কন্ট্রোল প্যানেল",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Divider(color = SomadhanDivider, thickness = 1.dp)

                Spacer(modifier = Modifier.height(8.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    drawerItems.forEach { item ->
                        val isSelected = selectedTabIndex == item.index
                        NavigationDrawerItem(
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = if (isSelected) SomadhanOrange else SomadhanTextSecondary
                                )
                            },
                            label = {
                                Text(
                                    text = item.title,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 14.sp
                                )
                            },
                            selected = isSelected,
                            onClick = {
                                selectedTabIndex = item.index
                                coroutineScope.launch {
                                    drawerState.close()
                                }
                            },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = SomadhanOrange.copy(alpha = 0.12f),
                                unselectedContainerColor = Color.Transparent,
                                selectedTextColor = SomadhanOrange,
                                unselectedTextColor = SomadhanTextSecondary,
                                selectedIconColor = SomadhanOrange,
                                unselectedIconColor = SomadhanTextSecondary
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        )
                    }
                }

                Divider(color = SomadhanDivider, thickness = 1.dp)

                NavigationDrawerItem(
                    icon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "মূল অ্যাপে ফিরুন",
                            tint = SomadhanTextSecondary
                        )
                    },
                    label = {
                        Text(
                            text = "মূল অ্যাপে ফিরুন",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp
                        )
                    },
                    selected = false,
                    onClick = {
                        coroutineScope.launch {
                            drawerState.close()
                        }
                        onNavigateBack()
                    },
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedContainerColor = Color.Transparent,
                        unselectedTextColor = SomadhanTextSecondary,
                        unselectedIconColor = SomadhanTextSecondary
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                Column {
                    TopAppBar(
                        title = {
                            Text(
                                text = "অ্যাডমিন কন্ট্রোল প্যানেল",
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                color = SomadhanTextPrimary
                            )
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = {
                                    coroutineScope.launch {
                                        drawerState.open()
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "মেনু খুলুন",
                                    tint = SomadhanTextPrimary
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { viewModel.triggerCloudSync() },
                                enabled = !isRefreshing
                            ) {
                                if (isRefreshing) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), color = SomadhanOrange, strokeWidth = 2.dp)
                                } else {
                                    Icon(Icons.Default.Sync, contentDescription = "সিঙ্ক করুন", tint = SomadhanOrange)
                                }
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = SomadhanBg),
                        modifier = Modifier.border(1.dp, SomadhanDivider)
                    )
                    RealtimeLocationBar(
                        locationAddress = liveLocation.address,
                        onRefresh = { viewModel.refreshLiveLocation() }
                    )
                }
            },
            containerColor = SomadhanBg
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(SomadhanBg)
            ) {
                when (selectedTabIndex) {
                    0 -> AdminStatsView(
                        metrics = adminMetrics,
                        heldEscrows = allHeldEscrows,
                        additionalCharges = allAdditionalCharges,
                        isRefreshing = isRefreshing,
                        onSyncClick = { viewModel.triggerCloudSync() }
                    )
                    1 -> AdminKycView(
                        users = allUsers,
                        onApproveKyc = { userId -> viewModel.adminApproveKyc(userId) },
                        onRejectKyc = { userId, reason -> viewModel.adminRejectKyc(userId, reason) }
                    )
                    2 -> AdminWithdrawalsView(allWithdrawals, onUpdateStatus = { w, s -> viewModel.adminUpdateWithdrawalStatus(w, s) })
                    3 -> AdminManualNotificationView(
                        allUsers = allUsers,
                        allNotifications = allAdminNotifications,
                        onSendNotification = { role, title, message, type, onSuccess, onError ->
                            viewModel.adminSendManualNotification(role, title, message, type, onSuccess, onError)
                        }
                    )
                    4 -> AdminUsersView(
                        users = allUsers,
                        viewModel = viewModel,
                        onDeleteUser = { viewModel.adminDeleteUser(it) },
                        onNavigateToReputation = { userId ->
                            onNavigate(Screen.ReputationDetail.createRoute(userId))
                        }
                    )
                    5 -> AdminProblemsView(
                        problems = allProblems,
                        allUsers = allUsers,
                        viewModel = viewModel,
                        onDeleteProblem = { viewModel.adminDeleteProblem(it) }
                    )
                    6 -> AdminCategoriesView(allCategories, onAddClick = { showAddCategoryDialog = true }, onDeleteCategory = { viewModel.adminDeleteCategory(it) })
                    7 -> AdminEscrowView(
                        heldEscrows = allHeldEscrows,
                        viewModel = viewModel
                    )
                    8 -> AdminSettingsView(
                        viewModel = viewModel,
                        onLogout = onLogout
                    )
                }
            }
        }
    }
}

@Composable
fun AdminStatsView(
    metrics: FirestoreAdminMetrics,
    heldEscrows: List<EscrowEntity> = emptyList(),
    additionalCharges: List<AdditionalChargeEntity> = emptyList(),
    isRefreshing: Boolean,
    onSyncClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // --- 1. Real-time Firestore Sync Status Card ---
        Card(
            colors = CardDefaults.cardColors(containerColor = if (metrics.isConnected) Color(0xFF0F2418) else Color(0xFF261D15)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = if (metrics.isConnected) SomadhanSuccess.copy(alpha = 0.4f) else SomadhanOrange.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .alpha(if (metrics.isConnected) pulseAlpha else 1f)
                            .background(
                                color = if (metrics.isConnected) SomadhanSuccess else SomadhanOrange,
                                shape = CircleShape
                            )
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "সিঙ্ক স্ট্যাটাস: ",
                                fontSize = 12.sp,
                                color = SomadhanTextSecondary
                            )
                            Text(
                                text = if (metrics.isConnected) "লাইভ সংযুক্ত (Firestore Live)" else "লোকাল সিঙ্ক মোড",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (metrics.isConnected) SomadhanSuccess else SomadhanOrange
                            )
                        }
                        Text(
                            text = metrics.syncStatusMessage,
                            fontSize = 11.sp,
                            color = SomadhanTextHint
                        )
                    }
                }

                OutlinedButton(
                    onClick = onSyncClick,
                    enabled = !isRefreshing,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    if (isRefreshing) {
                        CircularProgressIndicator(modifier = Modifier.size(12.dp), color = SomadhanOrange, strokeWidth = 1.5.dp)
                    } else {
                        Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(12.dp))
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("সিঙ্ক", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "রিয়েল-টাইম মেট্রিক্স (Firestore Live)",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = SomadhanTextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))

        // --- Row 1: Total Bids & Platform Revenue ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "মোট বিড (Total Bids)",
                value = DistanceUtil.toBengaliDigits(metrics.totalBids.toString()),
                subtitle = "${DistanceUtil.toBengaliDigits(metrics.acceptedBids.toString())} গৃহীত | ${DistanceUtil.toBengaliDigits(metrics.pendingBids.toString())} অপেক্ষমাণ",
                icon = Icons.Default.Gavel,
                iconColor = SomadhanOrange,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "প্ল্যাটফর্ম রাজস্ব (Revenue)",
                value = Formatters.formatTaka(metrics.platformRevenue),
                subtitle = "১০% ফি (মোট ৳ ${DistanceUtil.toBengaliDigits(metrics.totalTransactionVolume.toInt().toString())})",
                icon = Icons.Default.MonetizationOn,
                iconColor = SomadhanSuccess,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Escrow & Additional Charge Metrics Card ---
        val totalHeldEscrowAmount = heldEscrows.sumOf { it.baseAmount + it.extraAmount }
        val acceptedCharges = additionalCharges.filter { it.status == "ACCEPTED" }
        val acceptedChargesAmount = acceptedCharges.sumOf { it.amount }
        val rejectedChargesCount = additionalCharges.count { it.status == "REJECTED" }
        val pendingChargesCount = additionalCharges.count { it.status == "PENDING" }

        Card(
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SomadhanOrange.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = null,
                            tint = SomadhanOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Escrow ও অতিরিক্ত চার্জের মেট্রিক্স",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )
                    }
                    StatusBadge(status = "HELD")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Escrow Held summary box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(SomadhanBg)
                            .border(0.5.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Text(
                                text = "মোট Escrow-এ HELD",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "৳ ${DistanceUtil.toBengaliDigits(totalHeldEscrowAmount.toInt().toString())}",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanSuccess
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${DistanceUtil.toBengaliDigits(heldEscrows.size.toString())}টি চলমান কাজে সুরক্ষিত",
                                fontSize = 10.sp,
                                color = SomadhanTextHint
                            )
                        }
                    }

                    // Additional Charges summary box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(SomadhanBg)
                            .border(0.5.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Text(
                                text = "অতিরিক্ত চার্জ আবেদন",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "মোট ${DistanceUtil.toBengaliDigits(additionalCharges.size.toString())}টি",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanOrange
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "গৃহীত: ${DistanceUtil.toBengaliDigits(acceptedCharges.size.toString())}টি (৳ ${DistanceUtil.toBengaliDigits(acceptedChargesAmount.toInt().toString())}) | প্রত্যাখ্যাত: ${DistanceUtil.toBengaliDigits(rejectedChargesCount.toString())}টি",
                                fontSize = 10.sp,
                                color = SomadhanTextHint,
                                lineHeight = 13.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Row 2: Total Problems & Total Users ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "মোট সমস্যা পোস্ট",
                value = DistanceUtil.toBengaliDigits(metrics.totalProblems.toString()),
                subtitle = "${DistanceUtil.toBengaliDigits(metrics.completedProblems.toString())} সম্পন্ন | ${DistanceUtil.toBengaliDigits(metrics.openProblems.toString())} উন্মুক্ত",
                icon = Icons.Default.PostAdd,
                iconColor = SomadhanInfo,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "মোট ইউজার ও সলভার",
                value = DistanceUtil.toBengaliDigits(metrics.totalUsers.toString()),
                subtitle = "${DistanceUtil.toBengaliDigits(metrics.totalSolvers.toString())} সলভার | ${DistanceUtil.toBengaliDigits(metrics.totalClients.toString())} ক্লায়েন্ট",
                icon = Icons.Default.People,
                iconColor = SomadhanOrange,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Row 3: Pending Withdrawals & Completed Payouts ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatCard(
                title = "পেন্ডিং উইথড্রয়াল",
                value = DistanceUtil.toBengaliDigits(metrics.pendingWithdrawals.toString()),
                subtitle = "অনুমোদন অপেক্ষমাণ",
                icon = Icons.Default.AccountBalanceWallet,
                iconColor = SomadhanError,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "পরিশোধিত পে-আউট",
                value = Formatters.formatTaka(metrics.completedWithdrawals),
                subtitle = "সলভারদের পরিশোধ",
                icon = Icons.Default.CheckCircle,
                iconColor = SomadhanSuccess,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "ডায়নামিক অ্যানালিটিক্স ও চার্ট",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = SomadhanTextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))

        // --- Dynamic Chart 1: Category Problem & Bid Distribution Bar Chart ---
        Card(
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.BarChart, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "ক্যাটাগরি অনুযায়ী সমস্যা ও বিড ডিস্ট্রিবিউশন",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Chart Legend
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(10.dp).background(SomadhanOrange, RoundedCornerShape(2.dp)))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("পোস্টকৃত সমস্যা", fontSize = 11.sp, color = SomadhanTextSecondary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(10.dp).background(SomadhanSuccess, RoundedCornerShape(2.dp)))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("মোট বিড", fontSize = 11.sp, color = SomadhanTextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                val categories = if (metrics.categoryProblemCounts.isNotEmpty()) {
                    metrics.categoryProblemCounts.keys.toList()
                } else {
                    listOf("হোম অ্যাপ্লায়েন্স", "ইলেকট্রনিক্স", "প্লাম্বিং", "এয়ার কন্ডিশনার", "আইটি সাপোর্ট")
                }

                val maxVal = maxOf(
                    1,
                    metrics.categoryProblemCounts.values.maxOrNull() ?: 1,
                    metrics.categoryBidCounts.values.maxOrNull() ?: 1
                )

                categories.forEach { categoryName ->
                    val probCount = metrics.categoryProblemCounts[categoryName] ?: 0
                    val bidCount = metrics.categoryBidCounts[categoryName] ?: 0
                    val probProgress = (probCount.toFloat() / maxVal.toFloat()).coerceIn(0.05f, 1f)
                    val bidProgress = (bidCount.toFloat() / maxVal.toFloat()).coerceIn(0.05f, 1f)

                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(categoryName, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = SomadhanTextPrimary)
                            Text(
                                "${DistanceUtil.toBengaliDigits(probCount.toString())} পোস্ট • ${DistanceUtil.toBengaliDigits(bidCount.toString())} বিড",
                                fontSize = 11.sp,
                                color = SomadhanTextHint
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        // Problem Bar
                        LinearProgressIndicator(
                            progress = { if (probCount == 0) 0f else probProgress },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                            color = SomadhanOrange,
                            trackColor = SomadhanOrange.copy(alpha = 0.15f)
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        // Bid Bar
                        LinearProgressIndicator(
                            progress = { if (bidCount == 0) 0f else bidProgress },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                            color = SomadhanSuccess,
                            trackColor = SomadhanSuccess.copy(alpha = 0.15f)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Dynamic Chart 2: Problem Lifecycle Status Breakdown ---
        Card(
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PieChart, contentDescription = null, tint = SomadhanInfo, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "সমস্যা সমাধান লাইফসাইকেল অনুপাত",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                val total = maxOf(1, metrics.totalProblems)
                val openPercent = (metrics.openProblems * 100) / total
                val inProgressPercent = (metrics.inProgressProblems * 100) / total
                val completedPercent = (metrics.completedProblems * 100) / total

                // Segmented Proportional Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(SomadhanDivider)
                ) {
                    if (openPercent > 0) {
                        Box(
                            modifier = Modifier
                                .weight(openPercent.toFloat().coerceAtLeast(1f))
                                .fillMaxSize()
                                .background(SomadhanInfo)
                        )
                    }
                    if (inProgressPercent > 0) {
                        Box(
                            modifier = Modifier
                                .weight(inProgressPercent.toFloat().coerceAtLeast(1f))
                                .fillMaxSize()
                                .background(SomadhanOrange)
                        )
                    }
                    if (completedPercent > 0) {
                        Box(
                            modifier = Modifier
                                .weight(completedPercent.toFloat().coerceAtLeast(1f))
                                .fillMaxSize()
                                .background(SomadhanSuccess)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatusLegendItem(
                        label = "উন্মুক্ত (Open)",
                        count = metrics.openProblems,
                        percent = openPercent,
                        color = SomadhanInfo
                    )
                    StatusLegendItem(
                        label = "চলমান (In Progress)",
                        count = metrics.inProgressProblems,
                        percent = inProgressPercent,
                        color = SomadhanOrange
                    )
                    StatusLegendItem(
                        label = "সম্পন্ন (Completed)",
                        count = metrics.completedProblems,
                        percent = completedPercent,
                        color = SomadhanSuccess
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Dynamic Chart 3: Financial Revenue & Volume Breakdown ---
        Card(
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.TrendingUp, contentDescription = null, tint = SomadhanSuccess, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "আর্থিক প্রবাহ ও প্ল্যাটফর্ম রাজস্ব বিশ্লেষণ",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                val grossVolume = metrics.totalTransactionVolume
                val platformRevenue = metrics.platformRevenue
                val solverNet = grossVolume - platformRevenue

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("মোট সম্পন্ন চুক্তি", fontSize = 11.sp, color = SomadhanTextSecondary)
                        Text(Formatters.formatTaka(grossVolume), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("প্ল্যাটফর্ম আয় (১০%)", fontSize = 11.sp, color = SomadhanTextSecondary)
                        Text(Formatters.formatTaka(platformRevenue), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SomadhanSuccess)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("সলভার পে-আউট (৯০%)", fontSize = 11.sp, color = SomadhanTextSecondary)
                        Text(Formatters.formatTaka(solverNet), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SomadhanOrange)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { 0.10f },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = SomadhanSuccess,
                    trackColor = SomadhanOrange
                )

                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🟩 প্ল্যাটফর্ম কমিশন ১০%", fontSize = 10.sp, color = SomadhanSuccess)
                    Text("🟧 সলভারদের নেট আয় ৯০%", fontSize = 10.sp, color = SomadhanOrange)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- Dynamic Chart 4: User Demographics Ratio Visual ---
        Card(
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Engineering, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "ব্যবহারকারী ডেমোগ্রাফিক্স অনুপাত",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                val totalUsers = maxOf(1, metrics.totalUsers)
                val solverPercent = (metrics.totalSolvers * 100) / totalUsers
                val clientPercent = (metrics.totalClients * 100) / totalUsers

                LinearProgressIndicator(
                    progress = { (metrics.totalSolvers.toFloat() / totalUsers.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                    color = SomadhanOrange,
                    trackColor = SomadhanInfo
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(8.dp).background(SomadhanOrange, CircleShape))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("দক্ষ সমাধানকারী: ${DistanceUtil.toBengaliDigits(metrics.totalSolvers.toString())} জন ($solverPercent%)", fontSize = 11.sp, color = SomadhanTextPrimary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(8.dp).background(SomadhanInfo, CircleShape))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("সাধারণ ক্লায়েন্ট: ${DistanceUtil.toBengaliDigits(metrics.totalClients.toString())} জন ($clientPercent%)", fontSize = 11.sp, color = SomadhanTextPrimary)
                    }
                }
            }
        }
    }
}

@Composable
fun StatusLegendItem(
    label: String,
    count: Int,
    percent: Int,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
            Spacer(modifier = Modifier.width(4.dp))
            Text(label, fontSize = 11.sp, color = SomadhanTextSecondary)
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            "${DistanceUtil.toBengaliDigits(count.toString())}টি (${DistanceUtil.toBengaliDigits(percent.toString())}%)",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = SomadhanTextPrimary
        )
    }
}


@Composable
fun AdminWithdrawalsView(
    withdrawals: List<com.example.data.entity.WithdrawalEntity>,
    onUpdateStatus: (com.example.data.entity.WithdrawalEntity, String) -> Unit
) {
    if (withdrawals.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
            Text("কোনো উইথড্রয়াল রিকোয়েস্ট নেই।", fontSize = 13.sp, color = SomadhanTextHint)
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            items(withdrawals, key = { it.id }) { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(item.solverName, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                                Text("পরিমাণ: ৳ ${DistanceUtil.toBengaliDigits(item.amount.toInt().toString())}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SomadhanOrange)
                            }
                            StatusBadge(status = item.status)
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("মাধ্যম: ${item.method} (${item.accountNumber})", fontSize = 12.sp, color = SomadhanTextSecondary)
                        if (item.bankName != null) {
                            Text("ব্যাংক: ${item.bankName}, শাখা: ${item.branchName ?: ""}, নাম: ${item.accountHolderName ?: ""}", fontSize = 11.sp, color = SomadhanTextHint)
                        }

                        if (item.status == "PENDING") {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { onUpdateStatus(item, "COMPLETED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("অনুমোদন (Approve)", fontSize = 11.sp)
                                }

                                Button(
                                    onClick = { onUpdateStatus(item, "REJECTED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("বাতিল (Reject)", fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminUsersView(
    users: List<com.example.data.entity.UserEntity>,
    viewModel: SomadhanViewModel,
    onDeleteUser: (String) -> Unit,
    onNavigateToReputation: (String) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var sortByLowestReputation by remember { mutableStateOf(false) }
    var selectedRoleFilter by remember { mutableStateOf("ALL") }
    var selectedUserForReputation by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }

    // Dialog & Menu states
    var expandedMenuUserId by remember { mutableStateOf<String?>(null) }
    var userForBanToggle by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForRestrictToggle by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForBalanceAdjust by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForRoleChange by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForReputationAdjust by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForPasswordReset by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }
    var userForDeleteConfirm by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }

    // Balance form inputs
    var balanceAmountInput by remember { mutableStateOf("") }
    var isBalanceAddition by remember { mutableStateOf(true) }
    var balanceReasonInput by remember { mutableStateOf("") }

    // Role form inputs
    var selectedNewRole by remember { mutableStateOf("USER") }

    // Reputation form inputs
    var repScoreChangeInput by remember { mutableStateOf("") }
    var isRepAddition by remember { mutableStateOf(true) }
    var repNoteInput by remember { mutableStateOf("") }

    // Password reset input
    var newPasswordInput by remember { mutableStateOf("") }

    val filteredAndSortedUsers = remember(users, sortByLowestReputation, selectedRoleFilter, searchQuery) {
        val query = searchQuery.trim().lowercase()
        val filtered = users.filter { user ->
            val matchesRole = when (selectedRoleFilter) {
                "USER" -> user.role.equals("USER", ignoreCase = true)
                "SOLVER" -> user.role.equals("SOLVER", ignoreCase = true)
                else -> true
            }
            val matchesQuery = query.isEmpty() ||
                user.name.lowercase().contains(query) ||
                user.phone.lowercase().contains(query) ||
                user.email.lowercase().contains(query) ||
                user.displayUid.lowercase().contains(query) ||
                user.id.lowercase().contains(query)

            matchesRole && matchesQuery
        }
        if (sortByLowestReputation) {
            filtered.sortedBy { it.reputationScore }
        } else {
            filtered.sortedByDescending { it.createdAt }
        }
    }

    // 1. Ban Toggle Confirmation Dialog
    if (userForBanToggle != null) {
        val target = userForBanToggle!!
        val isCurrentlyBanned = target.isBanned
        AlertDialog(
            onDismissRequest = { userForBanToggle = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isCurrentlyBanned) Icons.Default.CheckCircle else Icons.Default.Block,
                        contentDescription = null,
                        tint = if (isCurrentlyBanned) SomadhanSuccess else SomadhanError
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isCurrentlyBanned) "ব্যান প্রত্যাহার করুন" else "ব্যবহারকারীকে ব্যান করুন",
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }
            },
            text = {
                Text(
                    text = if (isCurrentlyBanned)
                        "আপনি কি নিশ্চিত যে '${target.name}'-এর ওপর থেকে ব্যান নিষেধাজ্ঞা প্রত্যাহার করতে চান? ব্যবহারকারী পুনরায় স্বাভাবিকভাবে অ্যাপ ব্যবহার করতে পারবেন।"
                    else
                        "আপনি কি নিশ্চিত যে '${target.name}'-কে ব্যান করতে চান? ব্যান করা অবস্থায় ব্যবহারকারী কোনো সমাধান পোস্ট বা বিড করতে পারবেন না।",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminSetBanned(target.id, !isCurrentlyBanned)
                        userForBanToggle = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCurrentlyBanned) SomadhanSuccess else SomadhanError
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(if (isCurrentlyBanned) "আনব্যান করুন" else "হ্যাঁ, ব্যান করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForBanToggle = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 2. Restrict Toggle Confirmation Dialog
    if (userForRestrictToggle != null) {
        val target = userForRestrictToggle!!
        val isCurrentlyRestricted = target.isRestricted
        AlertDialog(
            onDismissRequest = { userForRestrictToggle = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isCurrentlyRestricted) Icons.Default.Check else Icons.Default.Warning,
                        contentDescription = null,
                        tint = if (isCurrentlyRestricted) SomadhanSuccess else SomadhanOrange
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isCurrentlyRestricted) "সীমাবদ্ধতা প্রত্যাহার করুন" else "অ্যাকাউন্ট রেস্ট্রিক্ট করুন",
                        fontWeight = FontWeight.Bold,
                        color = SomadhanTextPrimary
                    )
                }
            },
            text = {
                Text(
                    text = if (isCurrentlyRestricted)
                        "আপনি কি নিশ্চিত যে '${target.name}'-এর অ্যাকাউন্টের সীমাবদ্ধতা (Restriction) প্রত্যাহার করতে চান?"
                    else
                        "আপনি কি নিশ্চিত যে '${target.name}'-এর অ্যাকাউন্ট রেস্ট্রিক্ট করতে চান? এর ফলে ব্যবহারকারীর কিছু কার্যকলাপ সীমিত করা হবে।",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminSetRestricted(target.id, !isCurrentlyRestricted)
                        userForRestrictToggle = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(if (isCurrentlyRestricted) "সীমাবদ্ধতা তুলুন" else "হ্যাঁ, রেস্ট্রিক্ট করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForRestrictToggle = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 3. Balance Adjustment Dialog
    if (userForBalanceAdjust != null) {
        val target = userForBalanceAdjust!!
        AlertDialog(
            onDismissRequest = { userForBalanceAdjust = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ব্যালেন্স সমন্বয় - ${target.name}", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary, fontSize = 16.sp)
                }
            },
            text = {
                Column {
                    Text(
                        text = "বর্তমান ব্যালেন্স: ৳ ${target.balance.toInt()}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanOrange
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { isBalanceAddition = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isBalanceAddition) SomadhanSuccess else SomadhanCardBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, if (isBalanceAddition) SomadhanSuccess else SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "+ যোগ করুন",
                                color = if (isBalanceAddition) Color.White else SomadhanTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = { isBalanceAddition = false },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (!isBalanceAddition) SomadhanError else SomadhanCardBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, if (!isBalanceAddition) SomadhanError else SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "- কর্তন করুন",
                                color = if (!isBalanceAddition) Color.White else SomadhanTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = balanceAmountInput,
                        onValueChange = { balanceAmountInput = it },
                        label = { Text("টাকার পরিমাণ (৳)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = balanceReasonInput,
                        onValueChange = { balanceReasonInput = it },
                        label = { Text("কারণ (যেমন: রিফান্ড, বোনাস, জরিমানা)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val amount = balanceAmountInput.trim().toDoubleOrNull()
                        if (amount != null && amount > 0) {
                            val reason = balanceReasonInput.trim().ifBlank { if (isBalanceAddition) "অ্যাডমিন কর্তৃক ব্যালেন্স ক্রেডিট" else "অ্যাডমিন কর্তৃক ব্যালেন্স ডেবিট" }
                            viewModel.adminAdjustBalance(target.id, amount, isBalanceAddition, reason)
                            userForBalanceAdjust = null
                        } else {
                            viewModel.showToast("অনুগ্রহ করে সঠিক টাকার পরিমাণ প্রদান করুন")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("সংরক্ষণ করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForBalanceAdjust = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 4. Role Change Dialog
    if (userForRoleChange != null) {
        val target = userForRoleChange!!
        val roles = listOf(
            Triple("USER", "গ্রাহক (Customer / Problem Poster)", "সমস্যা পোস্ট ও সমাধান গ্রহণ করতে পারেন"),
            Triple("SOLVER", "সমাধানকারী (Solver / Service Provider)", "সমস্যা সমাধান ও বিড পেশ করতে পারেন"),
            Triple("ADMIN", "অ্যাডমিন (System Administrator)", "সম্পূর্ণ অ্যাডমিন কন্ট্রোল ও ম্যানেজমেন্ট সুবিধা")
        )
        AlertDialog(
            onDismissRequest = { userForRoleChange = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = SomadhanInfo)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("রোল পরিবর্তন - ${target.name}", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary, fontSize = 16.sp)
                }
            },
            text = {
                Column {
                    Text(
                        text = "ব্যবহারকারীর নতুন ভূমিকা নির্বাচন করুন:",
                        fontSize = 12.sp,
                        color = SomadhanTextSecondary,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    roles.forEach { (roleKey, roleTitle, roleDesc) ->
                        val isSelected = selectedNewRole == roleKey
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) SomadhanOrangeLight else SomadhanCardBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .border(
                                    1.dp,
                                    if (isSelected) SomadhanOrange else SomadhanDivider,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedNewRole = roleKey }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { selectedNewRole = roleKey },
                                    colors = RadioButtonDefaults.colors(selectedColor = SomadhanOrange)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Column {
                                    Text(
                                        text = roleTitle,
                                        fontSize = 13.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) SomadhanOrange else SomadhanTextPrimary
                                    )
                                    Text(text = roleDesc, fontSize = 11.sp, color = SomadhanTextSecondary)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminChangeRole(target.id, selectedNewRole)
                        userForRoleChange = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("পরিবর্তন নিশ্চিত করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForRoleChange = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 5. Reputation Adjustment Dialog
    if (userForReputationAdjust != null) {
        val target = userForReputationAdjust!!
        AlertDialog(
            onDismissRequest = { userForReputationAdjust = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.TrendingUp, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("রেপুটেশন সমন্বয় - ${target.name}", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary, fontSize = 16.sp)
                }
            },
            text = {
                Column {
                    Text(
                        text = "বর্তমান রেপুটেশন স্কোর: ${target.reputationScore.toInt()} / ১০০",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanOrange
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { isRepAddition = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isRepAddition) SomadhanSuccess else SomadhanCardBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, if (isRepAddition) SomadhanSuccess else SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "+ স্কোর বৃদ্ধি",
                                color = if (isRepAddition) Color.White else SomadhanTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = { isRepAddition = false },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (!isRepAddition) SomadhanError else SomadhanCardBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, if (!isRepAddition) SomadhanError else SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "- স্কোর হ্রাস",
                                color = if (!isRepAddition) Color.White else SomadhanTextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = repScoreChangeInput,
                        onValueChange = { repScoreChangeInput = it },
                        label = { Text("স্কোর পরিবর্তনের পরিমাণ (যেমন: ৫, ১০)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = repNoteInput,
                        onValueChange = { repNoteInput = it },
                        label = { Text("পরিবর্তনের বিবরণ / নোট") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val score = repScoreChangeInput.trim().toDoubleOrNull()
                        if (score != null && score > 0) {
                            val change = if (isRepAddition) score else -score
                            val note = repNoteInput.trim().ifBlank { "অ্যাডমিন কর্তৃক রেপুটেশন সমন্বয়" }
                            viewModel.adminAdjustReputation(target.id, change, note)
                            userForReputationAdjust = null
                        } else {
                            viewModel.showToast("অনুগ্রহ করে সঠিক স্কোর মান প্রদান করুন")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("সংরক্ষণ করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForReputationAdjust = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 6. Password Reset Dialog
    if (userForPasswordReset != null) {
        val target = userForPasswordReset!!
        AlertDialog(
            onDismissRequest = { userForPasswordReset = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("পাসওয়ার্ড রিসেট - ${target.name}", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary, fontSize = 16.sp)
                }
            },
            text = {
                Column {
                    Text(
                        text = "এই ব্যবহারকারীর জন্য একটি নতুন পাসওয়ার্ড সেট করুন। ইউজার পরবর্তীতে এই পাসওয়ার্ড দিয়ে লগইন করতে পারবেন।",
                        fontSize = 12.sp,
                        color = SomadhanTextSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = newPasswordInput,
                        onValueChange = { newPasswordInput = it },
                        label = { Text("নতুন পাসওয়ার্ড (কমপক্ষে ৮ অক্ষর)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val plainPass = newPasswordInput.trim()
                        if (plainPass.length >= 8) {
                            viewModel.adminResetUserPassword(target.id, plainPass)
                            userForPasswordReset = null
                        } else {
                            viewModel.showToast("পাসওয়ার্ড কমপক্ষে ৮ অক্ষরের হতে হবে")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("রিসেট সম্পন্ন করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForPasswordReset = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // 7. Delete User Confirmation Dialog
    if (userForDeleteConfirm != null) {
        val target = userForDeleteConfirm!!
        AlertDialog(
            onDismissRequest = { userForDeleteConfirm = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = SomadhanError)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ব্যবহারকারী মুছে ফেলুন", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                }
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে '${target.name}' ব্যবহারকারীর অ্যাকাউন্টটি স্থায়ীভাবে মুছে ফেলতে চান? এই ক্রিয়াটি আর পূর্বাবস্থায় ফিরিয়ে আনা যাবে না।",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteUser(target.id)
                        userForDeleteConfirm = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("মুছে ফেলুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { userForDeleteConfirm = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    if (selectedUserForReputation != null) {
        val targetUser = selectedUserForReputation!!
        val reputationEvents by viewModel.getRecentReputationEvents(targetUser.id, limit = 20)
            .collectAsStateWithLifecycle(initialValue = emptyList())
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        ModalBottomSheet(
            onDismissRequest = { selectedUserForReputation = null },
            sheetState = sheetState,
            containerColor = SomadhanBg
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = targetUser.name,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanTextPrimary
                            )
                            RoleBadge(role = targetUser.role)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "রেপুটেশন হিস্ট্রি (সাম্প্রতিক ২০টি)",
                            fontSize = 12.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                    ReputationBadge(score = targetUser.reputationScore)
                }

                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = SomadhanDivider, thickness = 0.5.dp)
                Spacer(modifier = Modifier.height(10.dp))

                if (reputationEvents.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "কোনো রেপুটেশন ইভেন্ট হিস্ট্রি পাওয়া যায়নি।",
                            fontSize = 13.sp,
                            color = SomadhanTextHint
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 420.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(reputationEvents, key = { it.id }) { event ->
                            val isPositive = event.scoreChange >= 0
                            Card(
                                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        1.dp,
                                        if (isPositive) SomadhanSuccess.copy(alpha = 0.3f) else SomadhanError.copy(alpha = 0.3f),
                                        RoundedCornerShape(8.dp)
                                    )
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = when (event.eventType) {
                                                "KYC_APPROVED" -> "KYC অনুমোদন"
                                                "PROBLEM_COMPLETED" -> "কাজ সম্পন্ন"
                                                "RATING_5_STAR" -> "৫ স্টার রেটিং"
                                                "RATING_LOW" -> "কম রেটিং"
                                                "EXTRA_CHARGE_ACCEPTED" -> "অতিরিক্ত চার্জ গৃহীত"
                                                "EXTRA_CHARGE_REJECTED" -> "অতিরিক্ত চার্জ প্রত্যাখ্যাত"
                                                "ADMIN_ADJUSTMENT" -> "অ্যাডমিন অ্যাডজাস্টমেন্ট"
                                                else -> event.eventType
                                            },
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SomadhanTextPrimary
                                        )

                                        Text(
                                            text = if (event.scoreChange > 0) "+${event.scoreChange}" else "${event.scoreChange}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isPositive) SomadhanSuccess else SomadhanError
                                        )
                                    }

                                    if (event.note.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = event.note,
                                            fontSize = 11.sp,
                                            color = SomadhanTextSecondary
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${Formatters.formatDateBengali(event.createdAt)} (${Formatters.formatTimeAgo(event.createdAt)})",
                                            fontSize = 10.sp,
                                            color = SomadhanTextHint
                                        )
                                        Text(
                                            text = "পরিবর্তন পরবর্তী স্কোর: ${DistanceUtil.toBengaliDigits(event.scoreAfter.toInt().toString())}",
                                            fontSize = 10.sp,
                                            color = SomadhanTextSecondary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = {
                        val uid = targetUser.id
                        selectedUserForReputation = null
                        onNavigateToReputation(uid)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanOrange),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanOrange)
                ) {
                    Icon(
                        imageVector = Icons.Default.TrendingUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = SomadhanOrange
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "সম্পূর্ণ রেপুটেশন বিস্তারিত পেজ দেখুন ↗",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanOrange
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .border(1.dp, SomadhanDivider, RoundedCornerShape(10.dp))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ব্যবহারকারী তালিকা (${DistanceUtil.toBengaliDigits(filteredAndSortedUsers.size.toString())} জন)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SomadhanTextPrimary
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (sortByLowestReputation) SomadhanOrangeLight else SomadhanCardBg)
                                .border(1.dp, if (sortByLowestReputation) SomadhanOrange else SomadhanDivider, RoundedCornerShape(8.dp))
                                .clickable { sortByLowestReputation = !sortByLowestReputation }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Sort,
                                    contentDescription = null,
                                    tint = if (sortByLowestReputation) SomadhanOrange else SomadhanTextSecondary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (sortByLowestReputation) "কম রেপুটেশন আগে ✓" else "সবচেয়ে কম রেপুটেশন আগে",
                                    fontSize = 11.sp,
                                    fontWeight = if (sortByLowestReputation) FontWeight.Bold else FontWeight.Normal,
                                    color = if (sortByLowestReputation) SomadhanOrange else SomadhanTextPrimary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("UID, নাম, ফোন বা ইমেইল দিয়ে সার্চ করুন...", fontSize = 12.sp, color = SomadhanTextHint) },
                        leadingIcon = {
                            Icon(Icons.Default.Search, contentDescription = null, tint = SomadhanTextSecondary, modifier = Modifier.size(18.dp))
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }, modifier = Modifier.size(24.dp)) {
                                    Icon(Icons.Default.Close, contentDescription = "মুছুন", tint = SomadhanTextSecondary, modifier = Modifier.size(16.dp))
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanDivider,
                            focusedContainerColor = SomadhanCardBg,
                            unfocusedContainerColor = SomadhanCardBg
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("ALL" to "সকল", "USER" to "গ্রাহক", "SOLVER" to "সমাধানকারী").forEach { (roleKey, roleLabel) ->
                            val isSelected = selectedRoleFilter == roleKey
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isSelected) SomadhanOrange else SomadhanCardBg)
                                    .border(1.dp, if (isSelected) SomadhanOrange else SomadhanDivider, RoundedCornerShape(16.dp))
                                    .clickable { selectedRoleFilter = roleKey }
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = roleLabel,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) Color.White else SomadhanTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        if (filteredAndSortedUsers.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("কোনো ইউজার পাওয়া যায়নি", fontSize = 13.sp, color = SomadhanTextHint)
                }
            }
        } else {
            items(filteredAndSortedUsers, key = { it.id }) { user ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .border(1.dp, SomadhanDivider, RoundedCornerShape(10.dp))
                        .clickable { selectedUserForReputation = user }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(user.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                                RoleBadge(role = user.role)

                                if (user.isBanned) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(SomadhanErrorLight)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "ব্যানড",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SomadhanError
                                        )
                                    }
                                }

                                if (user.isRestricted) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color(0xFFFEF3C7))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "রেস্ট্রিক্টেড",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFD97706)
                                        )
                                    }
                                }

                                if (user.isVerifiedBadge) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = "ভেরিফাইড ব্যবহারকারী",
                                        tint = SomadhanInfo,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }

                                Box(
                                    modifier = Modifier.clickable {
                                        onNavigateToReputation(user.id)
                                    }
                                ) {
                                    ReputationBadge(score = user.reputationScore)
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            val displayUidText = if (user.displayUid.isNotBlank()) user.displayUid else user.id
                            Text("UID: $displayUidText | ফোন: ${user.phone}", fontSize = 11.sp, color = SomadhanOrange, fontWeight = FontWeight.SemiBold)
                            Text("ইমেইল: ${user.email} | ঠিকানা: ${user.address}", fontSize = 11.sp, color = SomadhanTextSecondary)
                            Text("ব্যালেন্স: ৳ ${user.balance.toInt()}", fontSize = 11.sp, color = SomadhanTextHint)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("রেপুটেশন হিস্ট্রি দেখতে ট্যাপ করুন ℹ️", fontSize = 10.sp, color = SomadhanInfo)
                                Text(
                                    text = "• বিস্তারিত পেজ ↗",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SomadhanOrange,
                                    modifier = Modifier.clickable { onNavigateToReputation(user.id) }
                                )
                            }
                        }

                        // More Actions Dropdown Menu
                        Box {
                            IconButton(onClick = { expandedMenuUserId = user.id }) {
                                Icon(Icons.Default.MoreVert, contentDescription = "অ্যাকশন অপশন", tint = SomadhanTextSecondary)
                            }

                            DropdownMenu(
                                expanded = expandedMenuUserId == user.id,
                                onDismissRequest = { expandedMenuUserId = null },
                                modifier = Modifier.background(SomadhanCardBg)
                            ) {
                                // 1. ব্যান / আনব্যান
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = if (user.isBanned) "আনব্যান করুন" else "ব্যান করুন",
                                            color = if (user.isBanned) SomadhanSuccess else SomadhanError,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = if (user.isBanned) Icons.Default.CheckCircle else Icons.Default.Block,
                                            contentDescription = null,
                                            tint = if (user.isBanned) SomadhanSuccess else SomadhanError,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForBanToggle = user
                                    }
                                )

                                // 2. রেস্ট্রিক্ট / রেস্ট্রিকশন প্রত্যাহার
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = if (user.isRestricted) "রেস্ট্রিকশন তুলুন" else "রেস্ট্রিক্ট করুন",
                                            color = SomadhanTextPrimary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = if (user.isRestricted) Icons.Default.Check else Icons.Default.Warning,
                                            contentDescription = null,
                                            tint = if (user.isRestricted) SomadhanSuccess else Color(0xFFD97706),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForRestrictToggle = user
                                    }
                                )

                                // 3. ভেরিফাইড ব্যাজ
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = if (user.isVerifiedBadge) "ভেরিফাইড ব্যাজ সরান" else "ভেরিফাইড ব্যাজ দিন",
                                            color = SomadhanTextPrimary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = null,
                                            tint = if (user.isVerifiedBadge) SomadhanTextHint else SomadhanInfo,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        viewModel.adminSetVerifiedBadge(user.id, !user.isVerifiedBadge)
                                    }
                                )

                                // 4. ব্যালেন্স সমন্বয়
                                DropdownMenuItem(
                                    text = { Text("ব্যালেন্স সমন্বয় করুন", color = SomadhanTextPrimary, fontWeight = FontWeight.Medium) },
                                    leadingIcon = {
                                        Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForBalanceAdjust = user
                                        balanceAmountInput = ""
                                        isBalanceAddition = true
                                        balanceReasonInput = ""
                                    }
                                )

                                // 5. রোল পরিবর্তন
                                DropdownMenuItem(
                                    text = { Text("রোল পরিবর্তন করুন", color = SomadhanTextPrimary, fontWeight = FontWeight.Medium) },
                                    leadingIcon = {
                                        Icon(Icons.Default.Person, contentDescription = null, tint = SomadhanInfo, modifier = Modifier.size(18.dp))
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForRoleChange = user
                                        selectedNewRole = user.role
                                    }
                                )

                                // 6. রেপুটেশন সমন্বয়
                                DropdownMenuItem(
                                    text = { Text("রেপুটেশন সমন্বয় করুন", color = SomadhanTextPrimary, fontWeight = FontWeight.Medium) },
                                    leadingIcon = {
                                        Icon(Icons.Default.TrendingUp, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForReputationAdjust = user
                                        repScoreChangeInput = ""
                                        isRepAddition = true
                                        repNoteInput = ""
                                    }
                                )

                                // 7. পাসওয়ার্ড রিসেট
                                DropdownMenuItem(
                                    text = { Text("পাসওয়ার্ড রিসেট করুন", color = SomadhanTextPrimary, fontWeight = FontWeight.Medium) },
                                    leadingIcon = {
                                        Icon(Icons.Default.Lock, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                                    },
                                    onClick = {
                                        expandedMenuUserId = null
                                        userForPasswordReset = user
                                        newPasswordInput = ""
                                    }
                                )

                                if (user.role != "ADMIN") {
                                    Divider(color = SomadhanDivider, thickness = 0.5.dp)

                                    // 8. মুছে ফেলুন
                                    DropdownMenuItem(
                                        text = { Text("মুছে ফেলুন", color = SomadhanError, fontWeight = FontWeight.SemiBold) },
                                        leadingIcon = {
                                            Icon(Icons.Default.Delete, contentDescription = null, tint = SomadhanError, modifier = Modifier.size(18.dp))
                                        },
                                        onClick = {
                                            expandedMenuUserId = null
                                            userForDeleteConfirm = user
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminProblemsView(
    problems: List<com.example.data.entity.ProblemEntity>,
    allUsers: List<com.example.data.entity.UserEntity> = emptyList(),
    viewModel: SomadhanViewModel,
    onDeleteProblem: (String) -> Unit
) {
    var selectedProblemForDetail by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }
    var problemForStatusChange by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }
    var problemForBudgetEdit by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }
    var problemForBidsView by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }
    var problemForSolverReassign by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }
    var problemForDeleteConfirm by remember { mutableStateOf<com.example.data.entity.ProblemEntity?>(null) }

    var searchQuery by remember { mutableStateOf("") }
    var selectedStatusFilter by remember { mutableStateOf("ALL") }

    val filteredProblems = remember(problems, searchQuery, selectedStatusFilter) {
        val query = searchQuery.trim().lowercase()
        problems.filter { problem ->
            val matchesFilter = when (selectedStatusFilter) {
                "ALL" -> true
                else -> problem.status.equals(selectedStatusFilter, ignoreCase = true)
            }
            val matchesQuery = if (query.isBlank()) true else {
                problem.title.lowercase().contains(query) ||
                    problem.description.lowercase().contains(query) ||
                    problem.userName.lowercase().contains(query) ||
                    problem.categoryName.lowercase().contains(query) ||
                    (problem.acceptedSolverName?.lowercase()?.contains(query) == true)
            }
            matchesFilter && matchesQuery
        }
    }

    // 1. Status Update Dialog
    if (problemForStatusChange != null) {
        val targetProb = problemForStatusChange!!
        AdminUpdateStatusDialog(
            problem = targetProb,
            onUpdateStatus = { newStatus ->
                viewModel.adminUpdateProblemStatus(targetProb.id, newStatus)
                problemForStatusChange = null
            },
            onDismiss = { problemForStatusChange = null }
        )
    }

    // 2. Budget Edit Dialog
    if (problemForBudgetEdit != null) {
        val targetProb = problemForBudgetEdit!!
        AdminEditBudgetDialog(
            problem = targetProb,
            onUpdateBudget = { minBudget, maxBudget ->
                viewModel.adminUpdateProblemBudget(targetProb.id, minBudget, maxBudget)
                problemForBudgetEdit = null
            },
            onDismiss = { problemForBudgetEdit = null }
        )
    }

    // 3. View Bids Dialog / Sheet
    if (problemForBidsView != null) {
        val targetProb = problemForBidsView!!
        AdminProblemBidsDialog(
            problem = targetProb,
            viewModel = viewModel,
            onDismiss = { problemForBidsView = null }
        )
    }

    // 4. Reassign Solver Dialog
    if (problemForSolverReassign != null) {
        val targetProb = problemForSolverReassign!!
        AdminReassignSolverDialog(
            problem = targetProb,
            allUsers = allUsers,
            onReassign = { solverId, solverName ->
                viewModel.adminReassignSolver(targetProb.id, solverId, solverName)
                problemForSolverReassign = null
            },
            onDismiss = { problemForSolverReassign = null }
        )
    }

    // 5. Delete Confirmation Dialog
    if (problemForDeleteConfirm != null) {
        val targetProb = problemForDeleteConfirm!!
        AlertDialog(
            onDismissRequest = { problemForDeleteConfirm = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = SomadhanError)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("সমস্যা মুছে ফেলা নিশ্চিত করুন", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                }
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে '${targetProb.title}' সমস্যাটি সম্পূর্ণরূপে মুছে ফেলতে চান? এই কাজটি ফিরিয়ে নেওয়া যাবে না।",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteProblem(targetProb.id)
                        problemForDeleteConfirm = null
                        if (selectedProblemForDetail?.id == targetProb.id) {
                            selectedProblemForDetail = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("মুছে ফেলুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { problemForDeleteConfirm = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    // Detailed Problem Dialog
    if (selectedProblemForDetail != null) {
        val prob = selectedProblemForDetail!!
        val escrow by viewModel.getEscrowForProblem(prob.id).collectAsStateWithLifecycle(initialValue = null)
        val additionalCharges by viewModel.getAllAdditionalCharges(prob.id).collectAsStateWithLifecycle(initialValue = emptyList())

        AlertDialog(
            onDismissRequest = { selectedProblemForDetail = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ListAlt, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "সমস্যার বিস্তারিত বিবরণ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = prob.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = SomadhanTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        StatusBadge(status = prob.status)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "ক্যাটাগরি: ${prob.categoryName}",
                            fontSize = 11.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = prob.description,
                        fontSize = 12.sp,
                        color = SomadhanTextSecondary,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "পোস্টকারী: ${prob.userName} (${prob.userPhone ?: ""})",
                        fontSize = 11.sp,
                        color = SomadhanTextHint
                    )
                    if (!prob.acceptedSolverName.isNullOrBlank()) {
                        Text(
                            text = "নির্বাচিত সমাধানকারী: ${prob.acceptedSolverName}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SomadhanOrange
                        )
                    }
                    Text(
                        text = "বাজেট রেঞ্জ: ৳ ${prob.minBudget.toInt()} - ৳ ${prob.maxBudget.toInt()}",
                        fontSize = 11.sp,
                        color = SomadhanTextHint
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Divider(color = SomadhanDivider, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    // 1. Escrow Status Section
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Escrow ফান্ড অবস্থা",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = SomadhanTextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    if (escrow != null) {
                        val esc = escrow!!
                        val totalEscrow = esc.baseAmount + esc.extraAmount
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SomadhanOrange.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "স্ট্যাটাস: ${if (esc.status == "RELEASED") "রিলিজ হয়েছে (RELEASED)" else "সুরক্ষিত (HELD)"}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (esc.status == "RELEASED") SomadhanSuccess else SomadhanOrange
                                    )
                                    StatusBadge(status = esc.status)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("মূল বিড (Base):", fontSize = 11.sp, color = SomadhanTextSecondary)
                                    Text("৳ ${esc.baseAmount.toInt()}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = SomadhanTextPrimary)
                                }
                                if (esc.extraAmount > 0.0) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("অতিরিক্ত বিল (Extra):", fontSize = 11.sp, color = SomadhanTextSecondary)
                                        Text("+ ৳ ${esc.extraAmount.toInt()}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = SomadhanOrange)
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Divider(color = SomadhanDivider, thickness = 0.5.dp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("সর্বমোট Escrow:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                                    Text("৳ ${totalEscrow.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SomadhanSuccess)
                                }
                            }
                        }
                    } else {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "এই সমস্যার জন্য এখনো কোনো Escrow ফান্ড গঠিত হয়নি (কাজের বিড গ্রহণ হলে গঠিত হবে)।",
                                fontSize = 11.sp,
                                color = SomadhanTextHint,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Divider(color = SomadhanDivider, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    // 2. Additional Charges List
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.ReceiptLong, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "অতিরিক্ত বিলের আবেদনসমূহ (${additionalCharges.size})",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = SomadhanTextPrimary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    if (additionalCharges.isEmpty()) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                        ) {
                            Text(
                                text = "কোনো অতিরিক্ত বিলের আবেদন নেই।",
                                fontSize = 11.sp,
                                color = SomadhanTextHint,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            additionalCharges.forEach { charge ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(
                                            1.dp,
                                            when (charge.status) {
                                                "ACCEPTED" -> SomadhanSuccess.copy(alpha = 0.3f)
                                                "REJECTED" -> SomadhanError.copy(alpha = 0.3f)
                                                else -> SomadhanOrange.copy(alpha = 0.3f)
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                 ) {
                                    Column(modifier = Modifier.padding(8.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "৳ ${charge.amount.toInt()}",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = SomadhanOrange
                                            )
                                            StatusBadge(status = charge.status)
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "কারণ: ${charge.reason}",
                                            fontSize = 11.sp,
                                            color = SomadhanTextSecondary
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "আবেদনের সময়: ${Formatters.formatDateBengali(charge.createdAt)} (${Formatters.formatTimeAgo(charge.createdAt)})",
                                            fontSize = 10.sp,
                                            color = SomadhanTextHint
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Divider(color = SomadhanDivider, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))

                    // 3. Admin Management Actions Section
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "অ্যাডমিন নিয়ন্ত্রণ ও অ্যাকশন",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = SomadhanTextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    problemForStatusChange = prob
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Assignment, contentDescription = null, modifier = Modifier.size(14.dp), tint = SomadhanOrange)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("স্ট্যাটাস পরিবর্তন", fontSize = 11.sp, color = SomadhanTextPrimary)
                            }

                            OutlinedButton(
                                onClick = {
                                    problemForBudgetEdit = prob
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(14.dp), tint = SomadhanOrange)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("বাজেট এডিট", fontSize = 11.sp, color = SomadhanTextPrimary)
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Button(
                                onClick = {
                                    problemForBidsView = prob
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.LocalOffer, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("বিডসমূহ (${prob.bidsCount})", fontSize = 11.sp)
                            }

                            if (prob.status == "OPEN" || prob.status == "IN_PROGRESS") {
                                OutlinedButton(
                                    onClick = {
                                        problemForSolverReassign = prob
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Icon(Icons.Default.SwapHoriz, contentDescription = null, modifier = Modifier.size(14.dp), tint = SomadhanOrange)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("সলভার রিঅ্যাসাইন", fontSize = 11.sp, color = SomadhanTextPrimary)
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                problemForDeleteConfirm = prob
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(14.dp), tint = SomadhanError)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("সমস্যা মুছে ফেলুন", fontSize = 11.sp, color = SomadhanError)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedProblemForDetail = null },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("বন্ধ করুন")
                }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Search & Filter Header
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("সমস্যার নাম, বিবরণ বা ব্যবহারকারী দিয়ে খুঁজুন...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SomadhanTextHint) },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear", tint = SomadhanTextHint)
                    }
                }
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Status Filter Chips
        val statusFilters = listOf(
            Pair("ALL", "সব (${problems.size})"),
            Pair("OPEN", "উন্মুক্ত (${problems.count { it.status.equals("OPEN", true) }})"),
            Pair("IN_PROGRESS", "চলমান (${problems.count { it.status.equals("IN_PROGRESS", true) }})"),
            Pair("COMPLETED", "সম্পন্ন (${problems.count { it.status.equals("COMPLETED", true) }})"),
            Pair("CANCELLED", "বাতিল (${problems.count { it.status.equals("CANCELLED", true) }})")
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            statusFilters.forEach { (filterKey, filterLabel) ->
                val isSelected = selectedStatusFilter == filterKey
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) SomadhanOrange else SomadhanBg
                    ),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .border(
                            1.dp,
                            if (isSelected) SomadhanOrange else SomadhanDivider,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedStatusFilter = filterKey }
                ) {
                    Text(
                        text = filterLabel,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) androidx.compose.ui.graphics.Color.White else SomadhanTextPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (filteredProblems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (searchQuery.isNotBlank() || selectedStatusFilter != "ALL") "কোনো সমস্যা পাওয়া যায়নি।" else "কোনো সমস্যা পোস্ট করা হয়নি।",
                    fontSize = 14.sp,
                    color = SomadhanTextHint
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredProblems, key = { it.id }) { problem ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            // Header Row: Title & Status
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedProblemForDetail = problem },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = problem.title,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SomadhanTextPrimary,
                                        maxLines = 2
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "ক্যাটাগরি: ${problem.categoryName} | পোস্টকারী: ${problem.userName}",
                                        fontSize = 11.sp,
                                        color = SomadhanTextSecondary
                                    )
                                }
                                StatusBadge(status = problem.status)
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Solver & Budget info
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "বাজেট: ৳ ${problem.minBudget.toInt()} - ৳ ${problem.maxBudget.toInt()}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SomadhanOrange
                                )

                                if (!problem.acceptedSolverName.isNullOrBlank()) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Engineering, contentDescription = null, modifier = Modifier.size(12.dp), tint = SomadhanInfo)
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(
                                            text = problem.acceptedSolverName ?: "",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = SomadhanInfo,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Divider(color = SomadhanDivider, thickness = 0.5.dp)
                            Spacer(modifier = Modifier.height(8.dp))

                            // Action Buttons Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // View Bids button
                                    OutlinedButton(
                                        onClick = { problemForBidsView = problem },
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(32.dp)
                                    ) {
                                        Icon(Icons.Default.LocalOffer, contentDescription = null, modifier = Modifier.size(12.dp), tint = SomadhanOrange)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("বিড (${problem.bidsCount})", fontSize = 10.sp, color = SomadhanTextPrimary)
                                    }

                                    // Edit Budget button
                                    OutlinedButton(
                                        onClick = { problemForBudgetEdit = problem },
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(32.dp)
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(12.dp), tint = SomadhanOrange)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("বাজেট", fontSize = 10.sp, color = SomadhanTextPrimary)
                                    }

                                    // Update Status button
                                    OutlinedButton(
                                        onClick = { problemForStatusChange = problem },
                                        shape = RoundedCornerShape(6.dp),
                                        modifier = Modifier.height(32.dp)
                                    ) {
                                        Icon(Icons.Default.Assignment, contentDescription = null, modifier = Modifier.size(12.dp), tint = SomadhanOrange)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("স্ট্যাটাস", fontSize = 10.sp, color = SomadhanTextPrimary)
                                    }

                                    // Reassign Solver button (for OPEN or IN_PROGRESS)
                                    if (problem.status == "OPEN" || problem.status == "IN_PROGRESS") {
                                        OutlinedButton(
                                            onClick = { problemForSolverReassign = problem },
                                            shape = RoundedCornerShape(6.dp),
                                            modifier = Modifier.height(32.dp)
                                        ) {
                                            Icon(Icons.Default.SwapHoriz, contentDescription = null, modifier = Modifier.size(12.dp), tint = SomadhanOrange)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("সলভার", fontSize = 10.sp, color = SomadhanTextPrimary)
                                        }
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { selectedProblemForDetail = problem },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Default.Info, contentDescription = "বিস্তারিত", tint = SomadhanInfo, modifier = Modifier.size(18.dp))
                                    }

                                    IconButton(
                                        onClick = { problemForDeleteConfirm = problem },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "মুছে ফেলুন", tint = SomadhanError, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminUpdateStatusDialog(
    problem: com.example.data.entity.ProblemEntity,
    onUpdateStatus: (newStatus: String) -> Unit,
    onDismiss: () -> Unit
) {
    val statuses = listOf(
        Pair("OPEN", "উন্মুক্ত / বিডিং চলমান (OPEN)"),
        Pair("IN_PROGRESS", "কাজ প্রক্রিয়াধীন (IN_PROGRESS)"),
        Pair("COMPLETED", "কাজ সম্পন্ন (COMPLETED)"),
        Pair("CANCELLED", "বাতিল (CANCELLED)")
    )
    var selectedStatus by remember { mutableStateOf(problem.status) }
    var showConfirmStep by remember { mutableStateOf(false) }

    if (showConfirmStep) {
        AlertDialog(
            onDismissRequest = { showConfirmStep = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("স্ট্যাটাস পরিবর্তনের নিশ্চিতকরণ", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                }
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে '${problem.title}' সমস্যার স্ট্যাটাস '${selectedStatus}'-এ পরিবর্তন করতে চান?",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateStatus(selectedStatus)
                        showConfirmStep = false
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("হ্যাঁ, পরিবর্তন করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmStep = false }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    } else {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Assignment, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("স্ট্যাটাস পরিবর্তন করুন", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = SomadhanTextPrimary)
                }
            },
            text = {
                Column {
                    Text(
                        text = "সমস্যা: ${problem.title}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanTextSecondary,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "নতুন স্ট্যাটাস নির্বাচন করুন:",
                        fontSize = 12.sp,
                        color = SomadhanTextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    statuses.forEach { (statusKey, statusLabel) ->
                        val isSelected = selectedStatus == statusKey
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) SomadhanOrangeLight else SomadhanBg
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                                .border(
                                    1.dp,
                                    if (isSelected) SomadhanOrange else SomadhanDivider,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedStatus = statusKey }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { selectedStatus = statusKey },
                                        colors = RadioButtonDefaults.colors(selectedColor = SomadhanOrange)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = statusLabel,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) SomadhanOrange else SomadhanTextPrimary
                                    )
                                }
                                StatusBadge(status = statusKey)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (selectedStatus != problem.status) {
                            showConfirmStep = true
                        } else {
                            onDismiss()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("এগিয়ে যান")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }
}

@Composable
fun AdminEditBudgetDialog(
    problem: com.example.data.entity.ProblemEntity,
    onUpdateBudget: (minBudget: Double, maxBudget: Double) -> Unit,
    onDismiss: () -> Unit
) {
    var minBudgetInput by remember { mutableStateOf(problem.minBudget.toInt().toString()) }
    var maxBudgetInput by remember { mutableStateOf(problem.maxBudget.toInt().toString()) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SomadhanOrange)
                Spacer(modifier = Modifier.width(8.dp))
                Text("বাজেট এডিট করুন", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = SomadhanTextPrimary)
            }
        },
        text = {
            Column {
                Text(
                    text = "সমস্যা: ${problem.title}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SomadhanTextSecondary,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = minBudgetInput,
                    onValueChange = {
                        minBudgetInput = it
                        errorMsg = null
                    },
                    label = { Text("সর্বনিম্ন বাজেট (৳)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = maxBudgetInput,
                    onValueChange = {
                        maxBudgetInput = it
                        errorMsg = null
                    },
                    label = { Text("সর্বোচ্চ বাজেট (৳)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                )

                if (errorMsg != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = errorMsg!!,
                        fontSize = 11.sp,
                        color = SomadhanError
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val minVal = minBudgetInput.trim().toDoubleOrNull()
                    val maxVal = maxBudgetInput.trim().toDoubleOrNull()
                    if (minVal == null || maxVal == null || minVal < 0 || maxVal < 0) {
                        errorMsg = "অনুগ্রহ করে সঠিক বাজেট সংখ্যা লিখুন"
                    } else if (minVal > maxVal) {
                        errorMsg = "সর্বনিম্ন বাজেট সর্বোচ্চ বাজেটের চেয়ে বেশি হতে পারে না"
                    } else {
                        onUpdateBudget(minVal, maxVal)
                        onDismiss()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("সংরক্ষণ করুন")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("বাতিল", color = SomadhanTextSecondary)
            }
        }
    )
}

@Composable
fun AdminReassignSolverDialog(
    problem: com.example.data.entity.ProblemEntity,
    allUsers: List<com.example.data.entity.UserEntity>,
    onReassign: (solverId: String, solverName: String) -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val solvers = remember(allUsers, searchQuery) {
        val query = searchQuery.trim().lowercase()
        allUsers.filter { (it.role == "SOLVER" || it.hasSolverRole) && !it.isBanned }
            .filter { solver ->
                if (query.isBlank()) true
                else solver.name.lowercase().contains(query) || solver.phone.contains(query) || solver.solverCategories.lowercase().contains(query)
            }
    }

    var selectedSolver by remember { mutableStateOf<com.example.data.entity.UserEntity?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Engineering, contentDescription = null, tint = SomadhanOrange)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("সমাধানকারী পুনর্নির্ধারণ", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = SomadhanTextPrimary)
                    Text(problem.title, fontSize = 11.sp, color = SomadhanTextSecondary, maxLines = 1)
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp)
            ) {
                if (!problem.acceptedSolverName.isNullOrBlank()) {
                    Text(
                        text = "বর্তমান সমাধানকারী: ${problem.acceptedSolverName}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanOrange,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("সলভারের নাম বা ফোন দিয়ে খুঁজুন...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SomadhanTextHint) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (solvers.isEmpty()) {
                    Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                        Text("কোনো সক্রিয় সমাধানকারী পাওয়া যায়নি।", fontSize = 12.sp, color = SomadhanTextHint)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(solvers, key = { it.id }) { solver ->
                            val isSelected = selectedSolver?.id == solver.id || (selectedSolver == null && solver.id == problem.acceptedSolverId)
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) SomadhanOrangeLight else SomadhanBg
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        1.dp,
                                        if (isSelected) SomadhanOrange else SomadhanDivider,
                                        RoundedCornerShape(8.dp)
                                    )
                                    .clickable { selectedSolver = solver }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(solver.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                                            if (solver.isVerifiedBadge) {
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Icon(Icons.Default.Verified, contentDescription = null, tint = SomadhanInfo, modifier = Modifier.size(14.dp))
                                            }
                                        }
                                        Text("ফোন: ${solver.phone} | স্কোর: ${solver.reputationScore.toInt()}", fontSize = 11.sp, color = SomadhanTextSecondary)
                                        if (solver.solverCategories.isNotBlank()) {
                                            Text("ক্যাটাগরি: ${solver.solverCategories}", fontSize = 10.sp, color = SomadhanTextHint, maxLines = 1)
                                        }
                                    }

                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { selectedSolver = solver },
                                        colors = RadioButtonDefaults.colors(selectedColor = SomadhanOrange)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val chosen = selectedSolver
                    if (chosen != null) {
                        onReassign(chosen.id, chosen.name)
                        onDismiss()
                    }
                },
                enabled = selectedSolver != null,
                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("অ্যাসাইন নিশ্চিত করুন")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("বাতিল", color = SomadhanTextSecondary)
            }
        }
    )
}

@Composable
fun AdminProblemBidsDialog(
    problem: com.example.data.entity.ProblemEntity,
    viewModel: SomadhanViewModel,
    onDismiss: () -> Unit
) {
    val bids by viewModel.getBidsForProblem(problem.id).collectAsStateWithLifecycle(initialValue = emptyList())
    var bidToRejectConfirm by remember { mutableStateOf<com.example.data.entity.BidEntity?>(null) }

    if (bidToRejectConfirm != null) {
        val targetBid = bidToRejectConfirm!!
        AlertDialog(
            onDismissRequest = { bidToRejectConfirm = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Clear, contentDescription = null, tint = SomadhanError)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("বিড বাতিল নিশ্চিতকরণ", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                }
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিত যে '${targetBid.solverName}'-এর ৳ ${targetBid.amount.toInt()} মূল্যের বিডটি বাতিল (Reject) করতে চান?",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminRejectBid(targetBid.id)
                        bidToRejectConfirm = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("বাতিল করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { bidToRejectConfirm = null }) {
                    Text("ফিরে যান", color = SomadhanTextSecondary)
                }
            }
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalOffer, contentDescription = null, tint = SomadhanOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("বিডসমূহ (${bids.size})", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = SomadhanTextPrimary)
                        Text(problem.title, fontSize = 11.sp, color = SomadhanTextSecondary, maxLines = 1)
                    }
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp)
            ) {
                if (bids.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "এই সমস্যার জন্য এখনো কোনো বিড জমা পড়েনি।",
                            fontSize = 13.sp,
                            color = SomadhanTextHint
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(bids, key = { it.id }) { bid ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        1.dp,
                                        when (bid.status) {
                                            "ACCEPTED" -> SomadhanSuccess.copy(alpha = 0.4f)
                                            "REJECTED" -> SomadhanError.copy(alpha = 0.3f)
                                            else -> SomadhanDivider
                                        },
                                        RoundedCornerShape(10.dp)
                                    )
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = bid.solverName,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = SomadhanTextPrimary
                                            )
                                            if (!bid.solverPhone.isNullOrBlank()) {
                                                Text(
                                                    text = "ফোন: ${bid.solverPhone}",
                                                    fontSize = 10.sp,
                                                    color = SomadhanTextHint
                                                )
                                            }
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "৳ ${bid.amount.toInt()}",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = SomadhanOrange
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            StatusBadge(status = bid.status)
                                        }
                                    }

                                    if (bid.message.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "বার্তা: ${bid.message}",
                                            fontSize = 11.sp,
                                            color = SomadhanTextSecondary,
                                            lineHeight = 15.sp
                                        )
                                    }

                                    if (bid.estimatedTime.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "আনুমানিক সময়: ${bid.estimatedTime}",
                                            fontSize = 10.sp,
                                            color = SomadhanTextHint
                                        )
                                    }

                                    if (bid.status == "PENDING") {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Divider(color = SomadhanDivider, thickness = 0.5.dp)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.End,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            OutlinedButton(
                                                onClick = { bidToRejectConfirm = bid },
                                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SomadhanError),
                                                shape = RoundedCornerShape(6.dp),
                                                modifier = Modifier.height(32.dp)
                                            ) {
                                                Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(14.dp), tint = SomadhanError)
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("বিড রিজেক্ট করুন", fontSize = 11.sp, color = SomadhanError)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("বন্ধ করুন")
            }
        }
    )
}

@Composable
fun AdminKycView(
    users: List<com.example.data.entity.UserEntity>,
    onApproveKyc: (String) -> Unit,
    onRejectKyc: (String, String) -> Unit
) {
    val pendingSolvers = users.filter { it.role == "SOLVER" && !it.isKycVerified }
    val verifiedSolvers = users.filter { it.role == "SOLVER" && it.isKycVerified }

    var rejectTargetUserId by remember { mutableStateOf<String?>(null) }
    var rejectReason by remember { mutableStateOf("") }

    if (rejectTargetUserId != null) {
        AlertDialog(
            onDismissRequest = { rejectTargetUserId = null },
            title = { Text("KYC আবেদন বাতিল", fontWeight = FontWeight.Bold, color = SomadhanTextPrimary) },
            text = {
                Column {
                    Text("বাতিল করার কারণ লিখুন:", fontSize = 13.sp, color = SomadhanTextSecondary)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = rejectReason,
                        onValueChange = { rejectReason = it },
                        placeholder = { Text("যেমন: NID ছবি অস্পষ্ট বা ভুল তথ্য") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val uid = rejectTargetUserId
                        if (uid != null) {
                            onRejectKyc(uid, if (rejectReason.isBlank()) "তথ্য অস্পষ্ট" else rejectReason)
                            rejectTargetUserId = null
                            rejectReason = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                ) {
                    Text("বাতিল করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { rejectTargetUserId = null }) {
                    Text("ফিরে যান", color = SomadhanTextSecondary)
                }
            }
        )
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                text = "অপেক্ষমাণ KYC আবেদন (${DistanceUtil.toBengaliDigits(pendingSolvers.size.toString())})",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (pendingSolvers.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).border(1.dp, SomadhanDivider, RoundedCornerShape(10.dp))
                ) {
                    Box(modifier = Modifier.fillMaxWidth().padding(20.dp), contentAlignment = Alignment.Center) {
                        Text("কোনো অপেক্ষমাণ KYC আবেদন নেই।", fontSize = 13.sp, color = SomadhanTextHint)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        } else {
            items(pendingSolvers, key = { it.id }) { solver ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(solver.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                                Text("ফোন: ${solver.phone} | ইমেইল: ${solver.email}", fontSize = 11.sp, color = SomadhanTextSecondary)
                            }
                            StatusBadge(status = "PENDING")
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text("ঠিকানা: ${solver.address}", fontSize = 12.sp, color = SomadhanTextSecondary)
                        if (!solver.kycDocumentNumber.isNullOrBlank()) {
                            Text("ডকুমেন্ট: ${solver.kycDocumentType ?: "NID"} - ${solver.kycDocumentNumber}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = SomadhanOrange)
                        }

                        // Uploaded KYC Documents Preview (Front, Back, Selfie)
                        val frontImg = solver.kycDocumentFrontImage ?: solver.kycDocumentImage
                        val backImg = solver.kycDocumentBackImage
                        val selfieImg = solver.kycSelfieImage

                        if (!frontImg.isNullOrBlank() || !backImg.isNullOrBlank() || !selfieImg.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (!frontImg.isNullOrBlank()) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(70.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .border(1.dp, SomadhanDivider, RoundedCornerShape(6.dp))
                                                .background(SomadhanCardBg)
                                        ) {
                                            AsyncImage(
                                                model = frontImg,
                                                contentDescription = "সামনের ছবি",
                                                modifier = Modifier.fillMaxSize(),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text("সামনের ছবি", fontSize = 10.sp, color = SomadhanTextSecondary)
                                    }
                                }
                                if (!backImg.isNullOrBlank()) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(70.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .border(1.dp, SomadhanDivider, RoundedCornerShape(6.dp))
                                                .background(SomadhanCardBg)
                                        ) {
                                            AsyncImage(
                                                model = backImg,
                                                contentDescription = "পেছনের ছবি",
                                                modifier = Modifier.fillMaxSize(),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text("পেছনের ছবি", fontSize = 10.sp, color = SomadhanTextSecondary)
                                    }
                                }
                                if (!selfieImg.isNullOrBlank()) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(70.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .border(1.dp, SomadhanDivider, RoundedCornerShape(6.dp))
                                                .background(SomadhanCardBg)
                                        ) {
                                            AsyncImage(
                                                model = selfieImg,
                                                contentDescription = "সেলফি",
                                                modifier = Modifier.fillMaxSize(),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text("সেলফি", fontSize = 10.sp, color = SomadhanTextSecondary)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onApproveKyc(solver.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess),
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("অনুমোদন করুন", fontSize = 11.sp)
                            }

                            Button(
                                onClick = { rejectTargetUserId = solver.id },
                                colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("বাতিল করুন", fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }

        item {
            Text(
                text = "ভেরিফাইড সলভার তালিকা (${DistanceUtil.toBengaliDigits(verifiedSolvers.size.toString())})",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(verifiedSolvers, key = { it.id }) { solver ->
            Card(
                colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).border(1.dp, SomadhanDivider, RoundedCornerShape(10.dp))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(solver.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                            Spacer(modifier = Modifier.width(6.dp))
                            StatusBadge(status = "ACCEPTED")
                        }
                        Text("ফোন: ${solver.phone} | ${solver.address}", fontSize = 11.sp, color = SomadhanTextSecondary)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminCategoriesView(
    categories: List<CategoryEntity>,
    onAddClick: () -> Unit,
    onDeleteCategory: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("নতুন ক্যাটাগরি যুক্ত করুন")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(categories, key = { it.id }) { cat ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(cat.nameBangla, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SomadhanTextPrimary)
                            Text(
                                text = if (cat.isPhysical) "ফিজিক্যাল (১০ কিমি)" else "ভার্চুয়াল (সারাদেশ)",
                                fontSize = 11.sp,
                                color = SomadhanTextHint
                            )
                        }

                        IconButton(onClick = { onDeleteCategory(cat.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "মুছুন", tint = SomadhanError, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

private data class NotificationTemplatePreset(
    val label: String,
    val title: String,
    val message: String,
    val type: String,
    val role: String
)

@Composable
fun AdminManualNotificationView(
    allUsers: List<com.example.data.entity.UserEntity>,
    allNotifications: List<com.example.data.entity.NotificationEntity>,
    onSendNotification: (
        role: String,
        title: String,
        message: String,
        type: String,
        onSuccess: (Int) -> Unit,
        onError: (String) -> Unit
    ) -> Unit
) {
    var selectedRole by remember { mutableStateOf("USER") } // "ALL", "USER", "SOLVER"
    var selectedType by remember { mutableStateOf("general") } // "general", "offer", "alert", "role"
    var titleText by remember { mutableStateOf("") }
    var messageText by remember { mutableStateOf("") }
    var isSending by remember { mutableStateOf(false) }
    var showConfirmDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var successNotice by remember { mutableStateOf<String?>(null) }

    val totalAll = allUsers.size
    val totalUsers = allUsers.count { it.role.equals("USER", ignoreCase = true) }
    val totalSolvers = allUsers.count { it.role.equals("SOLVER", ignoreCase = true) }

    val targetCount = when (selectedRole) {
        "USER" -> totalUsers
        "SOLVER" -> totalSolvers
        else -> totalAll
    }

    val templates = remember {
        listOf(
            NotificationTemplatePreset(
                label = "📢 সিস্টেম আপডেট",
                title = "সিস্টেম আপডেট নোটিশ",
                message = "সমাধান প্ল্যাটফর্মে নিয়মিত সেবা বজায় রাখার জন্য সিস্টেম আপডেট চলমান রয়েছে। অ্যাপের সকল ফিচার স্বাভাবিকভাবে ব্যবহার করতে পারবেন।",
                type = "general",
                role = "ALL"
            ),
            NotificationTemplatePreset(
                label = "🎁 গ্রাহক অফার",
                title = "গ্রাহকদের জন্য আকর্ষণীয় অফার!",
                message = "আপনার যেকোনো সমস্যার সহজ সমাধানের জন্য এখনই সমস্যা পোস্ট করুন এবং সেরা দক্ষ সমাধানকারীদের নিকট থেকে দ্রুত অফার গ্রহণ করুন।",
                type = "offer",
                role = "USER"
            ),
            NotificationTemplatePreset(
                label = "🛠️ নতুন কাজ পোস্ট",
                title = "আপনার এলাকায় নতুন কাজ উপলব্ধ!",
                message = "আপনার কাজের ক্যাটাগরিতে নতুন সমস্যার পোস্ট যুক্ত হয়েছে। দ্রুত বিড করে কাজ শুরু করুন এবং আকর্ষণীয় আয় করুন।",
                type = "general",
                role = "SOLVER"
            ),
            NotificationTemplatePreset(
                label = "⚡ KYC তাগিদ",
                title = "আপনার KYC ভেরিফিকেশন সম্পন্ন করুন",
                message = "বিশ্বস্ত সমাধানকারী ব্যাজ পেতে এবং আনলিমিটেড উইথড্র সুবিধার জন্য আপনার জাতীয় পরিচয়পত্র ও প্রয়োজনীয় তথ্য দিয়ে দ্রুত KYC আবেদন করুন।",
                type = "role",
                role = "SOLVER"
            ),
            NotificationTemplatePreset(
                label = "⚠️ নিরাপত্তা সতর্কতা",
                title = "নিরাপত্তা ও লেনদেন সতর্কতা",
                message = "সমাধান অ্যাপ প্ল্যাটফর্মের বাইরে কোনো অগ্রিম নগদ অর্থ লেনদেন করবেন না। যেকোনো সহযোগিতায় আমাদের সাপোর্ট টিমে যোগাযোগ করুন।",
                type = "alert",
                role = "ALL"
            )
        )
    }

    if (showConfirmDialog) {
        val roleLabel = when (selectedRole) {
            "USER" -> "সকল সাধারণ গ্রাহক ($totalUsers জন)"
            "SOLVER" -> "সকল সমাধানকারী ($totalSolvers জন)"
            else -> "সকল ব্যবহারকারী ও সমাধানকারী ($totalAll জন)"
        }

        AlertDialog(
            onDismissRequest = { if (!isSending) showConfirmDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.Campaign,
                    contentDescription = null,
                    tint = SomadhanOrange,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "বিজ্ঞপ্তি প্রেরণ নিশ্চিত করুন",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = SomadhanTextPrimary
                )
            },
            text = {
                Column {
                    Text(
                        text = "আপনি কি নিশ্চিতভাবে নিম্নের বিজ্ঞপ্তিটি $roleLabel-এর নিকট পাঠাতে চান?",
                        fontSize = 13.sp,
                        color = SomadhanTextSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = titleText.trim(),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = SomadhanTextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = messageText.trim(),
                                fontSize = 12.sp,
                                color = SomadhanTextSecondary,
                                maxLines = 4
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        isSending = true
                        errorMessage = null
                        onSendNotification(
                            selectedRole,
                            titleText,
                            messageText,
                            selectedType,
                            { sentCount ->
                                isSending = false
                                showConfirmDialog = false
                                successNotice = "সফলভাবে $sentCount জনের কাছে বিজ্ঞপ্তি পাঠানো হয়েছে!"
                                titleText = ""
                                messageText = ""
                            },
                            { err ->
                                isSending = false
                                showConfirmDialog = false
                                errorMessage = err
                            }
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(6.dp),
                    enabled = !isSending
                ) {
                    if (isSending) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(if (isSending) "পাঠানো হচ্ছে..." else "হ্যাঁ, পাঠান")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showConfirmDialog = false },
                    enabled = !isSending
                ) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // 1. Header Banner
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SomadhanOrangeLight),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SomadhanOrange.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(SomadhanOrange, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ম্যানুয়াল পুশ বিজ্ঞপ্তি প্রেরণ",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SomadhanOrange
                        )
                        Text(
                            text = "গ্রাহক (User) এবং সমাধানকারী (Solver) অ্যাকাউন্টে আলাদা বা একসাথে সরাসরি বিজ্ঞপ্তি সম্প্রচার করুন।",
                            fontSize = 11.sp,
                            color = SomadhanTextSecondary,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Success / Error alerts
        if (successNotice != null) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanSuccessLight),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .border(1.dp, SomadhanSuccess.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SomadhanSuccess, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = successNotice ?: "",
                            color = SomadhanSuccess,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { successNotice = null },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(Icons.Default.Clear, contentDescription = "Close", tint = SomadhanSuccess, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }

        if (errorMessage != null) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanErrorLight),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .border(1.dp, SomadhanError.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = SomadhanError, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = errorMessage ?: "",
                            color = SomadhanError,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { errorMessage = null },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(Icons.Default.Clear, contentDescription = "Close", tint = SomadhanError, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }

        // 2. Role Selector (Main Feature)
        item {
            Text(
                text = "১. প্রাপক একাউন্ট নির্বাচন করুন (Target Audience)",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // USER Card
                AdminRoleSelectorCard(
                    title = "গ্রাহক (User)",
                    subtitle = "${DistanceUtil.toBengaliDigits(totalUsers.toString())} জন",
                    icon = Icons.Default.Person,
                    isSelected = selectedRole == "USER",
                    onClick = { selectedRole = "USER" },
                    modifier = Modifier.weight(1f)
                )

                // SOLVER Card
                AdminRoleSelectorCard(
                    title = "সমাধানকারী",
                    subtitle = "${DistanceUtil.toBengaliDigits(totalSolvers.toString())} জন",
                    icon = Icons.Default.Engineering,
                    isSelected = selectedRole == "SOLVER",
                    onClick = { selectedRole = "SOLVER" },
                    modifier = Modifier.weight(1f)
                )

                // ALL Card
                AdminRoleSelectorCard(
                    title = "উভয়ই (All)",
                    subtitle = "${DistanceUtil.toBengaliDigits(totalAll.toString())} জন",
                    icon = Icons.Default.People,
                    isSelected = selectedRole == "ALL",
                    onClick = { selectedRole = "ALL" },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // 3. Category Selector
        item {
            Text(
                text = "২. বিজ্ঞপ্তির ধরন (Type / Category)",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    Triple("general", "📢 সাধারণ", Icons.Default.Campaign),
                    Triple("offer", "🎁 অফার", Icons.Default.LocalOffer),
                    Triple("alert", "⚠️ জরুরী", Icons.Default.Warning),
                    Triple("role", "👤 একাউন্ট", Icons.Default.Person)
                ).forEach { (typeKey, typeLabel, _) ->
                    val isSelected = selectedType == typeKey
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) SomadhanOrange else SomadhanCardBg)
                            .border(1.dp, if (isSelected) SomadhanOrange else SomadhanDivider, RoundedCornerShape(20.dp))
                            .clickable { selectedType = typeKey }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = typeLabel,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) Color.White else SomadhanTextPrimary
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // 4. Quick Template Presets
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "💡 দ্রুত টেমপ্লেট নির্বাচন করুন",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Text(
                    text = "ক্লিক করে অটো-ফিল করুন",
                    fontSize = 11.sp,
                    color = SomadhanTextHint
                )
            }
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                templates.take(3).forEach { tmpl ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(SomadhanBg)
                            .border(1.dp, SomadhanDivider, RoundedCornerShape(6.dp))
                            .clickable {
                                titleText = tmpl.title
                                messageText = tmpl.message
                                selectedType = tmpl.type
                                selectedRole = tmpl.role
                            }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = tmpl.label,
                            fontSize = 10.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                templates.drop(3).forEach { tmpl ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(SomadhanBg)
                            .border(1.dp, SomadhanDivider, RoundedCornerShape(6.dp))
                            .clickable {
                                titleText = tmpl.title
                                messageText = tmpl.message
                                selectedType = tmpl.type
                                selectedRole = tmpl.role
                            }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = tmpl.label,
                            fontSize = 10.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
        }

        // 5. Message Input Form
        item {
            Text(
                text = "৩. বিজ্ঞপ্তির বিষয়বস্তু",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = titleText,
                onValueChange = { titleText = it },
                label = { Text("বিজ্ঞপ্তির শিরোনাম (Title)") },
                placeholder = { Text("যেমন: বিশেষ বোনাস অফার অথবা জরুরি নোটিশ") },
                leadingIcon = {
                    Icon(Icons.Default.Campaign, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(20.dp))
                },
                trailingIcon = {
                    if (titleText.isNotBlank()) {
                        IconButton(onClick = { titleText = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = SomadhanTextHint, modifier = Modifier.size(16.dp))
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_notif_title_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SomadhanOrange,
                    unfocusedBorderColor = SomadhanBorder,
                    focusedContainerColor = SomadhanBg,
                    unfocusedContainerColor = SomadhanBg
                ),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                label = { Text("বিস্তারিত বার্তা (Message)") },
                placeholder = { Text("ব্যবহারকারী বা সমাধানকারীদের উদ্দেশ্যে আপনার বিস্তারিত বিজ্ঞপ্তি বার্তা লিখুন...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_notif_message_input"),
                minLines = 3,
                maxLines = 6,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SomadhanOrange,
                    unfocusedBorderColor = SomadhanBorder,
                    focusedContainerColor = SomadhanBg,
                    unfocusedContainerColor = SomadhanBg
                ),
                shape = RoundedCornerShape(8.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))
        }

        // 6. Live Preview
        item {
            Text(
                text = "৪. ব্যবহারকারীর স্ক্রিনে যেমন দেখাবে (Live Preview)",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = SomadhanTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SomadhanOrange.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(SomadhanOrange, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (titleText.isNotBlank()) titleText else "বিজ্ঞপ্তির শিরোনাম নমুনা",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = SomadhanTextPrimary
                            )
                        }

                        // Tag
                        val roleBadgeText = when (selectedRole) {
                            "USER" -> "গ্রাহক"
                            "SOLVER" -> "সমাধানকারী"
                            else -> "সকল"
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(SomadhanOrangeLight)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = roleBadgeText,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanOrange
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (messageText.isNotBlank()) messageText else "এখানে আপনার প্রেরিত বিস্তারিত বিজ্ঞপ্তি বার্তা প্রদর্শিত হবে...",
                        fontSize = 12.sp,
                        color = SomadhanTextSecondary,
                        lineHeight = 17.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "ধরণ: ${
                                when (selectedType) {
                                    "offer" -> "অফার ও বোনাস"
                                    "alert" -> "জরুরী অ্যালার্ট"
                                    "role" -> "একাউন্ট / রোল"
                                    else -> "সাধারণ নোটিশ"
                                }
                            }",
                            fontSize = 10.sp,
                            color = SomadhanTextHint
                        )
                        Text(
                            text = "এখনই",
                            fontSize = 10.sp,
                            color = SomadhanTextHint
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // 7. Send Button
        item {
            Button(
                onClick = {
                    if (titleText.isBlank()) {
                        errorMessage = "বিজ্ঞপ্তির শিরোনাম লিখুন।"
                    } else if (messageText.isBlank()) {
                        errorMessage = "বিজ্ঞপ্তির বিস্তারিত বার্তা লিখুন।"
                    } else {
                        errorMessage = null
                        showConfirmDialog = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("admin_send_notification_btn"),
                enabled = !isSending
            ) {
                Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "বিজ্ঞপ্তি প্রেরণ করুন (${DistanceUtil.toBengaliDigits(targetCount.toString())} জন প্রাপক)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // 8. Recent Broadcast History
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.History, contentDescription = null, tint = SomadhanOrange, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "সাম্প্রতিক প্রেরিত বিজ্ঞপ্তি লগ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = SomadhanTextPrimary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        val adminNotifs = allNotifications
            .filter { it.id.startsWith("NOTIF_ADMIN") }
            .take(15)

        if (adminNotifs.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = SomadhanTextHint,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "এখনও কোনো ম্যানুয়াল বিজ্ঞপ্তি পাঠানো হয়নি",
                            fontSize = 12.sp,
                            color = SomadhanTextSecondary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        } else {
            items(adminNotifs, key = { it.id }) { notif ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SomadhanBg),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = notif.title,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = Formatters.formatTimeAgo(notif.timestamp),
                                fontSize = 10.sp,
                                color = SomadhanTextHint
                            )
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = notif.message,
                            fontSize = 11.sp,
                            color = SomadhanTextSecondary,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "প্রাপক আইডি: ${notif.userId} | ধরণ: ${notif.targetType}",
                            fontSize = 9.sp,
                            color = SomadhanTextHint
                        )
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun AdminRoleSelectorCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) SomadhanOrangeLight else SomadhanBg
        ),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) SomadhanOrange else SomadhanDivider,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        if (isSelected) SomadhanOrange else SomadhanCardBg,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) Color.White else SomadhanTextSecondary,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) SomadhanOrange else SomadhanTextPrimary
            )
            Text(
                text = subtitle,
                fontSize = 10.sp,
                color = if (isSelected) SomadhanOrange.copy(alpha = 0.8f) else SomadhanTextHint
            )
        }
    }
}

@Composable
fun AdminEscrowView(
    heldEscrows: List<EscrowEntity>,
    viewModel: SomadhanViewModel
) {
    val totalHeldAmount = heldEscrows.sumOf { it.baseAmount + it.extraAmount }
    val stuckEscrowsCount = heldEscrows.count {
        val days = ((System.currentTimeMillis() - it.createdAt) / (1000L * 60 * 60 * 24)).toInt()
        days >= 7
    }

    var escrowToRelease by remember { mutableStateOf<EscrowEntity?>(null) }
    var escrowToRefund by remember { mutableStateOf<EscrowEntity?>(null) }

    if (escrowToRelease != null) {
        val target = escrowToRelease!!
        val amount = target.baseAmount + target.extraAmount
        AlertDialog(
            onDismissRequest = { escrowToRelease = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = SomadhanSuccess,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "টাকা ছেড়ে দেওয়া নিশ্চিত করুন",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = SomadhanTextPrimary
                )
            },
            text = {
                Text(
                    text = "সলভারকে ৳${DistanceUtil.toBengaliDigits(amount.toInt().toString())} প্রদান করা হবে, নিশ্চিত?",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminReleaseEscrow(target)
                        escrowToRelease = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanSuccess)
                ) {
                    Text("হ্যাঁ, টাকা ছেড়ে দিন", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { escrowToRelease = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    if (escrowToRefund != null) {
        val target = escrowToRefund!!
        val amount = target.baseAmount + target.extraAmount
        AlertDialog(
            onDismissRequest = { escrowToRefund = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = SomadhanError,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "টাকা ফেরত নিশ্চিত করুন",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = SomadhanTextPrimary
                )
            },
            text = {
                Text(
                    text = "ইউজারকে ৳${DistanceUtil.toBengaliDigits(amount.toInt().toString())} ফেরত দেওয়া হবে, নিশ্চিত?",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.adminRefundEscrow(target)
                        escrowToRefund = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError)
                ) {
                    Text("হ্যাঁ, ফেরত দিন", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { escrowToRefund = null }) {
                    Text("বাতিল", color = SomadhanTextSecondary)
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SomadhanDivider, RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = SomadhanOrange,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "সুরক্ষিত Escrow ফান্ডসমূহ (${DistanceUtil.toBengaliDigits(heldEscrows.size.toString())}টি)",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanTextPrimary
                            )
                        }
                        StatusBadge(status = "HELD")
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "মোট সুরক্ষিত অর্থ: ৳ ${DistanceUtil.toBengaliDigits(totalHeldAmount.toInt().toString())}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SomadhanSuccess
                    )

                    if (stuckEscrowsCount > 0) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(SomadhanErrorLight)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = SomadhanError,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${DistanceUtil.toBengaliDigits(stuckEscrowsCount.toString())}টি এসক্রো ৭ দিনের বেশি সময় ধরে আটকে আছে!",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanError
                            )
                        }
                    }
                }
            }
        }

        if (heldEscrows.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "বর্তমানে কোনো HELD Escrow ফান্ড নেই",
                        fontSize = 13.sp,
                        color = SomadhanTextHint
                    )
                }
            }
        } else {
            items(heldEscrows, key = { it.id }) { escrow ->
                val totalAmount = escrow.baseAmount + escrow.extraAmount
                val daysHeld = ((System.currentTimeMillis() - escrow.createdAt) / (1000L * 60 * 60 * 24)).toInt()
                val isStuck = daysHeld >= 7

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isStuck) SomadhanErrorLight.copy(alpha = 0.35f) else SomadhanCardBg
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = if (isStuck) 1.5.dp else 1.dp,
                            color = if (isStuck) SomadhanError else SomadhanDivider,
                            shape = RoundedCornerShape(10.dp)
                        )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (escrow.problemTitle.isNotBlank()) escrow.problemTitle else "সমস্যা আইডি: ${escrow.problemId}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SomadhanTextPrimary
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "এসক্রো আইডি: ${escrow.id}",
                                    fontSize = 10.sp,
                                    color = SomadhanTextHint
                                )
                            }
                            if (isStuck) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(SomadhanError)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = "আটকে আছে (${DistanceUtil.toBengaliDigits(daysHeld.toString())} দিন)",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            } else {
                                StatusBadge(status = escrow.status)
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "গ্রাহক আইডি: ${escrow.userId}",
                                    fontSize = 11.sp,
                                    color = SomadhanTextSecondary
                                )
                                Text(
                                    text = "সমাধানকারী আইডি: ${escrow.solverId}",
                                    fontSize = 11.sp,
                                    color = SomadhanTextSecondary
                                )
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "৳ ${DistanceUtil.toBengaliDigits(totalAmount.toInt().toString())}",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SomadhanOrange
                                )
                                if (escrow.extraAmount > 0.0) {
                                    Text(
                                        text = "(মূল ৳ ${DistanceUtil.toBengaliDigits(escrow.baseAmount.toInt().toString())} + অতিরিক্ত ৳ ${DistanceUtil.toBengaliDigits(escrow.extraAmount.toInt().toString())})",
                                        fontSize = 9.sp,
                                        color = SomadhanTextHint
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Divider(color = SomadhanDivider, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "শুরুর তারিখ: ${Formatters.formatDateBengali(escrow.createdAt)}",
                                fontSize = 10.sp,
                                color = SomadhanTextHint
                            )
                            Text(
                                text = "ধরে রাখা হয়েছে: ${DistanceUtil.toBengaliDigits(daysHeld.toString())} দিন আগে (${Formatters.formatTimeAgo(escrow.createdAt)})",
                                fontSize = 10.sp,
                                fontWeight = if (isStuck) FontWeight.Bold else FontWeight.Normal,
                                color = if (isStuck) SomadhanError else SomadhanTextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Divider(color = SomadhanDivider, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(10.dp))

                        // Action Buttons: Release & Refund
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { escrowToRelease = escrow },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(if (isStuck) 42.dp else 36.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isStuck) SomadhanSuccess else SomadhanSuccess.copy(alpha = 0.9f)
                                ),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                                elevation = if (isStuck) ButtonDefaults.buttonElevation(defaultElevation = 4.dp) else ButtonDefaults.buttonElevation()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isStuck) "টাকা ছেড়ে দিন (Release) ⚡" else "টাকা ছেড়ে দিন (Release)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }

                            Button(
                                onClick = { escrowToRefund = escrow },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(if (isStuck) 42.dp else 36.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isStuck) SomadhanError else SomadhanError.copy(alpha = 0.9f)
                                ),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                                elevation = if (isStuck) ButtonDefaults.buttonElevation(defaultElevation = 4.dp) else ButtonDefaults.buttonElevation()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isStuck) "ফেরত দিন (Refund) ⚡" else "ফেরত দিন (Refund)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminSettingsView(
    viewModel: SomadhanViewModel,
    onLogout: () -> Unit = {}
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val coroutineScope = androidx.compose.runtime.rememberCoroutineScope()

    val platformSettings by viewModel.allPlatformSettings.collectAsStateWithLifecycle()
    val commissionSetting = platformSettings.find { it.key == "commission_percent" }?.value ?: "10.0"
    val minWithdrawalSetting = platformSettings.find { it.key == "min_withdrawal" }?.value ?: "100.0"
    val urgencyLevelsSetting = platformSettings.find { it.key == "urgency_levels" }?.value ?: "সাধারণ,জরুরি,খুব জরুরি"
    val maintenanceModeSetting = platformSettings.find { it.key == "maintenance_mode" }?.value ?: "false"
    val maintenanceMsgSetting = platformSettings.find { it.key == "maintenance_message" }?.value ?: "অ্যাপটি বর্তমানে রক্ষণাবেক্ষণের জন্য বন্ধ আছে। কিছুক্ষণ পর আবার চেষ্টা করুন।"
    val minAppVersionSetting = platformSettings.find { it.key == "min_app_version" }?.value ?: "1"
    val physicalRadiusSetting = platformSettings.find { it.key == "physical_category_radius_km" }?.value ?: "10"

    var commissionInput by remember(commissionSetting) { mutableStateOf(commissionSetting) }
    var minWithdrawalInput by remember(minWithdrawalSetting) { mutableStateOf(minWithdrawalSetting) }
    var newUrgencyInput by remember { mutableStateOf("") }
    var maintenanceMsgInput by remember(maintenanceMsgSetting) { mutableStateOf(maintenanceMsgSetting) }
    var minAppVersionInput by remember(minAppVersionSetting) { mutableStateOf(minAppVersionSetting) }
    var physicalRadiusInput by remember(physicalRadiusSetting) { mutableStateOf(physicalRadiusSetting) }

    var currentSavedPhone by remember { mutableStateOf("") }
    var isDefaultCredentials by remember { mutableStateOf(false) }

    var newPhoneInput by remember { mutableStateOf("") }
    var currentPasswordInput by remember { mutableStateOf("") }
    var newPasswordInput by remember { mutableStateOf("") }
    var confirmPasswordInput by remember { mutableStateOf("") }

    var isCurrentPasswordVisible by remember { mutableStateOf(false) }
    var isNewPasswordVisible by remember { mutableStateOf(false) }
    var isConfirmPasswordVisible by remember { mutableStateOf(false) }

    var isSaving by remember { mutableStateOf(false) }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var isErrorMessage by remember { mutableStateOf(false) }
    var showLogoutConfirmationDialog by remember { mutableStateOf(false) }

    // Load admin current phone and default status
    androidx.compose.runtime.LaunchedEffect(Unit) {
        currentSavedPhone = com.example.data.security.AdminCredentials.getAdminPhone(context)
        isDefaultCredentials = com.example.data.security.AdminCredentials.isUsingDefaultCredentials(context)
    }

    // Logout Confirmation Dialog
    if (showLogoutConfirmationDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutConfirmationDialog = false },
            icon = {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(SomadhanErrorLight.copy(alpha = 0.35f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "লগআউট",
                        tint = SomadhanError,
                        modifier = Modifier.size(26.dp)
                    )
                }
            },
            title = {
                Text(
                    text = "অ্যাডমিন লগআউট",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = SomadhanTextPrimary
                )
            },
            text = {
                Text(
                    text = "আপনি কি নিশ্চিতভাবে অ্যাডমিন কন্ট্রোল প্যানেল থেকে লগআউট করতে চান? পুনরায় প্রবেশ করতে আপনার অ্যাডমিন ক্রেডেনশিয়াল প্রয়োজন হবে।",
                    fontSize = 13.sp,
                    color = SomadhanTextSecondary,
                    lineHeight = 18.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutConfirmationDialog = false
                        viewModel.showToast("অ্যাডমিন প্যানেল থেকে সফলভাবে লগআউট হয়েছে।")
                        onLogout()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanError),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("admin_confirm_logout_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("লগআউট করুন", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutConfirmationDialog = false },
                    modifier = Modifier.testTag("admin_cancel_logout_button")
                ) {
                    Text("বাতিল", color = SomadhanTextSecondary, fontWeight = FontWeight.Medium)
                }
            },
            containerColor = SomadhanCardBg,
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Warning Banner if using default credentials
        if (isDefaultCredentials) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFB74D)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "সতর্কতা",
                        tint = Color(0xFFE65100),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "⚠️ ডিফল্ট ডেমো ক্রেডেনশিয়াল সক্রিয়",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFFE65100)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "আপনি এখনো ডিফল্ট ডেমো অ্যাডমিন তথ্য ব্যবহার করছেন। নিরাপত্তার জন্য এখনই নম্বর ও পাসওয়ার্ড পরিবর্তন করুন।",
                            fontSize = 12.sp,
                            color = Color(0xFFBF360C),
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }

        // Credentials Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "অ্যাডমিন ক্রেডেনশিয়াল সেটিংস",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Current Admin Phone Info
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = SomadhanOrangeLight.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            tint = SomadhanOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "বর্তমান অ্যাডমিন ফোন নম্বর",
                                fontSize = 11.sp,
                                color = SomadhanTextSecondary
                            )
                            Text(
                                text = if (currentSavedPhone.isNotBlank()) currentSavedPhone else "লোড হচ্ছে...",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SomadhanTextPrimary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider(color = SomadhanDivider, thickness = 0.5.dp)
                Spacer(modifier = Modifier.height(16.dp))

                // New Phone Input
                Text(
                    text = "নতুন ফোন নম্বর (ঐচ্ছিক)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = newPhoneInput,
                    onValueChange = { newPhoneInput = it },
                    placeholder = { Text("যেমন: 017XXXXXXXX (খালি রাখলে আগেরটাই থাকবে)", fontSize = 12.sp, color = SomadhanTextHint) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = SomadhanTextSecondary) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SomadhanOrange,
                        unfocusedBorderColor = SomadhanBorder
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Current Password (Required)
                Text(
                    text = "বর্তমান পাসওয়ার্ড (যাচাইয়ের জন্য আবশ্যক) *",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = currentPasswordInput,
                    onValueChange = { currentPasswordInput = it },
                    placeholder = { Text("বর্তমান অ্যাডমিন পাসওয়ার্ড লিখুন", fontSize = 12.sp, color = SomadhanTextHint) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SomadhanTextSecondary) },
                    trailingIcon = {
                        IconButton(onClick = { isCurrentPasswordVisible = !isCurrentPasswordVisible }) {
                            Icon(
                                imageVector = if (isCurrentPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = if (isCurrentPasswordVisible) "পাসওয়ার্ড লুকান" else "পাসওয়ার্ড দেখুন",
                                tint = SomadhanTextSecondary
                            )
                        }
                    },
                    visualTransformation = if (isCurrentPasswordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SomadhanOrange,
                        unfocusedBorderColor = SomadhanBorder
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                // New Password
                Text(
                    text = "নতুন পাসওয়ার্ড (ঐচ্ছিক)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = newPasswordInput,
                    onValueChange = { newPasswordInput = it },
                    placeholder = { Text("কমপক্ষে ৮ অক্ষরের নতুন পাসওয়ার্ড", fontSize = 12.sp, color = SomadhanTextHint) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SomadhanTextSecondary) },
                    trailingIcon = {
                        IconButton(onClick = { isNewPasswordVisible = !isNewPasswordVisible }) {
                            Icon(
                                imageVector = if (isNewPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = if (isNewPasswordVisible) "পাসওয়ার্ড লুকান" else "পাসওয়ার্ড দেখুন",
                                tint = SomadhanTextSecondary
                            )
                        }
                    },
                    visualTransformation = if (isNewPasswordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SomadhanOrange,
                        unfocusedBorderColor = SomadhanBorder
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Confirm New Password
                Text(
                    text = "নতুন পাসওয়ার্ড নিশ্চিত করুন",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = confirmPasswordInput,
                    onValueChange = { confirmPasswordInput = it },
                    placeholder = { Text("নতুন পাসওয়ার্ডটি পুনরায় লিখুন", fontSize = 12.sp, color = SomadhanTextHint) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = SomadhanTextSecondary) },
                    trailingIcon = {
                        IconButton(onClick = { isConfirmPasswordVisible = !isConfirmPasswordVisible }) {
                            Icon(
                                imageVector = if (isConfirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = if (isConfirmPasswordVisible) "পাসওয়ার্ড লুকান" else "পাসওয়ার্ড দেখুন",
                                tint = SomadhanTextSecondary
                            )
                        }
                    },
                    visualTransformation = if (isConfirmPasswordVisible) androidx.compose.ui.text.input.VisualTransformation.None else androidx.compose.ui.text.input.PasswordVisualTransformation(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SomadhanOrange,
                        unfocusedBorderColor = SomadhanBorder
                    )
                )

                if (statusMessage != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = statusMessage ?: "",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isErrorMessage) SomadhanError else SomadhanSuccess
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Save Button
                Button(
                    onClick = {
                        if (currentPasswordInput.isBlank()) {
                            statusMessage = "বর্তমান পাসওয়ার্ড প্রদান করা বাধ্যতামূলক।"
                            isErrorMessage = true
                            return@Button
                        }

                        if (newPhoneInput.isBlank() && newPasswordInput.isBlank()) {
                            statusMessage = "নতুন ফোন নম্বর বা নতুন পাসওয়ার্ডের অন্তত একটি প্রদান করুন।"
                            isErrorMessage = true
                            return@Button
                        }

                        if (newPasswordInput.isNotBlank()) {
                            if (newPasswordInput.length < 8) {
                                statusMessage = "নতুন পাসওয়ার্ড কমপক্ষে ৮ অক্ষরের হতে হবে।"
                                isErrorMessage = true
                                return@Button
                            }
                            if (newPasswordInput != confirmPasswordInput) {
                                statusMessage = "নতুন পাসওয়ার্ড এবং নিশ্চিতকরণ পাসওয়ার্ড মেলেনি।"
                                isErrorMessage = true
                                return@Button
                            }
                        }

                        isSaving = true
                        statusMessage = null

                        viewModel.adminUpdateCredentials(
                            newPhone = newPhoneInput,
                            currentPassword = currentPasswordInput,
                            newPassword = newPasswordInput
                        ) { success, msg ->
                            isSaving = false
                            statusMessage = msg
                            isErrorMessage = !success
                            if (success) {
                                currentPasswordInput = ""
                                newPasswordInput = ""
                                confirmPasswordInput = ""
                                newPhoneInput = ""
                                coroutineScope.launch {
                                    currentSavedPhone = com.example.data.security.AdminCredentials.getAdminPhone(context)
                                    isDefaultCredentials = com.example.data.security.AdminCredentials.isUsingDefaultCredentials(context)
                                }
                            }
                        }
                    },
                    enabled = !isSaving,
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(22.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "পরিবর্তন সংরক্ষণ করুন",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // a) Commission & Withdrawal Settings Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.MonetizationOn,
                        contentDescription = null,
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "কমিশন ও উইথড্রয়াল সেটিংস",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Commission Percent Field
                Text(
                    text = "প্ল্যাটফর্ম কমিশন হার (%)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = commissionInput,
                        onValueChange = { commissionInput = it },
                        placeholder = { Text("যেমন: 10.0", fontSize = 12.sp, color = SomadhanTextHint) },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val value = commissionInput.trim().toDoubleOrNull()
                            if (value != null && value >= 0.0) {
                                viewModel.adminUpdatePlatformSetting("commission_percent", commissionInput.trim())
                            } else {
                                viewModel.showToast("সঠিক সংখ্যা প্রদান করুন।")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("সংরক্ষণ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Min Withdrawal Amount Field
                Text(
                    text = "সর্বনিম্ন উত্তোলনের পরিমাণ (৳)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = minWithdrawalInput,
                        onValueChange = { minWithdrawalInput = it },
                        placeholder = { Text("যেমন: 100", fontSize = 12.sp, color = SomadhanTextHint) },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val value = minWithdrawalInput.trim().toDoubleOrNull()
                            if (value != null && value > 0.0) {
                                viewModel.adminUpdatePlatformSetting("min_withdrawal", minWithdrawalInput.trim())
                            } else {
                                viewModel.showToast("সঠিক সংখ্যা প্রদান করুন।")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("সংরক্ষণ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // b) Urgency Levels Card
        val urgencyList = remember(urgencyLevelsSetting) {
            urgencyLevelsSetting.split(",").map { it.trim() }.filter { it.isNotBlank() }
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Speed,
                        contentDescription = null,
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "জরুরি অবস্থা লেভেল",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "সমস্যা পোস্ট করার সময় ব্যবহারকারী এই লেভেলগুলো বেছে নিতে পারবেন:",
                    fontSize = 12.sp,
                    color = SomadhanTextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))

                // List of current urgency levels
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    urgencyList.forEachIndexed { index, level ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(SomadhanBg, RoundedCornerShape(8.dp))
                                .border(1.dp, SomadhanDivider, RoundedCornerShape(8.dp))
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(SomadhanOrange)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = level,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = SomadhanTextPrimary
                                )
                            }
                            IconButton(
                                onClick = {
                                    val updated = urgencyList.filterIndexed { i, _ -> i != index }
                                    if (updated.isNotEmpty()) {
                                        viewModel.adminUpdatePlatformSetting("urgency_levels", updated.joinToString(","))
                                    } else {
                                        viewModel.showToast("কমপক্ষে একটি লেভেল থাকা আবশ্যক।")
                                    }
                                },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "মুছুন",
                                    tint = SomadhanError,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Add new urgency level
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newUrgencyInput,
                        onValueChange = { newUrgencyInput = it },
                        placeholder = { Text("নতুন লেভেল নাম (যেমন: অতি জরুরি)", fontSize = 12.sp, color = SomadhanTextHint) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val trimmed = newUrgencyInput.trim()
                            if (trimmed.isNotBlank()) {
                                if (urgencyList.contains(trimmed)) {
                                    viewModel.showToast("এই লেভেলটি ইতিমধ্যে বিদ্যমান।")
                                } else {
                                    val updated = urgencyList + trimmed
                                    viewModel.adminUpdatePlatformSetting("urgency_levels", updated.joinToString(","))
                                    newUrgencyInput = ""
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("যোগ করুন", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // c) Maintenance Mode Card
        val isMaintenanceOn = maintenanceModeSetting == "true"
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(
                if (isMaintenanceOn) 1.5.dp else 1.dp,
                if (isMaintenanceOn) SomadhanError else SomadhanBorder
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isMaintenanceOn) Icons.Default.Warning else Icons.Default.Build,
                            contentDescription = null,
                            tint = if (isMaintenanceOn) SomadhanError else SomadhanOrange,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "মেইনটেন্যান্স মোড",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = if (isMaintenanceOn) SomadhanError else SomadhanTextPrimary
                        )
                    }
                    Switch(
                        checked = isMaintenanceOn,
                        onCheckedChange = { checked ->
                            viewModel.adminUpdatePlatformSetting("maintenance_mode", if (checked) "true" else "false")
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = SomadhanError,
                            uncheckedThumbColor = SomadhanTextSecondary,
                            uncheckedTrackColor = SomadhanDivider
                        )
                    )
                }

                if (isMaintenanceOn) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = SomadhanErrorLight.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = SomadhanError, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "⚠️ মেইনটেন্যান্স মোড সক্রিয় আছে! সাধারণ ব্যবহারকারীরা অ্যাপে রক্ষণাবেক্ষণ নোটিশ দেখতে পাবেন।",
                                fontSize = 12.sp,
                                color = SomadhanError,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "মেইনটেন্যান্স বার্তা",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = maintenanceMsgInput,
                    onValueChange = { maintenanceMsgInput = it },
                    placeholder = { Text("ব্যবহারকারীদের প্রদর্শনের বার্তা লিখুন...", fontSize = 12.sp, color = SomadhanTextHint) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SomadhanOrange,
                        unfocusedBorderColor = SomadhanBorder
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        if (maintenanceMsgInput.isNotBlank()) {
                            viewModel.adminUpdatePlatformSetting("maintenance_message", maintenanceMsgInput.trim())
                        } else {
                            viewModel.showToast("বার্তা খালি রাখা যাবে না।")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("সংরক্ষণ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // d) App Version Control Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.PhoneAndroid,
                        contentDescription = null,
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "অ্যাপ ভার্সন কন্ট্রোল",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "এই ভার্সনের নিচের অ্যাপে ব্যবহারকারীরা জোরপূর্বক আপডেট মেসেজ দেখবে।",
                    fontSize = 12.sp,
                    color = SomadhanTextSecondary,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "সর্বনিম্ন সমর্থিত ভার্সন কোড (Min App Version)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = minAppVersionInput,
                        onValueChange = { minAppVersionInput = it },
                        placeholder = { Text("যেমন: 1", fontSize = 12.sp, color = SomadhanTextHint) },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val v = minAppVersionInput.trim().toIntOrNull()
                            if (v != null && v >= 1) {
                                viewModel.adminUpdatePlatformSetting("min_app_version", minAppVersionInput.trim())
                            } else {
                                viewModel.showToast("সঠিক পূর্ণসংখ্যা প্রদান করুন (>= 1)।")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("সংরক্ষণ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // e) Physical Category Radius Range Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.NearMe,
                        contentDescription = null,
                        tint = SomadhanOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ফিজিক্যাল ক্যাটাগরি রেঞ্জ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "ফিজিক্যাল/লোকাল সার্ভিসের জন্য সলভারের সাথে সমস্যার সর্বোচ্চ দূরত্ব (কিমি)।",
                    fontSize = 12.sp,
                    color = SomadhanTextSecondary,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "ম্যাচিং রেডিয়াস (কিলোমিটার)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = SomadhanTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = physicalRadiusInput,
                        onValueChange = { physicalRadiusInput = it },
                        placeholder = { Text("যেমন: 10", fontSize = 12.sp, color = SomadhanTextHint) },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SomadhanOrange,
                            unfocusedBorderColor = SomadhanBorder
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val r = physicalRadiusInput.trim().toDoubleOrNull()
                            if (r != null && r > 0.0) {
                                viewModel.adminUpdatePlatformSetting("physical_category_radius_km", physicalRadiusInput.trim())
                            } else {
                                viewModel.showToast("সঠিক সংখ্যা প্রদান করুন (> 0)।")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SomadhanOrange),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("সংরক্ষণ", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Admin Session & Logout Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_session_logout_card"),
            colors = CardDefaults.cardColors(containerColor = SomadhanCardBg),
            border = androidx.compose.foundation.BorderStroke(1.dp, SomadhanBorder),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = null,
                        tint = SomadhanError,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "অ্যাডমিন সেশন ও লগআউট",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SomadhanTextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "অ্যাডমিন প্যানেল থেকে বের হতে এবং সেশন সমাপ্ত করতে নিচের বোতামে চাপুন।",
                    fontSize = 12.sp,
                    color = SomadhanTextSecondary,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { showLogoutConfirmationDialog = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SomadhanError,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("admin_settings_logout_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "লগআউট",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "অ্যাডমিন প্যানেল থেকে লগআউট করুন",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

