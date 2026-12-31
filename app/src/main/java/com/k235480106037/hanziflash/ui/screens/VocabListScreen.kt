package com.k235480106037.hanziflash.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.k235480106037.hanziflash.data.VocabRepository
import com.k235480106037.hanziflash.model.VocabItem
import com.k235480106037.hanziflash.ui.theme.CardWhite
import com.k235480106037.hanziflash.ui.theme.CinnabarRed
import com.k235480106037.hanziflash.ui.theme.CinnabarSoft
import com.k235480106037.hanziflash.ui.theme.CreamBackground
import com.k235480106037.hanziflash.ui.theme.ErrorRed
import com.k235480106037.hanziflash.ui.theme.LearnedGreen
import com.k235480106037.hanziflash.ui.theme.SoftBorder
import com.k235480106037.hanziflash.ui.theme.TextMuted
import com.k235480106037.hanziflash.ui.theme.TextPrimary
import java.util.UUID

@Composable
fun VocabListScreen(
    vocabList: List<VocabItem>,
    onAddVocab: (VocabItem) -> Unit,
    onUpdateVocab: (VocabItem) -> Unit,
    onDeleteVocab: (String) -> Unit,
    onToggleLearned: (String) -> Unit,
    onResetProgress: () -> Unit,
    onRestoreSamples: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<VocabItem?>(null) }
    var deletingItem by remember { mutableStateOf<VocabItem?>(null) }
    var showResetConfirm by remember { mutableStateOf(false) }
    var showRestoreConfirm by remember { mutableStateOf(false) }

    val filteredList = remember(vocabList, searchQuery) {
        val query = searchQuery.trim().lowercase()
        if (query.isEmpty()) {
            vocabList
        } else {
            vocabList.filter { item ->
                item.hanzi.lowercase().contains(query) ||
                        item.pinyin.lowercase().contains(query) ||
                        item.meaning.lowercase().contains(query) ||
                        item.category.lowercase().contains(query)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Ô tìm kiếm thời gian thực
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Tìm theo chữ Hán, Pinyin hoặc nghĩa...") },
                leadingIcon = {
                    Icon(imageVector = Icons.Filled.Search, contentDescription = null, tint = CinnabarRed)
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(imageVector = Icons.Filled.Close, contentDescription = "Xóa tìm kiếm")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardWhite,
                    unfocusedContainerColor = CardWhite,
                    focusedBorderColor = CinnabarRed,
                    unfocusedBorderColor = SoftBorder
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Hàng nút Đặt lại tiến độ & Khôi phục dữ liệu mẫu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { showResetConfirm = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SoftBorder),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.RestartAlt,
                        contentDescription = null,
                        tint = TextPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Đặt lại tiến độ",
                        fontSize = 12.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.Medium
                    )
                }

                OutlinedButton(
                    onClick = { showRestoreConfirm = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, CinnabarRed.copy(alpha = 0.5f)),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Restore,
                        contentDescription = null,
                        tint = CinnabarRed,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Khôi phục dữ liệu mẫu",
                        fontSize = 12.sp,
                        color = CinnabarRed,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Hiển thị ${filteredList.size} / ${vocabList.size} từ vựng",
                fontSize = 13.sp,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 72.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Không tìm thấy từ vựng phù hợp.\nBấm nút (+) để thêm từ mới.",
                        fontSize = 15.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 84.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredList, key = { it.id }) { item ->
                        VocabRowCard(
                            item = item,
                            onToggleLearned = { onToggleLearned(item.id) },
                            onEdit = { editingItem = item },
                            onDelete = { deletingItem = item }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp),
            containerColor = CinnabarRed,
            contentColor = CardWhite
        ) {
            Icon(imageVector = Icons.Filled.Add, contentDescription = "Thêm từ mới")
        }
    }

    if (showAddDialog) {
        VocabFormDialog(
            title = "Thêm từ vựng mới",
            initialItem = null,
            onDismiss = { showAddDialog = false },
            onSave = { hanzi, pinyin, meaning, exHanzi, exPinyin, exMeaning, category ->
                val newItem = VocabItem(
                    id = "custom_${UUID.randomUUID()}",
                    hanzi = hanzi,
                    pinyin = pinyin,
                    meaning = meaning,
                    exampleHanzi = exHanzi,
                    examplePinyin = exPinyin,
                    exampleMeaning = exMeaning,
                    category = category,
                    isLearned = false
                )
                onAddVocab(newItem)
                showAddDialog = false
            }
        )
    }

    editingItem?.let { current ->
        VocabFormDialog(
            title = "Chỉnh sửa từ vựng",
            initialItem = current,
            onDismiss = { editingItem = null },
            onSave = { hanzi, pinyin, meaning, exHanzi, exPinyin, exMeaning, category ->
                onUpdateVocab(
                    current.copy(
                        hanzi = hanzi,
                        pinyin = pinyin,
                        meaning = meaning,
                        exampleHanzi = exHanzi,
                        examplePinyin = exPinyin,
                        exampleMeaning = exMeaning,
                        category = category
                    )
                )
                editingItem = null
            }
        )
    }

    deletingItem?.let { target ->
        AlertDialog(
            onDismissRequest = { deletingItem = null },
            title = { Text("Xác nhận xóa từ", fontWeight = FontWeight.Bold) },
            text = {
                Text("Bạn có chắc chắn muốn xóa từ \"${target.hanzi} (${target.meaning})\" khỏi kho từ không?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteVocab(target.id)
                        deletingItem = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) {
                    Text("Xóa")
                }
            },
            dismissButton = {
                TextButton(onClick = { deletingItem = null }) {
                    Text("Hủy", color = TextMuted)
                }
            }
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Đặt lại tiến độ", fontWeight = FontWeight.Bold) },
            text = {
                Text("Toàn bộ từ vựng sẽ được đánh dấu lại thành \"Cần ôn\". Bạn có muốn tiếp tục không?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CinnabarRed)
                ) {
                    Text("Đồng ý")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Hủy", color = TextMuted)
                }
            }
        )
    }

    if (showRestoreConfirm) {
        AlertDialog(
            onDismissRequest = { showRestoreConfirm = false },
            title = { Text("Khôi phục dữ liệu mẫu", fontWeight = FontWeight.Bold) },
            text = {
                Text("Kho từ sẽ được khôi phục về 20 từ vựng mẫu ban đầu. Các thay đổi cá nhân sẽ bị thay thế.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onRestoreSamples()
                        showRestoreConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CinnabarRed)
                ) {
                    Text("Khôi phục")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRestoreConfirm = false }) {
                    Text("Hủy", color = TextMuted)
                }
            }
        )
    }
}

