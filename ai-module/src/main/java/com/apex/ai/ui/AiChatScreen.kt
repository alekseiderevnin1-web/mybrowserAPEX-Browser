package com.apex.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.apex.core.domain.model.AiChatMessage
import com.apex.core.domain.model.MessageRole
import com.apex.ui.theme.ApexAccent
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexSurface
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary
import com.apex.ui.theme.MonoTypography

@Composable
fun AiChatScreen(
    messages: List<AiChatMessage> = emptyList(),
    onSendMessage: (String) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var messageInput by remember { mutableStateOf("") }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ApexBlack)
    ) {
        // Header
        Surface(
            color = ApexDarkGray,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = ApexTextPrimary
                        )
                    }
                    
                    Column {
                        Text(
                            text = "AI Assistant",
                            style = MaterialTheme.typography.titleMedium,
                            color = ApexTextPrimary
                        )
                        Text(
                            text = "Powered by DeepSeek",
                            style = MaterialTheme.typography.bodySmall,
                            color = ApexTextSecondary
                        )
                    }
                }
                
                // Status indicator
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(ApexAccent)
                )
            }
        }
        
        // Messages List
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Ask me anything!\nI can help with summaries, translations, explanations and more.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = ApexTextSecondary,
                            align = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            } else {
                items(messages, key = { it.id }) { message ->
                    MessageBubble(message = message)
                }
                
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
        
        // Input Area
        Surface(
            color = ApexDarkGray,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = messageInput,
                    onValueChange = { messageInput = it },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp, max = 120.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ApexAccent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = ApexTextPrimary,
                        unfocusedTextColor = ApexTextPrimary,
                        cursorColor = ApexAccent,
                        focusedContainerColor = ApexSurface,
                        unfocusedContainerColor = ApexSurface
                    ),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = LocalTextStyle.current.copy(
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    ),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Send
                    ),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (messageInput.isNotBlank()) {
                                onSendMessage(messageInput)
                                messageInput = ""
                            }
                        }
                    ),
                    placeholder = {
                        Text(
                            text = "Type a message or command (/sum, /translate, /explain)...",
                            color = ApexTextSecondary,
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    maxLines = 4
                )
                
                IconButton(
                    onClick = {
                        if (messageInput.isNotBlank()) {
                            onSendMessage(messageInput)
                            messageInput = ""
                        }
                    },
                    enabled = messageInput.isNotBlank(),
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = if (messageInput.isNotBlank()) ApexAccent else ApexTextSecondary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MessageBubble(
    message: AiChatMessage,
    modifier: Modifier = Modifier
) {
    val isUser = message.role == MessageRole.USER
    
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isUser) 12.dp else 4.dp,
                        bottomEnd = if (isUser) 4.dp else 12.dp
                    )
                )
                .background(if (isUser) ApexAccent.copy(alpha = 0.2f) else ApexDarkGray)
                .border(
                    width = 1.dp,
                    color = if (isUser) ApexAccent.copy(alpha = 0.3f) else Color(0xFF3A3A3A),
                    shape = RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isUser) 12.dp else 4.dp,
                        bottomEnd = if (isUser) 4.dp else 12.dp
                    )
                )
                .padding(12.dp)
        ) {
            Column {
                Text(
                    text = message.content,
                    style = MonoTypography.bodyMedium,
                    color = ApexTextPrimary,
                    lineHeight = androidx.compose.ui.unit.Sp(20)
                )
                
                if (message.isInProgress) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(3) { index ->
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(ApexTextSecondary.copy(alpha = 0.3f + (index * 0.2f)))
                            )
                        }
                    }
                }
            }
        }
    }
}
