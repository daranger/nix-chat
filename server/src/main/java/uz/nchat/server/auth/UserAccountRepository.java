package uz.nchat.server.auth;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    // O(log n) time, O(1) space
    // unique index on username, 0 or 1 row
    Optional<UserAccount> findByUsername(String username);

    // O(log n) time, O(1) space
    // same unique index, stops at first match
    boolean existsByUsername(String username);

    // O(log n) time, O(1) space
    // unique index on phone_hash, 0 or 1 row
    Optional<UserAccount> findByPhoneHash(String phoneHash);

    // O(k log n) time, O(k) space
    // k index lookups, list can hold up to k users
    List<UserAccount> findByPhoneHashIn(Collection<String> phoneHashes);

    /*
     * findByUsername / existsByUsername / findByPhoneHash: O(log n) time, O(1) space
     * findByPhoneHashIn:                                   O(k log n) time, O(k) space
     * overall:                                             O(k log n) time, O(k) space
     */
}
