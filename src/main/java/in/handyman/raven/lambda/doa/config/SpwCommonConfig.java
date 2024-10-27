package in.handyman.raven.lambda.doa.config;

import in.handyman.raven.lambda.doa.Auditable;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpwCommonConfig extends Auditable {

    private Long id;

    private String variable;
    private String value;
    private boolean active;
    private Integer version;

}
