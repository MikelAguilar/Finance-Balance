package com.miguelaguilar.financebalance.utils

import android.gesture.Gesture
import android.gesture.GestureOverlayView
import android.text.Editable
import android.text.InputFilter
import android.text.Spanned
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.widget.Adapter
import android.widget.AdapterView
import android.widget.AutoCompleteTextView
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.TextView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import kotlin.coroutines.CoroutineContext

@OptIn(DelicateCoroutinesApi::class)
fun View.onClick(
    context: CoroutineContext = Dispatchers.Main,
    handler: suspend CoroutineScope.(v: View?) -> Unit
) {
    setOnClickListener { v ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(v)
        }
    }
}

fun TextView.textChangedListener(
    context: CoroutineContext = Dispatchers.Main,
    init: __TextWatcher.() -> Unit
) {
    val listener = __TextWatcher(context)
    listener.init()
    addTextChangedListener(listener)
}

@OptIn(DelicateCoroutinesApi::class)
fun View.onLongClick(
    context: CoroutineContext = Dispatchers.Main,
    returnValue: Boolean = false,
    handler: suspend CoroutineScope.(v: View?) -> Unit
) {
    setOnLongClickListener { v ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(v)
        }
        returnValue
    }
}

fun AdapterView<out Adapter>.onItemSelectedListener(
    context: CoroutineContext = Dispatchers.Main,
    init: __AdapterView_OnItemSelectedListener.() -> Unit
) {
    val listener = __AdapterView_OnItemSelectedListener(context)
    listener.init()
    onItemSelectedListener = listener
}

@OptIn(DelicateCoroutinesApi::class)
fun AdapterView<out Adapter>.onItemLongClick(
    context: CoroutineContext = Dispatchers.Main,
    returnValue: Boolean = false,
    handler: suspend CoroutineScope.(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) -> Unit
) {
    setOnItemLongClickListener { p0, p1, p2, p3 ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(p0, p1, p2, p3)
        }
        returnValue
    }
}

fun CompoundButton.onCheckedChange(
    context: CoroutineContext = Dispatchers.Main,
    handler: suspend CoroutineScope.(buttonView: CompoundButton?, isChecked: Boolean) -> Unit
) {
    setOnCheckedChangeListener { buttonView, isChecked ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(buttonView, isChecked)
        }
    }
}

fun String.toEditable(): Editable = Editable.Factory.getInstance().newEditable(this)

fun Double.toCurrencyFormat(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("es", "mx")).apply {
        maximumFractionDigits = 2
        minimumFractionDigits = 2
    }

    return format.format(this)
}

fun Double.formattedAmount() : Double= String.format("%.2f", this).toDouble()

fun Int.toDoubledFormattedAmount(): Double {
    return this / 100.0
}

fun Double.toUnformattedAmount(): Int {
    return this.times(100).toInt()

}

fun EditText.setupCurrencyInput(
    onValueChanged: (Double) -> Unit
) {
    this.addTextChangedListener(object : TextWatcher {
        override fun beforeTextChanged(text: CharSequence?, p1: Int, p2: Int, p3: Int) {}

        override fun onTextChanged(text: CharSequence?, p1: Int, p2: Int, p3: Int) {}

        override fun afterTextChanged(editable: Editable?) {
            val input = editable.toString()
            val cleanedText = input.replace(Regex("[^\\d.]"), "")

            if (cleanedText.count { it == '.' } > 1) {
                val dotIndex = cleanedText.indexOf('.')
                val newCleanedText = cleanedText.substring(0, dotIndex + 1) +
                        cleanedText.substring(dotIndex + 1).replace(".", "")
                this@setupCurrencyInput.setText(newCleanedText)
                this@setupCurrencyInput.setSelection(newCleanedText.length)
                return
            }

            if (cleanedText.contains(".")) {
                val decimalPart = cleanedText.substringAfter(".")
                if (decimalPart.length > 2) {
                    val newCleanedText = cleanedText.substring(0, cleanedText.length - 1)
                    this@setupCurrencyInput.setText(newCleanedText)
                    this@setupCurrencyInput.setSelection(newCleanedText.length)
                    return
                }
            }

            val cashInDouble = if (cleanedText.isNotEmpty() && cleanedText != ".") {
                cleanedText.toDouble()
            } else {
                0.0
            }

            onValueChanged(cashInDouble)
        }
    })
}


