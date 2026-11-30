package com.eygraber.detekt.rules.formatting

import com.eygraber.detekt.rules.common.test.hasStartSourceLocation
import com.eygraber.detekt.rules.common.test.hasStartSourceLocations
import dev.detekt.api.SourceLocation
import dev.detekt.test.TestConfig
import dev.detekt.test.assertj.assertThat
import dev.detekt.test.lint
import org.junit.Test

class NoWhitespaceAfterElseIfTest {
  private val rule = NoWhitespaceAfterKeyword(TestConfig("autoCorrect" to false))

  @Test
  fun `whitespace between an else-if keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if (false) {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 2, column = 20)
  }

  @Test
  fun `more than one whitespace between an else-if keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if   (false) {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 2, column = 20)
  }

  @Test
  fun `no whitespace between an else-if keyword and the opening paren should not fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if(false) {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).isEmpty()
  }

  @Test
  fun `whitespace between an if keyword and else-if keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if (true) {} else if (false) {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(2)
    assertThat(findings).hasStartSourceLocations(
      SourceLocation(line = 2, column = 3),
      SourceLocation(line = 2, column = 21),
    )
  }

  @Test
  fun `more than one whitespace between an if keyword and else-if keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if   (true) {} else if   (false) {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(2)
    assertThat(findings).hasStartSourceLocations(
      SourceLocation(line = 2, column = 3),
      SourceLocation(line = 2, column = 23),
    )
  }

  @Test
  fun `whitespace between an else-if-else keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if (false) {} else {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 2, column = 20)
  }

  @Test
  fun `more than one whitespace between an else-if-else keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if   (false) {} else {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(1)
    assertThat(findings).hasStartSourceLocation(line = 2, column = 20)
  }

  @Test
  fun `no whitespace between an else-if-else keyword and the opening paren should not fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if(true) {} else if(false) {} else {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).isEmpty()
  }

  @Test
  fun `whitespace between an if keyword and else-if-else keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if (true) {} else if (false) {} else {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(2)
    assertThat(findings).hasStartSourceLocations(
      SourceLocation(line = 2, column = 3),
      SourceLocation(line = 2, column = 21),
    )
  }

  @Test
  fun `more than one whitespace between an if keyword and else-if-else keyword and the opening paren should fail`() {
    val findings = rule.lint(
      """
      |fun foo() {
      |  if   (true) {} else if   (false) {} else {}
      |}
      """.trimMargin(),
    )

    assertThat(findings).hasSize(2)
    assertThat(findings).hasStartSourceLocations(
      SourceLocation(line = 2, column = 3),
      SourceLocation(line = 2, column = 23),
    )
  }
}
