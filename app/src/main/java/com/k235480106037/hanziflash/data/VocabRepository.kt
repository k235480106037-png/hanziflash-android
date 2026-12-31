package com.k235480106037.hanziflash.data

import android.content.Context
import com.k235480106037.hanziflash.model.VocabItem
import org.json.JSONArray
import org.json.JSONObject

class VocabRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadVocabList(): List<VocabItem> {
        val isInitialized = prefs.getBoolean(KEY_INITIALIZED, false)
        val rawJson = prefs.getString(KEY_VOCAB_LIST, null)

        if (!isInitialized || rawJson.isNullOrBlank()) {
            val samples = getSampleVocabList()
            saveVocabList(samples)
            prefs.edit().putBoolean(KEY_INITIALIZED, true).apply()
            return samples
        }

        return parseJsonToList(rawJson)
    }

    fun saveVocabList(list: List<VocabItem>) {
        val jsonArray = JSONArray()
        list.forEach { item ->
            val obj = JSONObject().apply {
                put("id", item.id)
                put("hanzi", item.hanzi)
                put("pinyin", item.pinyin)
                put("meaning", item.meaning)
                put("exampleHanzi", item.exampleHanzi)
                put("examplePinyin", item.examplePinyin)
                put("exampleMeaning", item.exampleMeaning)
                put("category", item.category)
                put("isLearned", item.isLearned)
            }
            jsonArray.put(obj)
        }
        prefs.edit()
            .putString(KEY_VOCAB_LIST, jsonArray.toString())
            .putBoolean(KEY_INITIALIZED, true)
            .apply()
    }

    fun restoreSampleData(): List<VocabItem> {
        val samples = getSampleVocabList()
        saveVocabList(samples)
        return samples
    }

    private fun parseJsonToList(rawJson: String): List<VocabItem> {
        val result = mutableListOf<VocabItem>()
        try {
            val jsonArray = JSONArray(rawJson)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                result.add(
                    VocabItem(
                        id = obj.optString("id", "vocab_$i"),
                        hanzi = obj.optString("hanzi", ""),
                        pinyin = obj.optString("pinyin", ""),
                        meaning = obj.optString("meaning", ""),
                        exampleHanzi = obj.optString("exampleHanzi", ""),
                        examplePinyin = obj.optString("examplePinyin", ""),
                        exampleMeaning = obj.optString("exampleMeaning", ""),
                        category = obj.optString("category", "Đời sống"),
                        isLearned = obj.optBoolean("isLearned", false)
                    )
                )
            }
        } catch (_: Exception) {
            val fallback = getSampleVocabList()
            saveVocabList(fallback)
            return fallback
        }
        return result
    }

    fun getSampleVocabList(): List<VocabItem> = listOf(
        // Chủ đề: Chào hỏi (7 từ)
        VocabItem(
            id = "sample_1",
            hanzi = "你好",
            pinyin = "nǐ hǎo",
            meaning = "Xin chào",
            exampleHanzi = "你好，很高兴认识你！",
            examplePinyin = "Nǐ hǎo, hěn gāoxìng rènshi nǐ!",
            exampleMeaning = "Xin chào, rất vui được làm quen với bạn!",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_2",
            hanzi = "谢谢",
            pinyin = "xièxie",
            meaning = "Cảm ơn",
            exampleHanzi = "谢谢你的帮助。",
            examplePinyin = "Xièxie nǐ de bāngzhù.",
            exampleMeaning = "Cảm ơn sự giúp đỡ của bạn.",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_3",
            hanzi = "不客气",
            pinyin = "bú kèqi",
            meaning = "Không có gì / Đừng khách sáo",
            exampleHanzi = "不客气，这是我应该做的。",
            examplePinyin = "Bú kèqi, zhè shì wǒ yīnggāi zuò de.",
            exampleMeaning = "Đừng khách sáo, đây là việc tôi nên làm.",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_4",
            hanzi = "对不起",
            pinyin = "duìbuqǐ",
            meaning = "Xin lỗi",
            exampleHanzi = "对不起，我来晚了。",
            examplePinyin = "Duìbuqǐ, wǒ lái wǎn le.",
            exampleMeaning = "Xin lỗi, tôi đến muộn rồi.",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_5",
            hanzi = "没关系",
            pinyin = "méi guānxi",
            meaning = "Không sao đâu",
            exampleHanzi = "没关系，下次早点来就好。",
            examplePinyin = "Méi guānxi, xià cì zǎodiǎn lái jiù hǎo.",
            exampleMeaning = "Không sao đâu, lần sau đến sớm hơn chút là được.",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_6",
            hanzi = "再见",
            pinyin = "zàijiàn",
            meaning = "Tạm biệt",
            exampleHanzi = "老师再见，明天见！",
            examplePinyin = "Lǎoshī zàijiàn, míngtiān jiàn!",
            exampleMeaning = "Tạm biệt thầy cô, hẹn gặp ngày mai!",
            category = "Chào hỏi",
            isLearned = false
        ),
        VocabItem(
            id = "sample_7",
            hanzi = "请问",
            pinyin = "qǐngwèn",
            meaning = "Xin hỏi",
            exampleHanzi = "请问，图书馆在哪里？",
            examplePinyin = "Qǐngwèn, túshūguǎn zài nǎlǐ?",
            exampleMeaning = "Xin hỏi, thư viện ở đâu vậy ạ?",
            category = "Chào hỏi",
            isLearned = false
        ),

        // Chủ đề: Số đếm & Thời gian (6 từ)
        VocabItem(
            id = "sample_8",
            hanzi = "一",
            pinyin = "yī",
            meaning = "Một (số 1)",
            exampleHanzi = "我买了一本书。",
            examplePinyin = "Wǒ mǎi le yì běn shū.",
            exampleMeaning = "Tôi đã mua một quyển sách.",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),
        VocabItem(
            id = "sample_9",
            hanzi = "二",
            pinyin = "èr",
            meaning = "Hai (số 2)",
            exampleHanzi = "现在是二月。",
            examplePinyin = "Xiànzài shì èr yuè.",
            exampleMeaning = "Bây giờ là tháng Hai.",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),
        VocabItem(
            id = "sample_10",
            hanzi = "十",
            pinyin = "shí",
            meaning = "Mười (số 10)",
            exampleHanzi = "我每天学习十个生词。",
            examplePinyin = "Wǒ měitiān xuéxí shí gè shēngcí.",
            exampleMeaning = "Mỗi ngày tôi học mười từ mới.",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),
        VocabItem(
            id = "sample_11",
            hanzi = "今天",
            pinyin = "jīntiān",
            meaning = "Hôm nay",
            exampleHanzi = "今天天气很好。",
            examplePinyin = "Jīntiān tiānqì hěn hǎo.",
            exampleMeaning = "Hôm nay thời tiết rất đẹp.",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),
        VocabItem(
            id = "sample_12",
            hanzi = "明天",
            pinyin = "míngtiān",
            meaning = "Ngày mai",
            exampleHanzi = "明天我们有汉语课。",
            examplePinyin = "Míngtiān wǒmen yǒu Hànyǔ kè.",
            exampleMeaning = "Ngày mai chúng tôi có tiết tiếng Trung.",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),
        VocabItem(
            id = "sample_13",
            hanzi = "现在",
            pinyin = "xiànzài",
            meaning = "Bây giờ",
            exampleHanzi = "现在几点了？",
            examplePinyin = "Xiànzài jǐ diǎn le?",
            exampleMeaning = "Bây giờ là mấy giờ rồi?",
            category = "Số đếm & Thời gian",
            isLearned = false
        ),

        // Chủ đề: Đời sống (7 từ)
        VocabItem(
            id = "sample_14",
            hanzi = "喝水",
            pinyin = "hē shuǐ",
            meaning = "Uống nước",
            exampleHanzi = "请多喝水，注意休息。",
            examplePinyin = "Qǐng duō hē shuǐ, zhùyì xiūxi.",
            exampleMeaning = "Hãy uống nhiều nước và chú ý nghỉ ngơi.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_15",
            hanzi = "吃饭",
            pinyin = "chī fàn",
            meaning = "Ăn cơm",
            exampleHanzi = "中午十二点我去吃饭。",
            examplePinyin = "Zhōngwǔ shí'èr diǎn wǒ qù chī fàn.",
            exampleMeaning = "Mười hai giờ trưa tôi đi ăn cơm.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_16",
            hanzi = "学习",
            pinyin = "xuéxí",
            meaning = "Học tập",
            exampleHanzi = "我喜欢学习中文。",
            examplePinyin = "Wǒ xǐhuan xuéxí Zhōngwén.",
            exampleMeaning = "Tôi thích học tiếng Trung.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_17",
            hanzi = "工作",
            pinyin = "gōngzuò",
            meaning = "Công việc / Làm việc",
            exampleHanzi = "他在一家医院工作。",
            examplePinyin = "Tā zài yì jiā yīyuàn gōngzuò.",
            exampleMeaning = "Anh ấy làm việc tại một bệnh viện.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_18",
            hanzi = "朋友",
            pinyin = "péngyou",
            meaning = "Bạn bè",
            exampleHanzi = "他是我的好朋友。",
            examplePinyin = "Tā shì wǒ de hǎo péngyou.",
            exampleMeaning = "Cậu ấy là bạn thân của tôi.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_19",
            hanzi = "喜欢",
            pinyin = "xǐhuan",
            meaning = "Thích",
            exampleHanzi = "我很喜欢喝茶。",
            examplePinyin = "Wǒ hěn xǐhuan hē chá.",
            exampleMeaning = "Tôi rất thích uống trà.",
            category = "Đời sống",
            isLearned = false
        ),
        VocabItem(
            id = "sample_20",
            hanzi = "老师",
            pinyin = "lǎoshī",
            meaning = "Giáo viên / Thầy cô",
            exampleHanzi = "我们的中文老师很热情。",
            examplePinyin = "Wǒmen de Zhōngwén lǎoshī hěn rèqíng.",
            exampleMeaning = "Giáo viên tiếng Trung của chúng tôi rất nhiệt tình.",
            category = "Đời sống",
            isLearned = false
        )
    )

    companion object {
        private const val PREFS_NAME = "hanziflash_prefs"
        private const val KEY_VOCAB_LIST = "vocab_list_json"
        private const val KEY_INITIALIZED = "vocab_initialized"
        val DEFAULT_CATEGORIES = listOf("Chào hỏi", "Số đếm & Thời gian", "Đời sống")
    }
}