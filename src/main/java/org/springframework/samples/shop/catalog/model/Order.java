package org.springframework.samples.shop.catalog.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// ==========================================
	// ПОЛЬЗОВАТЕЛЬ
	// ==========================================

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;

	// ==========================================
	// ДАННЫЕ КЛИЕНТА НА МОМЕНТ ЗАКАЗА
	// ==========================================

	@Column(name = "customer_name")
	private String customerName;

	private String email;

	private String phone;

	private String address;

	// ==========================================
	// СПОСОБ ПОЛУЧЕНИЯ
	// ==========================================
	//
	// DELIVERY = доставка курьером
	// PICKUP = пункт самовывоза
	//

	@Column(name = "order_type")
	private String orderType;

	// ==========================================
	// СПОСОБ ОПЛАТЫ
	// ==========================================
	//
	// CARD = оплата онлайн
	// PAY_ON_RECEIPT = оплата при получении
	//

	@Column(name = "payment_method")
	private String paymentMethod;

	// ==========================================
	// ДАТА ЗАКАЗА
	// ==========================================

	@Column(name = "order_date")
	private LocalDateTime orderDate;

	// ==========================================
	// СТАТУС ЗАКАЗА
	// ==========================================
	//
	// NEW
	// PROCESSING
	// SHIPPED
	// COMPLETED
	// CANCELLED
	//

	private String status;

	// ==========================================
	// ПОЗИЦИИ ЗАКАЗА
	// ==========================================

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItem> items = new ArrayList<>();

	// ==========================================
	// ID
	// ==========================================

	public Long getId() {
		return id;
	}

	// ==========================================
	// USER
	// ==========================================

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	// ==========================================
	// CUSTOMER NAME
	// ==========================================

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	// ==========================================
	// EMAIL
	// ==========================================

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	// ==========================================
	// PHONE
	// ==========================================

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	// ==========================================
	// ADDRESS
	// ==========================================

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	// ==========================================
	// ORDER TYPE
	// ==========================================

	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	// ==========================================
	// PAYMENT METHOD
	// ==========================================

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	// ==========================================
	// ORDER DATE
	// ==========================================

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	// ==========================================
	// STATUS
	// ==========================================

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	// ==========================================
	// ITEMS
	// ==========================================

	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	// ==========================================
	// TOTAL PRICE
	// ==========================================

	@Transient
	public Double getTotalPrice() {

		if (items == null) {
			return 0.0;
		}

		return items.stream().mapToDouble(OrderItem::getTotalPrice).sum();
	}

}