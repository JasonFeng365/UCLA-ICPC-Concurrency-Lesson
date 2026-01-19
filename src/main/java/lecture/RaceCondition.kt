package lecture

import kotlinx.coroutines.*


fun main() = runBlocking {
	println("Main program starts")
	var count = 0
	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(1000))

	for (i in 0 until 1000) {
		scope.launch {
			for (j in 0 until 1000) {
				count++
			}
		}
	}

	println("Launched all tasks")

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	println("Main program ends: $count")
}