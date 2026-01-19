package solutions

import kotlinx.coroutines.*
import java.util.concurrent.atomic.AtomicInteger


fun main() = runBlocking {
	println("Main program starts")
	var count = AtomicInteger(0)
	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(1000))

	for (i in 0 until 1000) {
		scope.launch {
			for (j in 0 until 1000) {
//				WILL run slower! But that's required for synchronization.
				count.addAndGet(1)
			}
		}
	}

	println("Launched all tasks")

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	println("Main program ends: $count")
}