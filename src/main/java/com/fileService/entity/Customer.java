package com.fileService.entity;

import java.time.Instant;
import java.time.LocalDate;

import com.fileService.constant.CustomerStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table  (name = "customers",
    indexes = {
        @Index(name = "idx_customers_customer_code", columnList = "customer_code", unique = true)
    }
)
public class Customer {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "customer_code", nullable = false, length = 50, unique = true)
	    private String customerCode;

	    @Column(name = "first_name", nullable = false, length = 100)
	    private String firstName;

	    @Column(name = "last_name", length = 100)
	    private String lastName;

	    @Column(name = "email", nullable = false, length = 150)
	    private String email;

	    @Column(name = "phone", length = 50)
	    private String phone;

	    @Column(name = "date_of_birth")
	    private LocalDate dateOfBirth;

	    @Column(name = "country", length = 100)
	    private String country;

	    @Column(name = "city", length = 100)
	    private String city;

	    @Enumerated(EnumType.STRING)
	    @Column(name = "status", length = 20)
	    private CustomerStatus status = CustomerStatus.ACTIVE;

	    @Column(name = "created_at")
	    private Instant createdAt = Instant.now();

	    @Column(name = "updated_at")
	    private Instant updatedAt = Instant.now();

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "upload_id")
	    private Uploads upload;  // which upload this row came from

	    @PreUpdate
	    public void onUpdate() {
	        this.updatedAt = Instant.now();
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getCustomerCode() {
			return customerCode;
		}

		public void setCustomerCode(String customerCode) {
			this.customerCode = customerCode;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public LocalDate getDateOfBirth() {
			return dateOfBirth;
		}

		public void setDateOfBirth(LocalDate dateOfBirth) {
			this.dateOfBirth = dateOfBirth;
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public CustomerStatus getStatus() {
			return status;
		}

		public void setStatus(CustomerStatus status) {
			this.status = status;
		}

		public Instant getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(Instant createdAt) {
			this.createdAt = createdAt;
		}

		public Instant getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(Instant updatedAt) {
			this.updatedAt = updatedAt;
		}

		public Uploads getUpload() {
			return upload;
		}

		public void setUpload(Uploads upload) {
			this.upload = upload;
		}
	    
}
