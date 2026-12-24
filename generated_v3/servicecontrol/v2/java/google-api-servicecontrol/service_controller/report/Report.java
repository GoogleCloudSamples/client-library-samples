// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.api.servicecontrol.v2;

// [START servicecontrol_v2_servicecontroller_report]
import com.google.api.gax.rpc.ApiException;
import com.google.rpc.context.AttributeContext;
import java.util.Collections;
import java.util.List;

public class Report {

  public static void main(String[] args) throws Exception {
    String serviceId = "example-service-id";
    report(serviceId);
  }

  public static void report(String serviceId) throws Exception {
    try (ServiceControllerClient client = ServiceControllerClient.create()) {
      String serviceConfigId = "latest";

      AttributeContext.Request requestContext =
          AttributeContext.Request.newBuilder()
              .setMethod("GET")
              .setPath("/v1/example")
              .build();

      AttributeContext.Response responseContext =
          AttributeContext.Response.newBuilder()
              .setCode(200)
              .build();

      AttributeContext.Resource resourceContext =
          AttributeContext.Resource.newBuilder()
              .setService(serviceId)
              .build();

      AttributeContext attributeContext =
          AttributeContext.newBuilder()
              .setResource(resourceContext)
              .setRequest(requestContext)
              .setResponse(responseContext)
              .build();

      List<AttributeContext> operations = Collections.singletonList(attributeContext);

      ReportRequest request =
          ReportRequest.newBuilder()
              .setServiceName(serviceId)
              .setServiceConfigId(serviceConfigId)
              .addAllOperations(operations)
              .build();

      client.report(request);
      System.out.println("Report sent successfully for service: " + serviceId);
    } catch (ApiException e) {
      System.err.println(
          "Error: Report request failed for service " + serviceId + ": " + e.getMessage());
    }
  }
}
// [END servicecontrol_v2_servicecontroller_report]