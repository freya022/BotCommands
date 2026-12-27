package io.github.freya022.botcommands.core

import io.github.classgraph.ClassGraph
import io.github.freya022.botcommands.api.core.service.ServiceContainer
import io.github.freya022.botcommands.internal.core.ClassPathProcessor
import io.mockk.mockk
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ClassPathProcessorTest {
    class ClassDataTest {
        private companion object;
        private object SimpleObject
        private interface A {
            class Impl : A
        }
        private object DelegatedObject : A by A.Impl()

        @Test
        fun isProbablyObject() {
            fun dataFor(clazz: Class<*>): ClassPathProcessor.ClassData {
                val classInfo = ClassGraph()
                    .ignoreClassVisibility()
                    .enableMethodInfo()
                    .acceptClasses(clazz.name)
                    .scan()
                    .allClasses.single()

                return ClassPathProcessor.ClassData(
                    mockk<ServiceContainer>(),
                    classInfo,
                    clazz,
                    isService = false,
                )
            }

            assertFalse(dataFor(Companion::class.java).isProbablyObject)
            assertTrue(dataFor(SimpleObject::class.java).isProbablyObject)
            assertTrue(dataFor(DelegatedObject::class.java).isProbablyObject)
        }
    }
}
