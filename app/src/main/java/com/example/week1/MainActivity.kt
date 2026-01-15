package com.example.week1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week1.ui.theme.Week1Theme
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.unit.dp

import com.example.week1.domain.*

class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            MaterialTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen()
{
    var tasks by remember { mutableStateOf(taskList.toList()) }
    var showDoneOnly by remember { mutableStateOf(false) }

    Column( modifier = Modifier.fillMaxSize().padding(16.dp))
    {
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Omat tehtävät", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp))
        {
            Button(onClick = {showDoneOnly = !showDoneOnly})
            {
                Text(if (showDoneOnly) "Näytä kaikki" else "Näytä vain valmiit")
            }

            Button(onClick = { tasks = sortByDueDate(tasks) })
            {
                Text("Lajittele")
            }

            Button(onClick = {
                val newTask = Task(
                    id = (tasks.maxOfOrNull { it.id } ?: 0) + 1,
                    title = "Uusi tehtävä",
                    description = "Uusi kuvaus",
                    priority = 2,
                    dueDate = "2026-01-14",
                    done = false
                )
                tasks = addTask(tasks, newTask)
            })
            {
                Text("Lisää")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter)
        {
            val displayedTasks = if (showDoneOnly) filterByDone(tasks, true) else tasks

            LazyColumn(modifier = Modifier.fillMaxWidth(0.95f))
            {
                item{
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
                    {
                        Text("Tehtävä", modifier = Modifier.weight(2f))
                        Text("Kuvaus", modifier = Modifier.weight(3f))
                        Text("Prioriteetti", modifier = Modifier.weight(1f))
                        Text("Eräpäivä", modifier = Modifier.weight(1.5f))
                        Text("Tila", modifier = Modifier.weight(1f))
                    }
                    HorizontalDivider()
                }

                items(displayedTasks)
                {
                    task ->
                    Row(modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically)
                    {
                        Text(
                            text = task.title,
                            modifier = Modifier.weight(2f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = task.description,
                            modifier = Modifier.weight(3f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = task.priority.toString(),
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = task.dueDate,
                            modifier = Modifier.weight(1.5f),
                            maxLines = 1,
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = if (task.done) "Valmis" else "Kesken",
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            style = MaterialTheme.typography.bodySmall
                        )

                        Button(
                            onClick = { tasks = toggleDone(tasks, task.id) },
                            modifier = Modifier.padding(start = 8.dp)
                        )
                        {
                            Text("Vaihda")
                        }
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week1Theme {
        Greeting("Android")
    }
}