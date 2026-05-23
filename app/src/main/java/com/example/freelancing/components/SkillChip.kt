package com.example.freelancing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SkillChip(

    skill: String

) {

    Surface(

        shape = RoundedCornerShape(50),

        color = Color(0xFFE8F0FF)

    ) {

        Text(

            text = skill,

            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 8.dp
            ),

            style = MaterialTheme.typography.bodyMedium,

            color = Color(0xFF2563EB)

        )

    }

}