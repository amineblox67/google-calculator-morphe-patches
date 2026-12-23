package app.calculator.morphe.patches.calculator

import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.calculator.morphe.patches.shared.Constants.COMPATIBILITY_GOOGLE_CALCULATOR
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.Instruction

@Suppress("unused")
val bypassGmsSecurityExceptionPatch = patch(
    name = "Bypass GMS SecurityException",
    description = "Prevents crashes from GMSCore/DroidGuard SecurityException checks when running a re-signed non-root Google Calculator APK.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GOOGLE_CALCULATOR)

    execute {
        val method = GmsGetServiceFingerprint.methodOrNull ?: return@execute
        val impl = method.implementation ?: return@execute
        val instructions = impl.instructions

        // Map code-unit offset -> instruction index.
        val offsetToIndex = HashMap<Int, Int>(instructions.size)
        var currentOffset = 0
        for ((idx, insn: Instruction) in instructions.withIndex()) {
            offsetToIndex[currentOffset] = idx
            currentOffset += insn.codeUnits
        }

        // Locate SecurityException catch handler(s) and replace immediate rethrow with return-void.
        for (tryBlock in impl.tryBlocks) {
            for (handler in tryBlock.exceptionHandlers) {
                if (handler.exceptionType != "Ljava/lang/SecurityException;") continue
                val startIndex = offsetToIndex[handler.handlerCodeAddress] ?: continue

                // Scan the short catch handler block (move-exception followed by throw).
                val endIndex = minOf(startIndex + 4, instructions.size)
                for (idx in startIndex until endIndex) {
                    if (instructions[idx].opcode == Opcode.THROW) {
                        method.replaceInstruction(idx, "return-void")
                        break
                    }
                }
            }
        }
    }
}
