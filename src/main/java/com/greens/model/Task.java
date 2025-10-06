package com.greens.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")

public class Task {

	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String title;
	    @Column(length = 2000)
	    private String description;
	    private LocalDate dueDate;

	    @Enumerated(EnumType.STRING)
	    private Status status = Status.PENDING;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "user_id")
	    private User user;

	    public static enum Status { PENDING, COMPLETED }
	}
}
