package com.ruoyi.web.aspectj;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>Description: </p>
 * @date 2024/7/12
 * @author 贺锟
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Component
@ConfigurationProperties(prefix = "approve")
@Data
public class AuditProperties {

    @Value("${approve.department.diff}")
    private String departmentDiff;

    private final Map<String, List<Person>> sample = new HashMap<>();
    private final Map<String, List<Person>> purchase = new HashMap<>();
    private final Map<String, List<Person>> contract = new HashMap<>();
    private final Map<String, List<Person>> variationContract = new HashMap<>();
    private final Map<String, List<Person>> productionPlan = new HashMap<>();
    private final Map<String, List<Person>> inboundMaterial = new HashMap<>();
    private final Map<String, List<Person>> inboundSemi = new HashMap<>();
    private final Map<String, List<Person>> outboundMaterial = new HashMap<>();
    private final Map<String, List<Person>> transferOrderOne = new HashMap<>();
    private final Map<String, List<Person>> transferOrderTwo = new HashMap<>();
    private final Map<String, List<Person>> taskTransferOne = new HashMap<>();
    private final Map<String, List<Person>> taskTransferTwo = new HashMap<>();
    private final Map<String, List<Person>> outsourcingOrder = new HashMap<>();
    private final Map<String, List<Person>> otherfeePayment = new HashMap<>();
    private final Map<String, List<Person>> outsourcingPayment = new HashMap<>();
    private final Map<String, List<Person>> purchasePayment = new HashMap<>();



    public static class Person {
        private String name;
        private String department;

        // Getters and Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + '\'' + ", department='" + department + '\'' + '}';
        }
    }

}
