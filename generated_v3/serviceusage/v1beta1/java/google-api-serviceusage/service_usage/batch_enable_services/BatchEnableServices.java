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

package com.google.api.serviceusage.v1beta1;

// [START serviceusage_v1beta1_serviceusage_batch_enable_services]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.serviceusage.v1beta1.BatchEnableServicesRequest;
import com.google.api.serviceusage.v1beta1.ServiceUsageClient;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

public class BatchEnableServices {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceIds = "serviceusage.googleapis.com,compute.googleapis.com";
    batchEnableServices(projectId, serviceIds);
  }

  public static void batchEnableServices(String projectId, String serviceIds) throws Exception {
    // Initialize the client in a try-with-resources statement for safe resource cleanup
    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      String parent = "projects/" + projectId;

      List<String> services =
          Arrays.stream(serviceIds.split(","))
              .map(String::trim)
              .filter(s -> !s.isEmpty())
              .collect(Collectors.toList());

      BatchEnableServicesRequest request =
          BatchEnableServicesRequest.newBuilder()
              .setParent(parent)
              .addAllServiceIds(services)
              .build();

      // Initiate the batch enable operation and wait for completion
      client.batchEnableServicesAsync(request).get();

      System.out.println("Batch enabled services successfully for parent: " + parent);
      for (String service : services) {
        System.out.println("Enabled service: " + service);
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the project and services exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchEnableServices request failed for services "
              + serviceIds
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: BatchEnableServices operation was interrupted for services "
              + serviceIds
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the project and services exist and the IDs are correct: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: BatchEnableServices operation failed for services "
                + serviceIds
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: BatchEnableServices operation failed for services "
                + serviceIds
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ServiceUsageClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END serviceusage_v1beta1_serviceusage_batch_enable_services]