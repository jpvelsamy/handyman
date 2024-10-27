package in.handyman.raven.lambda.doa.config;

import in.handyman.raven.lambda.doa.Auditable;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpwProcessConfig extends Auditable {


    private Long id;
    private String process;

    private String variable;
    private String value;
    private boolean active;
    private Integer version;

}
