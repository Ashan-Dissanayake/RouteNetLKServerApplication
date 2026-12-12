package lk.ashan.routenetlkserverapllication.module.permit.model.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Waypoint {
    private Integer order;
    private String location;
    private Double lat;
    private Double lng;
}
