import java.util.*
import kotlin.math.max
import kotlin.math.min

public class MatrixUtil {
	fun sum(mat: Array<IntArray>): Int {
		var sum = 0
		for (row in mat) {
			for (n in row) {
				sum += n
			}
		}
		return sum
	}

	fun singleThreadMultiply(a: Array<IntArray>, b: Array<IntArray>): Array<IntArray> {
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

		val res = Array<IntArray>(aRows) { IntArray(bCols) }

//		I probably botched the cache-friendly MatMult
//		Are we sure we want this guy to teach concurrency?
		for (i in 0..<aRows) {
			for (j in 0..<aCols) {
				for (k in 0..<bCols) {
					res[i][k] += a[i][j] * b[j][k]
				}
			}
		}

		return res
	}


	fun prettyStringMatrix(mat: Array<IntArray>): String {
		val builder = StringBuilder()

		var maxVal = 0
		var minVal = 0
		for (row in mat) {
			for (n in row) {
				maxVal = max(maxVal, n)
				minVal = min(minVal, n)
			}
		}
		val maxNumLength = max(
			maxVal.toString().length,
			minVal.toString().length
		)


		for (row in mat) {
			for (n in row) {
				val str = n.toString()
				builder.append(str)
				for (i in 0..<maxNumLength - str.length + 1) {
					builder.append(' ')
				}
			}
			builder.append('\n')
		}
		builder.deleteCharAt(builder.length - 1)
		return builder.toString()
	}

	fun genRandomMatrix(rows: Int, columns: Int, limit: Int): Array<IntArray> {
		val random = Random()
		val mat: Array<IntArray> = Array(rows) { IntArray(columns) }
		for (row in mat) {
			for (j in 0..<columns) {
				row[j] = random.nextInt(limit)
			}
		}
		return mat
	}

	companion object {
		val instance: MatrixUtil = MatrixUtil()
	}
}