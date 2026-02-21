package com.group.libraryapp.domain.book;

import javax.persistence.*;

@Entity
public class Book {
    protected Book() {
        // JPA용 기본 생성자
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = null;

    @Column(nullable = false,length = 255 )
    private String name;


    public Book(String name) {
        if(name ==null || name.isBlank()){
            throw new IllegalArgumentException(String.format("잘못된 이름이 들어옴"));
        }
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
