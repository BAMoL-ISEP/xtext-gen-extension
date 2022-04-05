package org.bamol.dsl.gen.textmate.entity

class Keyword (val match: String, val type: KeywordType) {
    override fun toString(): String {
        return "[match: $match, type: $type]"
    }
}