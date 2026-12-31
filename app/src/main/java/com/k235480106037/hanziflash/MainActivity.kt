package com.k235480106037.hanziflash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.k235480106037.hanziflash.data.VocabRepository
import com.k235480106037.hanziflash.model.VocabItem
import com.k235480106037.hanziflash.ui.screens.FlashcardScreen
import com.k235480106037.hanziflash.ui.screens.QuizScreen
import com.k235480106037.hanziflash.ui.screens.VocabListScreen
import com.k235480106037.hanziflash.ui.theme.CardWhite
import com.k235480106037.hanziflash.ui.theme.CinnabarRed
import com.k235480106037.hanziflash.ui.theme.CinnabarSoft
import com.k235480106037.hanziflash.ui.theme.CreamBackground
import com.k235480106037.hanziflash.ui.theme.HanziFlashTheme
import com.k235480106037.hanziflash.ui.theme.TextMuted

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HanziFlashTheme {
                HanziFlashApp()
            }
        }
    }
}

private data class BottomNavTab(
    val title: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HanziFlashApp() {
    val context = LocalContext.current
    val repository = remember { VocabRepository(context) }
    var vocabList by remember { mutableStateOf(repository.loadVocabList()) }
    var selectedTab by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        BottomNavTab(title = "Thẻ học", icon = Icons.Filled.Style),
        BottomNavTab(title = "Trắc nghiệm", icon = Icons.Filled.Quiz),
        BottomNavTab(title = "Kho từ", icon = Icons.Filled.MenuBook)
    )

    val updateVocabList: (List<VocabItem>) -> Unit = { updated ->
        vocabList = updated
        repository.saveVocabList(updated)
    }

    Scaffold(
        containerColor = CreamBackground,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = when (selectedTab) {
                            0 -> "HanziFlash • Thẻ học"
                            1 -> "HanziFlash • Trắc nghiệm"
                            else -> "HanziFlash • Kho từ"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = CinnabarRed,
                    titleContentColor = CardWhite
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = CardWhite
            ) {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title
                            )
                        },
                        label = {
                            Text(
                                text = tab.title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = CinnabarRed,
                            selectedTextColor = CinnabarRed,
                            indicatorColor = CinnabarSoft,
                            unselectedIconColor = TextMuted,
                            unselectedTextColor = TextMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> FlashcardScreen(
                    vocabList = vocabList,
                    onUpdateLearned = { itemId, isLearned ->
                        val updated = vocabList.map { item ->
                            if (item.id == itemId) item.copy(isLearned = isLearned) else item
                        }
                        updateVocabList(updated)
                    }
                )

                1 -> QuizScreen(
                    vocabList = vocabList
                )

                2 -> VocabListScreen(
                    vocabList = vocabList,
                    onAddVocab = { newItem ->
                        updateVocabList(listOf(newItem) + vocabList)
                    },
                    onUpdateVocab = { editedItem ->
                        val updated = vocabList.map { item ->
                            if (item.id == editedItem.id) editedItem else item
                        }
                        updateVocabList(updated)
                    },
                    onDeleteVocab = { itemId ->
                        updateVocabList(vocabList.filterNot { it.id == itemId })
                    },
                    onToggleLearned = { itemId ->
                        val updated = vocabList.map { item ->
                            if (item.id == itemId) item.copy(isLearned = !item.isLearned) else item
                        }
                        updateVocabList(updated)
                    },
                    onResetProgress = {
                        val updated = vocabList.map { it.copy(isLearned = false) }
                        updateVocabList(updated)
                    },
                    onRestoreSamples = {
                        vocabList = repository.restoreSampleData()
                    }
                )
            }
        }
    }
}