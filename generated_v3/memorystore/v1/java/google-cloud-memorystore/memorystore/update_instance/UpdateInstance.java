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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_instance_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.memorystore.v1.Instance;
import com.google.cloud.memorystore.v1.InstanceName;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String instanceId = "example-instance-id";
    updateInstance(projectId, locationId, instanceId);
  }

  public static void updateInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      Instance instance =
          Instance.newBuilder()
              .setName(InstanceName.of(projectId, locationId, instanceId).toString())
              .putLabels("env", "test")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Instance response = client.updateInstanceAsync(instance, updateMask).get();
      System.out.println("Updated instance: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateInstance request failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateInstance operation failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println("Error: UpdateInstance operation was interrupted: " + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create MemorystoreClient for instance "
              + instanceId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END memorystore_v1_memorystore_instance_update]