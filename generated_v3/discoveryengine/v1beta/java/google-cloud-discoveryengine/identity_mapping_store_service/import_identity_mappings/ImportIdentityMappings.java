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

// [START discoveryengine_v1beta_identitymappingstoreservice_import_identity_mappings]
import com.google.cloud.discoveryengine.v1beta.IdentityMappingEntry;
import com.google.cloud.discoveryengine.v1beta.IdentityMappingStoreName;
import com.google.cloud.discoveryengine.v1beta.IdentityMappingStoreServiceClient;
import com.google.cloud.discoveryengine.v1beta.ImportIdentityMappingsRequest;
import com.google.cloud.discoveryengine.v1beta.ImportIdentityMappingsResponse;
import java.util.concurrent.TimeUnit;

public class ImportIdentityMappings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String identityMappingStoreId = "example-identity-mapping-store-id";
    importIdentityMappings(projectId, locationId, identityMappingStoreId);
  }

  /** Imports identity mapping entries into an identity mapping store. */
  public static void importIdentityMappings(
      String projectId, String locationId, String identityMappingStoreId) throws Exception {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String identityMappingStore =
          IdentityMappingStoreName.of(projectId, locationId, identityMappingStoreId).toString();

      IdentityMappingEntry entry =
          IdentityMappingEntry.newBuilder()
              .setExternalIdentity("example-external-user")
              .setUserId("example-user@example.com")
              .build();

      ImportIdentityMappingsRequest.InlineSource inlineSource =
          ImportIdentityMappingsRequest.InlineSource.newBuilder()
              .addIdentityMappingEntries(entry)
              .build();

      ImportIdentityMappingsRequest request =
          ImportIdentityMappingsRequest.newBuilder()
              .setIdentityMappingStore(identityMappingStore)
              .setInlineSource(inlineSource)
              .build();

      // Initiate the long-running operation and wait for completion.
      ImportIdentityMappingsResponse response =
          client.importIdentityMappingsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.printf("Identity mapping store: %s%n", identityMappingStore);
    }
  }
}
// [END discoveryengine_v1beta_identitymappingstoreservice_import_identity_mappings]