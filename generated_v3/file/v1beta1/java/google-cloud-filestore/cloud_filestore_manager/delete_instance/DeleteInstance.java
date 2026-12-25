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

package com.google.cloud.filestore.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_instance_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    deleteInstance(projectId, locationId, instanceId);
  }

  public static void deleteInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      // DeleteInstance is a long-running operation; wait for it to complete.
      client.deleteInstanceAsync(name).get(15, TimeUnit.MINUTES);
      System.out.println("Filestore instance deleted: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteInstance request failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: DeleteInstance operation failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: DeleteInstance operation interrupted for instance "
              + instanceId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_instance_delete]