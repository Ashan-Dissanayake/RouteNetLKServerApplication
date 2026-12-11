package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for service type")
public class ServiceTypeDto {
   @Schema(description = "Unique identifier for id", example = "1")
   private Integer id;
   @Schema(description = "Name of the service type", example = "Normal")
   private String name;
}
