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

// [START discoveryengine_v1beta_identitymappingstoreservice_identitymappingstore_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.IdentityMappingStore;
import com.google.cloud.discoveryengine.v1beta.IdentityMappingStoreServiceClient;
import com.google.cloud.discoveryengine.v1beta.LocationName;
import java.io.IOException;

public class CreateIdentityMappingStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String identityMappingStoreId = "example-identity_mapping_store_id";
    createIdentityMappingStore(projectId, locationId, identityMappingStoreId);
  }

  public static void createIdentityMappingStore(
      String projectId, String locationId, String identityMappingStoreId) throws Exception {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      IdentityMappingStore identityMappingStore = IdentityMappingStore.newBuilder().build();

      IdentityMappingStore response =
          client.createIdentityMappingStore(parent, identityMappingStore, identityMappingStoreId);
      System.out.println("Created identity mapping store: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the identity mapping store ID is unique within the location: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateIdentityMappingStore request failed for identity mapping store %s in project %s and location %s: %s",
              identityMappingStoreId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_identitymappingstoreservice_identitymappingstore_create]