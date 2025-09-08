package com.zol_acc.apex_acc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String siteName;
        private String serviceStation;
        private String accountNumber;

        public Account() {}

        public Account(String siteName, String serviceStation, String accountNumber) {
                this.siteName = siteName;
                this.serviceStation = serviceStation;
                this.accountNumber = accountNumber;
        }

        public Long getId() { return id; }

        public String getSiteName() { return siteName; }
        public void setSiteName(String siteName) { this.siteName = siteName; }

        public String getServiceStation() { return serviceStation; }
        public void setServiceStation(String serviceStation) { this.serviceStation = serviceStation; }

        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
}
