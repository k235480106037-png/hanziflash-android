package com.k235480106037.hanziflash.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.k235480106037.hanziflash.model.VocabItem
import com.k235480106037.hanziflash.ui.theme.CardWhite
import com.k235480106037.hanziflash.ui.theme.CinnabarRed
import com.k235480106037.hanziflash.ui.theme.CinnabarSoft
import com.k235480106037.hanziflash.ui.theme.CreamBackground
import com.k235480106037.hanziflash.ui.theme.LearnedGreen
import com.k235480106037.hanziflash.ui.theme.LearnedGreenSoft
import com.k235480106037.hanziflash.ui.theme.ReviewAmber
import com.k235480106037.hanziflash.ui.theme.ReviewAmberSoft
import com.k235480106037.hanziflash.ui.theme.SoftBorder
import com.k235480106037.hanziflash.ui.theme.TextMuted
import com.k235480106037.hanziflash.ui.theme.TextPrimary

private enum class StatusFilter(val label: String) {
    ALL("Tất cả"),
    NEED_REVIEW("Cần ôn"),
    LEARNED("Đã thuộc")
}

@Composable
fun FlashcardScreen(
    vocabList: List<VocabItem>,
    onUpdateLearned: (String, Boolean) -> Unit
) {
    var statusFilter by remember { mutableStateOf(StatusFilter.ALL) }
    var selectedCategory by remember { mutableStateOf("Tất cả chủ đề") }
    var currentIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var showPinyinHint by remember { mutableStateOf(true) }

    val categories = remember(vocabList) {
        listOf("Tất cả chủ đề") + vocabList.map { it.category }.distinct()
    }

    val filteredList = remember(vocabList, statusFilter, selectedCategory) {
        vocabList.filter { item ->
            val matchStatus = when (statusFilter) {
                StatusFilter.ALL -> true
                StatusFilter.NEED_REVIEW -> !item.isLearned
                StatusFilter.LEARNED -> item.isLearned
            }
            val matchCategory = selectedCategory == "Tất cả chủ đề" || item.category == selectedCategory
            matchStatus && matchCategory
        }
    }

    LaunchedEffect(filteredList.size, statusFilter, selectedCategory) {
        if (filteredList.isEmpty()) {
            currentIndex = 0
            isFlipped = false
        } else if (currentIndex >= filteredList.size) {
            currentIndex = filteredList.lastIndex
            isFlipped = false
        }
    }

    val totalCount = vocabList.size
    val learnedCount = vocabList.count { it.isLearned }
    val progressRatio = if (totalCount > 0) learnedCount.toFloat() / totalCount.toFloat() else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Thanh tiến độ học tập
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            border = BorderStroke(1.dp, SoftBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Tiến độ ghi nhớ",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = TextMuted
                    )
                    Text(
                        text = "Đã thuộc $learnedCount / $totalCount từ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = CinnabarRed
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progressRatio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    color = CinnabarRed,
                    trackColor = CinnabarSoft
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Bộ lọc trạng thái
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatusFilter.entries.forEach { filter ->
                FilterChip(
                    selected = statusFilter == filter,
                    onClick = {
                        statusFilter = filter
                        currentIndex = 0
                        isFlipped = false
                    },
                    label = { Text(filter.label, fontWeight = FontWeight.Medium) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = CinnabarRed,
                        selectedLabelColor = CardWhite,
                        containerColor = CardWhite,
                        labelColor = TextPrimary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = statusFilter == filter,
                        borderColor = SoftBorder
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Bộ lọc theo chủ đề
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                        currentIndex = 0
                        isFlipped = false
                    },
                    label = { Text(category, fontSize = 13.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = CinnabarSoft,
                        selectedLabelColor = CinnabarRed,
                        containerColor = CardWhite,
                        labelColor = TextMuted
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selectedCategory == category,
                        borderColor = SoftBorder
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (filteredList.isEmpty()) {
            // Thông báo thân thiện khi bộ lọc trống
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                border = BorderStroke(1.dp, SoftBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Style,
                        contentDescription = null,
                        tint = CinnabarRed,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Không có thẻ nào phù hợp",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Hãy thử chọn trạng thái hoặc chủ đề khác, hoặc thêm từ mới ở tab Kho từ.",
                        fontSize = 14.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedButton(
                        onClick = {
                            statusFilter = StatusFilter.ALL
                            selectedCategory = "Tất cả chủ đề"
                        },
                        border = BorderStroke(1.dp, CinnabarRed)
                    ) {
                        Text("Xem tất cả thẻ", color = CinnabarRed)
                    }
                }
            }
        } else {
            val safeIndex = currentIndex.coerceIn(0, filteredList.lastIndex)
            val currentItem = filteredList[safeIndex]

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Thẻ ${safeIndex + 1} / ${filteredList.size}",
                    fontWeight = FontWeight.SemiBold,
                    color = TextMuted,
                    fontSize = 14.sp
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (currentItem.isLearned) LearnedGreenSoft else ReviewAmberSoft
                ) {
                    Text(
                        text = if (currentItem.isLearned) "Đã thuộc" else "Cần ôn",
                        color = if (currentItem.isLearned) LearnedGreen else ReviewAmber,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Thẻ Flashcard có hiệu ứng lật 3D
            FlippableFlashcard(
                item = currentItem,
                isFlipped = isFlipped,
                showPinyinHint = showPinyinHint,
                onTogglePinyinHint = { showPinyinHint = it },
                onFlip = { isFlipped = !isFlipped }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Nút điều hướng Trước / Sau
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        isFlipped = false
                        currentIndex = if (safeIndex > 0) safeIndex - 1 else filteredList.lastIndex
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = TextPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Trước", color = TextPrimary, fontWeight = FontWeight.SemiBold)
                }

                OutlinedButton(
                    onClick = {
                        isFlipped = false
                        currentIndex = if (safeIndex < filteredList.lastIndex) safeIndex + 1 else 0
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    Text("Sau", color = TextPrimary, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Nút đánh dấu Cần ôn lại / Đã thuộc
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        onUpdateLearned(currentItem.id, false)
                        isFlipped = false
                        if (safeIndex < filteredList.lastIndex && statusFilter != StatusFilter.LEARNED) {
                            currentIndex = safeIndex + 1
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ReviewAmberSoft,
                        contentColor = ReviewAmber
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Cần ôn lại", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        onUpdateLearned(currentItem.id, true)
                        isFlipped = false
                        if (safeIndex < filteredList.lastIndex && statusFilter != StatusFilter.NEED_REVIEW) {
                            currentIndex = safeIndex + 1
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LearnedGreen,
                        contentColor = CardWhite
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Đã thuộc", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun FlippableFlashcard(
    item: VocabItem,
    isFlipped: Boolean,
    showPinyinHint: Boolean,
    onTogglePinyinHint: (Boolean) -> Unit,
    onFlip: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "flashcard_flip"
    )
    val density = LocalDensity.current.density

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clickable { onFlip() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.5.dp, if (isFlipped) CinnabarRed.copy(alpha = 0.45f) else SoftBorder)
    ) {
        if (rotation <= 90f) {
            // Mặt trước
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = CinnabarSoft,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.category,
                            color = CinnabarRed,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onTogglePinyinHint(!showPinyinHint) }
                            .padding(horizontal = 4.dp)
                    ) {
                        Text(
                            text = "Gợi ý Pinyin",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Switch(
                            checked = showPinyinHint,
                            onCheckedChange = onTogglePinyinHint,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CardWhite,
                                checkedTrackColor = CinnabarRed
                            )
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = item.hanzi,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    if (showPinyinHint) {
                        Text(
                            text = item.pinyin,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Medium,
                            color = CinnabarRed
                        )
                    } else {
                        Text(
                            text = "••••••",
                            fontSize = 20.sp,
                            color = TextMuted.copy(alpha = 0.5f)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Flip,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Chạm vào thẻ để xem nghĩa & ví dụ",
                        fontSize = 13.sp,
                        color = TextMuted
                    )
                }
            }
        } else {
            // Mặt sau (xoay 180 độ để chữ hiển thị thuận chiều)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = item.hanzi,
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.pinyin,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CinnabarRed
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.meaning,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                }

                HorizontalDivider(color = SoftBorder)

                // Khung câu ví dụ
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFFFF5F2),
                    border = BorderStroke(1.dp, CinnabarSoft)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Câu ví dụ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CinnabarRed
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        if (item.exampleHanzi.isNotBlank()) {
                            Text(
                                text = item.exampleHanzi,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            if (item.examplePinyin.isNotBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.examplePinyin,
                                    fontSize = 13.sp,
                                    color = CinnabarRed
                                )
                            }
                            if (item.exampleMeaning.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.exampleMeaning,
                                    fontSize = 14.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = TextMuted
                                )
                            }
                        } else {
                            Text(
                                text = "Chưa có câu ví dụ cho từ này.",
                                fontSize = 14.sp,
                                fontStyle = FontStyle.Italic,
                                color = TextMuted
                            )
                        }
                    }
                }

                Text(
                    text = "Chạm để lật lại mặt trước",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
        }
    }
}