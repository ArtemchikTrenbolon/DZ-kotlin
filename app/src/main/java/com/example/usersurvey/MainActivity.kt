package com.example.usersurvey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.usersurvey.ui.theme.UserSurveyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UserSurveyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    UserSurveyForm()
                }
            }
        }
    }
}

@Composable
fun UserSurveyForm() {
    // Состояние для всех полей
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf("") }
    var isNewsletterChecked by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    
    // Ошибки валидации
    var nameError by remember { mutableStateOf("") }
    var ageError by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Заголовок
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )
        
        // Поле ввода имени
        OutlinedTextField(
            value = name,
            onValueChange = { 
                name = it
                nameError = ""
            },
            label = { Text(stringResource(R.string.name_label)) },
            placeholder = { Text(stringResource(R.string.name_hint)) },
            isError = nameError.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (nameError.isNotEmpty()) {
            Text(
                text = nameError,
                color = MaterialTheme.colors.error,
                fontSize = 12.sp
            )
        }
        
        // Поле ввода возраста
        OutlinedTextField(
            value = age,
            onValueChange = { 
                age = it
                ageError = ""
            },
            label = { Text(stringResource(R.string.age_label)) },
            placeholder = { Text(stringResource(R.string.age_hint)) },
            isError = ageError.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        if (ageError.isNotEmpty()) {
            Text(
                text = ageError,
                color = MaterialTheme.colors.error,
                fontSize = 12.sp
            )
        }
        
        // Выбор пола
        Text(
            text = stringResource(R.string.gender_label),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.Start)
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .selectable(
                        selected = selectedGender == "male",
                        onClick = { selectedGender = "male" }
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedGender == "male",
                    onClick = { selectedGender = "male" }
                )
                Text(
                    text = stringResource(R.string.gender_male),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Row(
                modifier = Modifier
                    .selectable(
                        selected = selectedGender == "female",
                        onClick = { selectedGender = "female" }
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedGender == "female",
                    onClick = { selectedGender = "female" }
                )
                Text(
                    text = stringResource(R.string.gender_female),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
        
        // Подписка на рассылку
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isNewsletterChecked,
                onCheckedChange = { isNewsletterChecked = it }
            )
            Text(
                text = stringResource(R.string.newsletter_label),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        // Кнопка отправки
        Button(
            onClick = {
                // Валидация
                var hasErrors = false
                
                if (name.isBlank()) {
                    nameError = "Имя обязательно для заполнения"
                    hasErrors = true
                }
                
                if (age.isBlank()) {
                    ageError = "Возраст обязателен для заполнения"
                    hasErrors = true
                } else {
                    val ageValue = age.toIntOrNull()
                    if (ageValue == null || ageValue < 1 || ageValue > 100) {
                        ageError = "Введите корректный возраст (1-100)"
                        hasErrors = true
                    }
                }
                
                if (!hasErrors) {
                    showResult = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            Text("Отправить")
        }
        
        // Отображение результата
        if (showResult) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Результат анкеты",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Text("Имя: $name")
                    Text("Возраст: ${age.toInt()}")
                    
                    Text(
                        text = if (selectedGender == "male") {
                            "Пол: Мужской"
                        } else {
                            "Пол: Женский"
                        }
                    )
                    
                    Text(
                        text = if (isNewsletterChecked) {
                            "Подписка: да ✅"
                        } else {
                            "Подписка: нет"
                        }
                    )
                }
            }
        }
    }
}