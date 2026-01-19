package lecture

import kotlinx.coroutines.*


fun main() = runBlocking {
	println("Main program starts")
	val start = System.currentTimeMillis()
	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(1))

//	Delay 10 seconds: 100 * 100ms == 10,000ms == 10s
	for (i in 0 until 100) {
		scope.launch {
			delay(100)
		}
	}

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	val end = System.currentTimeMillis()
	val runtimeMs = end-start
	println("Main program ends; total time: ${runtimeMs}ms")
}
