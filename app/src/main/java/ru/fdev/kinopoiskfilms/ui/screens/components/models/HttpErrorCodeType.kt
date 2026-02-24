package ru.fdev.kinopoiskfilms.ui.screens.components.models

import androidx.annotation.StringRes
import ru.fdev.kinopoiskfilms.R

enum class HttpErrorCodeType(val code: Int, @field:StringRes val messageResId: Int) {
    CODE_401(401, R.string.error_loading_401),
    CODE_402(402, R.string.error_loading_402),
    CODE_404(404, R.string.error_loading_404),
    CODE_429(429, R.string.error_loading_429)
}