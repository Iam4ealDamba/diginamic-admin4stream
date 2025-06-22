package fr.iamdamba.admin4stream.dtos.subscribers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriberSearchDto {
    public String query = "";
    public String roleToFilter = "";
    public int limit = 10;
    public int offset = 0;
}
