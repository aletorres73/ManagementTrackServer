package com.mtc.domain.entities

sealed class MenuOptions {
    data object UpdateStock : MenuOptions()
}