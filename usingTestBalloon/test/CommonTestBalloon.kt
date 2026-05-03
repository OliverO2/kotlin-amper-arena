package com.example

import de.infix.testBalloon.framework.core.TestConfig
import de.infix.testBalloon.framework.core.disable
import de.infix.testBalloon.framework.core.testPlatform
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertFails

val CommonTestBalloonSuite by testSuite {
    test("outer on ${testPlatform.displayName}") {}
    test("outer disabled", testConfig = TestConfig.disable()) {}
    test("outer failing") {
        assertFails {}
    }

    testSuite("sub suite") {
        test("inner") {
            println("$testElementPath")
        }
        test("inner disabled", testConfig = TestConfig.disable()) {}
        test("inner failing") {
            assertFails {}
        }
    }

    testSuite("sub suite, disabled", testConfig = TestConfig.disable()) {
        test("inner") {}
    }
}

val CommonTestBalloonSuite2 by testSuite("Common with a name") {
    test("outer on ${testPlatform.displayName}") {}
}
