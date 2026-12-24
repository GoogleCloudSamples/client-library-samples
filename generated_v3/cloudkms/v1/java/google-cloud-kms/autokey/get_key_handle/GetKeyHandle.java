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

package com.google.cloud.kms.v1;

// [START cloudkms_v1_autokey_keyhandle_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.kms.v1.AutokeyClient;
import com.google.cloud.kms.v1.KeyHandle;
import com.google.cloud.kms.v1.KeyHandleName;
import java.io.IOException;

public class GetKeyHandle {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyHandleId = "example-key_handle_id";
    getKeyHandle(projectId, locationId, keyHandleId);
  }

  public static void getKeyHandle(String projectId, String locationId, String keyHandleId)
      throws Exception {
    try (AutokeyClient client = AutokeyClient.create()) {
      String name = KeyHandleName.of(projectId, locationId, keyHandleId).toString();

      KeyHandle response = client.getKeyHandle(name);

      System.out.println("Retrieved KeyHandle: " + response.getName());
      System.out.println("KMS Key: " + response.getKmsKey());
      System.out.println("Resource type selector: " + response.getResourceTypeSelector());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetKeyHandle request failed for key handle %s in project %s and location %s: %s",
              keyHandleId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create AutokeyClient for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END cloudkms_v1_autokey_keyhandle_get]