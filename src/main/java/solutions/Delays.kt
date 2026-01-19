package solutions

import kotlinx.coroutines.*


fun main() = runBlocking {
	println("Main program starts")
	val start = System.currentTimeMillis()
	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(1))

//	Delay 10 seconds: 100 * 100ms == 10,000ms == 10s
	for (i in 0 until 100) {
		scope.launch {
//			delay is non-blocking, so the scheduler will just yield to another coroutine.
//			delay(100)

//			Thread.sleep is blocking, so it WILL stop the coroutine's execution for 100ms.
			try { Thread.sleep(100) } catch (e: InterruptedException) {}
		}
	}

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	val end = System.currentTimeMillis()
	val runtimeMs = end-start
	println("Main program ends; total time: ${runtimeMs}ms")
}
