package com.fsck.k9.ui.messagelist.item

import android.view.LayoutInflater
import android.view.ViewGroup
import com.fsck.k9.ui.R
import com.google.android.material.textview.MaterialTextView

class HeaderViewHolder(private val textView: MaterialTextView) : MessageListViewHolder(textView) {

    fun bind(text: String) {
        textView.text = text
    }

    companion object {
        fun create(layoutInflater: LayoutInflater, parent: ViewGroup): HeaderViewHolder {
            val view = layoutInflater.inflate(R.layout.message_list_item_header, parent, false)
            return HeaderViewHolder(view as MaterialTextView)
        }
    }
}
