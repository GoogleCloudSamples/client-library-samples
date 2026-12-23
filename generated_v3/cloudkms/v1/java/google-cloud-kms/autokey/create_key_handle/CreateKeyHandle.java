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

// [START cloudkms_v1_autokey_keyhandle_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.kms.v1.AutokeyClient;
import com.google.cloud.kms.v1.KeyHandle;
import com.google.cloud.kms.v1.LocationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateKeyHandle {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyHandleId = "example-key_handle_id";
    createKeyHandle(projectId, locationId, keyHandleId);
  }

  public static void createKeyHandle(String projectId, String locationId, String keyHandleId)
      throws Exception {
    try (AutokeyClient client = AutokeyClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      KeyHandle keyHandle =
          KeyHandle.newBuilder()
              .setResourceTypeSelector("compute.googleapis.com/Disk")
              .build();

      // Initiate key handle creation and wait for the operation to complete.
      KeyHandle response =
          client.createKeyHandleAsync(parent, keyHandle, keyHandleId).get(5, TimeUnit.MINUTES);

      System.out.println("Created key handle: " + response.getName());
      System.out.println("KMS key: " + response.getKmsKey());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateKeyHandle request failed for key handle "
              + keyHandleId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: Waiting for KeyHandle operation failed for key handle "
              + keyHandleId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Client creation failed for project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudkms_v1_autokey_keyhandle_create]