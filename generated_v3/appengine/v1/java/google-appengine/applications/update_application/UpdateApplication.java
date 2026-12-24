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

// [START appengine_v1_applications_application_update]
import com.google.api.gax.rpc.AbortedException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.appengine.v1.Application;
import com.google.appengine.v1.ApplicationsClient;
import com.google.appengine.v1.UpdateApplicationRequest;
import com.google.protobuf.Duration;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateApplication {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    updateApplication(projectId);
  }

  public static void updateApplication(String projectId) throws Exception {
    try (ApplicationsClient client = ApplicationsClient.create()) {
      Application application =
          Application.newBuilder()
              .setDefaultCookieExpiration(
                  Duration.newBuilder().setSeconds(86400).build())
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("default_cookie_expiration").build();

      UpdateApplicationRequest request =
          UpdateApplicationRequest.newBuilder()
              .setName("apps/" + projectId)
              .setApplication(application)
              .setUpdateMask(updateMask)
              .build();

      // App Engine only allows one operation at a time; retry if an operation is in progress
      int maxAttempts = 6;
      for (int attempt = 1; attempt <= maxAttempts; attempt++) {
        try {
          // UpdateApplication is a long-running operation; wait for it to complete
          Application response =
              client.updateApplicationAsync(request).get(5, TimeUnit.MINUTES);
          System.out.println("Updated application: " + response.getName());
          break;
        } catch (ExecutionException e) {
          if (e.getCause() instanceof AbortedException && attempt < maxAttempts) {
            TimeUnit.SECONDS.sleep(5);
            continue;
          }
          throw e;
        } catch (AbortedException e) {
          if (attempt < maxAttempts) {
            TimeUnit.SECONDS.sleep(5);
            continue;
          }
          throw e;
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateApplication request failed for application "
              + projectId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: UpdateApplication request failed for application "
                + projectId
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: UpdateApplication request failed for application "
                + projectId
                + " in project "
                + projectId
                + ": "
                + (cause != null ? cause.getMessage() : e.getMessage()));
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: UpdateApplication request failed for application "
              + projectId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: UpdateApplication request timed out for application "
              + projectId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: UpdateApplication request failed for application "
              + projectId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_applications_application_update]