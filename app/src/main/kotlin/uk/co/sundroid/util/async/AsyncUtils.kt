package uk.co.sundroid.util.async

import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

fun <O> Fragment.async(
        inBackground: () -> O,
        onDone: ((O) -> Unit)? = null,
        onFail: ((Exception) -> Unit)? = null
): Job {
    return viewLifecycleOwner.lifecycleScope.launch {
        try {
            val result = withContext(Dispatchers.Default) {
                inBackground.invoke()
            }
            onDone?.invoke(result)
        } catch (ex: Exception) {
            if (ex is CancellationException) {
                throw ex
            }
            onFail?.invoke(ex)
        }
    }
}
