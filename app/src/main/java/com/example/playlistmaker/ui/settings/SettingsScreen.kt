package com.example.playlistmaker.ui.settings
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.ui.ScreenText
import com.example.playlistmaker.ui.ScreenGray
import com.example.playlistmaker.R

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current
    val shareText = stringResource(R.string.pm_share_text)
    val shareTitle = stringResource(R.string.pm_share_app)
    val email = stringResource(R.string.pm_support_email)
    val subject = stringResource(R.string.pm_support_subject)
    val body = stringResource(R.string.pm_support_body)
    val agreementUrl = stringResource(R.string.pm_agreement_url)
    val noHandler = stringResource(R.string.pm_no_handler)
    val darkThemeLabel = stringResource(R.string.pm_dark_theme)
    // Visual state only: the app-wide theme is not changed in this sprint.
    var darkThemeChecked by rememberSaveable { mutableStateOf(false) }

    ScreenLayout(titleRes = R.string.pm_settings, onBackClick = onBackClick) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(top = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 61.dp).padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(darkThemeLabel, modifier = Modifier.weight(1f), color = ScreenText, fontSize = 16.sp)
                Switch(
                    checked = darkThemeChecked,
                    onCheckedChange = { darkThemeChecked = it },
                    modifier = Modifier.semantics { contentDescription = darkThemeLabel },
                    colors = SwitchDefaults.colors(checkedTrackColor = Color(0xFF3772E7))
                )
            }
            SettingsItem(R.string.pm_share_app, R.drawable.pm_ic_share) {
                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                context.openExternal(Intent.createChooser(sendIntent, shareTitle), noHandler)
            }
            SettingsItem(R.string.pm_contact_developers, R.drawable.pm_ic_support) {
                // Encode the fields in the mailto URI; also add extras for clients that use them.
                val mailUri = Uri.parse(
                    "mailto:${Uri.encode(email, "@")}?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}"
                )
                val mailIntent = Intent(Intent.ACTION_SENDTO, mailUri).apply {
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
                    putExtra(Intent.EXTRA_SUBJECT, subject)
                    putExtra(Intent.EXTRA_TEXT, body)
                }
                context.openExternal(mailIntent, noHandler)
            }
            SettingsItem(R.string.pm_user_agreement, R.drawable.pm_ic_chevron) {
                context.openExternal(Intent(Intent.ACTION_VIEW, Uri.parse(agreementUrl)), noHandler)
            }
        }
    }
}

@Composable
private fun SettingsItem(labelRes: Int, iconRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 61.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(stringResource(labelRes), color = ScreenText, fontSize = 16.sp, modifier = Modifier.weight(1f))
        Spacer(Modifier.width(16.dp))
        Icon(painterResource(iconRes), contentDescription = null, tint = ScreenGray, modifier = Modifier.size(24.dp))
    }
}

private fun Context.openExternal(intent: Intent, errorMessage: String) {
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    }
}
