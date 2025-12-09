package com.example.popupbugsample

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.example.popupbugsample.ui.theme.PopUpBugSampleTheme

class TooltipFragment : Fragment() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                PopUpBugSampleTheme {
                    val tooltipState = rememberTooltipState(
                        initialIsVisible = true
                    )

                    TooltipBox(
                        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                        tooltip = {
                            RichTooltip {
                                Text("Tooltip Content")
                            }
                        },
                        state = tooltipState,
                        onDismissRequest = {},
                        enableUserInput = false,
                        focusable = false,
                    ) {
                        Text("This is the anchor")
                    }
                }
            }
        }
    }
}
