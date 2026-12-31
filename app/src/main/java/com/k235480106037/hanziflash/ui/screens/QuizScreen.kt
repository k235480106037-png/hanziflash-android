package com.k235480106037.hanziflash.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.k235480106037.hanziflash.model.VocabItem
import com.k235480106037.hanziflash.ui.theme.CardWhite
import com.k235480106037.hanziflash.ui.theme.CinnabarRed
import com.k235480106037.hanziflash.ui.theme.CinnabarSoft
import com.k235480106037.hanziflash.ui.theme.CreamBackground
import com.k235480106037.hanziflash.ui.theme.ErrorRed
import com.k235480106037.hanziflash.ui.theme.ErrorRedSoft
import com.k235480106037.hanziflash.ui.theme.LearnedGreen
import com.k235480106037.hanziflash.ui.theme.LearnedGreenSoft
import com.k235480106037.hanziflash.ui.theme.ReviewAmber
import com.k235480106037.hanziflash.ui.theme.SoftBorder
import com.k235480106037.hanziflash.ui.theme.TextMuted
import com.k235480106037.hanziflash.ui.theme.TextPrimary

private enum class QuizMode(val label: String, val description: String) {
    HANZI_TO_MEANING("Chữ Hán -> Nghĩa", "Nhìn chữ Hán, chọn nghĩa tiếng Việt đúng"),
    MEANING_TO_HANZI("Nghĩa -> Chữ Hán", "Đọc nghĩa tiếng Việt, chọn chữ Hán tương ứng")
}

private enum class QuizStage {
    CONFIG,
    IN_PROGRESS,
    RESULT
}

private data class QuizQuestion(
    val target: VocabItem,
    val options: List<VocabItem>
)

