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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_identitymappingstoreservice_identitymappingstore_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1.CreateIdentityMappingStoreRequest;
import com.google.cloud.discoveryengine.v1.IdentityMappingStore;
import com.google.cloud.discoveryengine.v1.IdentityMappingStoreServiceClient;
import java.io.IOException;

public class CreateIdentityMappingStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String identityMappingStoreId = "example-identity-mapping-store-id";
    createIdentityMappingStore(projectId, locationId, identityMappingStoreId);
  }

  public static void createIdentityMappingStore(
      String projectId, String locationId, String identityMappingStoreId) throws Exception {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      IdentityMappingStore identityMappingStore = IdentityMappingStore.newBuilder().build();

      CreateIdentityMappingStoreRequest request =
          CreateIdentityMappingStoreRequest.newBuilder()
              .setParent(parent)
              .setIdentityMappingStore(identityMappingStore)
              .setIdentityMappingStoreId(identityMappingStoreId)
              .build();

      IdentityMappingStore response = client.createIdentityMappingStore(request);
      System.out.println("Created identity mapping store: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the identity mapping store ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateIdentityMappingStore request failed for identity mapping store "
              + identityMappingStoreId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1_identitymappingstoreservice_identitymappingstore_create]