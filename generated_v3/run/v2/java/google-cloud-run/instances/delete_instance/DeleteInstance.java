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

package com.google.cloud.run.v2;

// [START run_v2_instances_instance_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.run.v2.Instance;
import com.google.cloud.run.v2.InstancesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String instanceId = "example-instance-id";
    deleteInstance(projectId, locationId, instanceId);
  }

  public static void deleteInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (InstancesClient client = InstancesClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      // DeleteInstance is a long-running operation; block until deletion completes.
      Instance instance = client.deleteInstanceAsync(name).get();
      System.out.println("Deleted instance: " + instance.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the instance exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteInstance request failed for instance %s in location %s and project %s: %s",
              instanceId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException | ExecutionException e) {
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the instance exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteInstance request failed for instance %s in location %s and project %s: %s",
                instanceId, locationId, projectId, cause.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteInstance operation failed for instance %s in location %s and project %s: %s",
                instanceId, locationId, projectId, e.getMessage()));
      }
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize InstancesClient for instance %s in location %s and project %s: %s",
              instanceId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END run_v2_instances_instance_delete]