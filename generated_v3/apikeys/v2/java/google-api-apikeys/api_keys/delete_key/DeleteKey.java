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

package com.google.api.apikeys.v2;

// [START apikeys_v2_apikeys_key_delete]
import com.google.api.apikeys.v2.ApiKeysClient;
import com.google.api.apikeys.v2.DeleteKeyRequest;
import com.google.api.apikeys.v2.Key;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteKey {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyId = "example-key_id";
    deleteKey(projectId, locationId, keyId);
  }

  public static void deleteKey(String projectId, String locationId, String keyId) throws Exception {
    try (ApiKeysClient client = ApiKeysClient.create()) {
      String name = String.format("projects/%s/locations/%s/keys/%s", projectId, locationId, keyId);

      DeleteKeyRequest request = DeleteKeyRequest.newBuilder()
          .setName(name)
          .build();

      // DeleteKey is a long-running operation; block until completion.
      Key deletedKey = client.deleteKeyAsync(request).get(3, TimeUnit.MINUTES);
      System.out.println("Deleted key: " + deletedKey.getName());
    } catch (NotFoundException e) {
      System.err.println("Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteKey operation failed for key "
              + keyId
              + " in location "
              + locationId
              + " of project "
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
            "Error: DeleteKey operation failed for key "
                + keyId
                + " in location "
                + locationId
                + " of project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteKey operation execution failed for key "
                + keyId
                + " in location "
                + locationId
                + " of project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteKey operation was interrupted for key "
              + keyId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteKey operation timed out for key "
              + keyId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: ApiKeysClient initialization failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END apikeys_v2_apikeys_key_delete]