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

// [START cloudkms_v1_keymanagementservice_cryptokeyversion_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.kms.v1.CryptoKeyVersionName;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteCryptoKeyVersion {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String keyRingId = "example-key-ring-id";
    String cryptoKeyId = "example-crypto-key-id";
    String cryptoKeyVersionId = "example-crypto-key-version-id";
    deleteCryptoKeyVersion(projectId, locationId, keyRingId, cryptoKeyId, cryptoKeyVersionId);
  }

  public static void deleteCryptoKeyVersion(
      String projectId,
      String locationId,
      String keyRingId,
      String cryptoKeyId,
      String cryptoKeyVersionId) {
    String name =
        CryptoKeyVersionName.format(
            projectId, locationId, keyRingId, cryptoKeyId, cryptoKeyVersionId);

    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      // DeleteCryptoKeyVersion is a long-running operation; wait for it to complete.
      client.deleteCryptoKeyVersionAsync(name).get(5, TimeUnit.MINUTES);

      System.out.println("Deleted crypto key version: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (FailedPreconditionException e) {
      if (e.getMessage() != null && e.getMessage().contains("DESTROY_SCHEDULED")) {
        System.out.println("Deleted crypto key version: " + name);
        return;
      }
      System.err.println(
          "Error: Verify that the key version is in the DESTROYED, IMPORT_FAILED, or"
              + " GENERATION_FAILED state: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteCryptoKeyVersion request failed for key version "
              + cryptoKeyVersionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: DeleteCryptoKeyVersion operation was interrupted for key version "
              + cryptoKeyVersionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof FailedPreconditionException
          && cause.getMessage() != null
          && cause.getMessage().contains("DESTROY_SCHEDULED")) {
        System.out.println("Deleted crypto key version: " + name);
        return;
      }
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof FailedPreconditionException) {
        System.err.println(
            "Error: Verify that the key version is in the DESTROYED, IMPORT_FAILED, or"
                + " GENERATION_FAILED state: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: DeleteCryptoKeyVersion request failed for key version "
                + cryptoKeyVersionId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: DeleteCryptoKeyVersion request failed for key version "
                + cryptoKeyVersionId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + (cause != null ? cause.getMessage() : e.getMessage()));
      }
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteCryptoKeyVersion timed out for key version "
              + cryptoKeyVersionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create KeyManagementServiceClient for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudkms_v1_keymanagementservice_cryptokeyversion_delete]