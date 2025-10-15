WSDL-based SOAP client setup

Overview
- This project can generate typed SOAP client stubs from the BlockList WSDL using Apache CXF.
- Generation is isolated in the `wsdl-client` Maven profile so normal builds remain unaffected.

Configuration
- WSDL URL: set via `-Dsoap.blocklist.wsdl` (defaults to the value in application.yml).
- Authentication: pass `-Dsoap.blocklist.username` and `-Dsoap.blocklist.password` if the WSDL requires Basic Auth.
- Package: generated classes map to `co.sintaks.rag.rag_demo.soap.blocklist.v1`.

Generate client stubs

1) Run code generation (replace values as needed):

   mvn -Pwsdl-client \
       -Dsoap.blocklist.wsdl=https://esbcedar.vodacom.co.za/services/BlockList/v1?wsdl \
       -Dsoap.blocklist.username=svc_cvm_bss_qa_vodacom \
       -Dsoap.blocklist.password='Weblogic#vc2025' \
       generate-sources

2) Generated sources will be under `target/generated-sources/cxf` and automatically added to the compile classpath for that Maven execution.

3) After generation, we can wire a typed client bean using the generated `*Service` and `*PortType` classes. Share the generated service and port class names (or let me inspect), and I will swap `BlocklistService` to call the typed methods instead of Dispatch.

Notes
- If the runtime endpoint differs from the WSDL, we can override using `BindingProvider.ENDPOINT_ADDRESS_PROPERTY`.
- If WS-Security (UsernameToken) is required instead of Basic Auth, we will add CXF interceptors accordingly.

