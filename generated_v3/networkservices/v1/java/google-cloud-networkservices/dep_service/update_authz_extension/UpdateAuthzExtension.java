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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_depservice_authzextension_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.AuthzExtension;
import com.google.cloud.networkservices.v1.DepServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateAuthzExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String authzExtensionId = "example-authz_extension_id";
    updateAuthzExtension(projectId, locationId, authzExtensionId);
  }

  public static void updateAuthzExtension(
      String projectId, String locationId, String authzExtensionId) throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (DepServiceClient client = DepServiceClient.create()) {
      AuthzExtension authzExtension =
          AuthzExtension.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/authzExtensions/%s",
                      projectId, locationId, authzExtensionId))
              .setDescription("Updated description for authorization extension")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Submit the update request and wait for the long-running operation to complete.
      AuthzExtension response =
          client.updateAuthzExtensionAsync(authzExtension, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated AuthzExtension: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateAuthzExtension request failed for authzExtension %s in project %s,"
                  + " location %s: %s",
              authzExtensionId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: UpdateAuthzExtension request failed for authzExtension %s in project %s,"
                    + " location %s: %s",
                authzExtensionId, projectId, locationId, e.getCause().getMessage()));
      } else {
        throw e;
      }
    }
  }
}
// [END networkservices_v1_depservice_authzextension_update]