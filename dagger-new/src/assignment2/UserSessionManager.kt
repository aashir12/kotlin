package assignment2

import javax.inject.Inject
import javax.inject.Named

/** Session tier. One instance per logged-in user; recreated on the next login. */
@UserScope
class UserSessionManager @Inject constructor(
    val networkClient: NetworkClient,
    @param:Named("userId") val userId: String,
)
