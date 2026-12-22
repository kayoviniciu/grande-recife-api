
package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "shapes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Shape_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "shape_id")
    private String shapeId;

    @Column(name = "shape_pt_lat")
    private Double shapePtLat;

    @Column(name = "shape_pt_lon")
    private Double shapePtLon;

    @Column(name = "shape_pt_sequence")
    private Integer shapePtSequence;

    @Column(name = "shape_dist_traveled")
    private Double shapeDistTraveled;
}
