package in.handyman.raven.lib.tritonservertest;

import in.handyman.raven.lambda.doa.audit.ActionExecutionAudit;
import in.handyman.raven.lib.PhraseMatchPaperFilterAction;
import in.handyman.raven.lib.model.PhraseMatchPaperFilter;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.Map;


@Slf4j
public class PharseMatchActionTest {
    @Test
    void tritonServer() throws Exception {

        final PhraseMatchPaperFilter build = PhraseMatchPaperFilter.builder()
                .condition(true)
                .name("Test PhraseMatch")
                .processID("12345")
                .endPoint("http://192.168.10.245:8500/v2/models/pm-service/versions/1/infer")
                .readBatchSize("1")
                .threadCount("1")
                .writeBatchSize("1")
                .querySet("select *, 'Member' as page_content\n" +
                        "from paper.paper_filter_zsc_pm_input_aggregate_44509 pfzpia" )
                .resourceConn("intics_zio_db_conn")
                .build();


        final ActionExecutionAudit action = ActionExecutionAudit.builder()
                .build();
        action.setRootPipelineId(11011L);
        action.setProcessId(12345L);
        action.getContext().put("pass_key","-----BEGIN RSA PRIVATE KEY-----\\nMIIEowIBAAKCAQEAuoIhXr6Zw/OYCCuIMDNSSe1ioBUIjl7sDXXTgOJN9rmRxmA1\\nBaLcwz2y9a9lT+FzPTjloystEbG3663rEoFpPewk2UGS1FXqgaDQSbhaOxylzSU1\\n6Xo4lJI5ml8m/WGfwKZfrM8VcFY/F7A1e1fMOyqCSIh+tO33K1dJ/x0t1bvTFAuC\\neBpNMHM9x/V0CDs516j66dyBK5xkf5QAzPh6/EgyblwrWKv9vDB4qU/RPNJ6zY4M\\nyeQ4wViD3zNYmWmBwC3SpoWQwzIEkb2fiJQP3EQxa1cUZuQ5Kul7+mYU7kdZpSlv\\nAdkS0i+fg1GUIhCaWnHttGqz0xOQ7Hp+LApFNwIDAQABAoIBACzDKKElm5/06csk\\nL4Zp+tj1WVNUWP5ad8rvOXjYV5/cf8kds/wLT3KobzgaBXW7hT3vVuXnaeSyQ5MT\\n5bRGTOzorRtbapL9n8/GudbHoRhI0t4+jQbhJ4043wxWw/PSJ1ZEV/gQp3OTr4bO\\n6rcUplaY6DXiVI62AjlrtL2+0g5WoR8JXa1nIZgxzU4qxsE+UbdeM9ktr1dNpGsk\\nKeZouxYAJgeFU65hJyGNDnxYzDIGj2OqpV0XZaYRaGFE1ys+sdnncn3bej/8sJaC\\nZQPwVRS6EO8p58z0+mzYFYL0UMd2MpreJezxKedfS39C9YJLiTXV5EsC3ZTUk9gN\\nHCAs0MkCgYEAwE9RCjLCUZAiulA3HaP1R7vPXfQrH+tB3xB9QrMQYqcgdpf4UZIm\\nNTUw03oV20TseAdy5MXeuNidjFvmyJ2qT8YOWFZwHV9fzp39nppPCHhIFRlqPnL/\\nDcQ0k/60a+BXfTk65xsQPxLJpc+7ndZkKWqGJuhNBqXr0q8uu5Pq0XUCgYEA+Ebx\\nLU8UY93YquukJrQjAKXmzyXPtZNomq1dyQNKGVzEtkr3hDw/SPrQL088bQcam2dE\\nZftAtvp4S17SW4qywlDy5GzcE8dyC3QAqIg7WDLDyTqe+TltrwJXtLbVnh7t26fU\\nir+PBLqLglv3aIOcwmxlSeIV4xYbN1YiI+8y2nsCgYAzpRleY8NLpCmvX1tt2lpE\\nqWtHEAuExukpvoPlJbGAzOEq+CT3wwf/wgkawe6ctCXNFjMEvR7TBVlKGGQh/DWA\\ntu+jSZNSUAqqskMqFMakv6icAfdGThuw1sBH/l71mYnlVzk6V0pFpgYBQYhhGvJL\\nLRBZ4ojNAEIUknc6aL7nAQKBgGXN6S0UBR9iI2sKjtfT+5pTbM46Ce7BkB4EwrUf\\nJS47LOo22UGe1rBdMCqGChgG1rEsag6LNSESmWsGaalhuSUWvlJOFPwDR09M9Mwm\\neHcU8dU8tV0qYEBn7IDMi9F3iz8LlYqDO+jLeVMt1MhFV20dt3bRPvpL4UMSjZNA\\njRCrAoGBAKi+RgLTco62HyujeCK8xCbEORFgMveVTiB3kNG4l0mLMg/b2g7Tee6k\\n+AbEy/MJS1Uk+BA5H3JMorMa/oF9SOkUSdUu9ELhED3t6GrdQPNv3VilMpvqWERt\\nf0OEFAAIMf9Hf2/RGcbBn67fQodWDDplL+/zNHLxdIg2oS65jx4R\\n-----END RSA PRIVATE KEY-----");

        action.getContext().putAll(Map.ofEntries(Map.entry("read.batch.size","5"),
                Map.entry("okhttp.client.timeout", "20"),
                Map.entry("triton.request.activator", "true"),
                Map.entry("actionId", "1"),
                Map.entry("encryption.pipeline.activator", "true"),
                Map.entry("database.decryption.activator", "false"),
                Map.entry("page.content.min.length.threshold", "5"),
                Map.entry("encryptionUrl", "http://192.168.10.248:10001/copro-utils/data-security/encrypt"),
                Map.entry("encryption.activator","false"),
                Map.entry("write.batch.size", "5")));

        final PhraseMatchPaperFilterAction pmPaperFilterAction = new PhraseMatchPaperFilterAction(action, log, build);
        pmPaperFilterAction.execute();
    }
}
