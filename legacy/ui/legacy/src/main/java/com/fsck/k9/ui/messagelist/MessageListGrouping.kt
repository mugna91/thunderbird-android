package com.fsck.k9.ui.messagelist

import android.text.format.DateUtils
import java.util.Calendar
import java.util.Locale

/**
 * Position of a message inside its visual group. Used to round the outer corners of each group.
 */
data class MessageGroupPosition(
    val isFirst: Boolean,
    val isLast: Boolean,
) {
    companion object {
        val Single = MessageGroupPosition(isFirst = true, isLast = true)
    }
}

private const val KEY_TODAY = 1L
private const val KEY_YESTERDAY = 2L
private const val KEY_MONTH_OFFSET = 100L
private const val MONTHS_PER_YEAR = 12

/**
 * Converts messages to view items, split into groups.
 *
 * With a [timestamp] selector the groups are today, yesterday, and then one per month, each with a header. Without it
 * all messages end up in a single group that has no header.
 */
internal fun List<MessageListItem>.toGroupedViewItems(
    now: Long,
    formatMonth: (Long) -> String,
    timestamp: ((MessageListItem) -> Long)?,
): List<MessageListViewItem> {
    val messages = this
    val keys = messages.map { item -> timestamp?.let { groupKey(it(item), now) } }

    return buildList {
        messages.forEachIndexed { index, item ->
            val key = keys[index]
            val isFirst = index == 0 || keys[index - 1] != key
            val isLast = index == messages.lastIndex || keys[index + 1] != key

            if (isFirst && key != null && timestamp != null) {
                add(MessageListViewItem.Header(key, headerText(key, timestamp(item), now, formatMonth)))
            }
            add(MessageListViewItem.Message(item, MessageGroupPosition(isFirst, isLast)))
        }
    }
}

private fun groupKey(time: Long, now: Long): Long {
    val today = Calendar.getInstance().apply {
        timeInMillis = now
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    val yesterday = (today.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, -1) }

    return when {
        time >= today.timeInMillis -> KEY_TODAY
        time >= yesterday.timeInMillis -> KEY_YESTERDAY
        else -> Calendar.getInstance().run {
            timeInMillis = time
            KEY_MONTH_OFFSET + get(Calendar.YEAR) * MONTHS_PER_YEAR + get(Calendar.MONTH)
        }
    }
}

private fun headerText(key: Long, time: Long, now: Long, formatMonth: (Long) -> String): String {
    val text = when (key) {
        KEY_TODAY -> DateUtils.getRelativeTimeSpanString(now, now, DateUtils.DAY_IN_MILLIS).toString()

        KEY_YESTERDAY -> DateUtils.getRelativeTimeSpanString(
            Calendar.getInstance().apply {
                timeInMillis = now
                add(Calendar.DAY_OF_MONTH, -1)
            }.timeInMillis,
            now,
            DateUtils.DAY_IN_MILLIS,
        ).toString()

        else -> formatMonth(time)
    }

    return text.replaceFirstChar { it.titlecase(Locale.getDefault()) }
}
