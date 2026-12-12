package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for route type")
public class RouteTypeDto {
   @Schema(description = "Unique identifier for id", example = "1")
   private Integer id;
   @Schema(description = "Name of the route type", example = "Intra Provincial")
   private String name;
}
