package com.blahaj.mygut.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.blahaj.mygut.domain.HealthState
import com.blahaj.mygut.ui.util.getColor
import com.blahaj.mygut.ui.util.getLabel

//@Composable
//fun StateBadge(state: HealthState) {
//    val color = state.getColor()
//
//    Box(
//        modifier = Modifier
//            .background(
//                color = color.copy(alpha = 0.2f),
//                shape = RoundedCornerShape(16.dp)
//            )
//            .padding(horizontal = 12.dp, vertical = 12.dp)
//    ) {
//        Text(
//            text =state.getLabel(),
//            color = state.getColor()
//        )
//
//    }
//}
@Composable
fun StateBadge(state: HealthState) {
    val color = state.getColor()

    Box(
        modifier = Modifier
            .background(
                color = color.copy(alpha = 0.22f),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(
            text = state.getLabel(),
            color = color,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}