import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.services.PolicyService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        PolicyService svc = PolicyService.getInstance();

        Customer a = new Customer("C001", "Aarav", 28);
        Customer b = new Customer("C002", "Bhanu", 22);
        svc.addCustomer(a);
        svc.addCustomer(b);

        Policy p1 = PolicyFactory.createPolicy("life", "P-L1", 12000, 10);
        Policy p2 = PolicyFactory.createPolicy("term", "P-T1", 6000, 5);
        Policy p3 = PolicyFactory.createPolicy("health", "P-H1", 9000, 7);

        svc.addPolicyToCustomer("C001", p1);
        svc.addPolicyToCustomer("C001", p2);
        svc.addPolicyToCustomer("C002", p3);

        System.out.println("=== All Customers ===");
        svc.listCustomers().forEach(System.out::println);

        System.out.println("\nTotal maturity for C001: " + svc.totalMaturityForCustomer("C001"));

        svc.removePolicyFromCustomer("C001", "P-T1");

        System.out.println("\n=== Customers Sorted by Name ===");
        for (Map.Entry<String, com.hdfc.policy.models.Customer> e : svc.customersSortedByName().entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue().getCustomerId());
        }

        System.out.println("\n=== Policies Sorted by Premium ===");
        List<Policy> sorted = svc.allPoliciesSortedByPremium();
        sorted.forEach(System.out::println);

        System.out.println("\n=== Pretty Print for C001 ===");
        System.out.println(svc.formatCustomerWithPolicies("C001"));

        System.out.println("\n=== Export customerName -> policyIds ===");
        Map<String, List<String>> export = svc.exportCustomerPolicies();
        System.out.println(export);
    }
}
