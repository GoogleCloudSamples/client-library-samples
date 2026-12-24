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

package com.google.cloud.redis.v1beta1;

// [START redis_v1beta1_cloudredis_instance_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.redis.v1beta1.CloudRedisClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    deleteInstance(projectId, locationId, instanceId);
  }

  public static void deleteInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (CloudRedisClient client = CloudRedisClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      // DeleteInstance is a long-running operation; block until completion.
      client.deleteInstanceAsync(name).get();
      System.out.println("Deleted instance: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteInstance operation failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " in project "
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
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteInstance operation failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END redis_v1beta1_cloudredis_instance_delete]