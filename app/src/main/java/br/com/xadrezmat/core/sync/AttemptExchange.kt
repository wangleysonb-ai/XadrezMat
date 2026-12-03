package br.com.xadrezmat.core.sync

import br.com.xadrezmat.core.database.MathAttemptEntity
import org.json.JSONArray
import org.json.JSONObject

/** Portable, pseudonymous math-attempt exchange. Never includes names or credentials. */
object AttemptExchange {
    const val FORMAT = "xadrezmat-attempts-v1"
    const val MAX_RECORDS = 100000

    fun encode(attempts: List<MathAttemptEntity>): String {
        require(attempts.size <= MAX_RECORDS)
        val entries = JSONArray()
        attempts.forEach { a ->
            entries.put(JSONObject().apply {
                put("id", a.id); put("studentId", a.studentId)
                put("questionId", a.questionId); put("grade", a.grade)
                put("answer", a.answer); put("correct", a.correct)
                put("earnedPoints", a.earnedPoints); put("createdAt", a.createdAt)
            })
        }
        return JSONObject().put("format", FORMAT).put("attempts", entries).toString(2)
    }

    fun decode(text: String): List<MathAttemptEntity> {
        require(text.length <= 30_000_000) { "Arquivo muito grande" }
        val root = JSONObject(text)
        require(root.getString("format") == FORMAT) { "Formato não suportado" }
        val entries = root.getJSONArray("attempts")
        require(entries.length() <= MAX_RECORDS) { "Muitos registros" }
        return (0 until entries.length()).map { i ->
            val a = entries.getJSONObject(i)
            val id = a.getString("id")
            val studentId = a.getString("studentId")
            require(id.length in 1..128 && studentId.length in 1..128)
            val grade = a.getInt("grade")
            require(grade in 1..9)
            MathAttemptEntity(id, studentId, a.getString("questionId"), grade,
                a.getInt("answer"), a.getBoolean("correct"),
                a.getInt("earnedPoints"), a.getLong("createdAt"))
        }
    }
}
