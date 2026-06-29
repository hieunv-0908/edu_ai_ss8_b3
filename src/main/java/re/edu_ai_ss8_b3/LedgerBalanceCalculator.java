package re.edu_ai_ss8_b3;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Objects;



@Slf4j
@Service
@Transactional(readOnly = true)
public class LedgerBalanceCalculator {

    public double calculateBranchBalance(List<Account> accounts, String branch, boolean activeOnly) {
        if (accounts == null) {
            log.warn("Accounts list is null for branch {}", branch);
            return 0;
        }

        log.info("Processing {} accounts for branch {}", accounts.size(), branch);

        double totalBalance = accounts.stream()
                .filter(Objects::nonNull)
                .filter(account -> isBranchMatch(account, branch))
                .filter(account -> shouldIncludeAccount(account, activeOnly))
                .filter(account -> account.getBalance() > 0)
                .mapToDouble(Account::getBalance)
                .sum();

        log.info("Total balance of branch {} = {}", branch, totalBalance);
        return totalBalance;
    }

    private boolean isBranchMatch(Account account, String branch) {
        return Objects.equals(account.getBranch(), branch);
    }

    private boolean shouldIncludeAccount(Account account, boolean activeOnly) {
        return !activeOnly || "ACTIVE".equals(account.getStatus());
    }

}