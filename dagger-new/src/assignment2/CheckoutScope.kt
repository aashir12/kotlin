package assignment2

import javax.inject.Scope
import kotlin.annotation.AnnotationRetention
import kotlin.annotation.AnnotationTarget
import kotlin.annotation.Retention
import kotlin.annotation.Target

/** Lives only for one checkout (Cart → Shipping → Payment). A new checkout gets a new graph. */
@Scope
@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION)
annotation class CheckoutScope
