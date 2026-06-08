package com.prowings.hibernate.association.onetomany.bidirection;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "OrderTable")

@Entity
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	@Column
	private String orderNumber;
	
	@OneToMany(mappedBy = "order" , cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Item> items = new ArrayList<Item>();

	public void addItem(Item item) {
		items.add(item);
		item.setOrder(this);
	}
	
	public void removeItem(Item item) {
		items.remove(item);
		item.setOrder(null);
	}
	
}