@Composable
fun QuizScreen(vocabList: List<VocabItem>) {
    var stage by remember { mutableStateOf(QuizStage.CONFIG) }
    var selectedMode by remember { mutableStateOf(QuizMode.HANZI_TO_MEANING) }
    var selectedCount by remember { mutableIntStateOf(5) }

    var questions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOptionId by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }

    val startQuiz: () -> Unit = {
        val count = selectedCount.coerceAtMost(vocabList.size)
        val pickedTargets = vocabList.shuffled().take(count)
        questions = pickedTargets.map { target ->
            val distractors = vocabList.filter { it.id != target.id }.shuffled().take(3)
            val options = (distractors + target).shuffled()
            QuizQuestion(target = target, options = options)
        }
        currentQuestionIndex = 0
        selectedOptionId = null
        score = 0
        stage = QuizStage.IN_PROGRESS
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (vocabList.size < 4) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                border = BorderStroke(1.dp, SoftBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Warning,
                        contentDescription = null,
                        tint = ReviewAmber,
                        modifier = Modifier.size(54.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Cần ít nhất 4 từ vựng để làm trắc nghiệm",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Hiện kho từ mới có ${vocabList.size} từ. Hãy vào tab Kho từ để thêm từ mới hoặc khôi phục dữ liệu mẫu.",
                        fontSize = 14.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }
            return@Column
        }

        when (stage) {
            QuizStage.CONFIG -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Quiz,
                                contentDescription = null,
                                tint = CinnabarRed,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Thiết lập bài trắc nghiệm",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = "Chọn chế độ kiểm tra",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        QuizMode.entries.forEach { mode ->
                            val isSelected = selectedMode == mode
                            Card(
                                onClick = { selectedMode = mode },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) CinnabarSoft.copy(alpha = 0.6f) else CreamBackground
                                ),
                                border = BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) CinnabarRed else SoftBorder
                                )
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = mode.label,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = if (isSelected) CinnabarRed else TextPrimary
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = mode.description,
                                        fontSize = 13.sp,
                                        color = TextMuted
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = "Số lượng câu hỏi",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            listOf(5, 10).forEach { count ->
                                FilterChip(
                                    selected = selectedCount == count,
                                    onClick = { selectedCount = count },
                                    label = {
                                        Text(
                                            text = "$count câu",
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = CinnabarRed,
                                        selectedLabelColor = CardWhite,
                                        containerColor = CreamBackground,
                                        labelColor = TextPrimary
                                    )
                                )
                            }
                        }

                        if (vocabList.size < selectedCount) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Lưu ý: Kho từ hiện có ${vocabList.size} từ nên bài thi sẽ gồm ${vocabList.size} câu.",
                                fontSize = 13.sp,
                                color = ReviewAmber
                            )
                        }

                        Spacer(modifier = Modifier.height(22.dp))
                        Button(
                            onClick = startQuiz,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CinnabarRed,
                                contentColor = CardWhite
                            )
                        ) {
                            Icon(imageVector = Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Bắt đầu làm bài",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            QuizStage.IN_PROGRESS -> {
                if (questions.isEmpty()) {
                    stage = QuizStage.CONFIG
                    return@Column
                }

                val question = questions[currentQuestionIndex]
                val isAnswered = selectedOptionId != null
                val progress = (currentQuestionIndex + 1).toFloat() / questions.size.toFloat()

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Câu ${currentQuestionIndex + 1} / ${questions.size}",
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontSize = 15.sp
                    )
                    Text(
                        text = "Điểm: $score",
                        fontWeight = FontWeight.Bold,
                        color = CinnabarRed,
                        fontSize = 15.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = CinnabarRed,
                    trackColor = CinnabarSoft
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Thẻ câu hỏi
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (selectedMode == QuizMode.HANZI_TO_MEANING) {
                                "Chọn nghĩa tiếng Việt đúng cho từ:"
                            } else {
                                "Chọn chữ Hán đúng cho nghĩa:"
                            },
                            fontSize = 14.sp,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = if (selectedMode == QuizMode.HANZI_TO_MEANING) {
                                question.target.hanzi
                            } else {
                                question.target.meaning
                            },
                            fontSize = if (selectedMode == QuizMode.HANZI_TO_MEANING) 48.sp else 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4 đáp án dạng thẻ lớn
                question.options.forEach { option ->
                    val isCorrectOption = option.id == question.target.id
                    val isSelectedOption = option.id == selectedOptionId

                    val containerColor: Color
                    val borderColor: Color
                    val textColor: Color

                    if (!isAnswered) {
                        containerColor = CardWhite
                        borderColor = SoftBorder
                        textColor = TextPrimary
                    } else if (isCorrectOption) {
                        containerColor = LearnedGreenSoft
                        borderColor = LearnedGreen
                        textColor = LearnedGreen
                    } else if (isSelectedOption) {
                        containerColor = ErrorRedSoft
                        borderColor = ErrorRed
                        textColor = ErrorRed
                    } else {
                        containerColor = CardWhite
                        borderColor = SoftBorder
                        textColor = TextMuted
                    }

                    Card(
                        onClick = {
                            if (!isAnswered) {
                                selectedOptionId = option.id
                                if (option.id == question.target.id) {
                                    score += 1
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = containerColor),
                        border = BorderStroke(1.5.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (selectedMode == QuizMode.HANZI_TO_MEANING) {
                                    option.meaning
                                } else {
                                    option.hanzi
                                },
                                fontSize = if (selectedMode == QuizMode.HANZI_TO_MEANING) 17.sp else 24.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = textColor,
                                modifier = Modifier.weight(1f)
                            )

                            if (isAnswered && isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Đáp án đúng",
                                    tint = LearnedGreen
                                )
                            }
                        }
                    }
                }

                // Khung giải thích sau khi chọn đáp án
                if (isAnswered) {
                    Spacer(modifier = Modifier.height(12.dp))
                    val isRight = selectedOptionId == question.target.id
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = if (isRight) LearnedGreenSoft.copy(alpha = 0.7f) else CinnabarSoft.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, if (isRight) LearnedGreen else CinnabarRed)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isRight) "Chính xác!" else "Chưa chính xác. Đáp án đúng là:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (isRight) LearnedGreen else CinnabarRed
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "${question.target.hanzi}  (${question.target.pinyin})",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Nghĩa: ${question.target.meaning}",
                                fontSize = 15.sp,
                                color = TextPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            if (currentQuestionIndex < questions.lastIndex) {
                                currentQuestionIndex += 1
                                selectedOptionId = null
                            } else {
                                stage = QuizStage.RESULT
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CinnabarRed,
                            contentColor = CardWhite
                        )
                    ) {
                        Text(
                            text = if (currentQuestionIndex < questions.lastIndex) "Câu tiếp theo" else "Xem kết quả",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            QuizStage.RESULT -> {
                val total = questions.size.coerceAtLeast(1)
                val percentage = (score * 100) / total
                val evaluation = when {
                    percentage >= 90 -> "Xuất sắc! Bạn ghi nhớ từ vựng rất chắc chắn."
                    percentage >= 70 -> "Khá tốt! Hãy ôn thêm một chút để đạt điểm tuyệt đối."
                    percentage >= 50 -> "Đạt yêu cầu! Bạn nên lật lại thẻ học các từ còn quên."
                    else -> "Cần cố gắng thêm! Hãy ôn lại ở tab Thẻ học nhé."
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = CinnabarRed,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Hoàn thành bài kiểm tra!",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = CinnabarSoft
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 28.dp, vertical = 16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "$score / $total câu đúng",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CinnabarRed
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Tỷ lệ chính xác: $percentage%",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = evaluation,
                            fontSize = 15.sp,
                            color = TextMuted,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { stage = QuizStage.CONFIG },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, CinnabarRed)
                            ) {
                                Text("Về cấu hình", color = CinnabarRed, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = startQuiz,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CinnabarRed,
                                    contentColor = CardWhite
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Làm lại", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}