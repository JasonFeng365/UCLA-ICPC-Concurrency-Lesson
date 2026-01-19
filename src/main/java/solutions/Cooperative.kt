package solutions

import kotlinx.coroutines.*


fun main() = runBlocking {
	println("Main program starts")
	var isRunning = true
	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(1))


//	Waits until isRunning == false
	scope.launch {
		var iterations: Long = 0
		while (isRunning) {
			iterations++
			yield() // In practice, it's not good to do while (condition) { yield() }.
		}
		println("isRunning is now false! Iterations: $iterations")
	}

//	Sets isRunning = false after a delay
	scope.launch {
		delay(1000)
		isRunning = false
	}

	println("Launched all tasks")

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	println("Main program ends; isRunning = $isRunning")
}