@Composable
private fun VocabRowCard(
    item: VocabItem,
    onToggleLearned: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, SoftBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggleLearned) {
                Icon(
                    imageVector = if (item.isLearned) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = if (item.isLearned) "Đã thuộc" else "Chưa thuộc",
                    tint = if (item.isLearned) LearnedGreen else TextMuted
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.hanzi,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.pinyin,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = CinnabarRed
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = item.meaning,
                    fontSize = 15.sp,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = CinnabarSoft
                ) {
                    Text(
                        text = item.category,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CinnabarRed,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
            }

            IconButton(onClick = onEdit) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Sửa",
                    tint = TextMuted
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Xóa",
                    tint = ErrorRed
                )
            }
        }
    }
}

@Composable
private fun VocabFormDialog(
    title: String,
    initialItem: VocabItem?,
    onDismiss: () -> Unit,
    onSave: (
        hanzi: String,
        pinyin: String,
        meaning: String,
        exampleHanzi: String,
        examplePinyin: String,
        exampleMeaning: String,
        category: String
    ) -> Unit
) {
    var hanzi by remember { mutableStateOf(initialItem?.hanzi ?: "") }
    var pinyin by remember { mutableStateOf(initialItem?.pinyin ?: "") }
    var meaning by remember { mutableStateOf(initialItem?.meaning ?: "") }
    var exampleHanzi by remember { mutableStateOf(initialItem?.exampleHanzi ?: "") }
    var examplePinyin by remember { mutableStateOf(initialItem?.examplePinyin ?: "") }
    var exampleMeaning by remember { mutableStateOf(initialItem?.exampleMeaning ?: "") }
    var category by remember { mutableStateOf(initialItem?.category ?: "Đời sống") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = hanzi,
                    onValueChange = {
                        hanzi = it
                        errorMessage = null
                    },
                    label = { Text("Chữ Hán *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = pinyin,
                    onValueChange = {
                        pinyin = it
                        errorMessage = null
                    },
                    label = { Text("Pinyin *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = meaning,
                    onValueChange = {
                        meaning = it
                        errorMessage = null
                    },
                    label = { Text("Nghĩa tiếng Việt *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Chủ đề (tùy chọn)",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    VocabRepository.DEFAULT_CATEGORIES.forEach { preset ->
                        FilterChip(
                            selected = category == preset,
                            onClick = { category = preset },
                            label = { Text(preset, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CinnabarRed,
                                selectedLabelColor = CardWhite
                            )
                        )
                    }
                }
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Tên chủ đề") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = exampleHanzi,
                    onValueChange = { exampleHanzi = it },
                    label = { Text("Ví dụ chữ Hán (tùy chọn)") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = examplePinyin,
                    onValueChange = { examplePinyin = it },
                    label = { Text("Ví dụ Pinyin (tùy chọn)") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = exampleMeaning,
                    onValueChange = { exampleMeaning = it },
                    label = { Text("Dịch câu ví dụ (tùy chọn)") },
                    modifier = Modifier.fillMaxWidth()
                )

                errorMessage?.let {
                    Text(
                        text = it,
                        color = ErrorRed,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val h = hanzi.trim()
                    val p = pinyin.trim()
                    val m = meaning.trim()
                    val cat = category.trim().ifEmpty { "Đời sống" }
                    if (h.isEmpty() || p.isEmpty() || m.isEmpty()) {
                        errorMessage = "Vui lòng nhập đầy đủ Chữ Hán, Pinyin và Nghĩa tiếng Việt."
                    } else {
                        onSave(
                            h,
                            p,
                            m,
                            exampleHanzi.trim(),
                            examplePinyin.trim(),
                            exampleMeaning.trim(),
                            cat
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CinnabarRed)
            ) {
                Text("Lưu")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Hủy", color = TextMuted)
            }
        }
    )
}