package lecture

import MatrixUtil
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

private val matrixUtil: MatrixUtil = MatrixUtil.instance

private const val matSize = 3000



fun main() = runBlocking {
	val a = matrixUtil.genRandomMatrix(matSize, matSize, 1 shl 15)
	val b = matrixUtil.genRandomMatrix(matSize, matSize, 1 shl 15)


	println("1 ${parallelMultiply(a, b, 1)}")
	var numThreads = 1
	while (numThreads < 256) {
		numThreads *= 2
		val temp = numThreads + (numThreads shr 1)

		println("$numThreads ${parallelMultiply(a, b, numThreads)}")
		println("$temp ${parallelMultiply(a, b, temp)}")
	}
}


suspend fun parallelMultiply(a: Array<IntArray>, b: Array<IntArray>, parallelism: Int): Float {
	val aRows = a.size
	val aCols = a[0].size
	val bRows = b.size
	val bCols = b[0].size
	if (aCols != bRows) throw UnsupportedOperationException(
		String.format(
			"Matrices have conflicting dimensions (%dx%d times %dx%d)",
			aRows, aCols, bRows, bCols
		)
	)

	val scope = CoroutineScope(Dispatchers.Default.limitedParallelism(parallelism))
	val res = Array(aRows) { IntArray(bCols) }

	val start = System.currentTimeMillis()

	for (i in 0 until aRows) {
		scope.launch {
			for (j in 0 until aCols) {
				for (k in 0 until bCols) {
					res[i][k] += a[i][j] * b[j][k]
				}
			}
		}
	}

	for (job in scope.coroutineContext.job.children) {
		job.join()
	}

	val end = System.currentTimeMillis()

	return (end-start)/1000f
}