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

package com.google.appengine.v1;

// [START appengine_v1_applications_repair_application]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.Application;
import com.google.appengine.v1.ApplicationsClient;
import com.google.appengine.v1.RepairApplicationRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RepairApplication {

  public static void main(String[] args) throws IOException {
    String appId = "example-app-id";
    repairApplication(appId);
  }

  public static void repairApplication(String appId) throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ApplicationsClient client = ApplicationsClient.create()) {
      String name = String.format("apps/%s", appId);
      RepairApplicationRequest request =
          RepairApplicationRequest.newBuilder().setName(name).build();

      // RepairApplication initiates a long-running operation.
      // If another operation is currently in progress, retry until it completes.
      Application response = null;
      long deadline = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(5);
      while (response == null) {
        try {
          response = client.repairApplicationAsync(request).get(15, TimeUnit.MINUTES);
        } catch (ExecutionException e) {
          String errorMessage =
              e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
          if (errorMessage != null
              && errorMessage.contains("already in progress")
              && System.currentTimeMillis() < deadline) {
            Thread.sleep(5000);
            continue;
          }
          throw e;
        } catch (ApiException e) {
          if (e.getMessage() != null
              && e.getMessage().contains("already in progress")
              && System.currentTimeMillis() < deadline) {
            Thread.sleep(5000);
            continue;
          }
          throw e;
        }
      }

      System.out.println("Repaired application: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: RepairApplication request failed for application "
              + appId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      String errorMessage =
          e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
      System.err.println(
          "Error: RepairApplication request failed for application "
              + appId
              + ": "
              + errorMessage);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: RepairApplication request interrupted for application "
              + appId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: RepairApplication request timed out for application "
              + appId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_applications_repair_application]