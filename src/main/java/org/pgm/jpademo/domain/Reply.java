package org.pgm.jpademo.domain;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;


@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reply {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rno;
    private Long bno;
    private String content;
    private String writer;
    @Transient
    private String memo;
}
