Place the WSDL file for the Blocklist SOAP service here as `blocklist.wsdl`.

Generate client stubs using Apache CXF:

1) Put the WSDL at: `src/main/resources/wsdl/blocklist.wsdl`
2) Run code generation (profile isolates generation so normal builds are unaffected):

   mvn -Pwsdl-client generate-sources

3) The generated sources will be placed under `target/generated-sources/cxf` and automatically added to the compile classpath for that build.

4) After generation, you can create a typed client bean using the generated `*Service` and `*PortType` classes.

Notes:
- You may need to set the effective service endpoint at runtime if it differs from the WSDL. Apache CXF allows overriding the endpoint address via `BindingProvider.ENDPOINT_ADDRESS_PROPERTY`.
- If WS-Security is required, we can add CXF interceptors (UsernameToken, signatures, etc.).

