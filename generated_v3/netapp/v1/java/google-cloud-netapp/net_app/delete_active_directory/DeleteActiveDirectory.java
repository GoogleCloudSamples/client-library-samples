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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_activedirectory_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.api.gax.retrying.TimedRetryAlgorithm;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.netapp.v1.ActiveDirectoryName;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public class DeleteActiveDirectory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String activeDirectoryId = "example-active-directory-id";
    deleteActiveDirectory(projectId, locationId, activeDirectoryId);
  }

  public static void deleteActiveDirectory(
      String projectId, String locationId, String activeDirectoryId) throws Exception {
    // DeleteActiveDirectory is a long-running operation. Extending the polling timeout
    // prevents premature cancellation when deletion exceeds the default polling window.
    TimedRetryAlgorithm timedRetryAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofMinutes(1))
                .setInitialRpcTimeoutDuration(Duration.ZERO)
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeoutDuration(Duration.ZERO)
                .setTotalTimeoutDuration(Duration.ofMinutes(30))
                .build());

    NetAppSettings.Builder settingsBuilder = NetAppSettings.newBuilder();
    settingsBuilder
        .deleteActiveDirectoryOperationSettings()
        .setPollingAlgorithm(timedRetryAlgorithm);
    NetAppSettings netAppSettings = settingsBuilder.build();

    try (NetAppClient client = NetAppClient.create(netAppSettings)) {
      String name = ActiveDirectoryName.of(projectId, locationId, activeDirectoryId).toString();

      // DeleteActiveDirectory is a long-running operation; block until completion.
      client.deleteActiveDirectoryAsync(name).get();
      System.out.println("Deleted Active Directory: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteActiveDirectory request failed for active directory "
              + activeDirectoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteActiveDirectory request failed for active directory "
                + activeDirectoryId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteActiveDirectory operation failed for active directory "
                + activeDirectoryId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteActiveDirectory operation was interrupted for active directory "
              + activeDirectoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (CancellationException e) {
      System.err.println(
          "Error: DeleteActiveDirectory operation was cancelled for active directory "
              + activeDirectoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: NetAppClient creation failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END netapp_v1_netapp_activedirectory_delete]