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

// [START servicemanagement_v1_servicemanager_service_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.servicemanagement.v1.ManagedService;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;

public class GetService {

  public static void main(String[] args) throws Exception {
    // Provide the name of an existing managed service to retrieve.
    String serviceName = "example-service-name";
    getService(serviceName);
  }

  public static void getService(String serviceName) throws Exception {
    // Initialize client that will be automatically closed after use.
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      ManagedService response = client.getService(serviceName);
      System.out.println("Service Name: " + response.getServiceName());
      System.out.println("Producer Project ID: " + response.getProducerProjectId());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetService request failed for service " + serviceName + ": " + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_service_get]