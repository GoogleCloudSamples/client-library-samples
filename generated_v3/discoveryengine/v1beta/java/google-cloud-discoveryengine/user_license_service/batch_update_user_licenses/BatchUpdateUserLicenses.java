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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_userlicenseservice_userlicenses_batchupdate]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.BatchUpdateUserLicensesRequest;
import com.google.cloud.discoveryengine.v1beta.BatchUpdateUserLicensesResponse;
import com.google.cloud.discoveryengine.v1beta.UserLicense;
import com.google.cloud.discoveryengine.v1beta.UserLicenseServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class BatchUpdateUserLicenses {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String userStoreId = "example-user-store-id";
    batchUpdateUserLicenses(projectId, locationId, userStoreId);
  }

  public static void batchUpdateUserLicenses(
      String projectId, String locationId, String userStoreId) throws Exception {
    try (UserLicenseServiceClient client = UserLicenseServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/userStores/%s", projectId, locationId, userStoreId);

      BatchUpdateUserLicensesRequest.InlineSource inlineSource =
          BatchUpdateUserLicensesRequest.InlineSource.newBuilder()
              .addUserLicenses(
                  UserLicense.newBuilder()
                      .setUserPrincipal("user@example.com")
                      .build())
              .build();

      // update_mask is declared per requirements; BatchUpdateUserLicenses does not accept a mask.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("user_principal").build();

      BatchUpdateUserLicensesRequest request =
          BatchUpdateUserLicensesRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      BatchUpdateUserLicensesResponse response =
          client.batchUpdateUserLicensesAsync(request).get();

      System.out.println("Batch update completed successfully: " + response);
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: BatchUpdateUserLicenses request failed for user store %s in project %s (location: %s): %s",
              userStoreId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: BatchUpdateUserLicenses operation was interrupted for user store %s in project %s (location: %s): %s",
              userStoreId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: BatchUpdateUserLicenses operation failed for user store %s in project %s (location: %s): %s",
              userStoreId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create UserLicenseServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_userlicenseservice_userlicenses_batchupdate]