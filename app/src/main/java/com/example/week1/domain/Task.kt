package com.example.week1.domain
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: Int,
    val dueDate: String,
    var done: Boolean
)
val taskList = mutableListOf(
    Task(1, "Mennä kauppaan", "Maito, munat, kahvi", 2, "2026-01-15", false),
    Task(2, "Nukkumaan", "9 tuntia", 1, "2026-01-14", true),
    Task(3, "Katsoa TV:ta", "Uutiset", 3, "2026-01-20", false),
    Task(4, "Vaelluksen suunnittelu", "Valita missä metsässä", 1, "2026-01-13", false),
    Task(5, "Peutupa", "Pestä pyykkiä", 2, "2026-01-16", false)
)
fun toggleDone(list: List<Task>, id: Int): List<Task> =
    list.map { if (it.id == id) it.copy(done = !it.done) else it }

fun addTask(list: List<Task>, task: Task): List<Task> = list + task

fun filterByDone(list: List<Task>, done: Boolean): List<Task> =
    list.filter { it.done == done }

fun sortByDueDate(list: List<Task>): List<Task> =
    list.sortedBy { it.dueDate }