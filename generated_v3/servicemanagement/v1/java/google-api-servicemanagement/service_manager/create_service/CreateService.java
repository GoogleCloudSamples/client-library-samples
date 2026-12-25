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

// [START servicemanagement_v1_servicemanager_service_create]
import com.google.api.gax.rpc.ApiException;
import com.google.api.servicemanagement.v1.ManagedService;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceId = "example-service-id.endpoints.example-project-id.cloud.goog";
    createService(projectId, serviceId);
  }

  public static void createService(String projectId, String serviceId) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      ManagedService service =
          ManagedService.newBuilder()
              .setServiceName(serviceId)
              .setProducerProjectId(projectId)
              .build();

      // CreateService initiates a long-running operation; wait for completion.
      ManagedService response = client.createServiceAsync(service).get(3, TimeUnit.MINUTES);
      System.out.println("Service created: " + response.getServiceName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateService request failed for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateService operation failed for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateService operation interrupted for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: CreateService operation timed out for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: ServiceManagerClient creation failed for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_service_create]