package com.eygraber.detekt.rules.style

import com.eygraber.detekt.rules.common.test.hasStartSourceLocation
import com.eygraber.detekt.rules.common.test.hasStartSourceLocations
import dev.detekt.api.SourceLocation
import dev.detekt.test.TestConfig
import dev.detekt.test.assertj.assertThat
import dev.detekt.test.lint
import org.junit.Test

class NewlineForMultilineElseIfTest {
  private val rule = NewlineForMultilineKeyword(TestConfig("autoCorrect" to false))

  @Test
  fun `no newline before else if should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {
      |   
      |  } else if(false) {
      |  
      |  }
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 4, column = 5)
  }

  @Test
  fun `newline before else if should not fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {
      |   
      |  }
      |  else if(false) {
      |  
      |  }
      |}
      """.trimMargin(),
    )

    assertThat(findings).isEmpty()
  }

  @Test
  fun `no newline before else if with else should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {
      |  
      |  } else if(false) {
      |   
      |  }
      |  else {
      |  
      |  }
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 4, column = 5)
  }

  @Test
  fun `no newline before else if and else should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {
      |  
      |  } else if(false) {
      |   
      |  } else {
      |  
      |  }
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(2)
    assertThat(findings).hasStartSourceLocations(
      SourceLocation(line = 4, column = 5),
      SourceLocation(line = 6, column = 5),
    )
  }

  @Test
  fun `single line if else if should not fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) continue else if(false) continue
      |}
      """.trimMargin(),
    )

    assertThat(findings).isEmpty()
  }

  @Test
  fun `single line if else if else should not fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) continue else if(false) continue else continue
      |}
      """.trimMargin(),
    )

    assertThat(findings).isEmpty()
  }
}
