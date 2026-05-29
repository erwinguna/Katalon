<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>APIGenerateQR (1)</name>
   <tag></tag>
   <elementGuidId>76ee2790-5c6a-4230-b98a-5dcbcdc013d8</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>-1</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;create_barcode\&quot;: [\n        {\n            \&quot;oracle_id\&quot;: \&quot;d20e0532-e065-4a4c-8649-64efe3d0269f\&quot;,\n            \&quot;total_package\&quot;: 1,\n            \&quot;item_code\&quot;: \&quot;RM.CHE.1030000000.CLR\&quot;,\n            \&quot;item_name\&quot;: \&quot;111 FT - NO SIZE - CLEAR(CLR) - \&quot;,\n            \&quot;uom\&quot;: \&quot;KGM\&quot;,\n            \&quot;po_number\&quot;: \&quot;1233038170\&quot;,\n            \&quot;receipt_number\&quot;: \&quot;111240003895\&quot;,\n            \&quot;receive_date\&quot;: \&quot;2024-02-06\&quot;\n        }\n    ]\n}&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>6f3d7698-e864-487b-ab11-cba997461b86</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJodHRwOi8vMTAuMS4xLjQwOjcxL2FwaS9hdXRoL2xvZ2luIiwiaWF0IjoxNzA5NTM3NDM5LCJleHAiOjE3MDk1NjYyMzksIm5iZiI6MTcwOTUzNzQzOSwianRpIjoidE9WN0dZeWJPdExZMlhZRyIsInN1YiI6IjMiLCJwcnYiOiIyM2JkNWM4OTQ5ZjYwMGFkYjM5ZTcwMWM0MDA4NzJkYjdhNTk3NmY3In0.1vkWmHUAYiujPKOTcYyhXnKAhTg9B5F5TVEuVOCW2-M</value>
      <webElementGuid>a6ac0816-928c-472d-8d91-c3cb43ae1ab5</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>8.6.0</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>http://10.1.1.40:71/api/incoming/generate-barcode</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>-1</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
