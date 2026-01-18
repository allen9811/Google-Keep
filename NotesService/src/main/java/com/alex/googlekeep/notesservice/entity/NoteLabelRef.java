package com.alex.googlekeep.notesservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "note_label_ref")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteLabelRef {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "note_id")
    private Note note;

    @Column(name = "label_id")
    private Long labelId;

    public NoteLabelRef(Note note, Long labelId) {
        this.note = note;
        this.labelId = labelId;
    }

}