/**
 *
 * Helper classes below
 */
fun AdapterView<out Adapter>.onItemClick(
    context: CoroutineContext = Dispatchers.Main,
    handler: suspend CoroutineScope.(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) -> Unit
) {
    setOnItemClickListener { p0, p1, p2, p3 ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(p0, p1, p2, p3)
        }
    }
}


class __TextWatcher(private val context: CoroutineContext) : TextWatcher {

    private var _beforeTextChanged: (suspend CoroutineScope.(CharSequence?, Int, Int, Int) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
        val handler = _beforeTextChanged ?: return
        GlobalScope.launch(context) {
            handler(s, start, count, after)
        }
    }

    fun beforeTextChanged(
        listener: suspend CoroutineScope.(CharSequence?, Int, Int, Int) -> Unit
    ) {
        _beforeTextChanged = listener
    }

    private var _onTextChanged: (suspend CoroutineScope.(CharSequence?, Int, Int, Int) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val handler = _onTextChanged ?: return
        GlobalScope.launch(context) {
            handler(s, start, before, count)
        }
    }

    fun onTextChanged(
        listener: suspend CoroutineScope.(CharSequence?, Int, Int, Int) -> Unit
    ) {
        _onTextChanged = listener
    }

    private var _afterTextChanged: (suspend CoroutineScope.(Editable?) -> Unit)? = null


    @OptIn(DelicateCoroutinesApi::class)
    override fun afterTextChanged(s: Editable?) {
        val handler = _afterTextChanged ?: return
        GlobalScope.launch(context) {
            handler(s)
        }
    }

    fun afterTextChanged(
        listener: suspend CoroutineScope.(Editable?) -> Unit
    ) {
        _afterTextChanged = listener
    }

}

fun GestureOverlayView.onGestureListener(
    context: CoroutineContext = Dispatchers.Main,
    init: __GestureOverlayView_OnGestureListener.() -> Unit
) {
    val listener = __GestureOverlayView_OnGestureListener(context)
    listener.init()
    addOnGestureListener(listener)
}

