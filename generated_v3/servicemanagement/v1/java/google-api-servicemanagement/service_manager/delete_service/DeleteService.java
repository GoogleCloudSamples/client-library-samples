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

// [START servicemanagement_v1_servicemanager_service_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteService {

  public static void main(String[] args) throws Exception {
    String serviceId = "example-service_id";
    deleteService(serviceId);
  }

  public static void deleteService(String serviceId) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      // Long-running operations require waiting for the deletion to complete on the server.
      client.deleteServiceAsync(serviceId).get(5, TimeUnit.MINUTES);
      System.out.println("Service deleted successfully: " + serviceId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteService operation failed for service " + serviceId + ": " + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteService operation failed for service "
                + serviceId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteService operation failed for service "
                + serviceId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: DeleteService operation interrupted for service "
              + serviceId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteService operation timed out for service "
              + serviceId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ServiceManagerClient: " + e.getMessage());
    }
  }
}
// [END servicemanagement_v1_servicemanager_service_delete]