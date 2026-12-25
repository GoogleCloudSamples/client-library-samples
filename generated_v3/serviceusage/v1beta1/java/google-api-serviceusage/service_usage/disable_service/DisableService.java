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

// [START serviceusage_v1beta1_serviceusage_disable_service]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.serviceusage.v1beta1.DisableServiceRequest;
import com.google.api.serviceusage.v1beta1.ServiceUsageClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DisableService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceId = "example-service-id";
    disableService(projectId, serviceId);
  }

  public static void disableService(String projectId, String serviceId) throws Exception {
    String serviceName = String.format("projects/%s/services/%s", projectId, serviceId);
    DisableServiceRequest request =
        DisableServiceRequest.newBuilder().setName(serviceName).build();

    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      client.disableServiceAsync(request).get(3, TimeUnit.MINUTES);
      System.out.println("Disabled service: " + serviceName);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the project exists and the ID is correct: " + e.getMessage());
    } catch (FailedPreconditionException e) {
      System.err.println(
          "Error: Check that the service is currently enabled on the project before disabling: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DisableService request failed for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the project exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof FailedPreconditionException) {
        System.err.println(
            "Error: Check that the service is currently enabled on the project before disabling: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: DisableService request failed for service "
                + serviceId
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: DisableService operation failed for service "
                + serviceId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DisableService operation was interrupted for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DisableService operation timed out for service "
              + serviceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Could not create ServiceUsageClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END serviceusage_v1beta1_serviceusage_disable_service]