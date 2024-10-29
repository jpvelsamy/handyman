package in.handyman.raven.lib;

import in.handyman.raven.lambda.access.ResourceAccess;
import in.handyman.raven.lambda.doa.audit.ActionExecutionAudit;
import in.handyman.raven.lib.model.AssetInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.jdbi.v3.core.Jdbi;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static java.lang.Math.random;
import static org.junit.jupiter.api.Assertions.*;
@Slf4j
class AssetInfoActionTest {

    @Test
    void testingAssetInfo() throws Exception {
        AssetInfo assetInfo= AssetInfo.builder()
                .name("info")
                .resourceConn("intics_zio_db_conn")
                .assetTable("macro.file_details_origin_12345")
                .auditTable("info.sanitizer_summary_audit_138978990615970048")
                .values("select '/home/anandh.andrews@zucisystems.com/Documents/account-opening-form-1_1.jpg' as file_path;")
                .build();

        final ActionExecutionAudit action = ActionExecutionAudit.builder().build();
        action.setRootPipelineId(11011L);
        action.getContext().put("process-id","1234567");
        action.getContext().put("tenant_id","1");
        action.getContext().put("pass_key","-----BEGIN RSA PRIVATE KEY-----\\nMIIEowIBAAKCAQEAuoIhXr6Zw/OYCCuIMDNSSe1ioBUIjl7sDXXTgOJN9rmRxmA1\\nBaLcwz2y9a9lT+FzPTjloystEbG3663rEoFpPewk2UGS1FXqgaDQSbhaOxylzSU1\\n6Xo4lJI5ml8m/WGfwKZfrM8VcFY/F7A1e1fMOyqCSIh+tO33K1dJ/x0t1bvTFAuC\\neBpNMHM9x/V0CDs516j66dyBK5xkf5QAzPh6/EgyblwrWKv9vDB4qU/RPNJ6zY4M\\nyeQ4wViD3zNYmWmBwC3SpoWQwzIEkb2fiJQP3EQxa1cUZuQ5Kul7+mYU7kdZpSlv\\nAdkS0i+fg1GUIhCaWnHttGqz0xOQ7Hp+LApFNwIDAQABAoIBACzDKKElm5/06csk\\nL4Zp+tj1WVNUWP5ad8rvOXjYV5/cf8kds/wLT3KobzgaBXW7hT3vVuXnaeSyQ5MT\\n5bRGTOzorRtbapL9n8/GudbHoRhI0t4+jQbhJ4043wxWw/PSJ1ZEV/gQp3OTr4bO\\n6rcUplaY6DXiVI62AjlrtL2+0g5WoR8JXa1nIZgxzU4qxsE+UbdeM9ktr1dNpGsk\\nKeZouxYAJgeFU65hJyGNDnxYzDIGj2OqpV0XZaYRaGFE1ys+sdnncn3bej/8sJaC\\nZQPwVRS6EO8p58z0+mzYFYL0UMd2MpreJezxKedfS39C9YJLiTXV5EsC3ZTUk9gN\\nHCAs0MkCgYEAwE9RCjLCUZAiulA3HaP1R7vPXfQrH+tB3xB9QrMQYqcgdpf4UZIm\\nNTUw03oV20TseAdy5MXeuNidjFvmyJ2qT8YOWFZwHV9fzp39nppPCHhIFRlqPnL/\\nDcQ0k/60a+BXfTk65xsQPxLJpc+7ndZkKWqGJuhNBqXr0q8uu5Pq0XUCgYEA+Ebx\\nLU8UY93YquukJrQjAKXmzyXPtZNomq1dyQNKGVzEtkr3hDw/SPrQL088bQcam2dE\\nZftAtvp4S17SW4qywlDy5GzcE8dyC3QAqIg7WDLDyTqe+TltrwJXtLbVnh7t26fU\\nir+PBLqLglv3aIOcwmxlSeIV4xYbN1YiI+8y2nsCgYAzpRleY8NLpCmvX1tt2lpE\\nqWtHEAuExukpvoPlJbGAzOEq+CT3wwf/wgkawe6ctCXNFjMEvR7TBVlKGGQh/DWA\\ntu+jSZNSUAqqskMqFMakv6icAfdGThuw1sBH/l71mYnlVzk6V0pFpgYBQYhhGvJL\\nLRBZ4ojNAEIUknc6aL7nAQKBgGXN6S0UBR9iI2sKjtfT+5pTbM46Ce7BkB4EwrUf\\nJS47LOo22UGe1rBdMCqGChgG1rEsag6LNSESmWsGaalhuSUWvlJOFPwDR09M9Mwm\\neHcU8dU8tV0qYEBn7IDMi9F3iz8LlYqDO+jLeVMt1MhFV20dt3bRPvpL4UMSjZNA\\njRCrAoGBAKi+RgLTco62HyujeCK8xCbEORFgMveVTiB3kNG4l0mLMg/b2g7Tee6k\\n+AbEy/MJS1Uk+BA5H3JMorMa/oF9SOkUSdUu9ELhED3t6GrdQPNv3VilMpvqWERt\\nf0OEFAAIMf9Hf2/RGcbBn67fQodWDDplL+/zNHLxdIg2oS65jx4R\\n-----END RSA PRIVATE KEY-----");

        AssetInfoAction assetInfoAction=new AssetInfoAction(action ,log,assetInfo);

        final Jdbi jdbi = ResourceAccess.rdbmsJDBIConn("intics_zio_db_conn");
        AssetInfoAction.FileInfo  fileInfo= AssetInfoAction.FileInfo.builder()
                .fileId(FilenameUtils.removeExtension("file.getName()") + "_" + ((int) (900000 * random() + 100000)))
                .tenantId(1L)
                .fileChecksum("1L")
                .fileExtension("1")
                .fileName(FilenameUtils.removeExtension("file.getName()"))
                .filePath("14 May 2023 02:40 HP FaxZuci 04469178911 page 15 D3 Yes corticosteriod therapy? Pres intranasal corticastaold therapy? es polyp size and nasal cogestion? PTYes Yes Q21. Additional comments CNo NO ONo ONO No Q17. For chronic rhinosinusitics with nasal polyps, has the patient failed at least two weeksof systemic Q18. For chronic rhinosinusitics with nasal polyps, will the medication be used in combination with Q19. For reauthorization for rhinosinusltis with nasal polups, has the patient shown a reduction in nasal Q20. For asthma is the patient 6 years of age or older or is the patient 18 years of age or older for Nasal polyps or is the patient 12 years of age or older for CSU? This form is intended for Select Health members only. All request for preauthorization shouid be sent via fax to (1-123-123- Misinginaousisor incamplete information may cause a delay ordenial of authorization Rkby 0514412023 Signature Date Access to non-public personal information shall be limited to authorized users who need to have access to carry out the [Organization)s esponsibilities asi it relates to that information.Each: employee and authorized user with access to non-public personal information shall authorized sign a copy of the Organization)'s Date and Privacy Security Policy and Procedures and agree to abide by its terms. Eache employee and annuaily user with access to non-public personal information shall annually sign a copy ofi the [Organizationjs Data and Privacy and Procedures and agree to abide by its terms. Security Policy @2012 SelectHealth.AN rights reserved 1316 20/21")
                .fileSize(String.valueOf("fileSize"))
                .rootPipelineId(1L)
                .processId(1L)
                .encode("")
                .width(1.1f)
                .height(1.2f)
                .dpi(1)
                .batchId("batchId")
                .build();
        assetInfoAction.consumerBatch(jdbi, Collections.singletonList(fileInfo));

    }

    @Test
    void testInsertBatch(){



    }

}