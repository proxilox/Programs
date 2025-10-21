package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView gitCommandsText = findViewById(R.id.gitCommandsText);

        String commands = "git init\n" +
                "Создает новый пустой репозиторий Git в текущей папке.\n\n" +

                "git add\n" +
                "Добавляет изменения в индекс (staging area).\n\n" +

                "git status\n" +
                "Показывает состояние файлов в рабочей директории.\n\n" +

                "git commit\n" +
                "Сохраняет изменения в локальный репозиторий.\n\n" +

                "git branch\n" +
                "Управляет ветками.\n\n" +

                "git push\n" +
                "Отправляет изменения на удаленный репозиторий.\n\n" +

                "git pull\n" +
                "Забирает изменения с удаленного репозитория.\n\n" +

                "git clone\n" +
                "Клонирует удаленный репозиторий.\n\n" +

                "git merge\n" +
                "Объединяет ветки.\n\n" +

                "git checkout\n" +
                "Переключается между ветками или коммитами.\n";

        gitCommandsText.setText(commands);
    }
}
