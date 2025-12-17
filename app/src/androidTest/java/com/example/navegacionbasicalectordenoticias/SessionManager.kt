object SessionManager {
    fun saveSession(context: Context, logged: Boolean) {
        val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("logged", logged).apply()
    }
}