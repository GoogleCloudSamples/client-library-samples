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

package com.google.api.serviceusage.v1;

// [START serviceusage_v1_serviceusage_batch_enable_services]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.serviceusage.v1.BatchEnableServicesRequest;
import com.google.api.serviceusage.v1.BatchEnableServicesResponse;
import com.google.api.serviceusage.v1.OperationMetadata;
import com.google.api.serviceusage.v1.Service;
import com.google.api.serviceusage.v1.ServiceUsageClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchEnableServices {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceIds = "example-service-id";
    batchEnableServices(projectId, serviceIds);
  }

  public static void batchEnableServices(String projectId, String serviceIds) throws Exception {
    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      String parent = "projects/" + projectId;

      BatchEnableServicesRequest request =
          BatchEnableServicesRequest.newBuilder()
              .setParent(parent)
              .addServiceIds(serviceIds)
              .build();

      // BatchEnableServices is a long-running operation; wait for completion.
      OperationFuture<BatchEnableServicesResponse, OperationMetadata> future =
          client.batchEnableServicesAsync(request);
      BatchEnableServicesResponse response = future.get(5, TimeUnit.MINUTES);

      for (Service service : response.getServicesList()) {
        System.out.println("Enabled service: " + service.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchEnableServices request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: BatchEnableServices operation was interrupted for project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: BatchEnableServices operation failed to complete for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: BatchEnableServices operation timed out for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: ServiceUsageClient creation failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END serviceusage_v1_serviceusage_batch_enable_services]