class __GestureOverlayView_OnGestureListener(private val context: CoroutineContext) :
    GestureOverlayView.OnGestureListener {

    private var _onGestureStarted: (suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun onGestureStarted(
        overlay: GestureOverlayView?,
        event: MotionEvent?
    ) {
        val handler = _onGestureStarted ?: return
        GlobalScope.launch(context) {
            handler(overlay, event)
        }
    }

    fun onGestureStarted(
        listener: suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit
    ) {
        _onGestureStarted = listener
    }

    private var _onGesture: (suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit)? =
        null

    @OptIn(DelicateCoroutinesApi::class)
    override fun onGesture(
        overlay: GestureOverlayView?,
        event: MotionEvent?
    ) {
        val handler = _onGesture ?: return
        GlobalScope.launch(context) {
            handler(overlay, event)
        }
    }

    fun onGesture(
        listener: suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit
    ) {
        _onGesture = listener
    }

    private var _onGestureEnded: (suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun onGestureEnded(
        overlay: GestureOverlayView?,
        event: MotionEvent?
    ) {
        val handler = _onGestureEnded ?: return
        GlobalScope.launch(context) {
            handler(overlay, event)
        }
    }

    fun onGestureEnded(
        listener: suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit
    ) {
        _onGestureEnded = listener
    }

    private var _onGestureCancelled: (suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit)? =
        null

    @OptIn(DelicateCoroutinesApi::class)
    override fun onGestureCancelled(
        overlay: GestureOverlayView?,
        event: MotionEvent?
    ) {
        val handler = _onGestureCancelled ?: return
        GlobalScope.launch(context) {
            handler(overlay, event)
        }
    }

    fun onGestureCancelled(
        listener: suspend CoroutineScope.(GestureOverlayView?, MotionEvent?) -> Unit
    ) {
        _onGestureCancelled = listener
    }

}

@OptIn(DelicateCoroutinesApi::class)
fun GestureOverlayView.onGesturePerformed(
    context: CoroutineContext = Dispatchers.Main,
    handler: suspend CoroutineScope.(overlay: GestureOverlayView?, gesture: Gesture?) -> Unit
) {
    addOnGesturePerformedListener { overlay, gesture ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT) {
            handler(overlay, gesture)
        }
    }
}

class __AdapterView_OnItemSelectedListener(private val context: CoroutineContext) :
    AdapterView.OnItemSelectedListener {

    private var _onItemSelected: (suspend CoroutineScope.(AdapterView<*>?, View?, Int, Long) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun onItemSelected(
        p0: AdapterView<*>?,
        p1: View?,
        p2: Int,
        p3: Long
    ) {
        val handler = _onItemSelected ?: return
        GlobalScope.launch(context) {
            handler(p0, p1, p2, p3)
        }
    }

    fun onItemSelected(
        listener: suspend CoroutineScope.(AdapterView<*>?, View?, Int, Long) -> Unit
    ) {
        _onItemSelected = listener
    }

    private var _onNothingSelected: (suspend CoroutineScope.(AdapterView<*>?) -> Unit)? =
        null


    @OptIn(DelicateCoroutinesApi::class)
    override fun onNothingSelected(p0: AdapterView<*>?) {
        val handler = _onNothingSelected ?: return
        GlobalScope.launch(context) {
            handler(p0)
        }
    }

    fun onNothingSelected(
        listener: suspend CoroutineScope.(AdapterView<*>?) -> Unit
    ) {
        _onNothingSelected = listener
    }

}

@OptIn(DelicateCoroutinesApi::class)
fun AutoCompleteTextView.onDismiss(
    context: CoroutineContext = Dispatchers.Main,
    handler: suspend CoroutineScope.() -> Unit
) {
    setOnDismissListener { ->
        GlobalScope.launch(context, CoroutineStart.DEFAULT, block = handler)
    }
}

class NoEmojiOrSpecialCharFilter : InputFilter {
    // Regex válido para Kotlin: permite letras (con acento), números, guiones y espacios
    private val regex = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ0-9\\-\\s]")
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.filter { char ->
            regex.matches(char.toString())
        }
        return if (filtered.length == source.length) null else filtered
    }
}

class NoEmojiSpecialCharNumbersFilter : InputFilter {
    // Regex válido para Kotlin: permite solo letras (con acento) y espacios
    private val regex = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\\s]")
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.filter { char ->
            regex.matches(char.toString())
        }
        return if (filtered.length == source.length) null else filtered
    }
}

class NoEmojisFilter : InputFilter{
    // Regex válido para Kotlin: permite letras (con acento), números, guiones y espacios
    private val regex = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ0-9,.?!=()$\"#%_\\s-]")
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.filter { char ->
            regex.matches(char.toString())
        }
        return if (filtered.length == source.length) null else filtered
    }
}

fun EditText.setNoEmojiOrSpecialCharFilter() {
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojiOrSpecialCharFilter())
    this.filters = currentFilters.toTypedArray()
}

fun EditText.setNoEmojisNoNumbersNoSpecialCharFilter(){
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojiSpecialCharNumbersFilter())
    this.filters = currentFilters.toTypedArray()
}

fun EditText.setNoEmojiFilter(){
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojisFilter())
    this.filters = currentFilters.toTypedArray()
}
