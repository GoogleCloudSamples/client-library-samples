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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_catalogservice_entry_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.CatalogServiceClient;
import com.google.cloud.dataplex.v1.Entry;
import java.io.IOException;

public class CreateEntry {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String entryGroupId = "example-entry_group_id";
    String entryId = "example-entry_id";
    String entryTypeId = "example-entry_type_id";
    createEntry(projectId, locationId, entryGroupId, entryId, entryTypeId);
  }

  public static void createEntry(
      String projectId,
      String locationId,
      String entryGroupId,
      String entryId,
      String entryTypeId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/entryGroups/%s", projectId, locationId, entryGroupId);
      Entry entry =
          Entry.newBuilder()
              .setEntryType(
                  String.format(
                      "projects/%s/locations/%s/entryTypes/%s",
                      projectId, locationId, entryTypeId))
              .build();

      Entry createdEntry = client.createEntry(parent, entry, entryId);
      System.out.println("Created entry: " + createdEntry.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the entry ID is unique within the entry group: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateEntry request failed for entry %s in entry group %s, location %s, project %s: %s",
              entryId, entryGroupId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataplex_v1_catalogservice_entry_create]