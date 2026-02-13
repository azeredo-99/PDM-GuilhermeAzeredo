package ipca.example.calculator

import kotlin.math.sqrt

class CalculatorBrain {

    enum class Operation(op: String) {
        ADD("+"),
        SUBTRACT("-"),
        MULTIPLY("×"),
        DIVIDE("÷"),
        EQUAL("="),
        SQRT("√"),
        PERCENTAGE("%"),
        CLEARALL("A");

        companion object {
            fun parseOperation(op: String): Operation {
                return when (op) {
                    "+" -> ADD
                    "-" -> SUBTRACT
                    "×" -> MULTIPLY
                    "÷" -> DIVIDE
                    "=" -> EQUAL
                    "√" -> SQRT
                    "%" -> PERCENTAGE
                    "A" -> CLEARALL
                    else -> EQUAL
                }
            }
        }
    }


    var  operand = 0.0
    var  operation : Operation? = null

    fun doOperation(newOperand: Double, newOperation: Operation) {
        var result = newOperand
        when (newOperation) {


            Operation.ADD, Operation.SUBTRACT, Operation.MULTIPLY, Operation.DIVIDE -> {
                if (operation == null) {

                    operand = newOperand
                }
            }
            
            Operation.EQUAL -> {
                operation?.let { op ->
                    result = when (op) {
                        Operation.ADD -> operand + newOperand
                        Operation.SUBTRACT -> operand - newOperand
                        Operation.MULTIPLY -> operand * newOperand
                        Operation.DIVIDE -> operand / newOperand
                        else -> newOperand
                    }
                    operand = result
                    operation = null
                } ?: run {

                    operand = newOperand
                    result = operand
                }
            }


            Operation.SQRT -> {
                result = sqrt(newOperand)
                operand = result

            }


            Operation.PERCENTAGE -> {
                result = operand * (newOperand / 100.0)
                operand = result
            }


            Operation.CLEARALL -> {
                clearAll()
                result = 0.0
            }
        }
        operand = result
    }

    fun clearAll() {
        operand = 0.0
        operation = null
    }
}
