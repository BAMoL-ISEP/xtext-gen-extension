package org.bamol.dsl.gen.textmate.entity

enum class KeywordType (val value: String, val regex: Regex) {
    SUPPORT_CLASS("support.class", Regex("^[a-zA-Z0-9_]*\$")),
    CONSTANT_LANGUAGE("constant.language", Regex(".+"))
}