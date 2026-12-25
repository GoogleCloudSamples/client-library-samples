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

package com.google.cloud.api.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_serviceconfig_create]
import com.google.api.Service;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;

public class CreateServiceConfig {

  public static void main(String[] args) throws Exception {
    String serviceName = "example-service_name";
    createServiceConfig(serviceName);
  }

  public static void createServiceConfig(String serviceName) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      // The Service Management API requires the producer project ID on the configuration.
      String producerProjectId = client.getService(serviceName).getProducerProjectId();

      Service serviceConfig =
          Service.newBuilder()
              .setName(serviceName)
              .setTitle("Sample Service")
              .setProducerProjectId(producerProjectId)
              .build();

      Service response = client.createServiceConfig(serviceName, serviceConfig);
      System.out.println("Created service configuration with ID: " + response.getId());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateServiceConfig request failed for service "
              + serviceName
              + ": "
              + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_serviceconfig_create]